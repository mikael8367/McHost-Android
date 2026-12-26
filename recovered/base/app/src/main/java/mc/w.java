package mc;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.z0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oc.a f28165c = oc.a.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static w f28166d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile SharedPreferences f28167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f28168b;

    public w(ExecutorService executorService) {
        this.f28168b = executorService;
    }

    public static Context a() {
        try {
            ra.e.d();
            ra.e eVarD = ra.e.d();
            eVarD.a();
            return eVarD.f31526a;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized w b() {
        try {
            if (f28166d == null) {
                f28166d = new w(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28166d;
    }

    public final synchronized void c(Context context) {
        if (this.f28167a == null && context != null) {
            this.f28168b.execute(new z0(19, this, context));
        }
    }

    public final void d(long j, String str) {
        if (this.f28167a == null) {
            c(a());
            if (this.f28167a == null) {
                return;
            }
        }
        this.f28167a.edit().putLong(str, j).apply();
    }

    public final void e(String str, double d10) {
        if (this.f28167a == null) {
            c(a());
            if (this.f28167a == null) {
                return;
            }
        }
        this.f28167a.edit().putLong(str, Double.doubleToRawLongBits(d10)).apply();
    }

    public final void f(String str, String str2) {
        if (this.f28167a == null) {
            c(a());
            if (this.f28167a == null) {
                return;
            }
        }
        if (str2 == null) {
            this.f28167a.edit().remove(str).apply();
        } else {
            this.f28167a.edit().putString(str, str2).apply();
        }
    }

    public final void g(String str, boolean z2) {
        if (this.f28167a == null) {
            c(a());
            if (this.f28167a == null) {
                return;
            }
        }
        this.f28167a.edit().putBoolean(str, z2).apply();
    }
}
