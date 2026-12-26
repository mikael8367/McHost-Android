package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qi0 implements ri0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f12061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f12062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Serializable f12063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12064f;

    public /* synthetic */ qi0(int i4, int i10, WebView webView, String str, String str2, String str3) {
        this.f12061c = str;
        this.f12059a = i4;
        this.f12062d = str2;
        this.f12064f = webView;
        this.f12063e = str3;
        this.f12060b = i10;
    }

    public void a(float f10, long j) {
        int i4 = (this.f12060b + 1) % 20;
        this.f12060b = i4;
        o1.a[] aVarArr = (o1.a[]) this.f12061c;
        l0.a1 a1Var = o1.c.f28526a;
        o1.a aVar = aVarArr[i4];
        if (aVar != null) {
            aVar.f28520a = j;
            aVar.f28521b = f10;
        } else {
            o1.a aVar2 = new o1.a();
            aVar2.f28520a = j;
            aVar2.f28521b = f10;
            aVarArr[i4] = aVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public float b(float f10) {
        float f11;
        float[] fArr;
        ?? r14;
        float f12;
        float fSignum;
        float f13 = f10;
        float f14 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f13 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalStateException(("maximumVelocity should be a positive value. You specified=" + f13).toString());
        }
        float[] fArr2 = (float[]) this.f12062d;
        float[] fArr3 = (float[]) this.f12063e;
        int i4 = this.f12060b;
        o1.a[] aVarArr = (o1.a[]) this.f12061c;
        o1.a aVar = aVarArr[i4];
        if (aVar == null) {
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            o1.a aVar2 = aVar;
            int i10 = 0;
            while (true) {
                o1.a aVar3 = aVarArr[i4];
                if (aVar3 == null) {
                    f11 = f14;
                    fArr = fArr2;
                    r14 = 0;
                    break;
                }
                long j = aVar.f28520a;
                f11 = f14;
                fArr = fArr2;
                long j10 = aVar3.f28520a;
                float f15 = j - j10;
                r14 = 0;
                r14 = 0;
                r14 = 0;
                float fAbs = Math.abs(j10 - aVar2.f28520a);
                if (f15 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i10] = aVar3.f28521b;
                fArr3[i10] = -f15;
                if (i4 == 0) {
                    i4 = 20;
                }
                i4--;
                i10++;
                if (i10 >= 20) {
                    break;
                }
                aVar2 = aVar3;
                f14 = f11;
                fArr2 = fArr;
            }
            if (i10 >= this.f12059a) {
                int iD = t.f.d(1);
                if (iD == 0) {
                    try {
                        float[] fArr4 = (float[]) this.f12064f;
                        o1.c.c(fArr3, fArr, i10, fArr4);
                        fSignum = fArr4[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f11;
                    }
                } else {
                    if (iD != 1) {
                        throw new bb.m((boolean) r14);
                    }
                    l0.a1 a1Var = o1.c.f28526a;
                    if (i10 < 2) {
                        fSignum = f11;
                    } else if (i10 == 2) {
                        float f16 = fArr3[r14];
                        float f17 = fArr3[1];
                        if (f16 == f17) {
                            fSignum = f11;
                        } else {
                            fSignum = (fArr[r14] - fArr[1]) / (f16 - f17);
                        }
                    } else {
                        int i11 = i10 - 1;
                        float fAbs2 = f11;
                        for (int i12 = i11; i12 > 0; i12--) {
                            int i13 = i12 - 1;
                            if (fArr3[i12] != fArr3[i13]) {
                                float fSignum2 = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                                float f18 = (fArr[i12] - fArr[i13]) / (fArr3[i12] - fArr3[i13]);
                                fAbs2 += Math.abs(f18) * (f18 - fSignum2);
                                if (i12 == i11) {
                                    fAbs2 *= 0.5f;
                                }
                            }
                        }
                        fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                    }
                }
                f12 = fSignum * 1000;
            } else {
                f12 = f11;
            }
        }
        if (f12 == f11) {
            return f11;
        }
        if (f12 <= f11) {
            f13 = -f13;
            if (f12 >= f13) {
                return f12;
            }
        } else if (f12 <= f13) {
            f13 = f12;
        }
        return f13;
    }

    @Override // com.google.android.gms.internal.ads.ri0
    public Object zza() {
        String str = (String) this.f12061c;
        String str2 = (String) this.f12062d;
        WebView webView = (WebView) this.f12064f;
        String str3 = (String) this.f12063e;
        int i4 = this.f12060b;
        if (TextUtils.isEmpty("Google")) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        cm cmVar = new cm("Google", str, false);
        bv0 bv0VarL = o90.l("javascript");
        int i10 = this.f12059a;
        xu0 xu0VarN = o90.n(hc.k(i10));
        bv0 bv0Var = bv0.NONE;
        if (bv0VarL == bv0Var) {
            int i11 = z7.z.f37050b;
            a8.m.f("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (xu0VarN == null) {
            String strConcat = "Omid html session error; Unable to parse creative type: ".concat(hc.k(i10));
            int i12 = z7.z.f37050b;
            a8.m.f(strConcat);
            return null;
        }
        bv0 bv0VarL2 = o90.l(str2);
        if (xu0VarN == xu0.VIDEO && bv0VarL2 == bv0Var) {
            String strValueOf = String.valueOf(str2);
            int i13 = z7.z.f37050b;
            a8.m.f("Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf));
            return null;
        }
        y7 y7Var = new y7(cmVar, webView, str3, "", tu0.HTML);
        hx0 hx0VarA = hx0.a(xu0VarN, o90.m(hc.m(i4)), bv0VarL, bv0VarL2, true);
        if (bp1.F.f11534b) {
            return new ti0(new uu0(hx0VarA, y7Var, UUID.randomUUID().toString()), y7Var);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, o1.a[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [float[], java.io.Serializable] */
    public qi0() {
        int i4;
        int iD = t.f.d(1);
        if (iD == 0) {
            i4 = 3;
        } else {
            if (iD != 1) {
                throw new bb.m(false);
            }
            i4 = 2;
        }
        this.f12059a = i4;
        this.f12061c = new o1.a[20];
        this.f12062d = new float[20];
        this.f12063e = new float[20];
        this.f12064f = new float[3];
    }
}
