package q9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient i f30401c;

    public g(i iVar) {
        this.f30401c = iVar;
    }

    @Override // q9.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f30401c.contains(obj);
    }

    @Override // q9.i
    public final i g() {
        return this.f30401c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        i iVar = this.f30401c;
        a.e(i4, iVar.size());
        return iVar.get((iVar.size() - 1) - i4);
    }

    @Override // q9.i, java.util.List
    /* JADX INFO: renamed from: h */
    public final i subList(int i4, int i10) {
        i iVar = this.f30401c;
        a.m(i4, i10, iVar.size());
        return iVar.subList(iVar.size() - i10, iVar.size() - i4).g();
    }

    @Override // q9.i, java.util.List
    public final int indexOf(Object obj) {
        i iVar = this.f30401c;
        int iLastIndexOf = iVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (iVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // q9.i, java.util.List
    public final int lastIndexOf(Object obj) {
        i iVar = this.f30401c;
        int iIndexOf = iVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (iVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30401c.size();
    }
}
