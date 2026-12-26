package qf;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h5 f30549b;

    public /* synthetic */ b5(h5 h5Var, int i4) {
        this.f30548a = i4;
        this.f30549b = h5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f30548a;
        h5 h5Var = this.f30549b;
        switch (i4) {
            case 0:
                h5Var.f30690g = null;
                h5Var.d();
                break;
            case 1:
                Log.d("MChostAds", "rewarded_wait_timeout id=" + h5Var.f30688e);
                a8.g gVar = ff.f.f21752a;
                ff.f.a(ff.b.f21739b, ff.d.H, ff.a.f21732a);
                h5Var.b("The ad is taking longer to load. Please try again shortly.");
                break;
            default:
                h5Var.i();
                h5Var.d();
                break;
        }
    }
}
