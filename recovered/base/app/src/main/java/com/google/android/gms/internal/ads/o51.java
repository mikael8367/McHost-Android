package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o51 extends e81 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11185c;

    public o51(int i4, int i10) {
        super(0);
        iz.W(i10, i4);
        this.f11184b = i4;
        this.f11185c = i10;
    }

    public abstract Object a(int i4);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11185c < this.f11184b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11185c > 0;
    }

    @Override // com.google.android.gms.internal.ads.e81, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f11185c;
        this.f11185c = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11185c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f11185c - 1;
        this.f11185c = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11185c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
