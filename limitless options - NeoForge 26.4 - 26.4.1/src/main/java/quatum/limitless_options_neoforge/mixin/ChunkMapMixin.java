package quatum.limitless_options_neoforge.mixin;

import net.minecraft.server.level.ChunkMap;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import quatum.limitless_options_neoforge.Config;

@Mixin(ChunkMap.class)
public class ChunkMapMixin{
    @Mutable
    @Shadow @Final
    private static int MIN_VIEW_DISTANCE;
    @Mutable
    @Shadow @Final
    public static int MAX_VIEW_DISTANCE;

    @Redirect(method = "setServerViewDistance", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(JII)I"))
    private int redirectClamp(long l, int i, int j) {
        if(Config.RenderDistanzFixValue)
            return Math.clamp(l, 1, Byte.MAX_VALUE - 2);
        return Math.clamp(l, 2, 32);
    }
    @Inject(method = "<clinit>",at = @At("TAIL"))
    private static void ViewdistancesFix(CallbackInfo ci){
        if(Config.RenderDistanzFixValue){
        MIN_VIEW_DISTANCE = 1;
        MAX_VIEW_DISTANCE = Byte.MAX_VALUE -2;
    }}
}
