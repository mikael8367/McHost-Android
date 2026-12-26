package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rh0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12424a;

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f12424a) {
            case 0:
                return -1;
            default:
                return 0;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        switch (this.f12424a) {
            case 1:
                return j;
            default:
                return super.skip(j);
        }
    }
}
