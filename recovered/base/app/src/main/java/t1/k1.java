package t1;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements ag.g, f2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k1 f32597a = new k1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n2 f32598b = new n2();

    public static final boolean a() {
        Class cls = s.R0;
        try {
            if (s.R0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                s.R0 = cls2;
                s.S0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = s.S0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
