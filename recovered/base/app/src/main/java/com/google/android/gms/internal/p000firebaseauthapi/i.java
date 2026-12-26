package com.google.android.gms.internal.p000firebaseauthapi;

import cf.ii;
import com.google.android.gms.internal.ads.bc0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc0 f16486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i7 f16487c;

    public i(i7 i7Var, bc0 bc0Var, int i4) {
        this.f16485a = i4;
        switch (i4) {
            case 1:
                this.f16486b = bc0Var;
                Objects.requireNonNull(i7Var);
                this.f16487c = i7Var;
                break;
            default:
                this.f16486b = bc0Var;
                Objects.requireNonNull(i7Var);
                this.f16487c = i7Var;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final void f(y yVar) {
        switch (this.f16485a) {
            case 0:
                v0 v0Var = (v0) yVar;
                this.f16487c.p(new p0(v0Var.f16889b, v0Var.f16888a, Long.valueOf(v0Var.f16890c), "Bearer"), null, null, Boolean.TRUE, null, this.f16486b, this);
                break;
            default:
                b1 b1Var = (b1) yVar;
                this.f16487c.p(new p0(b1Var.f16218b, b1Var.f16217a, Long.valueOf(b1Var.f16219c), "Bearer"), null, null, Boolean.valueOf(b1Var.f16220d), null, this.f16486b, this);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final void zza(String str) {
        switch (this.f16485a) {
            case 0:
                this.f16486b.b(ii.g0(str));
                break;
            default:
                this.f16486b.b(ii.g0(str));
                break;
        }
    }
}
