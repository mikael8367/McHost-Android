package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.hc;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends p1 implements RandomAccess, g2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f17968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d2 f17969e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17971c;

    static {
        int[] iArr = new int[0];
        f17968d = iArr;
        f17969e = new d2(iArr, 0, false);
    }

    public d2(int[] iArr, int i4, boolean z2) {
        super(z2);
        this.f17970b = iArr;
        this.f17971c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i4 < 0 || i4 > (i10 = this.f17971c)) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f17971c, ", Size:"));
        }
        int i11 = i4 + 1;
        int[] iArr = this.f17970b;
        int length = iArr.length;
        if (i10 < length) {
            System.arraycopy(iArr, i4, iArr, i11, i10 - i4);
        } else {
            int[] iArr2 = new int[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17970b, 0, iArr2, 0, i4);
            System.arraycopy(this.f17970b, i4, iArr2, i11, this.f17971c - i4);
            this.f17970b = iArr2;
        }
        this.f17970b[i4] = iIntValue;
        this.f17971c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.p1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = j2.f18014a;
        collection.getClass();
        if (!(collection instanceof d2)) {
            return super.addAll(collection);
        }
        d2 d2Var = (d2) collection;
        int i4 = d2Var.f17971c;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f17971c;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        int[] iArr = this.f17970b;
        if (i11 > iArr.length) {
            this.f17970b = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(d2Var.f17970b, 0, this.f17970b, this.f17971c, d2Var.f17971c);
        this.f17971c = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int b(int i4) {
        e(i4);
        return this.f17970b[i4];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i4) {
        a();
        int i10 = this.f17971c;
        int length = this.f17970b.length;
        if (i10 == length) {
            int[] iArr = new int[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17970b, 0, iArr, 0, this.f17971c);
            this.f17970b = iArr;
        }
        int[] iArr2 = this.f17970b;
        int i11 = this.f17971c;
        this.f17971c = i11 + 1;
        iArr2[i11] = i4;
    }

    public final void e(int i4) {
        if (i4 < 0 || i4 >= this.f17971c) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f17971c, ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return super.equals(obj);
        }
        d2 d2Var = (d2) obj;
        if (this.f17971c != d2Var.f17971c) {
            return false;
        }
        int[] iArr = d2Var.f17970b;
        for (int i4 = 0; i4 < this.f17971c; i4++) {
            if (this.f17970b[i4] != iArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i4) {
        e(i4);
        return Integer.valueOf(this.f17970b[i4]);
    }

    @Override // com.google.android.gms.internal.play_billing.p1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f17971c; i10++) {
            i4 = (i4 * 31) + this.f17970b[i10];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f17971c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f17970b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.p1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        a();
        e(i4);
        int[] iArr = this.f17970b;
        int i10 = iArr[i4];
        int i11 = this.f17971c;
        if (i4 < i11 - 1) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, (i11 - i4) - 1);
        }
        this.f17971c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        a();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f17970b;
        System.arraycopy(iArr, i10, iArr, i4, this.f17971c - i10);
        this.f17971c -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        e(i4);
        int[] iArr = this.f17970b;
        int i10 = iArr[i4];
        iArr[i4] = iIntValue;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17971c;
    }

    @Override // com.google.android.gms.internal.play_billing.h2
    public final /* bridge */ /* synthetic */ h2 zzd(int i4) {
        if (i4 >= this.f17971c) {
            return new d2(i4 == 0 ? f17968d : Arrays.copyOf(this.f17970b, i4), this.f17971c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }
}
