package awa.Aether_254.block_meter.client;

import awa.Aether_254.block_meter.BlockMeterConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class BlockMeterClient {
    private BlockMeterClient() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(BlockMeterClient::render);
    }

    private static void render(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        BlockMeterConfig.Data config = BlockMeterConfig.get();
        if (!config.enabled || minecraft.player == null || minecraft.options.hideGui)
            return;
        ItemStack held = minecraft.player.getMainHandItem();
        if (!(held.getItem() instanceof BlockItem))
            return;

        int count = 0;
        for (ItemStack stack : minecraft.player.getInventory().items)
            if (ItemStack.isSameItem(stack, held))
                count += stack.getCount();
        String text = config.showBlockName ? held.getHoverName().getString() + ": " + count : Integer.toString(count);
        int x = (event.getGuiGraphics().guiWidth() - minecraft.font.width(text)) / 2 + config.xOffset;
        int y = event.getGuiGraphics().guiHeight() + config.yOffset;
        event.getGuiGraphics().drawString(minecraft.font, text, x, y, 0xFFFFFFFF, config.shadow);
    }
}
