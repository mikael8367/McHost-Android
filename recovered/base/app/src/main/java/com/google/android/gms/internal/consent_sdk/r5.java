package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.ads.hc;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r5 extends g5 implements RandomAccess, s5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f16077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r5 f16078e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f16079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16080c;

    static {
        int[] iArr = new int[0];
        f16077d = iArr;
        f16078e = new r5(iArr, 0, false);
    }

    public r5(int[] iArr, int i4, boolean z2) {
        super(z2);
        this.f16079b = iArr;
        this.f16080c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i4 < 0 || i4 > (i10 = this.f16080c)) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f16080c, ", Size:"));
        }
        int i11 = i4 + 1;
        int[] iArr = this.f16079b;
        int length = iArr.length;
        if (i10 < length) {
            System.arraycopy(iArr, i4, iArr, i11, i10 - i4);
        } else {
            int[] iArr2 = new int[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f16079b, 0, iArr2, 0, i4);
            System.arraycopy(this.f16079b, i4, iArr2, i11, this.f16080c - i4);
            this.f16079b = iArr2;
        }
        this.f16079b[i4] = iIntValue;
        this.f16080c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.g5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = u5.f16116a;
        collection.getClass();
        if (!(collection instanceof r5)) {
            return super.addAll(collection);
        }
        r5 r5Var = (r5) collection;
        int i4 = r5Var.f16080c;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f16080c;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        int[] iArr = this.f16079b;
        if (i11 > iArr.length) {
            this.f16079b = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(r5Var.f16079b, 0, this.f16079b, this.f16080c, r5Var.f16080c);
        this.f16080c = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int b(int i4) {
        d(i4);
        return this.f16079b[i4];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i4) {
        if (i4 < 0 || i4 >= this.f16080c) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f16080c, ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.g5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5)) {
            return super.equals(obj);
        }
        r5 r5Var = (r5) obj;
        if (this.f16080c != r5Var.f16080c) {
            return false;
        }
        int[] iArr = r5Var.f16079b;
        for (int i4 = 0; i4 < this.f16080c; i4++) {
            if (this.f16079b[i4] != iArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i4) {
        d(i4);
        return Integer.valueOf(this.f16079b[i4]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.g5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i10 = 0; i10 < this.f16080c; i10++) {
            i4 = (i4 * 31) + this.f16079b[i10];
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f16080c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f16079b[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.g5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        a();
        d(i4);
        int[] iArr = this.f16079b;
        int i10 = iArr[i4];
        int i11 = this.f16080c;
        if (i4 < i11 - 1) {
            System.arraycopy(iArr, i4 + 1, iArr, i4, (i11 - i4) - 1);
        }
        this.f16080c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        a();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f16079b;
        System.arraycopy(iArr, i10, iArr, i4, this.f16080c - i10);
        this.f16080c -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        d(i4);
        int[] iArr = this.f16079b;
        int i10 = iArr[i4];
        iArr[i4] = iIntValue;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16080c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.t5
    public final /* bridge */ /* synthetic */ t5 zzd(int i4) {
        if (i4 >= this.f16080c) {
            return new r5(i4 == 0 ? f16077d : Arrays.copyOf(this.f16079b, i4), this.f16080c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        int i4 = this.f16080c;
        int length = this.f16079b.length;
        if (i4 == length) {
            int[] iArr = new int[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f16079b, 0, iArr, 0, this.f16080c);
            this.f16079b = iArr;
        }
        int[] iArr2 = this.f16079b;
        int i10 = this.f16080c;
        this.f16080c = i10 + 1;
        iArr2[i10] = iIntValue;
        return true;
    }
}
