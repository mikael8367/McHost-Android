package b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1859b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1860c;

    public e(x xVar) {
        this.f1858a = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public final float a(int i4, boolean z2, boolean z8, boolean z10) {
        boolean z11;
        int i10 = 1;
        x xVar = this.f1858a;
        if (z2) {
            int iB = q.b(xVar.f1898c, i4, z2);
            int lineStart = xVar.f1898c.getLineStart(iB);
            int iE = xVar.e(iB);
            if (i4 == lineStart || i4 == iE) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        int i11 = i4 * 4;
        if (!z10) {
            i10 = z11 ? 2 : 3;
        } else if (z11) {
            i10 = 0;
        }
        int i12 = i11 + i10;
        if (this.f1859b == i12) {
            return this.f1860c;
        }
        float fG = z10 ? xVar.g(i4, z2) : xVar.h(i4, z2);
        if (z8) {
            this.f1859b = i12;
            this.f1860c = fG;
        }
        return fG;
    }
}
