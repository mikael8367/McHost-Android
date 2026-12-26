package q;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f30117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f30118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30119c;

    public u(int i4) {
        this.f30117a = i4 == 0 ? r.a.f31211a : new int[i4];
        this.f30118b = i4 == 0 ? r.a.f31213c : new Object[i4 << 1];
    }

    public final int a(Object obj) {
        int i4 = this.f30119c * 2;
        Object[] objArr = this.f30118b;
        if (obj == null) {
            for (int i10 = 1; i10 < i4; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i4; i11 += 2) {
            if (obj.equals(objArr[i11])) {
                return i11 >> 1;
            }
        }
        return -1;
    }

    public final void c(int i4) {
        int i10 = this.f30119c;
        int[] iArr = this.f30117a;
        if (iArr.length < i4) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            this.f30117a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30118b, i4 * 2);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30118b = objArrCopyOf;
        }
        if (this.f30119c != i10) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        if (this.f30119c > 0) {
            this.f30117a = r.a.f31211a;
            this.f30118b = r.a.f31213c;
            this.f30119c = 0;
        }
        if (this.f30119c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(int i4, Object obj) {
        int i10 = this.f30119c;
        if (i10 == 0) {
            return -1;
        }
        int iA = r.a.a(i10, i4, this.f30117a);
        if (iA < 0 || kotlin.jvm.internal.m.a(obj, this.f30118b[iA << 1])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f30117a[i11] == i4) {
            if (kotlin.jvm.internal.m.a(obj, this.f30118b[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f30117a[i12] == i4; i12--) {
            if (kotlin.jvm.internal.m.a(obj, this.f30118b[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof u) {
                int i4 = this.f30119c;
                if (i4 != ((u) obj).f30119c) {
                    return false;
                }
                u uVar = (u) obj;
                for (int i10 = 0; i10 < i4; i10++) {
                    Object objG = g(i10);
                    Object objJ = j(i10);
                    Object obj2 = uVar.get(objG);
                    if (objJ == null) {
                        if (obj2 != null || !uVar.containsKey(objG)) {
                            return false;
                        }
                    } else if (!objJ.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f30119c != ((Map) obj).size()) {
                return false;
            }
            int i11 = this.f30119c;
            for (int i12 = 0; i12 < i11; i12++) {
                Object objG2 = g(i12);
                Object objJ2 = j(i12);
                Object obj3 = ((Map) obj).get(objG2);
                if (objJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objG2)) {
                        return false;
                    }
                } else if (!objJ2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int f() {
        int i4 = this.f30119c;
        if (i4 == 0) {
            return -1;
        }
        int iA = r.a.a(i4, 0, this.f30117a);
        if (iA < 0 || this.f30118b[iA << 1] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i4 && this.f30117a[i10] == 0) {
            if (this.f30118b[i10 << 1] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f30117a[i11] == 0; i11--) {
            if (this.f30118b[i11 << 1] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final Object g(int i4) {
        boolean z2 = false;
        if (i4 >= 0 && i4 < this.f30119c) {
            z2 = true;
        }
        if (z2) {
            return this.f30118b[i4 << 1];
        }
        r.a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public Object get(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return this.f30118b[(iE << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f30118b[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i4) {
        int i10;
        if (i4 < 0 || i4 >= (i10 = this.f30119c)) {
            r.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        Object[] objArr = this.f30118b;
        int i11 = i4 << 1;
        Object obj = objArr[i11 + 1];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i12 = i10 - 1;
        int[] iArr = this.f30117a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i4 < i12) {
                int i13 = i4 + 1;
                wf.l.x(i4, i13, i10, iArr, iArr);
                Object[] objArr2 = this.f30118b;
                wf.l.y(i11, i13 << 1, i10 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f30118b;
            int i14 = i12 << 1;
            objArr3[i14] = null;
            objArr3[i14 + 1] = null;
        } else {
            int i15 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i15);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            this.f30117a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30118b, i15 << 1);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30118b = objArrCopyOf;
            if (i10 != this.f30119c) {
                throw new ConcurrentModificationException();
            }
            if (i4 > 0) {
                wf.l.x(0, 0, i4, iArr, this.f30117a);
                wf.l.y(0, 0, i11, objArr, this.f30118b);
            }
            if (i4 < i12) {
                int i16 = i4 + 1;
                wf.l.x(i4, i16, i10, iArr, this.f30117a);
                wf.l.y(i11, i16 << 1, i10 << 1, objArr, this.f30118b);
            }
        }
        if (i10 != this.f30119c) {
            throw new ConcurrentModificationException();
        }
        this.f30119c = i12;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f30117a;
        Object[] objArr = this.f30118b;
        int i4 = this.f30119c;
        int i10 = 1;
        int i11 = 0;
        int iHashCode = 0;
        while (i11 < i4) {
            Object obj = objArr[i10];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i4, Object obj) {
        boolean z2 = false;
        if (i4 >= 0 && i4 < this.f30119c) {
            z2 = true;
        }
        if (!z2) {
            r.a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        int i10 = (i4 << 1) + 1;
        Object[] objArr = this.f30118b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.f30119c <= 0;
    }

    public final Object j(int i4) {
        boolean z2 = false;
        if (i4 >= 0 && i4 < this.f30119c) {
            z2 = true;
        }
        if (z2) {
            return this.f30118b[(i4 << 1) + 1];
        }
        r.a.c("Expected index to be within 0..size()-1, but was " + i4);
        throw null;
    }

    public final Object put(Object obj, Object obj2) {
        int i4 = this.f30119c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iD = obj != null ? d(iHashCode, obj) : f();
        if (iD >= 0) {
            int i10 = (iD << 1) + 1;
            Object[] objArr = this.f30118b;
            Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        int i11 = ~iD;
        int[] iArr = this.f30117a;
        if (i4 >= iArr.length) {
            int i12 = 8;
            if (i4 >= 8) {
                i12 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i12 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
            this.f30117a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f30118b, i12 << 1);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            this.f30118b = objArrCopyOf;
            if (i4 != this.f30119c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i4) {
            int[] iArr2 = this.f30117a;
            int i13 = i11 + 1;
            wf.l.x(i13, i11, i4, iArr2, iArr2);
            Object[] objArr2 = this.f30118b;
            wf.l.y(i13 << 1, i11 << 1, this.f30119c << 1, objArr2, objArr2);
        }
        int i14 = this.f30119c;
        if (i4 == i14) {
            int[] iArr3 = this.f30117a;
            if (i11 < iArr3.length) {
                iArr3[i11] = iHashCode;
                Object[] objArr3 = this.f30118b;
                int i15 = i11 << 1;
                objArr3[i15] = obj;
                objArr3[i15 + 1] = obj2;
                this.f30119c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return h(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f30119c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f30119c * 28);
        sb2.append('{');
        int i4 = this.f30119c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objG = g(i10);
            if (objG != sb2) {
                sb2.append(objG);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objJ = j(i10);
            if (objJ != sb2) {
                sb2.append(objJ);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0 || !kotlin.jvm.internal.m.a(obj2, j(iE))) {
            return false;
        }
        h(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0 || !kotlin.jvm.internal.m.a(obj2, j(iE))) {
            return false;
        }
        i(iE, obj3);
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(u uVar) {
        this(0);
        int i4 = uVar.f30119c;
        c(this.f30119c + i4);
        if (this.f30119c != 0) {
            for (int i10 = 0; i10 < i4; i10++) {
                put(uVar.g(i10), uVar.j(i10));
            }
        } else if (i4 > 0) {
            wf.l.x(0, 0, i4, uVar.f30117a, this.f30117a);
            wf.l.y(0, 0, i4 << 1, uVar.f30118b, this.f30118b);
            this.f30119c = i4;
        }
    }
}
