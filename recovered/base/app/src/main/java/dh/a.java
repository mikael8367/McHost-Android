package dh;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ug.l;
import ug.l0;
import ug.l2;
import ug.m;
import zg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements l, l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f20315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f20316b;

    public a(b bVar, m mVar) {
        this.f20316b = bVar;
        this.f20315a = mVar;
    }

    @Override // ug.l2
    public final void a(r rVar, int i4) {
        this.f20315a.a(rVar, i4);
    }

    @Override // ug.l
    public final void c(Object obj, kg.f fVar) throws l0 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.D;
        b bVar = this.f20316b;
        atomicReferenceFieldUpdater.set(bVar, null);
        af.i iVar = new af.i(bVar, this);
        m mVar = this.f20315a;
        mVar.A(vf.r.f34459a, mVar.f33580c, new bf.l2(iVar, 10));
    }

    @Override // ug.l
    public final ea.r d(Object obj, kg.f fVar) {
        b bVar = this.f20316b;
        bf.l2 l2Var = new bf.l2(bVar, this);
        ea.r rVarD = this.f20315a.D((vf.r) obj, l2Var);
        if (rVarD != null) {
            b.D.set(bVar, null);
        }
        return rVarD;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return this.f20315a.f33575e;
    }

    @Override // ug.l
    public final boolean h(Throwable th2) {
        return this.f20315a.h(th2);
    }

    @Override // ug.l
    public final void i(Object obj) throws l0 {
        this.f20315a.i(obj);
    }

    @Override // ug.l
    public final boolean isActive() {
        return this.f20315a.isActive();
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        this.f20315a.resumeWith(obj);
    }
}
