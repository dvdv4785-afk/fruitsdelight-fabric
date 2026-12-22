package dev.xkmc.fruitsdelight.events;

import dev.xkmc.fruitsdelight.content.effects.RangeRenderEffect;
import dev.xkmc.fruitsdelight.content.item.FoodEffects;
import dev.xkmc.fruitsdelight.init.registrate.FDEffects;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class ClientEffectHandlers {

	public static void register() {
		ClientPlayNetworking.registerGlobalReceiver(BlockEffectPayload.TYPE,
				(pkt, ctx) -> BlockEffectPayload.handleClient(pkt, ctx.client().level));

		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			var level = mc.level;
			if (level == null || mc.isPaused()) return;
			for (var e : level.entitiesForRendering()) {
				if (e instanceof LivingEntity le) {
					for (var ins : le.getActiveEffects()) {
						if (ins.getEffect().value() instanceof RangeRenderEffect eff) {
							eff.renderEffect(ins.getAmplifier(), le);
						}
					}
				}
			}
		});

		ItemTooltipCallback.EVENT.register((stack, ctx, type, lines) -> {
			var player = Minecraft.getInstance().player;
			if (player == null || !player.hasEffect(FDEffects.SUSPICIOUS_SMELL)) return;
			if (!stack.is(Items.SUSPICIOUS_STEW)) return;
			var effs = stack.get(DataComponents.SUSPICIOUS_STEW_EFFECTS);
			if (effs == null) return;
			for (var e : effs.effects()) {
				lines.add(FoodEffects.describe(e.createEffectInstance()));
			}
		});
	}

	public static void suspiciousBlockAnimate(BlockState state, Level level, BlockPos pos, RandomSource random) {
		var player = Minecraft.getInstance().player;
		if (player == null || !player.hasEffect(FDEffects.SUSPICIOUS_SMELL)) return;
		BlockState curState = state;
		BlockPos curPos = pos;
		for (int i = 0; i < 16; i++) {
			if (curState.isAir()) {
				for (int j = 0; j < 2; j++) {
					level.addParticle(ParticleTypes.HAPPY_VILLAGER, curPos.getX() + random.nextDouble(),
							curPos.getY() + 0.2D, curPos.getZ() + random.nextDouble(), 0, 0, 0);
				}
				for (int j = 0; j < 2; j++) {
					level.addParticle(ParticleTypes.EFFECT, curPos.getX() + random.nextDouble(),
							curPos.getY() + 0.2D, curPos.getZ() + random.nextDouble(), 0, 0, 0);
				}
				break;
			}
			curPos = curPos.above();
			curState = level.getBlockState(curPos);
		}
	}

}
