package troy.autofish.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(FishingHook.class)
public interface FishingHookAccessor {

    @Accessor("biting")
    boolean autofish$isBiting();

    @Invoker("calculateOpenWater")
    boolean autofish$calculateOpenWater(BlockPos pos);
}
