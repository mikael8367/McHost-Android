package rg;

import cf.n5;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements Iterator, ag.c, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ag.c f31618c;

    public final RuntimeException a() {
        int i4 = this.f31616a;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f31616a);
    }

    public final void e(Object obj, cg.h hVar) {
        this.f31617b = obj;
        this.f31616a = 3;
        this.f31618c = hVar;
        bg.a aVar = bg.a.f2840a;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return ag.i.f965a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        while (true) {
            i4 = this.f31616a;
            if (i4 != 0) {
                break;
            }
            this.f31616a = 5;
            ag.c cVar = this.f31618c;
            kotlin.jvm.internal.m.c(cVar);
            this.f31618c = null;
            cVar.resumeWith(vf.r.f34459a);
        }
        if (i4 == 1) {
            kotlin.jvm.internal.m.c(null);
            throw null;
        }
        if (i4 == 2 || i4 == 3) {
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f31616a;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.f31616a = 1;
            kotlin.jvm.internal.m.c(null);
            throw null;
        }
        if (i4 != 3) {
            throw a();
        }
        this.f31616a = 0;
        Object obj = this.f31617b;
        this.f31617b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        n5.y(obj);
        this.f31616a = 4;
    }
}
