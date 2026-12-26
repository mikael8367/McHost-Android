package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ac extends dt1 {
    public int E;
    public Date F;
    public Date G;
    public long H;
    public long I;
    public double J;
    public float K;
    public it1 L;
    public long M;

    @Override // com.google.android.gms.internal.ads.dt1
    public final void b(ByteBuffer byteBuffer) {
        int i4 = byteBuffer.get();
        if (i4 < 0) {
            i4 += 256;
        }
        this.E = i4;
        byteBuffer.get();
        byteBuffer.get();
        byteBuffer.get();
        if (!this.f7374b) {
            c();
        }
        if (this.E == 1) {
            this.F = an1.b(tt.y(byteBuffer));
            this.G = an1.b(tt.y(byteBuffer));
            this.H = tt.b(byteBuffer);
            this.I = tt.y(byteBuffer);
        } else {
            this.F = an1.b(tt.b(byteBuffer));
            this.G = an1.b(tt.b(byteBuffer));
            this.H = tt.b(byteBuffer);
            this.I = tt.b(byteBuffer);
        }
        this.J = tt.B(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.K = ((short) ((bArr[1] & 255) | ((short) (65280 & (bArr[0] << 8))))) / 256.0f;
        byteBuffer.get();
        byteBuffer.get();
        tt.b(byteBuffer);
        tt.b(byteBuffer);
        this.L = new it1(tt.B(byteBuffer), tt.B(byteBuffer), tt.B(byteBuffer), tt.B(byteBuffer), tt.E(byteBuffer), tt.E(byteBuffer), tt.E(byteBuffer), tt.B(byteBuffer), tt.B(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.M = tt.b(byteBuffer);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MovieHeaderBox[creationTime=");
        sb2.append(this.F);
        sb2.append(";modificationTime=");
        sb2.append(this.G);
        sb2.append(";timescale=");
        sb2.append(this.H);
        sb2.append(";duration=");
        sb2.append(this.I);
        sb2.append(";rate=");
        sb2.append(this.J);
        sb2.append(";volume=");
        sb2.append(this.K);
        sb2.append(";matrix=");
        sb2.append(this.L);
        sb2.append(";nextTrackId=");
        return a4.a.g(this.M, "]", sb2);
    }
}
