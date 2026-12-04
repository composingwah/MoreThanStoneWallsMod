package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.SWItems;
import winterstern.stonewall.init.registry.SWCreativeTabs;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

public class StonewallDeDELanguageProvider extends LanguageProvider {
    public StonewallDeDELanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "de_de");
    }

    public static Boolean isFeminine(String string) {
        return string.endsWith("stufe")
                || string.endsWith("treppe")
                || string.endsWith("mauer")
                || string.endsWith("tür")
                || string.endsWith("druckplatte")
                || string.endsWith("säule")
                || string.endsWith("scheibe")
                || string.endsWith("lampe")
                || string.endsWith("kreide")
                || string.endsWith("knospe")
                || string.endsWith("scherbe");
    }

    public static Boolean isNeutrum(String string) {
        return string.endsWith("zauntor")
                || string.endsWith("gitter")
                || string.endsWith("mosaik");
    }

    public static Boolean isPlural(String string) {
        if (isFeminine(string) || isNeutrum(string)) {
            return false;
        } else return string.endsWith("ziegel")
                || string.endsWith("fliesen");
    }

    protected Iterable<Block> getKnownBlocks() { // gets every new block from Stonewall
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Iterable<Item> getKnownItems() { // gets every new item from Stonewall
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    public static String translateString(String input) { // Translates the input to a reasonable output bit by bit
        String replaced = input.replace('_', ' ');
        String reformatted = "";
        String translatedtype = "";
        String translatedvariant = "";
        String translatedmaterial = "";
        String translatedqualifier = "";
        String translated = "";

        if (replaced.contains("item")) {
            reformatted = replaced.replace("item.stonewall.", "");
        } else if (replaced.contains("block")) {
            reformatted = replaced.replace("block.stonewall.", "");
        } else {
            reformatted = replaced;
        }

        if (reformatted.contains("wall")) {
            translatedtype = reformatted.replace(" wall", "mauer");
        } else if (reformatted.contains("slab")) {
            translatedtype = reformatted.replace(" slab", "stufe");
        } else if (reformatted.contains("stairs")) {
            translatedtype = reformatted.replace(" stairs", "treppe");
        } else if (reformatted.contains("button")) {
            translatedtype = reformatted.replace(" button", "knopf");
        } else if (reformatted.contains("pressure plate")) {
            translatedtype = reformatted.replace(" pressure plate", "druckplatte");
        } else if (reformatted.contains("trapdoor")) {
            translatedtype = reformatted.replace(" trapdoor", "falltür");
        } else if (reformatted.contains("door")) {
            translatedtype = reformatted.replace(" door", "tür");
        } else if (reformatted.contains("fence gate")) {
            translatedtype = reformatted.replace(" fence gate", "zauntor");
        } else if (reformatted.contains("fence")) {
            translatedtype = reformatted.replace(" fence", "zaun");
        } else if (reformatted.contains("block")) {
            translatedtype = reformatted.replace(" block", "block");
        } else if (reformatted.contains("pillar")) {
            translatedtype = reformatted.replace(" pillar", "säule");
        } else if (reformatted.contains("ore")) {
            translatedtype = reformatted.replace(" ore", "erz");
        } else {
            translatedtype = reformatted;
        }

        if (translatedtype.contains("cobbled ")) {
            translatedvariant = translatedtype.replace("cobbled ", "bruch");
        } else if (translatedtype.contains("cobble")) {
            translatedvariant = translatedtype.replace("cobble", "bruch");
        } else if (translatedtype.contains(" adorned bricks")) {
            translatedvariant = translatedtype.replace(" adorned bricks", "verzierte ziegel");
        } else if (translatedtype.contains(" adorned brick")) {
            translatedvariant = translatedtype.replace(" adorned brick", "verzierte ziegel");
        } else if (translatedtype.contains(" bricks") && !translatedtype.contains(" brickstufe")) {
            translatedvariant = translatedtype.replace(" bricks", "ziegel");
        } else if (translatedtype.contains(" brick")) {
            translatedvariant = translatedtype.replace(" brick", "ziegel");
        } else if (translatedtype.contains("bricks") && !translatedtype.contains(" brickstufe")) {
            translatedvariant = translatedtype.replace("bricks", "ziegelsteine");
        } else if (translatedtype.contains("brick")) {
            translatedvariant = translatedtype.replace("brick", "ziegelstein");
        } else if (translatedtype.contains(" tiles") && !translatedtype.contains("stufe")) {
            translatedvariant = translatedtype.replace(" tiles", "fliesen");
        } else if (translatedtype.contains(" tile")) {
            translatedvariant = translatedtype.replace(" tile", "fliesen");
        } else if (translatedtype.contains(" mosaic")) {
            translatedvariant = translatedtype.replace(" mosaic", "mosaik");
        } else {
            translatedvariant = translatedtype;
        }

        if (translatedvariant.contains("citrine")) {
            if (translatedvariant.contains("budding citrine")) {
                translatedmaterial = translatedvariant.replace("budding citrine", "Citrinknospenblock");
            } else if (translatedvariant.contains("citrine bud")) {
                translatedmaterial = translatedvariant.replace("citrine bud", "citrinknospe");
            } else if (translatedvariant.contains("citrine cluster")) {
                translatedmaterial = translatedvariant.replace("citrine cluster", "citrinhaufen");
            } else if (translatedvariant.contains("citrine shard")) {
                translatedmaterial = translatedvariant.replace("citrine shard", "citrinscherbe");
            } else {
                translatedmaterial = translatedvariant.replace("citrine", "citrin");
            }
        } else if (translatedvariant.contains("raw gold")) {
            translatedmaterial = translatedvariant.replace("raw gold", "rohgold");
        } else if (translatedvariant.contains("gold")) {
            translatedmaterial = translatedvariant.replace("gold", "gold");
        } else if (translatedvariant.contains("raw copper")) {
            translatedmaterial = translatedvariant.replace("raw copper", "rohkupfer");
        } else if (translatedvariant.contains("copper")) {
            translatedmaterial = translatedvariant.replace("copper", "kupfer");
        } else if (translatedvariant.contains("raw iron")) {
            translatedmaterial = translatedvariant.replace("raw iron", "roheisen");
        } else if (translatedvariant.contains("iron")) {
            translatedmaterial = translatedvariant.replace("iron", "eisen");
        } else if (translatedvariant.contains("raw emerald")) {
            translatedmaterial = translatedvariant.replace("raw emerald", "rohsmaragd");
        } else if (translatedvariant.contains("emerald")) {
            if (translatedvariant.contains("budding emerald")) {
                translatedmaterial = translatedvariant.replace("budding emerald", "smaragdknospenblock");
            } else if (translatedvariant.contains("emerald bud")) {
                translatedmaterial = translatedvariant.replace("emerald bud", "smaragdknospe");
            } else if (translatedvariant.contains("emerald cluster")) {
                translatedmaterial = translatedvariant.replace("emerald cluster", "smaragdhaufen");
            } else {
                translatedmaterial = translatedvariant.replace("emerald", "smaragd");
            }
        } else if (translatedvariant.contains("diamond")) {
            translatedmaterial = translatedvariant.replace("diamond", "diamant");
        } else if (translatedvariant.contains("glowstone")) {
            translatedmaterial = translatedvariant.replace("glowstone", "leuchtstein");
        } else if (translatedvariant.contains("bone")) {
            translatedmaterial = translatedvariant.replace("bone", "knochen");
        } else if (translatedvariant.contains("crying obsidian")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("crying obsidian", "weinende obsidian");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("crying obsidian", "weinendes obsidian");
            } else {
                translatedmaterial = translatedvariant.replace("crying obsidian", "weinender obsidian");
            }
        } else if (translatedvariant.contains("coal")) {
            if (translatedvariant.contains("coalerz")) {
                translatedmaterial = translatedvariant.replace("coalerz", "steinkohle");
            } else {
                translatedmaterial = translatedvariant.replace("coal", "kohle");
            }
        } else if (translatedvariant.contains("packed snow")) {
            translatedmaterial = translatedvariant.replace("packed snow", "firn");
        } else if (translatedvariant.contains("snow")) {
            translatedmaterial = translatedvariant.replace("snow", "schnee");
        } else if (translatedvariant.contains("blue ice")) {
            translatedmaterial = translatedvariant.replace("blue ice", "blaueis");
        } else if (translatedvariant.contains("packed ice")) {
            translatedmaterial = translatedvariant.replace("packed ice", "packeis");
        } else if (translatedvariant.contains("redstone") && !translatedvariant.contains("lamp")) {
            translatedmaterial = translatedvariant.replace("redstone", "redstone -");
        } else if (translatedvariant.contains("lapis")) {
            translatedmaterial = translatedvariant.replace("lapis", "lapislazuli");
        } else if (translatedvariant.contains("malachite")) {
            translatedmaterial = translatedvariant.replace("malachite", "malachit");
        } else if (translatedvariant.contains("rose quartz")) {
            translatedmaterial = translatedvariant.replace("rose quartz", "rosenquarz");
        } else if (translatedvariant.contains("quartz")) {
            translatedmaterial = translatedvariant.replace("quartz", "quarz");
        } else if (translatedvariant.contains("red nether")) {
            translatedmaterial = translatedvariant.replace("red nether", "rote nether");
        } else if (translatedvariant.contains("resin")) {
            translatedmaterial = translatedvariant.replace("resin", "harz");
        } else if (translatedvariant.contains("dark prismarine")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("dark prismarine", "dunkle prismarin");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("dark prismarine", "dunkles prismarin");
            } else {
                translatedmaterial = translatedvariant.replace("dark prismarinen", "dunkler prismarin");
            }
        } else if (translatedvariant.contains("prismarine crystal")) {
            if (translatedvariant.contains("budding prismarine crystal")) {
                translatedmaterial = translatedvariant.replace("budding prismarine crystal", "prismarinkristallknospenblock");
            } else if (translatedvariant.contains("prismarine crystal bud")) {
                translatedmaterial = translatedvariant.replace("prismarine crystal bud", "prismarinkristallknospe");
            } else if (translatedvariant.contains("prismarine crystal cluster")) {
                translatedmaterial = translatedvariant.replace("prismarine crystal cluster", "prismarinkristallhaufen");
            } else {
                translatedmaterial = translatedvariant.replace("prismarine crystal", "prismarinkristall");
            }
        } else if (translatedvariant.contains("prismarine")) {
            translatedmaterial = translatedvariant.replace("prismarine", "prismarin");
        } else if (translatedvariant.contains("soul sandstone")) {
            translatedmaterial = translatedvariant.replace("soul sandstone", "seelensandstein");
        } else if (translatedvariant.contains("red sandstone")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("red sandstone", "rote sandstein");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("red sandstone", "rotes sandstein");
            } else {
                translatedmaterial = translatedvariant.replace("red sandstone", "roter sandstein");
            }
        } else if (translatedvariant.contains("black sandstone")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("black sandstone", "schwarze sandstein");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("black sandstone", "schwarzes sandstein");
            } else {
                translatedmaterial = translatedvariant.replace("black sandstone", "schwarzer sandstein");
            }
        } else if (translatedvariant.contains("orange sandstone")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("orange sandstone", "orangene sandstein");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("orange sandstone", "orangenes sandstein");
            } else {
                translatedmaterial = translatedvariant.replace("orange sandstone", "orangener sandstein");
            }
        } else if (translatedvariant.contains("white sandstone")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("white sandstone", "weiße sandstein");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("white sandstone", "weißes sandstein");
            } else {
                translatedmaterial = translatedvariant.replace("white sandstone", "weißer sandstein");
            }
        } else if (translatedvariant.contains("pink sandstone")) {
                translatedmaterial = translatedvariant.replace("pink sandstone", "rosa sandstein");
        } else if (translatedvariant.contains("sandstone")) {
            translatedmaterial = translatedvariant.replace("sandstone", "sandstein");
        } else if (translatedvariant.contains("brimstone")) {
            translatedmaterial = translatedvariant.replace("brimstone", "schwefel");
        } else if (translatedvariant.contains("fired mud")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("fired mud", "gebrannte schlamm");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("fired mud", "gebranntes schlamm");
            } else {
                translatedmaterial = translatedvariant.replace("fired mud", "gebrannter schlamm");
            }
        } else if (translatedvariant.contains("packed mud")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("packed mud", "feste schlamm");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("packed mud", "festes schlamm");
            } else {
                translatedmaterial = translatedvariant.replace("packed mud", "fester schlamm");
            }
        } else if (translatedvariant.contains("mud")) {
            translatedmaterial = translatedvariant.replace("mud", "schlamm");
        } else if (translatedvariant.contains("end stone")) {
            translatedmaterial = translatedvariant.replace("end stone", "endstein");
        } else if (translatedvariant.contains("calcite")) {
            translatedmaterial = translatedvariant.replace("calcite", "kalzit");
        } else if (translatedvariant.contains("dripstone")) {
            translatedmaterial = translatedvariant.replace("dripstone", "tropfstein");
        } else if (translatedvariant.contains("andesite")) {
            translatedmaterial = translatedvariant.replace("andesite", "andesit");
        } else if (translatedvariant.contains("diorite")) {
            translatedmaterial = translatedvariant.replace("diorite", "diorit");
        } else if (translatedvariant.contains("granite")) {
            translatedmaterial = translatedvariant.replace("granite", "granit");
        } else if (translatedvariant.contains("tuff")) {
            translatedmaterial = translatedvariant.replace("tuff", "tuffstein");
        } else if (translatedvariant.contains("gilded blackstone")) {
            if (isFeminine(translatedvariant) || isPlural(translatedvariant)) {
                translatedmaterial = translatedvariant.replace("gilded blackstone", "golddurchzogene schwarzstein");
            } else if (isNeutrum(translatedvariant)){
                translatedmaterial = translatedvariant.replace("gilded blackstone", "golddurchzogenes schwarzstein");
            } else {
                translatedmaterial = translatedvariant.replace("gilded blackstone", "golddurchzogener schwarzstein");
            }
        } else if (translatedvariant.contains("blackstone")) {
            translatedmaterial = translatedvariant.replace("blackstone", "schwarzstein");
        } else if (translatedvariant.contains("deepslate")) {
                translatedmaterial = translatedvariant.replace("deepslate", "tiefenschiefer");
        } else if (translatedvariant.contains("stone") && !translatedvariant.contains("redstone")) {
            translatedmaterial = translatedvariant.replace("stone", "stein");
        } else if (translatedvariant.contains("wool")) {
            translatedmaterial = translatedvariant.replace("wool", "woll");
        } else if (translatedvariant.contains("concrete")) {
            translatedmaterial = translatedvariant.replace("concrete", "beton");
        } else if (translatedvariant.contains("glazed terracotta")) {
            translatedmaterial = translatedvariant.replace("glazed terracotta", "glasierte Keramik");
        } else if (translatedvariant.contains("terracotta")) {
            translatedmaterial = translatedvariant.replace("terracotta", "keramik");
        } else if (translatedvariant.contains("glass pane")) {
            translatedmaterial = translatedvariant.replace("glass pane", "glasscheibe");
        } else if (translatedvariant.contains("glass")) {
            translatedmaterial = translatedvariant.replace("glass", "glas");
        } else if (translatedvariant.contains("lamp")) {
            if (translatedvariant.endsWith("lamp")) {
                translatedmaterial = translatedvariant.replace("lamp", "lampe");
            } else if (translatedvariant.contains("redstone lamp")) {
                translatedmaterial = translatedvariant.replace("redstone lamp", "redstone -lampen");
            } else {
                translatedmaterial = translatedvariant.replace("lamp", "lampen");
            }
        } else if (translatedvariant.contains("chalk")) {
            translatedmaterial = translatedvariant.replace("chalk", "kreide");
        } else if (translatedvariant.contains("argillite")) {
            translatedmaterial = translatedvariant.replace("argillite", "argillit");
        } else if (translatedvariant.contains("sulfur")) {
            translatedmaterial = translatedvariant.replace("sulfur", "schwefel");
        } else if (translatedvariant.contains("cinnabar")) {
            translatedmaterial = translatedvariant.replace("cinnabar", "zinnober");
        } else if (translatedvariant.contains("travertine")) {
            translatedmaterial = translatedvariant.replace("travertine", "kalktuff");
        } else if (translatedvariant.contains("chert")) {
            translatedmaterial = translatedvariant.replace("chert", "hornstein");
        } else {
            translatedmaterial = translatedvariant;
        }

        if (translatedmaterial.contains("mossy")) {
            if (translatedmaterial.contains("smooth")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("mossy smooth", "glatte bemooste");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("mossy smooth", "glattes bemoostes");
                } else {
                    translatedqualifier = translatedmaterial.replace("mossy smooth", "glatter bemooster");
                }
            } else if (translatedmaterial.contains("cut")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("mossy cut", "geschnittene bemooste");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("mossy cut", "geschnittenes bemoostes");
                } else {
                    translatedqualifier = translatedmaterial.replace("mossy cut", "geschnittener bemooster");
                }
            } else if (translatedmaterial.contains("polished")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("mossy polished", "polierte bemooste");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("mossy polished", "poliertes bemoostes");
                } else {
                    translatedqualifier = translatedmaterial.replace("mossy polished", "polierter bemooster");
                }
            } else {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("mossy", "bemooste");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("mossy", "bemoostes");
                } else {
                    translatedqualifier = translatedmaterial.replace("mossy", "bemooster");
                }
            }
        } else if (translatedmaterial.contains("cracked")) {
            if (translatedmaterial.contains("smooth")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("cracked smooth", "glatte rissige");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("cracked smooth", "glattes rissiges");
                } else {
                    translatedqualifier = translatedmaterial.replace("cracked smooth", "glatter rissiger");
                }
            } else if (translatedmaterial.contains("cut")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("cracked cut", "geschnittene rissige");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("cracked cut", "geschnittenes rissiges");
                } else {
                    translatedqualifier = translatedmaterial.replace("cracked cut", "geschnittener rissiger");
                }
            } else if (translatedmaterial.contains("polished")) {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("cracked polished", "polierte rissige");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("cracked polished", "poliertes rissiges");
                } else {
                    translatedqualifier = translatedmaterial.replace("cracked polished", "polierter rissiger");
                }
            } else {
                if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                    translatedqualifier = translatedmaterial.replace("cracked", "rissige");
                } else if (isNeutrum(translatedmaterial)){
                    translatedqualifier = translatedmaterial.replace("cracked", "rissiges");
                } else {
                    translatedqualifier = translatedmaterial.replace("cracked", "rissiger");
                }
            }
        } else if (translatedmaterial.contains("smooth")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("smooth", "glatte");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("smooth", "glattes");
            } else {
                translatedqualifier = translatedmaterial.replace("smooth", "glatter");
            }
        } else if (translatedmaterial.contains("cut")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("cut", "geschnittene");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("cut", "geschnittenes");
            } else {
                translatedqualifier = translatedmaterial.replace("cut", "geschnittener");
            }
        } else if (translatedmaterial.contains("polished")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("polished", "polierte");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("polished", "poliertes");
            } else {
                translatedqualifier = translatedmaterial.replace("polished", "polierter");
            }
        } else if (translatedmaterial.contains("erz") || translatedmaterial.contains("steinkohle")) {
            if (translatedmaterial.contains("deepslate ")) {
                translatedqualifier = translatedmaterial.replace("deepslate ", "tiefenschiefer -");
            } else if (translatedmaterial.contains("tuff ")) {
                translatedqualifier = translatedmaterial.replace("tuff ", "tuff -");
            } else if (translatedmaterial.contains("granite ")) {
                translatedqualifier = translatedmaterial.replace("granite ", "granit -");
            } else if (translatedmaterial.contains("diorite ")) {
                translatedqualifier = translatedmaterial.replace("diorite ", "diorit -");
            } else if (translatedmaterial.contains("andesite ")) {
                translatedqualifier = translatedmaterial.replace("andesite ", "andesit -");
            } else if (translatedmaterial.contains("dripstone ")) {
                translatedqualifier = translatedmaterial.replace("dripstone ", "tropfstein -");
            } else if (translatedmaterial.contains("calcite ")) {
                translatedqualifier = translatedmaterial.replace("calcite ", "kalzit -");
            } else if (translatedmaterial.contains("chalk ")) {
                translatedqualifier = translatedmaterial.replace("chalk ", "kreide -");
            } else if (translatedmaterial.contains("argillite ")) {
                translatedqualifier = translatedmaterial.replace("argillite ", "argillit -");
            } else if (translatedmaterial.contains("travertine ")) {
                translatedqualifier = translatedmaterial.replace("travertine ", "kalktuff -");
            } else if (translatedmaterial.contains("chert ")) {
                translatedqualifier = translatedmaterial.replace("chert ", "hornstein -");
            } else {
                translatedqualifier = translatedmaterial;
            }
        } else if (translatedmaterial.contains("horizontal")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("horizontal", "horizontale");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("horizontal", "horizontales");
            } else {
                translatedqualifier = translatedmaterial.replace("horizontal", "horizontaler");
            }
        } else if (translatedmaterial.contains("pride")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("pride", "bunte ");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("pride", "buntes ");
            } else {
                translatedqualifier = translatedmaterial.replace("pride", "bunter ");
            }
        } else if (translatedmaterial.contains("hardened")) {
            if (isFeminine(translatedmaterial) || isPlural(translatedmaterial)) {
                translatedqualifier = translatedmaterial.replace("hardened", "gehärtete");
            } else if (isNeutrum(translatedmaterial)){
                translatedqualifier = translatedmaterial.replace("hardened", "gehärtetes");
            } else {
                translatedqualifier = translatedmaterial.replace("hardened", "gehärteter");
            }
        } else {
            translatedqualifier = translatedmaterial;
        }

        if (translatedqualifier.contains("cracked")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("cracked", "rissige");
            } else if (isNeutrum(translatedmaterial)){
                translated = translatedqualifier.replace("cracked", "rissiges");
            } else {
                translated = translatedqualifier.replace("cracked", "rissiger");
            }
        } else if (translatedqualifier.contains("chiseled")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("chiseled", "gemeißelte");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("chiseled", "gemeißeltes");
            } else {
                translated = translatedqualifier.replace("chiseled", "gemeißelter");
            }
        } else if (translatedqualifier.contains("white ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("white", "weiße");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("white", "weißes");
            } else {
                translated = translatedqualifier.replace("white", "weißer");
            }
        } else if (translatedqualifier.contains("light gray ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("light gray", "hellgraue");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("light gray", "hellgraues");
            } else {
                translated = translatedqualifier.replace("light gray", "hellgrauer");
            }
        } else if (translatedqualifier.contains("gray ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("gray", "graue");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("gray", "graues");
            } else {
                translated = translatedqualifier.replace("gray", "grauer");
            }
        } else if (translatedqualifier.contains("black ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("black", "schwarze");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("black", "schwarzes");
            } else {
                translated = translatedqualifier.replace("black", "schwarzer");
            }
        } else if (translatedqualifier.contains("brown ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("brown", "braune");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("brown", "braunes");
            } else {
                translated = translatedqualifier.replace("brown", "brauner");
            }
        } else if (translatedqualifier.contains("red ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("red", "rote");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("red", "rotes");
            } else {
                translated = translatedqualifier.replace("red", "roter");
            }
        } else if (translatedqualifier.contains("orange ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("orange", "orange");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("orange", "oranges");
            } else {
                translated = translatedqualifier.replace("orange", "oranger");
            }
        } else if (translatedqualifier.contains("yellow ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("yellow", "gelbe");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("yellow", "gelbes");
            } else {
                translated = translatedqualifier.replace("yellow", "gelber");
            }
        } else if (translatedqualifier.contains("lime ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("lime", "hellgrüne");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("lime", "hellgrünes");
            } else {
                translated = translatedqualifier.replace("lime", "hellgrüner");
            }
        } else if (translatedqualifier.contains("green ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("green", "grüne");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("green", "grünes");
            } else {
                translated = translatedqualifier.replace("green", "grüner");
            }
        } else if (translatedqualifier.contains("cyan ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("cyan", "türkise");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("cyan", "türkises");
            } else {
                translated = translatedqualifier.replace("cyan", "türkiser");
            }
        } else if (translatedqualifier.contains("light blue ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("light blue", "hellblaue");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("light blue", "hellblaues");
            } else {
                translated = translatedqualifier.replace("light blue", "hellblauer");
            }
        } else if (translatedqualifier.contains("blue ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("blue", "blaue");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("blue", "blaues");
            } else {
                translated = translatedqualifier.replace("blue", "blauer");
            }
        } else if (translatedqualifier.contains("purple ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("purple", "violette");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("purple", "violettes");
            } else {
                translated = translatedqualifier.replace("purple", "violetter");
            }
        } else if (translatedqualifier.contains("magenta ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("magenta", "magenta");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("magenta", "magenta");
            } else {
                translated = translatedqualifier.replace("magenta", "magenta");
            }
        } else if (translatedqualifier.contains("pink ")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("pink", "rosa");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("pink", "rosa");
            } else {
                translated = translatedqualifier.replace("pink", "rosa");
            }
        } else if (translatedqualifier.contains("small")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("small", "kleine");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("small", "kleines");
            } else {
                translated = translatedqualifier.replace("small", "kleiner");
            }
        } else if (translatedqualifier.contains("medium")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("medium", "mittlere");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("medium", "mittleres");
            } else {
                translated = translatedqualifier.replace("medium", "mittlerer");
            }
        } else if (translatedqualifier.contains("large")) {
            if (isFeminine(translatedqualifier) || isPlural(translatedqualifier)) {
                translated = translatedqualifier.replace("large", "große");
            } else if (isNeutrum(translatedqualifier)){
                translated = translatedqualifier.replace("large", "großes");
            } else {
                translated = translatedqualifier.replace("large", "großer");
            }
        } else {
            translated = translatedqualifier;
        }

        String[] words = translated.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.contains("-")) {
                    result.append("-")
                            .append(Character.toUpperCase(word.charAt(1)))
                            .append(word.substring(2));
                } else {
                    result.append(" ").append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1));
                }
            }
        }

        return result.toString().trim();
    }

    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {

            add(translatableContents.getKey(), value);
        }
    }


    @Override
    protected void addTranslations() { // Provides reasonable translations vor every new Block and Item
        getKnownBlocks().forEach(
                block -> this.add(block, translateString(block.getDescriptionId()))
        );
        getKnownItems().forEach(
                item -> {
                    if (item.getDescriptionId().contains("biome")) {
                        if (item == SWItems.BIOME_CRYSTAL.get()) this.add(item, "Biomkristall");
                        if (item == SWItems.POWDERED_BIOME_CATALYST.get()) this.add(item, "Biomkatalysatorpulver");
                        if (item == SWItems.BIOME_CATALYST.get()) this.add(item, "Biomkatalysator");
                        if (item == SWItems.BASIC_BIOME_STAFF_BASE.get()) this.add(item, "Einfacher Biomwandlergriff");
                        if (item == SWItems.ADVANCED_BIOME_STAFF_BASE.get()) this.add(item, "Fortgeschrittener Biomwandlergriff");
                        if (item == SWItems.GREATER_BIOME_STAFF_BASE.get()) this.add(item, "Mächtiger Biomwandlergriff");
                        if (item == SWItems.BASIC_BIOME_STAFF.get()) this.add(item, "Einfacher Biomwandler");
                        if (item == SWItems.ADVANCED_BIOME_STAFF.get()) this.add(item, "Fortgeschrittener Biomwandler");
                        if (item == SWItems.GREATER_BIOME_STAFF.get()) this.add(item, "Mächtiger Biomwandler");
                        if (item == SWItems.LEGENDARY_BIOME_STAFF.get()) this.add(item, "Legendärer Biomwandler");
                    } else {
                        this.add(item, translateString(item.getDescriptionId()));
                    }
                }
        );

        add(SWCreativeTabs.STONEWALL_TAB.get().getDisplayName(), "Stonewall");


        add("stonewall.biomeStaff.biomeStaffDisabled", "Der Biomwandler ist aktuell funktionslos");
        add("stonewall.biomeStaff.hoverTextStart", "Gespeichertes Biom: ");
        add("stonewall.biomestaff.hoverTextRadius", "Aktueller Radius:");
        add("stonewall.biomeStaff.topToBottomEnabled", "Ändert das Biom in kompletter Säule");
        add("stonewall.biomeStaff.wrongBiome", "Der Biomwandler funktioniert nur in der Oberwelt");
        add("stonewall.biomeStaff.sameBiome", "Gespeichertes und aktuelles Biom sind dieselben");
        add("stonewall.biomeStaff.noBiomeCatalystFound", "Kein Biomkatalysator vorhanden!");
        add("stonewall.biomeStaffCatalyst.useless", "Ohne Nutzen mit aktueller Modkonfiguration");

        add("stonewall.stonewallConfig", "Konfigurierung für Stonewall");
        add("stonewall.stonewallConfig.biomeStaffRangeMultiplier", "Biomstabreichweitenfaktor");
        add("stonewall.stonewallConfig.biomeStaffRangeMultiplier.desc", "Modifiziert den Radius des Biomstabs");
        add("stonewall.stonewallConfig.biomeStaffRestrictedToOverworld", "Nur Oberwelt");
        add("stonewall.stonewallConfig.biomeStaffRestrictedToOverworld.desc", "Legt fest, ob der Biomstab nur mit Oberweltbiomen funktionieren soll");
        add("stonewall.stonewallConfig.biomeStaffRequiresCatalyst", "Katalysator benötigt");
        add("stonewall.stonewallConfig.biomeStaffRequiresCatalyst.desc", "Legt fest, ob der Biomkatalysator benötigt wird");

        add("trim_material.stonewall.malachite", "Rüstungsbesatz Malachit");
        add("trim_material.stonewall.citrine", "Rüstungsbesatz Citrin");
    }
}
