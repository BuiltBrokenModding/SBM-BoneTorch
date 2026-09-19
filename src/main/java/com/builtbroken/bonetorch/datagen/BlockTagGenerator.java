package com.builtbroken.bonetorch.datagen;

import java.util.concurrent.CompletableFuture;

import com.builtbroken.bonetorch.BoneTorchMod;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.VanillaBlockTagsProvider;
import net.minecraft.tags.BlockTags;

public class BlockTagGenerator extends VanillaBlockTagsProvider {
	public BlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tag(BlockTags.WASHED_AWAY_BY_FLUIDS).add(
			BoneTorchMod.BONETORCH.getKey(),
			BoneTorchMod.WALL_BONETORCH.getKey(),
			BoneTorchMod.COPPER_BONETORCH.getKey(),
			BoneTorchMod.WALL_COPPER_BONETORCH.getKey(),
			BoneTorchMod.SOUL_BONETORCH.getKey(),
			BoneTorchMod.WALL_SOUL_BONETORCH.getKey()
		);
	}
}
