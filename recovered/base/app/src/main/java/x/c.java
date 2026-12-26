package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35134b;

    public c(int i4) {
        this.f35133a = i4;
        switch (i4) {
            case 1:
                this.f35134b = 0;
                break;
            case 2:
                this.f35134b = 0;
                break;
            case 3:
                this.f35134b = 0;
                break;
            default:
                this.f35134b = 0;
                break;
        }
    }

    @Override // x.e, x.g
    public final float a() {
        switch (this.f35133a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f35134b;
    }

    @Override // x.e
    public final void b(m2.b bVar, int i4, int[] iArr, m2.l lVar, int[] iArr2) {
        switch (this.f35133a) {
            case 0:
                if (lVar != m2.l.f28118a) {
                    i.a(i4, iArr, iArr2, true);
                } else {
                    i.a(i4, iArr, iArr2, false);
                }
                break;
            case 1:
                if (lVar != m2.l.f28118a) {
                    i.d(i4, iArr, iArr2, true);
                } else {
                    i.d(i4, iArr, iArr2, false);
                }
                break;
            case 2:
                if (lVar != m2.l.f28118a) {
                    i.e(i4, iArr, iArr2, true);
                } else {
                    i.e(i4, iArr, iArr2, false);
                }
                break;
            default:
                if (lVar != m2.l.f28118a) {
                    i.f(i4, iArr, iArr2, true);
                } else {
                    i.f(i4, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // x.g
    public final void c(q1.j0 j0Var, int i4, int[] iArr, int[] iArr2) {
        switch (this.f35133a) {
            case 0:
                i.a(i4, iArr, iArr2, false);
                break;
            case 1:
                i.d(i4, iArr, iArr2, false);
                break;
            case 2:
                i.e(i4, iArr, iArr2, false);
                break;
            default:
                i.f(i4, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f35133a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
