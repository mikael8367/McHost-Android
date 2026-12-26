package q9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f30403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f30404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f30405e;

    public h(i iVar, int i4, int i10) {
        this.f30405e = iVar;
        this.f30403c = i4;
        this.f30404d = i10;
    }

    @Override // q9.e
    public final int b() {
        return this.f30405e.d() + this.f30403c + this.f30404d;
    }

    @Override // q9.e
    public final int d() {
        return this.f30405e.d() + this.f30403c;
    }

    @Override // q9.e
    public final Object[] f() {
        return this.f30405e.f();
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.e(i4, this.f30404d);
        return this.f30405e.get(i4 + this.f30403c);
    }

    @Override // q9.i, java.util.List
    /* JADX INFO: renamed from: h */
    public final i subList(int i4, int i10) {
        a.m(i4, i10, this.f30404d);
        int i11 = this.f30403c;
        return this.f30405e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30404d;
    }
}
