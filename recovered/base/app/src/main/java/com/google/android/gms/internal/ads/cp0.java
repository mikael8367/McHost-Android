package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.widget.FrameLayout;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f6955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q20 f6956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bp0 f6957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rp0 f6958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a8.a f6959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f6960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rs0 f6961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qq0 f6962i;
    public ListenableFuture j;

    public cp0(Context context, Executor executor, q20 q20Var, rp0 rp0Var, bp0 bp0Var, qq0 qq0Var, a8.a aVar) {
        this.f6954a = context;
        this.f6955b = executor;
        this.f6956c = q20Var;
        this.f6958e = rp0Var;
        this.f6957d = bp0Var;
        this.f6962i = qq0Var;
        this.f6959f = aVar;
        this.f6960g = new FrameLayout(context);
        this.f6961h = q20Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean a(v7.b3 b3Var, String str, r41 r41Var, xl0 xl0Var) throws Throwable {
        Throwable th2;
        Object[] objArr;
        qs0 qs0Var;
        t20 t20Var;
        try {
            try {
                boolean z2 = false;
                Object[] objArr2 = 0;
                if (!b3Var.f()) {
                    if (((Boolean) an.f6281d.o()).booleanValue()) {
                        try {
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    } else {
                        objArr = false;
                    }
                    if (this.f6959f.f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.Yc)).intValue() || objArr == false) {
                        w8.z.d("loadAd must be called on the main UI thread.");
                    }
                }
                if (str == null) {
                    int i4 = z7.z.f37050b;
                    a8.m.c("Ad unit ID should not be null for app open ad.");
                    this.f6955b.execute(new g40(this, 23));
                    return false;
                }
                if (this.j != null) {
                    return false;
                }
                ul ulVar = yl.f15162q3;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    v7.p.a();
                }
                Object obj = null;
                if (!((Boolean) xm.f14593c.o()).booleanValue() || (t20Var = (t20) this.f6958e.zzd()) == null) {
                    qs0Var = null;
                } else {
                    qs0 qs0Var2 = (qs0) t20Var.f13045f.zzb();
                    qs0Var2.i(7);
                    qs0Var2.c(b3Var.L);
                    qs0Var2.d(b3Var.I);
                    qs0Var = qs0Var2;
                }
                Context context = this.f6954a;
                boolean z8 = b3Var.f34029f;
                iz.s(context, z8);
                if (((Boolean) rVar.f34169c.a(yl.Ca)).booleanValue() && z8) {
                    ((gg0) this.f6956c.D.zzb()).b(true);
                }
                Pair pair = new Pair("api-call", Long.valueOf(b3Var.V));
                u7.k.C.f33316k.getClass();
                Bundle bundleE = tt.e(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
                qq0 qq0Var = this.f6962i;
                qq0Var.f12127c = str;
                qq0Var.f12126b = v7.e3.f();
                qq0Var.f12125a = b3Var;
                qq0Var.f12143t = bundleE;
                rq0 rq0VarA = qq0Var.a();
                ms0 ms0VarD = ms0.d(context, yv0.J(rq0VarA), 7, b3Var);
                zo0 zo0Var = new zo0();
                zo0Var.f15730a = rq0VarA;
                ListenableFuture listenableFutureE = this.f6958e.e(new bc0(9, zo0Var, obj, z2), new ry0(this, 27));
                this.j = listenableFutureE;
                listenableFutureE.a(new ka1(objArr2 == true ? 1 : 0, listenableFutureE, new n8(this, xl0Var, qs0Var, ms0VarD, zo0Var, 6, false)), this.f6955b);
                return true;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    public final synchronized s20 b(pp0 pp0Var) {
        zo0 zo0Var = (zo0) pp0Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.I9)).booleanValue()) {
            d70 d70Var = new d70();
            d70Var.f7172a = this.f6954a;
            d70Var.f7173b = zo0Var.f15730a;
            d70 d70Var2 = new d70(d70Var);
            ai.a aVar = new ai.a();
            bp0 bp0Var = this.f6957d;
            Executor executor = this.f6955b;
            ((HashSet) aVar.f978l).add(new s90(bp0Var, executor));
            aVar.c(bp0Var, executor);
            g90 g90Var = new g90(aVar);
            s20 s20Var = new s20(this.f6956c.f11837b, 0);
            s20Var.f12597f = d70Var2;
            s20Var.f12596e = g90Var;
            return s20Var;
        }
        bp0 bp0Var2 = this.f6957d;
        bp0 bp0Var3 = new bp0(bp0Var2.f6641a);
        bp0Var3.E = bp0Var2;
        ai.a aVar2 = new ai.a();
        Executor executor2 = this.f6955b;
        aVar2.a(bp0Var3, executor2);
        ((HashSet) aVar2.f974g).add(new s90(bp0Var3, executor2));
        ((HashSet) aVar2.f980n).add(new s90(bp0Var3, executor2));
        ((HashSet) aVar2.f979m).add(new s90(bp0Var3, executor2));
        ((HashSet) aVar2.f978l).add(new s90(bp0Var3, executor2));
        aVar2.c(bp0Var3, executor2);
        aVar2.f981o = bp0Var3;
        d70 d70Var3 = new d70();
        d70Var3.f7172a = this.f6954a;
        d70Var3.f7173b = zo0Var.f15730a;
        d70 d70Var4 = new d70(d70Var3);
        g90 g90Var2 = new g90(aVar2);
        s20 s20Var2 = new s20(this.f6956c.f11837b, 0);
        s20Var2.f12597f = d70Var4;
        s20Var2.f12596e = g90Var2;
        return s20Var2;
    }
}
