package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tf0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13225a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f13226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f13227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f13228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f13229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f13230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f13231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f13232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rt1 f13233i;
    public final rt1 j;

    public tf0(mt1 mt1Var, e20 e20Var, c20 c20Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, k20 k20Var, j70 j70Var, mt1 mt1Var5) {
        this.f13226b = mt1Var;
        this.f13231g = e20Var;
        this.f13232h = c20Var;
        this.f13227c = mt1Var2;
        this.f13228d = mt1Var3;
        this.f13229e = mt1Var4;
        this.f13233i = k20Var;
        this.j = j70Var;
        this.f13230f = mt1Var5;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f13225a) {
            case 0:
                Executor executor = (Executor) this.f13226b.zzb();
                Context contextA = ((e20) this.f13231g).a();
                WeakReference weakReference = ((c20) this.f13232h).f6763b.f6102d;
                nn1.c(weakReference);
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new sf0(executor, contextA, weakReference, jyVar, (ge0) this.f13227c.zzb(), (ScheduledExecutorService) ((mt1) this.f13228d).zzb(), (ye0) ((mt1) this.f13229e).zzb(), ((k20) this.f13233i).a(), new j90(((j70) this.j).f9311b.zzb()), (rs0) ((mt1) this.f13230f).zzb());
            case 1:
                return new ul0((Context) ((ot1) this.f13229e).f11405a, (v7.e3) ((ot1) this.f13230f).f11405a, (String) ((ot1) this.f13231g).f11405a, (wp0) this.f13226b.zzb(), (rl0) this.f13227c.zzb(), (yp0) ((mt1) this.f13228d).zzb(), ((k20) this.f13232h).a(), (qf) this.f13233i.zzb(), (se0) this.j.zzb());
            case 2:
                Context contextA2 = ((e20) this.f13229e).a();
                String str = ((f60) ((m60) this.f13230f).f10484b.zzb()).f7900b.f15820e;
                nn1.c(str);
                return new vm0(contextA2, str, (String) this.f13231g.zzb(), (f60) this.f13226b.zzb(), (dr0) this.f13227c.zzb(), ((g70) this.f13232h).a(), (qe0) ((mt1) this.f13228d).zzb(), (j60) this.f13233i.zzb(), ((Long) this.j.zzb()).longValue());
            default:
                jk0 jk0Var = (jk0) this.f13226b.zzb();
                a8.a aVarA = ((k20) this.f13228d).a();
                String str2 = ((f60) ((m60) this.f13229e).f10484b.zzb()).f7900b.f15820e;
                nn1.c(str2);
                return new vt0(jk0Var, aVarA, str2, (String) this.f13230f.zzb(), ((e20) this.f13231g).a(), ((e70) this.f13232h).f7575b.f7175d, (pq0) this.f13227c.zzb(), (b9.a) this.f13233i.zzb(), (qf) this.j.zzb());
        }
    }

    public tf0(mt1 mt1Var, rt1 rt1Var, m60 m60Var, rt1 rt1Var2, rt1 rt1Var3, e70 e70Var, mt1 mt1Var2, rt1 rt1Var4, rt1 rt1Var5) {
        this.f13226b = mt1Var;
        this.f13228d = rt1Var;
        this.f13229e = m60Var;
        this.f13230f = rt1Var2;
        this.f13231g = rt1Var3;
        this.f13232h = e70Var;
        this.f13227c = mt1Var2;
        this.f13233i = rt1Var4;
        this.j = rt1Var5;
    }

    public tf0(ot1 ot1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, k20 k20Var, mt1 mt1Var4, mt1 mt1Var5) {
        this.f13229e = ot1Var;
        this.f13230f = ot1Var2;
        this.f13231g = ot1Var3;
        this.f13226b = mt1Var;
        this.f13227c = mt1Var2;
        this.f13228d = mt1Var3;
        this.f13232h = k20Var;
        this.f13233i = mt1Var4;
        this.j = mt1Var5;
    }

    public tf0(rt1 rt1Var, m60 m60Var, rt1 rt1Var2, mt1 mt1Var, mt1 mt1Var2, g70 g70Var, mt1 mt1Var3, rt1 rt1Var3, rt1 rt1Var4) {
        this.f13229e = rt1Var;
        this.f13230f = m60Var;
        this.f13231g = rt1Var2;
        this.f13226b = mt1Var;
        this.f13227c = mt1Var2;
        this.f13232h = g70Var;
        this.f13228d = mt1Var3;
        this.f13233i = rt1Var3;
        this.j = rt1Var4;
    }
}
