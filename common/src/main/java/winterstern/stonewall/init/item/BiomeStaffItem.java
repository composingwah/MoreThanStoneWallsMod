package winterstern.stonewall.init.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.NonNull;
import winterstern.stonewall.CommonClass;
import winterstern.stonewall.init.data.ModDataComponents;
import winterstern.stonewall.init.registry.ModConfigs;
import winterstern.stonewall.init.registry.ModItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class BiomeStaffItem extends Item {
    public BiomeStaffItem(Properties properties) {
        super(properties
                .stacksTo(1)
                .useCooldown(1.5F));
    }

    public static boolean biomeStaffDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !ModConfigs.STONEWALL_CONFIG.biomeStaffEnabled.get();
        else return false;
    }

    public static boolean biomeStaffRestrictedToOverworld() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.STONEWALL_CONFIG.biomeStaffRestrictedToOverworld.get();
        else return true;
    }
    public static boolean biomeStaffRequiresCatalyst() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.STONEWALL_CONFIG.biomeStaffRequiresCatalyst.get();
        else return true;
    }
    public static int biomeStaffRange() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.STONEWALL_CONFIG.biomeStaffRange;
        else return 10;
    }
    public static boolean biomeStaffTopToBottom() {
        if (CommonClass.fzzyConfigLoaded()) return ModConfigs.STONEWALL_CONFIG.biomeStaffTopToBottom.get();
        else return true;
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        BlockPos blockPos = player.getOnPos();
        Holder<Biome> currentBiome = level.getBiome(blockPos);
        ItemStack stack = player.getItemInHand(hand);


        if (biomeStaffDisabled()) {
            return InteractionResult.FAIL;
        }

        if (biomeStaffRestrictedToOverworld() && !currentBiome.is(BiomeTags.IS_OVERWORLD)) {
            String wrongBiome = "stonewall.biomeStaff.wrongBiome";

            player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.4F, 0.8F);
            player.sendOverlayMessage(Component.translatableWithFallback(wrongBiome, "The Biome Staff only works in the Overworld"));

            return InteractionResult.FAIL;
        }

        if (!stack.has(ModDataComponents.SAVED_BIOME.get())) { // When the biome staff is empty, save current biome
            player.swing(hand);
            stack.set(ModDataComponents.SAVED_BIOME.get(), currentBiome);
            player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
            player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
            player.playSound(SoundEvents.EVOKER_PREPARE_SUMMON);

            spawnParticles(level, blockPos, 20, ParticleTypes.HAPPY_VILLAGER);

            return InteractionResult.SUCCESS;
        }

        if (player.isShiftKeyDown()) { // When pressing shift, override saved biome, or remove it if saved and current biomes are the same
            player.swing(hand);

            if (Objects.equals(stack.get(ModDataComponents.SAVED_BIOME.get()), currentBiome)) { // Remove saved biome if saved and current biomes are the same

                stack.remove(ModDataComponents.SAVED_BIOME.get());
                player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
                spawnParticles(level, blockPos, 15, ParticleTypes.FALLING_OBSIDIAN_TEAR);

                return InteractionResult.SUCCESS;
            }

            stack.set(ModDataComponents.SAVED_BIOME.get(), currentBiome);
            player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
            player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
            player.playSound(SoundEvents.EVOKER_PREPARE_SUMMON);


            spawnParticles(level, blockPos, 15, ParticleTypes.HAPPY_VILLAGER);
            spawnParticles(level, blockPos, 15, ParticleTypes.FALLING_OBSIDIAN_TEAR);

            return InteractionResult.SUCCESS;
        }

        if (Objects.equals(stack.get(ModDataComponents.SAVED_BIOME.get()), currentBiome)) { // Do nothing when the current and saved biomes are the same
            String sameBiome = "stonewall.biomeStaff.sameBiome";

            player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
            player.sendOverlayMessage(Component.translatableWithFallback(sameBiome, "Saved Biome and current Biome are the same!"));

            return InteractionResult.FAIL;
        }

        player.swing(hand);

        if (!player.isCreative() && biomeStaffRequiresCatalyst()) { // If the use of Biome Catalysts is required, check if the player has one in his inventory
            ItemStack biomeCatalyst = null;
            for (int inventorySlot = 0; inventorySlot <= player.getInventory().getContainerSize(); inventorySlot++) {
                if (player.getInventory().getItem(inventorySlot).getItem().equals(ModItems.BIOME_CATALYST.get())) {
                    biomeCatalyst = player.getInventory().getItem(inventorySlot);
                    break;
                }
            }

            if ((biomeCatalyst == null)) { // If the player has no biome catalyst, do nothing
                String noCatalystFound = "stonewall.biomeStaff.noBiomeCatalystFound";

                player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
                player.sendOverlayMessage(Component.translatableWithFallback(noCatalystFound, "No Biome Catalyst found!"));

                return InteractionResult.FAIL;
            }

            biomeCatalyst.shrink(1);
        }

        // Change the biome with all the effects

        player.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.8F, 0.8F);
        player.playSound(SoundEvents.EVOKER_CAST_SPELL, 1, 0.8F);
        player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
        Holder<Biome> savedBiome = stack.get(ModDataComponents.SAVED_BIOME.get());
        changeBiome(player, level, blockPos, currentBiome, savedBiome, biomeStaffRange());

        spawnParticles(level, blockPos, 25, ParticleTypes.PORTAL);

        return InteractionResult.SUCCESS;

    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return itemStack.has(ModDataComponents.SAVED_BIOME.get());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (biomeStaffDisabled()) {
            String biomeStaffDisabledKey = "stonewall.biomeStaff.biomeStaffDisabled";
            String biomeStaffDisabled = "The Biome Staff features are currently disabled";
            builder.accept(Component.translatableWithFallback(biomeStaffDisabledKey, biomeStaffDisabled).withColor(13114900));
        }
        if (itemStack.has(ModDataComponents.SAVED_BIOME.get())) {
            Holder<Biome> savedBiome = itemStack.get(ModDataComponents.SAVED_BIOME.get());
            if (savedBiome == null) {
                builder.accept(Component.literal("Error, saved biome is Null!"));
            } else {
                String biomeString = savedBiome.getRegisteredName();
                int indexOf = biomeString.indexOf(":");
                String biomeSource = biomeString.substring(0, indexOf);
                String biomeName = biomeString.substring(indexOf + 1);
                String biomeTranslationKey = "biome." + biomeSource + "." + biomeName;
                String messageTranslationKey = "stonewall.biomeStaff.hoverTextStart";

                int biomeColor = savedBiome.value().getFoliageColor();

                builder.accept(Component.translatableWithFallback(messageTranslationKey, "Saved Biome:").withColor(11184810));
                builder.accept(Component.literal(biomeSourceFormatted(biomeSource) + ":").append(Component.translatableWithFallback(biomeTranslationKey, biomeString)).withColor(biomeColor));
            }
        }
    }

    private void changeBiome(Player player, Level level, BlockPos pos, Holder<Biome> currentBiome, Holder<Biome> targetBiome, int radius) {
        if (!(player instanceof ServerPlayer)) return;
        if (level.isClientSide()) return;
        if (targetBiome == null) return;

        ServerLevel serverLevel = (ServerLevel) level;

        BlockPos from;
        BlockPos to;
        if (biomeStaffTopToBottom()) {
            from = pos.offset(-radius, 0, -radius).atY(serverLevel.getMinY());
            to = pos.offset(radius, 0, radius).atY(serverLevel.getMaxY());
        } else {
            from = pos.offset(-radius, -radius, -radius);
            to = pos.offset(radius, radius, radius);
        }
        BoundingBox region = BoundingBox.fromCorners(from, to);

        List<ChunkAccess> chunks = new ArrayList();

        for (int chunkZ = SectionPos.blockToSectionCoord(region.minZ()); chunkZ <= SectionPos.blockToSectionCoord(region.maxZ()); ++chunkZ) {
            for (int chunkX = SectionPos.blockToSectionCoord(region.minX()); chunkX <= SectionPos.blockToSectionCoord(region.maxX()); ++chunkX) {
                ChunkAccess chunk = serverLevel.getChunk(chunkX, chunkZ, ChunkStatus.FULL, true);

                chunks.add(chunk);
            }
        }

        MutableInt changedCount = new MutableInt(0);

        for (ChunkAccess chunk : chunks) { // Updates the biome data of all chunks that need to be accessed
            chunk.fillBiomesFromNoise(
                    makeResolver(changedCount, chunk, region, targetBiome, currentBiome),
                    serverLevel.getChunkSource().randomState().sampler());
            chunk.markUnsaved();
        }

        serverLevel.getChunkSource().chunkMap.resendBiomesForChunks(chunks);
    }

    private static BiomeResolver makeResolver(MutableInt count, ChunkAccess chunk, BoundingBox region, Holder<Biome> toFill, Holder<Biome> filter) {
        return (quartX, quartY, quartZ, sampler) -> { // returns the updated biome for each position
            int blockX = QuartPos.toBlock(quartX);
            int blockY = QuartPos.toBlock(quartY);
            int blockZ = QuartPos.toBlock(quartZ);
            Holder<Biome> currentBiome = chunk.getNoiseBiome(quartX, quartY, quartZ);
            if (region.isInside(blockX, blockY, blockZ) && filter.equals(currentBiome)) {
                count.increment();
                return toFill;
            } else {
                return currentBiome;
            }
        };
    }

    private static String biomeSourceFormatted(String input) { //Tries to format the Biome Source in a more readable way
        String readjusted = input.replace('_', ' ');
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

    private static void spawnParticles(Level level, BlockPos pos, int particleAmount, ParticleOptions type) {
        for (int particles = 1; particles <= particleAmount; particles++) {
            double x = pos.getX() + (Math.random() * 2 - 1) * 2;
            double y = pos.getY() + (Math.random() * 2 - 1) * 2 + 1.5;
            double z = pos.getZ() + (Math.random() * 2 - 1) * 2;
            double drift = (Math.random() * 2 - 1) / 2;
            level.addParticle(type, x, y, z, drift, drift, drift);
        }
    }
}
