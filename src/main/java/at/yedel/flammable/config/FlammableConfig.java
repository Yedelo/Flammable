package at.yedel.flammable.config;



import com.supermartijn642.papyrus.api.ConfigSide;
import com.supermartijn642.papyrus.api.ConfigValue;
import com.supermartijn642.papyrus.api.Papyrus;
import com.supermartijn642.papyrus.api.builder.ConfigBuilder;

import java.util.function.Supplier;



public class FlammableConfig {
    public static final ConfigValue<Boolean> enabled;

    static {
        ConfigBuilder builder = Papyrus.builder("flammable", "Flammable", ConfigSide.COMMON);
        enabled = builder.booleanValue("enabled")
            .comment("Global toggle for the mod.")
            .defaultValue(true);
        builder.build();
    }

    public static void initialize() {
        Papyrus.register(FlammableConfig.class);
    }
}
