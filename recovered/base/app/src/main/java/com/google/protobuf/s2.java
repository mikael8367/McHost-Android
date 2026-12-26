package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends b implements Internal.LongList, RandomAccess, p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s2 f18573c = new s2(new long[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f18574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18575b;

    public s2() {
        this(new long[10], 0, true);
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18575b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18575b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        long jLongValue = ((Long) obj).longValue();
        ensureIsMutable();
        if (i4 < 0 || i4 > (i10 = this.f18575b)) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18575b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        long[] jArr = this.f18574a;
        if (i10 < jArr.length) {
            System.arraycopy(jArr, i4, jArr, i4 + 1, i10 - i4);
        } else {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i4);
            System.arraycopy(this.f18574a, i4, jArr2, i4 + 1, this.f18575b - i4);
            this.f18574a = jArr2;
        }
        this.f18574a[i4] = jLongValue;
        this.f18575b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof s2)) {
            return super.addAll(collection);
        }
        s2 s2Var = (s2) collection;
        int i4 = s2Var.f18575b;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f18575b;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        long[] jArr = this.f18574a;
        if (i11 > jArr.length) {
            this.f18574a = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(s2Var.f18574a, 0, this.f18574a, this.f18575b, s2Var.f18575b);
        this.f18575b = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public final void addLong(long j) {
        ensureIsMutable();
        int i4 = this.f18575b;
        long[] jArr = this.f18574a;
        if (i4 == jArr.length) {
            long[] jArr2 = new long[((i4 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i4);
            this.f18574a = jArr2;
        }
        long[] jArr3 = this.f18574a;
        int i10 = this.f18575b;
        this.f18575b = i10 + 1;
        jArr3[i10] = j;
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
        if (!(obj instanceof s2)) {
            return super.equals(obj);
        }
        s2 s2Var = (s2) obj;
        if (this.f18575b != s2Var.f18575b) {
            return false;
        }
        long[] jArr = s2Var.f18574a;
        for (int i4 = 0; i4 < this.f18575b; i4++) {
            if (this.f18574a[i4] != jArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return Long.valueOf(getLong(i4));
    }

    @Override // com.google.protobuf.Internal.LongList
    public final long getLong(int i4) {
        a(i4);
        return this.f18574a[i4];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashLong = 1;
        for (int i4 = 0; i4 < this.f18575b; i4++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(this.f18574a[i4]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i4 = this.f18575b;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f18574a[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        long[] jArr = this.f18574a;
        long j = jArr[i4];
        int i10 = this.f18575b;
        if (i4 < i10 - 1) {
            System.arraycopy(jArr, i4 + 1, jArr, i4, (i10 - i4) - 1);
        }
        this.f18575b--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        ensureIsMutable();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f18574a;
        System.arraycopy(jArr, i10, jArr, i4, this.f18575b - i10);
        this.f18575b -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        return Long.valueOf(setLong(i4, ((Long) obj).longValue()));
    }

    @Override // com.google.protobuf.Internal.LongList
    public final long setLong(int i4, long j) {
        ensureIsMutable();
        a(i4);
        long[] jArr = this.f18574a;
        long j10 = jArr[i4];
        jArr[i4] = j;
        return j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18575b;
    }

    public s2(long[] jArr, int i4, boolean z2) {
        super(z2);
        this.f18574a = jArr;
        this.f18575b = i4;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Long> mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18575b) {
            return new s2(Arrays.copyOf(this.f18574a, i4), this.f18575b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLong(((Long) obj).longValue());
        return true;
    }
}
