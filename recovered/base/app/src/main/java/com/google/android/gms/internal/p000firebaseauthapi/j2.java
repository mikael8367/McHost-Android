package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import com.google.android.recaptcha.internal.a;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j2 extends d1 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f16530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j2 f16531e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f16532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16533c;

    static {
        Object[] objArr = new Object[0];
        f16530d = objArr;
        f16531e = new j2(objArr, 0, false);
    }

    public j2(Object[] objArr, int i4, boolean z2) {
        this.f16302a = z2;
        this.f16532b = objArr;
        this.f16533c = i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        a();
        if (i4 < 0 || i4 > (i10 = this.f16533c)) {
            throw new IndexOutOfBoundsException(a.k("Index:", i4, this.f16533c, ", Size:"));
        }
        Object[] objArr = this.f16532b;
        if (i10 < objArr.length) {
            System.arraycopy(objArr, i4, objArr, i4 + 1, i10 - i4);
        } else {
            Object[] objArr2 = new Object[hc.r(objArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f16532b, 0, objArr2, 0, i4);
            System.arraycopy(this.f16532b, i4, objArr2, i4 + 1, this.f16533c - i4);
            this.f16532b = objArr2;
        }
        this.f16532b[i4] = obj;
        this.f16533c++;
        ((AbstractList) this).modCount++;
    }

    public final /* synthetic */ j2 b(int i4) {
        if (i4 >= this.f16533c) {
            return new j2(i4 == 0 ? f16530d : Arrays.copyOf(this.f16532b, i4), this.f16533c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void d(int i4) {
        if (i4 < 0 || i4 >= this.f16533c) {
            throw new IndexOutOfBoundsException(a.k("Index:", i4, this.f16533c, ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d1, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i4 = this.f16533c;
        if (i4 != list.size()) {
            return false;
        }
        if (!(obj instanceof j2)) {
            for (int i10 = 0; i10 < i4; i10++) {
                if (!this.f16532b[i10].equals(list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        j2 j2Var = (j2) obj;
        for (int i11 = 0; i11 < i4; i11++) {
            if (!this.f16532b[i11].equals(j2Var.f16532b[i11])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        d(i4);
        return this.f16532b[i4];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = this.f16533c;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode = (iHashCode * 31) + this.f16532b[i10].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d1, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        d(i4);
        Object[] objArr = this.f16532b;
        Object obj = objArr[i4];
        int i10 = this.f16533c;
        if (i4 < i10 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i10 - i4) - 1);
        }
        this.f16533c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        d(i4);
        Object[] objArr = this.f16532b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16533c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f16533c;
        Object[] objArr = this.f16532b;
        if (i4 == objArr.length) {
            this.f16532b = Arrays.copyOf(this.f16532b, hc.r(objArr.length, 3, 2, 1, 10));
        }
        Object[] objArr2 = this.f16532b;
        int i10 = this.f16533c;
        this.f16533c = i10 + 1;
        objArr2[i10] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
