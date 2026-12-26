package ef;

import af.x2;
import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.x6;
import qf.q2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f21033c;

    public /* synthetic */ m0(int i4, kg.a aVar, boolean z2) {
        this.f21031a = i4;
        this.f21032b = z2;
        this.f21033c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String strC;
        Object objI;
        String str;
        String str2;
        Object objI2;
        Object objI3;
        switch (this.f21031a) {
            case 0:
                boolean z2 = this.f21032b;
                kg.a aVar = this.f21033c;
                x.t StatusCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (z2) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.c109k_pending_body_premium);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            strC = (String) objI;
                            if (strC == null) {
                                strC = "Google Play is still confirming it. This can take from a few minutes to a few days. Your current Premium stays as it is. The subscription starts by itself as soon as the payment goes through, so you don't need to buy again.";
                            }
                        } else {
                            strC = "Google Play is still confirming it. This can take from a few minutes to a few days. Your current Premium stays as it is. The subscription starts by itself as soon as the payment goes through, so you don't need to buy again.";
                        }
                    } else {
                        strC = q2.c();
                    }
                    a7.b(strC, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    p1.c(aVar, of.k.f28737o, oVar, 48);
                }
                break;
            default:
                boolean z8 = this.f21032b;
                kg.a aVar2 = this.f21033c;
                x.t WizardEngineCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(WizardEngineCard, "$this$WizardEngineCard");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.uh_restore_title);
                        } catch (Throwable th3) {
                            objI3 = n5.i(th3);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str = (String) objI3;
                        if (str == null) {
                            str = "Restore from a backup";
                        }
                    } else {
                        str = "Restore from a backup";
                    }
                    String str3 = str;
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI2 = context3.getString(R.string.uh_restore_desc);
                        } catch (Throwable th4) {
                            objI2 = n5.i(th4);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "A new Paper server from a world backup McHost saved on this phone.";
                        }
                    } else {
                        str2 = "A new Paper server from a world backup McHost saved on this phone.";
                    }
                    x6.x(str3, str2, x2.j(), false, z8, true, true, null, "software_restore", null, null, aVar2, oVar2, 102435840, 0, 1664);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
