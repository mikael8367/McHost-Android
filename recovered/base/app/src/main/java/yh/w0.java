package yh;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 implements SeekableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36777c;

    public w0(ArrayList arrayList) {
        this.f36775a = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public static SeekableByteChannel k(List list, OpenOption[] openOptionArr) throws IOException {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(list, "paths");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Files.newByteChannel((Path) it.next(), openOptionArr));
        }
        if (arrayList.size() == 1) {
            return (SeekableByteChannel) arrayList.get(0);
        }
        w0 w0Var = new w0(arrayList);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        SeekableByteChannel seekableByteChannel = (SeekableByteChannel) arrayList.get(0);
        seekableByteChannel.position(0L);
        byteBufferAllocate.rewind();
        seekableByteChannel.read(byteBufferAllocate);
        if (ci.d.b(byteBufferAllocate.array(), 0, 4) == 134695760) {
            seekableByteChannel.position(0L);
            return w0Var;
        }
        seekableByteChannel.position(0L);
        throw new IOException("The first ZIP split segment does not begin with split ZIP file signature");
    }

    public final synchronized void I(long j, long j10) {
        try {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            for (int i4 = 0; i4 < j; i4++) {
                j10 += ((SeekableByteChannel) this.f36775a.get(i4)).size();
            }
            position(j10);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Iterator it = this.f36775a.iterator();
        IOException iOException = null;
        while (it.hasNext()) {
            try {
                ((SeekableByteChannel) it.next()).close();
            } catch (IOException e10) {
                if (iOException == null) {
                    iOException = e10;
                }
            }
        }
        if (iOException != null) {
            throw new IOException("failed to close wrapped channel", iOException);
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f36775a.stream().allMatch(new ci.f(0));
    }

    @Override // java.nio.channels.SeekableByteChannel
    public final long position() {
        return this.f36776b;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public final synchronized int read(ByteBuffer byteBuffer) {
        try {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            int i4 = 0;
            if (!byteBuffer.hasRemaining()) {
                return 0;
            }
            while (byteBuffer.hasRemaining() && this.f36777c < this.f36775a.size()) {
                SeekableByteChannel seekableByteChannel = (SeekableByteChannel) this.f36775a.get(this.f36777c);
                int i10 = seekableByteChannel.read(byteBuffer);
                if (i10 == -1) {
                    this.f36777c++;
                } else {
                    if (seekableByteChannel.position() >= seekableByteChannel.size()) {
                        this.f36777c++;
                    }
                    i4 += i10;
                }
            }
            if (i4 <= 0) {
                return -1;
            }
            this.f36776b += (long) i4;
            return i4;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    public final long size() throws ClosedChannelException {
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        Iterator it = this.f36775a.iterator();
        long size = 0;
        while (it.hasNext()) {
            size += ((SeekableByteChannel) it.next()).size();
        }
        return size;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public final SeekableByteChannel truncate(long j) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public final synchronized SeekableByteChannel position(long j) {
        try {
            if (j < 0) {
                throw new IllegalArgumentException("Negative position: " + j);
            }
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            this.f36776b = j;
            int i4 = 0;
            while (i4 < this.f36775a.size()) {
                SeekableByteChannel seekableByteChannel = (SeekableByteChannel) this.f36775a.get(i4);
                long size = seekableByteChannel.size();
                long j10 = -1;
                if (j == -1) {
                    j10 = j;
                    j = 0;
                } else if (j <= size) {
                    this.f36777c = i4;
                } else {
                    j10 = j - size;
                    j = size;
                }
                seekableByteChannel.position(j);
                i4++;
                j = j10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }
}
