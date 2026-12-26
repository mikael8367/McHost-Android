package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13536e;

    public /* synthetic */ ua(ByteBuffer byteBuffer, long j, long j10, long j11, ByteBuffer byteBuffer2) {
        this.f13535d = byteBuffer;
        this.f13532a = j;
        this.f13533b = j10;
        this.f13534c = j11;
        this.f13536e = byteBuffer2;
    }

    public ua(AudioTrack audioTrack) {
        this.f13535d = audioTrack;
        this.f13536e = new AudioTimestamp();
    }
}
