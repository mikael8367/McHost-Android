package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h71 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8588c;

    public h71(Object obj) {
        super(0);
        this.f8587b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f8588c;
    }

    @Override // com.google.android.gms.internal.ads.e81, java.util.Iterator
    public final Object next() {
        if (this.f8588c) {
            throw new NoSuchElementException();
        }
        this.f8588c = true;
        return this.f8587b;
    }
}
