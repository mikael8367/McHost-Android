package r5;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f31481b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile v f31482c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31483a;

    public v(int i4) {
        this.f31483a = i4;
    }

    public static v e() {
        v vVar;
        synchronized (f31481b) {
            try {
                if (f31482c == null) {
                    f31482c = new v(3);
                }
                vVar = f31482c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vVar;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public final void a(String str, String str2) {
        if (this.f31483a <= 3) {
            Log.d(str, str2);
        }
    }

    public final void b(String str, String str2, Throwable th2) {
        if (this.f31483a <= 3) {
            Log.d(str, str2, th2);
        }
    }

    public final void c(String str, String str2) {
        if (this.f31483a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void d(String str, String str2, Throwable th2) {
        if (this.f31483a <= 6) {
            Log.e(str, str2, th2);
        }
    }

    public final void f(String str, String str2) {
        if (this.f31483a <= 4) {
            Log.i(str, str2);
        }
    }

    public final void h(String str, String str2) {
        if (this.f31483a <= 5) {
            Log.w(str, str2);
        }
    }
}
