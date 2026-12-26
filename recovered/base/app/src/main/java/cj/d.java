package cj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5521c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(bj.a aVar, bj.a aVar2, int i4) {
        super(aVar, aVar2);
        this.f5521c = i4;
    }

    @Override // cj.e
    public final int b() {
        switch (this.f5521c) {
            case 0:
                return 3;
            case 1:
                return 4;
            case 2:
                return 10;
            default:
                return 11;
        }
    }
}
