package oi;

import cf.pc;
import com.google.android.gms.internal.ads.d0;
import com.google.android.gms.internal.p000firebaseauthapi.e6;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends InputStream {
    public b C = null;
    public final si.a D = new si.a();
    public boolean E = false;
    public IOException F = null;
    public final byte[] G = new byte[1];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f28827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f28828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f28830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e6 f28831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28832f;

    public k(InputStream inputStream, int i4, boolean z2, byte[] bArr, a aVar) throws c, l, n {
        e6 aVar2;
        this.f28828b = aVar;
        this.f28827a = inputStream;
        this.f28829c = i4;
        this.f28832f = z2;
        for (int i10 = 0; i10 < 6; i10++) {
            if (bArr[i10] != m.f28833a[i10]) {
                throw new n("Input is not in the XZ format");
            }
        }
        if (!pc.m(6, bArr, 2, 8)) {
            throw new c("XZ Stream Header is corrupt");
        }
        try {
            d0 d0VarF = pc.f(6, bArr);
            this.f28830d = d0VarF;
            int i11 = d0VarF.f7068a;
            if (i11 == 0) {
                pi.c cVar = new pi.c();
                cVar.f16393b = 0;
                cVar.f16394c = "None";
                aVar2 = cVar;
            } else if (i11 == 1) {
                aVar2 = new pi.a(0);
            } else {
                if (i11 != 4) {
                    if (i11 == 10) {
                        try {
                            aVar2 = new pi.a(1);
                        } catch (NoSuchAlgorithmException unused) {
                        }
                    }
                    throw new l(l.c.e(i11, "Unsupported Check ID "));
                }
                pi.b bVar = new pi.b();
                bVar.f30053d = -1L;
                bVar.f16393b = 8;
                bVar.f16394c = "CRC64";
                aVar2 = bVar;
            }
            this.f28831e = aVar2;
        } catch (l unused2) {
            throw new l("Unsupported options in XZ Stream Header");
        }
    }

    public final void I() throws IOException {
        byte[] bArr = new byte[12];
        new DataInputStream(this.f28827a).readFully(bArr);
        byte b10 = bArr[10];
        byte[] bArr2 = m.f28834b;
        if (b10 != bArr2[0] || bArr[11] != bArr2[1]) {
            throw new c("XZ Stream Footer is corrupt");
        }
        if (!pc.m(4, bArr, 6, 0)) {
            throw new c("XZ Stream Footer is corrupt");
        }
        try {
            d0 d0VarF = pc.f(8, bArr);
            d0VarF.f7069b = 0L;
            for (int i4 = 0; i4 < 4; i4++) {
                d0VarF.f7069b |= (long) ((bArr[i4 + 4] & 255) << (i4 * 8));
            }
            d0VarF.f7069b = (d0VarF.f7069b + 1) * 4;
            if (this.f28830d.f7068a == d0VarF.f7068a) {
                si.a aVar = this.D;
                if (((((long) (pc.j(aVar.f32314e) + 1)) + aVar.f32313d + 7) & (-4)) == d0VarF.f7069b) {
                    return;
                }
            }
            throw new c("XZ Stream Footer does not match Stream Header");
        } catch (l unused) {
            throw new l("Unsupported options in XZ Stream Footer");
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (this.f28827a == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.F;
        if (iOException != null) {
            throw iOException;
        }
        b bVar = this.C;
        if (bVar == null) {
            return 0;
        }
        return bVar.f28806c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k(true);
    }

    public final void k(boolean z2) {
        if (this.f28827a != null) {
            b bVar = this.C;
            if (bVar != null) {
                bVar.close();
                this.C = null;
            }
            if (z2) {
                try {
                    this.f28827a.close();
                } finally {
                    this.f28827a = null;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.G;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11;
        if (i4 < 0 || i10 < 0 || (i11 = i4 + i10) < 0 || i11 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return 0;
        }
        if (this.f28827a == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.F;
        if (iOException != null) {
            throw iOException;
        }
        if (this.E) {
            return -1;
        }
        int i12 = 0;
        while (i10 > 0) {
            try {
                b bVar = this.C;
                si.a aVar = this.D;
                if (bVar == null) {
                    try {
                        this.C = new b(this.f28827a, this.f28831e, this.f28832f, this.f28829c, this.f28828b);
                    } catch (h unused) {
                        aVar.b(this.f28827a);
                        I();
                        this.E = true;
                        if (i12 > 0) {
                            return i12;
                        }
                        return -1;
                    }
                }
                int i13 = this.C.read(bArr, i4, i10);
                if (i13 > 0) {
                    i12 += i13;
                    i4 += i13;
                    i10 -= i13;
                } else if (i13 == -1) {
                    b bVar2 = this.C;
                    aVar.a(((long) bVar2.E) + bVar2.f28805b.f28810a + ((long) bVar2.f28807d.f16393b), bVar2.F);
                    this.C = null;
                }
            } catch (IOException e10) {
                this.F = e10;
                if (i12 == 0) {
                    throw e10;
                }
            }
        }
        return i12;
    }
}
