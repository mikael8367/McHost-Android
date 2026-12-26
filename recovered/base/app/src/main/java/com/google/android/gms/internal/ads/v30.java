package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v30 implements u70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13783b;

    public /* synthetic */ v30(Object obj, int i4) {
        this.f13782a = i4;
        this.f13783b = obj;
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void b(Context context) {
        int i4 = this.f13782a;
        Object obj = this.f13783b;
        switch (i4) {
            case 0:
                try {
                    try {
                        ((ar0) obj).f6316a.zzi();
                        return;
                    } catch (Throwable th2) {
                        throw new uq0(th2);
                    }
                } catch (uq0 e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("Cannot invoke onDestroy for the mediation adapter.", e10);
                    return;
                }
            default:
                u00 u00Var = (u00) obj;
                if (u00Var != null) {
                    u00Var.destroy();
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void e(Context context) {
        int i4 = this.f13782a;
        Object obj = this.f13783b;
        switch (i4) {
            case 0:
                try {
                    try {
                        ((ar0) obj).f6316a.zzl();
                        return;
                    } catch (Throwable th2) {
                        throw new uq0(th2);
                    }
                } catch (uq0 e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("Cannot invoke onPause for the mediation adapter.", e10);
                    return;
                }
            default:
                u00 u00Var = (u00) obj;
                if (u00Var != null) {
                    u00Var.onPause();
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void k(Context context) {
        int i4 = this.f13782a;
        Object obj = this.f13783b;
        switch (i4) {
            case 0:
                try {
                    try {
                        ms msVar = ((ar0) obj).f6316a;
                        msVar.g3();
                        if (context != null) {
                            try {
                                msVar.E(new e9.b(context));
                                return;
                            } catch (Throwable th2) {
                                throw new uq0(th2);
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        throw new uq0(th3);
                    }
                } catch (uq0 e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("Cannot invoke onResume for the mediation adapter.", e10);
                    return;
                }
            default:
                u00 u00Var = (u00) obj;
                if (u00Var != null) {
                    u00Var.onResume();
                    return;
                }
                return;
        }
    }
}
