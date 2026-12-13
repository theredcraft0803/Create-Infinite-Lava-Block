
package de.trc.create_infinite_lava_block;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ModConfig {

    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue LAVA_BUCKET_LOOPS;
    public static final ModConfigSpec.BooleanValue EXTRACT_FROM_ALL_SIDES;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("recipes");

        LAVA_BUCKET_LOOPS = builder
                .comment("Set how many buckets of lava should be needed to craft the create_infinite_lava_block:lava_steel_bucket")
                .defineInRange("lavaBucketLoops", 10000, 1, Integer.MAX_VALUE);

        builder.pop();

        builder.push("common");

        EXTRACT_FROM_ALL_SIDES = builder
                .comment("If you can extract the lava from all sides or just from the top or bottom")
                .define("extractFromAllSides", false);

        builder.pop();

        SPEC = builder.build();
    }
}
