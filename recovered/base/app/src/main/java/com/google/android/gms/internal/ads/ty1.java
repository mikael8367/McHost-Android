package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ty1 extends au1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13377a;

    public ty1(IllegalStateException illegalStateException, uy1 uy1Var) {
        super("Decoder failed: ".concat(String.valueOf(uy1Var == null ? null : uy1Var.f13711a)), illegalStateException);
        boolean z2 = illegalStateException instanceof MediaCodec.CodecException;
        if (z2) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f13377a = z2 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
