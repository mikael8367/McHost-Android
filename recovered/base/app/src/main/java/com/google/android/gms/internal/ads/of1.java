package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class of1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pn1 f11308a = pn1.a(new byte[0]);

    public static final pn1 a(int i4) {
        return pn1.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i4).array());
    }

    public static final pn1 b(int i4) {
        return pn1.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i4).array());
    }
}
