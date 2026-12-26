package yh;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends ei.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Charset f36737l = StandardCharsets.UTF_8;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f36738k;

    public final s0 x() {
        long j;
        ei.a aVar = this.f21233e;
        if (aVar == null) {
            throw new IllegalStateException("origin == null");
        }
        OpenOption[] openOptionArr = this.f21238h;
        if (openOptionArr.length == 0) {
            openOptionArr = new OpenOption[]{StandardOpenOption.READ};
        }
        if (aVar == null) {
            throw new IllegalStateException("origin == null");
        }
        final Path path = ((File) aVar.f21232e).toPath();
        long j10 = this.f36738k;
        FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.READ);
        ArrayList arrayList = new ArrayList();
        try {
            if (s0.m0(fileChannelOpen)) {
                fileChannelOpen.position(fileChannelOpen.position() + 16);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                ci.d.f(fileChannelOpen, byteBufferAllocate);
                byteBufferAllocate.flip();
                j = ((long) byteBufferAllocate.getInt()) & 4294967295L;
            } else {
                fileChannelOpen.position(fileChannelOpen.position() + 4);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
                ci.d.f(fileChannelOpen, byteBufferAllocate2);
                byteBufferAllocate2.flip();
                j = (byteBufferAllocate2.getShort() & 65535) + 1;
            }
            final long j11 = j;
            if (j11 > Math.min(j10, 2147483647L)) {
                throw new IOException("Too many disks for zip archive, max=" + Math.min(j10, 2147483647L) + " actual=" + j11);
            }
            SeekableByteChannel seekableByteChannelK = fileChannelOpen;
            if (j11 > 1) {
                fileChannelOpen.close();
                final Path parent = path.getParent();
                final String strA = di.b.a(path.getFileName().toString());
                seekableByteChannelK = w0.k((List) IntStream.range(0, (int) j11).mapToObj(new IntFunction() { // from class: yh.l0
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i4) {
                        if (i4 == j11 - 1) {
                            return path;
                        }
                        int i10 = i4 + 1;
                        Integer numValueOf = Integer.valueOf(i10);
                        String str = strA;
                        String str2 = String.format("%s.z%02d", str, numValueOf);
                        Path path2 = parent;
                        Path pathResolve = path2.resolve(str2);
                        if (!Files.exists(pathResolve, new LinkOption[0])) {
                            Path pathResolve2 = path2.resolve(String.format("%s.Z%02d", str, Integer.valueOf(i10)));
                            if (Files.exists(pathResolve2, new LinkOption[0])) {
                                return pathResolve2;
                            }
                        }
                        return pathResolve;
                    }
                }).collect(Collectors.toList()), openOptionArr);
            }
            return new s0(seekableByteChannelK, path.toString(), this.f21236f, this.j, false);
        } catch (Throwable th2) {
            byte[] bArr = di.c.f20336a;
            if (fileChannelOpen != null) {
                try {
                    fileChannelOpen.close();
                } catch (IOException unused) {
                }
            }
            arrayList.forEach(new m0());
            throw th2;
        }
    }
}
