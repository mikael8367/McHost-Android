package zd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37223e;

    public c(od.a aVar, String str, String str2) {
        super(aVar);
        this.f37222d = str2;
        this.f37223e = str;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final String f() throws id.i {
        if (((od.a) this.f12057b).f28605b != 84) {
            throw id.i.f23856c;
        }
        StringBuilder sb2 = new StringBuilder();
        s(8, sb2);
        w(sb2, 48, 20);
        int iK = ze.f.k(68, 16, (od.a) ((ze.f) this.f12058c).f37296b);
        if (iK != 38400) {
            sb2.append('(');
            sb2.append(this.f37222d);
            sb2.append(')');
            int i4 = iK % 32;
            int i10 = iK / 32;
            int i11 = (i10 % 12) + 1;
            int i12 = i10 / 12;
            if (i12 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i12);
            if (i11 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i11);
            if (i4 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(i4);
        }
        return sb2.toString();
    }

    @Override // zd.e
    public final void u(int i4, StringBuilder sb2) {
        sb2.append('(');
        sb2.append(this.f37223e);
        sb2.append(i4 / 100000);
        sb2.append(')');
    }

    @Override // zd.e
    public final int v(int i4) {
        return i4 % 100000;
    }
}
