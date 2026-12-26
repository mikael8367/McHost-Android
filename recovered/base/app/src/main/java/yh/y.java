package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v0 f36786e = new v0(20);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v0 f36787f = new v0(21);
    public static final v0 C = new v0(22);
    public static final v0 D = new v0(25);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(v0 v0Var, int i4) {
        super(v0Var);
        this.f36788d = i4;
    }

    @Override // yh.n, yh.k0
    public void h(byte[] bArr, int i4, int i10) throws ZipException {
        switch (this.f36788d) {
            case 1:
                a(4, i10);
                super.h(bArr, i4, i10);
                ci.d.b(bArr, i4, 2);
                break;
            case 2:
                a(4, i10);
                ci.d.b(bArr, i4, 2);
                break;
            default:
                super.h(bArr, i4, i10);
                break;
        }
    }
}
