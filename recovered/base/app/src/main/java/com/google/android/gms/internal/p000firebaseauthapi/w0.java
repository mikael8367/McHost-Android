package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f16915c;

    public w0(h0 h0Var, int i4) {
        int size = h0Var.size();
        b8.b0(i4, size);
        this.f16913a = size;
        this.f16914b = i4;
        this.f16915c = h0Var;
    }

    public final Object a(int i4) {
        return this.f16915c.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f16914b < this.f16913a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f16914b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f16914b;
        this.f16914b = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f16914b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f16914b - 1;
        this.f16914b = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f16914b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
