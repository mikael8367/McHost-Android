package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h31 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i31 f8523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h01 f8524c;

    public /* synthetic */ h31(i31 i31Var, h01 h01Var, int i4) {
        this.f8522a = i4;
        this.f8523b = i31Var;
        this.f8524c = h01Var;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        switch (this.f8522a) {
            case 0:
                i31 i31Var = this.f8523b;
                vz0 vz0Var = i31Var.f8895a;
                vz0Var.getClass();
                db1 db1VarF = r41.F(vz0Var.f14015b, new a6.u(11, vz0Var, this.f8524c, false));
                i31Var.f8898d.e(20303, db1VarF);
                return db1VarF;
            default:
                i31 i31Var2 = this.f8523b;
                vz0 vz0Var2 = i31Var2.f8895a;
                vz0Var2.getClass();
                db1 db1VarF2 = r41.F(vz0Var2.f14015b, new a6.u(11, vz0Var2, this.f8524c, false));
                i31Var2.f8898d.e(20303, db1VarF2);
                return db1VarF2;
        }
    }
}
