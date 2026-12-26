package b8;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zq;
import p7.f;
import v7.r;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(Context context, String str, f fVar, b bVar) {
        z.i(context, "Context cannot be null.");
        z.i(str, "AdUnitId cannot be null.");
        z.i(fVar, "AdRequest cannot be null.");
        z.d("#008 Must be called on the main UI thread.");
        yl.a(context);
        if (((Boolean) an.f6286i.o()).booleanValue()) {
            if (((Boolean) r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new c(context, str, fVar, bVar, 0));
                return;
            }
        }
        new zq(context, str).c(fVar.f29738a, bVar);
    }

    public abstract void b(Activity activity);
}
