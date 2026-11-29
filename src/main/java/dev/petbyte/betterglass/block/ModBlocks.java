// ******************************************************** //
// This code will be largely rewritten to make use of      //
// upcoming helper methods & Minecraft 26.2's new features //
// in Better Glass v1.2.0. I promise to deal with the mess.//
// (i've never broken a promise, have i? (don't check))    //
// ******************************************************* //

package dev.petbyte.betterglass.block;

import dev.petbyte.betterglass.BetterGlass;
import dev.petbyte.betterglass.glasscutter.GlasscutterBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ModBlocks {
    private static BlockBehaviour.Properties glassProperties() {
        return BlockBehaviour.Properties.of()
                .strength(0.3F)
                .sound(BlockSoundSets.GLASS)
                .instrument(NoteBlockInstrument.HAT)
                .noOcclusion()
                .isValidSpawn(Blocks::never)
                .isRedstoneConductor(Blocks::never)
                .isSuffocating(Blocks::never);
    }

    private static BlockBehaviour.Properties glassPaneProperties() {
        return BlockBehaviour.Properties.of()
                .strength(0.3F)
                .sound(BlockSoundSets.GLASS)
                .instrument(NoteBlockInstrument.HAT)
                .noOcclusion();
    }

    public static final List<DyeColor> DYE_ORDER = List.of(
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    );

    private static final Map<DyeColor, MapColor> DYE_COLOR_TO_MAP_COLOR = Map.ofEntries(
            Map.entry(DyeColor.WHITE, MapColor.SNOW),
            Map.entry(DyeColor.LIGHT_GRAY, MapColor.COLOR_LIGHT_GRAY),
            Map.entry(DyeColor.GRAY, MapColor.COLOR_GRAY),
            Map.entry(DyeColor.BLACK, MapColor.COLOR_BLACK),
            Map.entry(DyeColor.BROWN, MapColor.COLOR_BROWN),
            Map.entry(DyeColor.RED, MapColor.COLOR_RED),
            Map.entry(DyeColor.ORANGE, MapColor.COLOR_ORANGE),
            Map.entry(DyeColor.YELLOW, MapColor.COLOR_YELLOW),
            Map.entry(DyeColor.LIME, MapColor.COLOR_LIGHT_GREEN),
            Map.entry(DyeColor.GREEN, MapColor.COLOR_GREEN),
            Map.entry(DyeColor.CYAN, MapColor.COLOR_CYAN),
            Map.entry(DyeColor.LIGHT_BLUE, MapColor.COLOR_LIGHT_BLUE),
            Map.entry(DyeColor.BLUE, MapColor.COLOR_BLUE),
            Map.entry(DyeColor.PURPLE, MapColor.COLOR_PURPLE),
            Map.entry(DyeColor.MAGENTA, MapColor.COLOR_MAGENTA),
            Map.entry(DyeColor.PINK, MapColor.COLOR_PINK)
    );

    public static final Block TINTED_GLASS_PANE = registerTintedGlassPane("tinted_glass_pane", MapColor.COLOR_GRAY);

    public static final Block CLEAR_GLASS = registerGlassBlock("clear_glass", MapColor.NONE);
    public static final Block SCRATCHED_GLASS = registerGlassBlock("scratched_glass", MapColor.NONE);
    public static final Block CLEAR_TINTED_GLASS = registerTintedGlassBlock("clear_tinted_glass", MapColor.COLOR_GRAY);
    public static final Block SCRATCHED_TINTED_GLASS = registerTintedGlassBlock("scratched_tinted_glass", MapColor.COLOR_GRAY);

    public static final Block CLEAR_GLASS_PANE = registerIronBarsBlock("clear_glass_pane", MapColor.NONE);
    public static final Block SCRATCHED_GLASS_PANE = registerIronBarsBlock("scratched_glass_pane", MapColor.NONE);
    public static final Block CLEAR_TINTED_GLASS_PANE = registerTintedGlassPane("clear_tinted_glass_pane", MapColor.COLOR_GRAY);
    public static final Block SCRATCHED_TINTED_GLASS_PANE = registerTintedGlassPane("scratched_tinted_glass_pane", MapColor.COLOR_GRAY);

    public static final List<Block> BETTER_GLASS_NORMAL_BLOCKS = new ArrayList<>(List.of(
            CLEAR_GLASS, SCRATCHED_GLASS, CLEAR_TINTED_GLASS, SCRATCHED_TINTED_GLASS
    ));

    public static final List<Block> BETTER_GLASS_NORMAL_PANES = new ArrayList<>(List.of(
            CLEAR_GLASS_PANE, SCRATCHED_GLASS_PANE, CLEAR_TINTED_GLASS_PANE, SCRATCHED_TINTED_GLASS_PANE
    ));

    public static final List<Block> BETTER_GLASS_NORMAL_ALL = new ArrayList<>();

    public static final Map<DyeColor, Block> COLORED_CLEAR_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_CLEAR_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_CLEAR_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_CLEAR_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_SCRATCHED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_SCRATCHED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_SCRATCHED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_SCRATCHED_GLASS_PANE = new LinkedHashMap<>();

    public static final Map<DyeColor, Block> COLORED_VANILLA_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_VANILLA_GLASS_PANE = new LinkedHashMap<>();


    public static final Map<DyeColor, Block> COLORED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_CLEAR_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_CLEAR_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_CLEAR_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_CLEAR_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_SCRATCHED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> COLORED_SCRATCHED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_SCRATCHED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> STAINED_SCRATCHED_TINTED_GLASS_PANE = new LinkedHashMap<>();

    public static final List<String> CHISEL_MOTIFS = new ArrayList<>(List.of(
            "500_downloads"
    ));

    public static final List<Block> ALL_CHISELED_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_GLASS_PANE = new LinkedHashMap<>();
    public static final List<Block> ALL_CHISELED_CLEAR_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_CLEAR_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_CLEAR_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_CLEAR_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_CLEAR_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_CLEAR_GLASS_PANE = new LinkedHashMap<>();
    public static final List<Block> ALL_CHISELED_SCRATCHED_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_SCRATCHED_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_SCRATCHED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_SCRATCHED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_SCRATCHED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_SCRATCHED_GLASS_PANE = new LinkedHashMap<>();



    public static final List<Block> ALL_CHISELED_TINTED_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_TINTED_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final List<Block> ALL_CHISELED_CLEAR_TINTED_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_CLEAR_TINTED_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final List<Block> ALL_CHISELED_SCRATCHED_TINTED_GLASS = new ArrayList<>();
    public static final List<Block> ALL_CHISELED_SCRATCHED_TINTED_GLASS_PANE = new ArrayList<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS_PANE = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS = new LinkedHashMap<>();
    public static final Map<DyeColor, Block> ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS_PANE = new LinkedHashMap<>();

    public static final List<Block> BETTER_GLASS_CHISELED_BLOCKS = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_CHISELED_PANES = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_CHISELED_ALL = new ArrayList<>();

    public static final List<String> PATTERN_MOTIFS = new ArrayList<>(List.of(
    /*Normal*/        "checkerboard", "null",
    /*Pride A-Z*/     "agender", "androgyne", "aroace", "aromantic", "asexual", "asexual_new", "bigender", "bisexual",
                      "demiboy", "demigender", "demigirl", "demiromantic", "demisexual", "genderfluid", "genderqueer",
                      "intersex", "lesbian", "mlm", "neutrois", "nonbinary", "omnisexual", "pansexual", "philadelphia_pride",
                      "polyamory", "polyamory_new", "polygender", "polysexual", "progress", "rainbow", "transfem", "transgender",
                      "transmasc"
    ));

    private static final Map<String, MapColor> PATTERN_TO_MAP_COLOR = Map.ofEntries(
            Map.entry("checkerboard", MapColor.SNOW),
            Map.entry("null", MapColor.COLOR_MAGENTA),

            Map.entry("agender", MapColor.GRASS),
            Map.entry("androgyne", MapColor.DIAMOND),
            Map.entry("aroace", MapColor.COLOR_ORANGE),
            Map.entry("aromantic", MapColor.PLANT),
            Map.entry("asexual", MapColor.COLOR_PURPLE),
            Map.entry("asexual_new", MapColor.GOLD),
            Map.entry("bigender", MapColor.COLOR_PINK),
            Map.entry("bisexual", MapColor.COLOR_PURPLE),
            Map.entry("demiboy", MapColor.DIAMOND),
            Map.entry("demigender", MapColor.GOLD),
            Map.entry("demigirl", MapColor.CRIMSON_STEM),
            Map.entry("demiromantic", MapColor.PLANT),
            Map.entry("demisexual", MapColor.COLOR_PURPLE),
            Map.entry("genderfluid", MapColor.COLOR_MAGENTA),
            Map.entry("genderqueer", MapColor.TERRACOTTA_MAGENTA),
            Map.entry("intersex", MapColor.COLOR_YELLOW),
            Map.entry("lesbian", MapColor.COLOR_ORANGE),
            Map.entry("mlm", MapColor.LAPIS),
            Map.entry("neutrois", MapColor.GRASS),
            Map.entry("nonbinary", MapColor.COLOR_PURPLE),
            Map.entry("omnisexual", MapColor.WARPED_HYPHAE),
            Map.entry("pansexual", MapColor.COLOR_PINK),
            Map.entry("philadelphia_pride", MapColor.TERRACOTTA_GRAY),
            Map.entry("polyamory", MapColor.COLOR_RED),
            Map.entry("polyamory_new", MapColor.COLOR_RED),
            Map.entry("polygender", MapColor.TERRACOTTA_PINK),
            Map.entry("polysexual", MapColor.COLOR_LIGHT_GREEN),
            Map.entry("progress", MapColor.DIAMOND),
            Map.entry("rainbow", MapColor.FIRE),
            Map.entry("transfem", MapColor.COLOR_PINK),
            Map.entry("transgender", MapColor.SNOW),
            Map.entry("transmasc", MapColor.DIAMOND)
    );

    public static final Map<String, Block> PATTERNED_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_GLASS_PANES =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_CLEAR_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_CLEAR_GLASS_PANES =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_SCRATCHED_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_SCRATCHED_GLASS_PANES =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_TINTED_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_TINTED_GLASS_PANES =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_CLEAR_TINTED_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_CLEAR_TINTED_GLASS_PANES =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_SCRATCHED_TINTED_GLASS_BLOCKS =  new LinkedHashMap<>();
    public static final Map<String, Block> PATTERNED_SCRATCHED_TINTED_GLASS_PANES =  new LinkedHashMap<>();

    public static final List<Block> BETTER_GLASS_PATTERNED_BLOCKS = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_PATTERNED_PANES = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_PATTERNED_ALL = new ArrayList<>();

    public static final List<Block> BETTER_GLASS_BLOCKS = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_PANES = new ArrayList<>();
    public static final List<Block> BETTER_GLASS_ALL = new ArrayList<>();

    static {
        for (String motif : CHISEL_MOTIFS) {
            ALL_CHISELED_GLASS.add(registerGlassBlock("%s_chiseled_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }

            ALL_CHISELED_CLEAR_GLASS.add(registerGlassBlock("%s_chiseled_clear_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_CLEAR_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_clear_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_CLEAR_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_clear_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_CLEAR_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_clear_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_CLEAR_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_clear_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_CLEAR_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_clear_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }

            ALL_CHISELED_SCRATCHED_GLASS.add(registerGlassBlock("%s_chiseled_scratched_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_SCRATCHED_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_scratched_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_SCRATCHED_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_scratched_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_SCRATCHED_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_scratched_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_SCRATCHED_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_scratched_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_SCRATCHED_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_scratched_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }



            ALL_CHISELED_TINTED_GLASS.add(registerGlassBlock("%s_chiseled_tinted_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_TINTED_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_tinted_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_TINTED_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_TINTED_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }

            ALL_CHISELED_CLEAR_TINTED_GLASS.add(registerGlassBlock("%s_chiseled_clear_tinted_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_CLEAR_TINTED_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_clear_tinted_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_clear_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_clear_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_clear_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_clear_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }

            ALL_CHISELED_SCRATCHED_TINTED_GLASS.add(registerGlassBlock("%s_chiseled_scratched_tinted_glass".formatted(motif), MapColor.NONE));
            ALL_CHISELED_SCRATCHED_TINTED_GLASS_PANE.add(registerIronBarsBlock("%s_chiseled_scratched_tinted_glass_pane".formatted(motif), MapColor.NONE));
            for (DyeColor color : DYE_ORDER) {
                ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS.put(color, registerGlassBlock("%s_colored_%s_chiseled_scratched_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_colored_%s_chiseled_scratched_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS.put(color, registerGlassBlock("%s_stained_%s_chiseled_scratched_tinted_glass".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
                ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS_PANE.put(color, registerIronBarsBlock("%s_stained_%s_chiseled_scratched_tinted_glass_pane".formatted(color.getName(), motif), DYE_COLOR_TO_MAP_COLOR.get(color)));
            }
        }

        for (DyeColor color : DYE_ORDER) {
            COLORED_CLEAR_GLASS.put(color, registerGlassBlock(color.getName() + "_colored_clear_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_CLEAR_GLASS_PANE.put(color, registerIronBarsBlock(color.getName() + "_colored_clear_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_CLEAR_GLASS.put(color, registerGlassBlock(color.getName() + "_stained_clear_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_CLEAR_GLASS_PANE.put(color, registerIronBarsBlock(color.getName() + "_stained_clear_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_SCRATCHED_GLASS.put(color, registerGlassBlock(color.getName() + "_colored_scratched_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_SCRATCHED_GLASS_PANE.put(color, registerIronBarsBlock(color.getName() + "_colored_scratched_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_SCRATCHED_GLASS.put(color, registerGlassBlock(color.getName() + "_stained_scratched_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_SCRATCHED_GLASS_PANE.put(color, registerIronBarsBlock(color.getName() + "_stained_scratched_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));

            COLORED_VANILLA_GLASS.put(color, registerGlassBlock(color.getName() + "_colored_vanilla_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_VANILLA_GLASS_PANE.put(color, registerIronBarsBlock(color.getName() + "_colored_vanilla_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));


            COLORED_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_colored_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_colored_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_stained_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_stained_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_CLEAR_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_colored_clear_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_CLEAR_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_colored_clear_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_CLEAR_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_stained_clear_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_CLEAR_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_stained_clear_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_SCRATCHED_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_colored_scratched_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            COLORED_SCRATCHED_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_colored_scratched_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_SCRATCHED_TINTED_GLASS.put(color, registerTintedGlassBlock(color.getName() + "_stained_scratched_tinted_glass", DYE_COLOR_TO_MAP_COLOR.get(color)));
            STAINED_SCRATCHED_TINTED_GLASS_PANE.put(color, registerTintedGlassPane(color.getName() + "_stained_scratched_tinted_glass_pane", DYE_COLOR_TO_MAP_COLOR.get(color)));
        }

        for (String motif : PATTERN_MOTIFS) {
            PATTERNED_GLASS_BLOCKS.put(motif, registerGlassBlock("%s_patterned_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_GLASS_PANES.put(motif, registerIronBarsBlock("%s_patterned_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_CLEAR_GLASS_BLOCKS.put(motif, registerGlassBlock("%s_patterned_clear_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_CLEAR_GLASS_PANES.put(motif, registerIronBarsBlock("%s_patterned_clear_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_SCRATCHED_GLASS_BLOCKS.put(motif, registerGlassBlock("%s_patterned_scratched_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_SCRATCHED_GLASS_PANES.put(motif, registerIronBarsBlock("%s_patterned_scratched_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));

            PATTERNED_TINTED_GLASS_BLOCKS.put(motif, registerTintedGlassBlock("%s_patterned_tinted_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_TINTED_GLASS_PANES.put(motif, registerTintedGlassPane("%s_patterned_tinted_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_CLEAR_TINTED_GLASS_BLOCKS.put(motif, registerTintedGlassBlock("%s_patterned_clear_tinted_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_CLEAR_TINTED_GLASS_PANES.put(motif, registerTintedGlassPane("%s_patterned_clear_tinted_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_SCRATCHED_TINTED_GLASS_BLOCKS.put(motif, registerTintedGlassBlock("%s_patterned_scratched_tinted_glass".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));
            PATTERNED_SCRATCHED_TINTED_GLASS_PANES.put(motif, registerTintedGlassPane("%s_patterned_scratched_tinted_glass_pane".formatted(motif), PATTERN_TO_MAP_COLOR.get(motif)));

            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_GLASS_PANES.get(motif));
            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_CLEAR_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_CLEAR_GLASS_PANES.get(motif));
            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_SCRATCHED_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_SCRATCHED_GLASS_PANES.get(motif));

            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_TINTED_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_TINTED_GLASS_PANES.get(motif));
            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_CLEAR_TINTED_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_CLEAR_TINTED_GLASS_PANES.get(motif));
            BETTER_GLASS_PATTERNED_BLOCKS.add(PATTERNED_SCRATCHED_TINTED_GLASS_BLOCKS.get(motif));
            BETTER_GLASS_PATTERNED_PANES.add(PATTERNED_SCRATCHED_TINTED_GLASS_PANES.get(motif));
        }

        BETTER_GLASS_PANES.add(TINTED_GLASS_PANE);

        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_CLEAR_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(STAINED_CLEAR_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_SCRATCHED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(STAINED_SCRATCHED_GLASS.values());

        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_VANILLA_GLASS.values());

        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_CLEAR_TINTED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(STAINED_CLEAR_TINTED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_SCRATCHED_TINTED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(STAINED_SCRATCHED_TINTED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(COLORED_TINTED_GLASS.values());
        BETTER_GLASS_NORMAL_BLOCKS.addAll(STAINED_TINTED_GLASS.values());


        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_CLEAR_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(STAINED_CLEAR_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_SCRATCHED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(STAINED_SCRATCHED_GLASS_PANE.values());

        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_VANILLA_GLASS_PANE.values());

        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_CLEAR_TINTED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(STAINED_CLEAR_TINTED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_SCRATCHED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(STAINED_SCRATCHED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(COLORED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_NORMAL_PANES.addAll(STAINED_TINTED_GLASS_PANE.values());


        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_CLEAR_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_CLEAR_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_CLEAR_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_SCRATCHED_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_SCRATCHED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_SCRATCHED_GLASS.values());

        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_CLEAR_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_CLEAR_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_CLEAR_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_SCRATCHED_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_SCRATCHED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_SCRATCHED_GLASS_PANE.values());


        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_TINTED_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_TINTED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_TINTED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_CLEAR_TINTED_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_CHISELED_SCRATCHED_TINTED_GLASS);
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS.values());
        BETTER_GLASS_CHISELED_BLOCKS.addAll(ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS.values());

        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_TINTED_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_CLEAR_TINTED_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_CLEAR_TINTED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_CLEAR_TINTED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_CHISELED_SCRATCHED_TINTED_GLASS_PANE);
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_COLORED_CHISELED_SCRATCHED_TINTED_GLASS_PANE.values());
        BETTER_GLASS_CHISELED_PANES.addAll(ALL_STAINED_CHISELED_SCRATCHED_TINTED_GLASS_PANE.values());

        BETTER_GLASS_NORMAL_ALL.addAll(BETTER_GLASS_NORMAL_BLOCKS);
        BETTER_GLASS_NORMAL_ALL.addAll(BETTER_GLASS_NORMAL_PANES);

        BETTER_GLASS_CHISELED_ALL.addAll(BETTER_GLASS_CHISELED_BLOCKS);
        BETTER_GLASS_CHISELED_ALL.addAll(BETTER_GLASS_CHISELED_PANES);

        BETTER_GLASS_PATTERNED_ALL.addAll(BETTER_GLASS_PATTERNED_BLOCKS);
        BETTER_GLASS_PATTERNED_ALL.addAll(BETTER_GLASS_PATTERNED_PANES);

        BETTER_GLASS_BLOCKS.addAll(BETTER_GLASS_NORMAL_BLOCKS);
        BETTER_GLASS_PANES.addAll(BETTER_GLASS_NORMAL_PANES);

        BETTER_GLASS_BLOCKS.addAll(BETTER_GLASS_CHISELED_BLOCKS);
        BETTER_GLASS_PANES.addAll(BETTER_GLASS_CHISELED_PANES);

        BETTER_GLASS_BLOCKS.addAll(BETTER_GLASS_PATTERNED_BLOCKS);
        BETTER_GLASS_PANES.addAll(BETTER_GLASS_PATTERNED_PANES);

        BETTER_GLASS_ALL.addAll(BETTER_GLASS_BLOCKS);
        BETTER_GLASS_ALL.addAll(BETTER_GLASS_PANES);
    }

    public static final Block GLASSCUTTER = registerGlasscutter();

    public static Block registerGlasscutter() {
        Block toRegister = new GlasscutterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONECUTTER)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, "glasscutter"))));
        registerBlockItem("glasscutter", toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, "glasscutter"), toRegister);
    }

    private static Block registerGlassBlock(String name, MapColor mapColor) {
        Block toRegister = new TransparentBlock(glassProperties().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name))).mapColor(mapColor));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name), toRegister);
    }

    private static Block registerIronBarsBlock(String name, MapColor mapColor) {
        Block toRegister = new IronBarsBlock(glassPaneProperties().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name))).mapColor(mapColor));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name), toRegister);
    }

    private static Block registerTintedGlassBlock(String name, MapColor mapColor) {
        Block toRegister = new TintedGlassBlock(glassProperties().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name))).mapColor(mapColor));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name), toRegister);
    }

    private static Block registerTintedGlassPane(String name, MapColor mapColor) {
        Block toRegister = new TintedGlassPaneBlock(glassPaneProperties().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name))).mapColor(mapColor));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name),
                new BlockItem(block, new Item.Properties()
                        .useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BetterGlass.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        BetterGlass.LOGGER.info("Registering Mod Blocks for %s".formatted(BetterGlass.MOD_ID));

        for (Block block : BETTER_GLASS_ALL) {
            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register(output -> output.accept(block));
        }

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> output.insertAfter(Items.STONECUTTER, GLASSCUTTER));
    }
}