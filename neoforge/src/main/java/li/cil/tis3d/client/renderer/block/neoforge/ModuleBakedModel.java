/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.client.renderer.block.neoforge;

import li.cil.tis3d.api.module.traits.neoforge.ModuleWithBakedModelNeoForge;
import li.cil.tis3d.api.util.TransformUtil;
import li.cil.tis3d.common.block.CasingBlock;
import li.cil.tis3d.common.block.entity.CasingBlockEntity;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.DynamicBlockStateModel;

import java.util.List;

public final class ModuleBakedModel implements DynamicBlockStateModel {
    private final BlockStateModel proxy;
    private final Direction direction;

    // --------------------------------------------------------------------- //

    ModuleBakedModel(final BlockStateModel proxy, final Direction direction) {
        this.proxy = proxy;
        this.direction = direction;
    }

    // --------------------------------------------------------------------- //
    // DynamicBlockStateModel

    @Override
    public void collectParts(final BlockAndTintGetter level, final BlockPos pos, final BlockState state,
                             final RandomSource random, final List<BlockStateModelPart> parts) {
        if (level.getBlockEntity(pos) instanceof final CasingBlockEntity casing) {
            final var module = casing.getModule(TransformUtil.toLocal(direction, CasingBlock.getRotation(state)));
            if (module instanceof final ModuleWithBakedModelNeoForge moduleWithModel && moduleWithModel.hasModel()) {
                moduleWithModel.collectParts(level, pos, state, direction, random, parts);
                return;
            }
        }

        proxy.collectParts(level, pos, state, random, parts);
    }

    @SuppressWarnings("deprecation")
    @Override
    public Material.Baked particleMaterial() {
        return proxy.particleMaterial();
    }

    @SuppressWarnings("deprecation")
    @Override
    public int materialFlags() {
        return proxy.materialFlags();
    }

    @Override
    public Material.Baked particleMaterial(final BlockAndTintGetter level, final BlockPos pos, final BlockState state) {
        return proxy.particleMaterial(level, pos, state);
    }

    @Override
    public int materialFlags(final BlockAndTintGetter level, final BlockPos pos, final BlockState state) {
        return proxy.materialFlags(level, pos, state);
    }
}
