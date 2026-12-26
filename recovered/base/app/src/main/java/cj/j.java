package cj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xi.b f5530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f5532g;

    public j(String str, String str2, f fVar, String str3, bj.a aVar, bj.a aVar2, xi.b bVar) {
        super(str, aVar, aVar2);
        this.f5529d = str2;
        this.f5532g = fVar;
        if (str3 == null) {
            throw new NullPointerException("Value must be provided.");
        }
        this.f5531f = str3;
        if (bVar == null) {
            throw new NullPointerException("Style must be provided.");
        }
        this.f5530e = bVar;
    }

    @Override // cj.i, cj.e
    public final String a() {
        return super.a() + ", tag=" + this.f5529d + ", style=" + this.f5530e + "," + this.f5532g + ", value=" + this.f5531f;
    }

    @Override // cj.e
    public final int b() {
        return 7;
    }
}
