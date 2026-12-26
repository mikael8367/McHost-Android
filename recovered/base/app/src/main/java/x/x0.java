package x;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f35265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f35266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f9.f f35268e;

    public x0(int i4, e eVar, g gVar, float f10, f9.f fVar) {
        this.f35264a = i4;
        this.f35265b = eVar;
        this.f35266c = gVar;
        this.f35267d = f10;
        this.f35268e = fVar;
    }

    @Override // q1.h0
    public final int a(q1.o oVar, List list, int i4) {
        return ((Number) (this.f35264a == 1 ? d0.f35140e : d0.E).invoke(list, Integer.valueOf(i4), Integer.valueOf(oVar.d0(this.f35267d)))).intValue();
    }

    @Override // q1.h0
    public final int b(q1.o oVar, List list, int i4) {
        return ((Number) (this.f35264a == 1 ? d0.D : d0.H).invoke(list, Integer.valueOf(i4), Integer.valueOf(oVar.d0(this.f35267d)))).intValue();
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) throws Throwable {
        q1.q0[] q0VarArr = new q1.q0[list.size()];
        y0 y0Var = new y0(this.f35264a, this.f35265b, this.f35266c, this.f35267d, this.f35268e, list, q0VarArr);
        w0 w0VarA = y0Var.a(j0Var, j, 0, list.size());
        int i4 = w0VarA.f35256a;
        int i10 = w0VarA.f35257b;
        if (this.f35264a == 1) {
            i10 = i4;
            i4 = i10;
        }
        return j0Var.E(i4, i10, wf.u.f35061a, new b1.e(20, y0Var, w0VarA, j0Var));
    }

    @Override // q1.h0
    public final int d(q1.o oVar, List list, int i4) {
        return ((Number) (this.f35264a == 1 ? d0.f35141f : d0.F).invoke(list, Integer.valueOf(i4), Integer.valueOf(oVar.d0(this.f35267d)))).intValue();
    }

    @Override // q1.h0
    public final int e(q1.o oVar, List list, int i4) {
        return ((Number) (this.f35264a == 1 ? d0.C : d0.G).invoke(list, Integer.valueOf(i4), Integer.valueOf(oVar.d0(this.f35267d)))).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f35264a == x0Var.f35264a && kotlin.jvm.internal.m.a(this.f35265b, x0Var.f35265b) && kotlin.jvm.internal.m.a(this.f35266c, x0Var.f35266c) && m2.e.a(this.f35267d, x0Var.f35267d) && this.f35268e.equals(x0Var.f35268e);
    }

    public final int hashCode() {
        int iD = t.f.d(this.f35264a) * 31;
        e eVar = this.f35265b;
        int iHashCode = (iD + (eVar == null ? 0 : eVar.hashCode())) * 31;
        g gVar = this.f35266c;
        return this.f35268e.hashCode() + ((t.f.d(1) + s.f0.d(this.f35267d, (iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31, 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("RowColumnMeasurePolicy(orientation=");
        int i4 = this.f35264a;
        if (i4 != 1) {
            str = i4 != 2 ? "null" : "Vertical";
        } else {
            str = "Horizontal";
        }
        sb2.append(str);
        sb2.append(", horizontalArrangement=");
        sb2.append(this.f35265b);
        sb2.append(", verticalArrangement=");
        sb2.append(this.f35266c);
        sb2.append(", arrangementSpacing=");
        sb2.append((Object) m2.e.b(this.f35267d));
        sb2.append(", crossAxisSize=");
        sb2.append("Wrap");
        sb2.append(", crossAxisAlignment=");
        sb2.append(this.f35268e);
        sb2.append(')');
        return sb2.toString();
    }
}
