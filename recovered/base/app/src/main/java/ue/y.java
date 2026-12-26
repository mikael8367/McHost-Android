package ue;

import android.os.SystemClock;
import android.util.Log;
import com.mcdroid.MainActivity;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33508d;

    public /* synthetic */ y(c0 c0Var, int i4, MainActivity mainActivity) {
        this.f33505a = 0;
        this.f33507c = c0Var;
        this.f33506b = i4;
        this.f33508d = mainActivity;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f33505a;
        int i10 = this.f33506b;
        Object obj2 = this.f33508d;
        Object obj3 = this.f33507c;
        switch (i4) {
            case 0:
                c0 c0Var = (c0) obj3;
                MainActivity mainActivity = (MainActivity) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean z2 = c0Var.f33431d;
                qf.q qVar = c0Var.f33432e;
                if (!z2 && qVar.f30943b && i10 == qVar.f30946e && !qVar.f30947f) {
                    qVar.f30947f = true;
                    qf.p pVar = mainActivity.getLifecycle().b().compareTo(androidx.lifecycle.o.f1482e) >= 0 ? !((Boolean) qf.e.f30597b.f36175a.getValue()).booleanValue() ? qf.p.NO_CONSENT : null : qf.p.BACKGROUND;
                    if (pVar != null) {
                        Log.i("MChostAds", "banner_not_requested reason=".concat(pVar.f30895a));
                        qVar.f30943b = false;
                    } else {
                        if (zBooleanValue) {
                            Log.w("MChostAds", "banner_init_timeout ms=15000 loading_anyway");
                        }
                        Log.i("MChostAds", "banner_load_start");
                        a8.g gVar = ff.f.f21752a;
                        ff.f.a(ff.b.f21738a, ff.d.f21745a, ff.a.f21732a);
                        try {
                            c0Var.f33430c.b(new p7.f(new p7.e(2)));
                        } catch (Exception e10) {
                            long jA = qVar.a(SystemClock.elapsedRealtime());
                            a8.g gVar2 = ff.f.f21752a;
                            ff.f.a(ff.b.f21738a, ff.d.f21747c, ff.a.C);
                            if (!qVar.f30942a) {
                                h1 h1Var = c0Var.f33433f;
                                h1Var.k(null, Integer.valueOf(((Number) h1Var.getValue()).intValue() + 1));
                            }
                            Log.w("MChostAds", "banner_load_failed exception=" + e10.getClass().getSimpleName() + " next_retry_ms=" + jA);
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
            case 1:
                we.m mVar = (we.m) obj3;
                mVar.getClass();
                return we.m.p(mVar, (xe.g) obj2, i10, (ag.c) obj);
            default:
                return we.m.o((we.m) obj3, (String) obj2, i10, (ag.c) obj);
        }
    }

    public /* synthetic */ y(we.m mVar, Object obj, int i4, int i10) {
        this.f33505a = i10;
        this.f33507c = mVar;
        this.f33508d = obj;
        this.f33506b = i4;
    }
}
