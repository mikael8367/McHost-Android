package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.ByteArrayInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qc extends u1 {
    private static final qc zzc;
    private static volatile i2 zzd;
    private int zze;
    private f1 zzf = f1.f16410b;
    private ie zzg;

    static {
        qc qcVar = new qc();
        zzc = qcVar;
        u1.l(qc.class, qcVar);
    }

    public static qc s(ByteArrayInputStream byteArrayInputStream, p1 p1Var) throws z1 {
        u1 u1VarD = u1.d(zzc, new k1(byteArrayInputStream), p1Var);
        u1.m(u1VarD);
        return (qc) u1VarD;
    }

    public static /* synthetic */ void t(qc qcVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        qcVar.zzf = i1Var;
    }

    public static /* synthetic */ void u(qc qcVar, ie ieVar) {
        qcVar.zzg = ieVar;
        qcVar.zze |= 1;
    }

    public static pc v() {
        return (pc) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (oc.f16694a[i4 - 1]) {
            case 1:
                return new qc();
            case 2:
                return new pc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (qc.class) {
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

    public final f1 w() {
        return this.zzf;
    }
}
