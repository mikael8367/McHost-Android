package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x21 implements u21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jt1 f14406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d31 f14407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a41 f14408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f14409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m21 f14410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kw0 f14411g;

    public x21(Context context, jt1 jt1Var, d31 d31Var, a41 a41Var, ExecutorService executorService, m21 m21Var, kw0 kw0Var) {
        this.f14405a = context;
        this.f14406b = jt1Var;
        this.f14407c = d31Var;
        this.f14408d = a41Var;
        this.f14409e = executorService;
        this.f14410f = m21Var;
        this.f14411g = kw0Var;
    }

    public static f01 a(int i4) {
        e01 e01VarC = f01.C();
        e01VarC.h(i4);
        return (f01) e01VarC.e();
    }

    @Override // com.google.android.gms.internal.ads.u21
    public final ListenableFuture zza() {
        jt1 jt1Var = this.f14406b;
        Objects.requireNonNull(jt1Var);
        to0 to0Var = new to0(jt1Var, 6);
        ExecutorService executorService = this.f14409e;
        ga1 ga1VarS = ga1.s(r41.F(executorService, to0Var));
        final int i4 = 1;
        y41 y41Var = new y41(this) { // from class: com.google.android.gms.internal.ads.w21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x21 f14048b;

            {
                this.f14048b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                boolean zA;
                switch (i4) {
                    case 0:
                        h01 h01Var = (h01) obj;
                        x21 x21Var = this.f14048b;
                        jt1 jt1Var2 = x21Var.f14406b;
                        String strZ = h01Var.z().z();
                        String strA = h01Var.z().A();
                        a41 a41Var = x21Var.f14408d;
                        z31 z31VarA = a41Var.a(15203);
                        try {
                            z31VarA.a();
                            gx0 gx0VarA = hf1.a(x21Var.f14405a, (lh) jt1Var2.zzb(), strZ, strA, x21Var.f14411g);
                            int i10 = gx0VarA.f8440c;
                            z31VarA.c();
                            int i11 = 2;
                            if (i10 == 2) {
                                a41Var.b(15208);
                                return x21.a(4);
                            }
                            byte[] bArr = gx0VarA.f8439b;
                            if (bArr == null || bArr.length == 0) {
                                a41Var.b(5010);
                                return x21.a(8);
                            }
                            try {
                                mh mhVarD = mh.D(bArr, yo1.a());
                                if (mhVarD.z().z().isEmpty() || mhVarD.z().A().isEmpty() || mhVarD.B().a().length == 0) {
                                    a41Var.b(15207);
                                } else {
                                    if (h01Var.equals(h01.G()) || !TextUtils.equals(h01Var.z().z(), mhVarD.z().z()) || !TextUtils.equals(h01Var.z().A(), mhVarD.z().A())) {
                                        if (i10 == 4) {
                                            m21 m21Var = x21Var.f14410f;
                                            byte[] bArrA = mhVarD.A().a();
                                            File file = m21Var.f10444a;
                                            try {
                                                iz.t(file);
                                                iz.k(file, bArrA);
                                                m21Var.f10445b.getClass();
                                                zA = iw0.a(file);
                                            } catch (IOException | GeneralSecurityException e10) {
                                                m21Var.f10446c.d(2027, e10);
                                                zA = false;
                                            }
                                            try {
                                                file.delete();
                                                break;
                                            } catch (SecurityException unused) {
                                            }
                                            if (!zA) {
                                                a41Var.b(15206);
                                                return x21.a(12);
                                            }
                                            i10 = 4;
                                            break;
                                        }
                                        e01 e01VarC = f01.C();
                                        if (i10 == 2) {
                                            i11 = 4;
                                        } else if (i10 != 3) {
                                            i11 = i10 != 4 ? i10 != 6 ? 1 : 5 : 3;
                                        }
                                        e01VarC.h(i11);
                                        g01 g01VarF = h01.F();
                                        rh rhVarZ = mhVarD.z();
                                        g01VarF.c();
                                        ((h01) g01VarF.f6964b).H(rhVarZ);
                                        lh lhVar = (lh) jt1Var2.zzb();
                                        g01VarF.c();
                                        ((h01) g01VarF.f6964b).J(lhVar);
                                        h01 h01Var2 = (h01) g01VarF.e();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).D(h01Var2);
                                        qo1 qo1VarA = mhVarD.A();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).F(qo1VarA);
                                        qo1 qo1VarB = mhVarD.B();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).E(qo1VarB);
                                        return (f01) e01VarC.e();
                                    }
                                    a41Var.b(15209);
                                }
                                return x21.a(11);
                            } catch (qp1 e11) {
                                a41Var.d(15205, e11);
                                return x21.a(9);
                            } catch (NullPointerException unused2) {
                                a41Var.b(15210);
                                return x21.a(10);
                            }
                        } catch (Throwable th2) {
                            try {
                                z31VarA.b(th2);
                                throw th2;
                            } catch (Throwable th3) {
                                z31VarA.c();
                                throw th3;
                            }
                        }
                    default:
                        lh lhVar2 = (lh) obj;
                        x21 x21Var2 = this.f14048b;
                        x21Var2.getClass();
                        if (vw0.a(lhVar2)) {
                            return new Integer(0);
                        }
                        x21Var2.f14408d.c(15204, lhVar2.name());
                        throw new v21();
                }
            }
        };
        da1 da1Var = da1.f7227a;
        final int i10 = 0;
        x81 x81VarN = r41.N(r41.V(r41.T(r41.V(ga1VarS, y41Var, da1Var), new mq(this, 16), da1Var), new y41(this) { // from class: com.google.android.gms.internal.ads.w21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x21 f14048b;

            {
                this.f14048b = this;
            }

            @Override // com.google.android.gms.internal.ads.y41
            public final Object apply(Object obj) {
                boolean zA;
                switch (i10) {
                    case 0:
                        h01 h01Var = (h01) obj;
                        x21 x21Var = this.f14048b;
                        jt1 jt1Var2 = x21Var.f14406b;
                        String strZ = h01Var.z().z();
                        String strA = h01Var.z().A();
                        a41 a41Var = x21Var.f14408d;
                        z31 z31VarA = a41Var.a(15203);
                        try {
                            z31VarA.a();
                            gx0 gx0VarA = hf1.a(x21Var.f14405a, (lh) jt1Var2.zzb(), strZ, strA, x21Var.f14411g);
                            int i11 = gx0VarA.f8440c;
                            z31VarA.c();
                            int i12 = 2;
                            if (i11 == 2) {
                                a41Var.b(15208);
                                return x21.a(4);
                            }
                            byte[] bArr = gx0VarA.f8439b;
                            if (bArr == null || bArr.length == 0) {
                                a41Var.b(5010);
                                return x21.a(8);
                            }
                            try {
                                mh mhVarD = mh.D(bArr, yo1.a());
                                if (mhVarD.z().z().isEmpty() || mhVarD.z().A().isEmpty() || mhVarD.B().a().length == 0) {
                                    a41Var.b(15207);
                                } else {
                                    if (h01Var.equals(h01.G()) || !TextUtils.equals(h01Var.z().z(), mhVarD.z().z()) || !TextUtils.equals(h01Var.z().A(), mhVarD.z().A())) {
                                        if (i11 == 4) {
                                            m21 m21Var = x21Var.f14410f;
                                            byte[] bArrA = mhVarD.A().a();
                                            File file = m21Var.f10444a;
                                            try {
                                                iz.t(file);
                                                iz.k(file, bArrA);
                                                m21Var.f10445b.getClass();
                                                zA = iw0.a(file);
                                            } catch (IOException | GeneralSecurityException e10) {
                                                m21Var.f10446c.d(2027, e10);
                                                zA = false;
                                            }
                                            try {
                                                file.delete();
                                                break;
                                            } catch (SecurityException unused) {
                                            }
                                            if (!zA) {
                                                a41Var.b(15206);
                                                return x21.a(12);
                                            }
                                            i11 = 4;
                                            break;
                                        }
                                        e01 e01VarC = f01.C();
                                        if (i11 == 2) {
                                            i12 = 4;
                                        } else if (i11 != 3) {
                                            i12 = i11 != 4 ? i11 != 6 ? 1 : 5 : 3;
                                        }
                                        e01VarC.h(i12);
                                        g01 g01VarF = h01.F();
                                        rh rhVarZ = mhVarD.z();
                                        g01VarF.c();
                                        ((h01) g01VarF.f6964b).H(rhVarZ);
                                        lh lhVar = (lh) jt1Var2.zzb();
                                        g01VarF.c();
                                        ((h01) g01VarF.f6964b).J(lhVar);
                                        h01 h01Var2 = (h01) g01VarF.e();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).D(h01Var2);
                                        qo1 qo1VarA = mhVarD.A();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).F(qo1VarA);
                                        qo1 qo1VarB = mhVarD.B();
                                        e01VarC.c();
                                        ((f01) e01VarC.f6964b).E(qo1VarB);
                                        return (f01) e01VarC.e();
                                    }
                                    a41Var.b(15209);
                                }
                                return x21.a(11);
                            } catch (qp1 e11) {
                                a41Var.d(15205, e11);
                                return x21.a(9);
                            } catch (NullPointerException unused2) {
                                a41Var.b(15210);
                                return x21.a(10);
                            }
                        } catch (Throwable th2) {
                            try {
                                z31VarA.b(th2);
                                throw th2;
                            } catch (Throwable th3) {
                                z31VarA.c();
                                throw th3;
                            }
                        }
                    default:
                        lh lhVar2 = (lh) obj;
                        x21 x21Var2 = this.f14048b;
                        x21Var2.getClass();
                        if (vw0.a(lhVar2)) {
                            return new Integer(0);
                        }
                        x21Var2.f14408d.c(15204, lhVar2.name());
                        throw new v21();
                }
            }
        }, executorService), v21.class, f21.f7838g, da1Var);
        this.f14408d.e(15202, x81VarN);
        return x81VarN;
    }
}
