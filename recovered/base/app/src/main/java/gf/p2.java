package gf;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f22701c;

    public /* synthetic */ p2(Activity activity, l2 l2Var) {
        this.f22699a = 3;
        this.f22701c = activity;
        this.f22700b = l2Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f22699a) {
            case 0:
                l2 l2Var = this.f22700b;
                l2Var.getClass();
                Activity activity = this.f22701c;
                if (activity != null) {
                    l2Var.P(new i1(l2Var, activity, null, 0));
                }
                return vf.r.f34459a;
            case 1:
                this.f22700b.j0(this.f22701c);
                break;
            case 2:
                l2 l2Var2 = this.f22700b;
                l2Var2.getClass();
                Activity activity2 = this.f22701c;
                if (activity2 != null) {
                    l2Var2.S("Microsoft", new i1(l2Var2, activity2, null, 1));
                }
                return vf.r.f34459a;
            case 3:
                Activity activity3 = this.f22701c;
                if (activity3 != null) {
                    l2.o0(this.f22700b, activity3, null, null, 6);
                }
                return vf.r.f34459a;
            default:
                this.f22700b.j0(this.f22701c);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ p2(l2 l2Var, Activity activity, int i4) {
        this.f22699a = i4;
        this.f22700b = l2Var;
        this.f22701c = activity;
    }
}
