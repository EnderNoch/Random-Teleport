package pl.endernoch.randomteleport.mixin;

import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.randomteleport.RandomTeleport;

/** Tells an operator who joins that /rtp is not set up yet on this server. */
@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
	@Inject(method = "placeNewPlayer", at = @At("TAIL"))
	private void randomTeleport$notice(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
		RandomTeleport.noticeIfNotSetUp(player);
	}
}
