package af;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.g f771b;

    public /* synthetic */ q0(xe.g gVar, int i4) {
        this.f770a = i4;
        this.f771b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0122  */
    /* JADX WARN: Code duplicated, block: B:87:0x0173  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        String str2;
        Object objI2;
        switch (this.f770a) {
            case 0:
                xe.g gVar = this.f771b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= oVar.g(TextButton) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (gVar == null || (str = gVar.f35955b) == null) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_ff552c733f);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Live Map";
                            }
                        } else {
                            str = "Live Map";
                        }
                    }
                    a7.b(str, TextButton.b(1.0f, false), d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 1, 0, null, oVar, 196992, 3072, 122840);
                    h1.f fVarH = v6.a.h();
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_d50c961acd);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Choose map server";
                        }
                    } else {
                        str2 = "Choose map server";
                    }
                    of.f0.g(fVarH, str2, null, of.k.f28729f, oVar, 3072, 4);
                }
                break;
            case 1:
                xe.g gVar2 = this.f771b;
                x.t ExtrasPanel = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ExtrasPanel, "$this$ExtrasPanel");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    lf.x.D(gVar2, oVar2, 0);
                }
                break;
            case 2:
                xe.g gVar3 = this.f771b;
                x.t ExtrasPanel2 = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ExtrasPanel2, "$this$ExtrasPanel");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    lf.x.u0(gVar3, oVar3, 0);
                }
                break;
            case 3:
                xe.g gVar4 = this.f771b;
                x.t ExtrasPanel3 = (x.t) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ExtrasPanel3, "$this$ExtrasPanel");
                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    lf.x.D0(gVar4, oVar4, 0);
                }
                break;
            default:
                xe.g gVar5 = this.f771b;
                x.t SlotBox = (x.t) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SlotBox, "$this$SlotBox");
                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    x6.A(gVar5.f35954a, oVar5, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
