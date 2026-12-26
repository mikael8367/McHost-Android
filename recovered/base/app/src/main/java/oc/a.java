package oc;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f28599c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f28600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28601b = false;

    public a() {
        b bVar;
        synchronized (b.class) {
            try {
                if (b.f28602b == null) {
                    b.f28602b = new b(0);
                }
                bVar = b.f28602b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f28600a = bVar;
    }

    public static a d() {
        if (f28599c == null) {
            synchronized (a.class) {
                try {
                    if (f28599c == null) {
                        f28599c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f28599c;
    }

    public final void a(String str) {
        if (this.f28601b) {
            this.f28600a.getClass();
            Log.d("FirebasePerformance", str);
        }
    }

    public final void b(String str, Object... objArr) {
        if (this.f28601b) {
            String str2 = String.format(Locale.ENGLISH, str, objArr);
            this.f28600a.getClass();
            Log.d("FirebasePerformance", str2);
        }
    }

    public final void c(String str, Object... objArr) {
        if (this.f28601b) {
            String str2 = String.format(Locale.ENGLISH, str, objArr);
            this.f28600a.getClass();
            Log.e("FirebasePerformance", str2);
        }
    }

    public final void e(String str, Object... objArr) {
        if (this.f28601b) {
            String str2 = String.format(Locale.ENGLISH, str, objArr);
            this.f28600a.getClass();
            Log.i("FirebasePerformance", str2);
        }
    }

    public final void f(String str) {
        if (this.f28601b) {
            this.f28600a.getClass();
            Log.w("FirebasePerformance", str);
        }
    }

    public final void g(String str, Object... objArr) {
        if (this.f28601b) {
            String str2 = String.format(Locale.ENGLISH, str, objArr);
            this.f28600a.getClass();
            Log.w("FirebasePerformance", str2);
        }
    }
}
