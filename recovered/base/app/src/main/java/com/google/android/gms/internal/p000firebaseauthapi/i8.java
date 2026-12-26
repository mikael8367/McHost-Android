package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16516a = d.a(new byte[0]);

    public static final d a(int i4) {
        return d.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i4).array());
    }

    public static final d b(int i4) {
        return d.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i4).array());
    }
}
