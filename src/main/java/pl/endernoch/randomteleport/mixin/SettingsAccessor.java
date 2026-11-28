package pl.endernoch.randomteleport.mixin;

import java.util.Properties;
import net.minecraft.server.dedicated.Settings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Settings.class)
public interface SettingsAccessor {
	@Accessor("properties")
	Properties randomTeleport$properties();
}
