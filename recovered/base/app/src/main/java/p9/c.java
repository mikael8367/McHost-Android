package p9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient e f29813c;

    public c(e eVar) {
        this.f29813c = eVar;
    }

    @Override // p9.e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f29813c.contains(obj);
    }

    @Override // p9.e
    public final e f() {
        return this.f29813c;
    }

    @Override // p9.e, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final e subList(int i4, int i10) {
        e eVar = this.f29813c;
        a.a.p(i4, i10, eVar.size());
        return eVar.subList(eVar.size() - i10, eVar.size() - i4).f();
    }

    @Override // java.util.List
    public final Object get(int i4) {
        e eVar = this.f29813c;
        a.a.o(i4, eVar.size());
        return eVar.get((eVar.size() - 1) - i4);
    }

    @Override // p9.e, java.util.List
    public final int indexOf(Object obj) {
        e eVar = this.f29813c;
        int iLastIndexOf = eVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (eVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // p9.e, java.util.List
    public final int lastIndexOf(Object obj) {
        e eVar = this.f29813c;
        int iIndexOf = eVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (eVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29813c.size();
    }
}
