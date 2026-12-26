package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class af extends fp1 {
    private static final af zzf;
    private int zza;
    private mp1 zzb = eq1.f7700e;
    private qo1 zzc = qo1.f12119b;
    private int zzd = 1;
    private int zze = 1;

    static {
        af afVar = new af();
        zzf = afVar;
        fp1.t(af.class, afVar);
    }

    public static ze z() {
        return (ze) zzf.p();
    }

    public final void A(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(qo1Var);
    }

    public final /* synthetic */ void B(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 1;
        this.zzc = qo1Var;
    }

    public final /* synthetic */ void C(int i4) {
        this.zzd = 4;
        this.zza |= 2;
    }

    public final /* synthetic */ void D(int i4) {
        this.zze = i4 - 1;
        this.zza |= 4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zza", "zzb", "zzc", "zzd", qd.f12005o, "zze", qd.f12003m});
        }
        if (iD == 3) {
            return new af();
        }
        if (iD != 4) {
            return null;
        }
        return new ze(zzf);
    }
}
