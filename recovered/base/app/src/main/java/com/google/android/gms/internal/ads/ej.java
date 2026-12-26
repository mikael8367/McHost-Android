package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ej implements mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7653a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7654b;

    public ej(fj fjVar) {
        Objects.requireNonNull(fjVar);
        this.f7654b = fjVar;
    }

    @Override // com.google.android.gms.internal.ads.mi
    public final void M(boolean z2) {
        switch (this.f7653a) {
            case 0:
                fj fjVar = (fj) this.f7654b;
                if (!z2) {
                    fjVar.o();
                } else {
                    fjVar.u();
                }
                break;
            case 1:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.D)).booleanValue()) {
                    ((cu0) this.f7654b).a(z2);
                }
                break;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.D)).booleanValue()) {
                    ((iu0) this.f7654b).c(z2);
                }
                break;
        }
    }

    public ej(cu0 cu0Var) {
        Objects.requireNonNull(cu0Var);
        this.f7654b = cu0Var;
    }

    public ej(iu0 iu0Var) {
        Objects.requireNonNull(iu0Var);
        this.f7654b = iu0Var;
    }
}
