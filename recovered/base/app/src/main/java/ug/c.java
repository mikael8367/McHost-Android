package ug;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends l1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_disposer$volatile");
    public final /* synthetic */ e C;
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f33518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0 f33519f;

    public c(e eVar, m mVar) {
        this.C = eVar;
        this.f33518e = mVar;
    }

    @Override // ug.l1
    public final boolean j() {
        return false;
    }

    @Override // ug.l1
    public final void k(Throwable th2) throws l0 {
        m mVar = this.f33518e;
        if (th2 != null) {
            mVar.getClass();
            ea.r rVarD = mVar.D(new w(th2, false), null);
            if (rVarD != null) {
                mVar.i(rVarD);
                d dVar = (d) D.get(this);
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.f33529b;
        e eVar = this.C;
        if (atomicIntegerFieldUpdater.decrementAndGet(eVar) == 0) {
            h0[] h0VarArr = eVar.f33530a;
            ArrayList arrayList = new ArrayList(h0VarArr.length);
            for (h0 h0Var : h0VarArr) {
                arrayList.add(h0Var.getCompleted());
            }
            mVar.resumeWith(arrayList);
        }
    }
}
