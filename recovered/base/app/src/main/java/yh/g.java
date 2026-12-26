package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f36693b = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f36694c = new g(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f36695d = new g(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36696a;

    public g(int i4) {
        this.f36696a = i4;
    }

    @Override // yh.r
    public final k0 b(int i4, int i10, int i11, boolean z2, byte[] bArr) throws ZipException {
        int i12 = this.f36696a;
        if (i12 == 0) {
            StringBuilder sb2 = new StringBuilder("Bad extra field starting at ");
            sb2.append(i4);
            sb2.append(".  Block length of ");
            sb2.append(i11);
            sb2.append(" bytes exceeds remaining data of ");
            sb2.append(i10 - 4);
            sb2.append(" bytes.");
            throw new ZipException(sb2.toString());
        }
        if (i12 == 1) {
            return null;
        }
        if (i12 != 2) {
            throw new ZipException(l.c.e(i12, "Unknown UnparseableExtraField key: "));
        }
        s sVar = new s();
        if (z2) {
            sVar.d(bArr, i4, i10);
            return sVar;
        }
        sVar.h(bArr, i4, i10);
        return sVar;
    }
}
