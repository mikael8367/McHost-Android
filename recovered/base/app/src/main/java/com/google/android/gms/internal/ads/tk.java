package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tk extends fp1 {
    public static final int zza = 1;
    private static final tk zzc;
    private mp1 zzb = eq1.f7700e;

    static {
        tk tkVar = new tk();
        zzc = tkVar;
        fp1.t(tk.class, tkVar);
    }

    public static ok z() {
        return (ok) zzc.p();
    }

    public final void A(nk nkVar) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(nkVar);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", nk.class});
        }
        if (iD == 3) {
            return new tk();
        }
        if (iD != 4) {
            return null;
        }
        return new ok(zzc);
    }
}
