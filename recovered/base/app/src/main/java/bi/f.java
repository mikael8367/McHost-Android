package bi;

import cf.nj;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f2908h;

    public f(g gVar, long j) {
        this.f2908h = gVar;
        this.f2906f = j;
    }

    @Override // cf.nj
    public final int c() {
        long j = this.f2906f - this.f2907g;
        ci.a aVar = this.f2908h.f2912c;
        return (int) Math.min(j, ((((long) aVar.f5499a.available()) * 8) + ((long) aVar.f5502d)) / 8);
    }

    @Override // cf.nj
    public final boolean n() {
        return this.f2907g < this.f2906f;
    }

    @Override // cf.nj
    public final int u(byte[] bArr, int i4, int i10) throws IOException {
        g gVar = this.f2908h;
        c cVar = gVar.f2914e;
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        int iMin = (int) Math.min(this.f2906f - this.f2907g, i10);
        while (i11 < iMin) {
            ci.a aVar = gVar.f2912c;
            int i12 = 1;
            if (aVar.f5502d > 0) {
                byte bX = (byte) g.X(aVar, 8);
                int i13 = i4 + i11;
                byte[] bArr2 = (byte[]) cVar.f2898c;
                int i14 = cVar.f2896a;
                bArr2[i14] = bX;
                int i15 = 65535 & (i14 + 1);
                if (!cVar.f2897b && i15 < i14) {
                    cVar.f2897b = true;
                }
                cVar.f2896a = i15;
                bArr[i13] = bX;
            } else {
                int i16 = i4 + i11;
                int i17 = gVar.f2913d.read(bArr, i16, iMin - i11);
                if (i17 == -1) {
                    throw new EOFException("Truncated Deflate64 Stream");
                }
                for (int i18 = i16; i18 < i16 + i17; i18++) {
                    byte b10 = bArr[i18];
                    byte[] bArr3 = (byte[]) cVar.f2898c;
                    int i19 = cVar.f2896a;
                    bArr3[i19] = b10;
                    int i20 = (i19 + 1) & 65535;
                    if (!cVar.f2897b && i20 < i19) {
                        cVar.f2897b = true;
                    }
                    cVar.f2896a = i20;
                }
                i12 = i17;
            }
            this.f2907g += (long) i12;
            i11 += i12;
        }
        return iMin;
    }

    @Override // cf.nj
    public final int x() {
        return this.f2907g < this.f2906f ? 2 : 1;
    }
}
