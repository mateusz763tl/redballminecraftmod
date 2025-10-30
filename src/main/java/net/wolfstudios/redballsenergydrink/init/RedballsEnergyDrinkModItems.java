/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.wolfstudios.redballsenergydrink.init;

import net.wolfstudios.redballsenergydrink.item.RedballItem;
import net.wolfstudios.redballsenergydrink.RedballsEnergyDrinkMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import java.util.function.Function;

public class RedballsEnergyDrinkModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(RedballsEnergyDrinkMod.MODID);
	public static final DeferredItem<Item> REDBALL = register("redball", RedballItem::new);

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}