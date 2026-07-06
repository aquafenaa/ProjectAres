package dev.aquafenaa.project_ares.mixin.destroy;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import com.petrolpark.destroy.chemistry.legacy.LegacyMixture;
import com.petrolpark.destroy.core.chemistry.vat.Vat;
import com.petrolpark.destroy.core.chemistry.vat.VatControllerBlockEntity;
import com.petrolpark.destroy.core.chemistry.vat.VatFluidTankBehaviour;

import dev.aquafenaa.project_ares.compat.NorthstarDestroyCompat;

@SuppressWarnings("null")
@Mixin(VatControllerBlockEntity.class)
public abstract class VatControllerMixin {
  @Shadow
  protected Optional<Vat> vat;
  @Shadow
  protected LegacyMixture cachedMixture;
  @Shadow
  protected VatFluidTankBehaviour tankBehaviour;
  
  @Shadow
  public Optional<Vat> getVatOptional() {
    return vat;
  };


  /**
   * f
   * 
   * @author aquafenaa
   * @reason 
   */
  @Overwrite(remap = false)
  public void updateCachedMixture() {
    if (!getVatOptional().isPresent()) {
      cachedMixture = NorthstarDestroyCompat.getPlanetAir(tankBehaviour.blockEntity.getLevel().dimension()); // line added
      return;
    };
    cachedMixture = tankBehaviour.getCombinedMixture();
  };
}
