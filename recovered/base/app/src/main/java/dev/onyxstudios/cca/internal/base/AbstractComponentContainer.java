package dev.onyxstudios.cca.internal.base;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import java.util.Iterator;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2960;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/AbstractComponentContainer.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/AbstractComponentContainer.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/AbstractComponentContainer.class */
public abstract class AbstractComponentContainer implements ComponentContainer {
    public static final String NBT_KEY = "cardinal_components";
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !AbstractComponentContainer.class.desiredAssertionStatus();
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentContainer
    public void copyFrom(ComponentContainer other) {
        for (ComponentKey<?> key : keys()) {
            Component theirs = key.getInternal(other);
            Component ours = key.getInternal(this);
            if (!$assertionsDisabled && ours == null) {
                throw new AssertionError();
            }
            if (theirs != null && !ours.equals(theirs)) {
                if (ours instanceof CopyableComponent) {
                    CopyableComponent<Component> copyable = (CopyableComponent) ours;
                    copyable.copyFrom(theirs);
                } else {
                    class_2487 tag = new class_2487();
                    theirs.writeToNbt(tag);
                    ours.readFromNbt(tag);
                }
            }
        }
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentContainer, dev.onyxstudios.cca.api.v3.util.NbtSerializable
    public void fromTag(class_2487 tag) {
        Component component;
        if (tag.method_10573(NBT_KEY, 9)) {
            class_2499 componentList = tag.method_10554(NBT_KEY, 10);
            for (int i4 = 0; i4 < componentList.size(); i4++) {
                class_2487 nbt = componentList.method_10602(i4);
                ComponentKey<?> type = ComponentRegistry.get(new class_2960(nbt.method_10558("componentId")));
                if (type != null && (component = type.getInternal(this)) != null) {
                    component.readFromNbt(nbt);
                }
            }
            return;
        }
        if (tag.method_10573(NBT_KEY, 10)) {
            class_2487 componentMap = tag.method_10562(NBT_KEY);
            for (ComponentKey<?> key : keys()) {
                String keyId = key.getId().toString();
                if (componentMap.method_10573(keyId, 10)) {
                    Component component2 = key.getInternal(this);
                    if (!$assertionsDisabled && component2 == null) {
                        throw new AssertionError();
                    }
                    component2.readFromNbt(componentMap.method_10562(keyId));
                    componentMap.method_10551(keyId);
                }
            }
            ComponentsInternals.logDeserializationWarnings(componentMap.method_10541());
        }
    }

    @Override // dev.onyxstudios.cca.api.v3.component.ComponentContainer, dev.onyxstudios.cca.api.v3.util.NbtSerializable
    public class_2487 toTag(class_2487 tag) {
        if (hasComponents()) {
            class_2520 class_2487Var = null;
            class_2487 componentTag = new class_2487();
            for (ComponentKey<?> type : keys()) {
                Component component = type.getFromContainer(this);
                component.writeToNbt(componentTag);
                if (!componentTag.method_33133()) {
                    if (class_2487Var == null) {
                        class_2487Var = new class_2487();
                        tag.method_10566(NBT_KEY, class_2487Var);
                    }
                    class_2487Var.method_10566(type.getId().toString(), componentTag);
                    componentTag = new class_2487();
                }
            }
        }
        return tag;
    }

    public String toString() {
        Iterator<ComponentKey<?>> i4 = keys().iterator();
        if (!i4.hasNext()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        while (true) {
            ComponentKey<?> key = i4.next();
            Component value = key.getInternal(this);
            sb2.append(key);
            sb2.append('=');
            sb2.append(value);
            if (!i4.hasNext()) {
                return sb2.append('}').toString();
            }
            sb2.append(',').append(' ');
        }
    }
}
