package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r3 extends b implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r3 f18563c = new r3(new Object[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f18564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18565b;

    public r3(Object[] objArr, int i4, boolean z2) {
        super(z2);
        this.f18564a = objArr;
        this.f18565b = i4;
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18565b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18565b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ensureIsMutable();
        int i4 = this.f18565b;
        Object[] objArr = this.f18564a;
        if (i4 == objArr.length) {
            this.f18564a = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f18564a;
        int i10 = this.f18565b;
        this.f18565b = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        a(i4);
        return this.f18564a[i4];
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18565b) {
            return new r3(Arrays.copyOf(this.f18564a, i4), this.f18565b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        Object[] objArr = this.f18564a;
        Object obj = objArr[i4];
        int i10 = this.f18565b;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f18565b--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        ensureIsMutable();
        a(i4);
        Object[] objArr = this.f18564a;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18565b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        ensureIsMutable();
        if (i4 >= 0 && i4 <= (i10 = this.f18565b)) {
            Object[] objArr = this.f18564a;
            if (i10 < objArr.length) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i10 - i4);
            } else {
                Object[] objArr2 = new Object[((i10 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(this.f18564a, i4, objArr2, i4 + 1, this.f18565b - i4);
                this.f18564a = objArr2;
            }
            this.f18564a[i4] = obj;
            this.f18565b++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
        sbD.append(this.f18565b);
        throw new IndexOutOfBoundsException(sbD.toString());
    }
}
