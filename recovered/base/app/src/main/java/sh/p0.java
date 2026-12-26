package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32279d;

    public p0(h hVar, int i4, int i10) {
        super(hVar);
        this.f32278c = i4;
        this.f32279d = i10;
    }

    @Override // sh.g1
    public final int a() {
        return 2;
    }

    @Override // sh.g1
    public final uh.d c() {
        uh.d dVar = new uh.d(new int[0]);
        dVar.b(this.f32278c, this.f32279d);
        return dVar;
    }

    @Override // sh.g1
    public final boolean d(int i4, int i10) {
        return i4 >= this.f32278c && i4 <= this.f32279d;
    }

    public final String toString() {
        StringBuilder sbAppendCodePoint = new StringBuilder("'").appendCodePoint(this.f32278c);
        sbAppendCodePoint.append("'..'");
        StringBuilder sbAppendCodePoint2 = sbAppendCodePoint.appendCodePoint(this.f32279d);
        sbAppendCodePoint2.append("'");
        return sbAppendCodePoint2.toString();
    }
}
