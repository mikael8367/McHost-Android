package com.llamalad7.mixinextras.sugar.impl.ref;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalByteRef;
import com.llamalad7.mixinextras.sugar.ref.LocalCharRef;
import com.llamalad7.mixinextras.sugar.ref.LocalDoubleRef;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalLongRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.llamalad7.mixinextras.sugar.ref.LocalShortRef;
import com.llamalad7.mixinextras.utils.ASMUtils;
import com.llamalad7.mixinextras.utils.PackageUtils;
import org.apache.commons.lang3.StringUtils;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/ref/LocalRefUtils.class */
public class LocalRefUtils {
    public static Class<?> getInterfaceFor(Type type) {
        if (!ASMUtils.isPrimitive(type)) {
            return LocalRef.class;
        }
        switch (type.getDescriptor().charAt(0)) {
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                return LocalByteRef.class;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                return LocalCharRef.class;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                return LocalDoubleRef.class;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED_VALUE:
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'T':
            case 'U':
            case 'V':
            case 'W':
            case 'X':
            case 'Y':
            default:
                throw new IllegalStateException("Illegal descriptor " + type.getDescriptor());
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_STARTED_VALUE:
                return LocalFloatRef.class;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME_VALUE:
                return LocalIntRef.class;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME_VALUE:
                return LocalLongRef.class;
            case 'S':
                return LocalShortRef.class;
            case 'Z':
                return LocalBooleanRef.class;
        }
    }

    public static Type getTargetType(Type type, Type generic) {
        if (type.getSort() != 10 || !type.getClassName().startsWith(PackageUtils.getPackage())) {
            return type;
        }
        switch (StringUtils.substringAfterLast(type.getInternalName(), "/")) {
            case "LocalBooleanRef":
                return Type.BOOLEAN_TYPE;
            case "LocalByteRef":
                return Type.BYTE_TYPE;
            case "LocalCharRef":
                return Type.CHAR_TYPE;
            case "LocalDoubleRef":
                return Type.DOUBLE_TYPE;
            case "LocalFloatRef":
                return Type.FLOAT_TYPE;
            case "LocalIntRef":
                return Type.INT_TYPE;
            case "LocalLongRef":
                return Type.LONG_TYPE;
            case "LocalShortRef":
                return Type.SHORT_TYPE;
            case "LocalRef":
                if (generic == null) {
                    throw new IllegalStateException("LocalRef must have a concrete type argument!");
                }
                return generic;
            default:
                return type;
        }
    }

    public static void generateWrapping(IMixinInfo mixin, InsnList insns, Type innerType, Runnable load) {
        String refImpl = LocalRefClassGenerator.getInstance().getForType(mixin, innerType);
        insns.add(new TypeInsnNode(187, refImpl));
        insns.add(new InsnNode(89));
        load.run();
        insns.add(new MethodInsnNode(183, refImpl, "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, new Type[]{getErasedType(innerType)}), false));
    }

    public static void generateUnwrapping(InsnList insns, Type innerType, Runnable load) {
        String refInterface = Type.getInternalName(getInterfaceFor(innerType));
        load.run();
        insns.add(new MethodInsnNode(ModuleDescriptor.MODULE_VERSION, refInterface, "get", Type.getMethodDescriptor(getErasedType(innerType), new Type[0]), true));
        if (!ASMUtils.isPrimitive(innerType)) {
            insns.add(new TypeInsnNode(192, innerType.getInternalName()));
        }
    }

    private static Type getErasedType(Type actual) {
        return ASMUtils.isPrimitive(actual) ? actual : Type.getType(Object.class);
    }
}
