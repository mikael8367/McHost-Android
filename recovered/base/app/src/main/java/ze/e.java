package ze;

import af.x2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f37290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f37291c;

    public /* synthetic */ e(f fVar, l lVar, int i4) {
        this.f37289a = i4;
        this.f37290b = fVar;
        this.f37291c = lVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        g5.a aVar = (g5.a) obj;
        switch (this.f37289a) {
            case 0:
                ((x2) this.f37290b.f37297c).l(aVar, this.f37291c);
                break;
            default:
                ((we.c) this.f37290b.f37298d).i(aVar, this.f37291c);
                break;
        }
        return vf.r.f34459a;
    }
}
