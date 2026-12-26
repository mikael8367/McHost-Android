package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.hc;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a3 extends p1 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f17881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a3 f17882e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f17883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17884c;

    static {
        Object[] objArr = new Object[0];
        f17881d = objArr;
        f17882e = new a3(objArr, 0, false);
    }

    public a3(Object[] objArr, int i4, boolean z2) {
        super(z2);
        this.f17883b = objArr;
        this.f17884c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 < 0 || i4 > (i10 = this.f17884c)) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f17884c, ", Size:"));
        }
        int i11 = i4 + 1;
        Object[] objArr = this.f17883b;
        int length = objArr.length;
        if (i10 < length) {
            System.arraycopy(objArr, i4, objArr, i11, i10 - i4);
        } else {
            Object[] objArr2 = new Object[hc.r(length, 3, 2, 1, 10)];
            System.arraycopy(this.f17883b, 0, objArr2, 0, i4);
            System.arraycopy(this.f17883b, i4, objArr2, i11, this.f17884c - i4);
            this.f17883b = objArr2;
        }
        this.f17883b[i4] = obj;
        this.f17884c++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i4) {
        if (i4 < 0 || i4 >= this.f17884c) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index:", i4, this.f17884c, ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        b(i4);
        return this.f17883b[i4];
    }

    @Override // com.google.android.gms.internal.play_billing.p1, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        b(i4);
        Object[] objArr = this.f17883b;
        Object obj = objArr[i4];
        int i10 = this.f17884c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f17884c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        b(i4);
        Object[] objArr = this.f17883b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17884c;
    }

    @Override // com.google.android.gms.internal.play_billing.h2
    public final /* bridge */ /* synthetic */ h2 zzd(int i4) {
        if (i4 >= this.f17884c) {
            return new a3(i4 == 0 ? f17881d : Arrays.copyOf(this.f17883b, i4), this.f17884c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f17884c;
        int length = this.f17883b.length;
        if (i4 == length) {
            this.f17883b = Arrays.copyOf(this.f17883b, hc.r(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f17883b;
        int i10 = this.f17884c;
        this.f17884c = i10 + 1;
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
