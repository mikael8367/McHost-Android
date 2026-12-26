package h1;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22979a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22980b;

    public g0(Enumeration enumeration) {
        this.f22980b = enumeration;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f22979a) {
            case 0:
                return ((Iterator) this.f22980b).hasNext();
            case 1:
                return ((q0.f) this.f22980b).f30135c;
            default:
                return ((Enumeration) this.f22980b).hasMoreElements();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f22979a) {
            case 0:
                return (j0) ((Iterator) this.f22980b).next();
            case 1:
                return (Map.Entry) ((q0.f) this.f22980b).next();
            default:
                return ((Enumeration) this.f22980b).nextElement();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f22979a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ((q0.f) this.f22980b).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g0(q0.e eVar) {
        q0.n[] nVarArr = new q0.n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            nVarArr[i4] = new q0.p(this);
        }
        this.f22980b = new q0.f(eVar, nVarArr);
    }

    public g0(h0 h0Var) {
        this.f22980b = h0Var.F.iterator();
    }
}
