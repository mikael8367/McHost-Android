package d0;

import af.x2;
import cf.th;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u0(Object obj, Object obj2, Object obj3, int i4, int i10) {
        super(1);
        this.f19217a = i10;
        this.f19218b = obj;
        this.f19221e = obj2;
        this.f19219c = obj3;
        this.f19220d = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f19217a) {
            case 0:
                q1.p0 p0Var = (q1.p0) obj;
                q1.q0 q0Var = (q1.q0) this.f19219c;
                q1.j0 j0Var = (q1.j0) this.f19218b;
                v0 v0Var = (v0) this.f19221e;
                int i4 = v0Var.f19228b;
                w1 w1Var = v0Var.f19227a;
                g2.b0 b0Var = v0Var.f19229c;
                a2 a2VarD = v0Var.f19230d.f18965b.d();
                w1Var.a(v.r0.f33812b, z0.j(j0Var, i4, b0Var, a2VarD != null ? a2VarD.f18967a : null, j0Var.getLayoutDirection() == m2.l.f28119b, q0Var.f30208a), this.f19220d, q0Var.f30208a);
                q1.p0.g(p0Var, q0Var, x2.q(-w1Var.f19234a.h()), 0);
                return vf.r.f34459a;
            case 1:
                q1.p0 p0Var2 = (q1.p0) obj;
                q1.q0 q0Var2 = (q1.q0) this.f19219c;
                q1.j0 j0Var2 = (q1.j0) this.f19218b;
                e2 e2Var = (e2) this.f19221e;
                int i10 = e2Var.f19021b;
                w1 w1Var2 = e2Var.f19020a;
                g2.b0 b0Var2 = e2Var.f19022c;
                a2 a2VarD2 = e2Var.f19023d.f18965b.d();
                w1Var2.a(v.r0.f33811a, z0.j(j0Var2, i10, b0Var2, a2VarD2 != null ? a2VarD2.f18967a : null, false, q0Var2.f30208a), this.f19220d, q0Var2.f30209b);
                q1.p0.g(p0Var2, q0Var2, 0, x2.q(-w1Var2.f19234a.h()));
                return vf.r.f34459a;
            case 2:
                q1.p0 p0Var3 = (q1.p0) obj;
                ArrayList arrayList = (ArrayList) this.f19221e;
                q1.j0 j0Var3 = (q1.j0) this.f19218b;
                float f10 = j0.w.f24663a;
                ArrayList arrayList2 = (ArrayList) this.f19219c;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    List list = (List) arrayList.get(i11);
                    int size2 = list.size();
                    int[] iArr = new int[size2];
                    int i12 = 0;
                    while (i12 < size2) {
                        iArr[i12] = ((q1.q0) list.get(i12)).f30208a + (i12 < th.B(list) ? j0Var3.d0(f10) : 0);
                        i12++;
                    }
                    x.d dVar = x.i.f35175b;
                    int[] iArr2 = new int[size2];
                    for (int i13 = 0; i13 < size2; i13++) {
                        iArr2[i13] = 0;
                    }
                    dVar.b(j0Var3, this.f19220d, iArr, j0Var3.getLayoutDirection(), iArr2);
                    int size3 = list.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        q1.p0.d(p0Var3, (q1.q0) list.get(i14), iArr2[i14], ((Number) arrayList2.get(i11)).intValue());
                    }
                }
                return vf.r.f34459a;
            default:
                if (obj == ((l0.a0) this.f19218b)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof v0.z) {
                    int i15 = ((t0.b) this.f19221e).f32499a;
                    q.o oVar = (q.o) this.f19219c;
                    int i16 = i15 - this.f19220d;
                    int iC = oVar.c(obj);
                    int iMin = Math.min(i16, iC >= 0 ? oVar.f30099c[iC] : Integer.MAX_VALUE);
                    int iB = oVar.b(obj);
                    if (iB < 0) {
                        iB = ~iB;
                    }
                    oVar.f30098b[iB] = obj;
                    oVar.f30099c[iB] = iMin;
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ArrayList arrayList, q1.j0 j0Var, int i4, ArrayList arrayList2) {
        super(1);
        this.f19217a = 2;
        float f10 = j0.w.f24663a;
        this.f19221e = arrayList;
        this.f19218b = j0Var;
        this.f19220d = i4;
        this.f19219c = arrayList2;
    }
}
