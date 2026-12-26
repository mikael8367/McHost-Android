package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class a1 extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uh.d f32212c;

    public a1(h hVar, uh.d dVar) {
        super(hVar);
        if (dVar == null) {
            dVar = new uh.d(new int[0]);
            dVar.a(0);
        }
        this.f32212c = dVar;
    }

    @Override // sh.g1
    public int a() {
        return 7;
    }

    @Override // sh.g1
    public final uh.d c() {
        return this.f32212c;
    }

    @Override // sh.g1
    public boolean d(int i4, int i10) {
        return this.f32212c.d(i4);
    }

    public String toString() {
        return this.f32212c.toString();
    }
}
