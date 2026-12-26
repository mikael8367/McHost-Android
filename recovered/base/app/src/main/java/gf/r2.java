package gf;

import com.unity3d.services.UnityAdsConstants;
import lf.x3;
import lf.x6;
import qf.u5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22739b;

    public /* synthetic */ r2(l2 l2Var, int i4) {
        this.f22738a = i4;
        this.f22739b = l2Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        u5 u5Var;
        int length;
        boolean z2;
        switch (this.f22738a) {
            case 0:
                String email = (String) obj;
                String password = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                kotlin.jvm.internal.m.f(email, "email");
                kotlin.jvm.internal.m.f(password, "password");
                l2 l2Var = this.f22739b;
                l2Var.getClass();
                String email2 = sg.k.V0(email).toString();
                kotlin.jvm.internal.m.f(email2, "email");
                int length2 = email2.length();
                if (6 > length2 || length2 >= 255 || !x8.b.f("^[^@\\s]+@[^@\\s]+\\.[^@\\s]{2,}$", "compile(...)", email2)) {
                    u5Var = u5.f31044b;
                } else if (!zBooleanValue || (8 <= (length = password.length()) && length < 129)) {
                    u5Var = password.length() == 0 ? u5.f31043a : null;
                } else {
                    u5Var = u5.f31045c;
                }
                if (u5Var != null) {
                    xg.h1 h1Var = l2Var.G0;
                    sg.k.V0(email).toString();
                    String strI0 = l2.i0(u5Var);
                    h1Var.getClass();
                    h1Var.k(null, strI0);
                } else {
                    l2Var.S(zBooleanValue ? "e-mail (new account)" : "e-mail", new b2(zBooleanValue, l2Var, email, password, null));
                }
                break;
            default:
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(1849434622);
                    Object objM = oVar.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (objM == o0Var) {
                        objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                        oVar.i0(objM);
                    }
                    l0.t0 t0Var = (l0.t0) objM;
                    Object objH = com.google.android.recaptcha.internal.a.h(5004770, oVar, false);
                    if (objH == o0Var) {
                        objH = new x3(t0Var, 20);
                        oVar.i0(objH);
                    }
                    oVar.s(false);
                    of.f0.j((kg.a) objH, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 52, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, of.h0.a(14), null, null, null, null, lf.q.f27418v1, oVar, 805306422, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        Object objC = t.f.c(-1547407168, 5004770, oVar);
                        if (objC == o0Var) {
                            objC = new x3(t0Var, 21);
                            oVar.i0(objC);
                        }
                        z2 = false;
                        oVar.s(false);
                        x6.r(this.f22739b, (kg.a) objC, oVar, 48);
                    } else {
                        z2 = false;
                        oVar.W(-724931978);
                    }
                    oVar.s(z2);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
