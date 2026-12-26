package z7;

import android.content.Context;
import com.google.android.gms.internal.ads.bc1;
import com.google.android.gms.internal.ads.ib;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.sb;
import com.google.android.gms.internal.ads.xa;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zu;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ib f37032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f37033b = new Object();

    public r(Context context) {
        ib ibVar;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f37033b) {
            try {
                if (f37032a == null) {
                    yl.a(context);
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.F5)).booleanValue()) {
                        ibVar = k.B(context);
                    } else {
                        ibVar = new ib(new sb(new oa0(context.getApplicationContext())), new zu(new bc1(19)));
                        ibVar.a();
                    }
                    f37032a = ibVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final p a(int i4, String str, HashMap map, byte[] bArr) {
        p pVar = new p();
        u0.m mVar = new u0.m(this, str, pVar);
        a8.j jVar = new a8.j();
        o oVar = new o(this, i4, str, pVar, mVar, bArr, map, jVar);
        if (a8.j.c()) {
            try {
                Map mapE = oVar.e();
                byte[] bArr2 = bArr == null ? null : bArr;
                if (a8.j.c()) {
                    jVar.e("onNetworkRequest", new we.m(str, "GET", mapE, bArr2));
                }
            } catch (xa e10) {
                String message = e10.getMessage();
                int i10 = z.f37050b;
                a8.m.f(message);
            }
        }
        f37032a.b(oVar);
        return pVar;
    }
}
