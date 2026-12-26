package x9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.measurement.r4;
import com.unity3d.services.core.fid.Constants;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends g0 {
    public String C;
    public long D;
    public final long E;
    public final long F;
    public List G;
    public String H;
    public final String I;
    public int J;
    public String K;
    public String L;
    public long M;
    public String N;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f35628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35630f;

    public m0(j1 j1Var, long j, long j10, String str) {
        super(j1Var);
        this.M = 0L;
        this.N = null;
        this.E = j;
        this.F = j10;
        this.I = str;
    }

    @Override // x9.g0
    public final boolean A() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026b A[Catch: NameNotFoundException -> 0x0273, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x0273, blocks: (B:99:0x0265, B:101:0x026b), top: B:138:0x0265 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x026e A[PHI: r5 r37
      0x026e: PHI (r5v19 int) = (r5v18 int), (r5v20 int) binds: [B:105:0x0273, B:100:0x0269] A[DONT_GENERATE, DONT_INLINE]
      0x026e: PHI (r37v2 boolean) = (r37v1 boolean), (r37v4 boolean) binds: [B:105:0x0273, B:100:0x0269] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02da  */
    /* JADX WARN: Code duplicated, block: B:122:0x030a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0313  */
    /* JADX WARN: Code duplicated, block: B:130:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x025c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x011c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0185  */
    /* JADX WARN: Code duplicated, block: B:61:0x0196  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0202  */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:81:0x021a  */
    /* JADX WARN: Code duplicated, block: B:88:0x022c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0239  */
    /* JADX WARN: Code duplicated, block: B:93:0x023b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0256  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final g4 B(String str) {
        String str2;
        String str3;
        boolean z2;
        long j;
        boolean zA;
        boolean z8;
        Class<?> clsLoadClass;
        long j10;
        Object objInvoke;
        String str4;
        long jMin;
        long jA;
        int i4;
        Boolean boolM;
        boolean z10;
        boolean z11;
        int i10;
        String str5;
        Boolean boolM2;
        boolean zBooleanValue;
        j1 j1Var;
        String strE;
        boolean z12;
        int i11;
        int i12;
        long j11;
        ApplicationInfo applicationInfoB;
        d0 d0Var;
        long j12;
        int extensionVersion;
        long jV;
        x();
        String strE2 = E();
        String strF = F();
        y();
        String str6 = this.f35628d;
        y();
        long j13 = this.f35629e;
        y();
        w8.z.h(this.f35630f);
        String str7 = this.f35630f;
        j1 j1Var2 = (j1) this.f20791a;
        g gVar = j1Var2.f35597d;
        t0 t0Var = j1Var2.f35599f;
        g gVar2 = j1Var2.f35597d;
        Context context = j1Var2.f35593a;
        e4 e4Var = j1Var2.E;
        a1 a1Var = j1Var2.f35598e;
        gVar.E();
        y();
        x();
        long j14 = this.D;
        long j15 = 0;
        if (j14 == 0) {
            j1.j(e4Var);
            j1 j1Var3 = (j1) e4Var.f20791a;
            String packageName = context.getPackageName();
            e4Var.x();
            w8.z.e(packageName);
            PackageManager packageManager = context.getPackageManager();
            z2 = false;
            MessageDigest messageDigestS = e4.S();
            long jT = -1;
            if (messageDigestS == null) {
                t0 t0Var2 = j1Var3.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.e("Could not get MD5 instance");
                str2 = strF;
                str3 = str6;
            } else {
                if (packageManager != null) {
                    try {
                        if (e4Var.g0(context, packageName)) {
                            str2 = strF;
                            str3 = str6;
                            jT = 0;
                        } else {
                            str2 = strF;
                            try {
                                str3 = str6;
                                try {
                                    Signature[] signatureArr = d9.b.a(context).c(64, j1Var3.f35593a.getPackageName()).signatures;
                                    if (signatureArr == null || signatureArr.length <= 0) {
                                        t0 t0Var3 = j1Var3.f35599f;
                                        j1.l(t0Var3);
                                        t0Var3.E.e("Could not get signatures");
                                    } else {
                                        jT = e4.T(messageDigestS.digest(signatureArr[0].toByteArray()));
                                    }
                                } catch (PackageManager.NameNotFoundException e10) {
                                    e = e10;
                                    t0 t0Var4 = j1Var3.f35599f;
                                    j1.l(t0Var4);
                                    t0Var4.f35750f.f(e, "Package name not found");
                                    j = 0;
                                }
                            } catch (PackageManager.NameNotFoundException e11) {
                                e = e11;
                                str3 = str6;
                                t0 t0Var5 = j1Var3.f35599f;
                                j1.l(t0Var5);
                                t0Var5.f35750f.f(e, "Package name not found");
                                j = 0;
                                this.D = j;
                                zA = j1Var2.a();
                                j1.j(a1Var);
                                boolean z13 = !a1Var.N;
                                x();
                                if (j1Var2.a()) {
                                    z8 = zA;
                                    if (gVar2.K(null, e0.H0)) {
                                        try {
                                            clsLoadClass = context.getClassLoader().loadClass(Constants.FID_CLASS);
                                            if (clsLoadClass == null) {
                                                j10 = j;
                                                try {
                                                    objInvoke = clsLoadClass.getDeclaredMethod(Constants.GET_INSTANCE, Context.class).invoke(null, context);
                                                    if (objInvoke == null) {
                                                        str4 = null;
                                                    } else {
                                                        try {
                                                            str4 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                                        } catch (Exception unused) {
                                                            j1.l(t0Var);
                                                            t0Var.G.e("Failed to retrieve Firebase Instance Id");
                                                            str4 = null;
                                                        }
                                                    }
                                                } catch (Exception unused2) {
                                                    j1.l(t0Var);
                                                    t0Var.F.e("Failed to obtain Firebase Analytics instance");
                                                }
                                                jMin = j1Var2.Z;
                                                j1.j(a1Var);
                                                jA = a1Var.f35356f.a();
                                                if (jA != 0) {
                                                    jMin = Math.min(jMin, jA);
                                                }
                                                y();
                                                i4 = this.J;
                                                boolM = gVar2.M("google_analytics_adid_collection_enabled");
                                                if (boolM != null) {
                                                    z10 = true;
                                                } else {
                                                    z10 = true;
                                                }
                                                j1.j(a1Var);
                                                a1Var.x();
                                                String str8 = str4;
                                                long j16 = jMin;
                                                boolean z14 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
                                                if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                Boolean boolValueOf = Boolean.valueOf(z11);
                                                List list = this.G;
                                                String strG = a1Var.F().g();
                                                if (this.H == null) {
                                                    j1.j(e4Var);
                                                    this.H = e4Var.v0();
                                                }
                                                String str9 = this.H;
                                                if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                                                    x();
                                                    if (this.M == 0) {
                                                        i10 = i4;
                                                    } else {
                                                        j1Var2.G.getClass();
                                                        long jCurrentTimeMillis = System.currentTimeMillis() - this.M;
                                                        i10 = i4;
                                                        if (this.L != null) {
                                                            D();
                                                        }
                                                    }
                                                    if (this.L == null) {
                                                        D();
                                                    }
                                                    str5 = this.L;
                                                } else {
                                                    i10 = i4;
                                                    str5 = null;
                                                }
                                                boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
                                                if (boolM2 == null) {
                                                    zBooleanValue = false;
                                                } else {
                                                    zBooleanValue = boolM2.booleanValue();
                                                }
                                                j1.j(e4Var);
                                                j1Var = (j1) e4Var.f20791a;
                                                String str10 = str5;
                                                strE = E();
                                                boolean z15 = zBooleanValue;
                                                if (j1Var.f35593a.getPackageManager() == null) {
                                                    z12 = z10;
                                                    j11 = 0;
                                                } else {
                                                    try {
                                                        z12 = z10;
                                                        i11 = 0;
                                                        try {
                                                            applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
                                                            if (applicationInfoB != null) {
                                                                i12 = applicationInfoB.targetSdkVersion;
                                                            } else {
                                                                i12 = i11;
                                                            }
                                                        } catch (PackageManager.NameNotFoundException unused3) {
                                                            t0 t0Var6 = j1Var.f35599f;
                                                            j1.l(t0Var6);
                                                            t0Var6.H.f(strE, "PackageManager failed to find running app: app_id");
                                                        }
                                                    } catch (PackageManager.NameNotFoundException unused4) {
                                                        z12 = z10;
                                                        i11 = 0;
                                                    }
                                                    j11 = i12;
                                                }
                                                j1.j(a1Var);
                                                int i13 = a1Var.F().f35783b;
                                                j1.j(a1Var);
                                                a1Var.x();
                                                String str11 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
                                                r4.a();
                                                d0Var = e0.P0;
                                                if (gVar2.K(null, d0Var)) {
                                                    j1.j(e4Var);
                                                    j12 = j11;
                                                    if (Build.VERSION.SDK_INT < 30) {
                                                    }
                                                    r4.a();
                                                    if (gVar2.K(null, d0Var)) {
                                                        j1.j(e4Var);
                                                        jV = e4Var.V();
                                                    } else {
                                                        jV = 0;
                                                    }
                                                    String str12 = gVar2.f35530c;
                                                    String strValueOf = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                                    long j17 = jV;
                                                    long j18 = j1Var2.Z;
                                                    j1.g(j1Var2.Q);
                                                    int iO = hc.o(j1Var2.Q.D());
                                                    int i14 = extensionVersion;
                                                    if (gVar2.K(null, e0.f35463e1)) {
                                                        j15 = j1Var2.f35594a0;
                                                    }
                                                    return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str8, j16, i10, z12, z14, boolValueOf, this.E, list, strG, str9, str10, z15, j12, i13, str11, i14, j17, str12, strValueOf, j18, iO, j15);
                                                }
                                                j12 = j11;
                                                extensionVersion = 0;
                                                r4.a();
                                                if (gVar2.K(null, d0Var)) {
                                                    j1.j(e4Var);
                                                    jV = e4Var.V();
                                                } else {
                                                    jV = 0;
                                                }
                                                String str13 = gVar2.f35530c;
                                                String strValueOf2 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                                long j19 = jV;
                                                long j110 = j1Var2.Z;
                                                j1.g(j1Var2.Q);
                                                int iO2 = hc.o(j1Var2.Q.D());
                                                int i15 = extensionVersion;
                                                if (gVar2.K(null, e0.f35463e1)) {
                                                    j15 = j1Var2.f35594a0;
                                                }
                                                return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str8, j16, i10, z12, z14, boolValueOf, this.E, list, strG, str9, str10, z15, j12, i13, str11, i15, j19, str13, strValueOf2, j110, iO2, j15);
                                            }
                                        } catch (ClassNotFoundException unused5) {
                                        }
                                        str4 = null;
                                        jMin = j1Var2.Z;
                                        j1.j(a1Var);
                                        jA = a1Var.f35356f.a();
                                        if (jA != 0) {
                                            jMin = Math.min(jMin, jA);
                                        }
                                        y();
                                        i4 = this.J;
                                        boolM = gVar2.M("google_analytics_adid_collection_enabled");
                                        if (boolM != null) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        j1.j(a1Var);
                                        a1Var.x();
                                        String str14 = str4;
                                        long j111 = jMin;
                                        boolean z16 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
                                        if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        Boolean boolValueOf2 = Boolean.valueOf(z11);
                                        List list2 = this.G;
                                        String strG2 = a1Var.F().g();
                                        if (this.H == null) {
                                            j1.j(e4Var);
                                            this.H = e4Var.v0();
                                        }
                                        String str15 = this.H;
                                        if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                                            i10 = i4;
                                            str5 = null;
                                        } else {
                                            x();
                                            if (this.M == 0) {
                                                i10 = i4;
                                            } else {
                                                j1Var2.G.getClass();
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.M;
                                                i10 = i4;
                                                if (this.L != null) {
                                                    D();
                                                }
                                            }
                                            if (this.L == null) {
                                                D();
                                            }
                                            str5 = this.L;
                                        }
                                        boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
                                        if (boolM2 == null) {
                                            zBooleanValue = false;
                                        } else {
                                            zBooleanValue = boolM2.booleanValue();
                                        }
                                        j1.j(e4Var);
                                        j1Var = (j1) e4Var.f20791a;
                                        String str16 = str5;
                                        strE = E();
                                        boolean z17 = zBooleanValue;
                                        if (j1Var.f35593a.getPackageManager() == null) {
                                            z12 = z10;
                                            j11 = 0;
                                        } else {
                                            z12 = z10;
                                            i11 = 0;
                                            applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
                                            if (applicationInfoB != null) {
                                                i12 = applicationInfoB.targetSdkVersion;
                                            } else {
                                                i12 = i11;
                                            }
                                            j11 = i12;
                                        }
                                        j1.j(a1Var);
                                        int i16 = a1Var.F().f35783b;
                                        j1.j(a1Var);
                                        a1Var.x();
                                        String str17 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
                                        r4.a();
                                        d0Var = e0.P0;
                                        if (gVar2.K(null, d0Var)) {
                                            j1.j(e4Var);
                                            j12 = j11;
                                            if (Build.VERSION.SDK_INT < 30) {
                                            }
                                            r4.a();
                                            if (gVar2.K(null, d0Var)) {
                                                j1.j(e4Var);
                                                jV = e4Var.V();
                                            } else {
                                                jV = 0;
                                            }
                                            String str18 = gVar2.f35530c;
                                            String strValueOf3 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                            long j112 = jV;
                                            long j113 = j1Var2.Z;
                                            j1.g(j1Var2.Q);
                                            int iO3 = hc.o(j1Var2.Q.D());
                                            int i17 = extensionVersion;
                                            if (gVar2.K(null, e0.f35463e1)) {
                                                j15 = j1Var2.f35594a0;
                                            }
                                            return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str14, j111, i10, z12, z16, boolValueOf2, this.E, list2, strG2, str15, str16, z17, j12, i16, str17, i17, j112, str18, strValueOf3, j113, iO3, j15);
                                        }
                                        j12 = j11;
                                        extensionVersion = 0;
                                        r4.a();
                                        if (gVar2.K(null, d0Var)) {
                                            j1.j(e4Var);
                                            jV = e4Var.V();
                                        } else {
                                            jV = 0;
                                        }
                                        String str19 = gVar2.f35530c;
                                        String strValueOf4 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                        long j114 = jV;
                                        long j115 = j1Var2.Z;
                                        j1.g(j1Var2.Q);
                                        int iO4 = hc.o(j1Var2.Q.D());
                                        int i18 = extensionVersion;
                                        if (gVar2.K(null, e0.f35463e1)) {
                                            j15 = j1Var2.f35594a0;
                                        }
                                        return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str14, j111, i10, z12, z16, boolValueOf2, this.E, list2, strG2, str15, str16, z17, j12, i16, str17, i18, j114, str19, strValueOf4, j115, iO4, j15);
                                    }
                                    j1.l(t0Var);
                                    t0Var.J.e("Disabled IID for tests.");
                                } else {
                                    z8 = zA;
                                }
                                j10 = j;
                                str4 = null;
                                jMin = j1Var2.Z;
                                j1.j(a1Var);
                                jA = a1Var.f35356f.a();
                                if (jA != 0) {
                                    jMin = Math.min(jMin, jA);
                                }
                                y();
                                i4 = this.J;
                                boolM = gVar2.M("google_analytics_adid_collection_enabled");
                                if (boolM != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                j1.j(a1Var);
                                a1Var.x();
                                String str110 = str4;
                                long j116 = jMin;
                                boolean z18 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
                                if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                Boolean boolValueOf3 = Boolean.valueOf(z11);
                                List list3 = this.G;
                                String strG3 = a1Var.F().g();
                                if (this.H == null) {
                                    j1.j(e4Var);
                                    this.H = e4Var.v0();
                                }
                                String str111 = this.H;
                                if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                                    i10 = i4;
                                    str5 = null;
                                } else {
                                    x();
                                    if (this.M == 0) {
                                        i10 = i4;
                                    } else {
                                        j1Var2.G.getClass();
                                        long jCurrentTimeMillis3 = System.currentTimeMillis() - this.M;
                                        i10 = i4;
                                        if (this.L != null) {
                                            D();
                                        }
                                    }
                                    if (this.L == null) {
                                        D();
                                    }
                                    str5 = this.L;
                                }
                                boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
                                if (boolM2 == null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = boolM2.booleanValue();
                                }
                                j1.j(e4Var);
                                j1Var = (j1) e4Var.f20791a;
                                String str112 = str5;
                                strE = E();
                                boolean z19 = zBooleanValue;
                                if (j1Var.f35593a.getPackageManager() == null) {
                                    z12 = z10;
                                    j11 = 0;
                                } else {
                                    z12 = z10;
                                    i11 = 0;
                                    applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
                                    if (applicationInfoB != null) {
                                        i12 = applicationInfoB.targetSdkVersion;
                                    } else {
                                        i12 = i11;
                                    }
                                    j11 = i12;
                                }
                                j1.j(a1Var);
                                int i19 = a1Var.F().f35783b;
                                j1.j(a1Var);
                                a1Var.x();
                                String str113 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
                                r4.a();
                                d0Var = e0.P0;
                                if (gVar2.K(null, d0Var)) {
                                    j1.j(e4Var);
                                    j12 = j11;
                                    if (Build.VERSION.SDK_INT < 30) {
                                    }
                                    r4.a();
                                    if (gVar2.K(null, d0Var)) {
                                        j1.j(e4Var);
                                        jV = e4Var.V();
                                    } else {
                                        jV = 0;
                                    }
                                    String str114 = gVar2.f35530c;
                                    String strValueOf5 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                    long j117 = jV;
                                    long j118 = j1Var2.Z;
                                    j1.g(j1Var2.Q);
                                    int iO5 = hc.o(j1Var2.Q.D());
                                    int i110 = extensionVersion;
                                    if (gVar2.K(null, e0.f35463e1)) {
                                        j15 = j1Var2.f35594a0;
                                    }
                                    return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str110, j116, i10, z12, z18, boolValueOf3, this.E, list3, strG3, str111, str112, z19, j12, i19, str113, i110, j117, str114, strValueOf5, j118, iO5, j15);
                                }
                                j12 = j11;
                                extensionVersion = 0;
                                r4.a();
                                if (gVar2.K(null, d0Var)) {
                                    j1.j(e4Var);
                                    jV = e4Var.V();
                                } else {
                                    jV = 0;
                                }
                                String str115 = gVar2.f35530c;
                                String strValueOf6 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                                long j119 = jV;
                                long j1110 = j1Var2.Z;
                                j1.g(j1Var2.Q);
                                int iO6 = hc.o(j1Var2.Q.D());
                                int i111 = extensionVersion;
                                if (gVar2.K(null, e0.f35463e1)) {
                                    j15 = j1Var2.f35594a0;
                                }
                                return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z13, str110, j116, i10, z12, z18, boolValueOf3, this.E, list3, strG3, str111, str112, z19, j12, i19, str113, i111, j119, str115, strValueOf6, j1110, iO6, j15);
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e12) {
                        e = e12;
                        str2 = strF;
                    }
                } else {
                    str2 = strF;
                    str3 = str6;
                }
                j = 0;
                this.D = j;
            }
            j = jT;
            this.D = j;
        } else {
            str2 = strF;
            str3 = str6;
            z2 = false;
            j = j14;
        }
        zA = j1Var2.a();
        j1.j(a1Var);
        boolean z110 = !a1Var.N;
        x();
        if (j1Var2.a()) {
            z8 = zA;
        } else {
            z8 = zA;
            if (gVar2.K(null, e0.H0)) {
                clsLoadClass = context.getClassLoader().loadClass(Constants.FID_CLASS);
                if (clsLoadClass == null) {
                    j10 = j;
                    objInvoke = clsLoadClass.getDeclaredMethod(Constants.GET_INSTANCE, Context.class).invoke(null, context);
                    if (objInvoke == null) {
                        str4 = null;
                    } else {
                        str4 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                    }
                    jMin = j1Var2.Z;
                    j1.j(a1Var);
                    jA = a1Var.f35356f.a();
                    if (jA != 0) {
                        jMin = Math.min(jMin, jA);
                    }
                    y();
                    i4 = this.J;
                    boolM = gVar2.M("google_analytics_adid_collection_enabled");
                    if (boolM != null || boolM.booleanValue()) {
                        z10 = true;
                    } else {
                        z10 = z2;
                    }
                    j1.j(a1Var);
                    a1Var.x();
                    String str116 = str4;
                    long j1111 = jMin;
                    boolean z111 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
                    if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z11);
                    List list4 = this.G;
                    String strG4 = a1Var.F().g();
                    if (this.H == null) {
                        j1.j(e4Var);
                        this.H = e4Var.v0();
                    }
                    String str117 = this.H;
                    if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                        i10 = i4;
                        str5 = null;
                    } else {
                        x();
                        if (this.M == 0) {
                            i10 = i4;
                        } else {
                            j1Var2.G.getClass();
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - this.M;
                            i10 = i4;
                            if (this.L != null && jCurrentTimeMillis4 > 86400000 && this.N == null) {
                                D();
                            }
                        }
                        if (this.L == null) {
                            D();
                        }
                        str5 = this.L;
                    }
                    boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
                    if (boolM2 == null) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = boolM2.booleanValue();
                    }
                    j1.j(e4Var);
                    j1Var = (j1) e4Var.f20791a;
                    String str118 = str5;
                    strE = E();
                    boolean z112 = zBooleanValue;
                    if (j1Var.f35593a.getPackageManager() == null) {
                        z12 = z10;
                        j11 = 0;
                    } else {
                        z12 = z10;
                        i11 = 0;
                        applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
                        if (applicationInfoB != null) {
                            i12 = applicationInfoB.targetSdkVersion;
                        } else {
                            i12 = i11;
                        }
                        j11 = i12;
                    }
                    j1.j(a1Var);
                    int i112 = a1Var.F().f35783b;
                    j1.j(a1Var);
                    a1Var.x();
                    String str119 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
                    r4.a();
                    d0Var = e0.P0;
                    if (gVar2.K(null, d0Var)) {
                        j1.j(e4Var);
                        j12 = j11;
                        if (Build.VERSION.SDK_INT < 30 && SdkExtensions.getExtensionVersion(30) > 3) {
                            extensionVersion = SdkExtensions.getExtensionVersion(1000000);
                        }
                        r4.a();
                        if (gVar2.K(null, d0Var)) {
                            j1.j(e4Var);
                            jV = e4Var.V();
                        } else {
                            jV = 0;
                        }
                        String str1110 = gVar2.f35530c;
                        String strValueOf7 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                        long j1112 = jV;
                        long j1113 = j1Var2.Z;
                        j1.g(j1Var2.Q);
                        int iO7 = hc.o(j1Var2.Q.D());
                        int i113 = extensionVersion;
                        if (gVar2.K(null, e0.f35463e1)) {
                            j15 = j1Var2.f35594a0;
                        }
                        return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str116, j1111, i10, z12, z111, boolValueOf4, this.E, list4, strG4, str117, str118, z112, j12, i112, str119, i113, j1112, str1110, strValueOf7, j1113, iO7, j15);
                    }
                    j12 = j11;
                    extensionVersion = 0;
                    r4.a();
                    if (gVar2.K(null, d0Var)) {
                        j1.j(e4Var);
                        jV = e4Var.V();
                    } else {
                        jV = 0;
                    }
                    String str1111 = gVar2.f35530c;
                    String strValueOf8 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                    long j1114 = jV;
                    long j1115 = j1Var2.Z;
                    j1.g(j1Var2.Q);
                    int iO8 = hc.o(j1Var2.Q.D());
                    int i114 = extensionVersion;
                    if (gVar2.K(null, e0.f35463e1)) {
                        j15 = j1Var2.f35594a0;
                    }
                    return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str116, j1111, i10, z12, z111, boolValueOf4, this.E, list4, strG4, str117, str118, z112, j12, i112, str119, i114, j1114, str1111, strValueOf8, j1115, iO8, j15);
                }
                str4 = null;
                jMin = j1Var2.Z;
                j1.j(a1Var);
                jA = a1Var.f35356f.a();
                if (jA != 0) {
                    jMin = Math.min(jMin, jA);
                }
                y();
                i4 = this.J;
                boolM = gVar2.M("google_analytics_adid_collection_enabled");
                if (boolM != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                j1.j(a1Var);
                a1Var.x();
                String str1112 = str4;
                long j1116 = jMin;
                boolean z113 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
                if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Boolean boolValueOf5 = Boolean.valueOf(z11);
                List list5 = this.G;
                String strG5 = a1Var.F().g();
                if (this.H == null) {
                    j1.j(e4Var);
                    this.H = e4Var.v0();
                }
                String str1113 = this.H;
                if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                    i10 = i4;
                    str5 = null;
                } else {
                    x();
                    if (this.M == 0) {
                        i10 = i4;
                    } else {
                        j1Var2.G.getClass();
                        long jCurrentTimeMillis5 = System.currentTimeMillis() - this.M;
                        i10 = i4;
                        if (this.L != null) {
                            D();
                        }
                    }
                    if (this.L == null) {
                        D();
                    }
                    str5 = this.L;
                }
                boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
                if (boolM2 == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = boolM2.booleanValue();
                }
                j1.j(e4Var);
                j1Var = (j1) e4Var.f20791a;
                String str1114 = str5;
                strE = E();
                boolean z114 = zBooleanValue;
                if (j1Var.f35593a.getPackageManager() == null) {
                    z12 = z10;
                    j11 = 0;
                } else {
                    z12 = z10;
                    i11 = 0;
                    applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
                    if (applicationInfoB != null) {
                        i12 = applicationInfoB.targetSdkVersion;
                    } else {
                        i12 = i11;
                    }
                    j11 = i12;
                }
                j1.j(a1Var);
                int i115 = a1Var.F().f35783b;
                j1.j(a1Var);
                a1Var.x();
                String str1115 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
                r4.a();
                d0Var = e0.P0;
                if (gVar2.K(null, d0Var)) {
                    j1.j(e4Var);
                    j12 = j11;
                    if (Build.VERSION.SDK_INT < 30) {
                    }
                    r4.a();
                    if (gVar2.K(null, d0Var)) {
                        j1.j(e4Var);
                        jV = e4Var.V();
                    } else {
                        jV = 0;
                    }
                    String str1116 = gVar2.f35530c;
                    String strValueOf9 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                    long j1117 = jV;
                    long j1118 = j1Var2.Z;
                    j1.g(j1Var2.Q);
                    int iO9 = hc.o(j1Var2.Q.D());
                    int i116 = extensionVersion;
                    if (gVar2.K(null, e0.f35463e1)) {
                        j15 = j1Var2.f35594a0;
                    }
                    return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str1112, j1116, i10, z12, z113, boolValueOf5, this.E, list5, strG5, str1113, str1114, z114, j12, i115, str1115, i116, j1117, str1116, strValueOf9, j1118, iO9, j15);
                }
                j12 = j11;
                extensionVersion = 0;
                r4.a();
                if (gVar2.K(null, d0Var)) {
                    j1.j(e4Var);
                    jV = e4Var.V();
                } else {
                    jV = 0;
                }
                String str1117 = gVar2.f35530c;
                String strValueOf10 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
                long j1119 = jV;
                long j11110 = j1Var2.Z;
                j1.g(j1Var2.Q);
                int iO10 = hc.o(j1Var2.Q.D());
                int i117 = extensionVersion;
                if (gVar2.K(null, e0.f35463e1)) {
                    j15 = j1Var2.f35594a0;
                }
                return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str1112, j1116, i10, z12, z113, boolValueOf5, this.E, list5, strG5, str1113, str1114, z114, j12, i115, str1115, i117, j1119, str1117, strValueOf10, j11110, iO10, j15);
            }
            j1.l(t0Var);
            t0Var.J.e("Disabled IID for tests.");
        }
        j10 = j;
        str4 = null;
        jMin = j1Var2.Z;
        j1.j(a1Var);
        jA = a1Var.f35356f.a();
        if (jA != 0) {
            jMin = Math.min(jMin, jA);
        }
        y();
        i4 = this.J;
        boolM = gVar2.M("google_analytics_adid_collection_enabled");
        if (boolM != null) {
            z10 = true;
        } else {
            z10 = true;
        }
        j1.j(a1Var);
        a1Var.x();
        String str1118 = str4;
        long j11111 = jMin;
        boolean z115 = a1Var.B().getBoolean("deferred_analytics_collection", z2);
        if (gVar2.P("google_analytics_default_allow_ad_personalization_signals", true) != s1.GRANTED) {
            z11 = true;
        } else {
            z11 = false;
        }
        Boolean boolValueOf6 = Boolean.valueOf(z11);
        List list6 = this.G;
        String strG6 = a1Var.F().g();
        if (this.H == null) {
            j1.j(e4Var);
            this.H = e4Var.v0();
        }
        String str1119 = this.H;
        if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
            i10 = i4;
            str5 = null;
        } else {
            x();
            if (this.M == 0) {
                i10 = i4;
            } else {
                j1Var2.G.getClass();
                long jCurrentTimeMillis6 = System.currentTimeMillis() - this.M;
                i10 = i4;
                if (this.L != null) {
                    D();
                }
            }
            if (this.L == null) {
                D();
            }
            str5 = this.L;
        }
        boolM2 = gVar2.M("google_analytics_sgtm_upload_enabled");
        if (boolM2 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolM2.booleanValue();
        }
        j1.j(e4Var);
        j1Var = (j1) e4Var.f20791a;
        String str11110 = str5;
        strE = E();
        boolean z116 = zBooleanValue;
        if (j1Var.f35593a.getPackageManager() == null) {
            z12 = z10;
            j11 = 0;
        } else {
            z12 = z10;
            i11 = 0;
            applicationInfoB = d9.b.a(j1Var.f35593a).b(0, strE);
            if (applicationInfoB != null) {
                i12 = applicationInfoB.targetSdkVersion;
            } else {
                i12 = i11;
            }
            j11 = i12;
        }
        j1.j(a1Var);
        int i118 = a1Var.F().f35783b;
        j1.j(a1Var);
        a1Var.x();
        String str11111 = o.b(a1Var.B().getString("dma_consent_settings", null)).f35655b;
        r4.a();
        d0Var = e0.P0;
        if (gVar2.K(null, d0Var)) {
            j1.j(e4Var);
            j12 = j11;
            if (Build.VERSION.SDK_INT < 30) {
            }
            r4.a();
            if (gVar2.K(null, d0Var)) {
                j1.j(e4Var);
                jV = e4Var.V();
            } else {
                jV = 0;
            }
            String str11112 = gVar2.f35530c;
            String strValueOf11 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
            long j11112 = jV;
            long j11113 = j1Var2.Z;
            j1.g(j1Var2.Q);
            int iO11 = hc.o(j1Var2.Q.D());
            int i119 = extensionVersion;
            if (gVar2.K(null, e0.f35463e1)) {
                j15 = j1Var2.f35594a0;
            }
            return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str1118, j11111, i10, z12, z115, boolValueOf6, this.E, list6, strG6, str1119, str11110, z116, j12, i118, str11111, i119, j11112, str11112, strValueOf11, j11113, iO11, j15);
        }
        j12 = j11;
        extensionVersion = 0;
        r4.a();
        if (gVar2.K(null, d0Var)) {
            j1.j(e4Var);
            jV = e4Var.V();
        } else {
            jV = 0;
        }
        String str11113 = gVar2.f35530c;
        String strValueOf12 = String.valueOf(v1.h(gVar2.P("google_analytics_default_allow_ad_personalization_signals", true)));
        long j11114 = jV;
        long j11115 = j1Var2.Z;
        j1.g(j1Var2.Q);
        int iO12 = hc.o(j1Var2.Q.D());
        int i1110 = extensionVersion;
        if (gVar2.K(null, e0.f35463e1)) {
            j15 = j1Var2.f35594a0;
        }
        return new g4(strE2, str2, str3, j13, str7, 161000L, j10, str, z8, z110, str1118, j11111, i10, z12, z115, boolValueOf6, this.E, list6, strG6, str1119, str11110, z116, j12, i118, str11111, i1110, j11114, str11113, strValueOf12, j11115, iO12, j15);
    }

    public final void D() {
        String str;
        x();
        j1 j1Var = (j1) this.f20791a;
        a1 a1Var = j1Var.f35598e;
        t0 t0Var = j1Var.f35599f;
        j1.j(a1Var);
        if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            e4 e4Var = j1Var.E;
            j1.j(e4Var);
            e4Var.x0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            j1.l(t0Var);
            t0Var.I.e("Analytics Storage consent is not granted");
            str = null;
        }
        j1.l(t0Var);
        t0Var.I.e("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.L = str;
        j1Var.G.getClass();
        this.M = System.currentTimeMillis();
    }

    public final String E() {
        y();
        w8.z.h(this.f35627c);
        return this.f35627c;
    }

    public final String F() {
        x();
        y();
        w8.z.h(this.K);
        return this.K;
    }
}
