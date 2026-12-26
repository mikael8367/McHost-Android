package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import cf.ii;
import com.google.android.gms.internal.ads.bc0;
import java.util.Objects;
import za.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc0 f16463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i7 f16464c;

    public h(i7 i7Var, bc0 bc0Var, int i4) {
        this.f16462a = i4;
        switch (i4) {
            case 1:
                this.f16463b = bc0Var;
                this.f16464c = i7Var;
                break;
            case 2:
                this.f16463b = bc0Var;
                Objects.requireNonNull(i7Var);
                this.f16464c = i7Var;
                break;
            default:
                this.f16463b = bc0Var;
                Objects.requireNonNull(i7Var);
                this.f16464c = i7Var;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final void f(y yVar) {
        switch (this.f16462a) {
            case 0:
                a1 a1Var = (a1) yVar;
                boolean zIsEmpty = TextUtils.isEmpty(a1Var.f16187e);
                bc0 bc0Var = this.f16463b;
                if (!zIsEmpty) {
                    bc0Var.h(new f(a1Var.f16187e, a1Var.f16186d, (z) null));
                } else {
                    this.f16464c.p(new p0(a1Var.f16184b, a1Var.f16183a, Long.valueOf(a1Var.f16185c), "Bearer"), null, null, Boolean.FALSE, null, bc0Var, this);
                }
                break;
            case 1:
                j0 j0Var = (j0) yVar;
                boolean zIsEmpty2 = TextUtils.isEmpty(j0Var.f16523f);
                bc0 bc0Var2 = this.f16463b;
                if (!zIsEmpty2) {
                    bc0Var2.h(new f(j0Var.f16523f, j0Var.f16522e, (z) null));
                } else {
                    this.f16464c.p(new p0(j0Var.f16519b, j0Var.f16518a, Long.valueOf(j0Var.f16521d), "Bearer"), null, null, Boolean.valueOf(j0Var.f16520c), null, bc0Var2, this);
                }
                break;
            default:
                z0 z0Var = (z0) yVar;
                boolean zIsEmpty3 = TextUtils.isEmpty(z0Var.L);
                bc0 bc0Var3 = this.f16463b;
                if (!zIsEmpty3) {
                    bc0Var3.h(new f(z0Var.L, z0Var.K, z0Var.a()));
                } else {
                    i7.q(this.f16464c, z0Var, bc0Var3, this);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final void zza(String str) {
        switch (this.f16462a) {
            case 0:
                this.f16463b.b(ii.g0(str));
                break;
            case 1:
                this.f16463b.b(ii.g0(str));
                break;
            default:
                this.f16463b.b(ii.g0(str));
                break;
        }
    }
}
