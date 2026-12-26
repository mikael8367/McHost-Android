package af;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import java.util.List;
import java.util.Map;
import lf.f7;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f927d;

    public /* synthetic */ x0(int i4, Object obj, Object obj2, Object obj3) {
        this.f924a = i4;
        this.f925b = obj;
        this.f926c = obj2;
        this.f927d = obj3;
    }

    private final Object b(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        x6.b((kg.a) this.f925b, (kg.a) this.f926c, (x0.o) this.f927d, (l0.o) obj, l0.p.X(1));
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    private final Object c(Object obj, Object obj2) throws Throwable {
        Integer num;
        Object objI;
        String str;
        Object objI2;
        List<String> list = (List) this.f925b;
        Map map = (Map) this.f926c;
        kg.c cVar = (kg.c) this.f927d;
        l0.o oVar = (l0.o) obj;
        boolean z2 = false;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarO = kb.a2.o(androidx.compose.foundation.layout.c.i(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 420, 1), kb.a2.l(oVar));
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(8);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarO);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            if (list.isEmpty()) {
                oVar.W(883134981);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.t_be38a203e7);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str = (String) objI2;
                    if (str == null) {
                        str = "No plugins selected";
                    }
                } else {
                    str = "No plugins selected";
                }
                num = 0;
                a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                oVar = oVar;
            } else {
                num = 0;
                oVar.W(1607479620);
            }
            oVar.s(z2);
            oVar.W(883139486);
            for (String str2 : list) {
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                x0.f fVar2 = x0.b.F;
                oVar.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar);
                oVar.W(-1323940314);
                int i10 = oVar.P;
                l0.e1 e1VarO2 = oVar.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(fillElement);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar2);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                    l.c.r(i10, oVar, i10, hVar2);
                }
                l.c.v(oVar, aVarH2, oVar, num, 2058660585);
                String str3 = (String) map.get(str2);
                if (str3 == null) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_7387b0a0f5);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str3 = (String) objI;
                        if (str3 == null) {
                            str3 = "Selected plugin";
                        }
                    } else {
                        str3 = "Selected plugin";
                    }
                }
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                l0.o oVar2 = oVar;
                Integer num2 = num;
                a7.b(str3, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131064);
                oVar = oVar2;
                oVar.W(-1746271574);
                List list2 = list;
                boolean zG = oVar.g(cVar) | oVar.i(list2) | oVar.g(str2);
                Object objM = oVar.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new f7(cVar, list2, str2, 1);
                    oVar.i0(objM);
                }
                z2 = false;
                oVar.s(false);
                list = list2;
                of.f0.o((kg.a) objM, null, false, null, null, null, null, lf.x.f27725m, oVar, 805306368, 510);
                l.c.w(oVar, false, true, false, false);
                num = num2;
            }
            l.c.w(oVar, z2, z2, true, z2);
            oVar.s(z2);
        }
        return vf.r.f34459a;
    }

    private final Object d(Object obj, Object obj2) throws Throwable {
        List list = (List) this.f925b;
        l0.t0 t0Var = (l0.t0) this.f926c;
        l0.t0 t0Var2 = (l0.t0) this.f927d;
        l0.o oVar = (l0.o) obj;
        if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarI = androidx.compose.foundation.layout.c.i(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 440, 1);
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(12);
            oVar.W(-1746271574);
            boolean zI = oVar.i(list);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                objM = new h0(11, (Object) list, (Object) t0Var2, t0Var);
                oVar.i0(objM);
            }
            oVar.s(false);
            n5.a(oVarI, null, null, false, fVar, null, null, false, (kg.c) objM, oVar, 24582, 238);
        }
        return vf.r.f34459a;
    }

    private final Object e(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        x6.a((h1.f) this.f925b, (String) this.f926c, (kg.a) this.f927d, (l0.o) obj, l0.p.X(1));
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0413  */
    /* JADX WARN: Code duplicated, block: B:120:0x044a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0451  */
    /* JADX WARN: Code duplicated, block: B:140:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:207:0x06e4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v119, types: [java.lang.Object, java.util.Map] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v29 java.lang.Object, still in use, count: 2, list:
          (r7v29 java.lang.Object) from 0x0446: PHI (r7 I:??) = (r7v26 java.lang.Object), (r7v29 java.lang.Object) binds: [B:117:0x0445, B:381:0x0446] A[DONT_GENERATE, DONT_INLINE]
          (r7v29 java.lang.Object) from 0x042a: CHECK_CAST (java.util.Map$Entry) (r7v29 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kg.e
    public final java.lang.Object invoke(java.lang.Object r68, java.lang.Object r69) {
        /*
            Method dump skipped, instruction units count: 3208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.x0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ x0(Object obj, Object obj2, Object obj3, int i4, int i10) {
        this.f924a = i10;
        this.f925b = obj;
        this.f926c = obj2;
        this.f927d = obj3;
    }

    public /* synthetic */ x0(x0.o oVar, kg.e eVar, t0.a aVar, int i4) {
        this.f924a = 9;
        this.f925b = oVar;
        this.f927d = eVar;
        this.f926c = aVar;
    }
}
