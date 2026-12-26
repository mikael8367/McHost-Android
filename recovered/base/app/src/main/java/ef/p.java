package ef;

import android.app.Activity;
import android.content.Context;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f21068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f21069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f21070d;

    public /* synthetic */ p(l2 l2Var, Activity activity, Context context, int i4) {
        this.f21067a = i4;
        this.f21068b = l2Var;
        this.f21069c = activity;
        this.f21070d = context;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f21067a) {
            case 0:
                Context context = this.f21069c;
                if (context == null) {
                    context = this.f21070d;
                }
                this.f21068b.Q(context);
                break;
            case 1:
                Context context2 = this.f21069c;
                if (context2 == null) {
                    context2 = this.f21070d;
                }
                this.f21068b.Q(context2);
                break;
            case 2:
                Context context3 = this.f21069c;
                if (context3 == null) {
                    context3 = this.f21070d;
                }
                l2 l2Var = this.f21068b;
                l2Var.Q(context3);
                l2Var.u();
                break;
            default:
                Context context4 = this.f21069c;
                if (context4 == null) {
                    context4 = this.f21070d;
                }
                this.f21068b.Q(context4);
                break;
        }
        return vf.r.f34459a;
    }
}
