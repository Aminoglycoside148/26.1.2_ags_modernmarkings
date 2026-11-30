package net.aminoglycoside.modernmarkings.block;

import net.aminoglycoside.modernmarkings.AGSModernMarkingsMod;
import net.aminoglycoside.modernmarkings.block.custom.MarkingFloor;
import net.aminoglycoside.modernmarkings.block.custom.MarkingWall;
import net.aminoglycoside.modernmarkings.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.aminoglycoside.modernmarkings.item.ModItems.ITEMS;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(AGSModernMarkingsMod.MOD_ID);

    //add blocks like
    //public static final DeferredBlock<Block> SAPPHIRE_BLOCK = registerBlock("sapphire_block",
    //    () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

    public static final DeferredBlock<Block> FLOOR_MARKING_NOSTEP = registerBlock("floor_marking_nostep",
        properties -> new MarkingFloor(properties
                .sound(SoundType.WOOL)
                .noOcclusion()
                .noCollision()),
            "tooltip.ags_modernmarkings.floormarkingbasic");


    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_ARROW = registerBlock("floor_marking_white_arrow",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");

    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_DOUBLE_ARROW = registerBlock("floor_marking_white_double_arrow",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");

    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_LANE = registerBlock("floor_marking_white_lane",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_whiteline");

    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_SQUARE = registerBlock("floor_marking_white_square",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_whiteline");

    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_ARROW = registerBlock("floor_marking_yellow_arrow",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");

    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_SIDELINE = registerBlock("floor_marking_yellow_sideline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_yellowline");

    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_SQUARE = registerBlock("floor_marking_yellow_square",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_yellowline");

    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_STRIPES = registerBlock("floor_marking_yellow_stripes",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");

    public static final DeferredBlock<Block> FLOOR_MARKING_BLACK_SINGLELINE = registerBlock("floor_marking_black_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_blackline");
    public static final DeferredBlock<Block> FLOOR_MARKING_BLUE_SINGLELINE = registerBlock("floor_marking_blue_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_blueline");
    public static final DeferredBlock<Block> FLOOR_MARKING_GREEN_SINGLELINE = registerBlock("floor_marking_green_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_greenline");
    public static final DeferredBlock<Block> FLOOR_MARKING_NOENTRY = registerBlock("floor_marking_noentry",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_ORANGE_SINGLELINE = registerBlock("floor_marking_orange_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_orangeline");
    public static final DeferredBlock<Block> FLOOR_MARKING_REDX = registerBlock("floor_marking_redx",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_RED_SINGLELINE = registerBlock("floor_marking_red_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_redline");
    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_SINGLELINE = registerBlock("floor_marking_white_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_whiteline");
    public static final DeferredBlock<Block> FLOOR_MARKING_WHITEBLACK_HAZARDLINE = registerBlock("floor_marking_whiteblack_hazardline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_whitehazard");
    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_SINGLELINE = registerBlock("floor_marking_yellow_singleline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_yellowline");
    public static final DeferredBlock<Block> FLOOR_MARKING_RED_HAZARDLINE = registerBlock("floor_marking_red_hazardline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_redhazard");
    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_HAZARDLINE = registerBlock("floor_marking_yellow_hazardline",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_yellowhazard");

    public static final DeferredBlock<Block> FLOOR_MARKING_BLACK_CORNER = registerBlock("floor_marking_black_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_blackline");

    public static final DeferredBlock<Block> FLOOR_MARKING_BLUE_CORNER = registerBlock("floor_marking_blue_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_blueline");

    public static final DeferredBlock<Block> FLOOR_MARKING_GREEN_CORNER = registerBlock("floor_marking_green_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_greenline");

    public static final DeferredBlock<Block> FLOOR_MARKING_ORANGE_CORNER = registerBlock("floor_marking_orange_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_orangeline");

    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_CORNER = registerBlock("floor_marking_white_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_whiteline");

    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_CORNER = registerBlock("floor_marking_yellow_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_yellowline");

    public static final DeferredBlock<Block> FLOOR_MARKING_RED_CORNER = registerBlock("floor_marking_red_corner",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarking_redline");

    public static final DeferredBlock<Block> FLOOR_MARKING_DANGER_RED = registerBlock("floor_marking_danger_red",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_DANGER_YELLOW = registerBlock("floor_marking_danger_yellow",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_YELLOW_LANE = registerBlock("floor_marking_yellow_lane",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_WHITE_LANE_CROSS = registerBlock("floor_marking_white_lane_cross",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");
    public static final DeferredBlock<Block> FLOOR_MARKING_EXIT = registerBlock("floor_marking_exit",
            properties -> new MarkingFloor(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.floormarkingbasic");

    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_0 = registerBlock("wall_marking_number_0",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_1 = registerBlock("wall_marking_number_1",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_2 = registerBlock("wall_marking_number_2",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_3 = registerBlock("wall_marking_number_3",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_4 = registerBlock("wall_marking_number_4",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_5 = registerBlock("wall_marking_number_5",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_6 = registerBlock("wall_marking_number_6",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_7 = registerBlock("wall_marking_number_7",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_8 = registerBlock("wall_marking_number_8",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_9 = registerBlock("wall_marking_number_9",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_DASH = registerBlock("wall_marking_number_dash",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_NO = registerBlock("wall_marking_number_no",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");

    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_NUMERO = registerBlock("wall_marking_number_numero",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_PERIOD = registerBlock("wall_marking_number_period",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_NUMBER_COMMA = registerBlock("wall_marking_number_comma",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");


    public static final DeferredBlock<Block> WALL_MARKING_ARROWLEFT = registerBlock("wall_marking_arrowleft",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_ARROWRIGHT = registerBlock("wall_marking_arrowright",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_EXIT = registerBlock("wall_marking_exit",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_HAZARDLINE_LEFT = registerBlock("wall_marking_hazardline_left",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_HAZARDLINE_RIGHT = registerBlock("wall_marking_hazardline_right",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");

    public static final DeferredBlock<Block> WALL_MARKING_HAZARD_DIAMOND = registerBlock("wall_marking_hazard_diamond",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_diamond");

    public static final DeferredBlock<Block> WALL_MARKING_EXCLAMATION_MARK = registerBlock("wall_marking_exclamation_mark",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");

    public static final DeferredBlock<Block> WALL_MARKING_QUESTION_MARK = registerBlock("wall_marking_question_mark",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");


    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_CHEMICAL = registerBlock("wall_marking_symbol_chemical",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_ELECTRIC = registerBlock("wall_marking_symbol_electric",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_FLUID = registerBlock("wall_marking_symbol_fluid",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_FROST = registerBlock("wall_marking_symbol_frost",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_FIRE = registerBlock("wall_marking_symbol_fire",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_GEARS = registerBlock("wall_marking_symbol_gears",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_LASER = registerBlock("wall_marking_symbol_laser",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_MAGIC = registerBlock("wall_marking_symbol_magic",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_MOB = registerBlock("wall_marking_symbol_mob",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_PINCH = registerBlock("wall_marking_symbol_pinch",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_PRODUCTION = registerBlock("wall_marking_symbol_production",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_RADIATION = registerBlock("wall_marking_symbol_radiation",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock <Block> WALL_MARKING_SYMBOL_STORAGE = registerBlock("wall_marking_symbol_storage",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");

    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_CHEMICAL = registerBlock("wall_marking_symbol_yellow_chemical",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_ELECTRIC = registerBlock("wall_marking_symbol_yellow_electric",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_FLUID = registerBlock("wall_marking_symbol_yellow_fluid",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_FROST = registerBlock("wall_marking_symbol_yellow_frost",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_FIRE = registerBlock("wall_marking_symbol_yellow_fire",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_GEARS = registerBlock("wall_marking_symbol_yellow_gears",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_LASER = registerBlock("wall_marking_symbol_yellow_laser",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_MAGIC = registerBlock("wall_marking_symbol_yellow_magic",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_MOB = registerBlock("wall_marking_symbol_yellow_mob",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_PINCH = registerBlock("wall_marking_symbol_yellow_pinch",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_PRODUCTION = registerBlock("wall_marking_symbol_yellow_production",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_RADIATION = registerBlock("wall_marking_symbol_yellow_radiation",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");
    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_YELLOW_STORAGE = registerBlock("wall_marking_symbol_yellow_storage",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");



    public static final DeferredBlock<Block> WALL_MARKING_SYMBOL_JEO = registerBlock("wall_marking_symbol_jeo",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_jeo");

    public static final DeferredBlock<Block> WALL_MARKING_WARNING_DANGER = registerBlock("wall_marking_warning_danger",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_basic");

    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_EU = registerBlock("wall_marking_voltage_eu",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_EV = registerBlock("wall_marking_voltage_ev",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_FE = registerBlock("wall_marking_voltage_fe",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_HV = registerBlock("wall_marking_voltage_hv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_IV = registerBlock("wall_marking_voltage_iv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_LUV = registerBlock("wall_marking_voltage_luv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_LV = registerBlock("wall_marking_voltage_lv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_MAX = registerBlock("wall_marking_voltage_max",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_MV = registerBlock("wall_marking_voltage_mv",            properties -> new MarkingWall(properties
            .sound(SoundType.WOOL)
            .noOcclusion()
            .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_PERT = registerBlock("wall_marking_voltage_pert",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_RF = registerBlock("wall_marking_voltage_rf",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UEV = registerBlock("wall_marking_voltage_uev",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UHV = registerBlock("wall_marking_voltage_uhv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UIV = registerBlock("wall_marking_voltage_uiv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UMV = registerBlock("wall_marking_voltage_umv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UV = registerBlock("wall_marking_voltage_uv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_UXV = registerBlock("wall_marking_voltage_uxv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");
    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_ZPM = registerBlock("wall_marking_voltage_zpm",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");

    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_ULV = registerBlock("wall_marking_voltage_ulv",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");

    public static final DeferredBlock<Block> WALL_MARKING_VOLTAGE_STEAM = registerBlock("wall_marking_voltage_steam",
            properties -> new MarkingWall(properties
                    .sound(SoundType.WOOL)
                    .noOcclusion()
                    .noCollision()),"tooltip.ags_modernmarkings.wallmarking_power");







    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, String toolTipKey) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn, toolTipKey);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, String tooltipKey) {
        ModItems.ITEMS.registerItem(name,
        properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix())
        {
            @Override
            public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag)
            {
                tooltipAdder.accept(Component.translatable(tooltipKey));
                super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
            }
        });
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }



}

