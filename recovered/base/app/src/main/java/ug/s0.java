package ug;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f33598f;

    public /* synthetic */ s0(Object obj, int i4) {
        this.f33597e = i4;
        this.f33598f = obj;
    }

    @Override // ug.l1
    public final boolean j() {
        switch (this.f33597e) {
        }
        return false;
    }

    @Override // ug.l1
    public final void k(Throwable th2) {
        switch (this.f33597e) {
            case 0:
                ((r0) this.f33598f).a();
                break;
            case 1:
                ((kg.c) this.f33598f).invoke(th2);
                break;
            default:
                m1 m1Var = (m1) this.f33598f;
                Object obj = t1.f33601a.get(i());
                if (!(obj instanceof w)) {
                    m1Var.resumeWith(e0.N(obj));
                } else {
                    m1Var.resumeWith(n5.i(((w) obj).f33614a));
                }
                break;
        }
    }
}
