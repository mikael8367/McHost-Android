package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i2 extends m0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f17311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i2 f17312e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f17313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17314c;

    static {
        Object[] objArr = new Object[0];
        f17311d = objArr;
        f17312e = new i2(objArr, 0, false);
    }

    public i2(Object[] objArr, int i4, boolean z2) {
        super(z2);
        this.f17313b = objArr;
        this.f17314c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 < 0 || i4 > (i10 = this.f17314c)) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17314c, i4, (byte) 13, "Index:", ", Size:"));
        }
        int i11 = i4 + 1;
        Object[] objArr = this.f17313b;
        int length = objArr.length;
        if (i10 < length) {
            System.arraycopy(objArr, i4, objArr, i11, i10 - i4);
        } else {
            Object[] objArr2 = new Object[com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17313b, 0, objArr2, 0, i4);
            System.arraycopy(this.f17313b, i4, objArr2, i11, this.f17314c - i4);
            this.f17313b = objArr2;
        }
        this.f17313b[i4] = obj;
        this.f17314c++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i4) {
        if (i4 < 0 || i4 >= this.f17314c) {
            throw new IndexOutOfBoundsException(ko1.a(this.f17314c, i4, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i4 = this.f17314c;
        if (i4 != list.size()) {
            return false;
        }
        if (!(obj instanceof i2)) {
            for (int i10 = 0; i10 < i4; i10++) {
                if (!this.f17313b[i10].equals(list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        i2 i2Var = (i2) obj;
        for (int i11 = 0; i11 < i4; i11++) {
            if (!this.f17313b[i11].equals(i2Var.f17313b[i11])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        b(i4);
        return this.f17313b[i4];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = this.f17314c;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode = (iHashCode * 31) + this.f17313b[i10].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.m0, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        b(i4);
        Object[] objArr = this.f17313b;
        Object obj = objArr[i4];
        int i10 = this.f17314c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f17314c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        b(i4);
        Object[] objArr = this.f17313b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17314c;
    }

    @Override // com.google.android.gms.internal.measurement.p1
    public final /* bridge */ /* synthetic */ p1 zzg(int i4) {
        if (i4 >= this.f17314c) {
            return new i2(i4 == 0 ? f17311d : Arrays.copyOf(this.f17313b, i4), this.f17314c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f17314c;
        int length = this.f17313b.length;
        if (i4 == length) {
            this.f17313b = Arrays.copyOf(this.f17313b, com.google.android.gms.internal.ads.hc.r(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f17313b;
        int i10 = this.f17314c;
        this.f17314c = i10 + 1;
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
