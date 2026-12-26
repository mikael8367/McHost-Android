package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p61 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f11543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11545c;

    public p61(int i4) {
        r41.w(i4, "initialCapacity");
        this.f11543a = new Object[i4];
        this.f11544b = 0;
    }

    public static int d(int i4, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i10 <= i4) {
            return i4;
        }
        int i11 = i4 + (i4 >> 1) + 1;
        if (i11 < i10) {
            int iHighestOneBit = Integer.highestOneBit(i10 - 1);
            i11 = iHighestOneBit + iHighestOneBit;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    public final void a(Object obj) {
        obj.getClass();
        e(1);
        Object[] objArr = this.f11543a;
        int i4 = this.f11544b;
        this.f11544b = i4 + 1;
        objArr[i4] = obj;
    }

    public final void b(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            e(collection.size());
            if (collection instanceof q61) {
                this.f11544b = ((q61) collection).h(this.f11543a, this.f11544b);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public abstract p61 c(Object obj);

    public final void e(int i4) {
        int length = this.f11543a.length;
        int iD = d(length, this.f11544b + i4);
        if (iD > length || this.f11545c) {
            this.f11543a = Arrays.copyOf(this.f11543a, iD);
            this.f11545c = false;
        }
    }
}
