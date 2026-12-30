package at.yedel.flammable.config;



import com.supermartijn642.papyrus.api.ConfigSide;
import com.supermartijn642.papyrus.api.ConfigValue;
import com.supermartijn642.papyrus.api.Papyrus;
import com.supermartijn642.papyrus.api.builder.ConfigBuilder;
import com.supermartijn642.papyrus.api.type.ValueTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.function.Supplier;



public class FlammableConfig {
    public static final ConfigValue<Boolean> enabled;
    public static final ConfigValue<List<ResourceKey<Item>>> ignitionItems;
    public static final ConfigValue<Integer> ignitionTicks;
    public static final ConfigValue<Integer> durabilityCost;
    public static final ConfigValue<Boolean> igniteCreepers;

    static {
        ConfigBuilder builder = Papyrus.builder("flammable", "Flammable", ConfigSide.SERVER);
        enabled = builder.booleanValue("enabled")
            .comment("Global toggle for the mod.")
            .live()
            .defaultValue(true);
        ignitionItems = builder.listValue("ignitionItems", ValueTypes.registryType(Registries.ITEM))
            .comment("The items that ignite entities.")
            .live()
            .noDuplicates()
            .defaultValue(List.of(ResourceKey.create(Registries.ITEM, Identifier.withDefaultNamespace("flint_and_steel"))));
        ignitionTicks = builder.intValue("ignitionTicks")
            .comment("How long the entity stays ignited for.")
            .live()
            .defaultValue(80)
            // bruh
            .range(0, Integer.MAX_VALUE);
        durabilityCost = builder.intValue("durabilityCost")
            .comment("How much durability an ignition takes away.")
            .live()
            .defaultValue(1)
            .range(0, Integer.MAX_VALUE);
        igniteCreepers = builder.booleanValue("igniteCreepers")
            .comment("Ignites creepers instead of fusing them.")
            .live()
            .defaultValue(false);
        builder.build();
    }

    public static void initialize() {
        Papyrus.register(FlammableConfig.class);
    }
}
