package net.satisfy.herbalbrews.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.satisfy.herbalbrews.HerbalBrews;
import net.satisfy.foundation.client.gui.LetsDoConfigScreen;

@Mod(value = HerbalBrews.MOD_ID, dist = Dist.CLIENT)
public class HerbalBrewsNeoForgeClientMod {
    public HerbalBrewsNeoForgeClientMod(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> new LetsDoConfigScreen(parent, HerbalBrews.MOD_ID, screen -> new ConfigurationScreen(modContainer, screen)));
    }
}
