package dev.aquafenaa.project_ares.mixin.destroy;

import java.util.List;
import java.util.Objects;

import org.antarcticgardens.newage.content.energiser.EnergiserBlock;
import org.antarcticgardens.newage.tools.StringFormattingTool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.petrolpark.destroy.content.processing.dynamo.DynamoBlockEntity;
import com.simibubi.create.content.processing.basin.BasinOperatingBlockEntity;
import com.simibubi.create.foundation.utility.Lang;

import earth.terrarium.botarium.common.energy.base.BotariumEnergyBlock;
import earth.terrarium.botarium.common.energy.impl.InsertOnlyEnergyContainer;
import earth.terrarium.botarium.common.energy.impl.WrappedBlockEnergyContainer;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.Lazy;

@Mixin(DynamoBlockEntity.class)
public abstract class DynamoElectricityMixin extends BasinOperatingBlockEntity implements BotariumEnergyBlock<WrappedBlockEnergyContainer> {
  private DynamoBlockEntity self() {
    return (DynamoBlockEntity) (Object) this;
  }
  
  public DynamoElectricityMixin(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
    super(typeIn, pos, state);
    Block var10001 = Blocks.AIR;
    Objects.requireNonNull(var10001);
    self().arcFurnaceBlock = Lazy.of(var10001::defaultBlockState);
    self().soundDuration = 0;
  }
  
  @Inject(method = "<init>", at = @At("TAIL"))
  private void onConstructed(CallbackInfo ci) {
    energy = new WrappedBlockEnergyContainer(this, new InsertOnlyEnergyContainer(EnergiserBlock.getCapacity(3)));
  }

  // Copied directly from new age EnergiserBlockEntity
  public WrappedBlockEnergyContainer energy;

  public long lastCharged = -1;

  protected AABB createRenderBoundingBox() {
        var pos = new Vec3(worldPosition.getX(), worldPosition.getY(), worldPosition.getZ());
        return new AABB(pos.add(-1, -3, -1), pos.add(1, 1, 1));
    }


  @Override
  public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
    Lang.translate("tooltip.create_new_age.energy_stats")
        .style(ChatFormatting.WHITE).forGoggles(tooltip);

    Lang.translate("tooltip.create_new_age.energy_stored")
        .style(ChatFormatting.GRAY)
        .forGoggles(tooltip);
    Lang.translate("tooltip.create_new_age.energy_storage", StringFormattingTool.formatLong(energy.getStoredEnergy()),
        StringFormattingTool.formatLong(energy.getMaxCapacity()))
        .style(ChatFormatting.AQUA).forGoggles(tooltip, 1);

    if (lastCharged != -1) {
      Lang.translate("tooltip.create_new_age.energy_usage")
          .style(ChatFormatting.GRAY)
          .forGoggles(tooltip);
      Lang.translate("tooltip.create_new_age.energy_per_tick", StringFormattingTool.formatLong(lastCharged))
          .style(ChatFormatting.AQUA).forGoggles(tooltip, 1);
    }

    return super.addToGoggleTooltip(tooltip, isPlayerSneaking);
  }

  @Override
  public WrappedBlockEnergyContainer getEnergyStorage() {
    return energy;
  }
}
