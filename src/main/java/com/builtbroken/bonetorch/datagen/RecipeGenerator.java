package com.builtbroken.bonetorch.datagen;

import com.builtbroken.bonetorch.BoneTorchMod;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public class RecipeGenerator extends RecipeProvider
{
	private final HolderGetter<Item> items;

	public RecipeGenerator(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput)
	{
		super(recipeOutput, advancementOutput);
		items = recipeOutput.lookup(Registries.ITEM);
	}

	@Override
	protected final void buildRecipes()
	{
		ShapedRecipeBuilder.shaped(items,RecipeCategory.DECORATIONS, BoneTorchMod.BONETORCH_ITEM, 4)
		.pattern("C")
		.pattern("B")
		.define('C', ItemTags.COALS)
		.define('B', Tags.Items.BONES)
		.unlockedBy("has_bone", has(Tags.Items.BONES))
		.save(output);
		ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BoneTorchMod.COPPER_BONETORCH_ITEM, 4)
		.pattern("N")
		.pattern("C")
		.pattern("B")
		.define('N', Items.COPPER_NUGGET)
		.define('C', ItemTags.COALS)
		.define('B', Tags.Items.BONES)
		.unlockedBy("has_copper_nugget", has(Items.COPPER_NUGGET))
		.save(output);
		ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BoneTorchMod.SOUL_BONETORCH_ITEM, 4)
		.pattern("C")
		.pattern("B")
		.pattern("S")
		.define('C', ItemTags.COALS)
		.define('B', Tags.Items.BONES)
		.define('S', ItemTags.SOUL_FIRE_BASE_BLOCKS)
		.unlockedBy("has_soul_sand", has(ItemTags.SOUL_FIRE_BASE_BLOCKS))
		.save(output);
	}
}
