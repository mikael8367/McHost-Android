package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32262d;

    public j(h hVar, int i4, int i10) {
        super(hVar);
        this.f32261c = i4;
        this.f32262d = i10;
    }

    @Override // sh.g1
    public final int a() {
        return 6;
    }

    @Override // sh.g1
    public final boolean d(int i4, int i10) {
        return false;
    }

    public final String toString() {
        return "action_" + this.f32261c + ":" + this.f32262d;
    }
}
