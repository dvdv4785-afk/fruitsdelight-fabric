package dev.xkmc.fruitsdelight.content.item;

import dev.xkmc.fruitsdelight.init.data.LangData;
import dev.xkmc.fruitsdelight.init.food.FoodType;
import dev.xkmc.fruitsdelight.init.food.IFDFood;
import dev.xkmc.fruitsdelight.init.food.IFruitType;
import dev.xkmc.fruitsdelight.init.registrate.FDItems;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/** Computes and applies the dynamic food effects that no longer fit inside FoodProperties. */
public class FoodEffects {

	public record Eff(MobEffectInstance ins, float chance) {
	}

	public static List<IFruitType> getFruits(ItemStack stack) {
		return new ArrayList<>(stack.getOrDefault(FDItems.FRUITS, List.of()));
	}

	public static List<Eff> collect(IFDFood food, ItemStack stack) {
		var ans = new ArrayList<Eff>();
		if (food == null) return ans;
		var list = getFruits(stack);
		if (list.isEmpty()) {
			Set<Object> set = new HashSet<>();
			for (var e : food.getEffects()) {
				ans.add(new Eff(e.getEffect(), e.chance()));
				set.add(e.eff());
			}
			int lv = food.getType().effectLevel;
			if (lv > 0) {
				for (var e : food.fruit().eff) {
					if (set.contains(e.eff())) continue;
					ans.add(new Eff(e.getEffect(lv), e.getChance(lv)));
				}
			}
			return ans;
		}
		Map<IFruitType, Integer> map = new LinkedHashMap<>();
		map.put(food.fruit(), food.getType().effectLevel);
		int lv = FoodType.JAM.effectLevel;
		for (var type : list) {
			map.compute(type, (k, v) -> v == null ? lv : v + lv);
		}
		for (var ent : map.entrySet()) {
			for (var e : ent.getKey().getFruitEffects()) {
				ans.add(new Eff(e.getEffect(ent.getValue()), e.getChance(ent.getValue())));
			}
		}
		for (var e : food.getEffects()) {
			ans.add(new Eff(e.getEffect(), e.chance()));
		}
		return ans;
	}

	public static void apply(IFDFood food, ItemStack stack, LivingEntity entity) {
		if (entity.level().isClientSide()) return;
		for (var e : collect(food, stack)) {
			if (e.chance() >= 1 || entity.getRandom().nextFloat() < e.chance()) {
				entity.addEffect(new MobEffectInstance(e.ins()));
			}
		}
	}

	public static Component describe(MobEffectInstance eff) {
		MutableComponent ans = Component.translatable(eff.getDescriptionId());
		if (eff.getAmplifier() > 0) {
			ans = Component.translatable("potion.withAmplifier", ans,
					Component.translatable("potion.potency." + eff.getAmplifier()));
		}
		if (eff.getDuration() > 20) {
			ans = Component.translatable("potion.withDuration", ans,
					MobEffectUtil.formatDuration(eff, 1, 20));
		}
		return ans.withStyle(eff.getEffect().value().getCategory().getTooltipFormatting());
	}

	public static void addTooltip(IFDFood food, ItemStack stack, Consumer<Component> list) {
		for (var e : collect(food, stack)) {
			int chance = Math.round(e.chance() * 100);
			Component ans = describe(e.ins());
			list.accept(chance == 100 ? ans : LangData.CHANCE_EFFECT.get(ans, chance));
		}
	}

}
