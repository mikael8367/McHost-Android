package xf;

import cf.j5;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.m;
import q0.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Map, Serializable, lg.d {
    public static final e J;
    public int C;
    public int D;
    public int E;
    public f F;
    public i G;
    public f H;
    public boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f36027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f36029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f36030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36032f;

    static {
        e eVar = new e(0);
        eVar.I = true;
        J = eVar;
    }

    public e() {
        this(8);
    }

    public final int a(Object obj) {
        d();
        while (true) {
            int iK = k(obj);
            int i4 = this.f36031e * 2;
            int length = this.f36030d.length / 2;
            if (i4 > length) {
                i4 = length;
            }
            int i10 = 0;
            while (true) {
                int[] iArr = this.f36030d;
                int i11 = iArr[iK];
                if (i11 == 0) {
                    int i12 = this.f36032f;
                    Object[] objArr = this.f36027a;
                    if (i12 >= objArr.length) {
                        h(1);
                        break;
                    }
                    int i13 = i12 + 1;
                    this.f36032f = i13;
                    objArr[i12] = obj;
                    this.f36029c[i12] = iK;
                    iArr[iK] = i13;
                    this.E++;
                    this.D++;
                    if (i10 > this.f36031e) {
                        this.f36031e = i10;
                    }
                    return i12;
                }
                if (m.a(this.f36027a[i11 - 1], obj)) {
                    return -i11;
                }
                i10++;
                if (i10 > i4) {
                    l(this.f36030d.length * 2);
                    break;
                }
                iK = iK == 0 ? this.f36030d.length - 1 : iK - 1;
            }
        }
    }

    public final e c() {
        d();
        this.I = true;
        if (this.E > 0) {
            return this;
        }
        e eVar = J;
        m.d(eVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return eVar;
    }

    @Override // java.util.Map
    public final void clear() {
        d();
        int i4 = this.f36032f - 1;
        if (i4 >= 0) {
            int i10 = 0;
            while (true) {
                int[] iArr = this.f36029c;
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    this.f36030d[i11] = 0;
                    iArr[i10] = -1;
                }
                if (i10 == i4) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        j5.B(this.f36027a, 0, this.f36032f);
        Object[] objArr = this.f36028b;
        if (objArr != null) {
            j5.B(objArr, 0, this.f36032f);
        }
        this.E = 0;
        this.f36032f = 0;
        this.D++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return j(obj) >= 0;
    }

    public final void d() {
        if (this.I) {
            throw new UnsupportedOperationException();
        }
    }

    public final void e(boolean z2) {
        int i4;
        Object[] objArr = this.f36028b;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i4 = this.f36032f;
            if (i10 >= i4) {
                break;
            }
            int[] iArr = this.f36029c;
            int i12 = iArr[i10];
            if (i12 >= 0) {
                Object[] objArr2 = this.f36027a;
                objArr2[i11] = objArr2[i10];
                if (objArr != null) {
                    objArr[i11] = objArr[i10];
                }
                if (z2) {
                    iArr[i11] = i12;
                    this.f36030d[i12] = i11 + 1;
                }
                i11++;
            }
            i10++;
        }
        j5.B(this.f36027a, i11, i4);
        if (objArr != null) {
            j5.B(objArr, i11, this.f36032f);
        }
        this.f36032f = i11;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        f fVar = this.H;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 0);
        this.H = fVar2;
        return fVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.E == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection m8) {
        m.f(m8, "m");
        for (Object obj : m8) {
            if (obj != null) {
                try {
                    if (!g((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean g(Map.Entry entry) {
        m.f(entry, "entry");
        int i4 = i(entry.getKey());
        if (i4 < 0) {
            return false;
        }
        Object[] objArr = this.f36028b;
        m.c(objArr);
        return m.a(objArr[i4], entry.getValue());
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int i4 = i(obj);
        if (i4 < 0) {
            return null;
        }
        Object[] objArr = this.f36028b;
        m.c(objArr);
        return objArr[i4];
    }

    public final void h(int i4) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f36027a;
        int length = objArr.length;
        int i10 = this.f36032f;
        int i11 = length - i10;
        int i12 = i10 - this.E;
        if (i11 < i4 && i11 + i12 >= i4 && i12 >= objArr.length / 4) {
            e(true);
            return;
        }
        int i13 = i10 + i4;
        if (i13 < 0) {
            throw new OutOfMemoryError();
        }
        if (i13 > objArr.length) {
            int length2 = objArr.length;
            int i14 = length2 + (length2 >> 1);
            if (i14 - i13 < 0) {
                i14 = i13;
            }
            if (i14 - 2147483639 > 0) {
                i14 = i13 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i14);
            m.e(objArrCopyOf2, "copyOf(...)");
            this.f36027a = objArrCopyOf2;
            Object[] objArr2 = this.f36028b;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i14);
                m.e(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f36028b = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f36029c, i14);
            m.e(iArrCopyOf, "copyOf(...)");
            this.f36029c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i14 >= 1 ? i14 : 1) * 3);
            if (iHighestOneBit > this.f36030d.length) {
                l(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i4 = 0;
        while (cVar.hasNext()) {
            int i10 = cVar.f2963a;
            e eVar = (e) cVar.f2966d;
            if (i10 >= eVar.f36032f) {
                throw new NoSuchElementException();
            }
            cVar.f2963a = i10 + 1;
            cVar.f2964b = i10;
            Object obj = eVar.f36027a[i10];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = eVar.f36028b;
            m.c(objArr);
            Object obj2 = objArr[cVar.f2964b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.d();
            i4 += iHashCode ^ iHashCode2;
        }
        return i4;
    }

    public final int i(Object obj) {
        int iK = k(obj);
        int i4 = this.f36031e;
        while (true) {
            int i10 = this.f36030d[iK];
            if (i10 == 0) {
                return -1;
            }
            int i11 = i10 - 1;
            if (m.a(this.f36027a[i11], obj)) {
                return i11;
            }
            i4--;
            if (i4 < 0) {
                return -1;
            }
            iK = iK == 0 ? this.f36030d.length - 1 : iK - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.E == 0;
    }

    public final int j(Object obj) {
        int i4 = this.f36032f;
        while (true) {
            i4--;
            if (i4 < 0) {
                return -1;
            }
            if (this.f36029c[i4] >= 0) {
                Object[] objArr = this.f36028b;
                m.c(objArr);
                if (m.a(objArr[i4], obj)) {
                    return i4;
                }
            }
        }
    }

    public final int k(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.C;
    }

    @Override // java.util.Map
    public final Set keySet() {
        f fVar = this.F;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 1);
        this.F = fVar2;
        return fVar2;
    }

    public final void l(int i4) {
        int[] iArr;
        this.D++;
        int i10 = 0;
        if (this.f36032f > this.E) {
            e(false);
        }
        this.f36030d = new int[i4];
        this.C = Integer.numberOfLeadingZeros(i4) + 1;
        while (i10 < this.f36032f) {
            int i11 = i10 + 1;
            int iK = k(this.f36027a[i10]);
            int i12 = this.f36031e;
            while (true) {
                iArr = this.f36030d;
                if (iArr[iK] == 0) {
                    break;
                }
                i12--;
                if (i12 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iK = iK == 0 ? iArr.length - 1 : iK - 1;
            }
            iArr[iK] = i11;
            this.f36029c[i10] = iK;
            i10 = i11;
        }
    }

    public final void m(int i4) {
        int i10;
        int i11;
        int iK;
        int[] iArr;
        Object[] objArr = this.f36027a;
        m.f(objArr, "<this>");
        objArr[i4] = null;
        Object[] objArr2 = this.f36028b;
        if (objArr2 != null) {
            objArr2[i4] = null;
        }
        int length = this.f36029c[i4];
        loop0: while (true) {
            int i12 = length;
            int i13 = 0;
            do {
                length = length == 0 ? this.f36030d.length - 1 : length - 1;
                int[] iArr2 = this.f36030d;
                i10 = iArr2[length];
                i13++;
                if (i13 > this.f36031e) {
                    iArr2[i12] = 0;
                    break loop0;
                } else if (i10 == 0) {
                    iArr2[i12] = 0;
                    break loop0;
                } else {
                    i11 = i10 - 1;
                    iK = k(this.f36027a[i11]) - length;
                    iArr = this.f36030d;
                }
            } while ((iK & (iArr.length - 1)) < i13);
            iArr[i12] = i10;
            this.f36029c[i11] = i12;
        }
        this.f36029c[i4] = -1;
        this.E--;
        this.D++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        d();
        int iA = a(obj);
        Object[] objArr = this.f36028b;
        if (objArr == null) {
            int length = this.f36027a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f36028b = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i4 = (-iA) - 1;
        Object obj3 = objArr[i4];
        objArr[i4] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        m.f(from, "from");
        d();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        h(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f36028b;
            if (objArr == null) {
                int length = this.f36027a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f36028b = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i4 = (-iA) - 1;
                if (!m.a(entry.getValue(), objArr[i4])) {
                    objArr[i4] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        d();
        int i4 = i(obj);
        if (i4 < 0) {
            return null;
        }
        Object[] objArr = this.f36028b;
        m.c(objArr);
        Object obj2 = objArr[i4];
        m(i4);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.E;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.E * 3) + 2);
        sb2.append("{");
        int i4 = 0;
        c cVar = new c(this, 0);
        while (cVar.hasNext()) {
            if (i4 > 0) {
                sb2.append(", ");
            }
            int i10 = cVar.f2963a;
            e eVar = (e) cVar.f2966d;
            if (i10 >= eVar.f36032f) {
                throw new NoSuchElementException();
            }
            cVar.f2963a = i10 + 1;
            cVar.f2964b = i10;
            Object obj = eVar.f36027a[i10];
            if (obj == eVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = eVar.f36028b;
            m.c(objArr);
            Object obj2 = objArr[cVar.f2964b];
            if (obj2 == eVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            cVar.d();
            i4++;
        }
        sb2.append("}");
        String string = sb2.toString();
        m.e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.G;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this, 1);
        this.G = iVar2;
        return iVar2;
    }

    public e(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i4];
        int[] iArr = new int[i4];
        int iHighestOneBit = Integer.highestOneBit((i4 < 1 ? 1 : i4) * 3);
        this.f36027a = objArr;
        this.f36028b = null;
        this.f36029c = iArr;
        this.f36030d = new int[iHighestOneBit];
        this.f36031e = 2;
        this.f36032f = 0;
        this.C = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
