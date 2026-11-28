package pl.endernoch.randomteleport;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Set;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.levelgen.Heightmap;

/** The /rtp command: sends the player who types it to a random safe spot on the surface. */
public final class RandomTeleport {
	/** The spot is at least this many blocks from the centre (world spawn)... */
	private static final int MIN_DISTANCE = 500;
	/** ...and at most this many, but never past the world border. */
	private static final int MAX_DISTANCE = 5000;
	/** How many random spots to try before giving up (each one may generate a chunk). */
	private static final int ATTEMPTS = 16;
	/** Keep this far inside the world border. */
	private static final int BORDER_MARGIN = 16;

	private RandomTeleport() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		// Same rights as /tp and the F3 + F4 game mode switcher (operators, or cheats on in single
		// player), unless server.properties says rtp-all-players=true. Checked every time, so
		// /rtp allplayers takes effect at once.
		var gamemaster = Commands.<CommandSourceStack>hasPermission(Commands.LEVEL_GAMEMASTERS);
		var admin = Commands.<CommandSourceStack>hasPermission(Commands.LEVEL_ADMINS);
		dispatcher.register(Commands.literal("rtp")
			.requires(source -> Boolean.TRUE.equals(ServerOption.allPlayers(source.getServer())) || gamemaster.test(source))
			.executes(c -> teleport(c.getSource()))
			.then(Commands.literal("allplayers")
				.requires(source -> source.getServer() instanceof DedicatedServer && admin.test(source))
				.executes(c -> showSetting(c.getSource()))
				.then(Commands.argument("value", BoolArgumentType.bool())
					.executes(c -> changeSetting(c.getSource(), BoolArgumentType.getBool(c, "value"))))));
	}

	/** English or Polish, by the language the player's game is set to (works without the mod on the player's side). */
	static MutableComponent text(ServerPlayer player, String english, String polish) {
		boolean pl = player != null && player.clientInformation().language().startsWith("pl");
		return Component.literal(pl ? polish : english);
	}

	private static MutableComponent text(CommandSourceStack source, String english, String polish) {
		return text(source.getPlayer(), english, polish);
	}

	/** A command in the message that puts itself into the chat box when clicked. */
	private static MutableComponent clickable(ServerPlayer player, String command) {
		return Component.literal(command).withStyle(style -> style
			.withColor(ChatFormatting.AQUA)
			.withUnderlined(true)
			.withClickEvent(new ClickEvent.SuggestCommand(command))
			.withHoverEvent(new HoverEvent.ShowText(text(player, "Click to put it in the chat", "Kliknij, żeby wpisać"))));
	}

	/** Called when a player joins: an operator of a dedicated server hears that /rtp is not set up yet. */
	public static void noticeIfNotSetUp(ServerPlayer player) {
		var server = player.level().getServer();
		if (!(server instanceof DedicatedServer) || ServerOption.allPlayers(server) != null) {
			return;
		}
		if (!Commands.<CommandSourceStack>hasPermission(Commands.LEVEL_ADMINS).test(player.createCommandSourceStack())) {
			return;
		}
		player.sendSystemMessage(Component.empty()
			.append(Component.literal("[Random Teleport] ").withStyle(ChatFormatting.LIGHT_PURPLE))
			.append(text(player,
				"/rtp is not set up on this server yet, so only operators can use it. Every player: ",
				"/rtp nie jest jeszcze ustawione na tym serwerze, więc mogą go używać tylko operatorzy. Wszyscy gracze: "))
			.append(clickable(player, "/rtp allplayers true"))
			.append(text(player, ", only operators: ", ", tylko operatorzy: "))
			.append(clickable(player, "/rtp allplayers false")));
	}

	private static int showSetting(CommandSourceStack source) {
		boolean all = Boolean.TRUE.equals(ServerOption.allPlayers(source.getServer()));
		source.sendSuccess(() -> all
			? text(source, "Every player can use /rtp", "/rtp może używać każdy gracz")
			: text(source, "Only operators can use /rtp", "/rtp mogą używać tylko operatorzy"), false);
		return all ? 1 : 0;
	}

	private static int changeSetting(CommandSourceStack source, boolean all) {
		var server = (DedicatedServer) source.getServer();
		ServerOption.setAllPlayers(server, all);
		// Players' games only know the commands they were sent; send them again so /rtp appears or disappears.
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			server.getCommands().sendCommands(player);
		}
		source.sendSuccess(() -> all
			? text(source, "Every player can now use /rtp (saved in server.properties)",
				"Teraz /rtp może używać każdy gracz (zapisane w server.properties)")
			: text(source, "Now only operators can use /rtp (saved in server.properties)",
				"Teraz /rtp mogą używać tylko operatorzy (zapisane w server.properties)"), true);
		return 1;
	}

	private static int teleport(CommandSourceStack source) throws CommandSyntaxException {
		ServerPlayer player = source.getPlayerOrException();
		ServerLevel level = source.getLevel();

		if (level.dimensionType().hasCeiling()) {
			source.sendFailure(text(source, "/rtp only works where there is open sky, not in the Nether",
				"/rtp działa tylko pod otwartym niebem, nie w Netherze"));
			return 0;
		}

		WorldBorder border = level.getWorldBorder();
		double centerX;
		double centerZ;
		var spawn = level.getRespawnData();
		if (spawn.dimension() == level.dimension()) {
			centerX = spawn.pos().getX();
			centerZ = spawn.pos().getZ();
		} else {
			centerX = border.getCenterX();
			centerZ = border.getCenterZ();
		}

		RandomSource random = RandomSource.createThreadLocalInstance();
		for (int i = 0; i < ATTEMPTS; i++) {
			double angle = random.nextDouble() * Math.PI * 2;
			double distance = Mth.nextDouble(random, MIN_DISTANCE, MAX_DISTANCE);
			int x = Mth.floor(centerX + Math.cos(angle) * distance);
			int z = Mth.floor(centerZ + Math.sin(angle) * distance);
			// A small border: pull the spot inside instead of skipping it.
			if (!border.isWithinBounds(x, z, BORDER_MARGIN)) {
				double half = Math.max(0, border.getSize() / 2 - BORDER_MARGIN);
				x = Mth.floor(Mth.clamp(x, border.getCenterX() - half, border.getCenterX() + half));
				z = Mth.floor(Mth.clamp(z, border.getCenterZ() - half, border.getCenterZ() + half));
			}

			BlockPos feet = safeSpot(level, x, z);
			if (feet != null) {
				player.teleportTo(level, feet.getX() + 0.5, feet.getY(), feet.getZ() + 0.5, Set.of(),
					player.getYRot(), player.getXRot(), true);
				player.resetFallDistance();
				int fx = feet.getX();
				int fy = feet.getY();
				int fz = feet.getZ();
				source.sendSuccess(() -> text(source, "Teleported to " + fx + ", " + fy + ", " + fz,
					"Przeniesiono na " + fx + ", " + fy + ", " + fz), false);
				return 1;
			}
		}

		source.sendFailure(text(source, "No safe spot found, try /rtp again",
			"Nie znaleziono bezpiecznego miejsca, spróbuj /rtp jeszcze raz"));
		return 0;
	}

	/** Where the player's feet go at x, z, or null if the top there is water, lava or something harmful (same block tags vanilla teleports use). */
	private static BlockPos safeSpot(ServerLevel level, int x, int z) {
		// Loads (and if needed generates) the chunk, so the heightmap below is real.
		level.getChunk(x >> 4, z >> 4);
		int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
		if (y <= level.getMinY() || y >= level.getMaxY()) {
			return null; // the void (End islands) or a column built up to the limit
		}

		BlockPos feet = new BlockPos(x, y, z);
		BlockState ground = level.getBlockState(feet.below());
		if (ground.liquid() || !ground.is(BlockTags.ENTITIES_CAN_TELEPORT_TO)
			|| ground.is(BlockTags.DANGEROUS_FOR_TELEPORTATION)) {
			return null; // water, lava, magma, cactus...
		}
		// Two free blocks for the player, with no water, fire, berry bush or powder snow in them.
		for (BlockPos pos : new BlockPos[] {feet, feet.above()}) {
			BlockState state = level.getBlockState(pos);
			if (!state.getFluidState().isEmpty() || state.is(BlockTags.BLOCKS_MOTION)
				|| state.is(BlockTags.DANGEROUS_FOR_TELEPORTATION)) {
				return null;
			}
		}
		return feet;
	}
}
