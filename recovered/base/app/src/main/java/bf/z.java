package bf;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.FillElement;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2825a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2830f;

    public /* synthetic */ z(Context context, df.b bVar, Integer num, String str, l0.t0 t0Var, boolean z2) {
        this.f2826b = z2;
        this.f2827c = context;
        this.f2828d = str;
        this.f2829e = num;
        this.f2830f = bVar;
        this.C = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f2825a;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.C;
        Object obj4 = this.f2830f;
        Object obj5 = this.f2829e;
        Object obj6 = this.f2828d;
        Object obj7 = this.f2827c;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                a.c((xe.g) obj7, this.f2826b, (l0) obj6, (kg.a) obj5, (kg.c) obj3, (kg.a) obj4, (l0.o) obj, l0.p.X(199681));
                break;
            default:
                final Context context = (Context) obj7;
                final String str = (String) obj6;
                final Integer num = (Integer) obj5;
                final df.b bVar = (df.b) obj4;
                final l0.t0 t0Var = (l0.t0) obj3;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    float f10 = 12;
                    x.f fVar = new x.f(f10);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(x0.l.f35300a);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    String strF = qf.c.f(R.string.first_online_text, "Send this address to your friends. In Minecraft they add it to their servers and join.");
                    long j = of.k.f28743u;
                    a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    long j10 = of.k.f28724a;
                    d1.m0 m0VarA = of.h0.a(f10);
                    u.n nVarB = pj.b(1, d1.u.c(0.5f, of.k.f28729f));
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    k6.a(fillElement, m0VarA, j10, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB, t0.f.b(oVar, 1610680140, new af.a1(27, str, num)), oVar, 14156166, 56);
                    final boolean z2 = this.f2826b;
                    if (z2) {
                        oVar.W(-359128054);
                        a7.b(qf.c.f(R.string.first_online_home, "At home on Wi-Fi: friends must be on the same Wi-Fi."), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    } else {
                        oVar.W(1752110001);
                    }
                    oVar.s(false);
                    String strF2 = qf.c.f(R.string.first_online_share, "Send the address");
                    oVar.W(-1224400529);
                    boolean zI = oVar.i(context) | oVar.g(str) | oVar.h(z2) | oVar.g(num) | oVar.g(bVar);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        kg.a aVar = new kg.a() { // from class: lf.l4
                            /* JADX WARN: Code duplicated, block: B:22:0x0052  */
                            @Override // kg.a
                            public final Object invoke() {
                                String str2;
                                Object objI;
                                Context context2 = context;
                                l0.t0 t0Var2 = t0Var;
                                String str3 = str;
                                boolean z8 = z2;
                                Integer num2 = num;
                                df.b bVar2 = bVar;
                                t0Var2.setValue(Boolean.FALSE);
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", x.S0(str3, z8, num2, bVar2 != null ? bVar2.f19756b : null, bVar2 != null ? Integer.valueOf(bVar2.f19757c) : null));
                                Context context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    try {
                                        objI = context3.getString(R.string.t_b124338d82);
                                    } catch (Throwable th2) {
                                        objI = cf.n5.i(th2);
                                    }
                                    str2 = (String) (objI instanceof vf.h ? null : objI);
                                    if (str2 == null) {
                                        str2 = "Share server address";
                                    }
                                } else {
                                    str2 = "Share server address";
                                }
                                context2.startActivity(Intent.createChooser(intent, str2));
                                return vf.r.f34459a;
                            }
                        };
                        oVar.i0(aVar);
                        objM = aVar;
                    }
                    oVar.s(false);
                    of.l.b(strF2, (kg.a) objM, fillElement, null, cf.c1.j(), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar, 384, 488);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ z(xe.g gVar, boolean z2, l0 l0Var, kg.a aVar, kg.c cVar, kg.a aVar2, int i4) {
        this.f2827c = gVar;
        this.f2826b = z2;
        this.f2828d = l0Var;
        this.f2829e = aVar;
        this.C = cVar;
        this.f2830f = aVar2;
    }
}
