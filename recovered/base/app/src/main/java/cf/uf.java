package cf;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class uf extends InputStream {
    public static final List E;
    public int C;
    public long D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.a f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg.f f5026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InputStream f5027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5028f;

    static {
        Long lValueOf = Long.valueOf(WebViewScreenCapture.CACHE_TTL_MS);
        Long lValueOf2 = Long.valueOf(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
        E = th.F(lValueOf, 5000L, 10000L, 20000L, lValueOf2, lValueOf2, lValueOf2, lValueOf2);
    }

    public uf(InputStream inputStream, kg.c cVar, kg.a aVar, kg.f fVar, int i4) {
        aVar = (i4 & 4) != 0 ? new af.w0(9) : aVar;
        fVar = (i4 & 16) != 0 ? new bf.c(7) : fVar;
        List delaysMs = E;
        kotlin.jvm.internal.m.f(delaysMs, "delaysMs");
        this.f5023a = cVar;
        this.f5024b = aVar;
        this.f5025c = delaysMs;
        this.f5026d = fVar;
        this.f5027e = inputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.f5027e;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f5027e = null;
    }

    public final InputStream k(IOException e10) throws IOException {
        do {
            if (e10 != null) {
                kg.a aVar = this.f5024b;
                if (!((Boolean) aVar.invoke()).booleanValue()) {
                    int i4 = this.C;
                    List list = this.f5025c;
                    if (i4 < list.size()) {
                        this.f5026d.invoke(Integer.valueOf(this.C + 1), Long.valueOf(this.f5028f), e10);
                        int i10 = this.C;
                        this.C = i10 + 1;
                        long jCurrentTimeMillis = System.currentTimeMillis() + ((Number) list.get(i10)).longValue();
                        while (System.currentTimeMillis() < jCurrentTimeMillis) {
                            if (((Boolean) aVar.invoke()).booleanValue()) {
                                throw new IOException("Canceled");
                            }
                            try {
                                long jMin = Math.min(250L, jCurrentTimeMillis - System.currentTimeMillis());
                                if (jMin < 1) {
                                    jMin = 1;
                                }
                                Thread.sleep(jMin);
                            } catch (InterruptedException e11) {
                                Thread.currentThread().interrupt();
                                throw new IOException("Canceled", e11);
                            }
                        }
                    }
                }
                throw e10;
            }
            try {
                sf sfVar = (sf) this.f5023a.invoke(Long.valueOf(this.f5028f));
                long j = this.f5028f;
                long j10 = sfVar.f4856b;
                InputStream inputStream = sfVar.f4855a;
                long j11 = j - j10;
                if (j11 < 0) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        n5.i(th2);
                    }
                    throw new IOException("The server continued at the wrong place.");
                }
                byte[] bArr = new byte[65536];
                while (j11 > 0) {
                    int i11 = inputStream.read(bArr, 0, (int) Math.min(65536, j11));
                    if (i11 < 0) {
                        throw new EOFException("The file ended early.");
                    }
                    j11 -= (long) i11;
                }
                this.f5027e = inputStream;
                this.D = this.f5028f;
                return inputStream;
            } catch (IOException e12) {
                e10 = e12;
            }
        } while (rf.d(e10));
        throw e10;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i4;
        byte[] bArr = new byte[1];
        do {
            i4 = read(bArr, 0, 1);
        } while (i4 == 0);
        if (i4 < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] b10, int i4, int i10) throws IOException {
        int i11;
        kotlin.jvm.internal.m.f(b10, "b");
        while (true) {
            InputStream inputStreamK = this.f5027e;
            if (inputStreamK == null) {
                inputStreamK = k(null);
            }
            try {
                i11 = inputStreamK.read(b10, i4, i10);
                if (i11 <= 0) {
                    break;
                }
                long j = this.f5028f + ((long) i11);
                this.f5028f = j;
                if (this.C > 0 && j - this.D >= 1048576) {
                    this.C = 0;
                    break;
                }
                break;
            } catch (IOException e10) {
                if (!((Boolean) this.f5024b.invoke()).booleanValue() && rf.d(e10) && this.C < this.f5025c.size()) {
                    try {
                        inputStreamK.close();
                    } catch (Throwable th2) {
                        n5.i(th2);
                    }
                    this.f5027e = null;
                    k(e10);
                } else {
                    throw e10;
                }
            }
        }
        return i11;
    }
}
