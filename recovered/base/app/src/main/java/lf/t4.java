package lf;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t4 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27551d;

    public /* synthetic */ t4(int i4, Object obj, Object obj2, Object obj3) {
        this.f27548a = i4;
        this.f27551d = obj;
        this.f27549b = obj2;
        this.f27550c = obj3;
    }

    @Override // kg.a
    public final Object invoke() {
        ff.a aVar;
        int i4 = this.f27548a;
        vf.r rVar = vf.r.f34459a;
        Object obj = this.f27549b;
        Object obj2 = this.f27550c;
        Object obj3 = this.f27551d;
        switch (i4) {
            case 0:
                gf.l2 l2Var = (gf.l2) obj3;
                xe.g gVar = (xe.g) obj;
                Context context = l2Var.f22556a;
                qf.t.p(context);
                l2Var.f22583k.getClass();
                qf.t.C(context, cf.p4.w(context, gVar));
                ((l0.t0) obj2).setValue(null);
                l2Var.k0(gVar);
                break;
            case 1:
                ((l0.t0) obj2).setValue(null);
                ((kg.c) obj3).invoke(((xe.g) obj).f35954a);
                break;
            case 2:
                x6.e((l0.t0) obj2, false);
                ((l0.t0) obj).setValue(null);
                ((kg.a) obj3).invoke();
                break;
            case 3:
                ((Executor) obj3).execute(new androidx.room.z0(22, (i3.f) obj, obj2));
                break;
            case 4:
                ((Executor) obj3).execute(new androidx.room.z0(23, (i3.f) obj, (i3.o) obj2));
                break;
            case 5:
                ((Executor) obj3).execute(new o3.c((i3.f) obj, (j3.e) obj2, 1));
                break;
            case 6:
                ((Handler) obj3).removeCallbacks((androidx.lifecycle.h0) obj);
                ((ue.y) obj2).invoke(Boolean.FALSE);
                break;
            case 7:
                p7.k kVar = (p7.k) obj3;
                qf.h5 h5Var = (qf.h5) obj;
                String str = (String) obj2;
                a8.g gVar2 = ff.f.f21752a;
                ff.b bVar = ff.b.f21739b;
                ff.d dVar = ff.d.f21747c;
                String str2 = (String) kVar.f33376d;
                kotlin.jvm.internal.m.e(str2, "getDomain(...)");
                int i10 = kVar.f33374b;
                if (!str2.equals(MobileAds.ERROR_DOMAIN)) {
                    aVar = ff.a.f21737f;
                } else if (i10 == 0) {
                    aVar = ff.a.f21733b;
                } else if (i10 == 1) {
                    aVar = ff.a.f21734c;
                } else if (i10 != 2) {
                    aVar = i10 != 3 ? ff.a.f21737f : ff.a.f21736e;
                } else {
                    aVar = ff.a.f21735d;
                }
                ff.f.a(bVar, dVar, aVar);
                xg.h1 h1Var = h5Var.f30694l;
                Boolean bool = Boolean.FALSE;
                h1Var.getClass();
                h1Var.k(null, bool);
                Long lA = h5Var.f30685b.a(SystemClock.elapsedRealtime());
                Log.w("MChostAds", "rewarded_load_failed id=" + str + " code=" + i10 + " response=" + kVar.F);
                h5Var.b("The ad could not load. Please try again later.");
                h5Var.f(lA);
                break;
            default:
                ((l0.t0) obj2).setValue(((ze.l) obj3).f37347a);
                ((l0.t0) obj).setValue(null);
                break;
        }
        return rVar;
    }

    public /* synthetic */ t4(Object obj, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f27548a = i4;
        this.f27551d = obj;
        this.f27550c = t0Var;
        this.f27549b = t0Var2;
    }
}
