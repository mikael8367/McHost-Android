package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ta implements sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13184c;

    public ta(FileChannel fileChannel, long j, long j10) {
        this.f13184c = fileChannel;
        this.f13182a = j;
        this.f13183b = j10;
    }

    public void a(Exception exc) throws Exception {
        boolean z2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f13184c) == null) {
            this.f13184c = exc;
        }
        if (this.f13182a == -9223372036854775807L) {
            synchronized (px1.f11765o) {
                z2 = px1.f11767q > 0;
            }
            if (!z2) {
                this.f13182a = 200 + jElapsedRealtime;
            }
        }
        long j = this.f13182a;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.f13183b = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.f13184c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.f13184c;
        this.f13184c = null;
        this.f13182a = -9223372036854775807L;
        this.f13183b = -9223372036854775807L;
        throw exc3;
    }

    @Override // com.google.android.gms.internal.ads.sa
    public void c(MessageDigest[] messageDigestArr, long j, int i4) throws IOException {
        MappedByteBuffer map = ((FileChannel) this.f13184c).map(FileChannel.MapMode.READ_ONLY, this.f13182a + j, i4);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.gms.internal.ads.sa
    public long zza() {
        return this.f13183b;
    }

    public ta(zx1 zx1Var) {
        this.f13182a = -9223372036854775807L;
        this.f13183b = -9223372036854775807L;
    }

    public ta(long j, long j10, TimeUnit timeUnit) {
        this.f13182a = j;
        this.f13183b = j10;
        this.f13184c = timeUnit;
    }
}
