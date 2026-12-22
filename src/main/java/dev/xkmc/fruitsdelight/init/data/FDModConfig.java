package dev.xkmc.fruitsdelight.init.data;

/** Plain defaults. A config file can replace these later. */
public class FDModConfig {

	public static class Server {
		public double fruitsGrowChance = 0.1;
		public double fruitsDropChance = 0.1;
		public double flowerDecayChance = 0.1;
		public double peachGrowChance = 0.1;
		public double peachFruitChance = 0.3;
		public double peachDecayChance = 0.1;
		public int rageEffectRange = 24;
		public int healEffectRange = 6;
		public int alienatingEffectRange = 12;
	}

	public static class Common {
		public boolean enableCauldronRecipe = true;
	}

	public static final Common COMMON = new Common();
	public static final Server SERVER = new Server();

	public static void init() {
	}

}
