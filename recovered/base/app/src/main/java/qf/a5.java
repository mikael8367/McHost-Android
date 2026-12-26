package qf;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.sw;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h5 f30510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f30512d;

    public /* synthetic */ a5(h5 h5Var, String str, long j, int i4) {
        this.f30509a = i4;
        this.f30510b = h5Var;
        this.f30511c = str;
        this.f30512d = j;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f30509a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                long j = this.f30512d;
                h5 h5Var = this.f30510b;
                i5 i5Var = h5Var.f30685b;
                xg.h1 h1Var = h5Var.f30694l;
                if (i5Var.f30723b && i5Var.f30724c && i5Var.f30725d) {
                    String str = this.f30511c;
                    Log.d("MChostAds", "rewarded_load_start id=".concat(str));
                    a8.g gVar = ff.f.f21752a;
                    ff.f.a(ff.b.f21739b, ff.d.f21745a, ff.a.f21732a);
                    try {
                        Context context = h5Var.f30684a;
                        String string = context.getString(R.string.admob_rewarded_ad_unit_id);
                        kotlin.jvm.internal.m.e(string, "getString(...)");
                        sw.a(context, string, new p7.f(new p7.e(2)), new f5(h5Var, j, str));
                    } catch (Exception e10) {
                        a8.g gVar2 = ff.f.f21752a;
                        ff.f.a(ff.b.f21739b, ff.d.f21747c, ff.a.C);
                        Boolean bool = Boolean.FALSE;
                        h1Var.getClass();
                        h1Var.k(null, bool);
                        Long lA = i5Var.a(SystemClock.elapsedRealtime());
                        Log.w("MChostAds", "rewarded_load_exception id=".concat(str), e10);
                        h5Var.b("The ad could not load. Please try again later.");
                        h5Var.f(lA);
                    }
                } else {
                    i5Var.a(SystemClock.elapsedRealtime());
                    Boolean bool2 = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool2);
                    h5Var.b("Ads are not available right now.");
                }
                break;
            default:
                h5 h5Var2 = this.f30510b;
                h5Var2.e(new a5(h5Var2, this.f30511c, this.f30512d, 0));
                break;
        }
        return rVar;
        return rVar;
    }
}
