package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.ads.hc;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i6 extends g5 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f15974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i6 f15975e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f15976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15977c;

    static {
        Object[] objArr = new Object[0];
        f15974d = objArr;
        f15975e = new i6(objArr, 0, false);
    }

    public i6(Object[] objArr, int i4, boolean z2) {
        super(z2);
        this.f15976b = objArr;
        this.f15977c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 < 0 || i4 > (i10 = this.f15977c)) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f15977c, ", Size:"));
        }
        int i11 = i4 + 1;
        Object[] objArr = this.f15976b;
        int length = objArr.length;
        if (i10 < length) {
            System.arraycopy(objArr, i4, objArr, i11, i10 - i4);
        } else {
            Object[] objArr2 = new Object[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f15976b, 0, objArr2, 0, i4);
            System.arraycopy(this.f15976b, i4, objArr2, i11, this.f15977c - i4);
            this.f15976b = objArr2;
        }
        this.f15976b[i4] = obj;
        this.f15977c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        zzh(i4);
        return this.f15976b[i4];
    }

    @Override // com.google.android.gms.internal.consent_sdk.g5, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        zzh(i4);
        Object[] objArr = this.f15976b;
        Object obj = objArr[i4];
        int i10 = this.f15977c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f15977c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        zzh(i4);
        Object[] objArr = this.f15976b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15977c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.t5
    public final /* bridge */ /* synthetic */ t5 zzd(int i4) {
        if (i4 >= this.f15977c) {
            return new i6(i4 == 0 ? f15974d : Arrays.copyOf(this.f15976b, i4), this.f15977c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zzh(int i4) {
        if (i4 < 0 || i4 >= this.f15977c) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f15977c, ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f15977c;
        int length = this.f15976b.length;
        if (i4 == length) {
            this.f15976b = Arrays.copyOf(this.f15976b, hc.r(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f15976b;
        int i10 = this.f15977c;
        this.f15977c = i10 + 1;
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
