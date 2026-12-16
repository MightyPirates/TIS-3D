/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.api.module.traits.fabric;

import li.cil.tis3d.api.module.traits.ModuleWithBakedModel;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Fabric specific specialization of the {@link ModuleWithBakedModel} interface. Use this when using Fabric
 * to emit custom quads for a module.
 */
public interface ModuleWithBakedModelFabric extends ModuleWithBakedModel {
    @Environment(EnvType.CLIENT)
    void emitBlockQuads(final BlockAndTintGetter blockView, final BlockState state, final BlockPos pos, final Direction direction, final RandomSource random, final QuadEmitter emitter);
}
