package awa.Aether_254.block_meter.client;

import awa.Aether_254.block_meter.BlockMeterConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class BlockMeterConfigScreen {
    private BlockMeterConfigScreen() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> create(parent));
    }

    private static Screen create(Screen parent) {
        BlockMeterConfig.Data config = BlockMeterConfig.get();
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal("Block Meter"));
        ConfigCategory category = builder.getOrCreateCategory(Component.literal("Overlay"));
        ConfigEntryBuilder entries = builder.entryBuilder();
        category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
            .setDefaultValue(true).setSaveConsumer(value -> config.enabled = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Show block name"), config.showBlockName)
            .setDefaultValue(true).setSaveConsumer(value -> config.showBlockName = value).build());
        category.addEntry(entries.startIntField(Component.literal("Horizontal offset"), config.xOffset)
            .setDefaultValue(0).setMin(-10000).setMax(10000)
            .setSaveConsumer(value -> config.xOffset = value).build());
        category.addEntry(entries.startIntField(Component.literal("Vertical offset"), config.yOffset)
            .setDefaultValue(-58).setMin(-10000).setMax(10000)
            .setSaveConsumer(value -> config.yOffset = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Text shadow"), config.shadow)
            .setDefaultValue(true).setSaveConsumer(value -> config.shadow = value).build());
        builder.setSavingRunnable(BlockMeterConfig::save);
        return builder.build();
    }
}
