package rg;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31598a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f31600c;

    public c(d dVar, byte b10) {
        this.f31599b = dVar.f31603c;
        this.f31600c = dVar.f31602b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f31598a) {
            case 0:
                break;
            default:
                return this.f31599b > 0 && this.f31600c.hasNext();
        }
        while (true) {
            int i4 = this.f31599b;
            it = this.f31600c;
            if (i4 > 0 && it.hasNext()) {
                it.next();
                this.f31599b--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f31598a) {
            case 0:
                break;
            default:
                int i4 = this.f31599b;
                if (i4 == 0) {
                    throw new NoSuchElementException();
                }
                this.f31599b = i4 - 1;
                return this.f31600c.next();
        }
        while (true) {
            int i10 = this.f31599b;
            it = this.f31600c;
            if (i10 > 0 && it.hasNext()) {
                it.next();
                this.f31599b--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f31598a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(d dVar) {
        this.f31600c = dVar.f31602b.iterator();
        this.f31599b = dVar.f31603c;
    }
}
