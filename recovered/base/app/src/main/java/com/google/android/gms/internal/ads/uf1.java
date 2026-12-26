package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uf1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f13582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f13583c;

    public /* synthetic */ uf1(Iterator it, Iterator it2, int i4) {
        this.f13581a = i4;
        this.f13582b = it;
        this.f13583c = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f13581a) {
            case 0:
                return this.f13582b.hasNext() || this.f13583c.hasNext();
            default:
                return this.f13582b.hasNext() || this.f13583c.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f13581a) {
            case 0:
                Iterator it = this.f13582b;
                return it.hasNext() ? it.next() : this.f13583c.next();
            default:
                Iterator it2 = this.f13582b;
                return it2.hasNext() ? it2.next() : this.f13583c.next();
        }
    }
}
