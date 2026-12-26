package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.ByteArrayInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class de extends u1 {
    private static final de zzc;
    private static volatile i2 zzd;
    private int zze;
    private x1 zzf = j2.f16531e;

    static {
        de deVar = new de();
        zzc = deVar;
        u1.l(de.class, deVar);
    }

    public static de t(ByteArrayInputStream byteArrayInputStream, p1 p1Var) throws z1 {
        u1 u1VarD = u1.d(zzc, new k1(byteArrayInputStream), p1Var);
        u1.m(u1VarD);
        return (de) u1VarD;
    }

    public static de u(byte[] bArr, p1 p1Var) {
        return (de) u1.f(zzc, bArr, p1Var);
    }

    public static void w(de deVar, be beVar) {
        x1 x1Var = deVar.zzf;
        if (!((d1) x1Var).f16302a) {
            j2 j2Var = (j2) x1Var;
            deVar.zzf = j2Var.b(j2Var.f16533c << 1);
        }
        ((j2) deVar.zzf).add(beVar);
    }

    public static ce y() {
        return (ce) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (zd.f17025a[i4 - 1]) {
            case 1:
                return new de();
            case 2:
                return new ce(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", be.class});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (de.class) {
                    try {
                        t1Var = zzd;
                        if (t1Var == null) {
                            t1Var = new t1();
                            zzd = t1Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return t1Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final int s() {
        return ((j2) this.zzf).size();
    }

    public final int x() {
        return this.zze;
    }

    public final x1 z() {
        return this.zzf;
    }
}
