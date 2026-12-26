package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends b implements Internal.DoubleList, RandomAccess, p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f18680c = new z0(new double[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f18681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18682b;

    public z0(double[] dArr, int i4, boolean z2) {
        super(z2);
        this.f18681a = dArr;
        this.f18682b = i4;
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18682b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18682b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        double dDoubleValue = ((Double) obj).doubleValue();
        ensureIsMutable();
        if (i4 < 0 || i4 > (i10 = this.f18682b)) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18682b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        double[] dArr = this.f18681a;
        if (i10 < dArr.length) {
            System.arraycopy(dArr, i4, dArr, i4 + 1, i10 - i4);
        } else {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i4);
            System.arraycopy(this.f18681a, i4, dArr2, i4 + 1, this.f18682b - i4);
            this.f18681a = dArr2;
        }
        this.f18681a[i4] = dDoubleValue;
        this.f18682b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof z0)) {
            return super.addAll(collection);
        }
        z0 z0Var = (z0) collection;
        int i4 = z0Var.f18682b;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f18682b;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        double[] dArr = this.f18681a;
        if (i11 > dArr.length) {
            this.f18681a = Arrays.copyOf(dArr, i11);
        }
        System.arraycopy(z0Var.f18681a, 0, this.f18681a, this.f18682b, z0Var.f18682b);
        this.f18682b = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final void addDouble(double d10) {
        ensureIsMutable();
        int i4 = this.f18682b;
        double[] dArr = this.f18681a;
        if (i4 == dArr.length) {
            double[] dArr2 = new double[((i4 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i4);
            this.f18681a = dArr2;
        }
        double[] dArr3 = this.f18681a;
        int i10 = this.f18682b;
        this.f18682b = i10 + 1;
        dArr3[i10] = d10;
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
        if (!(obj instanceof z0)) {
            return super.equals(obj);
        }
        z0 z0Var = (z0) obj;
        if (this.f18682b != z0Var.f18682b) {
            return false;
        }
        double[] dArr = z0Var.f18681a;
        for (int i4 = 0; i4 < this.f18682b; i4++) {
            if (Double.doubleToLongBits(this.f18681a[i4]) != Double.doubleToLongBits(dArr[i4])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return Double.valueOf(getDouble(i4));
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final double getDouble(int i4) {
        a(i4);
        return this.f18681a[i4];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashLong = 1;
        for (int i4 = 0; i4 < this.f18682b; i4++) {
            iHashLong = (iHashLong * 31) + Internal.hashLong(Double.doubleToLongBits(this.f18681a[i4]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i4 = this.f18682b;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f18681a[i10] == dDoubleValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        double[] dArr = this.f18681a;
        double d10 = dArr[i4];
        int i10 = this.f18682b;
        if (i4 < i10 - 1) {
            System.arraycopy(dArr, i4 + 1, dArr, i4, (i10 - i4) - 1);
        }
        this.f18682b--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        ensureIsMutable();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f18681a;
        System.arraycopy(dArr, i10, dArr, i4, this.f18682b - i10);
        this.f18682b -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        return Double.valueOf(setDouble(i4, ((Double) obj).doubleValue()));
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public final double setDouble(int i4, double d10) {
        ensureIsMutable();
        a(i4);
        double[] dArr = this.f18681a;
        double d11 = dArr[i4];
        dArr[i4] = d10;
        return d11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18682b;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Double> mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18682b) {
            return new z0(Arrays.copyOf(this.f18681a, i4), this.f18682b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addDouble(((Double) obj).doubleValue());
        return true;
    }
}
