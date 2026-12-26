package p3;

import ag.f;
import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import bf.b1;
import cf.ad;
import cf.be;
import cf.g1;
import cf.h3;
import cf.l3;
import cf.n5;
import cf.sc;
import cf.t5;
import cf.zc;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import java.util.Iterator;
import java.util.List;
import kb.a2;
import kg.e;
import kotlin.jvm.internal.m;
import l0.o;
import l0.p;
import n3.h;
import of.f0;
import of.k;
import qf.a1;
import ue.u;
import vf.r;
import x0.l;
import zg.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29621a;

    public /* synthetic */ b(int i4) {
        this.f29621a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x023a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0298  */
    /* JADX WARN: Code duplicated, block: B:192:0x0334  */
    /* JADX WARN: Code duplicated, block: B:216:0x0395  */
    /* JADX WARN: Code duplicated, block: B:249:0x0409  */
    /* JADX WARN: Code duplicated, block: B:273:0x0467  */
    /* JADX WARN: Code duplicated, block: B:297:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:321:0x0523  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object objI;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        String str5;
        Object objI5;
        String str6;
        Object objI6;
        String str7;
        Object objI7;
        String str8;
        Object objI8;
        Object objInvoke;
        String str9;
        String message;
        String strConcat;
        String str10;
        String strConcat2;
        String strConcat3;
        switch (this.f29621a) {
            case 0:
                kg.a f10 = (kg.a) obj2;
                m.f(f10, "f");
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!h.a((CancellationSignal) obj)) {
                    f10.invoke();
                }
                return r.f34459a;
            case 1:
                o oVar = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                }
                return r.f34459a;
            case 2:
                ((Integer) obj2).getClass();
                a1.c(p.X(1), (o) obj);
                return r.f34459a;
            case 3:
                ((Integer) obj2).getClass();
                a1.a(p.X(1), (o) obj);
                return r.f34459a;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 5:
                return ((ag.h) obj).plus((f) obj2);
            case 6:
                return ((ag.h) obj).plus((f) obj2);
            case 7:
                return Boolean.valueOf(m.a(obj, obj2));
            case 8:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 9:
                o oVar2 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar2.E()) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_b29b7df126);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Delete report?";
                        }
                    } else {
                        str = "Delete report?";
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    break;
                } else {
                    oVar2.Q();
                }
                return r.f34459a;
            case 10:
                o oVar3 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar3.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_057a508fe9);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str2 = (String) objI2;
                        if (str2 == null) {
                            str2 = "An uploaded report will also be removed from McHost when your device reconnects.";
                        }
                    } else {
                        str2 = "An uploaded report will also be removed from McHost when your device reconnects.";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                    break;
                } else {
                    oVar3.Q();
                }
                return r.f34459a;
            case 11:
                o oVar4 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar4.E()) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.t_fc04ffbf70);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str3 = (String) objI3;
                        if (str3 == null) {
                            str3 = "Delete your reports?";
                        }
                    } else {
                        str3 = "Delete your reports?";
                    }
                    a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 0, 0, 131070);
                    break;
                } else {
                    oVar4.Q();
                }
                return r.f34459a;
            case 12:
                o oVar5 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar5.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_09111f3dcc);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        str4 = (String) objI4;
                        if (str4 == null) {
                            str4 = "Remove your local and uploaded server reports. Automatic reporting will turn off. Stay signed in until deletion completes.";
                        }
                    } else {
                        str4 = "Remove your local and uploaded server reports. Automatic reporting will turn off. Stay signed in until deletion completes.";
                    }
                    a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar5, 0, 0, 131070);
                    break;
                } else {
                    oVar5.Q();
                }
                return r.f34459a;
            case 13:
                o oVar6 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    f0.g(g1.g(), null, null, k.f28729f, oVar6, 3120, 4);
                }
                return r.f34459a;
            case 14:
                o oVar7 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar7.E()) {
                    h1.f fVarZ = l3.z();
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.t_b52b36b726);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        if (objI5 instanceof vf.h) {
                            objI5 = null;
                        }
                        str5 = (String) objI5;
                        if (str5 == null) {
                            str5 = "Back";
                        }
                    } else {
                        str5 = "Back";
                    }
                    f0.g(fVarZ, str5, null, 0L, oVar7, 0, 12);
                    break;
                } else {
                    oVar7.Q();
                }
                return r.f34459a;
            case 15:
                o oVar8 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar8.E()) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.t_44367141d2);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        if (objI6 instanceof vf.h) {
                            objI6 = null;
                        }
                        str6 = (String) objI6;
                        if (str6 == null) {
                            str6 = "Help us investigate with a technical report. You can review it before sending.";
                        }
                    } else {
                        str6 = "Help us investigate with a technical report. You can review it before sending.";
                    }
                    a7.b(str6, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                    break;
                } else {
                    oVar8.Q();
                }
                return r.f34459a;
            case 16:
                o oVar9 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    f0.g(t5.i(), null, null, k.f28729f, oVar9, 3120, 4);
                }
                return r.f34459a;
            case 17:
                o oVar10 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar10.E()) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.diag_consent_v3);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        if (objI7 instanceof vf.h) {
                            objI7 = null;
                        }
                        str7 = (String) objI7;
                        if (str7 == null) {
                            str7 = "Send successful startup observations and errors, component versions and device details to McHost to improve compatibility. Error reports include the last lines of the server console with technical errors only; player names, chat, addresses and file paths are removed first. Reports are linked to your account and kept for 30 days, console lines for 7 days. You can turn this off any time.";
                        }
                    } else {
                        str7 = "Send successful startup observations and errors, component versions and device details to McHost to improve compatibility. Error reports include the last lines of the server console with technical errors only; player names, chat, addresses and file paths are removed first. Reports are linked to your account and kept for 30 days, console lines for 7 days. You can turn this off any time.";
                    }
                    a7.b(str7, a2.o(androidx.compose.foundation.layout.c.i(l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 360, 1), a2.l(oVar10)), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131068);
                    break;
                } else {
                    oVar10.Q();
                }
                return r.f34459a;
            case 18:
                o oVar11 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar11.E()) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.t_33f1320f51);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        if (objI8 instanceof vf.h) {
                            objI8 = null;
                        }
                        str8 = (String) objI8;
                        if (str8 == null) {
                            str8 = "Server diagnostics";
                        }
                    } else {
                        str8 = "Server diagnostics";
                    }
                    a7.b(str8, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 0, 0, 131070);
                    break;
                } else {
                    oVar11.Q();
                }
                return r.f34459a;
            case 19:
                o oVar12 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    f0.g(t5.i(), null, null, k.f28729f, oVar12, 3120, 4);
                }
                return r.f34459a;
            case 20:
                int iIntValue = ((Integer) obj).intValue();
                Throwable e10 = (Throwable) obj2;
                m.f(e10, "e");
                StringBuilder sb2 = new StringBuilder();
                String str11 = "";
                sb2.append(iIntValue == 0 ? "" : "Caused by: ");
                boolean z2 = e10 instanceof sc;
                if (z2) {
                    str9 = "mchost.PackFailureException";
                } else if (e10 instanceof ad) {
                    str9 = "mchost.PaperFailureException";
                } else if (e10 instanceof h3) {
                    str9 = "mchost.CurseForgeUnavailableException";
                } else if (e10 instanceof be) {
                    str9 = "mchost.PluginFailureException";
                } else if (e10 instanceof b1) {
                    str9 = "mchost.RemoteFailureException";
                } else {
                    rg.r rVarG = rg.l.G(rg.l.E(new u(13), e10.getClass()), new u(14));
                    Iterator it = rVarG.f31631a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            objInvoke = rVarG.f31632b.invoke(it.next());
                            String str12 = (String) objInvoke;
                            List list = ze.m.f37381o;
                            m.c(str12);
                            if (list == null || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (sg.r.Y(str12, (String) it2.next(), false)) {
                                        if (x8.b.f(".*(Exception|Error|Throwable)$", "compile(...)", str12)) {
                                        }
                                    }
                                }
                            }
                        } else {
                            objInvoke = null;
                        }
                    }
                    str9 = (String) objInvoke;
                    if (str9 == null) {
                        str9 = "java.lang.Throwable";
                    }
                }
                sb2.append(str9);
                if (z2) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(((sc) e10).f4845a);
                    String message2 = e10.getMessage();
                    if (message2 == null || (strConcat3 = ": ".concat(message2)) == null) {
                        strConcat3 = "";
                    }
                    sb3.append(strConcat3);
                    message = sb3.toString();
                } else if (e10 instanceof ad) {
                    StringBuilder sb4 = new StringBuilder();
                    zc zcVar = ((ad) e10).f3230a;
                    sb4.append(zcVar.name());
                    sb4.append(": ");
                    sb4.append(zcVar.f5431b);
                    message = sb4.toString();
                } else if (e10 instanceof h3) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(((h3) e10).f3845a);
                    String message3 = e10.getMessage();
                    if (message3 == null || (strConcat = ": ".concat(message3)) == null) {
                        strConcat = "";
                    }
                    sb5.append(strConcat);
                    message = sb5.toString();
                } else {
                    message = e10.getMessage();
                }
                if (message != null && (str10 = (String) rg.l.D(sg.k.w0(message))) != null) {
                    String str13 = sg.k.s0(str10) ? null : str10;
                    if (str13 != null && (strConcat2 = ": ".concat(str13)) != null) {
                        str11 = strConcat2;
                    }
                }
                sb2.append(str11);
                return sb2.toString();
            case 21:
                ((Integer) obj2).getClass();
                ze.c.f(p.X(1), (o) obj);
                return r.f34459a;
            case 22:
                ((Integer) obj2).getClass();
                ze.c.e(p.X(1), (o) obj);
                return r.f34459a;
            case 23:
                f fVar = (f) obj2;
                if (!(fVar instanceof zg.u)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue2 = num != null ? num.intValue() : 1;
                return iIntValue2 == 0 ? fVar : Integer.valueOf(iIntValue2 + 1);
            case 24:
                zg.u uVar = (zg.u) obj;
                f fVar2 = (f) obj2;
                if (uVar != null) {
                    return uVar;
                }
                if (fVar2 instanceof zg.u) {
                    return (zg.u) fVar2;
                }
                return null;
            default:
                x xVar = (x) obj;
                f fVar3 = (f) obj2;
                if (fVar3 instanceof zg.u) {
                    zg.u uVar2 = (zg.u) fVar3;
                    Object objB = uVar2.b(xVar.f37560a);
                    Object[] objArr = xVar.f37561b;
                    int i4 = xVar.f37563d;
                    objArr[i4] = objB;
                    zg.u[] uVarArr = xVar.f37562c;
                    xVar.f37563d = i4 + 1;
                    uVarArr[i4] = uVar2;
                }
                return xVar;
        }
    }

    public /* synthetic */ b(int i4, int i10) {
        this.f29621a = i10;
    }
}
