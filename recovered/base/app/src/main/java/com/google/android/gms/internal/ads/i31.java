package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i31 implements g31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vz0 f8895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vz0 f8896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jt1 f8897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a41 f8898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f8899e;

    public i31(vz0 vz0Var, vz0 vz0Var2, jt1 jt1Var, ExecutorService executorService, a41 a41Var) {
        this.f8895a = vz0Var;
        this.f8896b = vz0Var2;
        this.f8897c = jt1Var;
        this.f8898d = a41Var;
        this.f8899e = executorService;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture a(h01 h01Var, byte[] bArr, byte[] bArr2) {
        vz0 vz0Var = (vz0) this.f8897c.zzb();
        vz0Var.getClass();
        int i4 = 11;
        boolean z2 = false;
        db1 db1VarF = r41.F(vz0Var.f14015b, new a6.u(i4, vz0Var, bArr, z2));
        a41 a41Var = this.f8898d;
        a41Var.e(20307, db1VarF);
        vz0 vz0Var2 = this.f8896b;
        vz0Var2.getClass();
        db1 db1VarF2 = r41.F(vz0Var2.f14015b, new a6.u(i4, vz0Var2, bArr2, z2));
        a41Var.e(20305, db1VarF2);
        return r41.T(ga1.s(new z91(v61.o(new ListenableFuture[]{db1VarF, db1VarF2}), true)), new h31(this, h01Var, 1), da1.f7227a);
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture b(h01 h01Var, byte[] bArr) {
        vz0 vz0Var = this.f8896b;
        vz0Var.getClass();
        db1 db1VarF = r41.F(vz0Var.f14015b, new a6.u(11, vz0Var, bArr, false));
        this.f8898d.e(20305, db1VarF);
        return r41.T(ga1.s(db1VarF), new h31(this, h01Var, 0), da1.f7227a);
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final na1 zza() {
        return r41.f(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final db1 zzb() {
        vz0 vz0Var = this.f8895a;
        vz0Var.getClass();
        db1 db1VarF = r41.F(vz0Var.f14015b, new to0(vz0Var, 4));
        this.f8898d.e(20302, db1VarF);
        return db1VarF;
    }

    @Override // com.google.android.gms.internal.ads.g31
    public final ListenableFuture zze() {
        vz0 vz0Var = this.f8896b;
        vz0Var.getClass();
        db1 db1VarF = r41.F(vz0Var.f14015b, new to0(vz0Var, 4));
        this.f8898d.e(20304, db1VarF);
        return db1VarF;
    }

    @Override // com.google.android.gms.internal.ads.g31
    public final db1 zzf() {
        db1 db1VarF = r41.F(this.f8899e, ql.f12083g);
        this.f8898d.e(20312, db1VarF);
        return db1VarF;
    }
}
