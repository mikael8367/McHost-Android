package zd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends d {
    public abstract void u(int i4, StringBuilder sb2);

    public abstract int v(int i4);

    public final void w(StringBuilder sb2, int i4, int i10) {
        int iK = ze.f.k(i4, i10, (od.a) ((ze.f) this.f12058c).f37296b);
        u(iK, sb2);
        int iV = v(iK);
        int i11 = 100000;
        for (int i12 = 0; i12 < 5; i12++) {
            if (iV / i11 == 0) {
                sb2.append('0');
            }
            i11 /= 10;
        }
        sb2.append(iV);
    }
}
