package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f14279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q20 f14280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rl0 f14281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yp0 f14282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public fm f14283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rs0 f14284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qq0 f14285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bs0 f14286i;

    public wp0(Context context, Executor executor, q20 q20Var, rl0 rl0Var, yp0 yp0Var, qq0 qq0Var) {
        this.f14278a = context;
        this.f14279b = executor;
        this.f14280c = q20Var;
        this.f14281d = rl0Var;
        this.f14285h = qq0Var;
        this.f14282e = yp0Var;
        this.f14284g = q20Var.c();
    }

    public final boolean a(v7.b3 b3Var, String str, r41 r41Var, xl0 xl0Var) {
        y20 y20Var;
        qs0 qs0Var;
        int i4 = 0;
        Executor executor = this.f14279b;
        if (str == null) {
            int i10 = z7.z.f37050b;
            a8.m.c("Ad unit ID should not be null for interstitial ad.");
            executor.execute(new g40(this, 26));
            return false;
        }
        if (b()) {
            return false;
        }
        ul ulVar = yl.f15162q3;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            v7.p.a();
        }
        boolean zBooleanValue = ((Boolean) wlVar2.a(yl.Ca)).booleanValue();
        q20 q20Var = this.f14280c;
        if (zBooleanValue && b3Var.f34029f) {
            ((gg0) q20Var.D.zzb()).b(true);
        }
        v7.e3 e3Var = ((up0) r41Var).Q;
        Pair pair = new Pair("api-call", Long.valueOf(b3Var.V));
        u7.k.C.f33316k.getClass();
        Bundle bundleE = tt.e(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        qq0 qq0Var = this.f14285h;
        qq0Var.f12127c = str;
        qq0Var.f12126b = e3Var;
        qq0Var.f12125a = b3Var;
        qq0Var.f12143t = bundleE;
        rq0 rq0VarA = qq0Var.a();
        int iJ = yv0.J(rq0VarA);
        Context context = this.f14278a;
        ms0 ms0VarD = ms0.d(context, iJ, 4, b3Var);
        boolean zBooleanValue2 = ((Boolean) wlVar2.a(yl.J9)).booleanValue();
        rl0 rl0Var = this.f14281d;
        if (zBooleanValue2) {
            q20 q20Var2 = q20Var.f11837b;
            d70 d70Var = new d70();
            d70Var.f7172a = context;
            d70Var.f7173b = rq0VarA;
            d70 d70Var2 = new d70(d70Var);
            ai.a aVar = new ai.a();
            aVar.d(rl0Var, executor);
            aVar.b(rl0Var, executor);
            y20Var = new y20(q20Var2, new o90(15), new g90(aVar), d70Var2, new wy0(29), new dl0(this.f14283f, i4), null, null);
        } else {
            ai.a aVar2 = new ai.a();
            HashSet hashSet = (HashSet) aVar2.f975h;
            HashSet hashSet2 = (HashSet) aVar2.f972e;
            yp0 yp0Var = this.f14282e;
            if (yp0Var != null) {
                hashSet2.add(new s90(yp0Var, executor));
                hashSet.add(new s90(yp0Var, executor));
                aVar2.a(yp0Var, executor);
            }
            q20 q20Var3 = q20Var.f11837b;
            d70 d70Var3 = new d70();
            d70Var3.f7172a = context;
            d70Var3.f7173b = rq0VarA;
            d70 d70Var4 = new d70(d70Var3);
            aVar2.d(rl0Var, executor);
            hashSet2.add(new s90(rl0Var, executor));
            hashSet.add(new s90(rl0Var, executor));
            aVar2.a(rl0Var, executor);
            ((HashSet) aVar2.f970c).add(new s90(rl0Var, executor));
            aVar2.c(rl0Var, executor);
            aVar2.b(rl0Var, executor);
            ((HashSet) aVar2.f979m).add(new s90(rl0Var, executor));
            ((HashSet) aVar2.f978l).add(new s90(rl0Var, executor));
            y20Var = new y20(q20Var3, new o90(15), new g90(aVar2), d70Var4, new wy0(29), new dl0(this.f14283f, i4), null, null);
        }
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            qs0Var = (qs0) y20Var.f14729i.zzb();
            qs0Var.i(4);
            qs0Var.c(b3Var.L);
            qs0Var.d(b3Var.I);
        } else {
            qs0Var = null;
        }
        c60 c60Var = (c60) y20Var.f14734o.zzb();
        bs0 bs0VarC = c60Var.c(c60Var.b());
        this.f14286i = bs0VarC;
        bs0VarC.a(new ka1(i4, bs0VarC, new n8(this, xl0Var, qs0Var, ms0VarD, y20Var, 7, false)), executor);
        return 1;
    }

    public final boolean b() {
        bs0 bs0Var = this.f14286i;
        return (bs0Var == null || bs0Var.f6668c.isDone()) ? false : true;
    }
}
