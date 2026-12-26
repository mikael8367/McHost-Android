package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32266c;

    public l(h hVar, int i4) {
        super(hVar);
        this.f32266c = i4;
    }

    @Override // sh.g1
    public final int a() {
        return 5;
    }

    @Override // sh.g1
    public final uh.d c() {
        uh.d dVar = new uh.d(new int[0]);
        dVar.a(this.f32266c);
        return dVar;
    }

    @Override // sh.g1
    public final boolean d(int i4, int i10) {
        return this.f32266c == i4;
    }

    public final String toString() {
        return String.valueOf(this.f32266c);
    }
}
