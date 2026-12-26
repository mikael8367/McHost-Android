package ug;

import cf.hj;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f33529b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0[] f33530a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public e(h0[] h0VarArr) {
        this.f33530a = h0VarArr;
        this.notCompletedCount$volatile = h0VarArr.length;
    }

    public final Object a(cg.c cVar) {
        m mVar = new m(1, hj.l(cVar));
        mVar.s();
        h0[] h0VarArr = this.f33530a;
        int length = h0VarArr.length;
        c[] cVarArr = new c[length];
        for (int i4 = 0; i4 < length; i4++) {
            h0 h0Var = h0VarArr[i4];
            h0Var.start();
            c cVar2 = new c(this, mVar);
            cVar2.f33519f = e0.x(h0Var, true, cVar2);
            cVarArr[i4] = cVar2;
        }
        d dVar = new d(cVarArr);
        for (int i10 = 0; i10 < length; i10++) {
            c cVar3 = cVarArr[i10];
            cVar3.getClass();
            c.D.set(cVar3, dVar);
        }
        if (m.C.get(mVar) instanceof z1) {
            mVar.v(dVar);
        } else {
            dVar.a();
        }
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }
}
