package g2;

import cf.e1;
import cf.l3;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f21872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.a0 f21874c;

    static {
        u0.m mVar = u0.n.f33227a;
    }

    public u(a2.g gVar, long j, a2.a0 a0Var) {
        a2.a0 a0Var2;
        this.f21872a = gVar;
        int length = gVar.f79a.length();
        int i4 = a2.a0.f51c;
        int i10 = (int) (j >> 32);
        int iN = l3.n(i10, 0, length);
        int i11 = (int) (j & 4294967295L);
        int iN2 = l3.n(i11, 0, length);
        this.f21873b = (iN == i10 && iN2 == i11) ? j : e1.b(iN, iN2);
        if (a0Var != null) {
            long j10 = a0Var.f52a;
            int length2 = gVar.f79a.length();
            int i12 = (int) (j10 >> 32);
            int iN3 = l3.n(i12, 0, length2);
            int i13 = (int) (j10 & 4294967295L);
            int iN4 = l3.n(i13, 0, length2);
            a0Var2 = new a2.a0((iN3 == i12 && iN4 == i13) ? j10 : e1.b(iN3, iN4));
        } else {
            a0Var2 = null;
        }
        this.f21874c = a0Var2;
    }

    public static u a(u uVar, a2.g gVar, long j, int i4) {
        if ((i4 & 1) != 0) {
            gVar = uVar.f21872a;
        }
        if ((i4 & 2) != 0) {
            j = uVar.f21873b;
        }
        a2.a0 a0Var = (i4 & 4) != 0 ? uVar.f21874c : null;
        uVar.getClass();
        return new u(gVar, j, a0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return a2.a0.a(this.f21873b, uVar.f21873b) && kotlin.jvm.internal.m.a(this.f21874c, uVar.f21874c) && kotlin.jvm.internal.m.a(this.f21872a, uVar.f21872a);
    }

    public final int hashCode() {
        int iHashCode = this.f21872a.hashCode() * 31;
        int i4 = a2.a0.f51c;
        int iG = f0.g(iHashCode, this.f21873b, 31);
        a2.a0 a0Var = this.f21874c;
        return iG + (a0Var != null ? Long.hashCode(a0Var.f52a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f21872a) + "', selection=" + ((Object) a2.a0.g(this.f21873b)) + ", composition=" + this.f21874c + ')';
    }

    public u(String str, long j, int i4) {
        this(new a2.g(6, (i4 & 1) != 0 ? "" : str, null), (i4 & 2) != 0 ? a2.a0.f50b : j, (a2.a0) null);
    }
}
