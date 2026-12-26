package j0;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.e f24137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x.g f24138c;

    public g0(float f10, x.e eVar, x.g gVar) {
        this.f24136a = f10;
        this.f24137b = eVar;
        this.f24138c = gVar;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        int iH;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            q1.g0 g0Var = (q1.g0) list.get(i4);
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var), "navigationIcon")) {
                q1.q0 q0VarB = g0Var.B(m2.a.a(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    q1.g0 g0Var2 = (q1.g0) list.get(i10);
                    if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var2), "actionIcons")) {
                        q1.q0 q0VarB2 = g0Var2.B(m2.a.a(j, 0, 0, 0, 0, 14));
                        if (m2.a.h(j) == Integer.MAX_VALUE) {
                            iH = m2.a.h(j);
                        } else {
                            iH = (m2.a.h(j) - q0VarB.f30208a) - q0VarB2.f30208a;
                            if (iH < 0) {
                                iH = 0;
                            }
                        }
                        int i11 = iH;
                        int size3 = list.size();
                        for (int i12 = 0; i12 < size3; i12++) {
                            q1.g0 g0Var3 = (q1.g0) list.get(i12);
                            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var3), "title")) {
                                q1.q0 q0VarB3 = g0Var3.B(m2.a.a(j, 0, i11, 0, 0, 12));
                                q1.n nVar = q1.c.f30168b;
                                int iT = q0VarB3.T(nVar) != Integer.MIN_VALUE ? q0VarB3.T(nVar) : 0;
                                float f10 = this.f24136a;
                                int iQ = Float.isNaN(f10) ? 0 : af.x2.q(f10);
                                return j0Var.E(m2.a.h(j), iQ, wf.u.f35061a, new f0(q0VarB, iQ, q0VarB3, this.f24137b, j, q0VarB2, j0Var, this.f24138c, iT));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
