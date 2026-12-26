package ci;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f5508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SeekableByteChannel f5511e;

    public c(long j, long j10, SeekableByteChannel seekableByteChannel, int i4) {
        this.f5510d = i4;
        long j11 = j + j10;
        this.f5507a = j11;
        if (j11 >= j) {
            this.f5509c = j;
            this.f5511e = seekableByteChannel;
        } else {
            throw new IllegalArgumentException("Invalid length of stream at offset=" + j + ", length=" + j10);
        }
    }

    public final int k(long j, ByteBuffer byteBuffer) throws IOException {
        int i4;
        switch (this.f5510d) {
            case 0:
                synchronized (this.f5511e) {
                    this.f5511e.position(j);
                    i4 = this.f5511e.read(byteBuffer);
                    break;
                }
                byteBuffer.flip();
                return i4;
            default:
                int i10 = ((FileChannel) this.f5511e).read(byteBuffer, j);
                byteBuffer.flip();
                return i10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized int read() {
        try {
            if (this.f5509c >= this.f5507a) {
                return -1;
            }
            ByteBuffer byteBuffer = this.f5508b;
            if (byteBuffer == null) {
                this.f5508b = ByteBuffer.allocate(1);
            } else {
                byteBuffer.rewind();
            }
            if (k(this.f5509c, this.f5508b) < 1) {
                return -1;
            }
            this.f5509c++;
            return this.f5508b.get() & 255;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] bArr, int i4, int i10) {
        long j = this.f5509c;
        long j10 = this.f5507a;
        if (j >= j10) {
            return -1;
        }
        long jMin = Math.min(i10, j10 - j);
        if (jMin <= 0) {
            return 0;
        }
        if (i4 >= 0 && i4 <= bArr.length && jMin <= bArr.length - i4) {
            int iK = k(this.f5509c, ByteBuffer.wrap(bArr, i4, (int) jMin));
            if (iK > 0) {
                this.f5509c += (long) iK;
            }
            return iK;
        }
        throw new IndexOutOfBoundsException("offset or len are out of bounds");
    }
}
