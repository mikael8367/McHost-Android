package com.google.android.gms.internal.consent_sdk;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t0 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f15992c;

    public k0(m0 m0Var, int i4) {
        int size = m0Var.size();
        h0.d(i4, size);
        this.f15990a = size;
        this.f15991b = i4;
        this.f15992c = m0Var;
    }

    public final Object a(int i4) {
        return this.f15992c.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f15991b < this.f15990a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f15991b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f15991b;
        this.f15991b = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f15991b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f15991b - 1;
        this.f15991b = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f15991b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
