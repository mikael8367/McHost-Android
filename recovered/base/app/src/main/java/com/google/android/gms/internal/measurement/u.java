package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.gt1;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f17674b;

    public u(v vVar, int i4) {
        this.f17674b = vVar;
        this.f17673a = i4;
    }

    public final int a() {
        int i4 = this.f17673a;
        if (i4 == -1) {
            return 0;
        }
        return this.f17674b.f17692b[i4];
    }

    public final int b() {
        return this.f17674b.f17692b[this.f17673a + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f17674b.f17691a, a(), b(), obj, this.f17673a == -1 ? v.f17690f : w.f17740b) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new gt1(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return b() - a();
    }
}
