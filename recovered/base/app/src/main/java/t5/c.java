package t5;

import a6.r;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import b4.l;
import b6.i;
import cf.rc;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import h1.g;
import java.util.HashMap;
import java.util.HashSet;
import n6.d;
import r5.e0;
import r5.v;
import r5.w;
import s5.e;
import s5.h;
import ug.i1;
import w5.f;
import y5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e, f, s5.a {
    public static final String K = v.g("GreedyScheduler");
    public final s5.c C;
    public final s1.v D;
    public final r5.b E;
    public Boolean G;
    public final g H;
    public final c6.a I;
    public final nr J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32825a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f32827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32828d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f32826b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f32829e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j7 f32830f = new j7(new oj.a(7, (byte) 0));
    public final HashMap F = new HashMap();

    public c(Context context, r5.b bVar, j jVar, s5.c cVar, s1.v vVar, c6.a aVar) {
        this.f32825a = context;
        d dVar = bVar.f31413g;
        this.f32827c = new a(this, dVar, bVar.f31410d);
        this.J = new nr(dVar, vVar);
        this.I = aVar;
        this.H = new g(jVar);
        this.E = bVar;
        this.C = cVar;
        this.D = vVar;
    }

    @Override // s5.e
    public final void a(r... rVarArr) {
        long jMax;
        if (this.G == null) {
            this.G = Boolean.valueOf(i.a(this.f32825a, this.E));
        }
        if (!this.G.booleanValue()) {
            v.e().f(K, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f32828d) {
            this.C.a(this);
            this.f32828d = true;
        }
        HashSet<r> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (r rVar : rVarArr) {
            if (!this.f32830f.i(rc.k(rVar))) {
                synchronized (this.f32829e) {
                    try {
                        a6.j jVarK = rc.k(rVar);
                        b bVar = (b) this.F.get(jVarK);
                        if (bVar == null) {
                            int i4 = rVar.f231k;
                            this.E.f31410d.getClass();
                            bVar = new b(i4, System.currentTimeMillis());
                            this.F.put(jVarK, bVar);
                        }
                        jMax = (((long) Math.max((rVar.f231k - bVar.f32823a) - 5, 0)) * DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) + bVar.f32824b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                long jMax2 = Math.max(rVar.a(), jMax);
                this.E.f31410d.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (rVar.f223b == e0.f31434a) {
                    if (jCurrentTimeMillis < jMax2) {
                        a aVar = this.f32827c;
                        if (aVar != null) {
                            d dVar = aVar.f32820b;
                            HashMap map = aVar.f32822d;
                            Runnable runnable = (Runnable) map.remove(rVar.f222a);
                            if (runnable != null) {
                                ((Handler) dVar.f28400a).removeCallbacks(runnable);
                            }
                            cr0 cr0Var = new cr0(25, aVar, rVar, false);
                            map.put(rVar.f222a, cr0Var);
                            ((w) aVar.f32821c).getClass();
                            ((Handler) dVar.f28400a).postDelayed(cr0Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (rVar.b()) {
                        r5.e eVar = rVar.j;
                        if (eVar.f31428d) {
                            v.e().a(K, "Ignoring " + rVar + ". Requires device idle.");
                        } else if (eVar.b()) {
                            v.e().a(K, "Ignoring " + rVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(rVar);
                            hashSet2.add(rVar.f222a);
                        }
                    } else if (!this.f32830f.i(rc.k(rVar))) {
                        v.e().a(K, "Starting work for " + rVar.f222a);
                        j7 j7Var = this.f32830f;
                        j7Var.getClass();
                        h hVarO = j7Var.O(rc.k(rVar));
                        this.J.b(hVarO);
                        s1.v vVar = this.D;
                        ((c6.a) vVar.f31916c).a(new l(9, vVar, hVarO, null));
                    }
                }
            }
        }
        synchronized (this.f32829e) {
            try {
                if (!hashSet.isEmpty()) {
                    v.e().a(K, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (r rVar2 : hashSet) {
                        a6.j jVarK2 = rc.k(rVar2);
                        if (!this.f32826b.containsKey(jVarK2)) {
                            this.f32826b.put(jVarK2, w5.i.a(this.H, rVar2, ((c6.c) this.I).f2972b, this));
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // s5.e
    public final boolean b() {
        return false;
    }

    @Override // s5.e
    public final void c(String str) {
        Runnable runnable;
        if (this.G == null) {
            this.G = Boolean.valueOf(i.a(this.f32825a, this.E));
        }
        boolean zBooleanValue = this.G.booleanValue();
        String str2 = K;
        if (!zBooleanValue) {
            v.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f32828d) {
            this.C.a(this);
            this.f32828d = true;
        }
        v.e().a(str2, "Cancelling work ID " + str);
        a aVar = this.f32827c;
        if (aVar != null && (runnable = (Runnable) aVar.f32822d.remove(str)) != null) {
            ((Handler) aVar.f32820b.f28400a).removeCallbacks(runnable);
        }
        for (h hVar : this.f32830f.J(str)) {
            this.J.a(hVar);
            s1.v vVar = this.D;
            vVar.getClass();
            vVar.j(hVar, -512);
        }
    }

    @Override // s5.a
    public final void d(a6.j jVar, boolean z2) {
        i1 i1Var;
        h hVarK = this.f32830f.K(jVar);
        if (hVarK != null) {
            this.J.a(hVarK);
        }
        synchronized (this.f32829e) {
            i1Var = (i1) this.f32826b.remove(jVar);
        }
        if (i1Var != null) {
            v.e().a(K, "Stopping tracking for " + jVar);
            i1Var.cancel(null);
        }
        if (z2) {
            return;
        }
        synchronized (this.f32829e) {
            this.F.remove(jVar);
        }
    }

    @Override // w5.f
    public final void e(r rVar, w5.c cVar) {
        a6.j jVarK = rc.k(rVar);
        boolean z2 = cVar instanceof w5.a;
        s1.v vVar = this.D;
        nr nrVar = this.J;
        String str = K;
        j7 j7Var = this.f32830f;
        if (z2) {
            if (j7Var.i(jVarK)) {
                return;
            }
            v.e().a(str, "Constraints met: Scheduling work ID " + jVarK);
            h hVarO = j7Var.O(jVarK);
            nrVar.b(hVarO);
            ((c6.a) vVar.f31916c).a(new l(9, vVar, hVarO, null));
            return;
        }
        v.e().a(str, "Constraints not met: Cancelling work ID " + jVarK);
        h hVarK = j7Var.K(jVarK);
        if (hVarK != null) {
            nrVar.a(hVarK);
            int i4 = ((w5.b) cVar).f34720a;
            vVar.getClass();
            vVar.j(hVarK, i4);
        }
    }
}
