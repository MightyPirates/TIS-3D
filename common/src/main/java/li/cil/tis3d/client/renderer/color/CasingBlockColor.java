/* SPDX-License-Identifier: MIT */

package li.cil.tis3d.client.renderer.color;

import li.cil.tis3d.api.machine.Face;
import li.cil.tis3d.api.module.Module;
import li.cil.tis3d.api.module.traits.ModuleWithBakedModel;
import li.cil.tis3d.common.block.entity.CasingBlockEntity;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.OptionalInt;

public final class CasingBlockColor implements BlockTintSource {
    @Override
    public int color(final BlockState state) {
        return -1;
    }

    @Override
    public int colorInWorld(final BlockState state, final BlockAndTintGetter level, final BlockPos pos) {
        final BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof final CasingBlockEntity casing) {
            for (final Face face : Face.VALUES) {
                final Module module = casing.getModule(face);
                if (module instanceof final ModuleWithBakedModel moduleWithModel) {
                    if (moduleWithModel.hasModel()) {
                        final OptionalInt optional = moduleWithModel.getTintColor(level, pos);
                        if (optional.isPresent()) {
                            return optional.getAsInt();
                        }
                    }
                }
            }
        }

        return -1;
    }
}
