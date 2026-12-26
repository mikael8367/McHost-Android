package v0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f33996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f33997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map.Entry f33999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map.Entry f34000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34001f;

    public y(u uVar, Iterator it, int i4) {
        this.f34001f = i4;
        this.f33996a = uVar;
        this.f33997b = it;
        this.f33998c = uVar.c().f33968d;
        a();
    }

    public final void a() {
        this.f33999d = this.f34000e;
        Iterator it = this.f33997b;
        this.f34000e = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34000e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f34001f) {
            case 0:
                a();
                if (this.f33999d != null) {
                    return new x(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.f34000e;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.f34000e;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        u uVar = this.f33996a;
        if (uVar.c().f33968d != this.f33998c) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f33999d;
        if (entry == null) {
            throw new IllegalStateException();
        }
        uVar.remove(entry.getKey());
        this.f33999d = null;
        this.f33998c = uVar.c().f33968d;
    }
}
