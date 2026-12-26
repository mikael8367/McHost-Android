package ef;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import java.util.List;
import lf.q6;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21003f;

    public /* synthetic */ j0(int i4, Object obj, Object obj2, Object obj3, Object obj4, boolean z2) {
        this.f20998a = i4;
        this.f21000c = obj;
        this.f20999b = z2;
        this.f21001d = obj2;
        this.f21002e = obj3;
        this.f21003f = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:47:0x015f  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        boolean z2;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f20998a) {
            case 0:
                o3 o3Var = (o3) this.f21000c;
                boolean z8 = this.f20999b;
                kg.a aVar = (kg.a) this.f21001d;
                q1 q1Var = (q1) this.f21002e;
                kg.c cVar = (kg.c) this.f21003f;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    p1.t(o3Var, z8, aVar, q1Var.f21092e, q1Var.f21089b, cVar, oVar, 0, 0);
                }
                break;
            default:
                String str3 = (String) this.f21000c;
                boolean z10 = this.f20999b;
                List list = (List) this.f21001d;
                l0.x0 x0Var = (l0.x0) this.f21002e;
                l0.t0 t0Var = (l0.t0) this.f21003f;
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_91a5327cbb);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Game version";
                        }
                    } else {
                        str = "Game version";
                    }
                    h1.f fVarB = f9.f.f21689e;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(11.99f, 18.54f);
                        gVar.i(-7.37f, -5.73f);
                        gVar.h(3.0f, 14.07f);
                        gVar.i(9.0f, 7.0f);
                        gVar.i(9.0f, -7.0f);
                        gVar.i(-1.63f, -1.27f);
                        gVar.i(-7.38f, 5.74f);
                        gVar.c();
                        gVar.j(12.0f, 16.0f);
                        gVar.i(7.36f, -5.73f);
                        gVar.h(21.0f, 9.0f);
                        gVar.i(-9.0f, -7.0f);
                        gVar.i(-9.0f, 7.0f);
                        gVar.i(1.63f, 1.27f);
                        gVar.h(12.0f, 16.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        f9.f.f21689e = fVarB;
                    }
                    boolean z11 = !z10;
                    oVar2.W(-1633490746);
                    boolean zI = oVar2.i(list) | oVar2.g(x0Var);
                    Object objM = oVar2.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new lf.p1(list, x0Var, 6);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    q6.e(str, str3, fVarB, z11, (kg.a) objM, oVar2, 0);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar2.W(1613539615);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_638c6ef9d1);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str2 = (String) (objI instanceof vf.h ? null : objI);
                            if (str2 == null) {
                                str2 = "Server setup downloads require confirmation.";
                            }
                        } else {
                            str2 = "Server setup downloads require confirmation.";
                        }
                        String str4 = str2;
                        z2 = false;
                        a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                    } else {
                        z2 = false;
                        oVar2.W(-1519756477);
                    }
                    oVar2.s(z2);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
