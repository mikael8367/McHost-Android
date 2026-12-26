package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35136a;

    @Override // x.e
    public final void b(m2.b bVar, int i4, int[] iArr, m2.l lVar, int[] iArr2) {
        switch (this.f35136a) {
            case 0:
                if (lVar != m2.l.f28118a) {
                    i.b(iArr, iArr2, true);
                } else {
                    i.c(i4, iArr, iArr2, false);
                }
                break;
            default:
                if (lVar != m2.l.f28118a) {
                    i.c(i4, iArr, iArr2, true);
                } else {
                    i.b(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f35136a) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
