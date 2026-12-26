package gf;

import android.content.Context;
import cf.n5;
import com.android.billingclient.api.Purchase;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Set;
import qf.c6;
import qf.h5;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22296b;

    public /* synthetic */ a1(l2 l2Var, int i4) {
        this.f22295a = i4;
        this.f22296b = l2Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object a(String str, ag.c cVar) {
        z0 z0Var;
        Object objI;
        String str2;
        Purchase purchase;
        if (cVar instanceof z0) {
            z0Var = (z0) cVar;
            int i4 = z0Var.f22893d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                z0Var.f22893d = i4 - Integer.MIN_VALUE;
            } else {
                z0Var = new z0(this, cVar);
            }
        } else {
            z0Var = new z0(this, cVar);
        }
        z0 z0Var2 = z0Var;
        Object objO = z0Var2.f22891b;
        bg.a aVar = bg.a.f2840a;
        int i10 = z0Var2.f22893d;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f22296b;
        try {
            if (i10 == 0) {
                n5.y(objO);
                ve.f fVar = l2Var.f22568e;
                z0Var2.f22890a = str;
                z0Var2.f22893d = 1;
                objO = xg.k.o(fVar.f34356m, z0Var2);
                if (objO != aVar) {
                }
            }
            if (i10 == 1) {
                str = z0Var2.f22890a;
                n5.y(objO);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(objO);
                    return rVar;
                }
                str = z0Var2.f22890a;
                n5.y(objO);
            }
            objI = (Purchase) objO;
            str2 = str;
            if (objI instanceof vf.h) {
                objI = null;
            }
            purchase = (Purchase) objI;
            if (purchase == null) {
                Set set = l2.Q1;
                l2Var.i("[McHost] Google Play's payment message is not about a Premium purchase of this McHost account.");
                return rVar;
            }
            boolean zIsAcknowledged = purchase.isAcknowledged();
            z0Var2.f22890a = null;
            z0Var2.f22893d = 3;
            return l2.q(l2Var, str2, false, zIsAcknowledged, false, z0Var2, 32) == aVar ? aVar : rVar;
            ve.h hVar = (ve.h) objO;
            if (hVar.a()) {
                qf.p2 p2Var = l2Var.f22576h;
                List list = qf.p2.A;
                String strB = qf.t.b(hVar.f34363e);
                z0Var2.f22890a = str;
                z0Var2.f22893d = 2;
                objO = p2Var.d(str, strB, z0Var2);
                if (objO != aVar) {
                    objI = (Purchase) objO;
                    str2 = str;
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    purchase = (Purchase) objI;
                    if (purchase == null) {
                        Set set2 = l2.Q1;
                        l2Var.i("[McHost] Google Play's payment message is not about a Premium purchase of this McHost account.");
                        return rVar;
                    }
                    boolean zIsAcknowledged2 = purchase.isAcknowledged();
                    z0Var2.f22890a = null;
                    z0Var2.f22893d = 3;
                    if (l2.q(l2Var, str2, false, zIsAcknowledged2, false, z0Var2, 32) == aVar) {
                    }
                }
            }
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) throws Throwable {
        int i4 = this.f22295a;
        ag.c cVar2 = null;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f22296b;
        switch (i4) {
            case 0:
                return a((String) obj, cVar);
            case 1:
                Long l10 = (Long) obj;
                Context context = l2Var.f22556a;
                xg.h1 h1Var = l2Var.W0;
                kotlin.jvm.internal.m.f(context, "context");
                long j = context.getSharedPreferences("returner_taste", 0).getLong("shown_ends_at", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (l10 != null && l10.longValue() > jCurrentTimeMillis && l10.longValue() != j) {
                    h1Var.getClass();
                    h1Var.k(null, l10);
                    Object objU = l2Var.U(false, true, cVar);
                    return objU == bg.a.f2840a ? objU : rVar;
                }
                if (l10 != null && l10.longValue() == j) {
                    l2Var.r();
                    return rVar;
                }
                if (l10 != null) {
                    return rVar;
                }
                Long l11 = (Long) h1Var.getValue();
                if (l11 != null && l11.longValue() == j) {
                    return rVar;
                }
                h1Var.j(null);
                return rVar;
            case 2:
                o3 o3Var = (o3) obj;
                try {
                    xg.h1 h1Var2 = c6.f30573a;
                    c6.a(l2Var.f22556a, o3Var);
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return rVar;
            case 3:
                vf.g gVar = (vf.g) obj;
                final boolean zBooleanValue = ((Boolean) gVar.f34445a).booleanValue();
                final boolean zBooleanValue2 = ((Boolean) gVar.f34446b).booleanValue();
                final h5 h5Var = l2Var.f22562c;
                h5Var.getClass();
                h5Var.e(new kg.a() { // from class: qf.z4
                    @Override // kg.a
                    public final Object invoke() {
                        h5 h5Var2 = h5Var;
                        i5 i5Var = h5Var2.f30685b;
                        boolean z2 = i5Var.f30725d;
                        boolean z8 = zBooleanValue2;
                        if (z2 && !z8) {
                            h5Var2.f30689f++;
                        }
                        boolean z10 = zBooleanValue;
                        i5Var.f30724c = z10;
                        i5Var.f30725d = z8;
                        if (!z10 || !z8) {
                            h5Var2.a();
                            b5 b5Var = h5Var2.f30690g;
                            if (b5Var != null) {
                                h5Var2.f30686c.removeCallbacks(b5Var);
                            }
                            h5Var2.f30690g = null;
                            h5Var2.f30687d = null;
                            h5Var2.f30685b.f30728g = null;
                        }
                        h5Var2.i();
                        h5Var2.d();
                        return vf.r.f34459a;
                    }
                });
                return rVar;
            case 4:
                long jLongValue = ((Number) obj).longValue();
                xg.h1 h1Var3 = l2Var.f22560b0;
                Long l12 = new Long(jLongValue);
                h1Var3.getClass();
                h1Var3.k(null, l12);
                return rVar;
            case 5:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue3 = bool.booleanValue();
                xg.h1 h1Var4 = l2Var.f22566d0;
                h1Var4.getClass();
                h1Var4.k(null, bool);
                if (zBooleanValue3) {
                    qf.b3.f30540a.j(null);
                }
                return rVar;
            case 6:
                ve.h hVar = (ve.h) obj;
                l2Var.f22575g1.j(hVar);
                boolean zA = hVar.a();
                String str = hVar.f34363e;
                if (zA) {
                    if (!sg.k.s0(str) && !kotlin.jvm.internal.m.a(l2Var.C1, str) && !sg.r.Y(str, "debug-qa-", false)) {
                        l2Var.C1 = str;
                        ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new b1(l2Var, cVar2, 3), 3);
                    }
                    l2Var.Z(str);
                } else {
                    l2Var.A1 = null;
                    l2Var.B1 = null;
                    l2Var.C1 = null;
                }
                return rVar;
            case 7:
                String str2 = (String) obj;
                l2Var.N.j(str2);
                if (str2 == null) {
                    l2Var.P.j(null);
                }
                return rVar;
            case 8:
                xe.i iVar = (xe.i) obj;
                l2Var.C.j(iVar);
                if (iVar == xe.i.f35980a || iVar == xe.i.f35983d) {
                    xg.h1 h1Var5 = l2Var.f22597o1;
                    h1Var5.getClass();
                    h1Var5.k(null, wf.v.f35062a);
                }
                return rVar;
            case 9:
                xg.h1 h1Var6 = l2Var.E;
                h1Var6.k(null, xe.j.a((xe.j) obj, null, 0.0d, 0.0d, ((xe.j) h1Var6.getValue()).f35988d, 0, null, false, false, null, false, null, 8175));
                return rVar;
            case 10:
                float fFloatValue = ((Number) obj).floatValue();
                xg.h1 h1Var7 = l2Var.I;
                Float f10 = new Float(fFloatValue);
                h1Var7.getClass();
                h1Var7.k(null, f10);
                return rVar;
            case 11:
                l2Var.J.j((String) obj);
                return rVar;
            case 12:
                List listJ0 = (List) obj;
                xg.h1 h1Var8 = l2Var.G;
                if (listJ0.size() > 500) {
                    listJ0 = wf.m.J0(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, listJ0);
                }
                h1Var8.getClass();
                h1Var8.k(null, listJ0);
                return rVar;
            case 13:
                String str3 = (String) obj;
                xg.h1 h1Var9 = l2Var.R;
                if (kotlin.jvm.internal.m.a(str3, "Time Expired") && !kotlin.jvm.internal.m.a(h1Var9.getValue(), str3)) {
                    xg.h1 h1Var10 = l2Var.f22596o0;
                    Boolean bool2 = Boolean.TRUE;
                    h1Var10.getClass();
                    h1Var10.k(null, bool2);
                }
                h1Var9.j(str3);
                return rVar;
            case 14:
                l2Var.T.j((qf.a) obj);
                return rVar;
            case 15:
                l2Var.V.j((String) obj);
                return rVar;
            default:
                Integer num = (Integer) obj;
                if (num != null) {
                    xg.h1 h1Var11 = l2Var.E;
                    h1Var11.k(null, xe.j.a((xe.j) h1Var11.getValue(), null, 0.0d, 0.0d, num, 0, null, false, false, null, false, null, 8175));
                }
                return rVar;
        }
    }

    public a1(l2 l2Var, ug.c0 c0Var) {
        this.f22295a = 0;
        this.f22296b = l2Var;
    }

    public a1(ug.c0 c0Var, l2 l2Var) {
        this.f22295a = 2;
        this.f22296b = l2Var;
    }
}
