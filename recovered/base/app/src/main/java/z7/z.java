package z7;

import android.util.Log;
import com.google.android.gms.internal.ads.en;
import com.google.android.gms.internal.ads.h51;
import com.google.android.gms.internal.ads.i51;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends a8.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f37050b = 0;

    public static void k(String str) {
        if (!m()) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.v("Ads", str);
            return;
        }
        b1.p pVar = a8.m.f310a;
        Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
        boolean z2 = true;
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return;
            }
            String str2 = (String) h51Var.next();
            if (z2) {
                Log.v("Ads", str2);
            } else {
                Log.v("Ads-cont", str2);
            }
            z2 = false;
        }
    }

    public static void l(String str, Throwable th2) {
        if (m()) {
            Log.v("Ads", str, th2);
        }
    }

    public static boolean m() {
        return a8.m.j(2) && ((Boolean) en.f7677a.o()).booleanValue();
    }
}
