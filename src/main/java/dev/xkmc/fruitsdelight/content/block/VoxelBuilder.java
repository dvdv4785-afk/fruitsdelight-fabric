package dev.xkmc.fruitsdelight.content.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A box in 16x16x16 block units authored facing north, rotatable to other horizontal directions. */
public record VoxelBuilder(double x1, double y1, double z1, double x2, double y2, double z2) {

	public VoxelShape rotateFromNorth(Direction dir) {
		return switch (dir) {
			case EAST -> Block.box(16 - z2, y1, x1, 16 - z1, y2, x2);
			case SOUTH -> Block.box(16 - x2, y1, 16 - z2, 16 - x1, y2, 16 - z1);
			case WEST -> Block.box(z1, y1, 16 - x2, z2, y2, 16 - x1);
			default -> Block.box(x1, y1, z1, x2, y2, z2);
		};
	}

}
