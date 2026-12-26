package jb;

import com.google.protobuf.CodedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Closeable {
    public static final Logger C = Logger.getLogger(l.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f24938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f24941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f24942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f24943f;

    public l(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f24943f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {CodedOutputStream.DEFAULT_BUFFER_SIZE, 0, 0, 0};
                int i4 = 0;
                for (int i10 = 0; i10 < 4; i10++) {
                    t0(bArr2, i4, iArr[i10]);
                    i4 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f24938a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iM0 = m0(0, bArr);
        this.f24939b = iM0;
        if (iM0 > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f24939b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f24940c = m0(4, bArr);
        int iM1 = m0(8, bArr);
        int iM2 = m0(12, bArr);
        this.f24941d = l0(iM1);
        this.f24942e = l0(iM2);
    }

    public static int m0(int i4, byte[] bArr) {
        return ((bArr[i4] & 255) << 24) + ((bArr[i4 + 1] & 255) << 16) + ((bArr[i4 + 2] & 255) << 8) + (bArr[i4 + 3] & 255);
    }

    public static void t0(byte[] bArr, int i4, int i10) {
        bArr[i4] = (byte) (i10 >> 24);
        bArr[i4 + 1] = (byte) (i10 >> 16);
        bArr[i4 + 2] = (byte) (i10 >> 8);
        bArr[i4 + 3] = (byte) i10;
    }

    public final void I(int i4) throws IOException {
        int i10 = i4 + 4;
        int iQ0 = this.f24939b - q0();
        if (iQ0 >= i10) {
            return;
        }
        int i11 = this.f24939b;
        do {
            iQ0 += i11;
            i11 <<= 1;
        } while (iQ0 < i10);
        RandomAccessFile randomAccessFile = this.f24938a;
        randomAccessFile.setLength(i11);
        randomAccessFile.getChannel().force(true);
        i iVar = this.f24942e;
        int iR0 = r0(iVar.f24933a + 4 + iVar.f24934b);
        if (iR0 < this.f24941d.f24933a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f24939b);
            long j = iR0 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i12 = this.f24942e.f24933a;
        int i13 = this.f24941d.f24933a;
        if (i12 < i13) {
            int i14 = (this.f24939b + i12) - 16;
            s0(i11, this.f24940c, i13, i14);
            this.f24942e = new i(i14, this.f24942e.f24934b);
        } else {
            s0(i11, this.f24940c, i13, i12);
        }
        this.f24939b = i11;
    }

    public final synchronized void Q(k kVar) {
        int iR0 = this.f24941d.f24933a;
        for (int i4 = 0; i4 < this.f24940c; i4++) {
            i iVarL0 = l0(iR0);
            kVar.a(new j(this, iVarL0), iVarL0.f24934b);
            iR0 = r0(iVarL0.f24933a + 4 + iVarL0.f24934b);
        }
    }

    public final synchronized boolean X() {
        return this.f24940c == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f24938a.close();
    }

    public final void k(byte[] bArr) {
        int iR0;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    I(length);
                    boolean zX = X();
                    if (zX) {
                        iR0 = 16;
                    } else {
                        i iVar = this.f24942e;
                        iR0 = r0(iVar.f24933a + 4 + iVar.f24934b);
                    }
                    i iVar2 = new i(iR0, length);
                    t0(this.f24943f, 0, length);
                    p0(this.f24943f, iR0, 4);
                    p0(bArr, iR0 + 4, length);
                    s0(this.f24939b, this.f24940c + 1, zX ? iR0 : this.f24941d.f24933a, iR0);
                    this.f24942e = iVar2;
                    this.f24940c++;
                    if (zX) {
                        this.f24941d = iVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final i l0(int i4) throws IOException {
        if (i4 == 0) {
            return i.f24932c;
        }
        RandomAccessFile randomAccessFile = this.f24938a;
        randomAccessFile.seek(i4);
        return new i(i4, randomAccessFile.readInt());
    }

    public final synchronized void n0() {
        if (X()) {
            throw new NoSuchElementException();
        }
        if (this.f24940c == 1) {
            synchronized (this) {
                s0(CodedOutputStream.DEFAULT_BUFFER_SIZE, 0, 0, 0);
                this.f24940c = 0;
                i iVar = i.f24932c;
                this.f24941d = iVar;
                this.f24942e = iVar;
                if (this.f24939b > 4096) {
                    RandomAccessFile randomAccessFile = this.f24938a;
                    randomAccessFile.setLength(CodedOutputStream.DEFAULT_BUFFER_SIZE);
                    randomAccessFile.getChannel().force(true);
                }
                this.f24939b = CodedOutputStream.DEFAULT_BUFFER_SIZE;
            }
        } else {
            i iVar2 = this.f24941d;
            int iR0 = r0(iVar2.f24933a + 4 + iVar2.f24934b);
            o0(iR0, this.f24943f, 0, 4);
            int iM0 = m0(0, this.f24943f);
            s0(this.f24939b, this.f24940c - 1, iR0, this.f24942e.f24933a);
            this.f24940c--;
            this.f24941d = new i(iR0, iM0);
        }
    }

    public final void o0(int i4, byte[] bArr, int i10, int i11) throws IOException {
        int iR0 = r0(i4);
        int i12 = iR0 + i11;
        int i13 = this.f24939b;
        RandomAccessFile randomAccessFile = this.f24938a;
        if (i12 <= i13) {
            randomAccessFile.seek(iR0);
            randomAccessFile.readFully(bArr, i10, i11);
            return;
        }
        int i14 = i13 - iR0;
        randomAccessFile.seek(iR0);
        randomAccessFile.readFully(bArr, i10, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i10 + i14, i11 - i14);
    }

    public final void p0(byte[] bArr, int i4, int i10) throws IOException {
        int iR0 = r0(i4);
        int i11 = iR0 + i10;
        int i12 = this.f24939b;
        RandomAccessFile randomAccessFile = this.f24938a;
        if (i11 <= i12) {
            randomAccessFile.seek(iR0);
            randomAccessFile.write(bArr, 0, i10);
            return;
        }
        int i13 = i12 - iR0;
        randomAccessFile.seek(iR0);
        randomAccessFile.write(bArr, 0, i13);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i13, i10 - i13);
    }

    public final int q0() {
        if (this.f24940c == 0) {
            return 16;
        }
        i iVar = this.f24942e;
        int i4 = iVar.f24933a;
        int i10 = this.f24941d.f24933a;
        return i4 >= i10 ? (i4 - i10) + 4 + iVar.f24934b + 16 : (((i4 + 4) + iVar.f24934b) + this.f24939b) - i10;
    }

    public final int r0(int i4) {
        int i10 = this.f24939b;
        return i4 < i10 ? i4 : (i4 + 16) - i10;
    }

    public final void s0(int i4, int i10, int i11, int i12) throws IOException {
        int[] iArr = {i4, i10, i11, i12};
        int i13 = 0;
        int i14 = 0;
        while (true) {
            byte[] bArr = this.f24943f;
            if (i13 >= 4) {
                RandomAccessFile randomAccessFile = this.f24938a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                t0(bArr, i14, iArr[i13]);
                i14 += 4;
                i13++;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f24939b);
        sb2.append(", size=");
        sb2.append(this.f24940c);
        sb2.append(", first=");
        sb2.append(this.f24941d);
        sb2.append(", last=");
        sb2.append(this.f24942e);
        sb2.append(", element lengths=[");
        try {
            Q(new ab.g(sb2, 6));
        } catch (IOException e10) {
            C.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }
}
