package dev.imb11.bombsaway.config;

import folk.sisby.kaleido.api.WrappedConfig;
import folk.sisby.kaleido.lib.quiltconfig.api.annotations.Comment;
import folk.sisby.kaleido.lib.quiltconfig.api.values.ValueList;
import folk.sisby.kaleido.lib.quiltconfig.api.values.ValueMap;

public class BombsAwayConfig extends WrappedConfig {
    @Comment("Whether the mod's functionality should be allowed.")
    public boolean enabled = true;
    @Comment("Whether to allow launching items from the ground/without an Elytra")
    public boolean allowLaunchingItemsFromTheGround = false;
    @Comment("The minimum time between activating items.")
    public int tickCooldown = 10;
    @Comment("Whether to add force when launching entities from the ground.")
    public boolean addForceMultiplier = true;
    @Comment("The tag used for TNT igniter tools.")
    public String tntIgnitersTag = "c:tools/igniter";
    @Comment("What items require an igniter to launch them.")
    public ValueList<String> items_that_require_ignition = ValueList.create("", "tnt");
    @Comment("A map of items to their corresponding entities.")
    public ValueMap<String> items_to_entities = ValueMap.builder("")
            .put("tnt", "tnt")
            .put("tnt_minecart", "tnt_minecart")
            .put("cod_bucket", "cod")
            .put("salmon_bucket", "salmon")
            .put("tropical_fish_bucket", "tropical_fish")
            .put("pufferfish_bucket", "pufferfish")
            .put("axolotl_bucket", "axolotl")
            .put("tadpole_bucket", "tadpole")
            .put("sulfur_cube_bucket", "sulfur_cube")
            .put("slime_time:slime_bucket", "slime")
            .put("slime_time:magma_cube_bucket", "magma_cube")
            .build();

}
