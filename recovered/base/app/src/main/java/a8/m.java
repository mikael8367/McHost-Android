package a8;

import android.util.Log;
import com.google.android.gms.internal.ads.ap0;
import com.google.android.gms.internal.ads.h51;
import com.google.android.gms.internal.ads.i51;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b1.p f310a = new b1.p(new ap0(16, 0));

    public static void a(String str) {
        if (!j(3)) {
            return;
        }
        if (str.length() <= 4000) {
            Log.d("Ads", str);
            return;
        }
        b1.p pVar = f310a;
        Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
        boolean z2 = true;
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return;
            }
            String str2 = (String) h51Var.next();
            if (z2) {
                Log.d("Ads", str2);
            } else {
                Log.d("Ads-cont", str2);
            }
            z2 = false;
        }
    }

    public static void b(String str, Throwable th2) {
        if (j(3)) {
            Log.d("Ads", str, th2);
        }
    }

    public static void c(String str) {
        if (!j(6)) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.e("Ads", str);
            return;
        }
        b1.p pVar = f310a;
        Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
        boolean z2 = true;
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return;
            }
            String str2 = (String) h51Var.next();
            if (z2) {
                Log.e("Ads", str2);
            } else {
                Log.e("Ads-cont", str2);
            }
            z2 = false;
        }
    }

    public static void d(String str, Throwable th2) {
        if (j(6)) {
            Log.e("Ads", str, th2);
        }
    }

    public static void e(String str) {
        if (!j(4)) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.i("Ads", str);
            return;
        }
        b1.p pVar = f310a;
        Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
        boolean z2 = true;
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return;
            }
            String str2 = (String) h51Var.next();
            if (z2) {
                Log.i("Ads", str2);
            } else {
                Log.i("Ads-cont", str2);
            }
            z2 = false;
        }
    }

    public static void f(String str) {
        if (!j(5)) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.w("Ads", str);
            return;
        }
        b1.p pVar = f310a;
        Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
        boolean z2 = true;
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return;
            }
            String str2 = (String) h51Var.next();
            if (z2) {
                Log.w("Ads", str2);
            } else {
                Log.w("Ads-cont", str2);
            }
            z2 = false;
        }
    }

    public static void g(String str, Throwable th2) {
        if (j(5)) {
            Log.w("Ads", str, th2);
        }
    }

    public static String h(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4) {
            return str;
        }
        int lineNumber = stackTrace[3].getLineNumber();
        StringBuilder sb2 = new StringBuilder(str.length() + 2 + String.valueOf(lineNumber).length());
        sb2.append(str);
        sb2.append(" @");
        sb2.append(lineNumber);
        return sb2.toString();
    }

    public static void i(String str, Exception exc) {
        if (j(5)) {
            if (exc != null) {
                g(h(str), exc);
            } else {
                f(h(str));
            }
        }
    }

    public static boolean j(int i4) {
        return i4 >= 5 || Log.isLoggable("Ads", i4);
    }
}
