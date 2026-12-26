package rg;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f31606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f31608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f31609e;

    public g(h hVar) {
        this.f31605a = 0;
        this.f31609e = hVar;
        this.f31606b = hVar.f31610a.iterator();
        this.f31607c = -1;
    }

    public void a() {
        Object next;
        h hVar = (h) this.f31609e;
        do {
            Iterator it = this.f31606b;
            if (!it.hasNext()) {
                this.f31607c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) hVar.f31612c.invoke(next)).booleanValue() != hVar.f31611b);
        this.f31608d = next;
        this.f31607c = 1;
    }

    public void c() {
        Iterator it = this.f31606b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((kg.c) ((b) this.f31609e).f31597c).invoke(next)).booleanValue()) {
                this.f31607c = 1;
                this.f31608d = next;
                return;
            }
        }
        this.f31607c = 0;
    }

    public boolean d() {
        Iterator it;
        Iterator it2 = (Iterator) this.f31608d;
        if (it2 != null && it2.hasNext()) {
            this.f31607c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f31606b;
            if (!it3.hasNext()) {
                this.f31607c = 2;
                this.f31608d = null;
                return false;
            }
            Object next = it3.next();
            i iVar = (i) this.f31609e;
            it = (Iterator) iVar.f31615c.invoke(iVar.f31614b.invoke(next));
        } while (!it.hasNext());
        this.f31608d = it;
        this.f31607c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f31605a) {
            case 0:
                if (this.f31607c == -1) {
                    a();
                }
                return this.f31607c == 1;
            case 1:
                int i4 = this.f31607c;
                if (i4 == 1) {
                    return true;
                }
                if (i4 == 2) {
                    return false;
                }
                return d();
            default:
                if (this.f31607c == -1) {
                    c();
                }
                return this.f31607c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f31605a) {
            case 0:
                if (this.f31607c == -1) {
                    a();
                }
                if (this.f31607c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f31608d;
                this.f31608d = null;
                this.f31607c = -1;
                return obj;
            case 1:
                int i4 = this.f31607c;
                if (i4 == 2) {
                    throw new NoSuchElementException();
                }
                if (i4 == 0 && !d()) {
                    throw new NoSuchElementException();
                }
                this.f31607c = 0;
                Iterator it = (Iterator) this.f31608d;
                kotlin.jvm.internal.m.c(it);
                return it.next();
            default:
                if (this.f31607c == -1) {
                    c();
                }
                if (this.f31607c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f31608d;
                this.f31608d = null;
                this.f31607c = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f31605a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(i iVar) {
        this.f31605a = 1;
        this.f31609e = iVar;
        this.f31606b = iVar.f31613a.iterator();
    }

    public g(b bVar) {
        this.f31605a = 2;
        this.f31609e = bVar;
        this.f31606b = ((j) bVar.f31596b).iterator();
        this.f31607c = -1;
    }
}
