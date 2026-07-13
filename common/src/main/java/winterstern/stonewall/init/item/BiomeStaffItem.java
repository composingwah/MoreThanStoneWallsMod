package winterstern.stonewall.init.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.particles.ColorParticleOption;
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
import winterstern.stonewall.init.data.ModDataComponents;
import winterstern.stonewall.init.registry.ModConfigs;
import winterstern.stonewall.init.registry.ModItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class BiomeStaffItem extends Item {
    public BiomeStaffItem(Properties properties) {
        super(properties.rarity(Rarity.RARE).stacksTo(1).useCooldown(1.5F).fireResistant());
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        BlockPos blockPos = player.getOnPos();
        Holder<Biome> currentBiome = level.getBiome(blockPos);
        ItemStack stack = player.getItemInHand(hand);

        if (ModConfigs.stonewallConfig.biomeStaffRestrictedToOverworld.get() && !currentBiome.is(BiomeTags.IS_OVERWORLD)) {
            String wrongBiome = "stonewall.biomeStaff.wrongBiome";

            player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.4F, 0.8F);
            player.sendOverlayMessage(Component.translatableWithFallback(wrongBiome, "The Biome Staff only works in the Overworld"));

            return InteractionResult.FAIL;
        } else if (!stack.has(ModDataComponents.SAVED_BIOME.get())) {
            player.swing(hand);
            stack.set(ModDataComponents.SAVED_BIOME.get(), currentBiome);
            player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
            player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
            player.playSound(SoundEvents.EVOKER_PREPARE_SUMMON);

            spawnParticles(level, blockPos, 20, ParticleTypes.HAPPY_VILLAGER);

            return InteractionResult.SUCCESS;
        } else if (player.isShiftKeyDown()) {
            if (!Objects.equals(stack.get(ModDataComponents.SAVED_BIOME.get()), currentBiome)) {
                player.swing(hand);
                stack.set(ModDataComponents.SAVED_BIOME.get(), currentBiome);
                player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
                player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);
                player.playSound(SoundEvents.EVOKER_PREPARE_SUMMON);


                spawnParticles(level, blockPos, 15, ParticleTypes.HAPPY_VILLAGER);
                spawnParticles(level, blockPos, 15, ParticleTypes.FALLING_OBSIDIAN_TEAR);

            } else {
                stack.remove(ModDataComponents.SAVED_BIOME.get());
                player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR);

                spawnParticles(level, blockPos, 15, ParticleTypes.FALLING_OBSIDIAN_TEAR);

            }
            return InteractionResult.SUCCESS;
        } else if (Objects.equals(stack.get(ModDataComponents.SAVED_BIOME.get()), currentBiome)) {
            String sameBiome = "stonewall.biomeStaff.sameBiome";

            player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
            player.sendOverlayMessage(Component.translatableWithFallback(sameBiome, "Saved Biome and current Biome are the same!"));

            return InteractionResult.FAIL;
        } else {
            player.swing(hand);
            ItemStack biomeCatalyst = null;
            if (!player.isCreative() && ModConfigs.stonewallConfig.biomeStaffRequiresCatalyst.get()) {
                for (int inventorySlot = 0; inventorySlot <= player.getInventory().getContainerSize(); inventorySlot++) {
                    if (player.getInventory().getItem(inventorySlot).getItem().equals(ModItems.BIOME_CATALYST.get())) {
                        biomeCatalyst = player.getInventory().getItem(inventorySlot);
                        break;
                    }
                }
                if ((biomeCatalyst == null)) {
                    String noCatalystFound = "stonewall.biomeStaff.noBiomeCatalystFound";

                    player.playSound(SoundEvents.DISPENSER_FAIL, 0.4F, 1);
                    player.sendOverlayMessage(Component.translatableWithFallback(noCatalystFound, "No Biome Catalyst found!"));

                    return InteractionResult.FAIL;
                } else {
                    biomeCatalyst.shrink(1);
                    int radius = 10;
                    player.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.8F, 0.8F);
                    player.playSound(SoundEvents.EVOKER_CAST_SPELL, 1, 0.8F);
                    player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
                    Holder<Biome> savedBiome = stack.get(ModDataComponents.SAVED_BIOME.get());
                    changeBiome(player, level, blockPos, currentBiome, savedBiome, radius);

                    spawnParticles(level, blockPos, 25, ParticleTypes.PORTAL);

                    return InteractionResult.SUCCESS;
                }
            } else {
                player.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.8F, 0.8F);
                player.playSound(SoundEvents.EVOKER_CAST_SPELL, 1, 0.8F);
                player.playSound(SoundEvents.AMETHYST_BLOCK_CHIME);
                Holder<Biome> savedBiome = stack.get(ModDataComponents.SAVED_BIOME.get());
                changeBiome(player, level, blockPos, currentBiome, savedBiome, ModConfigs.stonewallConfig.biomeStaffRange);

                spawnParticles(level, blockPos, 25, ParticleTypes.PORTAL);

                return InteractionResult.SUCCESS;
            }
        }
    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return itemStack.has(ModDataComponents.SAVED_BIOME.get());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (itemStack.has(ModDataComponents.SAVED_BIOME.get())) {
            Holder<Biome> savedBiome = itemStack.get(ModDataComponents.SAVED_BIOME.get());
            String biomeString = savedBiome != null ? savedBiome.getRegisteredName() : "no Biome saved";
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

    private void changeBiome(Player player, Level level, BlockPos pos, Holder<Biome> currentBiome, Holder<Biome> targetBiome, int radius) {
        if (!(player instanceof ServerPlayer)) return;
        if (level.isClientSide()) return;
        if (targetBiome == null) return;
        ServerLevel serverLevel = (ServerLevel) level;

        BlockPos from;
        BlockPos to;
        if (ModConfigs.stonewallConfig.biomeStaffTopToBottom.get()) {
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

        for (ChunkAccess chunk : chunks) {
            chunk.fillBiomesFromNoise(makeResolver(changedCount, chunk, region, targetBiome, currentBiome), serverLevel.getChunkSource().randomState().sampler());
            chunk.markUnsaved();
        }

        serverLevel.getChunkSource().chunkMap.resendBiomesForChunks(chunks);
    }

    private static BiomeResolver makeResolver(MutableInt count, ChunkAccess chunk, BoundingBox region, Holder<Biome> toFill, Holder<Biome> filter) {
        return (quartX, quartY, quartZ, sampler) -> {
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

    private static String biomeSourceFormatted(String input) {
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
