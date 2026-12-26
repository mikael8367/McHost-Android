package x;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements q1.h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f35220b = new m(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f35221c = new m(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35222a;

    public /* synthetic */ m(int i4) {
        this.f35222a = i4;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        switch (this.f35222a) {
            case 0:
                return j0Var.E(m2.a.j(j), m2.a.i(j), wf.u.f35061a, l.f35213b);
            default:
                return j0Var.E(m2.a.f(j) ? m2.a.h(j) : 0, m2.a.e(j) ? m2.a.g(j) : 0, wf.u.f35061a, l.f35217f);
        }
    }
}
