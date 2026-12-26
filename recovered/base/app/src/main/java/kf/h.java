package kf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import gf.h1;
import j0.a7;
import j0.c7;
import j0.d7;
import l0.e1;
import l0.h2;
import l0.r1;
import q1.v0;
import qf.w5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f25965b;

    public /* synthetic */ h(h2 h2Var, int i4) {
        this.f25964a = i4;
        this.f25965b = h2Var;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0242  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        String str;
        Object objI5;
        Object objI6;
        switch (this.f25964a) {
            case 0:
                h2 h2Var = this.f25965b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    String str2 = (String) h2Var.getValue();
                    if (sg.k.s0(str2)) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.pay_failed);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            String str3 = (String) (objI instanceof vf.h ? null : objI);
                            if (str3 == null) {
                                str2 = "Purchase could not be completed. Try again.";
                            } else {
                                str2 = str3;
                            }
                        } else {
                            str2 = "Purchase could not be completed. Try again.";
                        }
                    }
                    a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                }
                break;
            case 1:
                h2 h2Var2 = this.f25965b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    Object obj3 = w5.f31101a;
                    String raw = (String) h2Var2.getValue();
                    kotlin.jvm.internal.m.f(raw, "raw");
                    Integer num = (Integer) w5.f31102b.get(raw);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(iIntValue);
                            } catch (Throwable th3) {
                                objI3 = n5.i(th3);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            String str4 = (String) objI3;
                            if (str4 != null) {
                                raw = str4;
                            }
                        }
                    }
                    if (sg.k.s0(raw)) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI2 = context3.getString(R.string.t_109dad32b1);
                            } catch (Throwable th4) {
                                objI2 = n5.i(th4);
                            }
                            String str5 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str5 == null) {
                                raw = "McHost could not load a rewarded ad right now. Please try again in a moment.";
                            } else {
                                raw = str5;
                            }
                        } else {
                            raw = "McHost could not load a rewarded ad right now. Please try again in a moment.";
                        }
                    }
                    a7.b(raw, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                }
                break;
            case 2:
                h2 h2Var3 = this.f25965b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    String str6 = (String) h2Var3.getValue();
                    if (sg.k.s0(str6)) {
                        Context context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI4 = context4.getString(R.string.t_dd98475cf4);
                            } catch (Throwable th5) {
                                objI4 = n5.i(th5);
                            }
                            String str7 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str7 == null) {
                                str6 = "Google sign-in could not finish. Try again, or update the Firebase SHA fingerprints for the Google Play build.";
                            } else {
                                str6 = str7;
                            }
                        } else {
                            str6 = "Google sign-in could not finish. Try again, or update the Firebase SHA fingerprints for the Google Play build.";
                        }
                    }
                    a7.b(str6, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                }
                break;
            default:
                h2 h2Var4 = this.f25965b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(4);
                    oVar4.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar4);
                    oVar4.W(-1323940314);
                    int i4 = oVar4.P;
                    e1 e1VarO = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarJ);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar4);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar4, i4, hVar);
                    }
                    l.c.s(0, aVarH, new r1(oVar4), oVar4, 2058660585);
                    String str8 = ((h1) h2Var4.getValue()).f22448c;
                    if (str8 == null) {
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.home_no_wifi);
                            } catch (Throwable th6) {
                                objI6 = n5.i(th6);
                            }
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str8 = (String) objI6;
                            if (str8 == null) {
                                str8 = "Connect the phone to Wi-Fi.";
                            }
                        } else {
                            str8 = "Connect the phone to Wi-Fi.";
                        }
                    }
                    long j = of.k.f28729f;
                    a2.b0 b0Var = ((c7) oVar4.l(d7.f24060a)).f24014h;
                    f2.s sVar = f2.s.D;
                    a7.b(str8, null, j, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar4, 196992, 0, 65498);
                    StringBuilder sb2 = new StringBuilder();
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI5 = context6.getString(R.string.web_code);
                        } catch (Throwable th7) {
                            objI5 = n5.i(th7);
                        }
                        str = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str == null) {
                            str = "Code";
                        }
                    } else {
                        str = "Code";
                    }
                    sb2.append(str);
                    sb2.append(": ");
                    sb2.append(((h1) h2Var4.getValue()).f22447b);
                    a7.b(sb2.toString(), null, d1.u.f19345c, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24014h, oVar4, 196992, 0, 65498);
                    l.c.w(oVar4, false, true, false, false);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
