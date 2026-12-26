package sh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f32288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32289g;

    public t(h hVar, int i4, n0 n0Var) {
        super(hVar, i4, n0Var, u0.f32297a);
        this.f32289g = false;
        this.f32288f = null;
    }

    public static boolean b(t tVar, h hVar) {
        if (tVar.f32289g) {
            return true;
        }
        return (hVar instanceof q) && ((q) hVar).f32281i;
    }

    @Override // sh.b
    public final boolean a(b bVar) {
        boolean zEquals = true;
        if (this == bVar) {
            return true;
        }
        if (!(bVar instanceof t)) {
            return false;
        }
        t tVar = (t) bVar;
        if (this.f32289g != tVar.f32289g) {
            return false;
        }
        w wVar = tVar.f32288f;
        w wVar2 = this.f32288f;
        if (wVar2 != null) {
            zEquals = wVar2.equals(wVar);
        } else if (wVar != null) {
            zEquals = false;
        }
        if (zEquals) {
            return super.a(bVar);
        }
        return false;
    }

    @Override // sh.b
    public final int hashCode() {
        return cf.v.y(cf.v.Q(cf.v.P(cf.v.Q(cf.v.Q(cf.v.P(cf.v.P(7, this.f32213a.f32249b), this.f32214b), this.f32215c), this.f32217e), this.f32289g ? 1 : 0), this.f32288f), 6);
    }

    public t(t tVar, h hVar) {
        super(tVar, hVar, tVar.f32215c, tVar.f32217e);
        this.f32288f = tVar.f32288f;
        this.f32289g = b(tVar, hVar);
    }

    public t(t tVar, h hVar, w wVar) {
        super(tVar, hVar, tVar.f32215c, tVar.f32217e);
        this.f32288f = wVar;
        this.f32289g = b(tVar, hVar);
    }

    public t(t tVar, h hVar, n0 n0Var) {
        super(tVar, hVar, n0Var, tVar.f32217e);
        this.f32288f = tVar.f32288f;
        this.f32289g = b(tVar, hVar);
    }
}
