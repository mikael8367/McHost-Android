package e4;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f20620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f20621b;

    public a(f fVar) {
        this.f20621b = fVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j10 = this.f20620a;
            f fVar = this.f20621b;
            if (j10 != j) {
                if (j10 >= 0 && j >= j10 + ((long) fVar.f20622a.available())) {
                    return -1;
                }
                fVar.I(j);
                this.f20620a = j;
            }
            if (i10 > fVar.f20622a.available()) {
                i10 = fVar.f20622a.available();
            }
            int i11 = fVar.read(bArr, i4, i10);
            if (i11 >= 0) {
                this.f20620a += (long) i11;
                return i11;
            }
        } catch (IOException unused) {
        }
        this.f20620a = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
