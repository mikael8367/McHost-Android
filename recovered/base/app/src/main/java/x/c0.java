package x;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f35135a = new w(x0.b.E);

    public static final int a(List list, kg.f fVar, kg.f fVar2, int i4, int i10, int i11) {
        int i12;
        if (list.isEmpty()) {
            return 0;
        }
        Object objN0 = wf.m.n0(0, list);
        q1.g0 g0Var = (q1.g0) objN0;
        int iIntValue = g0Var != null ? ((Number) fVar2.invoke(g0Var, 0, Integer.valueOf(i4))).intValue() : 0;
        int iIntValue2 = g0Var != null ? ((Number) fVar.invoke(g0Var, 0, Integer.valueOf(iIntValue))).intValue() : 0;
        int size = list.size();
        int i13 = i4;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i14 < size) {
            kotlin.jvm.internal.m.c(objN0);
            i13 -= iIntValue2;
            int iMax = Math.max(i16, iIntValue);
            i14++;
            objN0 = wf.m.n0(i14, list);
            q1.g0 g0Var2 = (q1.g0) objN0;
            int iIntValue3 = g0Var2 != null ? ((Number) fVar2.invoke(g0Var2, Integer.valueOf(i14), Integer.valueOf(i4))).intValue() : 0;
            int iIntValue4 = g0Var2 != null ? ((Number) fVar.invoke(g0Var2, Integer.valueOf(i14), Integer.valueOf(iIntValue3))).intValue() + i10 : 0;
            if (i13 < 0 || i14 == list.size() || i14 - i17 == Integer.MAX_VALUE || i13 - iIntValue4 < 0) {
                i15 += iMax + i11;
                i13 = i4;
                iIntValue2 = iIntValue4 - i10;
                i17 = i14;
                i12 = 0;
            } else {
                int i18 = iIntValue4;
                i12 = iMax;
                iIntValue2 = i18;
            }
            int i19 = iIntValue3;
            i16 = i12;
            iIntValue = i19;
        }
        return i15 - i11;
    }

    public static final int b(q1.g0 g0Var, long j, kg.c cVar) {
        if (androidx.datastore.preferences.protobuf.l1.n(androidx.datastore.preferences.protobuf.l1.k(g0Var)) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return g0Var.m(Integer.MAX_VALUE);
        }
        q1.q0 q0VarB = g0Var.B(a2.n(1, a2.c(0, 0, 14, j)));
        cVar.invoke(q0VarB);
        return q0VarB.f30208a;
    }

    public static final e0 c(e eVar, g gVar, l0.o oVar) {
        oVar.W(1479255111);
        oVar.W(1618982084);
        boolean zG = oVar.g(Integer.MAX_VALUE) | oVar.g(eVar) | oVar.g(gVar);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            e0 e0Var = new e0(eVar, gVar, eVar.a(), f35135a, gVar.a());
            oVar.i0(e0Var);
            objM = e0Var;
        }
        oVar.s(false);
        e0 e0Var2 = (e0) objM;
        oVar.s(false);
        return e0Var2;
    }
}
