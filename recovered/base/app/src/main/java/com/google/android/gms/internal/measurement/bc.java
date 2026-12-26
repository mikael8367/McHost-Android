package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bc extends f1 {
    private static final bc zzj;
    private static volatile f2 zzk;
    private int zzb;
    private long zzh;
    private x1 zzi = x1.f17781b;
    private String zze = "";
    private r0 zzf = r0.f17593b;
    private String zzg = "";

    static {
        bc bcVar = new bc();
        zzj = bcVar;
        f1.o(bc.class, bcVar);
    }

    public static bc A() {
        return zzj;
    }

    public static bc z(uo1 uo1Var, x0 x0Var) {
        f1 f1VarI = zzj.i();
        try {
            k2 k2VarA = h2.f17271c.a(f1VarI.getClass());
            androidx.datastore.preferences.protobuf.k kVar = (androidx.datastore.preferences.protobuf.k) uo1Var.f13654c;
            if (kVar == null) {
                kVar = new androidx.datastore.preferences.protobuf.k(uo1Var, (char) 0);
            }
            k2VarA.g(f1VarI, kVar, x0Var);
            k2VarA.a(f1VarI);
            f1.r(f1VarI);
            return (bc) f1VarI;
        } catch (o2 e10) {
            throw e10.a();
        } catch (r1 e11) {
            if (e11.f17595a) {
                throw new r1(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof r1) {
                throw ((r1) e12.getCause());
            }
            throw new r1(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof r1) {
                throw ((r1) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", ac.f17046a});
        }
        if (i10 == 3) {
            return new bc();
        }
        if (i10 == 4) {
            return new f8(zzj);
        }
        if (i10 == 5) {
            return zzj;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzk;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (bc.class) {
            try {
                e1Var = zzk;
                if (e1Var == null) {
                    e1Var = new e1(zzj);
                    zzk = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final String t() {
        return this.zze;
    }

    public final r0 u() {
        return this.zzf;
    }

    public final String v() {
        return this.zzg;
    }

    public final long w() {
        return this.zzh;
    }

    public final int x() {
        return this.zzi.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.zzi);
    }
}
