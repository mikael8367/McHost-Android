package e2;

import f2.d;
import f2.e;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.m;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f20520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f20521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20522c;

    public final Object a(Object obj) {
        int iC = obj == null ? c() : b(obj.hashCode(), obj);
        if (iC >= 0) {
            return this.f20521b[(iC << 1) + 1];
        }
        return null;
    }

    public final int b(int i4, Object obj) {
        int i10;
        int i11 = this.f20522c;
        if (i11 == 0) {
            return -1;
        }
        int[] iArr = this.f20520a;
        int i12 = i11 - 1;
        int i13 = 0;
        while (true) {
            if (i13 > i12) {
                i10 = ~i13;
                break;
            }
            i10 = (i13 + i12) >>> 1;
            int i14 = iArr[i10];
            if (i14 >= i4) {
                if (i14 <= i4) {
                    break;
                }
                i12 = i10 - 1;
            } else {
                i13 = i10 + 1;
            }
        }
        if (i10 < 0 || m.a(obj, this.f20521b[i10 << 1])) {
            return i10;
        }
        int i15 = i10 + 1;
        while (i15 < i11 && this.f20520a[i15] == i4) {
            if (m.a(obj, this.f20521b[i15 << 1])) {
                return i15;
            }
            i15++;
        }
        for (int i16 = i10 - 1; i16 >= 0 && this.f20520a[i16] == i4; i16--) {
            if (m.a(obj, this.f20521b[i16 << 1])) {
                return i16;
            }
        }
        return ~i15;
    }

    public final int c() {
        int i4;
        int i10 = this.f20522c;
        if (i10 == 0) {
            return -1;
        }
        int[] iArr = this.f20520a;
        int i11 = i10 - 1;
        int i12 = 0;
        while (true) {
            if (i12 > i11) {
                i4 = ~i12;
                break;
            }
            i4 = (i12 + i11) >>> 1;
            int i13 = iArr[i4];
            if (i13 >= 0) {
                if (i13 <= 0) {
                    break;
                }
                i11 = i4 - 1;
            } else {
                i12 = i4 + 1;
            }
        }
        if (i4 < 0 || this.f20521b[i4 << 1] == null) {
            return i4;
        }
        int i14 = i4 + 1;
        while (i14 < i10 && this.f20520a[i14] == 0) {
            if (this.f20521b[i14 << 1] == null) {
                return i14;
            }
            i14++;
        }
        for (int i15 = i4 - 1; i15 >= 0 && this.f20520a[i15] == 0; i15--) {
            if (this.f20521b[i15 << 1] == null) {
                return i15;
            }
        }
        return ~i14;
    }

    public final Object d(e eVar, d dVar) {
        int iHashCode;
        int iB;
        int i4 = this.f20522c;
        if (eVar == null) {
            iB = c();
            iHashCode = 0;
        } else {
            iHashCode = eVar.hashCode();
            iB = b(iHashCode, eVar);
        }
        if (iB >= 0) {
            int i10 = (iB << 1) + 1;
            Object[] objArr = this.f20521b;
            Object obj = objArr[i10];
            objArr[i10] = dVar;
            return obj;
        }
        int i11 = ~iB;
        int[] iArr = this.f20520a;
        if (i4 >= iArr.length) {
            int i12 = 8;
            if (i4 >= 8) {
                i12 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i12 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
            m.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f20520a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f20521b, i12 << 1);
            m.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f20521b = objArrCopyOf;
            if (i4 != this.f20522c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i4) {
            int[] iArr2 = this.f20520a;
            int i13 = i11 + 1;
            l.x(i13, i11, i4, iArr2, iArr2);
            Object[] objArr2 = this.f20521b;
            l.y(i13 << 1, i11 << 1, this.f20522c << 1, objArr2, objArr2);
        }
        int i14 = this.f20522c;
        if (i4 == i14) {
            int[] iArr3 = this.f20520a;
            if (i11 < iArr3.length) {
                iArr3[i11] = iHashCode;
                Object[] objArr3 = this.f20521b;
                int i15 = i11 << 1;
                objArr3[i15] = eVar;
                objArr3[i15 + 1] = dVar;
                this.f20522c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object obj) {
        int i4;
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c) {
                c cVar = (c) obj;
                int i10 = this.f20522c;
                if (i10 == cVar.f20522c) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        Object[] objArr = this.f20521b;
                        int i12 = i11 << 1;
                        Object obj2 = objArr[i12];
                        Object obj3 = objArr[i12 + 1];
                        Object objA = cVar.a(obj2);
                        if (obj3 == null) {
                            if (objA == null) {
                                if ((obj2 == null ? cVar.c() : cVar.b(obj2.hashCode(), obj2)) >= 0) {
                                }
                            }
                        } else if (obj3.equals(objA)) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Map) && this.f20522c == ((Map) obj).size()) {
                int i13 = this.f20522c;
                for (0; i4 < i13; i4 + 1) {
                    Object[] objArr2 = this.f20521b;
                    int i14 = i4 << 1;
                    Object obj4 = objArr2[i14];
                    Object obj5 = objArr2[i14 + 1];
                    Object obj6 = ((Map) obj).get(obj4);
                    if (obj5 == null) {
                        i4 = (obj6 == null && ((Map) obj).containsKey(obj4)) ? i4 + 1 : 0;
                    } else if (obj5.equals(obj6)) {
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f20520a;
        Object[] objArr = this.f20521b;
        int i4 = this.f20522c;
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

    public final String toString() {
        int i4 = this.f20522c;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i4 * 28);
        sb2.append('{');
        int i10 = this.f20522c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            int i12 = i11 << 1;
            Object obj = this.f20521b[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object obj2 = this.f20521b[i12 + 1];
            if (obj2 != this) {
                sb2.append(obj2);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
