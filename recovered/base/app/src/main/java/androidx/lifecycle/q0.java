package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f1491f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f1494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f5.e f1496e;

    public q0(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f1492a = linkedHashMap;
        this.f1493b = new LinkedHashMap();
        this.f1494c = new LinkedHashMap();
        this.f1495d = new LinkedHashMap();
        this.f1496e = new p0(this, 0);
        linkedHashMap.putAll(map);
    }

    public static Bundle a(q0 q0Var) {
        LinkedHashMap linkedHashMap = q0Var.f1492a;
        for (Map.Entry entry : wf.z.y0(q0Var.f1493b).entrySet()) {
            q0Var.c(((f5.e) entry.getValue()).a(), (String) entry.getKey());
        }
        Set<String> setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(linkedHashMap.get(str));
        }
        vf.g[] gVarArr = {new vf.g("keys", arrayList), new vf.g("values", arrayList2)};
        Bundle bundle = new Bundle(2);
        for (int i4 = 0; i4 < 2; i4++) {
            vf.g gVar = gVarArr[i4];
            String str2 = (String) gVar.f34445a;
            Object obj = gVar.f34446b;
            if (obj == null) {
                bundle.putString(str2, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str2, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str2, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str2, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str2, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str2, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str2, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str2, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str2, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str2, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str2, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str2, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str2, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str2, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str2, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str2, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str2, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str2, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str2, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                kotlin.jvm.internal.m.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str2, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str2, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                    }
                    bundle.putSerializable(str2, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str2, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str2, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str2, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                }
                bundle.putSizeF(str2, (SizeF) obj);
            }
        }
        return bundle;
    }

    public final Object b(String str) {
        LinkedHashMap linkedHashMap = this.f1492a;
        try {
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            if (this.f1494c.remove(str) != null) {
                throw new ClassCastException();
            }
            this.f1495d.remove(str);
            return null;
        }
    }

    public final void c(Object obj, String key) {
        kotlin.jvm.internal.m.f(key, "key");
        if (obj != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= 29) {
                    throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
                }
                Class cls = f1491f[i4];
                kotlin.jvm.internal.m.c(cls);
                if (cls.isInstance(obj)) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        Object obj2 = this.f1494c.get(key);
        e0 e0Var = obj2 instanceof e0 ? (e0) obj2 : null;
        if (e0Var != null) {
            e0Var.i(obj);
        } else {
            this.f1492a.put(key, obj);
        }
        xg.q0 q0Var = (xg.q0) this.f1495d.get(key);
        if (q0Var == null) {
            return;
        }
        ((xg.h1) q0Var).j(obj);
    }

    public q0() {
        this.f1492a = new LinkedHashMap();
        this.f1493b = new LinkedHashMap();
        this.f1494c = new LinkedHashMap();
        this.f1495d = new LinkedHashMap();
        this.f1496e = new p0(this, 0);
    }
}
