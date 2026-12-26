package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f6968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q20 f6969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yp0 f6970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rp0 f6971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oq0 f6972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rs0 f6973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qq0 f6974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ListenableFuture f6975i;

    public cq0(Context context, Executor executor, q20 q20Var, rp0 rp0Var, yp0 yp0Var, qq0 qq0Var, oq0 oq0Var) {
        this.f6967a = context;
        this.f6968b = executor;
        this.f6969c = q20Var;
        this.f6971e = rp0Var;
        this.f6970d = yp0Var;
        this.f6974h = qq0Var;
        this.f6972f = oq0Var;
        this.f6973g = q20Var.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(v7.b3 b3Var, String str, r41 r41Var, xl0 xl0Var) {
        qs0 qs0Var;
        boolean z2 = false;
        Object[] objArr = 0;
        Executor executor = this.f6968b;
        if (str == null) {
            int i4 = z7.z.f37050b;
            a8.m.c("Ad unit ID should not be null for rewarded video ad.");
            executor.execute(new g40(this, 28));
            return false;
        }
        ListenableFuture listenableFuture = this.f6975i;
        if (listenableFuture != null && !listenableFuture.isDone()) {
            return false;
        }
        ul ulVar = yl.f15162q3;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            v7.p.a();
        }
        boolean zBooleanValue = ((Boolean) xm.f14593c.o()).booleanValue();
        rp0 rp0Var = this.f6971e;
        Object obj = null;
        if (!zBooleanValue || rp0Var.zzd() == null) {
            qs0Var = null;
        } else {
            qs0Var = (qs0) ((b30) rp0Var.zzd()).f6429g.zzb();
            qs0Var.i(5);
            qs0Var.c(b3Var.L);
            qs0Var.d(b3Var.I);
        }
        boolean z8 = b3Var.f34029f;
        Context context = this.f6967a;
        iz.s(context, z8);
        if (((Boolean) rVar.f34169c.a(yl.Ca)).booleanValue() && z8) {
            ((gg0) this.f6969c.D.zzb()).b(true);
        }
        Pair pair = new Pair("api-call", Long.valueOf(b3Var.V));
        u7.k.C.f33316k.getClass();
        Bundle bundleE = tt.e(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        qq0 qq0Var = this.f6974h;
        qq0Var.f12127c = str;
        qq0Var.f12126b = new v7.e3("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
        qq0Var.f12125a = b3Var;
        qq0Var.f12143t = bundleE;
        rq0 rq0VarA = qq0Var.a();
        ms0 ms0VarD = ms0.d(context, yv0.J(rq0VarA), 5, b3Var);
        bq0 bq0Var = new bq0();
        bq0Var.f6659a = rq0VarA;
        ListenableFuture listenableFutureE = rp0Var.e(new bc0(9, bq0Var, obj, z2), new fl0(this, 3));
        this.f6975i = listenableFutureE;
        listenableFutureE.a(new ka1(objArr == true ? 1 : 0, listenableFutureE, new n8(this, xl0Var, qs0Var, ms0VarD, bq0Var, 8, false)), executor);
        return true;
    }

    public final s20 b(pp0 pp0Var) {
        s20 s20Var = new s20(this.f6969c.f11837b, 1);
        d70 d70Var = new d70();
        d70Var.f7172a = this.f6967a;
        d70Var.f7173b = ((bq0) pp0Var).f6659a;
        d70Var.f7175d = this.f6972f;
        s20Var.f12597f = new d70(d70Var);
        s20Var.f12596e = new g90(new ai.a());
        return s20Var;
    }
}
