package ph;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface j extends h0, ReadableByteChannel {
    String A(long j);

    String O(Charset charset);

    boolean T(long j);

    void V(long j, h hVar);

    String W();

    String Z();

    h c();

    void d0(long j);

    long i0();

    InputStream k0();

    k l(long j);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j);

    byte[] t();

    int w(x xVar);

    long z(a0 a0Var);
}
