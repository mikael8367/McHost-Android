package ug;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class k1 extends t1 implements u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33569c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(i1 i1Var) {
        super(true);
        boolean z2 = true;
        D(i1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f33602b;
        p pVar = (p) atomicReferenceFieldUpdater.get(this);
        q qVar = pVar instanceof q ? (q) pVar : null;
        if (qVar == null) {
            z2 = false;
            break;
        }
        t1 t1VarI = qVar.i();
        while (!t1VarI.x()) {
            p pVar2 = (p) atomicReferenceFieldUpdater.get(t1VarI);
            q qVar2 = pVar2 instanceof q ? (q) pVar2 : null;
            if (qVar2 == null) {
                z2 = false;
                break;
            }
            t1VarI = qVar2.i();
        }
        this.f33569c = z2;
    }

    @Override // ug.t1
    public final boolean x() {
        return this.f33569c;
    }

    @Override // ug.t1
    public final boolean z() {
        return true;
    }
}
