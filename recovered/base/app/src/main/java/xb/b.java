package xb;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35887a;

    @Override // java.io.OutputStream
    public final void write(int i4) {
        this.f35887a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f35887a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i10) {
        int i11;
        if (i4 >= 0 && i4 <= bArr.length && i10 >= 0 && (i11 = i4 + i10) <= bArr.length && i11 >= 0) {
            this.f35887a += (long) i10;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
