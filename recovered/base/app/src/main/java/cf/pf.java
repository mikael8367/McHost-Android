package cf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pf implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4612e;

    public /* synthetic */ pf(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f4608a = i4;
        this.f4611d = obj;
        this.f4612e = obj2;
        this.f4609b = obj3;
        this.f4610c = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:120:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x040c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0412  */
    /* JADX WARN: Code duplicated, block: B:132:0x0417  */
    /* JADX WARN: Code duplicated, block: B:135:0x0422 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0427  */
    /* JADX WARN: Code duplicated, block: B:140:0x043b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0447  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [jf.p] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r50v3, types: [jf.p] */
    /* JADX WARN: Type inference failed for: r50v4 */
    @Override // kg.c
    public final Object invoke(Object obj) {
        Long lValueOf;
        float f10;
        float f11;
        long j;
        long j10;
        long j11;
        long j12;
        int i4;
        Iterator it;
        float f12;
        ArrayList arrayList;
        int i10;
        int i11;
        long j13;
        int i12;
        float f13;
        float f14;
        boolean z2;
        float f15;
        boolean z8;
        long j14;
        int i13;
        List list;
        float f16;
        long j15;
        boolean z10;
        String strConcat;
        int i14 = 2;
        int i15 = 24;
        int i16 = 8;
        int i17 = 5;
        ag.c cVar = null;
        switch (this.f4608a) {
            case 0:
                HttpUrl url = (HttpUrl) this.f4611d;
                OkHttpClient okHttpClient = (OkHttpClient) this.f4612e;
                kg.c cVar2 = (kg.c) this.f4609b;
                String str = (String) this.f4610c;
                long jLongValue = ((Long) obj).longValue();
                Request.Builder builder = new Request.Builder();
                kotlin.jvm.internal.m.f(url, "url");
                builder.f29021a = url;
                if (str != null) {
                    builder.d("User-Agent", str);
                }
                if (jLongValue > 0) {
                    builder.d("Range", "bytes=" + jLongValue + '-');
                }
                RealCall realCallB = okHttpClient.b(builder.a());
                cVar2.invoke(realCallB);
                Response responseA = realCallB.a();
                try {
                    List list2 = uf.E;
                    long jA = rf.a(Response.k("Content-Range", responseA), jLongValue, responseA.f29035d);
                    ResponseBody responseBody = responseA.C;
                    if (responseBody != null) {
                        return new sf(responseBody.k(), jA);
                    }
                    throw new IOException("Empty download.");
                } catch (IOException e10) {
                    responseA.close();
                    throw e10;
                }
            case 1:
                gf.l2 l2Var = (gf.l2) this.f4611d;
                xe.g gVar = (xe.g) this.f4612e;
                kg.c cVar3 = (kg.c) this.f4609b;
                String str2 = (String) this.f4610c;
                String str3 = (String) obj;
                String strH = l.c.h("[McHost] Rewarded ad unavailable: ", str3);
                Set set = gf.l2.Q1;
                l2Var.i(strH);
                ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new af.f1(l2Var, str3, gVar, cVar3, str2, (ag.c) null, 9), 3);
                break;
            case 2:
                ?? r14 = (jf.p) this.f4611d;
                jf.q qVar = (jf.q) this.f4612e;
                l0.y0 y0Var = (l0.y0) this.f4609b;
                l0.t0 t0Var = (l0.t0) this.f4610c;
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                long jH = y0Var.h() - qVar.f25076d;
                if (jH < 0) {
                    jH = 0;
                }
                long j16 = qVar.f25077e;
                Long lValueOf2 = Long.valueOf(j16);
                if (j16 < 0) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    long jLongValue2 = lValueOf2.longValue() - qVar.f25076d;
                    if (jLongValue2 < 0) {
                        jLongValue2 = 0;
                    }
                    lValueOf = Long.valueOf(jLongValue2);
                } else {
                    lValueOf = null;
                }
                ArrayList arrayList2 = jf.p.f25056u;
                ArrayList arrayList3 = jf.p.f25055t;
                float f17 = r14.f25064c;
                long j17 = r14.f25070i;
                int i18 = 3;
                float f18 = r14.f25063b;
                float f19 = r14.f25066e;
                float f20 = r14.f25065d;
                jf.q qVar2 = r14.f25062a;
                Long l10 = lValueOf;
                jf.e eVar = qVar2.f25073a;
                boolean z11 = qVar2.f25074b;
                int iOrdinal = eVar.ordinal();
                if (iOrdinal == 0) {
                    ?? r19 = jf.p.f25049n;
                    float f21 = r14.f25072l;
                    long j18 = r14.f25069h;
                    List list3 = r14.f25071k;
                    float f22 = r14.f25067f;
                    float f23 = r14.f25065d;
                    float f24 = 1.0f;
                    if (l10 != null && l10.longValue() < j18) {
                        long jLongValue3 = jH - l10.longValue();
                        float fA = r14.a(l10.longValue());
                        float f25 = (((long) (z11 ? -1 : 1)) * jLongValue3 * 0.12f * f17) + fA;
                        jf.p.c(r14, Canvas, jf.p.f25051p, f25, f23 - ((jLongValue3 / ((long) 120)) % ((long) 2) == 0 ? 2 * f17 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), r19, !z11, 64);
                        int i19 = 0;
                        while (i19 < 4) {
                            float f26 = jLongValue3 / 900.0f;
                            if (f26 > f24) {
                                f26 = f24;
                            }
                            float f27 = i19;
                            float f28 = f24;
                            float f29 = f17 * 1.5f;
                            f1.d.s(Canvas, d1.u.c(1 - f26, d1.h0.d(4285252170L)), d9.a.a(((f27 - 1.5f) * 4 * f17) + fA, ((f23 - (16 * f17)) - ((f26 * 14) * f17)) - (f27 * f17)), kb.a2.a(f29, f29), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            i19++;
                            f24 = f28;
                        }
                        if (f25 <= (-20) * f17 || f25 >= (20 * f17) + f18) {
                            t0Var.setValue(null);
                        }
                    } else if (jH < j18) {
                        long j19 = r14.f25068g;
                        boolean z12 = jH < j19;
                        List list4 = (z12 && (jH / ((long) 180)) % ((long) 2) == 0) ? jf.p.f25052q : jf.p.f25051p;
                        boolean z13 = !z12 && ((jH - j19) / ((long) 180)) % ((long) 2) == 0;
                        float f30 = z12 ? 1.0f : (((jH - j19) / 2600.0f) * 0.08f) + 1.0f;
                        float fA2 = r14.a(jH);
                        ?? r110 = r19;
                        if (z13) {
                            r110 = jf.p.f25050o;
                        }
                        r14.b(Canvas, list4, fA2, f23, r110, !z11, f30);
                    } else {
                        long j20 = jH - j18;
                        if (j20 < 1000) {
                            int iHashCode = qVar2.hashCode();
                            f10 = f22;
                            f11 = f18;
                            int i20 = iHashCode >> 31;
                            j = jH;
                            int i21 = ~iHashCode;
                            ng.e eVar2 = new ng.e();
                            eVar2.f28469c = iHashCode;
                            eVar2.f28470d = i20;
                            eVar2.f28471e = 0;
                            eVar2.f28472f = 0;
                            eVar2.C = i21;
                            eVar2.D = (iHashCode << 10) ^ (i20 >>> 4);
                            if ((iHashCode | i20 | i21) == 0) {
                                throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
                            }
                            for (int i22 = 0; i22 < 64; i22++) {
                                eVar2.c();
                            }
                            int i23 = 0;
                            while (i23 < 22) {
                                float f31 = j20;
                                float fB = ((eVar2.b() - 0.5f) * 0.22f * f17 * f31) + f10;
                                ng.e eVar3 = eVar2;
                                int i24 = i23;
                                float f32 = (3.5E-4f * f17 * f31 * f31) + ((-eVar2.b()) * 0.25f * f17 * f31) + (f23 - (6 * f17));
                                long jC = d1.u.c(1 - (f31 / 1000.0f), ((d1.u) th.F(new d1.u(d1.h0.d(4285252170L)), new d1.u(d1.h0.d(4282289710L)), new d1.u(d1.h0.d(4287401100L)), new d1.u(d1.h0.d(4294177260L)), new d1.u(d1.h0.d(4280427042L))).get(i24 % 5)).f19351a);
                                long jA2 = d9.a.a(fB, f32);
                                float f33 = 2 * f17;
                                f1.d.s(Canvas, jC, jA2, kb.a2.a(f33, f33), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                i23 = i24 + 1;
                                eVar2 = eVar3;
                                j18 = j18;
                                j17 = j17;
                            }
                            j10 = j18;
                            j11 = j17;
                            if (j20 < 160) {
                                f1.d.s(Canvas, d1.u.c((1 - (j20 / 160.0f)) * 0.6f, d1.u.f19345c), d9.a.a(f10 - (14 * f17), f23 - (18 * f17)), kb.a2.a(28 * f17, 26 * f17), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            }
                        } else {
                            f10 = f22;
                            f11 = f18;
                            j = jH;
                            j10 = j18;
                            j11 = j17;
                        }
                        long j21 = j10 + j11;
                        long jAbs = ((long) ((Math.abs(f10 - f19) / r14.j) * 1000)) + j21;
                        int i25 = (j > jAbs ? 1 : (j == jAbs ? 0 : -1));
                        if (i25 < 0) {
                            j12 = j20;
                            i4 = 0;
                        } else {
                            j12 = j20;
                            i4 = (int) ((j - jAbs) / ((long) 380));
                            int size = list3.size();
                            if (i4 > size) {
                                i4 = size;
                            }
                        }
                        float fM = i4 < list3.size() ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : l3.m((((j - jAbs) - ((long) (list3.size() * 380))) - ((long) 700)) / 600.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                        Iterator it2 = list3.iterator();
                        int i26 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i27 = i26 + 1;
                            if (i26 < 0) {
                                th.N();
                                throw null;
                            }
                            vf.g gVar2 = (vf.g) next;
                            long jA3 = d9.a.a((((Number) gVar2.f34445a).intValue() * f21) + f10, (((Number) gVar2.f34446b).intValue() * f21) + f20);
                            if (i26 < i4) {
                                float f34 = 1.0f - fM;
                                it = it2;
                                f1.d.s(Canvas, d1.h0.d(4278190080L), jA3, kb.a2.a(f21, f21), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                if (f34 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    f1.d.s(Canvas, d1.u.c(f34, d1.h0.d(4286414205L)), jA3, kb.a2.a(f21, f21), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                    float f35 = f21 / 4;
                                    for (vf.g gVar3 : th.F(new vf.g(0, 0), new vf.g(2, 1), new vf.g(1, 3), new vf.g(3, 2))) {
                                        f1.d.s(Canvas, d1.u.c(f34, d1.h0.d(4284111450L)), d9.a.a((((Number) gVar3.f34445a).intValue() * f35) + c1.c.d(jA3), (((Number) gVar3.f34446b).intValue() * f35) + c1.c.e(jA3)), kb.a2.a(f35, f35), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                    }
                                    f1.d.s(Canvas, d1.u.c(f34, d1.h0.d(4288716960L)), d9.a.a(c1.c.d(jA3) + f35, c1.c.e(jA3) + f35), kb.a2.a(f35, f35), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                                }
                            } else {
                                it = it2;
                                f1.d.s(Canvas, jf.p.f25048m, jA3, kb.a2.a(f21, f21), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            }
                            i26 = i27;
                            it2 = it;
                            jAbs = jAbs;
                            i25 = i25;
                        }
                        long j22 = jAbs;
                        int i28 = i25;
                        if (j20 > 1000 && i4 == 0) {
                            for (int i29 = 0; i29 < 5; i29++) {
                                f1.d.s(Canvas, d1.h0.d(4285426274L), d9.a.a(((i29 - 2) * 3 * f17) + f10, f20 - f17), kb.a2.a(f17, f17), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            }
                        }
                        if (j12 >= j11) {
                            float fM2 = ((z11 ? -3 : 2) * f21) + f10;
                            long size2 = j22 + ((long) (list3.size() * 380)) + ((long) 1300);
                            if (i28 < 0) {
                                fM2 = (l3.m((j - j21) / (j22 - j21), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * (fM2 - f19)) + f19;
                            } else if (j >= size2) {
                                fM2 += (j - size2) * ((long) (z11 ? -1 : 1)) * 0.04f * f17;
                            }
                            float f36 = fM2;
                            boolean z14 = i28 < 0 || j >= size2;
                            jf.p.c(r14, Canvas, (z14 && (j / ((long) 150)) % ((long) 2) == 0) ? arrayList3 : !z14 && i4 < list3.size() && ((j - j22) / ((long) 190)) % ((long) 2) == 0 ? arrayList2 : jf.p.f25054s, f36, r14.f25065d, jf.p.f25053r, false, 96);
                            if (f36 <= (-20) * f17 || f36 >= (20 * f17) + f11) {
                                t0Var.setValue(null);
                            }
                        }
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw new bb.m(false);
                    }
                    float fM3 = l3.m(qVar2.f25075c * f18, 30 * f17, f18 - (40 * f17));
                    float f37 = fM3 - f19;
                    long jAbs2 = (long) ((Math.abs(f37) / (34 * f17)) * 1000);
                    xf.b bVar = jf.p.f25061z;
                    int iA = bVar.a();
                    if (jH < jAbs2) {
                        f12 = f37;
                        arrayList = arrayList3;
                        i10 = 0;
                    } else {
                        f12 = f37;
                        arrayList = arrayList3;
                        i10 = (int) ((jH - jAbs2) / 200);
                        if (i10 > iA) {
                            i10 = iA;
                        }
                    }
                    long j23 = (((long) iA) * 200) + jAbs2;
                    long j24 = j23 + ((long) 6500);
                    int i30 = (jH > j24 ? 1 : (jH == j24 ? 0 : -1));
                    if (i30 < 0) {
                        i11 = i30;
                        j13 = j24;
                        i12 = 0;
                    } else {
                        i11 = i30;
                        j13 = j24;
                        i12 = (int) ((jH - j24) / ((long) 120));
                        if (i12 > iA) {
                            i12 = iA;
                        }
                    }
                    ListIterator listIterator = bVar.listIterator(0);
                    int i31 = 0;
                    ?? r15 = r14;
                    while (true) {
                        s1.q qVar3 = (s1.q) listIterator;
                        if (qVar3.hasNext()) {
                            Object next2 = qVar3.next();
                            int i32 = i31 + 1;
                            if (i31 < 0) {
                                th.N();
                                throw null;
                            }
                            vf.l lVar = (vf.l) next2;
                            int i33 = i12;
                            int iIntValue = ((Number) lVar.f34455a).intValue();
                            int iIntValue2 = ((Number) lVar.f34456b).intValue();
                            ?? r50 = r15;
                            long j25 = ((d1.u) lVar.f34457c).f19351a;
                            if (i31 < i10 && i31 < iA - i33) {
                                long jA4 = d9.a.a((iIntValue * 3 * f17) + (6 * f17) + fM3, f20 - (((iIntValue2 + 1) * 3) * f17));
                                float f38 = i18 * f17;
                                f1.d.s(Canvas, j25, jA4, kb.a2.a(f38, f38), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            }
                            i31 = i32;
                            i12 = i33;
                            r15 = r50;
                            i18 = 3;
                        } else {
                            ?? r51 = r15;
                            long j26 = j13 + ((long) (iA * 120)) + ((long) 300);
                            if (jH < jAbs2) {
                                f13 = ((jH / jAbs2) * f12) + f19;
                            } else {
                                if (jH < j26) {
                                    f14 = fM3;
                                } else {
                                    f13 = ((jH - j26) * ((long) (z11 ? -1 : 1)) * 0.04f * f17) + fM3;
                                }
                                if (jH >= jAbs2 || jH >= j26) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (j23 <= jH || i11 >= 0) {
                                    f15 = f17;
                                } else {
                                    f15 = f17;
                                    z8 = ((jH - j23) / ((long) 260)) % ((long) 4) == 0;
                                    if (z2) {
                                        j14 = j26;
                                        i13 = 2;
                                        if ((jH / ((long) 150)) % ((long) 2) == 0) {
                                            list = arrayList;
                                        }
                                        if (z8) {
                                            f16 = 3 * f15;
                                        } else {
                                            f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                        }
                                        float f39 = f20 - f16;
                                        j15 = j14;
                                        ?? r111 = jf.p.f25053r;
                                        if (jH >= j15 || !z11) {
                                            z10 = false;
                                        } else {
                                            z10 = true;
                                        }
                                        jf.p.c(r51, Canvas, list, f14, f39, r111, z10, 64);
                                        if (f14 > (-20) * f15 || f14 >= (20 * f15) + f18) {
                                        }
                                    } else {
                                        j14 = j26;
                                        i13 = 2;
                                    }
                                    if (z2 && i10 < iA && (jH / ((long) 190)) % ((long) i13) == 0) {
                                        list = arrayList2;
                                    } else {
                                        list = jf.p.f25054s;
                                    }
                                    if (z8) {
                                        f16 = 3 * f15;
                                    } else {
                                        f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    }
                                    float f310 = f20 - f16;
                                    j15 = j14;
                                    ?? r112 = jf.p.f25053r;
                                    if (jH >= j15) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    jf.p.c(r51, Canvas, list, f14, f310, r112, z10, 64);
                                    if (f14 > (-20) * f15) {
                                    }
                                }
                                if (z2) {
                                    j14 = j26;
                                    i13 = 2;
                                    if ((jH / ((long) 150)) % ((long) 2) == 0) {
                                        list = arrayList;
                                    }
                                    if (z8) {
                                        f16 = 3 * f15;
                                    } else {
                                        f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    }
                                    float f311 = f20 - f16;
                                    j15 = j14;
                                    ?? r113 = jf.p.f25053r;
                                    if (jH >= j15) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    jf.p.c(r51, Canvas, list, f14, f311, r113, z10, 64);
                                    if (f14 > (-20) * f15) {
                                    }
                                } else {
                                    j14 = j26;
                                    i13 = 2;
                                }
                                if (z2) {
                                    list = jf.p.f25054s;
                                } else {
                                    list = jf.p.f25054s;
                                }
                                if (z8) {
                                    f16 = 3 * f15;
                                } else {
                                    f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                }
                                float f312 = f20 - f16;
                                j15 = j14;
                                ?? r114 = jf.p.f25053r;
                                if (jH >= j15) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                jf.p.c(r51, Canvas, list, f14, f312, r114, z10, 64);
                                if (f14 > (-20) * f15) {
                                }
                            }
                            f14 = f13;
                            if (jH >= jAbs2) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (j23 <= jH) {
                                f15 = f17;
                            } else {
                                f15 = f17;
                            }
                            if (z2) {
                                j14 = j26;
                                i13 = 2;
                                if ((jH / ((long) 150)) % ((long) 2) == 0) {
                                    list = arrayList;
                                }
                                if (z8) {
                                    f16 = 3 * f15;
                                } else {
                                    f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                }
                                float f313 = f20 - f16;
                                j15 = j14;
                                ?? r115 = jf.p.f25053r;
                                if (jH >= j15) {
                                    z10 = false;
                                } else {
                                    z10 = false;
                                }
                                jf.p.c(r51, Canvas, list, f14, f313, r115, z10, 64);
                                if (f14 > (-20) * f15) {
                                }
                            } else {
                                j14 = j26;
                                i13 = 2;
                            }
                            if (z2) {
                                list = jf.p.f25054s;
                            } else {
                                list = jf.p.f25054s;
                            }
                            if (z8) {
                                f16 = 3 * f15;
                            } else {
                                f16 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            }
                            float f314 = f20 - f16;
                            j15 = j14;
                            ?? r116 = jf.p.f25053r;
                            if (jH >= j15) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            jf.p.c(r51, Canvas, list, f14, f314, r116, z10, 64);
                            if (f14 > (-20) * f15) {
                            }
                        }
                    }
                    t0Var.setValue(null);
                }
                return vf.r.f34459a;
            case 3:
                l0.t0 t0Var2 = (l0.t0) this.f4611d;
                gf.i iVar = (gf.i) this.f4612e;
                l0.t0 t0Var3 = (l0.t0) this.f4609b;
                l0.t0 t0Var4 = (l0.t0) this.f4610c;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                List list5 = (List) t0Var2.getValue();
                LazyColumn.b(list5.size(), new af.x1(i15, new kf.e0(i14), list5), new af.a2(i16, list5), new t0.a(-632812321, new bf.d3(list5, (Object) iVar, t0Var3, t0Var4, 1), true));
                break;
            case 4:
                String str4 = (String) this.f4610c;
                l0.t0 t0Var5 = (l0.t0) this.f4611d;
                l0.t0 t0Var6 = (l0.t0) this.f4612e;
                l0.t0 t0Var7 = (l0.t0) this.f4609b;
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                t0Var6.setValue(xe.f.f35949a.g(it3, str4, ((Boolean) t0Var5.getValue()).booleanValue()));
                t0Var7.setValue(Boolean.TRUE);
                break;
            case 5:
                zg.d dVar = (zg.d) this.f4611d;
                Context context = (Context) this.f4612e;
                xe.g gVar4 = (xe.g) this.f4609b;
                l0.t0 t0Var8 = (l0.t0) this.f4610c;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    ug.e0.D(dVar, null, null, new gf.h2(context, gVar4, uri, t0Var8, (ag.c) null), 3);
                }
                return vf.r.f34459a;
            case 6:
                Context context2 = (Context) this.f4611d;
                gf.z zVar = (gf.z) this.f4612e;
                l0.t0 t0Var9 = (l0.t0) this.f4609b;
                l0.t0 t0Var10 = (l0.t0) this.f4610c;
                String kind = (String) obj;
                kotlin.jvm.internal.m.f(kind, "kind");
                t0Var9.setValue(Boolean.FALSE);
                kotlin.jvm.internal.m.f(context2, "context");
                if (!context2.getSharedPreferences("onboarding", 0).getBoolean("done", false)) {
                    if (lf.m7.a(true).contains(kind)) {
                        Locale locale = Locale.ROOT;
                        strConcat = "onboarding_kind_".concat(x8.b.c(locale, "ROOT", kind, locale, "toLowerCase(...)"));
                    } else {
                        strConcat = null;
                    }
                    if (strConcat != null) {
                        a8.g gVar5 = ff.f.f21752a;
                        ff.f.h(strConcat);
                    }
                }
                if (kind.equals("RESTORE")) {
                    t0Var10.setValue(Boolean.TRUE);
                } else {
                    Set set2 = lf.m7.f27213a;
                    lf.m7.f27215c = kind;
                    ug.e0.D(androidx.lifecycle.t0.j(zVar), null, null, new af.t3(zVar, cVar, 13), 3);
                }
                return vf.r.f34459a;
            case 7:
                gf.z zVar2 = (gf.z) this.f4611d;
                l0.t0 t0Var11 = (l0.t0) this.f4612e;
                l0.t0 t0Var12 = (l0.t0) this.f4609b;
                l0.t0 t0Var13 = (l0.t0) this.f4610c;
                xe.g updated = (xe.g) obj;
                kotlin.jvm.internal.m.f(updated, "updated");
                t0Var11.setValue(Boolean.TRUE);
                t0Var12.setValue(null);
                ug.e0.D(androidx.lifecycle.t0.j(zVar2), null, null, new gf.v0(zVar2, updated, new bf.t2(t0Var11, t0Var13, 3), new hf.d(t0Var11, t0Var12, i17), null), 3);
                break;
            case 8:
                l0.t0 t0Var14 = (l0.t0) this.f4611d;
                l0.t0 t0Var15 = (l0.t0) this.f4612e;
                l0.t0 t0Var16 = (l0.t0) this.f4609b;
                l0.t0 t0Var17 = (l0.t0) this.f4610c;
                y.f LazyColumn2 = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn2, "$this$LazyColumn");
                if (((List) t0Var14.getValue()).isEmpty()) {
                    y.f.a(LazyColumn2, null, lf.x.f27730r, 3);
                }
                List list6 = (List) t0Var14.getValue();
                LazyColumn2.b(list6.size(), new lf.p3(i17, new lf.e4(12), list6), new af.a2(i15, list6), new t0.a(-632812321, new bf.d3(list6, t0Var15, t0Var16, t0Var17), true));
                break;
            case 9:
                l0.t0 t0Var18 = (l0.t0) this.f4611d;
                l0.t0 t0Var19 = (l0.t0) this.f4612e;
                l0.t0 t0Var20 = (l0.t0) this.f4609b;
                l0.x0 x0Var = (l0.x0) this.f4610c;
                String str5 = (String) obj;
                t0Var18.setValue(str5);
                t0Var19.setValue(null);
                t0Var20.setValue(null);
                if (str5 == null) {
                    x0Var.i(x0Var.h() + 1);
                }
                return vf.r.f34459a;
            default:
                CancellationSignal cancellationSignal = (CancellationSignal) this.f4611d;
                r3.a aVar = (r3.a) this.f4612e;
                Context context3 = aVar.f31267e;
                Executor executor = (Executor) this.f4609b;
                i3.f fVar = (i3.f) this.f4610c;
                h9.m mVar = (h9.m) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!n3.h.a(cancellationSignal)) {
                    Intent intent = new Intent(context3, (Class<?>) HiddenActivity.class);
                    o3.b.a(aVar.f31271i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", mVar.f23245a);
                    try {
                        context3.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!n3.h.a(cancellationSignal)) {
                            executor.execute(new n3.b(fVar, 8));
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ pf(String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f4608a = 4;
        this.f4610c = str;
        this.f4611d = t0Var;
        this.f4612e = t0Var2;
        this.f4609b = t0Var3;
    }
}
