package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mq1 extends AbstractMap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c1 f10677d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10676c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f10674a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10675b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f10678e = true;

    public final kq1 a() {
        d();
        if (this.f10675b <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        com.google.android.recaptcha.internal.a.s(this.f10674a[0]);
        return null;
    }

    public final void c(int i4) {
        int length;
        Object[] objArr = this.f10674a;
        if (objArr == null || (length = objArr.length) == 0) {
            this.f10674a = new Object[Math.max(16, i4)];
            return;
        }
        if (i4 > length) {
            if (!this.f10678e) {
                d();
                if (i4 <= this.f10674a.length) {
                    return;
                }
            }
            Object[] objArr2 = this.f10674a;
            int length2 = objArr2.length;
            int i10 = length2 + (length2 >> 1);
            if (i10 - i4 >= 0) {
                i4 = i10;
            }
            if ((-2147483639) + i4 > 0) {
                i4 = 2147483639;
            }
            this.f10674a = Arrays.copyOf(objArr2, i4);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (this.f10675b != 0) {
            this.f10674a = null;
            this.f10675b = 0;
            this.f10678e = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        d();
        e();
        return false;
    }

    public final void d() {
        if (this.f10676c || this.f10678e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f10678e) {
                    return;
                }
                int i4 = this.f10675b;
                if (i4 <= 1) {
                    return;
                }
                int i10 = 0;
                Arrays.sort(this.f10674a, 0, i4);
                int i11 = 0;
                while (true) {
                    int i12 = this.f10675b;
                    if (i10 >= i12) {
                        if (i11 < i12) {
                            this.f10675b = i11;
                            Object[] objArr = this.f10674a;
                            Arrays.fill(objArr, i11, objArr.length, (Object) null);
                        }
                        this.f10678e = true;
                        return;
                    }
                    Object[] objArr2 = this.f10674a;
                    com.google.android.recaptcha.internal.a.s(objArr2[i10]);
                    if (i11 > 0) {
                        com.google.android.recaptcha.internal.a.s(objArr2[i11 - 1]);
                        throw null;
                    }
                    objArr2[i11] = null;
                    i11++;
                    i10++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        int i4 = this.f10675b - 1;
        if (i4 < 0) {
            return;
        }
        com.google.android.recaptcha.internal.a.s(this.f10674a[i4 >>> 1]);
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        d();
        if (this.f10677d == null) {
            this.f10677d = new androidx.datastore.preferences.protobuf.c1(this, 1);
        }
        return this.f10677d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq1)) {
            return super.equals(obj);
        }
        mq1 mq1Var = (mq1) obj;
        d();
        int i4 = this.f10675b;
        mq1Var.d();
        if (i4 != mq1Var.f10675b) {
            return false;
        }
        Object[] objArr = this.f10674a;
        Object[] objArr2 = mq1Var.f10674a;
        for (int i10 = 0; i10 < i4; i10++) {
            if (!objArr[i10].equals(objArr2[i10])) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        if (this.f10676c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        d();
        e();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        d();
        int i4 = this.f10675b;
        int iHashCode = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode += this.f10674a[i10].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f10675b == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        f();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        f();
        if (map instanceof mq1) {
            mq1 mq1Var = (mq1) map;
            c(this.f10675b + mq1Var.f10675b);
            int i4 = this.f10675b;
            if (i4 < mq1Var.f10675b + i4) {
                throw s.f0.k(mq1Var.f10674a[0]);
            }
            return;
        }
        c(map.size() + this.f10675b);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            entry.getValue();
            f();
            throw null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        f();
        d();
        if (obj != null) {
            throw new ClassCastException();
        }
        e();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        return this.f10675b;
    }
}
