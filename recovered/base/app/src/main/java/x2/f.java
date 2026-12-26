package x2;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import b3.i;
import cf.f0;
import cf.v;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class f extends v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Class f35321l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Constructor f35322m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Method f35323n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Method f35324o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f35325p = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f35326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Constructor f35327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f35328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f35329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f35330i;
    public final Method j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f35331k;

    public f() throws NoSuchMethodException {
        Method methodX;
        Constructor<?> constructor;
        Method methodW;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodW = W(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodX = X(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            methodX = null;
            constructor = null;
            methodW = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f35326e = cls;
        this.f35327f = constructor;
        this.f35328g = methodW;
        this.f35329h = method;
        this.f35330i = method2;
        this.j = method3;
        this.f35331k = methodX;
    }

    public static boolean S(String str, boolean z2, int i4, Object obj) throws NoSuchMethodException {
        V();
        try {
            return ((Boolean) f35323n.invoke(obj, str, Integer.valueOf(i4), Boolean.valueOf(z2))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void V() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f35325p) {
            return;
        }
        f35325p = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f35322m = constructor;
        f35321l = cls;
        f35323n = method2;
        f35324o = method;
    }

    public static Method W(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean R(Context context, Object obj, String str, int i4, int i10, int i11, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f35328g.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i4), Integer.valueOf(i10), Integer.valueOf(i11), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface T(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f35326e, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f35331k.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean U(Object obj) {
        try {
            return ((Boolean) this.f35330i.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method X(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // cf.v
    public final Typeface p(Context context, w2.e eVar, Resources resources, int i4) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f35328g;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                objNewInstance = this.f35327f.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                w2.f[] fVarArr = eVar.f34500a;
                int length = fVarArr.length;
                int i10 = 0;
                while (i10 < length) {
                    w2.f fVar = fVarArr[i10];
                    Context context2 = context;
                    if (R(context2, objNewInstance, fVar.f34501a, fVar.f34505e, fVar.f34502b, fVar.f34503c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.f34504d))) {
                        i10++;
                        context = context2;
                    } else {
                        try {
                            this.j.invoke(objNewInstance, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
                if (U(objNewInstance)) {
                    return T(objNewInstance);
                }
            }
            return null;
        }
        V();
        try {
            Object objNewInstance2 = f35322m.newInstance(null);
            for (w2.f fVar2 : eVar.f34500a) {
                File fileO = f0.o(context);
                if (fileO == null) {
                    return null;
                }
                try {
                    if (f0.j(fileO, resources, fVar2.f34506f)) {
                        if (S(fileO.getPath(), fVar2.f34503c, fVar2.f34502b, objNewInstance2)) {
                            fileO.delete();
                        }
                    }
                } catch (RuntimeException unused3) {
                } finally {
                    fileO.delete();
                }
                return null;
            }
            V();
            try {
                Object objNewInstance3 = Array.newInstance((Class<?>) f35321l, 1);
                Array.set(objNewInstance3, 0, objNewInstance2);
                return (Typeface) f35324o.invoke(null, objNewInstance3);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // cf.v
    public final Typeface q(Context context, i[] iVarArr, int i4) throws IOException {
        Object objNewInstance;
        Typeface typefaceT;
        boolean zBooleanValue;
        if (iVarArr.length >= 1) {
            Method method = this.f35328g;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (i iVar : iVarArr) {
                        if (iVar.f1941e == 0) {
                            Uri uri = iVar.f1937a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, f0.r(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f35327f.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = iVarArr.length;
                        int i10 = 0;
                        boolean z2 = false;
                        while (true) {
                            Method method2 = this.j;
                            if (i10 >= length) {
                                if (!z2) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!U(objNewInstance) || (typefaceT = T(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceT, i4);
                            }
                            i iVar2 = iVarArr[i10];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(iVar2.f1937a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f35329h.invoke(objNewInstance, byteBuffer, Integer.valueOf(iVar2.f1938b), null, Integer.valueOf(iVar2.f1939c), Integer.valueOf(iVar2.f1940d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z2 = true;
                            }
                            i10++;
                            z2 = z2;
                        }
                    }
                } else {
                    i iVarT = t(iVarArr, i4);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(iVarT.f1937a, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(iVarT.f1939c).setItalic(iVarT.f1940d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th2) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // cf.v
    public final Typeface s(Context context, Resources resources, int i4, String str, int i10) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f35328g;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.s(context, resources, i4, str, i10);
        }
        try {
            objNewInstance = this.f35327f.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!R(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.j.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (U(objNewInstance)) {
                return T(objNewInstance);
            }
        }
        return null;
    }
}
