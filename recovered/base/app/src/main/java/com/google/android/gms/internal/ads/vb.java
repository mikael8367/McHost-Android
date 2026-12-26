package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class vb implements wb {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f13837b = Logger.getLogger(vb.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.f0 f13838a = new com.google.android.gms.common.api.internal.f0(1);

    /* JADX WARN: Multi-variable type inference failed */
    public final yb a(mz mzVar, et1 et1Var) throws EOFException {
        int iK;
        long jLimit;
        yb bcVar;
        yb ybVar;
        long jI = mzVar.I();
        ByteBuffer byteBuffer = mzVar.f10724a;
        com.google.android.gms.common.api.internal.f0 f0Var = this.f13838a;
        ((ByteBuffer) f0Var.get()).rewind().limit(8);
        do {
            iK = mzVar.k((ByteBuffer) f0Var.get());
            if (iK == 8) {
                ((ByteBuffer) f0Var.get()).rewind();
                long jB = tt.b((ByteBuffer) f0Var.get());
                if (jB < 8 && jB > 1) {
                    Level level = Level.SEVERE;
                    StringBuilder sb2 = new StringBuilder(80);
                    sb2.append("Plausibility check failed: size < 8 (size = ");
                    sb2.append(jB);
                    sb2.append("). Stop parsing!");
                    f13837b.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb2.toString());
                    return null;
                }
                byte[] bArr = new byte[4];
                ((ByteBuffer) f0Var.get()).get(bArr);
                try {
                    String str = new String(bArr, "ISO-8859-1");
                    if (jB == 1) {
                        ((ByteBuffer) f0Var.get()).limit(16);
                        mzVar.k((ByteBuffer) f0Var.get());
                        ((ByteBuffer) f0Var.get()).position(8);
                        jLimit = tt.y((ByteBuffer) f0Var.get()) - 16;
                    } else {
                        jLimit = jB == 0 ? ((long) byteBuffer.limit()) - mzVar.I() : jB - 8;
                    }
                    if ("uuid".equals(str)) {
                        ((ByteBuffer) f0Var.get()).limit(((ByteBuffer) f0Var.get()).limit() + 16);
                        mzVar.k((ByteBuffer) f0Var.get());
                        byte[] bArr2 = new byte[16];
                        for (int iPosition = ((ByteBuffer) f0Var.get()).position() - 16; iPosition < ((ByteBuffer) f0Var.get()).position(); iPosition++) {
                            bArr2[iPosition - (((ByteBuffer) f0Var.get()).position() - 16)] = ((ByteBuffer) f0Var.get()).get(iPosition);
                        }
                        jLimit -= 16;
                    }
                    long j = jLimit;
                    if (et1Var instanceof yb) {
                    }
                    if (!"moov".equals(str)) {
                        if ("mvhd".equals(str)) {
                            ac acVar = new ac("mvhd");
                            acVar.J = 1.0d;
                            acVar.K = 1.0f;
                            acVar.L = it1.j;
                            ybVar = acVar;
                        } else {
                            bcVar = new bc(str, 0);
                        }
                        ((ByteBuffer) f0Var.get()).rewind();
                        ybVar.k(mzVar, (ByteBuffer) f0Var.get(), j, this);
                        return ybVar;
                    }
                    bcVar = new zb();
                    ybVar = bcVar;
                    ((ByteBuffer) f0Var.get()).rewind();
                    ybVar.k(mzVar, (ByteBuffer) f0Var.get(), j, this);
                    return ybVar;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException(e10);
                }
            }
        } while (iK >= 0);
        byteBuffer.position((int) jI);
        throw new EOFException();
    }
}
