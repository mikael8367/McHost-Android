package com.google.android.gms.internal.ads;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q20 f8717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rl0 f8718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tl0 f8719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f8720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public fm f8721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o80 f8722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rs0 f8723i;
    public final a90 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final qq0 f8724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public bs0 f8725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v7.z1 f8727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public xl0 f8728o;

    public hp0(Context context, Executor executor, v7.e3 e3Var, q20 q20Var, rl0 rl0Var, tl0 tl0Var, qq0 qq0Var, a90 a90Var) {
        this.f8715a = context;
        this.f8716b = executor;
        this.f8717c = q20Var;
        this.f8718d = rl0Var;
        this.f8719e = tl0Var;
        this.f8724k = qq0Var;
        this.f8722h = new o80((ScheduledExecutorService) q20Var.f11841d.zzb(), (b9.a) q20Var.f11845f.zzb(), (se0) q20Var.f11856m.zzb());
        this.f8723i = q20Var.c();
        this.f8720f = new FrameLayout(context);
        this.j = a90Var;
        qq0Var.f12126b = e3Var;
        this.f8726m = true;
        this.f8727n = null;
        this.f8728o = null;
    }

    public final boolean a(v7.b3 b3Var, String str, r41 r41Var, xl0 xl0Var) {
        v20 v20Var;
        int i4 = 0;
        Executor executor = this.f8716b;
        if (str == null) {
            int i10 = z7.z.f37050b;
            a8.m.c("Ad unit ID should not be null for banner ad.");
            executor.execute(new g40(this, 24));
            return false;
        }
        boolean zB = b();
        qq0 qq0Var = this.f8724k;
        if (!zB) {
            ul ulVar = yl.f15162q3;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                v7.p.a();
            }
            boolean zBooleanValue = ((Boolean) wlVar2.a(yl.Ca)).booleanValue();
            q20 q20Var = this.f8717c;
            if (zBooleanValue && b3Var.f34029f) {
                ((gg0) q20Var.D.zzb()).b(true);
            }
            Pair pair = new Pair("api-call", Long.valueOf(b3Var.V));
            u7.k.C.f33316k.getClass();
            Bundle bundleE = tt.e(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
            qq0Var.f12127c = str;
            qq0Var.f12125a = b3Var;
            qq0Var.f12143t = bundleE;
            rq0 rq0VarA = qq0Var.a();
            int iJ = yv0.J(rq0VarA);
            Context context = this.f8715a;
            ms0 ms0VarD = ms0.d(context, iJ, 3, b3Var);
            boolean zBooleanValue2 = ((Boolean) in.f9101f.o()).booleanValue();
            rl0 rl0Var = this.f8718d;
            qs0 qs0Var = null;
            if (!zBooleanValue2 || !qq0Var.f12126b.G) {
                boolean zBooleanValue3 = ((Boolean) wlVar2.a(yl.H9)).booleanValue();
                int i11 = 14;
                FrameLayout frameLayout = this.f8720f;
                a90 a90Var = this.j;
                o80 o80Var = this.f8722h;
                if (zBooleanValue3) {
                    q20 q20Var2 = q20Var.f11837b;
                    d70 d70Var = new d70();
                    d70Var.f7172a = context;
                    d70Var.f7173b = rq0VarA;
                    d70 d70Var2 = new d70(d70Var);
                    ai.a aVar = new ai.a();
                    aVar.d(rl0Var, executor);
                    aVar.b(rl0Var, executor);
                    g90 g90Var = new g90(aVar);
                    dl0 dl0Var = new dl0(this.f8721g, i4);
                    oa0 oa0Var = new oa0(i4, mb0.f10535h, qs0Var);
                    zu zuVar = new zu(o80Var, a90Var);
                    v20Var = new v20(q20Var2, new ry0(frameLayout, i11), oa0Var, new o90(15), g90Var, d70Var2, new wy0(29), dl0Var, zuVar, null, null);
                } else {
                    q20 q20Var3 = q20Var.f11837b;
                    d70 d70Var3 = new d70();
                    d70Var3.f7172a = context;
                    d70Var3.f7173b = rq0VarA;
                    d70 d70Var4 = new d70(d70Var3);
                    ai.a aVar2 = new ai.a();
                    HashSet hashSet = (HashSet) aVar2.f970c;
                    aVar2.d(rl0Var, executor);
                    hashSet.add(new s90(rl0Var, executor));
                    hashSet.add(new s90(this.f8719e, executor));
                    aVar2.c(rl0Var, executor);
                    ((HashSet) aVar2.f973f).add(new s90(rl0Var, executor));
                    ((HashSet) aVar2.f972e).add(new s90(rl0Var, executor));
                    ((HashSet) aVar2.f975h).add(new s90(rl0Var, executor));
                    aVar2.a(rl0Var, executor);
                    aVar2.b(rl0Var, executor);
                    ((HashSet) aVar2.f979m).add(new s90(rl0Var, executor));
                    g90 g90Var2 = new g90(aVar2);
                    dl0 dl0Var2 = new dl0(this.f8721g, i4);
                    oa0 oa0Var2 = new oa0(i4, mb0.f10535h, qs0Var);
                    zu zuVar2 = new zu(o80Var, a90Var);
                    v20Var = new v20(q20Var3, new ry0(frameLayout, 14), oa0Var2, new o90(15), g90Var2, d70Var4, new wy0(29), dl0Var2, zuVar2, null, null);
                }
                if (((Boolean) xm.f14593c.o()).booleanValue()) {
                    qs0Var = (qs0) v20Var.f13765l.zzb();
                    qs0Var.i(3);
                    qs0Var.c(b3Var.L);
                    qs0Var.d(b3Var.I);
                }
                this.f8728o = xl0Var;
                c60 c60Var = (c60) v20Var.f13773t.zzb();
                bs0 bs0VarC = c60Var.c(c60Var.b());
                this.f8725l = bs0VarC;
                bs0VarC.a(new ka1(i4, bs0VarC, new hx(20, this, qs0Var, ms0VarD, v20Var, false)), executor);
                return true;
            }
            if (rl0Var != null) {
                rl0Var.m(s80.M(7, null, null));
            }
        } else if (!qq0Var.f12139p) {
            this.f8726m = true;
            return false;
        }
        return false;
    }

    public final boolean b() {
        bs0 bs0Var = this.f8725l;
        return (bs0Var == null || bs0Var.f6668c.isDone()) ? false : true;
    }

    public final void c() {
        synchronized (this) {
            try {
                bs0 bs0Var = this.f8725l;
                if (bs0Var != null && bs0Var.f6668c.isDone()) {
                    try {
                        w40 w40Var = (w40) this.f8725l.f6668c.get();
                        this.f8725l = null;
                        FrameLayout frameLayout = this.f8720f;
                        frameLayout.removeAllViews();
                        w40Var.getClass();
                        ViewParent parent = w40Var.f14072m.getParent();
                        if (parent instanceof ViewGroup) {
                            String str = w40Var.f11931f.f8581a;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 78);
                            sb2.append("Banner view provided from ");
                            sb2.append(str);
                            sb2.append(" already has a parent view. Removing its old parent.");
                            String string = sb2.toString();
                            int i4 = z7.z.f37050b;
                            a8.m.f(string);
                            ((ViewGroup) parent).removeView(w40Var.f14072m);
                        }
                        ul ulVar = yl.H9;
                        v7.r rVar = v7.r.f34166e;
                        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                            vf vfVar = w40Var.f11932g.f13158a;
                            rl0 rl0Var = this.f8718d;
                            t80 t80Var = (t80) vfVar.f13881b;
                            t80Var.f13159b = rl0Var;
                            t80Var.f13160c = this.f8719e;
                        }
                        frameLayout.addView(w40Var.f14072m);
                        xl0 xl0Var = this.f8728o;
                        if (xl0Var != null) {
                            xl0Var.p(w40Var);
                        }
                        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                            Executor executor = this.f8716b;
                            rl0 rl0Var2 = this.f8718d;
                            Objects.requireNonNull(rl0Var2);
                            executor.execute(new g40(rl0Var2, 25));
                        }
                        int i10 = ((jq0) w40Var.f11926a.f10971b.f8822c).f9469d;
                        if (i10 >= 0) {
                            this.f8726m = false;
                            o80 o80Var = this.f8722h;
                            o80Var.A1(i10);
                            o80Var.B1(w40Var.d());
                        } else {
                            this.f8726m = true;
                            this.f8722h.A1(w40Var.d());
                        }
                    } catch (InterruptedException e10) {
                        e = e10;
                        e();
                        z7.z.l("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f8726m = true;
                        this.f8722h.l();
                    } catch (ExecutionException e11) {
                        e = e11;
                        e();
                        z7.z.l("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f8726m = true;
                        this.f8722h.l();
                    }
                } else if (this.f8725l != null) {
                    z7.z.k("Show timer went off but there is an ongoing ad request.");
                    this.f8726m = true;
                } else {
                    z7.z.k("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.f8726m = true;
                    this.f8722h.l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean d() {
        Object parent = this.f8720f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        z7.d0 d0Var = u7.k.C.f33309c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return z7.d0.r(view, powerManager, keyguardManager);
    }

    public final void e() {
        this.f8725l = null;
        v7.z1 z1Var = this.f8727n;
        this.f8727n = null;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.H9)).booleanValue() && z1Var != null) {
            this.f8716b.execute(new pa.k0(28, this, z1Var));
        }
        xl0 xl0Var = this.f8728o;
        if (xl0Var != null) {
            xl0Var.mo39zza();
        }
    }
}
