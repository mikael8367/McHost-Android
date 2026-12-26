package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f31 implements d31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l21 f7849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f7850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a41 f7851c;

    public f31(l21 l21Var, ExecutorService executorService, a41 a41Var) {
        this.f7849a = l21Var;
        this.f7850b = executorService;
        this.f7851c = a41Var;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture a(h01 h01Var, byte[] bArr, byte[] bArr2) {
        db1 db1VarF = r41.F(this.f7850b, new mc0(this, h01Var, bArr, bArr2, 7));
        this.f7851c.e(15321, db1VarF);
        return db1VarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.d31
    public final ListenableFuture b(h01 h01Var, byte[] bArr) {
        db1 db1VarF = r41.F(this.f7850b, new a70(this, h01Var, bArr, 3));
        this.f7851c.e(15305, db1VarF);
        return db1VarF;
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final na1 zza() {
        return r41.f(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.d31
    public final db1 zzb() {
        db1 db1VarF = r41.F(this.f7850b, new e31(this, 1));
        this.f7851c.e(15302, db1VarF);
        return db1VarF;
    }
}
