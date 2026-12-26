package v7;

import com.google.android.gms.internal.ads.zq;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a3 extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p7.u f34019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zq f34020b;

    public a3(p7.u uVar, zq zqVar) {
        this.f34019a = uVar;
        this.f34020b = zqVar;
    }

    @Override // v7.a0
    public final void c() {
        zq zqVar;
        p7.u uVar = this.f34019a;
        if (uVar == null || (zqVar = this.f34020b) == null) {
            return;
        }
        uVar.b(zqVar);
    }

    @Override // v7.a0
    public final void s0(z1 z1Var) {
        p7.u uVar = this.f34019a;
        if (uVar != null) {
            uVar.a(z1Var.f());
        }
    }
}
