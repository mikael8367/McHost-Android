package q;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f30120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f30121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f30122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f30123d;

    public v(int i4) {
        int i10;
        int i11 = 4;
        while (true) {
            i10 = 40;
            if (i11 >= 32) {
                break;
            }
            int i12 = (1 << i11) - 12;
            if (40 <= i12) {
                i10 = i12;
                break;
            }
            i11++;
        }
        int i13 = i10 / 4;
        this.f30121b = new int[i13];
        this.f30122c = new Object[i13];
    }

    public final void b(int i4, Object obj) {
        int i10 = this.f30123d;
        if (i10 != 0 && i4 <= this.f30121b[i10 - 1]) {
            f(i4, obj);
            return;
        }
        if (this.f30120a && i10 >= this.f30121b.length) {
            k.a(this);
        }
        int i11 = this.f30123d;
        if (i11 >= this.f30121b.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f30121b, i15);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            this.f30121b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30122c, i15);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30122c = objArrCopyOf;
        }
        this.f30121b[i11] = i4;
        this.f30122c[i11] = obj;
        this.f30123d = i11 + 1;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final v clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.m.d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        v vVar = (v) objClone;
        vVar.f30121b = (int[]) this.f30121b.clone();
        vVar.f30122c = (Object[]) this.f30122c.clone();
        return vVar;
    }

    public final Object d(int i4) {
        Object obj;
        int iA = r.a.a(this.f30123d, i4, this.f30121b);
        if (iA < 0 || (obj = this.f30122c[iA]) == k.f30079b) {
            return null;
        }
        return obj;
    }

    public final int e(int i4) {
        if (this.f30120a) {
            k.a(this);
        }
        return this.f30121b[i4];
    }

    public final void f(int i4, Object obj) {
        int iA = r.a.a(this.f30123d, i4, this.f30121b);
        if (iA >= 0) {
            this.f30122c[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.f30123d;
        if (i10 < i11) {
            Object[] objArr = this.f30122c;
            if (objArr[i10] == k.f30079b) {
                this.f30121b[i10] = i4;
                objArr[i10] = obj;
                return;
            }
        }
        if (this.f30120a && i11 >= this.f30121b.length) {
            k.a(this);
            i10 = ~r.a.a(this.f30123d, i4, this.f30121b);
        }
        int i12 = this.f30123d;
        if (i12 >= this.f30121b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f30121b, i16);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            this.f30121b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30122c, i16);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30122c = objArrCopyOf;
        }
        int i17 = this.f30123d;
        if (i17 - i10 != 0) {
            int[] iArr = this.f30121b;
            int i18 = i10 + 1;
            wf.l.x(i18, i10, i17, iArr, iArr);
            Object[] objArr2 = this.f30122c;
            wf.l.y(i18, i10, this.f30123d, objArr2, objArr2);
        }
        this.f30121b[i10] = i4;
        this.f30122c[i10] = obj;
        this.f30123d++;
    }

    public final int g() {
        if (this.f30120a) {
            k.a(this);
        }
        return this.f30123d;
    }

    public final Object h(int i4) {
        if (this.f30120a) {
            k.a(this);
        }
        Object[] objArr = this.f30122c;
        if (i4 < objArr.length) {
            return objArr[i4];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f30123d * 28);
        sb2.append('{');
        int i4 = this.f30123d;
        for (int i10 = 0; i10 < i4; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(e(i10));
            sb2.append('=');
            Object objH = h(i10);
            if (objH != this) {
                sb2.append(objH);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }
}
