package bluebird.recolor.mixin;

import org.spongepowered.asm.mixin.Mixin;
//? >= 26.4 {
import bluebird.recolor.Colors;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {
    @ModifyArg(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"), index = 4)
    public int recolor$extractQuickCraftBackground(int color) {
        // Apparently it's official name is quick craft. You learn something new every day.
        return Colors.slotDragBackground;
    }
}
//?} else {
/*import net.minecraft.client.Minecraft;
@Mixin(Minecraft.class)
public class SlotWidgetMixin {}
*///?}