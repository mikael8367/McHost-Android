package q;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f30074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f30075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f30076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f30077d;

    public j(int i4) {
        if (i4 == 0) {
            this.f30075b = r.a.f31212b;
            this.f30076c = r.a.f31213c;
            return;
        }
        int i10 = i4 * 8;
        for (int i11 = 4; i11 < 32; i11++) {
            int i12 = (1 << i11) - 12;
            if (i10 <= i12) {
                i10 = i12;
                break;
            }
        }
        int i13 = i10 / 8;
        this.f30075b = new long[i13];
        this.f30076c = new Object[i13];
    }

    public final long b(int i4) {
        int i10;
        if (i4 < 0 || i4 >= (i10 = this.f30077d)) {
            r.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f30074a) {
            long[] jArr = this.f30075b;
            Object[] objArr = this.f30076c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != k.f30078a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f30074a = false;
            this.f30077d = i11;
        }
        return this.f30075b[i4];
    }

    public final void c(long j, Object obj) {
        Object obj2 = k.f30078a;
        int iB = r.a.b(this.f30075b, this.f30077d, j);
        if (iB >= 0) {
            this.f30076c[iB] = obj;
            return;
        }
        int i4 = ~iB;
        int i10 = this.f30077d;
        if (i4 < i10) {
            Object[] objArr = this.f30076c;
            if (objArr[i4] == obj2) {
                this.f30075b[i4] = j;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f30074a) {
            long[] jArr = this.f30075b;
            if (i10 >= jArr.length) {
                Object[] objArr2 = this.f30076c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj3 = objArr2[i12];
                    if (obj3 != obj2) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr2[i11] = obj3;
                            objArr2[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f30074a = false;
                this.f30077d = i11;
                i4 = ~r.a.b(this.f30075b, i11, j);
            }
        }
        int i13 = this.f30077d;
        if (i13 >= this.f30075b.length) {
            int i14 = (i13 + 1) * 8;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f30075b, i17);
            kotlin.jvm.internal.m.e(jArrCopyOf, "copyOf(...)");
            this.f30075b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30076c, i17);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30076c = objArrCopyOf;
        }
        int i18 = this.f30077d - i4;
        if (i18 != 0) {
            long[] jArr2 = this.f30075b;
            int i19 = i4 + 1;
            kotlin.jvm.internal.m.f(jArr2, "<this>");
            System.arraycopy(jArr2, i4, jArr2, i19, i18);
            Object[] objArr3 = this.f30076c;
            wf.l.y(i19, i4, this.f30077d, objArr3, objArr3);
        }
        this.f30075b[i4] = j;
        this.f30076c[i4] = obj;
        this.f30077d++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.m.d(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        j jVar = (j) objClone;
        jVar.f30075b = (long[]) this.f30075b.clone();
        jVar.f30076c = (Object[]) this.f30076c.clone();
        return jVar;
    }

    public final int d() {
        if (this.f30074a) {
            int i4 = this.f30077d;
            long[] jArr = this.f30075b;
            Object[] objArr = this.f30076c;
            int i10 = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                Object obj = objArr[i11];
                if (obj != k.f30078a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f30074a = false;
            this.f30077d = i10;
        }
        return this.f30077d;
    }

    public final Object e(int i4) {
        int i10;
        if (i4 < 0 || i4 >= (i10 = this.f30077d)) {
            r.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f30074a) {
            long[] jArr = this.f30075b;
            Object[] objArr = this.f30076c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != k.f30078a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f30074a = false;
            this.f30077d = i11;
        }
        return this.f30076c[i4];
    }

    public final String toString() {
        if (d() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f30077d * 28);
        sb2.append('{');
        int i4 = this.f30077d;
        for (int i10 = 0; i10 < i4; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(b(i10));
            sb2.append('=');
            Object objE = e(i10);
            if (objE != sb2) {
                sb2.append(objE);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public /* synthetic */ j(Object obj) {
        this(10);
    }
}
