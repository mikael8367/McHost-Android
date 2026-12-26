package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xh implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eh f17805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yh f17808d;

    public /* synthetic */ xh(yh yhVar, eh ehVar, int i4) {
        this.f17808d = yhVar;
        this.f17805a = ehVar;
        int i10 = i4 & 31;
        this.f17806b = i10;
        this.f17807c = i4 >>> (i10 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17806b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f17806b;
        yh yhVar = this.f17808d;
        h hVar = yhVar.f17834b;
        int iA = hVar.a();
        Object objCast = this.f17805a.f17159b.cast(i4 >= iA ? yhVar.f17835c.i(i4 - iA) : hVar.i(i4));
        int i10 = this.f17807c;
        if (i10 == 0) {
            this.f17806b = -1;
            return objCast;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i10) + 1;
        this.f17807c >>>= iNumberOfTrailingZeros;
        this.f17806b += iNumberOfTrailingZeros;
        return objCast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
