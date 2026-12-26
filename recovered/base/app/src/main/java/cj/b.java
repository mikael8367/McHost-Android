package cj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xi.a f5518f;

    public b(String str, String str2, boolean z2, bj.a aVar, bj.a aVar2, xi.a aVar3) {
        super(str, aVar, aVar2);
        this.f5516d = str2;
        this.f5517e = z2;
        this.f5518f = aVar3;
    }

    @Override // cj.i, cj.e
    public final String a() {
        return super.a() + ", tag=" + this.f5516d + ", implicit=" + this.f5517e;
    }
}
