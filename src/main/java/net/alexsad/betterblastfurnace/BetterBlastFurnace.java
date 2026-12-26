package net.alexsad.betterblastfurnace;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(BetterBlastFurnace.MODID)
public class BetterBlastFurnace {
    public static final String MODID = "betterblastfurnace";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BetterBlastFurnace(IEventBus modEventBus, ModContainer modContainer) {
    }
}
