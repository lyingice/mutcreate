package net.mcreator.mutcreate.block;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import com.simibubi.create.content.equipment.armor.BacktankItem;
import com.simibubi.create.content.equipment.armor.BacktankUtil;
import com.simibubi.create.foundation.blockEntity.ComparatorUtil;
import com.simibubi.create.foundation.particle.AirParticleData;
import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.math.VecHelper;
import net.mcreator.mutcreate.api.armor.IAirBonus;
import net.mcreator.mutcreate.api.armor.IBacktankBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public abstract class MutCreateBacktankBlockEntity extends BacktankBlockEntity implements IBacktankBlockEntity {

    public MutCreateBacktankBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public float getBacktankSpeed() {
        return getSpeed();
    }
    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        CreateLang.translate("gui.goggles.kinetic_stats")
                .forGoggles(tooltip);

        float stressTotal = Math.abs(getTheoreticalSpeed());
        CreateLang.translate("tooltip.stressImpact")
                .style(ChatFormatting.GRAY)
                .forGoggles(tooltip);
        CreateLang.number(stressTotal)
                .translate("generic.unit.stress")
                .style(ChatFormatting.AQUA)
                .space()
                .add(CreateLang.translate("gui.goggles.at_current_speed")
                        .style(ChatFormatting.DARK_GRAY))
                .forGoggles(tooltip, 1);

        int maxAir = BacktankUtil.maxAir(0);
        if (this instanceof IAirBonus bonus) {
            maxAir += bonus.getAirBonus();
        }
        CreateLang.text("Air:")
                .style(ChatFormatting.GRAY)
                .forGoggles(tooltip, 1);
        CreateLang.number(airLevel)
                .add(Component.literal(" / "))
                .add(CreateLang.number(maxAir))
                .style(ChatFormatting.GRAY)
                .forGoggles(tooltip, 1);

        return true;
    }
}