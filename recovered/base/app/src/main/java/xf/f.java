package xf;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.m;
import wf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36034b;

    public /* synthetic */ f(e eVar, int i4) {
        this.f36033a = i4;
        this.f36034b = eVar;
    }

    @Override // wf.h
    public final int a() {
        switch (this.f36033a) {
            case 0:
                break;
        }
        return this.f36034b.E;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f36033a) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                m.f(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f36033a) {
            case 0:
                m.f(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                m.f(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f36033a) {
            case 0:
                this.f36034b.clear();
                break;
            default:
                this.f36034b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f36033a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f36034b.g((Map.Entry) obj);
            default:
                return this.f36034b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f36033a) {
            case 0:
                m.f(elements, "elements");
                return this.f36034b.f(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f36033a) {
            case 0:
                break;
        }
        return this.f36034b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f36033a) {
            case 0:
                e eVar = this.f36034b;
                eVar.getClass();
                return new c(eVar, 0);
            default:
                e eVar2 = this.f36034b;
                eVar2.getClass();
                return new c(eVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f36033a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                e eVar = this.f36034b;
                eVar.getClass();
                eVar.d();
                int i4 = eVar.i(entry.getKey());
                if (i4 < 0) {
                    return false;
                }
                Object[] objArr = eVar.f36028b;
                m.c(objArr);
                if (!m.a(objArr[i4], entry.getValue())) {
                    return false;
                }
                eVar.m(i4);
                return true;
            default:
                e eVar2 = this.f36034b;
                eVar2.d();
                int i10 = eVar2.i(obj);
                if (i10 < 0) {
                    return false;
                }
                eVar2.m(i10);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f36033a) {
            case 0:
                m.f(elements, "elements");
                this.f36034b.d();
                break;
            default:
                m.f(elements, "elements");
                this.f36034b.d();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f36033a) {
            case 0:
                m.f(elements, "elements");
                this.f36034b.d();
                break;
            default:
                m.f(elements, "elements");
                this.f36034b.d();
                break;
        }
        return super.retainAll(elements);
    }
}
