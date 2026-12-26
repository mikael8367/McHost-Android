package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32270e;

    public m0(h hVar, int i4, int i10, boolean z2) {
        super(hVar);
        this.f32268c = i4;
        this.f32269d = i10;
        this.f32270e = z2;
    }

    @Override // sh.g1
    public final int a() {
        return 4;
    }

    @Override // sh.g1
    public final boolean b() {
        return true;
    }

    @Override // sh.g1
    public final boolean d(int i4, int i10) {
        return false;
    }

    public final String toString() {
        return "pred_" + this.f32268c + ":" + this.f32269d;
    }
}
