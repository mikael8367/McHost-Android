package r1;

import cf.rc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends rc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f31225e;

    @Override // cf.rc
    public final boolean f(h hVar) {
        return hVar == this.f31225e.getKey();
    }

    @Override // cf.rc
    public final Object l(h hVar) {
        if (hVar == this.f31225e.getKey()) {
            return this.f31225e.getValue();
        }
        throw new IllegalStateException("Check failed.");
    }
}
