package qf;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.jw;
import com.google.android.gms.internal.ads.sw;
import com.google.android.gms.internal.ads.uw;
import com.google.android.gms.internal.ads.xw;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i5 f30685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f30686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public sw f30687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f30689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b5 f30690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b5 f30691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b5 f30692i;
    public d5 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f30693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final xg.h1 f30694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final xg.s0 f30695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final xg.h1 f30696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final xg.s0 f30697o;

    public h5(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f30684a = context;
        this.f30685b = new i5();
        this.f30686c = new Handler(Looper.getMainLooper());
        this.f30688e = "";
        this.f30693k = new LinkedHashSet();
        Boolean bool = Boolean.FALSE;
        xg.h1 h1VarC = xg.k.c(bool);
        this.f30694l = h1VarC;
        this.f30695m = new xg.s0(h1VarC);
        xg.h1 h1VarC2 = xg.k.c(bool);
        this.f30696n = h1VarC2;
        this.f30697o = new xg.s0(h1VarC2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j(Activity activity) {
        androidx.lifecycle.p lifecycle;
        androidx.lifecycle.o oVarB;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        androidx.lifecycle.v vVar = activity instanceof androidx.lifecycle.v ? (androidx.lifecycle.v) activity : null;
        return (vVar == null || (lifecycle = vVar.getLifecycle()) == null || (oVarB = lifecycle.b()) == null || oVarB.compareTo(androidx.lifecycle.o.f1482e) < 0) ? false : true;
    }

    public final void a() {
        this.j = null;
        b5 b5Var = this.f30692i;
        if (b5Var != null) {
            this.f30686c.removeCallbacks(b5Var);
        }
        this.f30692i = null;
    }

    public final void b(String str) {
        Activity activity;
        d5 d5Var = this.j;
        a();
        if (d5Var == null || (activity = (Activity) d5Var.f30592a.get()) == null || !j(activity)) {
            return;
        }
        d5Var.f30595d.invoke(str);
    }

    public final boolean c() {
        if (!kotlin.jvm.internal.m.a(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("Check failed.");
        }
        i();
        return ((Boolean) this.f30696n.getValue()).booleanValue();
    }

    public final void d() {
        e(new c5(this, 3));
    }

    public final void e(kg.a aVar) {
        if (kotlin.jvm.internal.m.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
        } else {
            this.f30686c.post(new p2.a(4, aVar));
        }
    }

    public final void f(Long l10) {
        b5 b5Var = this.f30690g;
        Handler handler = this.f30686c;
        if (b5Var != null) {
            handler.removeCallbacks(b5Var);
        }
        this.f30690g = null;
        if (l10 != null) {
            i5 i5Var = this.f30685b;
            if (i5Var.f30723b && i5Var.f30724c && i5Var.f30725d) {
                b5 b5Var2 = new b5(this, 0);
                handler.postDelayed(b5Var2, l10.longValue());
                this.f30690g = b5Var2;
            }
        }
    }

    public final void g(Activity activity, String rewardNonce, kg.c cVar, kg.c cVar2) {
        kotlin.jvm.internal.m.f(activity, "activity");
        kotlin.jvm.internal.m.f(rewardNonce, "rewardNonce");
        e(new af.h3(this, activity, cVar2, rewardNonce, cVar));
    }

    public final void h() {
        d5 d5Var = this.j;
        if (d5Var == null) {
            return;
        }
        Activity activity = (Activity) d5Var.f30592a.get();
        if (activity != null && j(activity)) {
            i5 i5Var = this.f30685b;
            if (i5Var.f30723b && i5Var.f30724c && i5Var.f30725d) {
                sw swVar = this.f30687d;
                if (swVar != null) {
                    sw swVar2 = i5Var.b(SystemClock.elapsedRealtime()) ? swVar : null;
                    if (swVar2 == null) {
                        return;
                    }
                    jw jwVar = swVar2.f12950a;
                    xw xwVar = swVar2.f12952c;
                    String str = this.f30688e;
                    a();
                    this.f30687d = null;
                    i5Var.f30728g = null;
                    i5Var.f30726e = true;
                    Boolean bool = Boolean.FALSE;
                    xg.h1 h1Var = this.f30696n;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
                    xwVar.f14653a = new g5(str, this, swVar2, xVar, d5Var);
                    String str2 = d5Var.f30593b;
                    if (jwVar != null) {
                        try {
                            jwVar.H3(new uw("", str2));
                        } catch (RemoteException e10) {
                            a8.m.i("#007 Could not call remote method.", e10);
                        }
                    }
                    ic.o oVar = new ic.o(str, 2);
                    if (jwVar != null) {
                        try {
                            jwVar.T2(new v7.u2(oVar));
                        } catch (RemoteException e11) {
                            a8.m.i("#007 Could not call remote method.", e11);
                        }
                    }
                    Log.d("MChostAds", "rewarded_show_start id=" + str);
                    try {
                        swVar2.b(activity, new ad.b(9, xVar, str, d5Var));
                        return;
                    } catch (Exception e12) {
                        a8.g gVar = ff.f.f21752a;
                        ff.f.a(ff.b.f21739b, ff.d.f21750f, ff.a.C);
                        i5Var.f30726e = false;
                        xwVar.f14653a = null;
                        Log.w("MChostAds", "rewarded_show_exception id=" + str, e12);
                        d5Var.f30595d.invoke("The ad could not be shown. Please try again.");
                        d();
                        return;
                    }
                }
                return;
            }
        }
        a();
    }

    public final void i() {
        sw swVar = this.f30687d;
        i5 i5Var = this.f30685b;
        if (swVar != null && !i5Var.b(SystemClock.elapsedRealtime())) {
            Log.d("MChostAds", "rewarded_expired id=" + this.f30688e);
            this.f30687d = null;
            i5Var.f30728g = null;
        }
        Boolean boolValueOf = Boolean.valueOf(this.f30687d != null && i5Var.b(SystemClock.elapsedRealtime()) && i5Var.f30724c && i5Var.f30725d && !i5Var.f30726e);
        xg.h1 h1Var = this.f30696n;
        h1Var.getClass();
        h1Var.k(null, boolValueOf);
    }
}
