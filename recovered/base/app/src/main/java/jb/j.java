package jb;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f24937c;

    public j(l lVar, i iVar) {
        this.f24937c = lVar;
        this.f24935a = lVar.r0(iVar.f24933a + 4);
        this.f24936b = iVar.f24934b;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        if ((i4 | i10) < 0 || i10 > bArr.length - i4) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f24936b;
        if (i11 <= 0) {
            return -1;
        }
        if (i10 > i11) {
            i10 = i11;
        }
        int i12 = this.f24935a;
        l lVar = this.f24937c;
        lVar.o0(i12, bArr, i4, i10);
        this.f24935a = lVar.r0(this.f24935a + i10);
        this.f24936b -= i10;
        return i10;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f24936b == 0) {
            return -1;
        }
        l lVar = this.f24937c;
        lVar.f24938a.seek(this.f24935a);
        int i4 = lVar.f24938a.read();
        this.f24935a = lVar.r0(this.f24935a + 1);
        this.f24936b--;
        return i4;
    }
}
