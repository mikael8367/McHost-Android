package v;

import cf.rc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends x0.n implements r1.e {
    public boolean J;
    public final r1.i K;

    public n0(boolean z2) {
        this.J = z2;
        r1.h hVar = androidx.compose.foundation.gestures.a.f1123c;
        Boolean bool = Boolean.TRUE;
        r1.i iVar = new r1.i(hVar);
        iVar.f31235f.setValue(bool);
        this.K = iVar;
    }

    @Override // r1.e
    public final rc R() {
        return this.J ? this.K : r1.b.f31226e;
    }
}
