package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface ry1 {
    void a(ArrayList arrayList);

    ByteBuffer b(int i4);

    void c(Bundle bundle);

    void d(Surface surface);

    void h(int i4);

    int i(MediaCodec.BufferInfo bufferInfo);

    void j(int i4);

    default boolean l(ps0 ps0Var) {
        return false;
    }

    default void m(cr0 cr0Var) {
        cr0Var.run();
    }

    void n(int i4, int i10, int i11, long j);

    void o(int i4, long j);

    void p(int i4, yt1 yt1Var, long j, int i10);

    int zze();

    MediaFormat zzg();

    ByteBuffer zzh(int i4);

    void zzk();

    void zzl();

    void zzo();
}
