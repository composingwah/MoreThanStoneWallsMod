package winterstern.stonewall.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.MaterialAssetGroup;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import winterstern.stonewall.Constants;

public class SWArmorTrimMaterials {
    public static final ResourceKey<TrimMaterial> MALACHITE = ResourceKey.create(
            Registries.TRIM_MATERIAL, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "malachite")
    );
    public static final ResourceKey<TrimMaterial> CITRINE = ResourceKey.create(
            Registries.TRIM_MATERIAL, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "citrine")
    );

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        context.register(SWArmorTrimMaterials.MALACHITE, new TrimMaterial(
                MaterialAssetGroup.create("malachite"),
                Component.translatable("trim_material.stonewall.malachite")
                        .withColor(0x196F3D)
        ));
        context.register(SWArmorTrimMaterials.CITRINE, new TrimMaterial(
                MaterialAssetGroup.create("citrine"),
                Component.translatable("trim_material.stonewall.citrine")
                        .withColor(0xF6DE72)
        ));
    }
}
