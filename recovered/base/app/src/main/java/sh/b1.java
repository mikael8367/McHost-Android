package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class b1 extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0 f32222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32223d;

    public b1(n0 n0Var, int i4) {
        super(n0Var != null ? cf.v.y(cf.v.P(cf.v.Q(1, n0Var), i4), 2) : cf.v.y(1, 0));
        this.f32222c = n0Var;
        this.f32223d = i4;
    }

    public static b1 i(n0 n0Var, int i4) {
        return (i4 == Integer.MAX_VALUE && n0Var == null) ? r.f32284e : new b1(n0Var, i4);
    }

    @Override // sh.n0
    public n0 c(int i4) {
        return this.f32222c;
    }

    @Override // sh.n0
    public int d(int i4) {
        return this.f32223d;
    }

    @Override // sh.n0
    public boolean equals(Object obj) {
        n0 n0Var;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        if (this.f32272a != ((n0) obj).f32272a) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f32223d == b1Var.f32223d && (n0Var = this.f32222c) != null && n0Var.equals(b1Var.f32222c);
    }

    @Override // sh.n0
    public int h() {
        return 1;
    }

    public String toString() {
        n0 n0Var = this.f32222c;
        String string = n0Var != null ? n0Var.toString() : "";
        int length = string.length();
        int i4 = this.f32223d;
        if (length == 0) {
            return i4 == Integer.MAX_VALUE ? "$" : String.valueOf(i4);
        }
        return String.valueOf(i4) + " " + string;
    }
}
