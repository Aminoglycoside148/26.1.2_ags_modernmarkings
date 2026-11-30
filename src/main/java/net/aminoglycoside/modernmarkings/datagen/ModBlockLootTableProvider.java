package net.aminoglycoside.modernmarkings.datagen;

import net.aminoglycoside.modernmarkings.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.FLOOR_MARKING_NOSTEP.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_ARROW.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_DOUBLE_ARROW.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_LANE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_SQUARE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_ARROW.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_SIDELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_SQUARE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_STRIPES.get());

        dropSelf(ModBlocks.FLOOR_MARKING_BLACK_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_BLUE_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_GREEN_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_ORANGE_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_RED_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_SINGLELINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_RED_HAZARDLINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_HAZARDLINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITEBLACK_HAZARDLINE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_NOENTRY.get());
        dropSelf(ModBlocks.FLOOR_MARKING_REDX.get());

        dropSelf(ModBlocks.FLOOR_MARKING_EXIT.get());
        dropSelf(ModBlocks.FLOOR_MARKING_DANGER_RED.get());
        dropSelf(ModBlocks.FLOOR_MARKING_DANGER_YELLOW.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_LANE.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_LANE_CROSS.get());

        dropSelf(ModBlocks.FLOOR_MARKING_BLACK_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_BLUE_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_GREEN_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_ORANGE_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_WHITE_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_YELLOW_CORNER.get());
        dropSelf(ModBlocks.FLOOR_MARKING_RED_CORNER.get());

        dropSelf(ModBlocks.WALL_MARKING_NUMBER_0.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_1.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_2.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_3.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_4.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_5.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_6.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_7.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_8.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_9.get());

        dropSelf(ModBlocks.WALL_MARKING_NUMBER_NO.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_DASH.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_NUMERO.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_COMMA.get());
        dropSelf(ModBlocks.WALL_MARKING_NUMBER_PERIOD.get());

        dropSelf(ModBlocks.WALL_MARKING_QUESTION_MARK.get());
        dropSelf(ModBlocks.WALL_MARKING_EXCLAMATION_MARK.get());
        dropSelf(ModBlocks.WALL_MARKING_HAZARD_DIAMOND.get());

        dropSelf(ModBlocks.WALL_MARKING_ARROWRIGHT.get());
        dropSelf(ModBlocks.WALL_MARKING_ARROWLEFT.get());
        dropSelf(ModBlocks.WALL_MARKING_HAZARDLINE_RIGHT.get());
        dropSelf(ModBlocks.WALL_MARKING_HAZARDLINE_LEFT.get());
        dropSelf(ModBlocks.WALL_MARKING_EXIT.get());

        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_CHEMICAL.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_ELECTRIC.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_FIRE.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_FLUID.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_FROST.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_GEARS.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_LASER.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_MAGIC.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_MOB.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_PINCH.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_PRODUCTION.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_RADIATION.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_STORAGE.get());

        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_JEO.get());

        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_CHEMICAL.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_ELECTRIC.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_FIRE.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_FLUID.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_FROST.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_GEARS.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_LASER.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_MAGIC.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_MOB.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_PINCH.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_PRODUCTION.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_RADIATION.get());
        dropSelf(ModBlocks.WALL_MARKING_SYMBOL_YELLOW_STORAGE.get());

        dropSelf(ModBlocks.WALL_MARKING_WARNING_DANGER.get());

        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_EU.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_EV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_FE.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_HV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_IV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_LUV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_LV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_MAX.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_MV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_PERT.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_RF.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UEV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UHV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UIV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UMV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_UXV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_ZPM.get());

        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_ULV.get());
        dropSelf(ModBlocks.WALL_MARKING_VOLTAGE_STEAM.get());

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}