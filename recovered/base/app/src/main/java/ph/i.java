package ph;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface i extends f0, WritableByteChannel {
    i J(int i4, byte[] bArr);

    i L(String str);

    i R(long j);

    h c();

    i f0(k kVar);

    @Override // ph.f0, java.io.Flushable
    void flush();

    i p();

    i write(byte[] bArr);

    i writeByte(int i4);

    i writeInt(int i4);

    i writeShort(int i4);
}
