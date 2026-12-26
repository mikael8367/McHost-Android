package kf;

import android.content.Context;
import cf.p4;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f25953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f25954c;

    public /* synthetic */ f(l2 l2Var, xe.g gVar, int i4) {
        this.f25952a = i4;
        this.f25953b = l2Var;
        this.f25954c = gVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f25952a) {
            case 0:
                this.f25953b.Y(this.f25954c);
                break;
            default:
                l2 l2Var = this.f25953b;
                l2Var.getClass();
                l2Var.f22590m0.j(null);
                Context context = l2Var.f22556a;
                qf.t.p(context);
                l2Var.f22583k.getClass();
                xe.g gVar = this.f25954c;
                qf.t.C(context, p4.w(context, gVar));
                l2Var.k0(gVar);
                break;
        }
        return vf.r.f34459a;
    }
}
