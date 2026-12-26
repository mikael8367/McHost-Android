package q0;

import h1.g0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements lg.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f30128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f30129d;

    public b(g0 g0Var, Object obj, Object obj2) {
        super(obj, obj2);
        this.f30128c = g0Var;
        this.f30129d = obj2;
    }

    @Override // q0.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f30129d;
    }

    @Override // q0.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f30129d;
        this.f30129d = obj;
        f fVar = (f) this.f30128c.f22980b;
        e eVar = fVar.f30142d;
        Object obj3 = this.f30126a;
        if (!eVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z2 = fVar.f30135c;
        if (!z2) {
            eVar.put(obj3, obj);
        } else {
            if (!z2) {
                throw new NoSuchElementException();
            }
            n nVar = fVar.f30133a[fVar.f30134b];
            Object obj4 = nVar.f30157a[nVar.f30159c];
            eVar.put(obj3, obj);
            fVar.d(obj4 != null ? obj4.hashCode() : 0, eVar.f30138c, obj4, 0);
        }
        fVar.C = eVar.f30140e;
        return obj2;
    }
}
