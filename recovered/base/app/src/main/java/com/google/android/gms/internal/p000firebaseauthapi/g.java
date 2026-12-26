package com.google.android.gms.internal.p000firebaseauthapi;

import cf.ii;
import com.google.android.gms.internal.ads.bc0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc0 f16437b;

    public g(i7 i7Var, bc0 bc0Var, int i4) {
        this.f16436a = i4;
        switch (i4) {
            case 1:
                this.f16437b = bc0Var;
                Objects.requireNonNull(i7Var);
                break;
            case 2:
                this.f16437b = bc0Var;
                Objects.requireNonNull(i7Var);
                break;
            case 3:
                this.f16437b = bc0Var;
                Objects.requireNonNull(i7Var);
                break;
            default:
                this.f16437b = bc0Var;
                Objects.requireNonNull(i7Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final /* synthetic */ void f(y yVar) {
        switch (this.f16436a) {
            case 0:
                this.f16437b.d((p0) yVar);
                break;
            case 1:
                this.f16437b.mo32zza();
                break;
            case 2:
                this.f16437b.c((q0) yVar);
                break;
            default:
                this.f16437b.mo34zzb();
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public final void zza(String str) {
        switch (this.f16436a) {
            case 0:
                this.f16437b.b(ii.g0(str));
                break;
            case 1:
                this.f16437b.b(ii.g0(str));
                break;
            case 2:
                this.f16437b.b(ii.g0(str));
                break;
            default:
                this.f16437b.b(ii.g0(str));
                break;
        }
    }
}
