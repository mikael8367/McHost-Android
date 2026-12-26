package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i3 extends c2 {
    private static final i3 zzb;
    private r2 zzd = r2.f18086b;

    static {
        i3 i3Var = new i3();
        zzb = i3Var;
        c2.f(i3.class, i3Var);
    }

    public static g3 q() {
        return (g3) zzb.k();
    }

    public static r2 r(i3 i3Var) {
        r2 r2Var = i3Var.zzd;
        if (!r2Var.f18087a) {
            i3Var.zzd = r2Var.c();
        }
        return i3Var.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzd", h3.f18005a});
        }
        if (i10 == 3) {
            return new i3();
        }
        if (i10 == 4) {
            return new g3(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
