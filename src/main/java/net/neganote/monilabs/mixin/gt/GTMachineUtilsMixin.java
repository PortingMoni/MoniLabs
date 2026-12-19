package net.neganote.monilabs.mixin.gt;

import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = GTMachineUtils.class, remap = false)
public class GTMachineUtilsMixin {

    // Replaces the 4x in the extreme combustion engine's boost tooltip with 3x.
    // The tooltip is built in a lambda inside registerLargeCombustionEngine, so this has to target that lambda.
    @ModifyConstant(method = "name=/^lambda\\$registerLargeCombustionEngine\\$\\d+$/",
                    constant = @Constant(longValue = 4L))
    private static long monilabs$boostExtremeMultiplier(long original) {
        return 3L;
    }
}
