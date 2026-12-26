package e4;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f20622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteOrder f20624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f20625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20626e;

    public b(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
        this.f20626e = bArr.length;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f20622a.available();
    }

    public final void k(int i4) throws IOException {
        int i10 = 0;
        while (i10 < i4) {
            int i11 = i4 - i10;
            DataInputStream dataInputStream = this.f20622a;
            int iSkip = (int) dataInputStream.skip(i11);
            if (iSkip <= 0) {
                if (this.f20625d == null) {
                    this.f20625d = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f20625d, 0, Math.min(8192, i11));
                if (iSkip == -1) {
                    throw new EOFException(f0.n("Reached EOF while skipping ", i4, " bytes."));
                }
            }
            i10 += iSkip;
        }
        this.f20623b += i10;
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f20623b++;
        return this.f20622a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f20623b++;
        return this.f20622a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f20623b++;
        int i4 = this.f20622a.read();
        if (i4 >= 0) {
            return (byte) i4;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f20623b += 2;
        return this.f20622a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i4, int i10) throws IOException {
        this.f20623b += i10;
        this.f20622a.readFully(bArr, i4, i10);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f20623b += 4;
        DataInputStream dataInputStream = this.f20622a;
        int i4 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i4 | i10 | i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f20624c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i12 << 24) + (i11 << 16) + (i10 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 24) + (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f20624c);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j;
        long j10;
        this.f20623b += 8;
        DataInputStream dataInputStream = this.f20622a;
        int i4 = dataInputStream.read();
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        int i15 = dataInputStream.read();
        int i16 = dataInputStream.read();
        if ((i4 | i10 | i11 | i12 | i13 | i14 | i15 | i16) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f20624c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j = (((long) i16) << 56) + (((long) i15) << 48) + (((long) i14) << 40) + (((long) i13) << 32) + (((long) i12) << 24) + (((long) i11) << 16) + (((long) i10) << 8);
            j10 = i4;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f20624c);
            }
            j = (((long) i4) << 56) + (((long) i10) << 48) + (((long) i11) << 40) + (((long) i12) << 32) + (((long) i13) << 24) + (((long) i14) << 16) + (((long) i15) << 8);
            j10 = i16;
        }
        return j + j10;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f20623b += 2;
        DataInputStream dataInputStream = this.f20622a;
        int i4 = dataInputStream.read();
        int i10 = dataInputStream.read();
        if ((i4 | i10) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f20624c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i10 << 8) + i4);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i4 << 8) + i10);
        }
        throw new IOException("Invalid byte order: " + this.f20624c);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f20623b += 2;
        return this.f20622a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f20623b++;
        return this.f20622a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f20623b += 2;
        DataInputStream dataInputStream = this.f20622a;
        int i4 = dataInputStream.read();
        int i10 = dataInputStream.read();
        if ((i4 | i10) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f20624c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i10 << 8) + i4;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i4 << 8) + i10;
        }
        throw new IOException("Invalid byte order: " + this.f20624c);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i4) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f20622a.read(bArr, i4, i10);
        this.f20623b += i11;
        return i11;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f20623b += bArr.length;
        this.f20622a.readFully(bArr);
    }

    public b(InputStream inputStream, int i4) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f20622a = dataInputStream;
        dataInputStream.mark(0);
        this.f20623b = 0;
        this.f20624c = byteOrder;
        this.f20626e = inputStream instanceof b ? ((b) inputStream).f20626e : -1;
    }
}
