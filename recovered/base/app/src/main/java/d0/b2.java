package d0;

import af.x2;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import j0.i5;
import j0.l5;
import j0.r5;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b2 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18981b;

    public /* synthetic */ b2(Object obj, int i4) {
        this.f18980a = i4;
        this.f18981b = obj;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        switch (this.f18980a) {
            case 0:
                List list2 = (List) ((kg.a) this.f18981b).invoke();
                ArrayList arrayList = null;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    int size = list2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        c1.d dVar = (c1.d) list2.get(i4);
                        vf.g gVar = dVar != null ? new vf.g(((q1.g0) list.get(i4)).B(cf.v.b((int) Math.floor(dVar.d()), (int) Math.floor(dVar.c()), 5)), new m2.i(cf.c1.a(x2.q(dVar.f2942a), x2.q(dVar.f2943b)))) : null;
                        if (gVar != null) {
                            arrayList2.add(gVar);
                        }
                    }
                    arrayList = arrayList2;
                }
                return j0Var.E(m2.a.h(j), m2.a.g(j), wf.u.f35061a, new af.a2(6, arrayList));
            default:
                r5 r5Var = (r5) this.f18981b;
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    q1.g0 g0Var = (q1.g0) list.get(i10);
                    if (androidx.compose.ui.layout.a.a(g0Var) == i5.f24235a) {
                        q1.q0 q0VarB = g0Var.B(j);
                        int size3 = list.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            q1.g0 g0Var2 = (q1.g0) list.get(i11);
                            if (androidx.compose.ui.layout.a.a(g0Var2) == i5.f24236b) {
                                q1.q0 q0VarB2 = g0Var2.B(m2.a.a(cf.v.H(-q0VarB.f30208a, 0, 2, j), 0, 0, 0, 0, 11));
                                int i12 = q0VarB.f30208a + q0VarB2.f30208a;
                                int iMax = Math.max(q0VarB2.f30209b, q0VarB.f30209b);
                                r5Var.D.i(q0VarB.f30208a);
                                r5Var.f24531f.i(i12);
                                int i13 = q0VarB.f30208a / 2;
                                float f10 = q0VarB2.f30208a;
                                pg.d dVar2 = r5Var.f24527b;
                                float f11 = dVar2.f29945a;
                                float f12 = dVar2.f29946b;
                                float fM = l3.m(r5Var.f24528c.h(), f11, f12);
                                float f13 = f12 - f11;
                                return j0Var.E(i12, iMax, wf.u.f35061a, new l5(q0VarB2, i13, (iMax - q0VarB2.f30209b) / 2, q0VarB, x2.q(l3.m(f13 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (fM - f11) / f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * f10), (iMax - q0VarB.f30209b) / 2));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
