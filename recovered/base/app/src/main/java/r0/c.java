package r0;

import cf.th;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;
import rg.j;
import rg.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31224d;

    public c(Object obj, Map map) {
        this.f31221a = 0;
        this.f31222b = obj;
        this.f31224d = map;
    }

    public void a() {
        Object objInvoke;
        rg.b bVar = (rg.b) this.f31224d;
        if (this.f31223c == -2) {
            objInvoke = ((kg.a) bVar.f31596b).invoke();
        } else {
            kg.c cVar = (kg.c) bVar.f31597c;
            Object obj = this.f31222b;
            m.c(obj);
            objInvoke = cVar.invoke(obj);
        }
        this.f31222b = objInvoke;
        this.f31223c = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f31221a) {
            case 0:
                return this.f31223c < ((Map) this.f31224d).size();
            case 1:
                if (this.f31223c < 0) {
                    a();
                }
                return this.f31223c == 1;
            case 2:
                p pVar = (p) this.f31224d;
                Iterator it = (Iterator) this.f31222b;
                while (this.f31223c < pVar.f31627b && it.hasNext()) {
                    it.next();
                    this.f31223c++;
                }
                return this.f31223c < pVar.f31628c && it.hasNext();
            default:
                return ((Iterator) this.f31222b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f31221a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f31222b;
                this.f31223c++;
                Object obj2 = ((Map) this.f31224d).get(obj);
                if (obj2 != null) {
                    this.f31222b = ((a) obj2).f31216b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                if (this.f31223c < 0) {
                    a();
                }
                if (this.f31223c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f31222b;
                m.d(obj3, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f31223c = -1;
                return obj3;
            case 2:
                p pVar = (p) this.f31224d;
                Iterator it = (Iterator) this.f31222b;
                while (this.f31223c < pVar.f31627b && it.hasNext()) {
                    it.next();
                    this.f31223c++;
                }
                int i4 = this.f31223c;
                if (i4 >= pVar.f31628c) {
                    throw new NoSuchElementException();
                }
                this.f31223c = i4 + 1;
                return it.next();
            default:
                p3.b bVar = (p3.b) ((rg.b) this.f31224d).f31597c;
                int i10 = this.f31223c;
                this.f31223c = i10 + 1;
                if (i10 >= 0) {
                    return bVar.invoke(Integer.valueOf(i10), ((Iterator) this.f31222b).next());
                }
                th.N();
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f31221a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(rg.b bVar) {
        this.f31221a = 3;
        this.f31224d = bVar;
        this.f31222b = ((j) bVar.f31596b).iterator();
    }

    public c(p pVar) {
        this.f31221a = 2;
        this.f31224d = pVar;
        this.f31222b = pVar.f31626a.iterator();
    }

    public c(rg.b bVar, byte b10) {
        this.f31221a = 1;
        this.f31224d = bVar;
        this.f31223c = -2;
    }
}
