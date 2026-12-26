package r0;

import java.util.Iterator;
import o0.e;
import wf.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f31217d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0.c f31220c;

    static {
        s0.b bVar = s0.b.f31790a;
        f31217d = new b(bVar, bVar, q0.c.f30130c);
    }

    public b(Object obj, Object obj2, q0.c cVar) {
        this.f31218a = obj;
        this.f31219b = obj2;
        this.f31220c = cVar;
    }

    @Override // wf.a
    public final int a() {
        q0.c cVar = this.f31220c;
        cVar.getClass();
        return cVar.f30132b;
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f31220c.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.f31218a, this.f31220c);
    }
}
