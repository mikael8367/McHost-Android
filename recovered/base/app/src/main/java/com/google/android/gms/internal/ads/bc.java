package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bc extends dt1 {
    public final /* synthetic */ int E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc(String str, int i4) {
        super(str);
        this.E = i4;
    }

    @Override // com.google.android.gms.internal.ads.dt1
    public final void b(ByteBuffer byteBuffer) {
        switch (this.E) {
            case 0:
                byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
                break;
        }
    }

    private final void d(ByteBuffer byteBuffer) {
    }
}
