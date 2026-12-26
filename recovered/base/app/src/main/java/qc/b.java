package qc;

import wc.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f30459c;

    public b(u uVar) {
        this.f30459c = uVar;
    }

    @Override // qc.e
    public final boolean a() {
        u uVar = this.f30459c;
        if (!uVar.hasSessionId()) {
            return false;
        }
        if (uVar.m() > 0 || uVar.l() > 0) {
            return true;
        }
        return uVar.p() && uVar.o().l();
    }
}
