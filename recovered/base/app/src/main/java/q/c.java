package q;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30061b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f30063d;

    public c(e eVar) {
        this.f30063d = eVar;
        this.f30060a = eVar.f30119c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f30062c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f30061b;
        e eVar = this.f30063d;
        return kotlin.jvm.internal.m.a(key, eVar.g(i4)) && kotlin.jvm.internal.m.a(entry.getValue(), eVar.j(this.f30061b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f30062c) {
            return this.f30063d.g(this.f30061b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f30062c) {
            return this.f30063d.j(this.f30061b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30061b < this.f30060a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f30062c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f30061b;
        e eVar = this.f30063d;
        Object objG = eVar.g(i4);
        Object objJ = eVar.j(this.f30061b);
        return (objG == null ? 0 : objG.hashCode()) ^ (objJ != null ? objJ.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f30061b++;
        this.f30062c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f30062c) {
            throw new IllegalStateException();
        }
        this.f30063d.h(this.f30061b);
        this.f30061b--;
        this.f30060a--;
        this.f30062c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f30062c) {
            return this.f30063d.i(this.f30061b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
