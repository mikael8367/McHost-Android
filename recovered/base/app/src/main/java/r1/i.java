package r1;

import cf.rc;
import l0.a1;
import l0.o0;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends rc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f31234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f31235f = p.M(null, o0.f26392e);

    public i(h hVar) {
        this.f31234e = hVar;
    }

    @Override // cf.rc
    public final boolean f(h hVar) {
        return hVar == this.f31234e;
    }

    @Override // cf.rc
    public final Object l(h hVar) {
        if (hVar != this.f31234e) {
            throw new IllegalStateException("Check failed.");
        }
        Object value = this.f31235f.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}
