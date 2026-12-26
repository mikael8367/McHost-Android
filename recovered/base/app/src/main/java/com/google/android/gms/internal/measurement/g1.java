package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends m0 implements RandomAccess, k1, g2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f17210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g1 f17211e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17213c;

    static {
        int[] iArr = new int[0];
        f17210d = iArr;
        f17211e = new g1(iArr, 0, false);
    }

    public g1(int[] iArr, int i4, boolean z2) {
        super(z2);
        this.f17212b = iArr;
        this.f17213c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i4 < 0 || i4 > (i10 = this.f17213c)) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17213c, i4, (byte) 13, "Index:", ", Size:"));
        }
        int i11 = i4 + 1;
        int[] iArr = this.f17212b;
        int length = iArr.length;
        if (i10 < length) {
            System.arraycopy(iArr, i4, iArr, i11, i10 - i4);
        } else {
            int[] iArr2 = new int[com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17212b, 0, iArr2, 0, i4);
            System.arraycopy(this.f17212b, i4, iArr2, i11, this.f17213c - i4);
            this.f17212b = iArr2;
        }
        this.f17212b[i4] = iIntValue;
        this.f17213c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof g1)) {
            return super.addAll(collection);
        }
        g1 g1Var = (g1) collection;
        int i4 = g1Var.f17213c;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f17213c;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        int[] iArr = this.f17212b;
        if (i11 > iArr.length) {
            this.f17212b = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(g1Var.f17212b, 0, this.f17212b, this.f17213c, g1Var.f17213c);
        this.f17213c = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g1 zzg(int i4) {
        if (i4 >= this.f17213c) {
            return new g1(i4 == 0 ? f17210d : Arrays.copyOf(this.f17212b, i4), this.f17213c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i4) {
        e(i4);
        return this.f17212b[i4];
    }

    public final void e(int i4) {
        if (i4 < 0 || i4 >= this.f17213c) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17213c, i4, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return super.equals(obj);
        }
        g1 g1Var = (g1) obj;
        if (this.f17213c != g1Var.f17213c) {
            return false;
        }
        int[] iArr = g1Var.f17212b;
        for (int i4 = 0; i4 < this.f17213c; i4++) {
            if (this.f17212b[i4] != iArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i4) {
        e(i4);
        return Integer.valueOf(this.f17212b[i4]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f17213c; i10++) {
            i4 = (i4 * 31) + this.f17212b[i10];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f17213c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f17212b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        a();
        e(i4);
        int[] iArr = this.f17212b;
        int i10 = iArr[i4];
        int i11 = this.f17213c;
        if (i4 < i11 - 1) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, (i11 - i4) - 1);
        }
        this.f17213c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        a();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f17212b;
        System.arraycopy(iArr, i10, iArr, i4, this.f17213c - i10);
        this.f17213c -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        e(i4);
        int[] iArr = this.f17212b;
        int i10 = iArr[i4];
        iArr[i4] = iIntValue;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17213c;
    }

    public final void zzh(int i4) {
        a();
        int i10 = this.f17213c;
        int length = this.f17212b.length;
        if (i10 == length) {
            int[] iArr = new int[com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17212b, 0, iArr, 0, this.f17213c);
            this.f17212b = iArr;
        }
        int[] iArr2 = this.f17212b;
        int i11 = this.f17213c;
        this.f17213c = i11 + 1;
        iArr2[i11] = i4;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Integer) obj).intValue());
        return true;
    }
}
