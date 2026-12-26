package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends m0 implements RandomAccess, o1, g2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f17700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v1 f17701e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f17702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17703c;

    static {
        long[] jArr = new long[0];
        f17700d = jArr;
        f17701e = new v1(jArr, 0, false);
    }

    public v1(long[] jArr, int i4, boolean z2) {
        super(z2);
        this.f17702b = jArr;
        this.f17703c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i4 < 0 || i4 > (i10 = this.f17703c)) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17703c, i4, (byte) 13, "Index:", ", Size:"));
        }
        int i11 = i4 + 1;
        long[] jArr = this.f17702b;
        int length = jArr.length;
        if (i10 < length) {
            System.arraycopy(jArr, i4, jArr, i11, i10 - i4);
        } else {
            long[] jArr2 = new long[com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17702b, 0, jArr2, 0, i4);
            System.arraycopy(this.f17702b, i4, jArr2, i11, this.f17703c - i4);
            this.f17702b = jArr2;
        }
        this.f17702b[i4] = jLongValue;
        this.f17703c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof v1)) {
            return super.addAll(collection);
        }
        v1 v1Var = (v1) collection;
        int i4 = v1Var.f17703c;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f17703c;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        long[] jArr = this.f17702b;
        if (i11 > jArr.length) {
            this.f17702b = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(v1Var.f17702b, 0, this.f17702b, this.f17703c, v1Var.f17703c);
        this.f17703c = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i4) {
        f(i4);
        return this.f17702b[i4];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.p1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final v1 zzg(int i4) {
        if (i4 >= this.f17703c) {
            return new v1(i4 == 0 ? f17700d : Arrays.copyOf(this.f17702b, i4), this.f17703c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void e(long j) {
        a();
        int i4 = this.f17703c;
        int length = this.f17702b.length;
        if (i4 == length) {
            long[] jArr = new long[com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17702b, 0, jArr, 0, this.f17703c);
            this.f17702b = jArr;
        }
        long[] jArr2 = this.f17702b;
        int i10 = this.f17703c;
        this.f17703c = i10 + 1;
        jArr2[i10] = j;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return super.equals(obj);
        }
        v1 v1Var = (v1) obj;
        if (this.f17703c != v1Var.f17703c) {
            return false;
        }
        long[] jArr = v1Var.f17702b;
        for (int i4 = 0; i4 < this.f17703c; i4++) {
            if (this.f17702b[i4] != jArr[i4]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i4) {
        if (i4 < 0 || i4 >= this.f17703c) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17703c, i4, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i4) {
        f(i4);
        return Long.valueOf(this.f17702b[i4]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f17703c; i10++) {
            long j = this.f17702b[i10];
            byte[] bArr = n1.f17471a;
            i4 = (i4 * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i4 = this.f17703c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f17702b[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        a();
        f(i4);
        long[] jArr = this.f17702b;
        long j = jArr[i4];
        int i10 = this.f17703c;
        if (i4 < i10 - 1) {
            System.arraycopy(jArr, i4 + 1, jArr, i4, (i10 - i4) - 1);
        }
        this.f17703c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        a();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f17702b;
        System.arraycopy(jArr, i10, jArr, i4, this.f17703c - i10);
        this.f17703c -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        f(i4);
        long[] jArr = this.f17702b;
        long j = jArr[i4];
        jArr[i4] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17703c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
