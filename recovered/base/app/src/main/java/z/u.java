package z;

import cf.l3;
import l0.a1;
import l0.h2;
import l0.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f36866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36867b;

    public u(int i4) {
        int i10 = (i4 / 30) * 30;
        this.f36866a = l0.p.M(l3.L(Math.max(i10 - 100, 0), i10 + 130), o0.f26392e);
        this.f36867b = i4;
    }

    @Override // l0.h2
    public final Object getValue() {
        return (pg.g) this.f36866a.getValue();
    }
}
