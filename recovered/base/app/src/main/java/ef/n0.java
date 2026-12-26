package ef;

import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import l0.i2;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21042a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f21043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f21044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f21045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f21046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.a f21047f;

    public /* synthetic */ n0(o3 o3Var, List list, boolean z2, kg.c cVar, kg.a aVar) {
        this.f21043b = o3Var;
        this.f21044c = list;
        this.f21045d = z2;
        this.f21046e = cVar;
        this.f21047f = aVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String strA;
        String strB;
        l0.o oVar;
        boolean z2;
        switch (this.f21042a) {
            case 0:
                x.t StatusCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(StatusCard, "$this$StatusCard");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    o3 o3Var = this.f21043b;
                    if (kotlin.jvm.internal.m.a(o3Var.f30873c, Boolean.FALSE)) {
                        oVar2.W(-1601082328);
                        z2 = false;
                        a7.b(qf.c.f(R.string.p109b_trial_cancelled, "You cancelled the renewal: Premium ends with the trial and nothing is charged."), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                        oVar = oVar2;
                        oVar.s(false);
                    } else {
                        oVar2.W(1906288351);
                        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                        kotlin.jvm.internal.m.e(zoneIdSystemDefault, "systemDefault(...)");
                        Long l10 = o3Var.f30876f;
                        if (l10 != null) {
                            LocalDate localDate = Instant.ofEpochMilli(l10.longValue()).atZone(zoneIdSystemDefault).toLocalDate();
                            kotlin.jvm.internal.m.e(localDate, "toLocalDate(...)");
                            strA = r1.a(localDate);
                        } else {
                            strA = null;
                        }
                        String str = o3Var.f30878h;
                        String strU = str != null ? sg.r.U(sg.r.U(str, ' ', (char) 160), (char) 8201, (char) 8239) : null;
                        if (strA != null && strU != null && kotlin.jvm.internal.m.a(o3Var.f30877g, "P1Y")) {
                            strB = qf.c.b(new Object[]{strA, strU}, R.string.p109b_trial_then_year, "From %1$s you pay %2$s every year; the subscription renews automatically.");
                        } else if (strA == null || strU == null) {
                            strB = strA != null ? qf.c.b(new Object[]{strA}, R.string.p109b_trial_then_unknown, "From %1$s the subscription renews automatically at the price shown in Google Play.") : qf.c.f(R.string.p109b_trial_then_plain, "After the trial the subscription renews automatically at the price shown in Google Play.");
                        } else {
                            strB = qf.c.b(new Object[]{strA, strU}, R.string.p109b_trial_then_month, "From %1$s you pay %2$s every month; the subscription renews automatically.");
                        }
                        long j = of.k.f28742t;
                        i2 i2Var = d7.f24060a;
                        a7.b(strB, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                        a7.b(qf.c.f(R.string.p109b_trial_funds, "Make sure your payment method has enough money on the renewal day. You can manage or cancel at any time."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                        oVar = oVar2;
                        z2 = false;
                        oVar.s(false);
                    }
                    kg.c cVar = this.f21046e;
                    if (cVar != null) {
                        oVar.W(-1601062377);
                        p1.h(o3Var, this.f21044c, this.f21045d, cVar, oVar, 0);
                    } else {
                        oVar.W(1906707502);
                    }
                    oVar.s(z2);
                    p1.c(this.f21047f, of.k.A, oVar, 48);
                }
                break;
            default:
                x.t StatusCard2 = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(StatusCard2, "$this$StatusCard");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    p1.h(this.f21043b, this.f21044c, this.f21045d, this.f21046e, oVar3, 0);
                    p1.c(this.f21047f, of.k.A, oVar3, 48);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ n0(o3 o3Var, kg.c cVar, List list, boolean z2, kg.a aVar) {
        this.f21043b = o3Var;
        this.f21046e = cVar;
        this.f21044c = list;
        this.f21045d = z2;
        this.f21047f = aVar;
    }
}
