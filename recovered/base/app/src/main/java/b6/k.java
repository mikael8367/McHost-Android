package b6;

import android.view.View;
import com.google.android.gms.internal.ads.db0;
import java.util.Set;
import r5.v;
import s5.a0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2151a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2155e;

    public /* synthetic */ k(db0 db0Var, View view, boolean z2, int i4) {
        this.f2154d = db0Var;
        this.f2155e = view;
        this.f2152b = z2;
        this.f2153c = i4;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        a0 a0VarB;
        switch (this.f2151a) {
            case 0:
                if (this.f2152b) {
                    s5.c cVar = (s5.c) this.f2154d;
                    s5.h hVar = (s5.h) this.f2155e;
                    int i4 = this.f2153c;
                    cVar.getClass();
                    String str = hVar.f32003a.f195a;
                    synchronized (cVar.f31995k) {
                        a0VarB = cVar.b(str);
                        break;
                    }
                    zD = s5.c.d(str, a0VarB, i4);
                } else {
                    s5.c cVar2 = (s5.c) this.f2154d;
                    s5.h hVar2 = (s5.h) this.f2155e;
                    int i10 = this.f2153c;
                    cVar2.getClass();
                    String str2 = hVar2.f32003a.f195a;
                    synchronized (cVar2.f31995k) {
                        try {
                            if (cVar2.f31991f.get(str2) != null) {
                                v.e().a(s5.c.f31985l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                            } else {
                                Set set = (Set) cVar2.f31993h.get(str2);
                                if (set != null && set.contains(hVar2)) {
                                    zD = s5.c.d(str2, cVar2.b(str2), i10);
                                }
                            }
                            zD = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                v.e().a(v.g("StopWorkRunnable"), "StopWorkRunnable for " + ((s5.h) this.f2155e).f32003a.f195a + "; Processor.stopWork = " + zD);
                return;
            default:
                db0 db0Var = (db0) this.f2154d;
                View view = (View) this.f2155e;
                boolean z2 = this.f2152b;
                int i11 = this.f2153c;
                ?? r7 = db0Var.f7245w;
                if (r7 != 0) {
                    db0Var.f7236n.m(view, r7.E0(), db0Var.f7245w.zzh(), db0Var.f7245w.zzi(), z2, db0Var.k(), i11);
                    return;
                } else {
                    int i12 = z.f37050b;
                    a8.m.a("Ad should be associated with an ad view before calling performClickForCustomGesture()");
                    return;
                }
        }
    }

    public k(s5.c processor, s5.h token, boolean z2, int i4) {
        kotlin.jvm.internal.m.f(processor, "processor");
        kotlin.jvm.internal.m.f(token, "token");
        this.f2154d = processor;
        this.f2155e = token;
        this.f2152b = z2;
        this.f2153c = i4;
    }
}
