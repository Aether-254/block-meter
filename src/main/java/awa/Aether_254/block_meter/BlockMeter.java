package awa.Aether_254.block_meter;

import awa.Aether_254.block_meter.client.BlockMeterClient;
import awa.Aether_254.block_meter.client.BlockMeterConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(BlockMeter.MOD_ID)
public final class BlockMeter {
    public static final String MOD_ID = "block_meter";

    public BlockMeter(ModContainer container) {
        BlockMeterConfig.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            BlockMeterConfigScreen.register(container);
            BlockMeterClient.register();
        }
    }
}
