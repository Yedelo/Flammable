package at.yedel.flammable;


import at.yedel.flammable.config.FlammableConfig;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.api.ModInitializer;



// Firecraft
public class Flammable implements ModInitializer {
	public static final Logger flamelog = LoggerFactory.getLogger("Flammable");

	private void initialize() {
		FlammableConfig.initialize();
		flamelog.info("Flammable!");
	}

	@Override
	public void onInitialize() {
		initialize();
		UseEntityCallback.EVENT.register((player, level, hand, entity, result) -> {
			if (onUseEntity(player, level, hand, entity)) return InteractionResult.SUCCESS_SERVER;
			return InteractionResult.PASS;
		});
	}

	private boolean onUseEntity(Player player, Level level, InteractionHand hand, Entity entity) {
		if (!level.isClientSide()) {
			if (FlammableConfig.enabled.get()) {
				if (entity instanceof Creeper && !FlammableConfig.igniteCreepers.get()) return false;
                ItemStack item = hand == InteractionHand.MAIN_HAND ? player.getMainHandItem() : player.getOffhandItem();
                if (FlammableConfig.ignitionItems.get().stream().anyMatch(item::is)) {
                    entity.setRemainingFireTicks(FlammableConfig.ignitionTicks.get());
                    item.hurtAndBreak(FlammableConfig.durabilityCost.get(), player, hand);
					return true;
                }
            }
		}
		return false;
	}
}