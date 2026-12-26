package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface f20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f7832a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    void b(ByteBuffer byteBuffer);

    j00 c(j00 j00Var);

    void d(i10 i10Var);

    boolean zzc();

    void zze();

    ByteBuffer zzf();

    boolean zzg();

    void zzj();

    default long a(long j) {
        return j;
    }
}
