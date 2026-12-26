package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = new t(Internal.EMPTY_BYTE_ARRAY);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final q byteArrayCopier;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    static {
        byteArrayCopier = c.a() ? new o(1) : new o(0);
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new m();
    }

    private static ByteString balancedConcat(Iterator<ByteString> it, int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException(s.f0.n("length (", i4, ") must be >= 1"));
        }
        if (i4 == 1) {
            return it.next();
        }
        int i10 = i4 >>> 1;
        return balancedConcat(it, i10).concat(balancedConcat(it, i4 - i10));
    }

    public static void checkIndex(int i4, int i10) {
        if (((i10 - (i4 + 1)) | i4) < 0) {
            if (i4 >= 0) {
                throw new ArrayIndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index > length: ", i4, i10, ", "));
            }
            throw new ArrayIndexOutOfBoundsException(l.c.e(i4, "Index < 0: "));
        }
    }

    public static int checkRange(int i4, int i10, int i11) {
        int i12 = i10 - i4;
        if ((i4 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(s.f0.n("Beginning index: ", i4, " < 0"));
        }
        if (i10 < i4) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Beginning index larger than ending index: ", i4, i10, ", "));
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("End index: ", i10, i11, " >= "));
    }

    public static ByteString copyFrom(byte[] bArr, int i4, int i10) {
        checkRange(i4, i4 + i10, bArr.length);
        return new t(byteArrayCopier.a(bArr, i4, i10));
    }

    public static ByteString copyFromUtf8(String str) {
        return new t(str.getBytes(Internal.UTF_8));
    }

    public static final ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String str, int i4) {
        int iHexDigit = hexDigit(str.charAt(i4));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Invalid hexString ", str, " must only contain [0-9a-fA-F] but contained ");
        sbO.append(str.charAt(i4));
        sbO.append(" at index ");
        sbO.append(i4);
        throw new NumberFormatException(sbO.toString());
    }

    public static ByteString fromHex(String str) {
        if (str.length() % 2 != 0) {
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Invalid hexString ", str, " of length ");
            sbO.append(str.length());
            sbO.append(" must be even.");
            throw new NumberFormatException(sbO.toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = i4 * 2;
            bArr[i4] = (byte) (extractHexDigit(str, i10 + 1) | (extractHexDigit(str, i10) << 4));
        }
        return new t(bArr);
    }

    private static int hexDigit(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        if (c10 < 'a' || c10 > 'f') {
            return -1;
        }
        return c10 - 'W';
    }

    public static r newCodedBuilder(int i4) {
        return new r(i4);
    }

    public static Output newOutput(int i4) {
        return new Output(i4);
    }

    private static ByteString readChunk(InputStream inputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i10 = 0;
        while (i10 < i4) {
            int i11 = inputStream.read(bArr, i10, i4 - i10);
            if (i11 == -1) {
                break;
            }
            i10 += i11;
        }
        if (i10 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i10);
    }

    public static ByteString readFrom(InputStream inputStream) {
        return readFrom(inputStream, MIN_READ_FROM_CHUNK_SIZE, MAX_READ_FROM_CHUNK_SIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b10) {
        return b10 & 255;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return z4.h(this);
        }
        return z4.h(substring(0, 47)) + "...";
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public static ByteString wrap(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new k3(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i4);

    public final ByteString concat(ByteString byteString) {
        if (Integer.MAX_VALUE - size() < byteString.size()) {
            throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + byteString.size());
        }
        if (byteString.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return byteString;
        }
        int size = byteString.size() + size();
        if (size < CONCATENATE_BY_COPY_SIZE) {
            int size2 = size();
            int size3 = byteString.size();
            byte[] bArr = new byte[size2 + size3];
            copyTo(bArr, 0, 0, size2);
            byteString.copyTo(bArr, 0, size2, size3);
            return wrap(bArr);
        }
        if (this instanceof w3) {
            w3 w3Var = (w3) this;
            ByteString byteString2 = w3Var.f18620c;
            int size4 = byteString.size() + byteString2.size();
            ByteString byteString3 = w3Var.f18619b;
            if (size4 < CONCATENATE_BY_COPY_SIZE) {
                int size5 = byteString2.size();
                int size6 = byteString.size();
                byte[] bArr2 = new byte[size5 + size6];
                byteString2.copyTo(bArr2, 0, 0, size5);
                byteString.copyTo(bArr2, 0, size5, size6);
                return new w3(byteString3, wrap(bArr2));
            }
            if (byteString3.getTreeDepth() > byteString2.getTreeDepth() && w3Var.f18622e > byteString.getTreeDepth()) {
                return new w3(byteString3, new w3(byteString2, byteString));
            }
        }
        if (size >= w3.a(Math.max(getTreeDepth(), byteString.getTreeDepth()) + 1)) {
            return new w3(this, byteString);
        }
        v2 v2Var = new v2(1);
        v2Var.a(this);
        v2Var.a(byteString);
        ArrayDeque arrayDeque = (ArrayDeque) v2Var.f18597a;
        ByteString w3Var2 = (ByteString) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            w3Var2 = new w3((ByteString) arrayDeque.pop(), w3Var2);
        }
        return w3Var2;
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i4) {
        copyTo(bArr, 0, i4, size());
    }

    public abstract void copyToInternal(byte[] bArr, int i4, int i10, int i11);

    public final boolean endsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(size() - byteString.size()).equals(byteString);
    }

    public abstract boolean equals(Object obj);

    public abstract int getTreeDepth();

    public final int hashCode() {
        int iPartialHash = this.hash;
        if (iPartialHash == 0) {
            int size = size();
            iPartialHash = partialHash(size, 0, size);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.hash = iPartialHash;
        }
        return iPartialHash;
    }

    public abstract byte internalByteAt(int i4);

    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public abstract CodedInputStream newCodedInput();

    public abstract InputStream newInput();

    public abstract int partialHash(int i4, int i10, int i11);

    public abstract int partialIsValidUtf8(int i4, int i10, int i11);

    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(0, byteString.size()).equals(byteString);
    }

    public final ByteString substring(int i4) {
        return substring(i4, size());
    }

    public abstract ByteString substring(int i4, int i10);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString(String str) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e10) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e10);
            throw unsupportedEncodingException;
        }
    }

    public abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(Internal.UTF_8);
    }

    public abstract void writeTo(ByteOutput byteOutput);

    public abstract void writeTo(OutputStream outputStream);

    public final void writeTo(OutputStream outputStream, int i4, int i10) {
        checkRange(i4, i4 + i10, size());
        if (i10 > 0) {
            writeToInternal(outputStream, i4, i10);
        }
    }

    public abstract void writeToInternal(OutputStream outputStream, int i4, int i10);

    public abstract void writeToReverse(ByteOutput byteOutput);

    public static Output newOutput() {
        return new Output(CONCATENATE_BY_COPY_SIZE);
    }

    public static ByteString readFrom(InputStream inputStream, int i4) {
        return readFrom(inputStream, i4, i4);
    }

    @Deprecated
    public final void copyTo(byte[] bArr, int i4, int i10, int i11) {
        checkRange(i4, i4 + i11, size());
        checkRange(i10, i10 + i11, bArr.length);
        if (i11 > 0) {
            copyToInternal(bArr, i4, i10, i11);
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public Iterator<Byte> iterator2() {
        return new l(this);
    }

    public static ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static ByteString readFrom(InputStream inputStream, int i4, int i10) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            ByteString chunk = readChunk(inputStream, i4);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            i4 = Math.min(i4 * 2, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Output extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList<ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        public Output(int i4) {
            if (i4 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.initialCapacity = i4;
            this.flushedBuffers = new ArrayList<>();
            this.buffer = new byte[i4];
        }

        private void flushFullBuffer(int i4) {
            this.flushedBuffers.add(new t(this.buffer));
            int length = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = length;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(i4, length >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int i4 = this.bufferPos;
            byte[] bArr = this.buffer;
            if (i4 >= bArr.length) {
                this.flushedBuffers.add(new t(this.buffer));
                this.buffer = EMPTY_BYTE_ARRAY;
            } else if (i4 > 0) {
                this.flushedBuffers.add(new t(Arrays.copyOf(bArr, i4)));
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }

        public synchronized void reset() {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
        }

        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }

        public synchronized ByteString toByteString() {
            flushLastBuffer();
            return ByteString.copyFrom(this.flushedBuffers);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i4) {
            try {
                if (this.bufferPos == this.buffer.length) {
                    flushFullBuffer(1);
                }
                byte[] bArr = this.buffer;
                int i10 = this.bufferPos;
                this.bufferPos = i10 + 1;
                bArr[i10] = (byte) i4;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public void writeTo(OutputStream outputStream) throws IOException {
            int i4;
            ByteString[] byteStringArr;
            byte[] bArr;
            int i10;
            synchronized (this) {
                byteStringArr = (ByteString[]) this.flushedBuffers.toArray(new ByteString[0]);
                bArr = this.buffer;
                i10 = this.bufferPos;
            }
            for (ByteString byteString : byteStringArr) {
                byteString.writeTo(outputStream);
            }
            outputStream.write(Arrays.copyOf(bArr, i10));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i4, int i10) {
            try {
                byte[] bArr2 = this.buffer;
                int length = bArr2.length;
                int i11 = this.bufferPos;
                if (i10 <= length - i11) {
                    System.arraycopy(bArr, i4, bArr2, i11, i10);
                    this.bufferPos += i10;
                } else {
                    int length2 = bArr2.length - i11;
                    System.arraycopy(bArr, i4, bArr2, i11, length2);
                    int i12 = i10 - length2;
                    flushFullBuffer(i12);
                    System.arraycopy(bArr, i4 + length2, this.buffer, 0, i12);
                    this.bufferPos = i12;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer, int i4) {
        checkRange(0, i4, byteBuffer.remaining());
        byte[] bArr = new byte[i4];
        byteBuffer.get(bArr);
        return new t(bArr);
    }

    public static ByteString wrap(byte[] bArr) {
        return new t(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    public static ByteString wrap(byte[] bArr, int i4, int i10) {
        return new p(bArr, i4, i10);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strTruncateAndEscapeForDisplay = truncateAndEscapeForDisplay();
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strTruncateAndEscapeForDisplay, "\">");
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString copyFrom(String str, String str2) {
        return new t(str.getBytes(str2));
    }

    public static ByteString copyFrom(String str, Charset charset) {
        return new t(str.getBytes(charset));
    }

    public static ByteString copyFrom(Iterable<ByteString> iterable) {
        int size;
        if (!(iterable instanceof Collection)) {
            Iterator<ByteString> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        } else {
            size = ((Collection) iterable).size();
        }
        if (size == 0) {
            return EMPTY;
        }
        return balancedConcat(iterable.iterator(), size);
    }
}
