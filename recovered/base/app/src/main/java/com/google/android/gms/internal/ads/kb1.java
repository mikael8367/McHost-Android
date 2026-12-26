package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kb1 extends fp1 {
    private static final kb1 zzb;
    private mp1 zza = eq1.f7700e;

    static {
        kb1 kb1Var = new kb1();
        zzb = kb1Var;
        fp1.t(kb1.class, kb1Var);
    }

    public static hb1 A() {
        return (hb1) zzb.p();
    }

    public final void B(jb1 jb1Var) {
        mp1 mp1Var = this.zza;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zza = mp1Var.zzh(size + size);
        }
        this.zza.add(jb1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", jb1.class});
        }
        if (iD == 3) {
            return new kb1();
        }
        if (iD != 4) {
            return null;
        }
        return new hb1(zzb);
    }

    public final int z() {
        return this.zza.size();
    }
}
