package q1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends s1.d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f30163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f30164c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d0 d0Var, kg.e eVar, String str) {
        super(str);
        this.f30163b = d0Var;
        this.f30164c = eVar;
    }

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        d0 d0Var = this.f30163b;
        y yVar = d0Var.D;
        yVar.f30238a = j0Var.getLayoutDirection();
        yVar.f30239b = j0Var.b();
        yVar.f30240c = j0Var.getFontScale();
        boolean zV = j0Var.V();
        kg.e eVar = this.f30164c;
        if (zV || d0Var.f30171a.f1214c == null) {
            d0Var.f30174d = 0;
            i0 i0Var = (i0) eVar.invoke(yVar, new m2.a(j));
            return new z(i0Var, d0Var, d0Var.f30174d, i0Var, 1);
        }
        d0Var.f30175e = 0;
        i0 i0Var2 = (i0) eVar.invoke(d0Var.E, new m2.a(j));
        return new z(i0Var2, d0Var, d0Var.f30175e, i0Var2, 0);
    }
}
