package awa.Aether_254.block_meter.client;

import awa.Aether_254.block_meter.BlockMeterConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class BlockMeterClient {
    private static int ticks;

    private BlockMeterClient() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(BlockMeterClient::tick);
    }

    private static void tick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        BlockMeterConfig.Data config = BlockMeterConfig.get();
        if (!config.enabled || minecraft.player == null || ++ticks % 10 != 0)
            return;
        ItemStack held = minecraft.player.getMainHandItem();
        if (!(held.getItem() instanceof BlockItem))
            return;

        int count = 0;
        for (ItemStack stack : minecraft.player.getInventory().items)
            if (ItemStack.isSameItem(stack, held))
                count += stack.getCount();
        String text = config.showBlockName ? held.getHoverName().getString() + ": " + count : Integer.toString(count);
        minecraft.player.displayClientMessage(Component.literal(text), true);
    }
}
