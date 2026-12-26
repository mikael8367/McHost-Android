package zd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(od.a aVar, int i4) {
        super(aVar);
        this.f37221d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final String f() throws id.i {
        switch (this.f37221d) {
            case 0:
                ze.f fVar = (ze.f) this.f12058c;
                if (((od.a) this.f12057b).f28605b < 48) {
                    throw id.i.f23856c;
                }
                StringBuilder sb2 = new StringBuilder();
                s(8, sb2);
                int iK = ze.f.k(48, 2, (od.a) fVar.f37296b);
                sb2.append("(392");
                sb2.append(iK);
                sb2.append(')');
                sb2.append(fVar.h(50, null).f37225c);
                return sb2.toString();
            case 1:
                ze.f fVar2 = (ze.f) this.f12058c;
                if (((od.a) this.f12057b).f28605b < 48) {
                    throw id.i.f23856c;
                }
                StringBuilder sb3 = new StringBuilder();
                s(8, sb3);
                int iK2 = ze.f.k(48, 2, (od.a) fVar2.f37296b);
                sb3.append("(393");
                sb3.append(iK2);
                sb3.append(')');
                int iK3 = ze.f.k(50, 10, (od.a) fVar2.f37296b);
                if (iK3 / 100 == 0) {
                    sb3.append('0');
                }
                if (iK3 / 10 == 0) {
                    sb3.append('0');
                }
                sb3.append(iK3);
                sb3.append(fVar2.h(60, null).f37225c);
                return sb3.toString();
            default:
                StringBuilder sb4 = new StringBuilder();
                sb4.append("(01)");
                int length = sb4.length();
                ze.f fVar3 = (ze.f) this.f12058c;
                sb4.append(ze.f.k(4, 4, (od.a) fVar3.f37296b));
                t(sb4, 8, length);
                return fVar3.g(48, sb4);
        }
    }
}
