package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 extends b implements Internal.IntList, RandomAccess, p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f2 f18458c = new f2(new int[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f18459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18460b;

    public f2() {
        this(new int[10], 0, true);
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18460b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18460b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        int iIntValue = ((Integer) obj).intValue();
        ensureIsMutable();
        if (i4 < 0 || i4 > (i10 = this.f18460b)) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18460b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        int[] iArr = this.f18459a;
        if (i10 < iArr.length) {
            System.arraycopy(iArr, i4, iArr, i4 + 1, i10 - i4);
        } else {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            System.arraycopy(this.f18459a, i4, iArr2, i4 + 1, this.f18460b - i4);
            this.f18459a = iArr2;
        }
        this.f18459a[i4] = iIntValue;
        this.f18460b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof f2)) {
            return super.addAll(collection);
        }
        f2 f2Var = (f2) collection;
        int i4 = f2Var.f18460b;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f18460b;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        int[] iArr = this.f18459a;
        if (i11 > iArr.length) {
            this.f18459a = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(f2Var.f18459a, 0, this.f18459a, this.f18460b, f2Var.f18460b);
        this.f18460b = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public final void addInt(int i4) {
        ensureIsMutable();
        int i10 = this.f18460b;
        int[] iArr = this.f18459a;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f18459a = iArr2;
        }
        int[] iArr3 = this.f18459a;
        int i11 = this.f18460b;
        this.f18460b = i11 + 1;
        iArr3[i11] = i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return super.equals(obj);
        }
        f2 f2Var = (f2) obj;
        if (this.f18460b != f2Var.f18460b) {
            return false;
        }
        int[] iArr = f2Var.f18459a;
        for (int i4 = 0; i4 < this.f18460b; i4++) {
            if (this.f18459a[i4] != iArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return Integer.valueOf(getInt(i4));
    }

    @Override // com.google.protobuf.Internal.IntList
    public final int getInt(int i4) {
        a(i4);
        return this.f18459a[i4];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f18460b; i10++) {
            i4 = (i4 * 31) + this.f18459a[i10];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f18460b;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f18459a[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        int[] iArr = this.f18459a;
        int i10 = iArr[i4];
        int i11 = this.f18460b;
        if (i4 < i11 - 1) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, (i11 - i4) - 1);
        }
        this.f18460b--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        ensureIsMutable();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f18459a;
        System.arraycopy(iArr, i10, iArr, i4, this.f18460b - i10);
        this.f18460b -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        return Integer.valueOf(setInt(i4, ((Integer) obj).intValue()));
    }

    @Override // com.google.protobuf.Internal.IntList
    public final int setInt(int i4, int i10) {
        ensureIsMutable();
        a(i4);
        int[] iArr = this.f18459a;
        int i11 = iArr[i4];
        iArr[i4] = i10;
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18460b;
    }

    public f2(int[] iArr, int i4, boolean z2) {
        super(z2);
        this.f18459a = iArr;
        this.f18460b = i4;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Integer> mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18460b) {
            return new f2(Arrays.copyOf(this.f18459a, i4), this.f18460b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addInt(((Integer) obj).intValue());
        return true;
    }
}
