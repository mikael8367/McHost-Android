package q9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f30455d;

    public x(Object obj) {
        this.f30455d = obj;
    }

    @Override // q9.e
    public final int a(Object[] objArr) {
        objArr[0] = this.f30455d;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f30455d.equals(obj);
    }

    @Override // q9.e
    public final z e() {
        return new p(this.f30455d);
    }

    @Override // q9.k
    public final i g() {
        Object[] objArr = {this.f30455d};
        for (int i4 = 0; i4 < 1; i4++) {
            f fVar = i.f30407b;
            if (objArr[i4] == null) {
                throw new NullPointerException(l.c.e(i4, "at index "));
            }
        }
        return i.i(objArr, 1);
    }

    @Override // q9.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f30455d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new p(this.f30455d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return s.f0.o("[", this.f30455d.toString(), "]");
    }
}
