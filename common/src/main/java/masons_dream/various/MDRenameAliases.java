package masons_dream.various;

import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.MDItems;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.registry.compat.DropsBackport.MDCompatDBBlocks;
import masons_dream.registry.compat.DropsBackport.MDReplacedBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;
import masons_dream.services.util.RegistryHandle;
import net.minecraft.resources.Identifier;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

public class MDRenameAliases {
    private MDRenameAliases() {
    }

    private static void addAliasForBlock(Identifier block) {
        String path = block.getPath();
        Services.REGISTRY.addBlockAlias(
                Identifier.fromNamespaceAndPath("stonewall", path), block);
        Services.REGISTRY.addItemAlias(
                Identifier.fromNamespaceAndPath("stonewall", path), block);
    }

    private static void addAliasForItem(Identifier item) {
        String path = item.getPath();
        Services.REGISTRY.addItemAlias(
                Identifier.fromNamespaceAndPath("stonewall", path), item);
    }

    private static void addBlockAndItemAliasForBlocks(Set<Identifier> blocks) {
        for (Identifier block : blocks) {
            addAliasForBlock(block);
        }
    }

    @SuppressWarnings("SameParameterValue")
    private static void addItemAliasForItems(Set<Identifier> items) {
        for (Identifier item : items) {
            addAliasForItem(item);
        }
    }

    private static Set<Identifier> collectBlocks(Class<?> registryClass) {
        Set<Identifier> blocks = new HashSet<>();
        for (Field field : registryClass.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())
                    && BlockWithItemRegistryHandle.class.isAssignableFrom(field.getType())) {
                try {
                    BlockWithItemRegistryHandle<?> handle = (BlockWithItemRegistryHandle<?>) field.get(null);
                    blocks.add(handle.block().id());
                } catch (IllegalAccessException e) {
                    throw  new RuntimeException(e);
                }
            }
        }
        return blocks;
    }

    @SuppressWarnings("SameParameterValue")
    private static Set<Identifier> collectItems(Class<?> registryClass) {
        Set<Identifier> items = new HashSet<>();
        for (Field field : registryClass.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())
                    && RegistryHandle.class.isAssignableFrom(field.getType())) {
                try {
                    RegistryHandle<?> handle = (RegistryHandle<?>) field.get(null);
                    items.add(handle.id());
                } catch (IllegalAccessException e) {
                    throw  new RuntimeException(e);
                }
            }
        }
        return items;
    }

    public static void load() {
        addBlockAndItemAliasForBlocks(collectBlocks(MDBlocks.class));
        addItemAliasForItems(collectItems(MDItems.class));

        if (MDConfigAccess.bopCompat()) {
            addBlockAndItemAliasForBlocks(collectBlocks(MDCompatBOPBlocks.class));
        }

        if (MDConfigAccess.dbpCompat()) {
            addBlockAndItemAliasForBlocks(collectBlocks(MDCompatDBBlocks.class));
        } else {
            addBlockAndItemAliasForBlocks(collectBlocks(MDReplacedBlocks.class));
        }

        if (MDConfigAccess.naturesSpiritCompat()) {
            addBlockAndItemAliasForBlocks(collectBlocks(MDCompatNSBlocks.class));
        }

        if (MDConfigAccess.ruCompat()) {
            addBlockAndItemAliasForBlocks(collectBlocks(MDCompatRUBlocks.class));
        }
    }



}
