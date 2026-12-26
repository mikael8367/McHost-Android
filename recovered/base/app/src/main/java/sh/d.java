package sh;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.p0 f32228a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32230c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[][] f32229b = new b[16][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32231d = (int) Math.floor(((double) 16) * 0.75d);

    public d(androidx.room.p0 p0Var) {
        this.f32228a = p0Var;
    }

    public final boolean a(b bVar) {
        if (bVar != null) {
            Object[] objArr = this.f32229b[b(bVar)];
            Object obj = null;
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if (obj2 == null) {
                        break;
                    }
                    if (this.f32228a.f(obj2, bVar)) {
                        obj = obj2;
                        break;
                    }
                }
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return d(obj) == obj;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        boolean z2 = false;
        for (Object obj : collection) {
            if (d(obj) != obj) {
                z2 = true;
            }
        }
        return z2;
    }

    public final int b(Object obj) {
        return this.f32228a.i(obj) & (this.f32229b.length - 1);
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f32230c = 0;
        this.f32229b = new b[16][];
        this.f32231d = (int) Math.floor(((double) 16) * 0.75d);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return a(!(obj instanceof b) ? null : (b) obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        if (!(collection instanceof d)) {
            for (Object obj : collection) {
                if (!a(!(obj instanceof b) ? null : (b) obj)) {
                }
            }
            return true;
        }
        for (Object[] objArr : ((d) collection).f32229b) {
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if (obj2 == null) {
                        break;
                    }
                    if (a(!(obj2 instanceof b) ? null : (b) obj2)) {
                    }
                }
            }
        }
        return true;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object obj) {
        Object[] objArrCopyOf;
        if (this.f32230c > this.f32231d) {
            Object[][] objArr = this.f32229b;
            int length = objArr.length * 2;
            Object[][] objArr2 = new b[length][];
            int[] iArr = new int[length];
            this.f32229b = objArr2;
            this.f32231d = (int) (((double) length) * 0.75d);
            for (Object[] objArr3 : objArr) {
                if (objArr3 != null) {
                    for (Object obj2 : objArr3) {
                        if (obj2 == null) {
                            break;
                        }
                        int iB = b(obj2);
                        int i4 = iArr[iB];
                        if (i4 == 0) {
                            objArrCopyOf = new b[2];
                            objArr2[iB] = objArrCopyOf;
                        } else {
                            objArrCopyOf = objArr2[iB];
                            if (i4 == objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length * 2);
                                objArr2[iB] = objArrCopyOf;
                            }
                        }
                        objArrCopyOf[i4] = obj2;
                        iArr[iB] = iArr[iB] + 1;
                    }
                }
            }
        }
        int iB2 = b(obj);
        Object[][] objArr4 = this.f32229b;
        Object[] objArr5 = objArr4[iB2];
        if (objArr5 == null) {
            Object[] objArr6 = new b[2];
            objArr6[0] = obj;
            objArr4[iB2] = objArr6;
            this.f32230c++;
            return obj;
        }
        for (int i10 = 0; i10 < objArr5.length; i10++) {
            Object obj3 = objArr5[i10];
            if (obj3 == null) {
                objArr5[i10] = obj;
                this.f32230c++;
                return obj;
            }
            if (this.f32228a.f(obj3, obj)) {
                return obj3;
            }
        }
        int length2 = objArr5.length;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr5, objArr5.length * 2);
        this.f32229b[iB2] = objArrCopyOf2;
        objArrCopyOf2[length2] = obj;
        this.f32230c++;
        return obj;
    }

    public final boolean e(b bVar) {
        Object obj;
        if (bVar != null) {
            Object[] objArr = this.f32229b[b(bVar)];
            if (objArr != null) {
                for (int i4 = 0; i4 < objArr.length && (obj = objArr[i4]) != null; i4++) {
                    if (this.f32228a.f(obj, bVar)) {
                        System.arraycopy(objArr, i4 + 1, objArr, i4, (objArr.length - i4) - 1);
                        objArr[objArr.length - 1] = null;
                        this.f32230c--;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f32230c != this.f32230c) {
            return false;
        }
        return containsAll(dVar);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int iP = 0;
        for (Object[] objArr : this.f32229b) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj == null) {
                        break;
                    }
                    iP = cf.v.P(iP, this.f32228a.i(obj));
                }
            }
        }
        return cf.v.y(iP, this.f32230c);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f32230c == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.b1(this, toArray());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return e(!(obj instanceof b) ? null : (b) obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        boolean zE = false;
        for (Object obj : collection) {
            zE |= e(!(obj instanceof b) ? null : (b) obj);
        }
        return zE;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Object obj;
        int i4 = 0;
        for (Object[] objArr : this.f32229b) {
            if (objArr != null) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < objArr.length && (obj = objArr[i10]) != null) {
                    if (collection.contains(obj)) {
                        if (i10 != i11) {
                            objArr[i11] = objArr[i10];
                        }
                        i11++;
                        i4++;
                    }
                    i10++;
                }
                i4 += i11;
                while (i11 < i10) {
                    objArr[i11] = null;
                    i11++;
                }
            }
        }
        boolean z2 = i4 != this.f32230c;
        this.f32230c = i4;
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f32230c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        b[] bVarArr = new b[this.f32230c];
        int i4 = 0;
        for (Object[] objArr : this.f32229b) {
            if (objArr != null) {
                int length = objArr.length;
                int i10 = 0;
                while (i10 < length) {
                    Object obj = objArr[i10];
                    if (obj == null) {
                        break;
                    }
                    bVarArr[i4] = obj;
                    i10++;
                    i4++;
                }
            }
        }
        return bVarArr;
    }

    public final String toString() {
        if (this.f32230c == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        boolean z2 = true;
        for (Object[] objArr : this.f32229b) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj == null) {
                        break;
                    }
                    if (z2) {
                        z2 = false;
                    } else {
                        sb2.append(", ");
                    }
                    sb2.append(obj.toString());
                }
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i4 = this.f32230c;
        if (length < i4) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        int i10 = 0;
        for (Object[] objArr2 : this.f32229b) {
            if (objArr2 != null) {
                int length2 = objArr2.length;
                int i11 = 0;
                while (i11 < length2) {
                    Object obj = objArr2[i11];
                    if (obj == null) {
                        break;
                    }
                    objArr[i10] = obj;
                    i11++;
                    i10++;
                }
            }
        }
        return objArr;
    }
}
