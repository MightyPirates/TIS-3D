/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.data.neoforge;

import dev.architectury.registry.registries.RegistrySupplier;
import li.cil.tis3d.api.API;
import li.cil.tis3d.common.tags.BlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagCopyingItemTagProvider;

import java.util.concurrent.CompletableFuture;

import static li.cil.tis3d.common.item.Items.*;
import static li.cil.tis3d.common.tags.ItemTags.*;

public final class ModItemTagsProvider extends BlockTagCopyingItemTagProvider {
    public ModItemTagsProvider(final PackOutput output, final CompletableFuture<HolderLookup.Provider> lookupProvider, final CompletableFuture<TagsProvider.TagLookup<Block>> blockTags) {
        super(output, lookupProvider, blockTags, API.MOD_ID);
    }

    @Override
    protected void addTags(final HolderLookup.Provider provider) {
        copy(BlockTags.COMPUTERS, COMPUTERS);

        tag(MODULES).add(
            key(AUDIO_MODULE),
            key(DISPLAY_MODULE),
            key(EXECUTION_MODULE),
            key(FACADE_MODULE),
            key(INFRARED_MODULE),
            key(KEYPAD_MODULE),
            key(QUEUE_MODULE),
            key(RANDOM_MODULE),
            key(RANDOM_ACCESS_MEMORY_MODULE),
            key(READ_ONLY_MEMORY_MODULE),
            key(REDSTONE_MODULE),
            key(SEQUENCER_MODULE),
            key(SERIAL_PORT_MODULE),
            key(STACK_MODULE),
            key(TERMINAL_MODULE),
            key(TIMER_MODULE)
        );

        tag(BOOKS).add(
            key(BOOK_CODE),
            key(BOOK_MANUAL),
            ItemIds.BOOK,
            ItemIds.ENCHANTED_BOOK,
            ItemIds.WRITABLE_BOOK,
            ItemIds.WRITTEN_BOOK
        );

        tag(KEYS).add(
            key(KEY),
            key(KEY_CREATIVE)
        );
    }

    // --------------------------------------------------------------------- //

    private static ResourceKey<Item> key(final RegistrySupplier<? extends Item> entry) {
        return ResourceKey.create(Registries.ITEM, entry.getId());
    }
}
