package winterstern.stonewall.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import winterstern.stonewall.Constants;
import winterstern.stonewall.init.registry.SWTabs;
import winterstern.stonewall.services.NeoForgeRegistryHelper;

public class StonewallEnUSLanguageProvider extends LanguageProvider {
    public StonewallEnUSLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    protected Iterable<Block> getKnownBlocks() {
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Iterable<Item> getKnownItems() {
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    public static String formatString(String input) {
        String replaced = input.replace('_', ' ');
        String reformatted = "";
        String readjusted = "";

        if (replaced.contains("item")) {
            reformatted = replaced.replace("item.stonewall.", "");
        } else if (replaced.contains("block")) {
            reformatted = replaced.replace("block.stonewall.", "");
        }

        if (reformatted.contains("lapis")) {
            readjusted = reformatted.replace("lapis", "lapis lazuli");
        } else if (reformatted.contains("malachite block")) {
            readjusted = reformatted.replace("malachite block", "block of malachite");
        } else {
            readjusted = reformatted;
        }

        String[] words = readjusted.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.equals("of") || word.equals("with")) {
                    result.append(word).append(" ");
                } else {
                    result.append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1))
                            .append(" ");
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
    protected void addTranslations() {
        getKnownBlocks().forEach(
                block -> {
                    this.add(block, formatString(block.getDescriptionId()));
                }
        );
        getKnownItems().forEach(
                item -> {
                    this.add(item, formatString(item.getDescriptionId()));
                }
        );

        add(SWTabs.STONEWALL_TAB.get().getDisplayName(), "Stonewall");

        add("stonewall.biomeStaff.biomeStaffDisabled", "The Biome Staff features are currently disabled");
        add("stonewall.biomeStaff.hoverTextStart", "Saved biome: ");
        add("stonewall.biomestaff.hoverTextRadius", "Current radius:");
        add("stonewall.biomeStaff.topToBottomEnabled", "Works in complete column");
        add("stonewall.biomeStaff.wrongBiome", "The Biome Staff only works in the Overworld");
        add("stonewall.biomeStaff.sameBiome", "Saved biome and current biome are the same!");
        add("stonewall.biomeStaff.noBiomeCatalystFound", "No Biome Catalyst found!");
        add("stonewall.biomeStaffCatalyst.useless", "Useless with current mod config");

        add("trim_material.stonewall.malachite", "Malachite Material");
        add("trim_material.stonewall.citrine", "Citrine Material");
    }
}
