/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.mixin.neoforge;

import li.cil.tis3d.api.module.traits.neoforge.ModuleWithBakedModelNeoForge;
import li.cil.tis3d.common.module.FacadeModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

@Mixin(FacadeModule.class)
public abstract class MixinFacadeModule implements ModuleWithBakedModelNeoForge {
    @Shadow(remap = false)
    private BlockState facadeState;

    @Override
    public void collectParts(final BlockAndTintGetter level, final BlockPos pos, final BlockState state, final Direction direction, final RandomSource random, final List<BlockStateModelPart> parts) {
        final var model = Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(facadeState);

        final List<BlockStateModelPart> facadeParts = new ArrayList<>();
        model.collectParts(level, pos, facadeState, random, facadeParts);

        for (final BlockStateModelPart part : facadeParts) {
            final List<BakedQuad> quads = part.getQuads(direction);
            if (!quads.isEmpty()) {
                parts.add(new SingleFacePart(quads, direction, part.useAmbientOcclusion(), part.particleMaterial(),
                    part.materialFlags()));
            }
        }
    }

    private record SingleFacePart(List<BakedQuad> quads, Direction direction, boolean useAmbientOcclusion,
                                  Material.Baked particleMaterial, int materialFlags) implements BlockStateModelPart {
        @Override
        public List<BakedQuad> getQuads(@Nullable final Direction side) {
            return side == direction ? quads : List.of();
        }
    }
}
