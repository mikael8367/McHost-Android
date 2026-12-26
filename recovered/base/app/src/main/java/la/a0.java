package la;

import af.x2;
import com.google.android.gms.internal.play_billing.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f26556d;

    public a0(Object obj) {
        obj.getClass();
        this.f26556d = obj;
    }

    @Override // la.i, la.b
    public final g a() {
        d dVar = g.f26565b;
        Object[] objArr = {this.f26556d};
        x2.d(objArr, 1);
        return g.i(objArr, 1);
    }

    @Override // la.b
    public final int b(Object[] objArr) {
        objArr[0] = this.f26556d;
        return 1;
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26556d.equals(obj);
    }

    @Override // la.b
    public final boolean g() {
        return false;
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return new l(this.f26556d);
    }

    @Override // la.i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f26556d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f26556d.toString();
        StringBuilder sb2 = new StringBuilder(s.f0.h(2, string));
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
