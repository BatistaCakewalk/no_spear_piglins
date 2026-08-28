package dev.batista.no_spear_piglins.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.entity.monster.piglin.Piglin;


@Mixin(Piglin.class)
public class PiglinMixin {

    @Inject(method = "createSpawnWeapon", at = @At("RETURN"), cancellable = true)
    private void onCreateSpawnWeapon(CallbackInfoReturnable<ItemStack> cir) {
        if (cir.getReturnValue().getItem() == Items.GOLDEN_SPEAR) {
            cir.setReturnValue(new ItemStack(Items.GOLDEN_SWORD));
        }
    }
}
