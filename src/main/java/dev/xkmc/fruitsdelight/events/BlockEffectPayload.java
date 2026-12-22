package dev.xkmc.fruitsdelight.events;

import dev.xkmc.fruitsdelight.content.block.JamBlock;
import dev.xkmc.fruitsdelight.init.FDReg;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;

/** Server to client packet: show jam particles around an entity. type 0 = slide, 1 = jump. */
public record BlockEffectPayload(int block, int entity, int type) implements CustomPacketPayload {

	public static final Type<BlockEffectPayload> TYPE = new Type<>(FDReg.id("block_effect"));

	public static final StreamCodec<RegistryFriendlyByteBuf, BlockEffectPayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, BlockEffectPayload::block,
			ByteBufCodecs.VAR_INT, BlockEffectPayload::entity,
			ByteBufCodecs.VAR_INT, BlockEffectPayload::type,
			BlockEffectPayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void register() {
		PayloadTypeRegistry.playS2C().register(TYPE, CODEC);
	}

	public static void send(Block block, Entity entity, int type) {
		var pkt = new BlockEffectPayload(BuiltInRegistries.BLOCK.getId(block), entity.getId(), type);
		for (ServerPlayer p : PlayerLookup.tracking(entity)) ServerPlayNetworking.send(p, pkt);
		if (entity instanceof ServerPlayer sp) ServerPlayNetworking.send(sp, pkt);
	}

	public static void handleClient(BlockEffectPayload pkt, net.minecraft.world.level.Level level) {
		Entity e = level.getEntity(pkt.entity);
		Block b = BuiltInRegistries.BLOCK.byId(pkt.block);
		if (e != null && b instanceof JamBlock j) {
			if (pkt.type == 0) j.showParticles(e, 5);
			else j.showParticles(e, 10);
		}
	}

}
