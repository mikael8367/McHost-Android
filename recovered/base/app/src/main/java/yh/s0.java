package yh;

import com.google.protobuf.CodedOutputStream;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.zip.Inflater;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements Closeable {
    public static final EnumSet P;
    public static final byte[] Q;
    public static final long R;
    public final boolean C;
    public final byte[] D;
    public final byte[] E;
    public final byte[] F;
    public final byte[] G;
    public final ByteBuffer H;
    public final ByteBuffer I;
    public final ByteBuffer J;
    public final ByteBuffer K;
    public long L;
    public long M;
    public long N;
    public long O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f36752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f36753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f36754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekableByteChannel f36755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f36757f;

    static {
        StandardCharsets.UTF_8.name();
        P = EnumSet.of(StandardOpenOption.READ);
        Q = new byte[1];
        R = ci.d.b(g0.f36698b, 0, 4);
        Comparator.comparingLong(new xh.a(1)).thenComparingLong(new xh.a(2));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(File file) throws IOException {
        SeekableByteChannel seekableByteChannelNewByteChannel = Files.newByteChannel(file.toPath(), P, new FileAttribute[0]);
        String absolutePath = file.getAbsolutePath();
        int i4 = di.a.f20333a;
        Charset.defaultCharset();
        this(seekableByteChannelNewByteChannel, absolutePath, Charset.forName("UTF-8"), false, true);
    }

    public static o0 k() {
        o0 o0Var = new o0();
        o0Var.j = true;
        o0Var.f36738k = 1L;
        Charset charset = o0.f36737l;
        Charset charset2 = o0Var.f21237g;
        int i4 = di.a.f20333a;
        if (charset != null) {
            charset2 = charset;
        }
        o0Var.f21236f = charset2;
        o0Var.f21237g = charset;
        return o0Var;
    }

    public static boolean m0(SeekableByteChannel seekableByteChannel) throws IOException {
        boolean z2;
        byte[] bArr = g0.f36699c;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        long size = seekableByteChannel.size() - 22;
        long jMax = Math.max(0L, seekableByteChannel.size() - 65557);
        boolean zEquals = false;
        if (size < 0) {
            z2 = false;
            break;
        }
        while (true) {
            if (size >= jMax) {
                seekableByteChannel.position(size);
                try {
                    byteBufferAllocate.rewind();
                    ci.d.f(seekableByteChannel, byteBufferAllocate);
                    byteBufferAllocate.flip();
                    if (byteBufferAllocate.get() == bArr[0]) {
                        z2 = true;
                        if (byteBufferAllocate.get() == bArr[1] && byteBufferAllocate.get() == bArr[2] && byteBufferAllocate.get() == bArr[3]) {
                            break;
                        }
                    }
                    size--;
                } catch (EOFException unused) {
                    z2 = false;
                    break;
                }
            }
            z2 = false;
            break;
        }
        if (z2) {
            seekableByteChannel.position(size);
        }
        if (!z2) {
            throw new ZipException("Archive is not a ZIP archive");
        }
        long jPosition = seekableByteChannel.position();
        if (jPosition > 20) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            seekableByteChannel.position(seekableByteChannel.position() - 20);
            byteBufferAllocate2.rewind();
            ci.d.f(seekableByteChannel, byteBufferAllocate2);
            byteBufferAllocate2.flip();
            zEquals = byteBufferAllocate2.equals(ByteBuffer.wrap(g0.f36701e));
            if (zEquals) {
                seekableByteChannel.position(seekableByteChannel.position() - 4);
            } else {
                seekableByteChannel.position(jPosition);
            }
        }
        return zEquals;
    }

    public final p0 I(String str) {
        LinkedList linkedList = (LinkedList) this.f36753b.get(str);
        if (linkedList != null) {
            return (p0) linkedList.getFirst();
        }
        return null;
    }

    public final InputStream Q(p0 p0Var) throws IOException {
        if (p0Var == null) {
            return null;
        }
        int i4 = x0.f36785b;
        if (p0Var.F.f36708c) {
            throw new w(v.f36771b, p0Var);
        }
        if (!x0.e(p0Var)) {
            u0 u0Var = (u0) u0.f36768b.get(Integer.valueOf(p0Var.f36740a));
            if (u0Var == null) {
                throw new w(v.f36772c, p0Var);
            }
            throw new w(u0Var, p0Var);
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(X(p0Var));
        int i10 = p0Var.f36740a;
        Map map = u0.f36768b;
        int iOrdinal = ((u0) map.get(Integer.valueOf(i10))).ordinal();
        if (iOrdinal == 0) {
            return new r0(bufferedInputStream, 1);
        }
        if (iOrdinal == 1) {
            return new u(bufferedInputStream);
        }
        if (iOrdinal == 6) {
            try {
                i iVar = p0Var.F;
                return new e(iVar.f36710e, iVar.f36711f, bufferedInputStream);
            } catch (IllegalArgumentException e10) {
                throw new IOException("bad IMPLODE data", e10);
            }
        }
        if (iOrdinal == 11) {
            return new ai.b(bufferedInputStream);
        }
        if (iOrdinal == 8) {
            Inflater inflater = new Inflater(true);
            return new n0(this, new SequenceInputStream(bufferedInputStream, new ByteArrayInputStream(Q)), inflater, inflater);
        }
        if (iOrdinal == 9) {
            return new bi.a(bufferedInputStream);
        }
        throw new w((u0) map.get(Integer.valueOf(p0Var.f36740a)), p0Var);
    }

    public final ci.c X(p0 p0Var) throws IOException {
        if (p0Var == null) {
            return null;
        }
        long j = p0Var.H;
        if (j == -1) {
            o0(p0Var);
            j = p0Var.H;
        }
        long j10 = j;
        if (j10 == -1) {
            return null;
        }
        long compressedSize = p0Var.getCompressedSize();
        if (j10 < 0 || compressedSize < 0 || j10 + compressedSize < j10) {
            throw new IllegalArgumentException("Corrupted archive, stream boundaries are out of range");
        }
        SeekableByteChannel seekableByteChannel = this.f36755d;
        return seekableByteChannel instanceof FileChannel ? new ci.c(j10, compressedSize, (FileChannel) seekableByteChannel, 1) : new ci.c(j10, compressedSize, this.f36755d, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f36757f = true;
        this.f36755d.close();
    }

    public final void finalize() throws Throwable {
        try {
            if (!this.f36757f) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap l0() throws IOException {
        boolean z2;
        k kVar;
        int i4;
        HashMap map = new HashMap();
        SeekableByteChannel seekableByteChannel = this.f36755d;
        boolean zM0 = m0(seekableByteChannel);
        int i10 = 8;
        boolean z8 = this.C;
        ByteBuffer byteBuffer = this.I;
        byte[] bArr = this.E;
        int i11 = 0;
        int i12 = 4;
        if (zM0) {
            z2 = z8;
            p0(4);
            byte[] bArr2 = this.D;
            ByteBuffer byteBuffer2 = this.H;
            if (z2) {
                byteBuffer.rewind();
                ci.d.f(seekableByteChannel, byteBuffer);
                long jB = ci.d.b(bArr, 0, 4);
                byteBuffer2.rewind();
                ci.d.f(seekableByteChannel, byteBuffer2);
                ((w0) seekableByteChannel).I(jB, h0.b(0, bArr2).longValue());
            } else {
                p0(4);
                byteBuffer2.rewind();
                ci.d.f(seekableByteChannel, byteBuffer2);
                seekableByteChannel.position(h0.b(0, bArr2).longValue());
            }
            byteBuffer.rewind();
            ci.d.f(seekableByteChannel, byteBuffer);
            if (!Arrays.equals(bArr, g0.f36700d)) {
                throw new ZipException("Archive's ZIP64 end of central directory locator is corrupt.");
            }
            if (z2) {
                p0(16);
                byteBuffer.rewind();
                ci.d.f(seekableByteChannel, byteBuffer);
                this.L = ci.d.b(bArr, 0, 4);
                p0(24);
                byteBuffer2.rewind();
                ci.d.f(seekableByteChannel, byteBuffer2);
                long jLongValue = h0.b(0, bArr2).longValue();
                this.M = jLongValue;
                ((w0) seekableByteChannel).I(this.L, jLongValue);
            } else {
                p0(44);
                byteBuffer2.rewind();
                ci.d.f(seekableByteChannel, byteBuffer2);
                this.L = 0L;
                long jLongValue2 = h0.b(0, bArr2).longValue();
                this.M = jLongValue2;
                seekableByteChannel.position(jLongValue2);
            }
        } else {
            long jPosition = seekableByteChannel.position();
            if (z8) {
                p0(6);
                ByteBuffer byteBuffer3 = this.K;
                byteBuffer3.rewind();
                ci.d.f(seekableByteChannel, byteBuffer3);
                z2 = z8;
                this.L = (int) ci.d.b(this.G, 0, 2);
                p0(8);
                byteBuffer.rewind();
                ci.d.f(seekableByteChannel, byteBuffer);
                long jB2 = ci.d.b(bArr, 0, 4);
                this.M = jB2;
                ((w0) seekableByteChannel).I(this.L, jB2);
            } else {
                z2 = z8;
                p0(12);
                byteBuffer.rewind();
                ci.d.f(seekableByteChannel, byteBuffer);
                long jB3 = ci.d.b(bArr, 0, 4);
                byteBuffer.rewind();
                ci.d.f(seekableByteChannel, byteBuffer);
                this.L = 0L;
                long jB4 = ci.d.b(bArr, 0, 4);
                this.M = jB4;
                long jMax = Long.max((jPosition - jB3) - jB4, 0L);
                this.O = jMax;
                seekableByteChannel.position(this.M + jMax);
            }
        }
        this.N = seekableByteChannel.position();
        byteBuffer.rewind();
        ci.d.f(seekableByteChannel, byteBuffer);
        long jB5 = ci.d.b(bArr, 0, 4);
        long j = R;
        if (jB5 != j) {
            seekableByteChannel.position(this.O);
            byteBuffer.rewind();
            ci.d.f(seekableByteChannel, byteBuffer);
            if (Arrays.equals(bArr, g0.f36697a)) {
                throw new IOException("Central directory is empty, can't expand corrupt archive.");
            }
        }
        while (jB5 == j) {
            ByteBuffer byteBuffer4 = this.J;
            byteBuffer4.rewind();
            ci.d.f(seekableByteChannel, byteBuffer4);
            p0 p0Var = new p0("");
            p0Var.f36740a = -1;
            p0Var.f36741b = -1L;
            p0Var.f36743d = i11;
            p0Var.F = new i();
            p0Var.G = -1L;
            p0Var.H = -1L;
            p0Var.K = -1L;
            p0Var.n("");
            byte[] bArr3 = this.F;
            p0Var.f36743d = (((int) ci.d.b(bArr3, i11, 2)) >> i10) & 15;
            ci.d.b(bArr3, 2, 2);
            int iB = (int) ci.d.b(bArr3, i12, 2);
            i iVar = new i();
            iVar.f36707b = (iB & 8) != 0 ? 1 : i11;
            boolean z10 = (iB & 2048) != 0 ? 1 : i11;
            iVar.f36706a = z10;
            boolean z11 = (iB & 64) != 0 ? 1 : i11;
            iVar.f36709d = z11;
            if (z11 != 0) {
                iVar.f36708c = true;
            }
            iVar.f36708c = (iB & 1) != 0 ? 1 : i11;
            iVar.f36710e = (iB & 2) != 0 ? 8192 : CodedOutputStream.DEFAULT_BUFFER_SIZE;
            iVar.f36711f = (iB & 4) != 0 ? 3 : 2;
            k kVar2 = z10 != 0 ? j0.f36714a : this.f36754c;
            p0Var.F = iVar;
            ci.d.b(bArr3, i12, 2);
            ByteBuffer byteBuffer5 = byteBuffer;
            p0Var.setMethod((int) ci.d.b(bArr3, 6, 2));
            p0Var.setTime(x0.b(ci.d.b(bArr3, 8, i12)));
            boolean z12 = z10;
            p0Var.setCrc(ci.d.b(bArr3, 12, i12));
            long jB6 = ci.d.b(bArr3, 16, i12);
            if (jB6 < 0) {
                throw new IOException("broken archive, entry with negative compressed size");
            }
            p0Var.setCompressedSize(jB6);
            long jB7 = ci.d.b(bArr3, 20, i12);
            if (jB7 < 0) {
                throw new IOException("broken archive, entry with negative size");
            }
            p0Var.setSize(jB7);
            int iB2 = (int) ci.d.b(bArr3, 24, 2);
            if (iB2 < 0) {
                throw new IOException("broken archive, entry with negative fileNameLen");
            }
            byte[] bArr4 = bArr;
            int iB3 = (int) ci.d.b(bArr3, 26, 2);
            if (iB3 < 0) {
                throw new IOException("broken archive, entry with negative extraLen");
            }
            long j10 = j;
            int iB4 = (int) ci.d.b(bArr3, 28, 2);
            if (iB4 < 0) {
                throw new IOException("broken archive, entry with negative commentLen");
            }
            p0Var.I = (int) ci.d.b(bArr3, 30, 2);
            p0Var.f36742c = (int) ci.d.b(bArr3, 32, 2);
            p0Var.f36744e = ci.d.b(bArr3, 34, 4);
            byte[] bArrH = ci.d.h(seekableByteChannel, iB2);
            if (bArrH.length < iB2) {
                throw new EOFException();
            }
            p0Var.n(kVar2.a(bArrH));
            p0Var.E = bArrH;
            long jB8 = ci.d.b(bArr3, 38, 4);
            String str = "broken archive, entry with negative size";
            p0Var.G = jB8 + this.O;
            this.f36752a.add(p0Var);
            byte[] bArrH2 = ci.d.h(seekableByteChannel, iB3);
            if (bArrH2.length < iB3) {
                throw new EOFException();
            }
            try {
                try {
                    p0Var.i(h.b(bArrH2, false, f0.f36690b), false);
                    k0 k0VarE = p0Var.e(c0.f36678f);
                    if (k0VarE != null && !(k0VarE instanceof c0)) {
                        throw new ZipException("archive contains unparseable zip64 extra field");
                    }
                    c0 c0Var = (c0) k0VarE;
                    if (c0Var != null) {
                        boolean z13 = p0Var.f36741b == 4294967295L;
                        boolean z14 = p0Var.getCompressedSize() == 4294967295L;
                        boolean z15 = p0Var.G == 4294967295L;
                        kVar = kVar2;
                        boolean z16 = p0Var.I == 65535;
                        byte[] bArr5 = c0Var.f36683e;
                        if (bArr5 != null) {
                            int i13 = (z13 ? 8 : 0) + (z14 ? 8 : 0) + (z15 ? 8 : 0) + (z16 ? 4 : 0);
                            if (bArr5.length < i13) {
                                StringBuilder sbD = x8.b.d("Central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length ", i13, " but is ");
                                sbD.append(c0Var.f36683e.length);
                                throw new ZipException(sbD.toString());
                            }
                            if (z13) {
                                c0Var.f36679a = new h0(c0Var.f36683e, 0);
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z14) {
                                c0Var.f36680b = new h0(c0Var.f36683e, i4);
                                i4 += 8;
                            }
                            if (z15) {
                                c0Var.f36681c = new h0(c0Var.f36683e, i4);
                                i4 += 8;
                            }
                            if (z16) {
                                c0Var.f36682d = new t0(c0Var.f36683e, i4);
                            }
                        } else {
                            str = str;
                        }
                        if (z13) {
                            long jLongValue3 = c0Var.f36679a.f36705a.longValue();
                            if (jLongValue3 < 0) {
                                throw new IOException(str);
                            }
                            p0Var.setSize(jLongValue3);
                        } else if (z14) {
                            c0Var.f36679a = new h0(p0Var.f36741b);
                        }
                        if (z14) {
                            long jLongValue4 = c0Var.f36680b.f36705a.longValue();
                            if (jLongValue4 < 0) {
                                throw new IOException("broken archive, entry with negative compressed size");
                            }
                            p0Var.setCompressedSize(jLongValue4);
                        } else if (z13) {
                            c0Var.f36680b = new h0(p0Var.getCompressedSize());
                        }
                        if (z15) {
                            p0Var.G = c0Var.f36681c.f36705a.longValue();
                        }
                        if (z16) {
                            p0Var.I = c0Var.f36682d.f36761a;
                        }
                    } else {
                        kVar = kVar2;
                    }
                    long j11 = p0Var.I;
                    if (j11 < 0) {
                        throw new IOException("broken archive, entry with negative disk number");
                    }
                    long j12 = p0Var.G;
                    if (j12 < 0) {
                        throw new IOException("broken archive, entry with negative local file header offset");
                    }
                    if (z2) {
                        long j13 = this.L;
                        if (j11 > j13) {
                            throw new IOException("local file header for " + p0Var.getName() + " starts on a later disk than central directory");
                        }
                        if (j11 == j13 && j12 > this.M) {
                            throw new IOException("local file header for " + p0Var.getName() + " starts after central directory");
                        }
                    } else if (j12 > this.N) {
                        throw new IOException("local file header for " + p0Var.getName() + " starts after central directory");
                    }
                    byte[] bArrH3 = ci.d.h(seekableByteChannel, iB4);
                    if (bArrH3.length < iB4) {
                        throw new EOFException();
                    }
                    p0Var.setComment(kVar.a(bArrH3));
                    if (!z12 && this.f36756e) {
                        map.put(p0Var, new q0(bArrH, bArrH3));
                    }
                    byteBuffer5.rewind();
                    ci.d.f(seekableByteChannel, byteBuffer5);
                    i11 = 0;
                    byteBuffer = byteBuffer5;
                    bArr = bArr4;
                    i12 = 4;
                    jB5 = ci.d.b(bArr4, 0, 4);
                    j = j10;
                    i10 = 8;
                } catch (ZipException e10) {
                    throw new IllegalArgumentException(e10.getMessage(), e10);
                }
            } catch (RuntimeException e11) {
                ZipException zipException = new ZipException("Invalid extra data in entry " + p0Var.getName());
                zipException.initCause(e11);
                throw zipException;
            }
        }
        return map;
    }

    public final void n0(HashMap map) throws IOException {
        for (p0 p0Var : this.f36752a) {
            int[] iArrO0 = o0(p0Var);
            int i4 = iArrO0[0];
            int i10 = iArrO0[1];
            p0(i4);
            byte[] bArrH = ci.d.h(this.f36755d, i10);
            if (bArrH.length < i10) {
                throw new EOFException();
            }
            try {
                p0Var.setExtra(bArrH);
                if (map.containsKey(p0Var)) {
                    q0 q0Var = (q0) map.get(p0Var);
                    byte[] bArr = q0Var.f36747a;
                    byte[] bArr2 = q0Var.f36748b;
                    int i11 = x0.f36785b;
                    k0 k0VarE = p0Var.e(q.f36746d);
                    String strC = x0.c(k0VarE instanceof q ? (q) k0VarE : null, bArr);
                    if (strC != null) {
                        p0Var.n(strC);
                    }
                    if (bArr2.length > 0) {
                        k0 k0VarE2 = p0Var.e(p.f36739d);
                        String strC2 = x0.c(k0VarE2 instanceof p ? (p) k0VarE2 : null, bArr2);
                        if (strC2 != null) {
                            p0Var.setComment(strC2);
                        }
                    }
                }
            } catch (RuntimeException e10) {
                ZipException zipException = new ZipException("Invalid extra data in entry " + p0Var.getName());
                zipException.initCause(e10);
                throw zipException;
            }
        }
    }

    public final int[] o0(p0 p0Var) throws IOException {
        long jPosition = p0Var.G;
        boolean z2 = this.C;
        SeekableByteChannel seekableByteChannel = this.f36755d;
        if (z2) {
            ((w0) seekableByteChannel).I(p0Var.I, jPosition + 26);
            jPosition = seekableByteChannel.position() - 26;
        } else {
            seekableByteChannel.position(26 + jPosition);
        }
        ByteBuffer byteBuffer = this.I;
        byteBuffer.rewind();
        ci.d.f(seekableByteChannel, byteBuffer);
        byteBuffer.flip();
        byte[] bArr = this.G;
        byteBuffer.get(bArr);
        int iB = (int) ci.d.b(bArr, 0, 2);
        byteBuffer.get(bArr);
        int iB2 = (int) ci.d.b(bArr, 0, 2);
        long j = jPosition + 30 + ((long) iB) + ((long) iB2);
        p0Var.H = j;
        if (p0Var.getCompressedSize() + j <= this.N) {
            return new int[]{iB, iB2};
        }
        throw new IOException("data for " + p0Var.getName() + " overlaps with central directory.");
    }

    public final void p0(int i4) throws IOException {
        SeekableByteChannel seekableByteChannel = this.f36755d;
        long jPosition = seekableByteChannel.position() + ((long) i4);
        if (jPosition > seekableByteChannel.size()) {
            throw new EOFException();
        }
        seekableByteChannel.position(jPosition);
    }

    public s0(SeekableByteChannel seekableByteChannel, String str, Charset charset, boolean z2, boolean z8) {
        LinkedList linkedList = new LinkedList();
        this.f36752a = linkedList;
        this.f36753b = new HashMap(509);
        this.f36757f = true;
        byte[] bArr = new byte[8];
        this.D = bArr;
        byte[] bArr2 = new byte[4];
        this.E = bArr2;
        byte[] bArr3 = new byte[42];
        this.F = bArr3;
        int i4 = 2;
        byte[] bArr4 = new byte[2];
        this.G = bArr4;
        this.H = ByteBuffer.wrap(bArr);
        this.I = ByteBuffer.wrap(bArr2);
        this.J = ByteBuffer.wrap(bArr3);
        this.K = ByteBuffer.wrap(bArr4);
        this.C = seekableByteChannel instanceof w0;
        Charset charset2 = o0.f36737l;
        int i10 = di.a.f20333a;
        this.f36754c = j0.a(charset);
        this.f36756e = z2;
        this.f36755d = seekableByteChannel;
        try {
            try {
                n0(l0());
                linkedList.forEach(new mi.f(this, i4));
                this.f36757f = false;
            } catch (Throwable th2) {
                this.f36757f = true;
                if (z8) {
                    SeekableByteChannel seekableByteChannel2 = this.f36755d;
                    byte[] bArr5 = di.c.f20336a;
                    if (seekableByteChannel2 != null) {
                        try {
                            seekableByteChannel2.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new IOException("Error reading Zip content from " + str, e10);
        }
    }
}
