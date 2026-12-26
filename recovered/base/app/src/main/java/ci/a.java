package ci;

import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f5498e = new long[64];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hi.c f5499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteOrder f5500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5502d;

    static {
        for (int i4 = 1; i4 <= 63; i4++) {
            long[] jArr = f5498e;
            jArr[i4] = (jArr[i4 - 1] << 1) + 1;
        }
    }

    public a(FilterInputStream filterInputStream, ByteOrder byteOrder) {
        this.f5499a = new hi.c(filterInputStream);
        this.f5500b = byteOrder;
    }

    public final long I(int i4) {
        long j;
        ByteOrder byteOrder = this.f5500b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        long[] jArr = f5498e;
        if (byteOrder == byteOrder2) {
            long j10 = this.f5501c;
            j = j10 & jArr[i4];
            this.f5501c = j10 >>> i4;
        } else {
            j = (this.f5501c >> (this.f5502d - i4)) & jArr[i4];
        }
        this.f5502d -= i4;
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5499a.close();
    }

    public final long k(int i4) throws IOException {
        int i10;
        ByteOrder byteOrder;
        hi.c cVar;
        long j;
        if (i4 < 0 || i4 > 63) {
            throw new IOException("count must not be negative or greater than 63");
        }
        while (true) {
            i10 = this.f5502d;
            byteOrder = this.f5500b;
            cVar = this.f5499a;
            if (i10 >= i4 || i10 >= 57) {
                break;
            }
            long j10 = cVar.read();
            if (j10 < 0) {
                return -1L;
            }
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f5501c |= j10 << this.f5502d;
            } else {
                this.f5501c = (this.f5501c << 8) | j10;
            }
            this.f5502d += 8;
        }
        if (i10 >= i4) {
            return I(i4);
        }
        int i11 = i4 - i10;
        int i12 = 8 - i11;
        long j11 = cVar.read();
        if (j11 < 0) {
            return j11;
        }
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        long[] jArr = f5498e;
        if (byteOrder == byteOrder2) {
            this.f5501c = ((jArr[i11] & j11) << this.f5502d) | this.f5501c;
            j = (j11 >>> i11) & jArr[i12];
        } else {
            long j12 = this.f5501c << i11;
            this.f5501c = j12;
            this.f5501c = j12 | ((j11 >>> i12) & jArr[i11]);
            j = jArr[i12] & j11;
        }
        long j13 = jArr[i4] & this.f5501c;
        this.f5501c = j;
        this.f5502d = i12;
        return j13;
    }
}
