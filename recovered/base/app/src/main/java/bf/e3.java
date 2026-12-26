package bf;

import android.content.Context;
import android.graphics.Typeface;
import cf.n5;
import cf.zd;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e3 extends kotlin.jvm.internal.n implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2426b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e3(Object obj, int i4) {
        super(4);
        this.f2425a = i4;
        this.f2426b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c2  */
    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        Object objI;
        switch (this.f2425a) {
            case 0:
                y.c cVar = (y.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                l0.o oVar = (l0.o) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i4 = (iIntValue2 & 14) == 0 ? (oVar.g(cVar) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 112) == 0) {
                    i4 |= oVar.e(iIntValue) ? 32 : 16;
                }
                if ((i4 & 731) == 146 && oVar.E()) {
                    oVar.Q();
                } else {
                    String str2 = (String) ((sg.f) this.f2426b).get(iIntValue);
                    oVar.W(-348947451);
                    a7.b(str2, null, of.k.F, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    oVar.s(false);
                }
                return vf.r.f34459a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q1.r rVar = (q1.r) obj2;
                long jA = ((c1.c) obj3).f2940a;
                f0.t tVar = (f0.t) obj4;
                f0.w0 w0Var = (f0.w0) this.f2426b;
                long jL = rVar.l();
                float fD = (int) (jL >> 32);
                float fE = (int) (jL & 4294967295L);
                float fD2 = c1.c.d(jA);
                if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > fD2 || fD2 > fD) {
                    if (c1.c.d(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fD = 0.0f;
                    } else if (c1.c.d(jA) <= fD) {
                        fD = c1.c.d(jA);
                    }
                    if (c1.c.e(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fE = 0.0f;
                    } else if (c1.c.e(jA) <= fE) {
                        fE = c1.c.e(jA);
                    }
                    jA = d9.a.a(fD, fE);
                } else {
                    float fE2 = c1.c.e(jA);
                    if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > fE2 || fE2 > fE) {
                        if (c1.c.d(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            fD = 0.0f;
                        } else if (c1.c.d(jA) <= fD) {
                            fD = c1.c.d(jA);
                        }
                        if (c1.c.e(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            fE = 0.0f;
                        } else if (c1.c.e(jA) <= fE) {
                            fE = c1.c.e(jA);
                        }
                        jA = d9.a.a(fD, fE);
                    }
                }
                long jA2 = f0.w0.a(w0Var, rVar, jA);
                if (d9.a.o(jA2)) {
                    w0Var.j(zBooleanValue);
                    w0Var.f21483r = null;
                    w0Var.m(jA2, c1.c.f2938d, false, tVar);
                    w0Var.f21474h.a();
                    w0Var.k(false);
                }
                return vf.r.f34459a;
            case 2:
                int i10 = ((f2.o) obj3).f21558a;
                int i11 = ((f2.p) obj4).f21559a;
                i2.c cVar2 = (i2.c) this.f2426b;
                f2.e0 e0VarB = ((f2.j) cVar2.f23606e).b((f2.i) obj, (f2.s) obj2, i10, i11);
                if (e0VarB instanceof f2.d0) {
                    Object obj5 = ((f2.d0) e0VarB).f21538a;
                    kotlin.jvm.internal.m.d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj5;
                }
                x0 x0Var = new x0(e0VarB, cVar2.F);
                cVar2.F = x0Var;
                Object obj6 = x0Var.f2797d;
                kotlin.jvm.internal.m.d(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj6;
            case 3:
                y.c cVar3 = (y.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                l0.o oVar2 = (l0.o) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i12 = (iIntValue4 & 14) == 0 ? (oVar2.g(cVar3) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 112) == 0) {
                    i12 |= oVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i12 & 731) != 146 || !oVar2.E()) {
                    zd zdVar = (zd) ((ArrayList) this.f2426b).get(iIntValue3);
                    oVar2.W(-1706523811);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(zdVar.f5434c);
                    sb2.append(": ");
                    String str3 = zdVar.f5432a;
                    if (str3 == null && (str3 = zdVar.f5433b) == null) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.pl_external_dep);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "external dependency";
                            }
                        } else {
                            str = "external dependency";
                        }
                        str3 = str;
                    }
                    sb2.append(str3);
                    a7.b(sb2.toString(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    oVar2.s(false);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            default:
                y.c cVar4 = (y.c) obj;
                ((Number) obj2).intValue();
                l0.o oVar3 = (l0.o) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                if ((iIntValue5 & 14) == 0) {
                    iIntValue5 |= oVar3.g(cVar4) ? 4 : 2;
                }
                if ((iIntValue5 & 651) == 130 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    ((kg.f) this.f2426b).invoke(cVar4, oVar3, Integer.valueOf(iIntValue5 & 14));
                }
                return vf.r.f34459a;
        }
    }
}
