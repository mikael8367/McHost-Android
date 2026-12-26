package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e1 f1283f = new e1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f1286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1287d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1288e;

    public e1(int i4, int[] iArr, Object[] objArr, boolean z2) {
        this.f1284a = i4;
        this.f1285b = iArr;
        this.f1286c = objArr;
        this.f1288e = z2;
    }

    public final void a(int i4) {
        int[] iArr = this.f1285b;
        if (i4 > iArr.length) {
            int i10 = this.f1284a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i4) {
                i4 = i11;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f1285b = Arrays.copyOf(iArr, i4);
            this.f1286c = Arrays.copyOf(this.f1286c, i4);
        }
    }

    public final int b() {
        int iA;
        int iC;
        int iA2;
        int i4 = this.f1287d;
        if (i4 != -1) {
            return i4;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f1284a; i11++) {
            int i12 = this.f1285b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f1286c[i11]).getClass();
                    iA2 = m.A(i13) + 8;
                } else if (i14 == 2) {
                    iA2 = m.y(i13, (g) this.f1286c[i11]);
                } else if (i14 == 3) {
                    iA = m.A(i13) * 2;
                    iC = ((e1) this.f1286c[i11]).b();
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(a0.b());
                    }
                    ((Integer) this.f1286c[i11]).getClass();
                    iA2 = m.A(i13) + 4;
                }
                i10 = iA2 + i10;
            } else {
                long jLongValue = ((Long) this.f1286c[i11]).longValue();
                iA = m.A(i13);
                iC = m.C(jLongValue);
            }
            i10 = iC + iA + i10;
        }
        this.f1287d = i10;
        return i10;
    }

    public final void c(int i4, Object obj) {
        if (!this.f1288e) {
            throw new UnsupportedOperationException();
        }
        a(this.f1284a + 1);
        int[] iArr = this.f1285b;
        int i10 = this.f1284a;
        iArr[i10] = i4;
        this.f1286c[i10] = obj;
        this.f1284a = i10 + 1;
    }

    public final void d(g0 g0Var) {
        if (this.f1284a == 0) {
            return;
        }
        g0Var.getClass();
        m mVar = (m) g0Var.f1297a;
        for (int i4 = 0; i4 < this.f1284a; i4++) {
            int i10 = this.f1285b[i4];
            Object obj = this.f1286c[i4];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                mVar.W(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                mVar.M(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                mVar.I(i11, (g) obj);
            } else if (i12 == 3) {
                mVar.T(i11, 3);
                ((e1) obj).d(g0Var);
                mVar.T(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(a0.b());
                }
                mVar.K(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        int i4 = this.f1284a;
        if (i4 == e1Var.f1284a) {
            int[] iArr = this.f1285b;
            int[] iArr2 = e1Var.f1285b;
            for (int i10 = 0; i10 < i4; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.f1286c;
            Object[] objArr2 = e1Var.f1286c;
            int i11 = this.f1284a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f1284a;
        int i10 = (527 + i4) * 31;
        int[] iArr = this.f1285b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i4; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i10 + i11) * 31;
        Object[] objArr = this.f1286c;
        int i14 = this.f1284a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
