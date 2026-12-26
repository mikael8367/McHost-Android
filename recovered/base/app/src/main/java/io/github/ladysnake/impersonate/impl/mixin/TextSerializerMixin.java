package io.github.ladysnake.impersonate.impl.mixin;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import io.github.ladysnake.impersonate.impl.ImpersonateTextContent;
import java.lang.reflect.Type;
import net.minecraft.class_2561;
import net.minecraft.class_7417;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/TextSerializerMixin.class */
@Mixin({class_2561.class_2562.class})
public class TextSerializerMixin {
    @Inject(method = {"serialize(Lnet/minecraft/text/Text;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/text/TextContent;EMPTY:Lnet/minecraft/text/TextContent;", opcode = 178)}, locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
    private void serializeImpersonateTexts(class_2561 text, Type type, JsonSerializationContext jsonSerializationContext, CallbackInfoReturnable<JsonElement> cir, JsonObject jsonObject, class_7417 textContent) {
        if (textContent instanceof ImpersonateTextContent) {
            ImpersonateTextContent cnt = (ImpersonateTextContent) textContent;
            jsonObject.addProperty("text", cnt.getString());
            cir.setReturnValue(jsonObject);
        }
    }
}
