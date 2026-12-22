package dev.xkmc.fruitsdelight.init.data;

import dev.xkmc.fruitsdelight.init.FDReg;
import dev.xkmc.fruitsdelight.init.plants.Durian;
import dev.xkmc.fruitsdelight.init.plants.FDBushes;
import dev.xkmc.fruitsdelight.init.plants.FDTrees;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Replacement of the NeoForge global loot modifiers (add_item / replace_item). */
public class FDLoot {

	private static final double CHANCE = 0.05;

	private static final Set<String> CHESTS = Set.of(
			"minecraft:chests/igloo_chest", "minecraft:chests/pillager_outpost", "minecraft:chests/shipwreck_supply",
			"minecraft:chests/spawn_bonus_chest", "minecraft:chests/stronghold_corridor", "minecraft:chests/stronghold_crossing",
			"minecraft:chests/village/village_fisher", "minecraft:chests/village/village_plains_house",
			"minecraft:chests/village/village_savanna_house", "minecraft:chests/village/village_snowy_house",
			"minecraft:chests/village/village_taiga_house", "minecraft:chests/village/village_weaponsmith");

	private static List<Item> chestItems() {
		List<Item> list = new ArrayList<>();
		for (var t : FDTrees.values()) list.add(t.getSapling().asItem());
		list.add(FDBushes.BLUEBERRY.getFruit());
		list.add(FDBushes.LEMON.getFruit());
		list.add(FDBushes.CRANBERRY.getFruit());
		return list;
	}

	public static void register() {
		LootTableEvents.MODIFY_DROPS.register((table, ctx, drops) -> {
			var key = table.unwrapKey();
			if (key.isEmpty()) return;
			String id = key.get().identifier().toString();
			var rand = ctx.getRandom();
			if (CHESTS.contains(id)) {
				List<Item> pool = chestItems();
				double expected = pool.size() * CHANCE;
				int count = (int) expected;
				if (rand.nextDouble() < expected - count) count++;
				count = Math.min(count, pool.size());
				for (int i = 0; i < count; i++) {
					drops.add(new ItemStack(pool.remove(rand.nextInt(pool.size()))));
				}
			} else if (id.equals("minecraft:gameplay/sniffer_digging")) {
				if (CHANCE > rand.nextDouble()) {
					drops.clear();
					drops.add(new ItemStack(FDTrees.DURIAN.getSapling().asItem()));
				}
			}
		});
	}

}
