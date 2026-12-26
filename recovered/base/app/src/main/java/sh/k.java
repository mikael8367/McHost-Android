package sh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0[] f32264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f32265d;

    public k(b1 b1Var) {
        this(new n0[]{b1Var.f32222c}, new int[]{b1Var.f32223d});
    }

    @Override // sh.n0
    public final n0 c(int i4) {
        return this.f32264c[i4];
    }

    @Override // sh.n0
    public final int d(int i4) {
        return this.f32265d[i4];
    }

    @Override // sh.n0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        if (this.f32272a != ((n0) obj).f32272a) {
            return false;
        }
        k kVar = (k) obj;
        return Arrays.equals(this.f32265d, kVar.f32265d) && Arrays.equals(this.f32264c, kVar.f32264c);
    }

    @Override // sh.n0
    public final boolean f() {
        return this.f32265d[0] == Integer.MAX_VALUE;
    }

    @Override // sh.n0
    public final int h() {
        return this.f32265d.length;
    }

    public final String toString() {
        if (f()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder("[");
        int i4 = 0;
        while (true) {
            int[] iArr = this.f32265d;
            if (i4 >= iArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            if (i4 > 0) {
                sb2.append(", ");
            }
            int i10 = iArr[i4];
            if (i10 == Integer.MAX_VALUE) {
                sb2.append("$");
            } else {
                sb2.append(i10);
                n0[] n0VarArr = this.f32264c;
                if (n0VarArr[i4] != null) {
                    sb2.append(' ');
                    sb2.append(n0VarArr[i4].toString());
                } else {
                    sb2.append("null");
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(n0[] n0VarArr, int[] iArr) {
        int iP = 1;
        for (n0 n0Var : n0VarArr) {
            iP = cf.v.Q(iP, n0Var);
        }
        for (int i4 : iArr) {
            iP = cf.v.P(iP, i4);
        }
        super(cf.v.y(iP, n0VarArr.length * 2));
        this.f32264c = n0VarArr;
        this.f32265d = iArr;
    }
}
