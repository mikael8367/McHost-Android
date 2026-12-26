package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ng0 extends p7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10890a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10891b;

    public ng0(og0 og0Var) {
        Objects.requireNonNull(og0Var);
        this.f10891b = og0Var;
    }

    @Override // p7.b
    public final void e(p7.k kVar) {
        ff.a aVar;
        int i4 = this.f10890a;
        Object obj = this.f10891b;
        switch (i4) {
            case 0:
                ((og0) obj).j4(og0.m4(kVar));
                break;
            default:
                String str = (String) kVar.f33375c;
                String str2 = (String) kVar.f33376d;
                int i10 = kVar.f33374b;
                ue.c0 c0Var = (ue.c0) obj;
                qf.q qVar = c0Var.f33432e;
                if (!c0Var.f33431d) {
                    boolean z2 = qVar.f30943b;
                    long jA = qVar.a(SystemClock.elapsedRealtime());
                    a8.g gVar = ff.f.f21752a;
                    ff.b bVar = ff.b.f21738a;
                    ff.d dVar = ff.d.f21747c;
                    kotlin.jvm.internal.m.e(str2, "getDomain(...)");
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
                    if (z2 && !qVar.f30942a) {
                        xg.h1 h1Var = c0Var.f33433f;
                        h1Var.k(null, Integer.valueOf(((Number) h1Var.getValue()).intValue() + 1));
                    }
                    if (!z2) {
                        Log.w("MChostAds", "banner_refresh_failed code=" + i10 + " message=" + str);
                    } else {
                        Log.w("MChostAds", "banner_load_failed code=" + i10 + " message=" + str + " domain=" + str2 + " next_retry_ms=" + jA + " response=" + kVar.F);
                    }
                    break;
                }
                break;
        }
    }

    @Override // p7.b
    public void f() {
        switch (this.f10890a) {
            case 1:
                if (!((ue.c0) this.f10891b).f33431d) {
                    a8.g gVar = ff.f.f21752a;
                    ff.f.a(ff.b.f21738a, ff.d.C, ff.a.f21732a);
                }
                Log.i("MChostAds", "banner_impression");
                break;
        }
    }

    @Override // p7.b
    public void g() {
        switch (this.f10890a) {
            case 1:
                ue.c0 c0Var = (ue.c0) this.f10891b;
                if (!c0Var.f33431d) {
                    qf.q qVar = c0Var.f33432e;
                    qVar.f30943b = false;
                    qVar.f30942a = true;
                    qVar.f30944c = 0;
                    a8.g gVar = ff.f.f21752a;
                    ff.f.a(ff.b.f21738a, ff.d.f21746b, ff.a.f21732a);
                    Log.i("MChostAds", "banner_loaded");
                    break;
                }
                break;
        }
    }

    public ng0(ue.c0 c0Var) {
        this.f10891b = c0Var;
    }
}
