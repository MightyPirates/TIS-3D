/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.data.neoforge;

import dev.architectury.registry.registries.RegistrySupplier;
import li.cil.tis3d.api.API;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

import static li.cil.tis3d.common.block.Blocks.CASING;
import static li.cil.tis3d.common.block.Blocks.CONTROLLER;
import static li.cil.tis3d.common.tags.BlockTags.COMPUTERS;

public final class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(final PackOutput output, final CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, API.MOD_ID);
    }

    @Override
    protected void addTags(final HolderLookup.Provider provider) {
        tag(COMPUTERS).add(
            key(CASING),
            key(CONTROLLER)
        );
    }

    // --------------------------------------------------------------------- //

    private static ResourceKey<Block> key(final RegistrySupplier<? extends Block> entry) {
        return ResourceKey.create(Registries.BLOCK, entry.getId());
    }
}
