package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends b implements Internal.BooleanList, RandomAccess, p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f18492c = new j(new boolean[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f18493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18494b;

    public j(boolean[] zArr, int i4, boolean z2) {
        super(z2);
        this.f18493a = zArr;
        this.f18494b = i4;
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18494b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18494b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ensureIsMutable();
        if (i4 < 0 || i4 > (i10 = this.f18494b)) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18494b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        boolean[] zArr = this.f18493a;
        if (i10 < zArr.length) {
            System.arraycopy(zArr, i4, zArr, i4 + 1, i10 - i4);
        } else {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i4);
            System.arraycopy(this.f18493a, i4, zArr2, i4 + 1, this.f18494b - i4);
            this.f18493a = zArr2;
        }
        this.f18493a[i4] = zBooleanValue;
        this.f18494b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof j)) {
            return super.addAll(collection);
        }
        j jVar = (j) collection;
        int i4 = jVar.f18494b;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f18494b;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        boolean[] zArr = this.f18493a;
        if (i11 > zArr.length) {
            this.f18493a = Arrays.copyOf(zArr, i11);
        }
        System.arraycopy(jVar.f18493a, 0, this.f18493a, this.f18494b, jVar.f18494b);
        this.f18494b = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final void addBoolean(boolean z2) {
        ensureIsMutable();
        int i4 = this.f18494b;
        boolean[] zArr = this.f18493a;
        if (i4 == zArr.length) {
            boolean[] zArr2 = new boolean[((i4 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i4);
            this.f18493a = zArr2;
        }
        boolean[] zArr3 = this.f18493a;
        int i10 = this.f18494b;
        this.f18494b = i10 + 1;
        zArr3[i10] = z2;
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
        if (!(obj instanceof j)) {
            return super.equals(obj);
        }
        j jVar = (j) obj;
        if (this.f18494b != jVar.f18494b) {
            return false;
        }
        boolean[] zArr = jVar.f18493a;
        for (int i4 = 0; i4 < this.f18494b; i4++) {
            if (this.f18493a[i4] != zArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return Boolean.valueOf(getBoolean(i4));
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final boolean getBoolean(int i4) {
        a(i4);
        return this.f18493a[i4];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashBoolean = 1;
        for (int i4 = 0; i4 < this.f18494b; i4++) {
            iHashBoolean = (iHashBoolean * 31) + Internal.hashBoolean(this.f18493a[i4]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i4 = this.f18494b;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f18493a[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        boolean[] zArr = this.f18493a;
        boolean z2 = zArr[i4];
        int i10 = this.f18494b;
        if (i4 < i10 - 1) {
            System.arraycopy(zArr, i4 + 1, zArr, i4, (i10 - i4) - 1);
        }
        this.f18494b--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        ensureIsMutable();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f18493a;
        System.arraycopy(zArr, i10, zArr, i4, this.f18494b - i10);
        this.f18494b -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        return Boolean.valueOf(setBoolean(i4, ((Boolean) obj).booleanValue()));
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public final boolean setBoolean(int i4, boolean z2) {
        ensureIsMutable();
        a(i4);
        boolean[] zArr = this.f18493a;
        boolean z8 = zArr[i4];
        zArr[i4] = z2;
        return z8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18494b;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Boolean> mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18494b) {
            return new j(Arrays.copyOf(this.f18493a, i4), this.f18494b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addBoolean(((Boolean) obj).booleanValue());
        return true;
    }
}
