package p9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f29814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f29815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f29816e;

    public d(e eVar, int i4, int i10) {
        this.f29816e = eVar;
        this.f29814c = i4;
        this.f29815d = i10;
    }

    @Override // p9.a
    public final Object[] a() {
        return this.f29816e.a();
    }

    @Override // p9.a
    public final int b() {
        return this.f29816e.b() + this.f29814c;
    }

    @Override // p9.a
    public final int d() {
        return this.f29816e.b() + this.f29814c + this.f29815d;
    }

    @Override // p9.e, java.util.List
    /* JADX INFO: renamed from: g */
    public final e subList(int i4, int i10) {
        a.a.p(i4, i10, this.f29815d);
        int i11 = this.f29814c;
        return this.f29816e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.a.o(i4, this.f29815d);
        return this.f29816e.get(i4 + this.f29814c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29815d;
    }
}
