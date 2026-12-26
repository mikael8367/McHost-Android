package q5;

import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends b {
    @Override // q5.c
    public final boolean b() {
        if (!super.b() || !e0.l("MULTI_PROCESS")) {
            return false;
        }
        int i4 = p5.d.f29634a;
        if (n.f30345e.b()) {
            return p.f30351a.getStatics().isMultiProcessEnabled();
        }
        throw n.a();
    }
}
