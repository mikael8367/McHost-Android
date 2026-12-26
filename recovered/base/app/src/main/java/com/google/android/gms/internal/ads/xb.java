package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xb extends et1 {
    static {
        ft1.e(xb.class);
    }

    public xb(mz mzVar, wb wbVar) {
        ByteBuffer byteBuffer = mzVar.f10724a;
        long jLimit = byteBuffer.limit();
        this.f7714b = mzVar;
        this.f7716d = mzVar.I();
        byteBuffer.position((int) (mzVar.I() + jLimit));
        this.f7717e = mzVar.I();
        this.f7713a = wbVar;
    }

    @Override // com.google.android.gms.internal.ads.et1
    public final String toString() {
        String string = this.f7714b.toString();
        return a4.a.h("model(", string, s.f0.h(7, string), ")");
    }

    @Override // com.google.android.gms.internal.ads.et1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
