package p7;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.xn;
import v7.g0;
import v7.o2;
import v7.p2;
import v7.y2;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f29735b;

    public c(Context context, String str) {
        z.i(context, "context cannot be null");
        v7.n nVar = v7.p.f34156g.f34158b;
        is isVar = new is();
        nVar.getClass();
        g0 g0Var = (g0) new v7.j(nVar, context, str, isVar).d(context, false);
        this.f29734a = context;
        this.f29735b = g0Var;
    }

    public final d a() {
        Context context = this.f29734a;
        try {
            return new d(context, this.f29735b.zze());
        } catch (RemoteException e10) {
            a8.m.d("Failed to build AdLoader.", e10);
            return new d(context, new o2(new p2()));
        }
    }

    public final void b(f8.c cVar) {
        try {
            g0 g0Var = this.f29735b;
            boolean z2 = cVar.f21660a;
            boolean z8 = cVar.f21662c;
            int i4 = cVar.f21663d;
            t tVar = cVar.f21664e;
            g0Var.q2(new xn(4, z2, -1, z8, i4, tVar != null ? new y2(tVar) : null, cVar.f21665f, cVar.f21661b, cVar.f21667h, cVar.f21666g, cVar.f21668i - 1));
        } catch (RemoteException e10) {
            a8.m.g("Failed to specify native ad options", e10);
        }
    }
}
