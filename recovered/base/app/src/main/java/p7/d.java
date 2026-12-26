package p7;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.yo0;
import v7.d0;
import v7.d3;
import v7.e2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f29737b;

    public d(Context context, d0 d0Var) {
        this.f29736a = context;
        this.f29737b = d0Var;
    }

    public final void a(f fVar) {
        e2 e2Var = fVar.f29738a;
        Context context = this.f29736a;
        yl.a(context);
        if (((Boolean) an.f6280c.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new yo0(26, this, e2Var));
                return;
            }
        }
        try {
            this.f29737b.m1(d3.a(context, e2Var));
        } catch (RemoteException e10) {
            a8.m.d("Failed to load ad.", e10);
        }
    }
}
