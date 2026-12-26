package ef;

import android.app.Activity;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f20923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f20924c;

    public /* synthetic */ c0(l2 l2Var, Activity activity, int i4) {
        this.f20922a = i4;
        this.f20923b = l2Var;
        this.f20924c = activity;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        String period = (String) obj;
        switch (this.f20922a) {
            case 0:
                kotlin.jvm.internal.m.f(period, "period");
                l2.T(this.f20923b, this.f20924c, period);
                break;
            default:
                kotlin.jvm.internal.m.f(period, "period");
                l2.T(this.f20923b, this.f20924c, period);
                break;
        }
        return vf.r.f34459a;
    }
}
