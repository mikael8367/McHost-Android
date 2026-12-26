package kf;

import gf.l2;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f26045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f26047d;

    public /* synthetic */ s(l2 l2Var, String str, t0 t0Var, int i4) {
        this.f26044a = i4;
        this.f26045b = l2Var;
        this.f26046c = str;
        this.f26047d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26044a) {
            case 0:
                this.f26045b.H1.j(null);
                this.f26047d.setValue(this.f26046c);
                break;
            default:
                this.f26045b.t();
                this.f26047d.setValue(this.f26046c);
                break;
        }
        return vf.r.f34459a;
    }
}
