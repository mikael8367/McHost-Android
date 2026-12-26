package qf;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg.h1 f30596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xg.s0 f30597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xg.h1 f30598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xg.s0 f30599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f30600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final xg.h1 f30602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final xg.s0 f30603h;

    static {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1VarC = xg.k.c(bool);
        f30596a = h1VarC;
        f30597b = new xg.s0(h1VarC);
        xg.h1 h1VarC2 = xg.k.c(bool);
        f30598c = h1VarC2;
        f30599d = new xg.s0(h1VarC2);
        xg.h1 h1VarC3 = xg.k.c(bool);
        f30602g = h1VarC3;
        f30603h = new xg.s0(h1VarC3);
    }

    public static void a(Activity activity) {
        com.google.android.gms.internal.consent_sdk.z2 z2Var = (com.google.android.gms.internal.consent_sdk.z2) ((b7) com.google.android.gms.internal.consent_sdk.d.f(activity).f15914h).zzb();
        Boolean boolValueOf = Boolean.valueOf(z2Var.a());
        xg.h1 h1Var = f30596a;
        h1Var.getClass();
        h1Var.k(null, boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(z2Var.b() == 3);
        xg.h1 h1Var2 = f30598c;
        h1Var2.getClass();
        h1Var2.k(null, boolValueOf2);
    }

    public static void b(int i4) {
        ff.c cVar;
        if (i4 != 1) {
            cVar = (i4 == 2 || i4 == 3) ? ff.c.f21742b : ff.c.f21741a;
        } else {
            cVar = ff.c.f21743c;
        }
        a8.g gVar = ff.f.f21752a;
        if (cVar == ff.f.f21758g) {
            return;
        }
        ff.f.f21758g = cVar;
        Context context = ff.f.f21753b;
        if (context == null) {
            return;
        }
        try {
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
            kotlin.jvm.internal.m.e(firebaseAnalytics, "getInstance(...)");
            ff.f.d(firebaseAnalytics, ((ff.h) ff.f.f21755d.f36175a.getValue()).f21768a);
        } catch (Throwable th2) {
            cf.n5.i(th2);
        }
        ff.f.g(false);
    }
}
