package l0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f26411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f26412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f26414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26419i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26420k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26421l;

    public s1(t1 t1Var) {
        this.f26411a = t1Var;
        this.f26412b = t1Var.f26428a;
        int i4 = t1Var.f26429b;
        this.f26413c = i4;
        this.f26414d = t1Var.f26430c;
        this.f26415e = t1Var.f26431d;
        this.f26418h = i4;
        this.f26419i = -1;
    }

    public final c a(int i4) {
        ArrayList arrayList = this.f26411a.D;
        int iU = p.U(arrayList, i4, this.f26413c);
        if (iU >= 0) {
            return (c) arrayList.get(iU);
        }
        c cVar = new c(i4);
        arrayList.add(-(iU + 1), cVar);
        return cVar;
    }

    public final Object b(int[] iArr, int i4) {
        int length;
        if (!p.n(iArr, i4)) {
            return k.f26310a;
        }
        int i10 = i4 * 5;
        if (i10 >= iArr.length) {
            length = iArr.length;
        } else {
            int i11 = iArr[i10 + 4];
            int i12 = 1;
            switch (iArr[i10 + 1] >> 29) {
                case 0:
                    i12 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
            length = i12 + i11;
        }
        return this.f26414d[length];
    }

    public final void c() {
        this.f26416f = true;
        t1 t1Var = this.f26411a;
        int i4 = t1Var.f26432e;
        if (i4 > 0) {
            t1Var.f26432e = i4 - 1;
        } else {
            p.z("Unexpected reader close()");
            throw null;
        }
    }

    public final void d() {
        if (this.j == 0) {
            if (this.f26417g != this.f26418h) {
                p.z("endGroup() not called at the end of a group");
                throw null;
            }
            int i4 = (this.f26419i * 5) + 2;
            int[] iArr = this.f26412b;
            int i10 = iArr[i4];
            this.f26419i = i10;
            this.f26418h = i10 < 0 ? this.f26413c : i10 + iArr[(i10 * 5) + 3];
        }
    }

    public final Object e() {
        int i4 = this.f26417g;
        if (i4 < this.f26418h) {
            return b(this.f26412b, i4);
        }
        return 0;
    }

    public final int f() {
        int i4 = this.f26417g;
        if (i4 >= this.f26418h) {
            return 0;
        }
        return this.f26412b[i4 * 5];
    }

    public final Object g(int i4, int i10) {
        int[] iArr = this.f26412b;
        int iU = p.u(iArr, i4);
        int i11 = i4 + 1;
        int i12 = iU + i10;
        return i12 < (i11 < this.f26413c ? iArr[(i11 * 5) + 4] : this.f26415e) ? this.f26414d[i12] : k.f26310a;
    }

    public final Object h() {
        int i4;
        if (this.j > 0 || (i4 = this.f26420k) >= this.f26421l) {
            return k.f26310a;
        }
        this.f26420k = i4 + 1;
        return this.f26414d[i4];
    }

    public final Object i(int i4) {
        int[] iArr = this.f26412b;
        if (!p.p(iArr, i4)) {
            return null;
        }
        if (!p.p(iArr, i4)) {
            return k.f26310a;
        }
        return this.f26414d[iArr[(i4 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i4) {
        if (!p.o(iArr, i4)) {
            return null;
        }
        int i10 = i4 * 5;
        int i11 = iArr[i10 + 4];
        int i12 = 1;
        switch (iArr[i10 + 1] >> 30) {
            case 0:
                i12 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        return this.f26414d[i12 + i11];
    }

    public final void k(int i4) {
        if (this.j != 0) {
            p.z("Cannot reposition while in an empty region");
            throw null;
        }
        this.f26417g = i4;
        int[] iArr = this.f26412b;
        int i10 = this.f26413c;
        int i11 = i4 < i10 ? iArr[(i4 * 5) + 2] : -1;
        this.f26419i = i11;
        if (i11 < 0) {
            this.f26418h = i10;
        } else {
            this.f26418h = iArr[(i11 * 5) + 3] + i11;
        }
        this.f26420k = 0;
        this.f26421l = 0;
    }

    public final int l() {
        if (this.j != 0) {
            p.z("Cannot skip while in an empty region");
            throw null;
        }
        int i4 = this.f26417g;
        int[] iArr = this.f26412b;
        int iR = p.p(iArr, i4) ? 1 : p.r(iArr, this.f26417g);
        int i10 = this.f26417g;
        this.f26417g = iArr[(i10 * 5) + 3] + i10;
        return iR;
    }

    public final void m() {
        if (this.j == 0) {
            this.f26417g = this.f26418h;
        } else {
            p.z("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
    }

    public final void n() {
        if (this.j <= 0) {
            int i4 = this.f26419i;
            int i10 = this.f26417g;
            int[] iArr = this.f26412b;
            if (p.s(iArr, i10) != i4) {
                throw new IllegalArgumentException("Invalid slot table detected");
            }
            this.f26419i = i10;
            this.f26418h = p.m(iArr, i10) + i10;
            int i11 = i10 + 1;
            this.f26417g = i11;
            this.f26420k = p.u(iArr, i10);
            this.f26421l = i10 >= this.f26413c + (-1) ? this.f26415e : p.l(iArr, i11);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f26417g);
        sb2.append(", key=");
        sb2.append(f());
        sb2.append(", parent=");
        sb2.append(this.f26419i);
        sb2.append(", end=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f26418h, ')');
    }
}
