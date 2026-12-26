package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eq1 extends io1 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f7699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final eq1 f7700e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f7701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7702c;

    static {
        Object[] objArr = new Object[0];
        f7699d = objArr;
        f7700e = new eq1(objArr, 0, false);
    }

    public eq1(Object[] objArr, int i4, boolean z2) {
        super(z2);
        this.f7701b = objArr;
        this.f7702c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 < 0 || i4 > (i10 = this.f7702c)) {
            throw new IndexOutOfBoundsException(d(i4));
        }
        int i11 = i4 + 1;
        Object[] objArr = this.f7701b;
        int length = objArr.length;
        if (i10 < length) {
            System.arraycopy(objArr, i4, objArr, i11, i10 - i4);
        } else {
            Object[] objArr2 = new Object[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f7701b, 0, objArr2, 0, i4);
            System.arraycopy(this.f7701b, i4, objArr2, i11, this.f7702c - i4);
            this.f7701b = objArr2;
        }
        this.f7701b[i4] = obj;
        this.f7702c++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i4) {
        if (i4 < 0 || i4 >= this.f7702c) {
            throw new IndexOutOfBoundsException(d(i4));
        }
    }

    public final String d(int i4) {
        int i10 = this.f7702c;
        return x8.b.b(new StringBuilder(String.valueOf(i4).length() + 13 + String.valueOf(i10).length()), "Index:", i4, ", Size:", i10);
    }

    @Override // com.google.android.gms.internal.ads.io1, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i4 = this.f7702c;
        if (i4 != list.size()) {
            return false;
        }
        if (!(obj instanceof eq1)) {
            for (int i10 = 0; i10 < i4; i10++) {
                if (!this.f7701b[i10].equals(list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        eq1 eq1Var = (eq1) obj;
        for (int i11 = 0; i11 < i4; i11++) {
            if (!this.f7701b[i11].equals(eq1Var.f7701b[i11])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        b(i4);
        return this.f7701b[i4];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = this.f7702c;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode = (iHashCode * 31) + this.f7701b[i10].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.io1, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        b(i4);
        Object[] objArr = this.f7701b;
        Object obj = objArr[i4];
        int i10 = this.f7702c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f7702c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        b(i4);
        Object[] objArr = this.f7701b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7702c;
    }

    @Override // com.google.android.gms.internal.ads.mp1
    public final /* bridge */ /* synthetic */ mp1 zzh(int i4) {
        if (i4 >= this.f7702c) {
            return new eq1(i4 == 0 ? f7699d : Arrays.copyOf(this.f7701b, i4), this.f7702c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f7702c;
        int length = this.f7701b.length;
        if (i4 == length) {
            this.f7701b = Arrays.copyOf(this.f7701b, hc.r(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f7701b;
        int i10 = this.f7702c;
        this.f7702c = i10 + 1;
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
