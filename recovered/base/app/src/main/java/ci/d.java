package ci;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f5512a = new byte[0];

    public static int a(int i4, long j) {
        try {
            return Math.addExact(i4, Math.toIntExact(j));
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Argument too large or result overflows", e10);
        }
    }

    public static long b(byte[] bArr, int i4, int i10) {
        if (i10 > 8) {
            throw new IllegalArgumentException("Can't read more than eight bytes into a long value");
        }
        long j = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j |= (((long) bArr[i4 + i11]) & 255) << (i11 * 8);
        }
        return j;
    }

    public static boolean c(String str, byte[] bArr, int i4, int i10) {
        byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
        int length = bytes.length;
        int iMin = Math.min(length, i10);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (bytes[i11] == bArr[i4 + i11]) {
            }
        }
        return length == i10;
    }

    public static int d(String str) throws IOException {
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            throw new IOException(l.c.h("Unable to parse int from string value: ", str));
        }
    }

    public static long e(String str) throws IOException {
        try {
            return Long.parseLong(str, 10);
        } catch (NumberFormatException unused) {
            throw new IOException(l.c.h("Unable to parse long from string value: ", str));
        }
    }

    public static void f(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) throws EOFException {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = di.c.f20336a;
        int iRemaining2 = byteBuffer.remaining();
        while (byteBuffer.remaining() > 0 && -1 != readableByteChannel.read(byteBuffer)) {
        }
        if (iRemaining2 - byteBuffer.remaining() < iRemaining) {
            throw new EOFException();
        }
    }

    public static byte[] g(FilterInputStream filterInputStream, int i4) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j = i4;
        byte[] bArr = (byte[]) di.c.f20337b.get();
        Arrays.fill(bArr, (byte) 0);
        long j10 = 0;
        if (j != 0) {
            int length = bArr.length;
            int iMin = (j <= 0 || j >= ((long) length)) ? length : (int) j;
            while (iMin > 0) {
                int i10 = filterInputStream.read(bArr, 0, iMin);
                if (-1 == i10) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
                j10 += (long) i10;
                if (j > 0) {
                    iMin = (int) Math.min(j - j10, length);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] h(ReadableByteChannel readableByteChannel, int i4) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.min(i4, 8192));
        int i10 = 0;
        while (i10 < i4) {
            byteBufferAllocate.limit(Math.min(i4 - i10, byteBufferAllocate.capacity()));
            int i11 = readableByteChannel.read(byteBufferAllocate);
            if (i11 <= 0) {
                break;
            }
            byteArrayOutputStream.write(byteBufferAllocate.array(), 0, i11);
            byteBufferAllocate.rewind();
            i10 += i11;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void i(byte[] bArr, long j, int i4) {
        for (int i10 = 0; i10 < i4; i10++) {
            bArr[i10] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
