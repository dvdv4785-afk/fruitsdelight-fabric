package dev.xkmc.fruitsdelight.init.data;

import dev.xkmc.fruitsdelight.init.FruitsDelight;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public enum LangData {
	CHANCE_EFFECT("tooltip.chance", 2, ChatFormatting.GRAY),
	JAM_CONTENT("tooltip.jam_content", 0, ChatFormatting.YELLOW),
	ALLOW_JAM("tooltip.allow_jam", 0, ChatFormatting.GRAY),
	JEI_CAULDRON("jei.cauldron", 0, null),
	JEI_CAULDRON_HEAT("jei.cauldron_heat", 0, null),
	TOOLTIP_JAM("tooltip.jam_block", 0, ChatFormatting.GRAY),
	TOOLTIP_JELLO("tooltip.jello_block", 0, ChatFormatting.GRAY),
	TOOLTIP_PLACE("tooltip.place", 0, ChatFormatting.GRAY),
	TOOLTIP_DURIAN_SEED("tooltip.durian_seed", 0, ChatFormatting.GRAY),
	;

	private final String key;
	private final int arg;
	private final ChatFormatting format;

	LangData(String key, int arg, @Nullable ChatFormatting format) {
		this.key = FruitsDelight.MODID + "." + key;
		this.arg = arg;
		this.format = format;
	}

	public MutableComponent get(Object... args) {
		if (args.length != arg)
			throw new IllegalArgumentException("for " + name() + ": expect " + arg + " parameters, got " + args.length);
		MutableComponent ans = Component.translatable(key, args);
		return format != null ? ans.withStyle(format) : ans;
	}

}
