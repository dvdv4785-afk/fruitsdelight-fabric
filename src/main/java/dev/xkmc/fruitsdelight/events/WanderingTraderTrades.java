package dev.xkmc.fruitsdelight.events;

import dev.xkmc.fruitsdelight.init.plants.FDBushes;
import dev.xkmc.fruitsdelight.init.plants.FDTrees;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.villager.VillagerTrades;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.ItemStack;

public class WanderingTraderTrades {

	private static final int MAX_USES = 8;
	private static final int VILLAGER_XP = 1;
	private static final float PRICE_MULTIPLIER = 0.05F;

	private static VillagerTrades.ItemListing offer(int emeralds, ItemStack result) {
		return (level, entity, random) -> new MerchantOffer(new ItemCost(Items.EMERALD, emeralds), result.copy(),
				MAX_USES, VILLAGER_XP, PRICE_MULTIPLIER);
	}

	public static void register() {
		TradeOfferHelper.registerWanderingTraderOffers(builder -> {
			var list = new java.util.ArrayList<VillagerTrades.ItemListing>();
			for (var tree : FDTrees.values()) list.add(offer(5, new ItemStack(tree.getSapling())));
			for (var bush : FDBushes.values()) list.add(offer(1, new ItemStack(bush.getFruit())));
			builder.addOffersToPool(net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper.WanderingTraderOffersBuilder.SELL_COMMON_ITEMS_POOL,
					list.toArray(new VillagerTrades.ItemListing[0]));
		});
	}

}
