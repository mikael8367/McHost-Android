package i3;

import android.content.Context;
import android.os.CancellationSignal;
import cf.hj;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23623a;

    public g(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f23623a = context;
    }

    public Object a(a aVar, cg.c cVar) {
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mVar.u(new e(cancellationSignal, 0));
        q5.j jVar = new q5.j(mVar, 20);
        d dVar = new d(0);
        h hVarB = d7.j.b(new d7.j(this.f23623a, 3), aVar.f23616a);
        if (hVarB == null) {
            jVar.a(new j3.a());
        } else {
            hVarB.onClearCredential(aVar, cancellationSignal, dVar, jVar);
        }
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : r.f34459a;
    }
}
