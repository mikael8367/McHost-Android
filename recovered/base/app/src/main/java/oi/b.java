package oi;

import cf.pc;
import com.google.android.gms.internal.ads.d0;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.p000firebaseauthapi.e6;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends InputStream {
    public final long C;
    public final long D;
    public final int E;
    public long F = 0;
    public boolean G = false;
    public final byte[] H = new byte[1];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f28804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f28805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f28806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e6 f28807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28809f;

    public b(InputStream inputStream, e6 e6Var, boolean z2, int i4, a aVar) throws h, IOException {
        this.f28809f = -1L;
        this.C = -1L;
        this.f28807d = e6Var;
        this.f28808e = z2;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f28804a = dataInputStream;
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte == 0) {
            throw new h();
        }
        int i10 = (unsignedByte + 1) * 4;
        this.E = i10;
        byte[] bArr = new byte[i10];
        bArr[0] = (byte) unsignedByte;
        dataInputStream.readFully(bArr, 1, i10 - 1);
        int i11 = i10 - 4;
        if (!pc.m(0, bArr, i11, i11)) {
            throw new c("XZ Block Header is corrupt");
        }
        int i12 = bArr[1];
        if ((i12 & 60) != 0) {
            throw new l("Unsupported options in XZ Block Header");
        }
        int i13 = i12 & 3;
        int i14 = i13 + 1;
        long[] jArr = new long[i14];
        byte[][] bArr2 = new byte[i14][];
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 2, i10 - 6);
        int i15 = i13;
        try {
            long j = (9223372036854775804L - ((long) i10)) - ((long) e6Var.f16393b);
            this.D = j;
            if ((bArr[1] & 64) != 0) {
                long jG = pc.g(byteArrayInputStream);
                this.C = jG;
                if (jG == 0 || jG > j) {
                    throw new c();
                }
                this.D = jG;
            }
            if ((bArr[r6] & 128) != 0) {
                this.f28809f = pc.g(byteArrayInputStream);
            }
            for (int i16 = 0; i16 < i14; i16++) {
                jArr[i16] = pc.g(byteArrayInputStream);
                long jG2 = pc.g(byteArrayInputStream);
                if (jG2 > byteArrayInputStream.available()) {
                    throw new c();
                }
                byte[] bArr3 = new byte[(int) jG2];
                bArr2[i16] = bArr3;
                byteArrayInputStream.read(bArr3);
            }
            for (int iAvailable = byteArrayInputStream.available(); iAvailable > 0; iAvailable--) {
                if (byteArrayInputStream.read() != 0) {
                    throw new l("Unsupported options in XZ Block Header");
                }
            }
            g[] gVarArr = new g[i14];
            for (int i17 = 0; i17 < i14; i17++) {
                long j10 = jArr[i17];
                if (j10 == 33) {
                    byte[] bArr4 = bArr2[i17];
                    r9 r9Var = new r9(15, (byte) 0);
                    if (bArr4.length == 1) {
                        byte b10 = bArr4[0];
                        if ((b10 & 255) <= 37) {
                            r9Var.f12355b = ((b10 & 1) | 2) << ((b10 >>> 1) + 11);
                            gVarArr[i17] = r9Var;
                        }
                    }
                    throw new l("Unsupported LZMA2 properties");
                }
                if (j10 == 3) {
                    gVarArr[i17] = new r9(bArr2[i17]);
                } else {
                    if (j10 < 4 || j10 > 9) {
                        throw new l("Unknown Filter ID " + jArr[i17]);
                    }
                    byte[] bArr5 = bArr2[i17];
                    d0 d0Var = new d0();
                    d0Var.f7069b = j10;
                    if (bArr5.length == 0) {
                        d0Var.f7068a = 0;
                    } else {
                        if (bArr5.length != 4) {
                            throw new l("Unsupported BCJ filter properties");
                        }
                        int i18 = 0;
                        for (int i19 = 0; i19 < 4; i19++) {
                            i18 |= (bArr5[i19] & 255) << (i19 * 8);
                        }
                        d0Var.f7068a = i18;
                    }
                    gVarArr[i17] = d0Var;
                }
            }
            int i20 = 0;
            while (true) {
                int i21 = i15;
                if (i20 >= i21) {
                    if (!gVarArr[i21].e()) {
                        throw new l("Unsupported XZ filter chain");
                    }
                    int i22 = 0;
                    for (int i23 = 0; i23 < i14; i23++) {
                        if (gVarArr[i23].h()) {
                            i22++;
                        }
                    }
                    if (i22 > 3) {
                        throw new l("Unsupported XZ filter chain");
                    }
                    if (i4 >= 0) {
                        int iF = 0;
                        for (int i24 = 0; i24 < i14; i24++) {
                            iF += gVarArr[i24].f();
                        }
                        if (iF > i4) {
                            throw new c(com.google.android.recaptcha.internal.a.i(iF, i4, "", " KiB of memory would be needed; limit was ", " KiB"));
                        }
                    }
                    d dVar = new d(inputStream);
                    this.f28805b = dVar;
                    this.f28806c = dVar;
                    for (int i25 = i21; i25 >= 0; i25--) {
                        this.f28806c = gVarArr[i25].g(this.f28806c, aVar);
                    }
                    return;
                }
                if (!gVarArr[i20].b()) {
                    throw new l("Unsupported XZ filter chain");
                }
                i20++;
                i15 = i21;
            }
        } catch (IOException unused) {
            throw new c("XZ Block Header is corrupt");
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f28806c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f28806c.close();
        } catch (IOException unused) {
        }
        this.f28806c = null;
    }

    public final void k() throws IOException {
        long j = this.f28805b.f28810a;
        long j10 = this.C;
        if (j10 == -1 || j10 == j) {
            long j11 = this.f28809f;
            if (j11 == -1 || j11 == this.F) {
                while (true) {
                    long j12 = 1 + j;
                    long j13 = j & 3;
                    DataInputStream dataInputStream = this.f28804a;
                    if (j13 == 0) {
                        e6 e6Var = this.f28807d;
                        byte[] bArr = new byte[e6Var.f16393b];
                        dataInputStream.readFully(bArr);
                        if (this.f28808e && !Arrays.equals(e6Var.a(), bArr)) {
                            throw new c(l.c.n(new StringBuilder("Integrity check ("), e6Var.f16394c, ") does not match"));
                        }
                        return;
                    }
                    if (dataInputStream.readUnsignedByte() != 0) {
                        throw new c();
                    }
                    j = j12;
                }
            }
        }
        throw new c();
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.H;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (r0 == (-1)) goto L25;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int read(byte[] r10, int r11, int r12) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r9.G
            r1 = -1
            if (r0 == 0) goto L6
            return r1
        L6:
            java.io.InputStream r0 = r9.f28806c
            int r0 = r0.read(r10, r11, r12)
            r2 = 1
            if (r0 <= 0) goto L5e
            boolean r3 = r9.f28808e
            if (r3 == 0) goto L18
            com.google.android.gms.internal.firebase-auth-api.e6 r3 = r9.f28807d
            r3.b(r10, r11, r0)
        L18:
            long r10 = r9.F
            long r3 = (long) r0
            long r10 = r10 + r3
            r9.F = r10
            oi.d r3 = r9.f28805b
            long r3 = r3.f28810a
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L58
            long r7 = r9.D
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto L58
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 < 0) goto L58
            r3 = -1
            long r5 = r9.f28809f
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L3e
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 > 0) goto L58
        L3e:
            if (r0 < r12) goto L44
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 != 0) goto L61
        L44:
            java.io.InputStream r10 = r9.f28806c
            int r10 = r10.read()
            if (r10 != r1) goto L52
        L4c:
            r9.k()
            r9.G = r2
            return r0
        L52:
            oi.c r10 = new oi.c
            r10.<init>()
            throw r10
        L58:
            oi.c r10 = new oi.c
            r10.<init>()
            throw r10
        L5e:
            if (r0 != r1) goto L61
            goto L4c
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oi.b.read(byte[], int, int):int");
    }
}
