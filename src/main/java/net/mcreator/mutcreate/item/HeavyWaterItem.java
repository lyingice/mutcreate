package net.mcreator.mutcreate.item;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.*;
import net.minecraft.network.chat.Component;

import net.mcreator.mutcreate.init.MutcreateModFluids;

import java.util.List;

public class HeavyWaterItem extends BucketItem {
	public HeavyWaterItem() {
		super(MutcreateModFluids.HEAVY_WATER.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.EPIC));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, context, list, flag);
		list.add(Component.translatable("item.mutcreate.heavy_water_bucket.description_0"));
	}
}