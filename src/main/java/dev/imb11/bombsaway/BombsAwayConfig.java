package dev.imb11.bombsaway;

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
            .build();

}
