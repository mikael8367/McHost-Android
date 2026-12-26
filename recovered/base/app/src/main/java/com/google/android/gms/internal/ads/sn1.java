package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sn1 extends tn1 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12870a = new ArrayList();

    @Override // com.google.android.gms.internal.ads.tn1
    public final String a() {
        ArrayList arrayList = this.f12870a;
        int size = arrayList.size();
        if (size == 1) {
            return ((tn1) arrayList.get(0)).a();
        }
        throw new IllegalStateException(s.f0.m(size, "Array must have size 1, but has size ", new StringBuilder(String.valueOf(size).length() + 37)));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof sn1) && ((sn1) obj).f12870a.equals(this.f12870a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f12870a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f12870a.iterator();
    }
}
