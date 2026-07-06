package dev.aquafenaa.project_ares.mixin.northstar;

import org.spongepowered.asm.mixin.Mixin;

import com.lightning.northstar.item.armor.IronSpaceSuitArmorItem;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.animatable.GeoItem;

@SuppressWarnings("null")
@Mixin(IronSpaceSuitArmorItem.class)
public abstract class DyeableSpacesuitMixin implements GeoItem, DyeableLeatherItem {
  @Override
  public boolean hasCustomColor(ItemStack stack) {
    CompoundTag tag = stack.getTagElement("display");
    return tag != null && tag.contains("color", Tag.TAG_INT);
  }

  @Override
  public int getColor(ItemStack stack) {
    CompoundTag tag = stack.getTagElement("display");
    return tag != null && tag.contains("color", Tag.TAG_INT) ? tag.getInt("color") : 0xA06540; // default leather color
  }

  @Override
  public void clearColor(ItemStack stack) {
    CompoundTag tag = stack.getTagElement("display");
    if (tag != null && tag.contains("color")) {
      tag.remove("color");
    }
  }

  @Override
  public void setColor(ItemStack stack, int color) {
    stack.getOrCreateTagElement("display").putInt("color", color);
  }
}