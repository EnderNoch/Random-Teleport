package pl.endernoch.randomteleport;

import java.util.Properties;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.server.dedicated.DedicatedServerProperties;
import pl.endernoch.randomteleport.mixin.DedicatedServerAccessor;
import pl.endernoch.randomteleport.mixin.SettingsAccessor;

/**
 * The rtp-all-players line in server.properties. Only a dedicated server has it; in single player
 * and on LAN /rtp always needs cheats, like /tp.
 */
public final class ServerOption {
	public static final String KEY = "rtp-all-players";

	private ServerOption() {
	}

	/** true or false from server.properties, or null when the line is missing or this is not a dedicated server. */
	public static Boolean allPlayers(MinecraftServer server) {
		if (!(server instanceof DedicatedServer dedicated)) {
			return null;
		}
		Properties properties = ((SettingsAccessor) ((DedicatedServerAccessor) dedicated).randomTeleport$settings().getProperties())
			.randomTeleport$properties();
		String value = properties.getProperty(KEY);
		return value == null ? null : Boolean.parseBoolean(value.trim());
	}

	/** Writes the line into server.properties, through the server's own settings so nothing else in the file changes. */
	public static void setAllPlayers(DedicatedServer server, boolean value) {
		((DedicatedServerAccessor) server).randomTeleport$settings().update(old -> {
			Properties copy = new Properties();
			copy.putAll(((SettingsAccessor) old).randomTeleport$properties());
			copy.setProperty(KEY, Boolean.toString(value));
			return new DedicatedServerProperties(copy);
		});
	}
}
