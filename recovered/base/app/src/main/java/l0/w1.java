package l0;

import com.google.android.gms.internal.ads.lc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f26448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f26449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f26450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f26451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f26452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26456i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final lc f26461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final lc f26462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final lc f26463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f26464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f26465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f26466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26467u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r8.i f26468v;

    public w1(t1 t1Var) {
        this.f26448a = t1Var;
        int[] iArr = t1Var.f26428a;
        this.f26449b = iArr;
        Object[] objArr = t1Var.f26430c;
        this.f26450c = objArr;
        this.f26451d = t1Var.D;
        this.f26452e = t1Var.E;
        int i4 = t1Var.f26429b;
        this.f26453f = i4;
        this.f26454g = (iArr.length / 5) - i4;
        int i10 = t1Var.f26431d;
        this.j = i10;
        this.f26457k = objArr.length - i10;
        this.f26458l = i4;
        this.f26461o = new lc();
        this.f26462p = new lc();
        this.f26463q = new lc();
        this.f26465s = i4;
        this.f26466t = -1;
    }

    public final Object A(int i4, Object obj, int i10) {
        int iC = C(this.f26449b, n(i4));
        int iF = f(this.f26449b, n(i4 + 1));
        int i11 = iC + i10;
        if (i11 >= iC && i11 < iF) {
            int iG = g(i11);
            Object[] objArr = this.f26450c;
            Object obj2 = objArr[iG];
            objArr[iG] = obj;
            return obj2;
        }
        p.z(("Write to an invalid slot index " + i10 + " for group " + i4).toString());
        throw null;
    }

    public final void B() {
        int i4 = this.f26465s;
        this.f26464r = i4;
        this.f26455h = f(this.f26449b, n(i4));
    }

    public final int C(int[] iArr, int i4) {
        if (i4 >= l()) {
            return this.f26450c.length - this.f26457k;
        }
        int iU = p.u(iArr, i4);
        return iU < 0 ? (this.f26450c.length - this.f26457k) + iU + 1 : iU;
    }

    public final void D() {
        if (this.f26459m != 0) {
            p.z("Key must be supplied when inserting");
            throw null;
        }
        o0 o0Var = k.f26310a;
        E(0, o0Var, o0Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E(int i4, Object obj, Object obj2, boolean z2) {
        int i10;
        HashMap map;
        c cVarF;
        int i11 = this.f26466t;
        Object[] objArr = this.f26459m > 0;
        this.f26463q.b(this.f26460n);
        o0 o0Var = k.f26310a;
        if (objArr == true) {
            p(1);
            int i12 = this.f26464r;
            int iN = n(i12);
            int i13 = obj != o0Var ? 1 : 0;
            int i14 = (z2 || obj2 == o0Var) ? 0 : 1;
            int[] iArr = this.f26449b;
            int i15 = this.f26466t;
            int i16 = this.f26455h;
            int i17 = z2 ? 1073741824 : 0;
            int i18 = i13 != 0 ? 536870912 : 0;
            int i19 = i14 != 0 ? 268435456 : 0;
            int i20 = iN * 5;
            iArr[i20] = i4;
            iArr[i20 + 1] = i17 | i18 | i19;
            iArr[i20 + 2] = i15;
            iArr[i20 + 3] = 0;
            iArr[i20 + 4] = i16;
            this.f26456i = i16;
            int i21 = (z2 ? 1 : 0) + i13 + i14;
            if (i21 > 0) {
                q(i21, i12);
                Object[] objArr2 = this.f26450c;
                int i22 = this.f26455h;
                if (z2) {
                    objArr2[i22] = obj2;
                    i22++;
                }
                if (i13 != 0) {
                    objArr2[i22] = obj;
                    i22++;
                }
                if (i14 != 0) {
                    objArr2[i22] = obj2;
                    i22++;
                }
                this.f26455h = i22;
            }
            this.f26460n = 0;
            i10 = i12 + 1;
            this.f26466t = i12;
            this.f26464r = i10;
            if (i11 >= 0 && (map = this.f26452e) != null && (cVarF = F(i11)) != null) {
            }
        } else {
            this.f26461o.b(i11);
            this.f26462p.b((l() - this.f26454g) - this.f26465s);
            int i23 = this.f26464r;
            int iN2 = n(i23);
            if (!kotlin.jvm.internal.m.a(obj2, o0Var)) {
                if (z2) {
                    I(this.f26464r, obj2);
                } else {
                    G(obj2);
                }
            }
            this.f26455h = C(this.f26449b, iN2);
            this.f26456i = f(this.f26449b, n(this.f26464r + 1));
            this.f26460n = p.r(this.f26449b, iN2);
            this.f26466t = i23;
            this.f26464r = i23 + 1;
            i10 = i23 + this.f26449b[(iN2 * 5) + 3];
        }
        this.f26465s = i10;
    }

    public final c F(int i4) {
        ArrayList arrayList;
        int iU;
        if (i4 < 0 || i4 >= m() || (iU = p.U((arrayList = this.f26451d), i4, m())) < 0) {
            return null;
        }
        return (c) arrayList.get(iU);
    }

    public final void G(Object obj) {
        int iN = n(this.f26464r);
        if (!p.n(this.f26449b, iN)) {
            p.z("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f26450c;
        int[] iArr = this.f26449b;
        int iF = f(iArr, iN);
        int i4 = 1;
        switch (iArr[(iN * 5) + 1] >> 29) {
            case 0:
                i4 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        objArr[g(i4 + iF)] = obj;
    }

    public final void H(int i4) {
        if (i4 >= 0) {
            r8.i iVar = this.f26468v;
            if (iVar == null) {
                iVar = new r8.i(24);
                this.f26468v = iVar;
            }
            iVar.c(i4);
        }
    }

    public final void I(int i4, Object obj) {
        int iN = n(i4);
        int[] iArr = this.f26449b;
        if (iN < iArr.length && p.p(iArr, iN)) {
            this.f26450c[g(f(this.f26449b, iN))] = obj;
            return;
        }
        p.z(("Updating the node of a group at " + i4 + " that was not created with as a node group").toString());
        throw null;
    }

    public final void a(int i4) {
        if (i4 < 0) {
            p.z("Cannot seek backwards");
            throw null;
        }
        if (this.f26459m > 0) {
            throw new IllegalStateException("Cannot call seek() while inserting");
        }
        if (i4 == 0) {
            return;
        }
        int i10 = this.f26464r + i4;
        if (i10 >= this.f26466t && i10 <= this.f26465s) {
            this.f26464r = i10;
            int iF = f(this.f26449b, n(i10));
            this.f26455h = iF;
            this.f26456i = iF;
            return;
        }
        p.z(("Cannot seek outside the current group (" + this.f26466t + '-' + this.f26465s + ')').toString());
        throw null;
    }

    public final c b(int i4) {
        ArrayList arrayList = this.f26451d;
        int iU = p.U(arrayList, i4, m());
        if (iU >= 0) {
            return (c) arrayList.get(iU);
        }
        if (i4 > this.f26453f) {
            i4 = -(m() - i4);
        }
        c cVar = new c(i4);
        arrayList.add(-(iU + 1), cVar);
        return cVar;
    }

    public final int c(c cVar) {
        int i4 = cVar.f26240a;
        return i4 < 0 ? m() + i4 : i4;
    }

    public final void d() {
        int i4 = this.f26459m;
        this.f26459m = i4 + 1;
        if (i4 == 0) {
            this.f26462p.b((l() - this.f26454g) - this.f26465s);
        }
    }

    public final void e() {
        this.f26467u = true;
        if (this.f26461o.f10087b == 0) {
            s(m());
            t(this.f26450c.length - this.f26457k, this.f26453f);
            int i4 = this.j;
            Arrays.fill(this.f26450c, i4, this.f26457k + i4, (Object) null);
            w();
        }
        int[] iArr = this.f26449b;
        int i10 = this.f26453f;
        Object[] objArr = this.f26450c;
        int i11 = this.j;
        ArrayList arrayList = this.f26451d;
        HashMap map = this.f26452e;
        t1 t1Var = this.f26448a;
        if (!t1Var.f26433f) {
            throw new IllegalArgumentException("Unexpected writer close()");
        }
        t1Var.f26433f = false;
        t1Var.f26428a = iArr;
        t1Var.f26429b = i10;
        t1Var.f26430c = objArr;
        t1Var.f26431d = i11;
        t1Var.D = arrayList;
        t1Var.E = map;
    }

    public final int f(int[] iArr, int i4) {
        if (i4 >= l()) {
            return this.f26450c.length - this.f26457k;
        }
        int iL = p.l(iArr, i4);
        return iL < 0 ? (this.f26450c.length - this.f26457k) + iL + 1 : iL;
    }

    public final int g(int i4) {
        return i4 < this.j ? i4 : i4 + this.f26457k;
    }

    public final void h() {
        boolean z2 = this.f26459m > 0;
        int i4 = this.f26464r;
        int i10 = this.f26465s;
        int i11 = this.f26466t;
        int iN = n(i11);
        int i12 = this.f26460n;
        int i13 = i4 - i11;
        boolean zP = p.p(this.f26449b, iN);
        lc lcVar = this.f26463q;
        if (z2) {
            p.v(iN, i13, this.f26449b);
            p.w(iN, i12, this.f26449b);
            this.f26460n = lcVar.a() + (zP ? 1 : i12);
            this.f26466t = v(this.f26449b, i11);
            return;
        }
        if (i4 != i10) {
            p.z("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f26449b;
        int i14 = iArr[(iN * 5) + 3];
        int iR = p.r(iArr, iN);
        p.v(iN, i13, this.f26449b);
        p.w(iN, i12, this.f26449b);
        int iA = this.f26461o.a();
        this.f26465s = (l() - this.f26454g) - this.f26462p.a();
        this.f26466t = iA;
        int iV = v(this.f26449b, i11);
        int iA2 = lcVar.a();
        this.f26460n = iA2;
        if (iV == iA) {
            this.f26460n = iA2 + (zP ? 0 : i12 - iR);
            return;
        }
        int i15 = i13 - i14;
        int i16 = zP ? 0 : i12 - iR;
        if (i15 != 0 || i16 != 0) {
            while (iV != 0 && iV != iA && (i16 != 0 || i15 != 0)) {
                int iN2 = n(iV);
                if (i15 != 0) {
                    int[] iArr2 = this.f26449b;
                    p.v(iN2, iArr2[(iN2 * 5) + 3] + i15, iArr2);
                }
                if (i16 != 0) {
                    int[] iArr3 = this.f26449b;
                    p.w(iN2, p.r(iArr3, iN2) + i16, iArr3);
                }
                if (p.p(this.f26449b, iN2)) {
                    i16 = 0;
                }
                iV = v(this.f26449b, iV);
            }
        }
        this.f26460n += i16;
    }

    public final void i() {
        int i4 = this.f26459m;
        if (i4 <= 0) {
            throw new IllegalStateException("Unbalanced begin/end insert");
        }
        int i10 = i4 - 1;
        this.f26459m = i10;
        if (i10 == 0) {
            if (this.f26463q.f10087b == this.f26461o.f10087b) {
                this.f26465s = (l() - this.f26454g) - this.f26462p.a();
            } else {
                p.z("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void j(int i4) {
        if (this.f26459m > 0) {
            p.z("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i10 = this.f26466t;
        if (i10 != i4) {
            if (i4 < i10 || i4 >= this.f26465s) {
                p.z(("Started group at " + i4 + " must be a subgroup of the group at " + i10).toString());
                throw null;
            }
            int i11 = this.f26464r;
            int i12 = this.f26455h;
            int i13 = this.f26456i;
            this.f26464r = i4;
            D();
            this.f26464r = i11;
            this.f26455h = i12;
            this.f26456i = i13;
        }
    }

    public final void k(int i4, int i10, int i11) {
        if (i4 >= this.f26453f) {
            i4 = -((m() - i4) + 2);
        }
        while (i11 < i10) {
            this.f26449b[(n(i11) * 5) + 2] = i4;
            int i12 = this.f26449b[(n(i11) * 5) + 3] + i11;
            k(i11, i12, i11 + 1);
            i11 = i12;
        }
    }

    public final int l() {
        return this.f26449b.length / 5;
    }

    public final int m() {
        return l() - this.f26454g;
    }

    public final int n(int i4) {
        return i4 < this.f26453f ? i4 : i4 + this.f26454g;
    }

    public final int o(int i4) {
        return p.m(this.f26449b, n(i4));
    }

    public final void p(int i4) {
        if (i4 > 0) {
            int i10 = this.f26464r;
            s(i10);
            int i11 = this.f26453f;
            int i12 = this.f26454g;
            int[] iArr = this.f26449b;
            int length = iArr.length / 5;
            int i13 = length - i12;
            if (i12 < i4) {
                int iMax = Math.max(Math.max(length * 2, i13 + i4), 32);
                int[] iArr2 = new int[iMax * 5];
                int i14 = iMax - i13;
                wf.l.x(0, 0, i11 * 5, iArr, iArr2);
                wf.l.x((i11 + i14) * 5, (i12 + i11) * 5, length * 5, iArr, iArr2);
                this.f26449b = iArr2;
                i12 = i14;
            }
            int i15 = this.f26465s;
            if (i15 >= i11) {
                this.f26465s = i15 + i4;
            }
            int i16 = i11 + i4;
            this.f26453f = i16;
            this.f26454g = i12 - i4;
            int iF = i13 > 0 ? f(this.f26449b, n(i10 + i4)) : 0;
            int i17 = this.f26458l >= i11 ? this.j : 0;
            int i18 = this.f26457k;
            int length2 = this.f26450c.length;
            if (iF > i17) {
                iF = -(((length2 - i18) - iF) + 1);
            }
            for (int i19 = i11; i19 < i16; i19++) {
                this.f26449b[(i19 * 5) + 4] = iF;
            }
            int i20 = this.f26458l;
            if (i20 >= i11) {
                this.f26458l = i20 + i4;
            }
        }
    }

    public final void q(int i4, int i10) {
        if (i4 > 0) {
            t(this.f26455h, i10);
            int i11 = this.j;
            int i12 = this.f26457k;
            if (i12 < i4) {
                Object[] objArr = this.f26450c;
                int length = objArr.length;
                int i13 = length - i12;
                int iMax = Math.max(Math.max(length * 2, i13 + i4), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i14 = 0; i14 < iMax; i14++) {
                    objArr2[i14] = null;
                }
                int i15 = iMax - i13;
                wf.l.y(0, 0, i11, objArr, objArr2);
                wf.l.y(i11 + i15, i12 + i11, length, objArr, objArr2);
                this.f26450c = objArr2;
                i12 = i15;
            }
            int i16 = this.f26456i;
            if (i16 >= i11) {
                this.f26456i = i16 + i4;
            }
            this.j = i11 + i4;
            this.f26457k = i12 - i4;
        }
    }

    public final void r(t1 t1Var, int i4) {
        p.T(this.f26459m > 0);
        if (i4 == 0 && this.f26464r == 0 && this.f26448a.f26429b == 0) {
            int[] iArr = t1Var.f26428a;
            int i10 = iArr[(i4 * 5) + 3];
            int i11 = t1Var.f26429b;
            if (i10 == i11) {
                int[] iArr2 = this.f26449b;
                Object[] objArr = this.f26450c;
                ArrayList arrayList = this.f26451d;
                HashMap map = this.f26452e;
                Object[] objArr2 = t1Var.f26430c;
                int i12 = t1Var.f26431d;
                HashMap map2 = t1Var.E;
                this.f26449b = iArr;
                this.f26450c = objArr2;
                this.f26451d = t1Var.D;
                this.f26453f = i11;
                this.f26454g = (iArr.length / 5) - i11;
                this.j = i12;
                this.f26457k = objArr2.length - i12;
                this.f26458l = i11;
                this.f26452e = map2;
                t1Var.f26428a = iArr2;
                t1Var.f26429b = 0;
                t1Var.f26430c = objArr;
                t1Var.f26431d = 0;
                t1Var.D = arrayList;
                t1Var.E = map;
                return;
            }
        }
        w1 w1VarE = t1Var.e();
        try {
            p.I(w1VarE, i4, this, true, true, false);
        } finally {
            w1VarE.e();
        }
    }

    public final void s(int i4) {
        c cVar;
        int i10;
        c cVar2;
        int i11;
        int i12;
        int i13 = this.f26454g;
        int i14 = this.f26453f;
        if (i14 != i4) {
            if (!this.f26451d.isEmpty()) {
                int iL = l() - this.f26454g;
                if (i14 < i4) {
                    for (int iQ = p.q(this.f26451d, i14, iL); iQ < this.f26451d.size() && (i11 = (cVar2 = (c) this.f26451d.get(iQ)).f26240a) < 0 && (i12 = i11 + iL) < i4; iQ++) {
                        cVar2.f26240a = i12;
                    }
                } else {
                    for (int iQ2 = p.q(this.f26451d, i4, iL); iQ2 < this.f26451d.size() && (i10 = (cVar = (c) this.f26451d.get(iQ2)).f26240a) >= 0; iQ2++) {
                        cVar.f26240a = -(iL - i10);
                    }
                }
            }
            if (i13 > 0) {
                int[] iArr = this.f26449b;
                int i15 = i4 * 5;
                int i16 = i13 * 5;
                int i17 = i14 * 5;
                if (i4 < i14) {
                    wf.l.x(i16 + i15, i15, i17, iArr, iArr);
                } else {
                    wf.l.x(i17, i17 + i16, i15 + i16, iArr, iArr);
                }
            }
            if (i4 < i14) {
                i14 = i4 + i13;
            }
            int iL2 = l();
            p.T(i14 < iL2);
            while (i14 < iL2) {
                int i18 = (i14 * 5) + 2;
                int i19 = this.f26449b[i18];
                int iM = i19 > -2 ? i19 : (m() + i19) - (-2);
                if (iM >= i4) {
                    iM = -((m() - iM) - (-2));
                }
                if (iM != i19) {
                    this.f26449b[i18] = iM;
                }
                i14++;
                if (i14 == i4) {
                    i14 += i13;
                }
            }
        }
        this.f26453f = i4;
    }

    public final void t(int i4, int i10) {
        int i11 = this.f26457k;
        int i12 = this.j;
        int i13 = this.f26458l;
        if (i12 != i4) {
            Object[] objArr = this.f26450c;
            if (i4 < i12) {
                wf.l.y(i4 + i11, i4, i12, objArr, objArr);
            } else {
                wf.l.y(i12, i12 + i11, i4 + i11, objArr, objArr);
            }
        }
        int iMin = Math.min(i10 + 1, m());
        if (i13 != iMin) {
            int length = this.f26450c.length - i11;
            if (iMin < i13) {
                int iN = n(iMin);
                int iN2 = n(i13);
                int i14 = this.f26453f;
                while (iN < iN2) {
                    int[] iArr = this.f26449b;
                    int i15 = (iN * 5) + 4;
                    int i16 = iArr[i15];
                    if (i16 < 0) {
                        p.z("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i15] = -((length - i16) + 1);
                    iN++;
                    if (iN == i14) {
                        iN += this.f26454g;
                    }
                }
            } else {
                int iN3 = n(i13);
                int iN4 = n(iMin);
                while (iN3 < iN4) {
                    int[] iArr2 = this.f26449b;
                    int i17 = (iN3 * 5) + 4;
                    int i18 = iArr2[i17];
                    if (i18 >= 0) {
                        p.z("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i17] = i18 + length + 1;
                    iN3++;
                    if (iN3 == this.f26453f) {
                        iN3 += this.f26454g;
                    }
                }
            }
            this.f26458l = iMin;
        }
        this.j = i4;
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f26464r + " end=" + this.f26465s + " size = " + m() + " gap=" + this.f26453f + '-' + (this.f26453f + this.f26454g) + ')';
    }

    public final Object u(int i4) {
        int iN = n(i4);
        if (p.p(this.f26449b, iN)) {
            return this.f26450c[g(f(this.f26449b, iN))];
        }
        return null;
    }

    public final int v(int[] iArr, int i4) {
        int iS = p.s(iArr, n(i4));
        return iS > -2 ? iS : (m() + iS) - (-2);
    }

    public final void w() {
        boolean z2;
        r8.i iVar = this.f26468v;
        if (iVar != null) {
            while (!((ArrayList) iVar.f31512a).isEmpty()) {
                int iL = iVar.l();
                int iN = n(iL);
                int iO = iL + 1;
                int iO2 = o(iL) + iL;
                while (true) {
                    if (iO >= iO2) {
                        z2 = false;
                        break;
                    } else {
                        if ((this.f26449b[(n(iO) * 5) + 1] & 201326592) != 0) {
                            z2 = true;
                            break;
                        }
                        iO += o(iO);
                    }
                }
                if (p.k(this.f26449b, iN) != z2) {
                    int[] iArr = this.f26449b;
                    int i4 = (iN * 5) + 1;
                    if (z2) {
                        iArr[i4] = iArr[i4] | 67108864;
                    } else {
                        iArr[i4] = iArr[i4] & (-67108865);
                    }
                    int iV = v(iArr, iL);
                    if (iV >= 0) {
                        iVar.c(iV);
                    }
                }
            }
        }
    }

    public final boolean x() {
        c cVarF;
        if (this.f26459m != 0) {
            p.z("Cannot remove group while inserting");
            throw null;
        }
        int i4 = this.f26464r;
        int i10 = this.f26455h;
        int iN = n(this.f26464r);
        int iM = p.m(this.f26449b, iN) + this.f26464r;
        this.f26464r = iM;
        this.f26455h = f(this.f26449b, n(iM));
        int iR = p.p(this.f26449b, iN) ? 1 : p.r(this.f26449b, iN);
        int i11 = this.f26466t;
        HashMap map = this.f26452e;
        if (map != null && (cVarF = F(i11)) != null) {
        }
        r8.i iVar = this.f26468v;
        if (iVar != null) {
            ArrayList arrayList = (ArrayList) iVar.f31512a;
            while (!arrayList.isEmpty() && ((Number) wf.m.k0(arrayList)).intValue() >= i4) {
                iVar.l();
            }
        }
        boolean zY = y(i4, this.f26464r - i4);
        z(i10, this.f26455h - i10, i4 - 1);
        this.f26464r = i4;
        this.f26455h = i10;
        this.f26460n -= iR;
        return zY;
    }

    public final boolean y(int i4, int i10) {
        boolean z2 = false;
        if (i10 > 0) {
            ArrayList arrayList = this.f26451d;
            s(i4);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f26452e;
                int i11 = i4 + i10;
                int iQ = p.q(this.f26451d, i11, l() - this.f26454g);
                if (iQ >= this.f26451d.size()) {
                    iQ--;
                }
                int i12 = iQ + 1;
                int i13 = 0;
                while (iQ >= 0) {
                    c cVar = (c) this.f26451d.get(iQ);
                    int iC = c(cVar);
                    if (iC < i4) {
                        break;
                    }
                    if (iC < i11) {
                        cVar.f26240a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i13 == 0) {
                            i13 = iQ + 1;
                        }
                        i12 = iQ;
                    }
                    iQ--;
                }
                z2 = i12 < i13;
                if (z2) {
                    this.f26451d.subList(i12, i13).clear();
                }
            }
            this.f26453f = i4;
            this.f26454g += i10;
            int i14 = this.f26458l;
            if (i14 > i4) {
                this.f26458l = Math.max(i4, i14 - i10);
            }
            int i15 = this.f26465s;
            if (i15 >= this.f26453f) {
                this.f26465s = i15 - i10;
            }
            int i16 = this.f26466t;
            if (i16 >= 0 && p.k(this.f26449b, n(i16))) {
                H(i16);
            }
        }
        return z2;
    }

    public final void z(int i4, int i10, int i11) {
        if (i10 > 0) {
            int i12 = this.f26457k;
            int i13 = i4 + i10;
            t(i13, i11);
            this.j = i4;
            this.f26457k = i12 + i10;
            wf.l.E(i4, i13, null, this.f26450c);
            int i14 = this.f26456i;
            if (i14 >= i4) {
                this.f26456i = i14 - i10;
            }
        }
    }
}
