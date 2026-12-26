package j0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Integer C;
    public final /* synthetic */ t0.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.h1 f24410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1.z0 f24411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4(x.h1 h1Var, q1.z0 z0Var, ArrayList arrayList, int i4, ArrayList arrayList2, Integer num, t0.a aVar, int i10) {
        super(2);
        this.f24409a = i10;
        this.f24410b = h1Var;
        this.f24411c = z0Var;
        this.f24412d = arrayList;
        this.f24413e = i4;
        this.f24414f = arrayList2;
        this.C = num;
        this.D = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        Integer num2;
        switch (this.f24409a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.h1 h1Var = this.f24410b;
                    q1.z0 z0Var = this.f24411c;
                    x.j0 j0Var = new x.j0(h1Var, z0Var);
                    this.D.invoke(new x.u0(androidx.compose.foundation.layout.a.e(j0Var, z0Var.getLayoutDirection()), this.f24412d.isEmpty() ? j0Var.d() : z0Var.N(this.f24413e), androidx.compose.foundation.layout.a.d(j0Var, z0Var.getLayoutDirection()), (this.f24414f.isEmpty() || (num = this.C) == null) ? j0Var.a() : z0Var.N(num.intValue())), oVar, 0);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x.h1 h1Var2 = this.f24410b;
                    q1.z0 z0Var2 = this.f24411c;
                    x.j0 j0Var2 = new x.j0(h1Var2, z0Var2);
                    this.D.invoke(new x.u0(androidx.compose.foundation.layout.a.e(j0Var2, z0Var2.getLayoutDirection()), this.f24412d.isEmpty() ? j0Var2.d() : z0Var2.N(this.f24413e), androidx.compose.foundation.layout.a.d(j0Var2, z0Var2.getLayoutDirection()), (this.f24414f.isEmpty() || (num2 = this.C) == null) ? j0Var2.a() : z0Var2.N(num2.intValue())), oVar2, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
