package net.devtech.stacc.mixin;

import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import net.devtech.stacc.StaccGlobals;
import net.minecraft.class_3244;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/CreativeDesyncFixin.class */
@Mixin({class_3244.class})
public class CreativeDesyncFixin {
    @ModifyConstant(method = {"onCreativeInventoryAction"}, constant = {@Constant(intValue = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE)})
    private int max(int old) {
        return StaccGlobals.getMax();
    }
}
