package zd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(od.a aVar, int i4) {
        super(aVar);
        this.f37220d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final String f() throws id.i {
        if (((od.a) this.f12057b).f28605b != 60) {
            throw id.i.f23856c;
        }
        StringBuilder sb2 = new StringBuilder();
        s(5, sb2);
        w(sb2, 45, 15);
        return sb2.toString();
    }

    @Override // zd.e
    public final void u(int i4, StringBuilder sb2) {
        switch (this.f37220d) {
            case 0:
                sb2.append("(3103)");
                break;
            default:
                if (i4 >= 10000) {
                    sb2.append("(3203)");
                } else {
                    sb2.append("(3202)");
                }
                break;
        }
    }

    @Override // zd.e
    public final int v(int i4) {
        switch (this.f37220d) {
            case 0:
                return i4;
            default:
                return i4 < 10000 ? i4 : i4 - 10000;
        }
    }
}
