package e0;

import a2.b0;
import af.x2;
import cf.f0;
import cf.g1;
import cf.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f20361h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m2.l f20362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f20363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m2.b f20364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2.h f20365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f20366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f20367f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f20368g = Float.NaN;

    public b(m2.l lVar, b0 b0Var, m2.b bVar, f2.h hVar) {
        this.f20362a = lVar;
        this.f20363b = b0Var;
        this.f20364c = bVar;
        this.f20365d = hVar;
        this.f20366e = g1.p(b0Var, lVar);
    }

    public final long a(int i4, long j) {
        int i10;
        float f10 = this.f20368g;
        float f11 = this.f20367f;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            float fB = f0.d(c.f20369a, this.f20366e, v.b(0, 0, 15), this.f20364c, this.f20365d, 1, 96).b();
            float fB2 = f0.d(c.f20370b, this.f20366e, v.b(0, 0, 15), this.f20364c, this.f20365d, 2, 96).b() - fB;
            this.f20368g = fB;
            this.f20367f = fB2;
            f11 = fB2;
            f10 = fB;
        }
        if (i4 != 1) {
            int iQ = x2.q((f11 * (i4 - 1)) + f10);
            i10 = iQ >= 0 ? iQ : 0;
            int iG = m2.a.g(j);
            if (i10 > iG) {
                i10 = iG;
            }
        } else {
            i10 = m2.a.i(j);
        }
        return v.a(m2.a.j(j), m2.a.h(j), i10, m2.a.g(j));
    }
}
