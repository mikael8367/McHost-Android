package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k31 implements g31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f9658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f9659b;

    public k31(ExecutorService executorService, a41 a41Var) {
        this.f9658a = executorService;
        this.f9659b = a41Var;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture a(h01 h01Var, byte[] bArr, byte[] bArr2) {
        return na1.f10830b;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture b(h01 h01Var, byte[] bArr) {
        return na1.f10830b;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final na1 zza() {
        return r41.f(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final db1 zzb() {
        db1 db1VarF = r41.F(this.f9658a, ql.f12085i);
        this.f9659b.e(20311, db1VarF);
        return db1VarF;
    }

    @Override // com.google.android.gms.internal.ads.g31
    public final ListenableFuture zze() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.ads.g31
    public final db1 zzf() {
        db1 db1VarF = r41.F(this.f9658a, ql.f12084h);
        this.f9659b.e(20312, db1VarF);
        return db1VarF;
    }
}
