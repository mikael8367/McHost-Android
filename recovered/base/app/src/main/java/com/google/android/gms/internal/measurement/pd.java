package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pd extends f1 {
    private static final pd zzl;
    private static volatile f2 zzm;
    private int zzb;
    private boolean zzf;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private p1 zzg = i2.f17312e;

    static {
        pd pdVar = new pd();
        zzl = pdVar;
        f1.o(pd.class, pdVar);
    }

    public static pd v(InputStream inputStream, x0 x0Var) throws r1 {
        pd pdVar = zzl;
        uo1 uo1VarN = uo1.n(inputStream, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        f1 f1VarI = pdVar.i();
        try {
            k2 k2VarA = h2.f17271c.a(f1VarI.getClass());
            androidx.datastore.preferences.protobuf.k kVar = (androidx.datastore.preferences.protobuf.k) uo1VarN.f13654c;
            if (kVar == null) {
                kVar = new androidx.datastore.preferences.protobuf.k(uo1VarN, (char) 0);
            }
            k2VarA.g(f1VarI, kVar, x0Var);
            k2VarA.a(f1VarI);
            f1.r(f1VarI);
            return (pd) f1VarI;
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
            return new j2(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", i0.f17296b, "zzi", "zzk", "zzj"});
        }
        if (i10 == 3) {
            return new pd();
        }
        if (i10 == 4) {
            return new f8(zzl);
        }
        if (i10 == 5) {
            return zzl;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzm;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (pd.class) {
            try {
                e1Var = zzm;
                if (e1Var == null) {
                    e1Var = new e1(zzl);
                    zzm = e1Var;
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

    public final boolean u() {
        return this.zzf;
    }
}
