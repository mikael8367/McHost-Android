package cj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5528c;

    public i(String str, bj.a aVar, bj.a aVar2) {
        super(aVar, aVar2);
        this.f5528c = str;
    }

    @Override // cj.e
    public String a() {
        return "anchor=" + this.f5528c;
    }
}
