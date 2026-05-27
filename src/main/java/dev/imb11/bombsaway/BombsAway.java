package dev.imb11.bombsaway;

import dev.imb11.bombsaway.compat.GlidersCompat;
import dev.imb11.bombsaway.compat.VanillaBackportCompat;
import dev.imb11.bombsaway.config.BombsAwayConfig;
import dev.imb11.bombsaway.mixin.PrimedTntAccessor;
import dev.imb11.bombsaway.platform.Platform;
import dev.imb11.bombsaway.util.ForceMultiplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

@NullMarked
public class BombsAway {
    public static final String MOD_ID = "bombsaway";
    public static final BombsAwayConfig CONFIG = BombsAwayConfig.createToml(Platform.getConfigDirectory(), "", MOD_ID, BombsAwayConfig.class);
    public static @Nullable TagKey<Item> TNT_IGNITERS;
    public static Map<Item, Holder.Reference<EntityType<?>>> ITEMS_TO_ENTITIES = new HashMap<>();
    public static ArrayList<Item> ITEMS_THAT_REQUIRE_IGNITION = new ArrayList<>();
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void onInitialize() {
        System.out.println("Bombs away!");
        CONFIG.registerCallback((config)-> {
            updateVariablesFromConfig();
        });
    }

    public static void updateVariablesFromConfig() {
        TNT_IGNITERS = TagKey.create(Registries.ITEM, ResourceLocation.parse(CONFIG.tntIgnitersTag));
        ITEMS_TO_ENTITIES.clear();
        for (Map.Entry<String, String> itemsToEntity : BombsAway.CONFIG.items_to_entities) {
            var itemId =  ResourceLocation.parse(itemsToEntity.getKey());
            var entityId =  ResourceLocation.parse(itemsToEntity.getValue());
            BuiltInRegistries.ITEM.getOptional(itemId).ifPresentOrElse(item -> {
                getEntityType(entityId).ifPresentOrElse(entityTypeReference -> {
                    ITEMS_TO_ENTITIES.put(item, entityTypeReference);
                }, ()->LOGGER.debug("Failed to load entity/item pair for entity {} in the registry", entityId));
            }, ()-> LOGGER.debug("Could not find any entity/item pair for item '{}' in the registry", itemId));
        }
        ITEMS_THAT_REQUIRE_IGNITION.clear();
        for (String s : BombsAway.CONFIG.items_that_require_ignition) {
            BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(s)).ifPresentOrElse(item->{
                ITEMS_THAT_REQUIRE_IGNITION.add(item);
            }, ()-> LOGGER.error("Could not find any ignition item '{}' in the registry", s));
        }
    }

    public static Optional<Holder.Reference<EntityType<?>>> getEntityType(ResourceLocation entityId) {
        var key = ResourceKey.create(Registries.ENTITY_TYPE, entityId);
        return
        //? if >26 {
        /*BuiltInRegistries.ENTITY_TYPE.get(key);
        *///?} else {
        BuiltInRegistries.ENTITY_TYPE.getHolder(key);
         //?}
    }

    public static InteractionResult useItem(Player player, Level level, InteractionHand hand) {
        ItemStack itemStack =  player.getItemInHand(hand);
        Item item = itemStack.getItem();
        if (BombsAway.ITEMS_TO_ENTITIES.containsKey(item) && !level.isClientSide() && BombsAway.CONFIG.enabled) {
            boolean hasFlintInHand = getItemInOppositeHand(player, hand).is(Objects.requireNonNull(BombsAway.TNT_IGNITERS));
            boolean canLaunch = hasFlintInHand || !BombsAway.ITEMS_THAT_REQUIRE_IGNITION.contains(item);
            boolean isGliding = player.isFallFlying() || (Platform.isModLoaded("reliable_gliders") && GlidersCompat.isGliding(player));
            boolean isGlidingOrAllowedToLaunchFromGround = isGliding || BombsAway.CONFIG.allowLaunchingItemsFromTheGround;
            if (canLaunch && isGlidingOrAllowedToLaunchFromGround) {
                player.setItemInHand(hand, ItemUtils.createFilledResult(itemStack, player, getUseRemainder(itemStack, player)));
                //? if >26 {
                /*player.getCooldowns().addCooldown(itemStack, BombsAway.CONFIG.tickCooldown);
                *///?} else {
                player.getCooldowns().addCooldown(item, BombsAway.CONFIG.tickCooldown);
                //?}
                Vec3 playerPos = player.position();
                if (!isGliding)
                    playerPos = playerPos.add(0, 1, 0);
                var tnt = createEntity((ServerLevel) level, player, itemStack, BombsAway.ITEMS_TO_ENTITIES.get(item), isGliding, hasFlintInHand, playerPos, new CompoundTag(), true);
                if (tnt != null) {
                    //? if =1.21.1 {
                    if (Platform.isModLoaded("vanillabackport") && hasFlintInHand) {
                        VanillaBackportCompat.lightCube(tnt);
                    }
                    //?}
                    return InteractionResult.SUCCESS;
                }

            }
        }
        return InteractionResult.PASS;

    }

    private static ItemStack getItemInOppositeHand(Player player, InteractionHand hand) {
        InteractionHand oppositeHand = switch (hand) {
            case MAIN_HAND -> InteractionHand.OFF_HAND;
            case OFF_HAND -> InteractionHand.MAIN_HAND;
        };
        return player.getItemInHand(oppositeHand);
    }

    private static ItemStack getUseRemainder(ItemStack itemStack, Player player) {
        //? if >26 {
        /*if (itemStack.has(DataComponents.USE_REMAINDER))
            return Objects.requireNonNull(itemStack.get(DataComponents.USE_REMAINDER)).convertIntoRemainder(itemStack, itemStack.count(), player.hasInfiniteMaterials(), player::handleExtraItemsCreatedOnUse);
        *///?} else {
        if (itemStack.getItem() instanceof MobBucketItem) {
            return Items.WATER_BUCKET.getDefaultInstance();
        } else if (itemStack.is(Items.WATER_BUCKET) || itemStack.is(Items.LAVA_BUCKET)) {
            return Items.BUCKET.getDefaultInstance();
        } else if (itemStack.getItem() instanceof BucketItem) {
            return Items.BUCKET.getDefaultInstance();
        }
        //?}
        else {
            return ItemStack.EMPTY;
        }

    }

    public static @Nullable Entity createEntity(ServerLevel serverLevel, Player player, ItemStack stack, Holder.Reference<EntityType<?>> reference, boolean isGliding, boolean hasFlintOffhand, Vec3 pos, CompoundTag compoundTag, boolean finalize) {
        MobSpawnType reason = MobSpawnType.EVENT;
        BlockPos blockPos = BlockPos.containing(pos);
        if (!Level.isInSpawnableBounds(blockPos)) {
            return null;
        } else {
            CompoundTag entityTag = compoundTag.copy();
            entityTag.putString("id", reference.key().
                    //? if >26 {
                    /*identifier
                    *///?} else
                    location
                    ().toString());
            //? if >26 {
            /*Entity entity = EntityType.loadEntityRecursive(entityTag, serverLevel, reason, e -> {
                e.snapTo(pos.x, pos.y, pos.z, e.getYRot(), e.getXRot());
            *///?} else {
            Entity entity = EntityType.loadEntityRecursive(entityTag, serverLevel, (e) -> {
                e.moveTo(pos.x, pos.y, pos.z, e.getYRot(), e.getXRot());
            //?}
                if (e instanceof PrimedTnt primedTnt) {
                    primedTnt.setFuse(80);
                    //? if >26 {
                    /*((PrimedTntAccessor) primedTnt).setOwner(EntityReference.of(player));
                    *///?} else {
                    ((PrimedTntAccessor) primedTnt).setOwner(player);
                     //?}
                }
                else if (e instanceof Bucketable bucketable) {
                    CustomData entityData = stack.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY);
                    bucketable.loadFromBucketTag(entityData.copyTag());
                    bucketable.setFromBucket(true);
                }
                if (e instanceof Slime slime) {
                    slime.setSize(0, true);
                }
                if (BombsAway.CONFIG.addForceMultiplier && !isGliding) {
                    var multiplier = new ForceMultiplier(.3f, .5f);
                    Vec3 view = player.getViewVector(0);
                    var launch = new Vec3(view.x* multiplier.horizontalForce(), multiplier.verticalForce(), view.z * multiplier.horizontalForce());
                    e.setDeltaMovement(launch);
                }
                return e;
            });
            if (entity == null) {
                return null;
            } else {
                if (finalize && entity instanceof Mob) {
                    ((Mob)entity).finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(entity.blockPosition()), reason, null);
                }

                if (!serverLevel.tryAddFreshEntityWithPassengers(entity)) {
                    return null;
                } else {
                    return entity;
                }
            }
        }
    }
}
