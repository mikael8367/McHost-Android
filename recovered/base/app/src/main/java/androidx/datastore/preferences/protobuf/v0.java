package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends b implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f1400d = new v0(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f1401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1402c;

    public v0(Object[] objArr, int i4, boolean z2) {
        this.f1260a = z2;
        this.f1401b = objArr;
        this.f1402c = i4;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f1402c;
        Object[] objArr = this.f1401b;
        if (i4 == objArr.length) {
            this.f1401b = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f1401b;
        int i10 = this.f1402c;
        this.f1402c = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i4) {
        if (i4 < 0 || i4 >= this.f1402c) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f1402c);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    public final v0 d(int i4) {
        if (i4 >= this.f1402c) {
            return new v0(Arrays.copyOf(this.f1401b, i4), this.f1402c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        b(i4);
        return this.f1401b[i4];
    }

    @Override // androidx.datastore.preferences.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        b(i4);
        Object[] objArr = this.f1401b;
        Object obj = objArr[i4];
        int i10 = this.f1402c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f1402c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        b(i4);
        Object[] objArr = this.f1401b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1402c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 >= 0 && i4 <= (i10 = this.f1402c)) {
            Object[] objArr = this.f1401b;
            if (i10 < objArr.length) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i10 - i4);
            } else {
                Object[] objArr2 = new Object[((i10 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(this.f1401b, i4, objArr2, i4 + 1, this.f1402c - i4);
                this.f1401b = objArr2;
            }
            this.f1401b[i4] = obj;
            this.f1402c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
        sbD.append(this.f1402c);
        throw new IndexOutOfBoundsException(sbD.toString());
    }
}
