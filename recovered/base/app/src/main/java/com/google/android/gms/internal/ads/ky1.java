package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ky1 implements ry1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9981f;

    public /* synthetic */ ky1(MediaCodec mediaCodec, HandlerThread handlerThread, sy1 sy1Var, u50 u50Var) {
        this.f9978c = mediaCodec;
        this.f9979d = new oy1(handlerThread);
        this.f9980e = sy1Var;
        this.f9981f = u50Var;
        this.f9976a = 0;
    }

    public static String g(int i4, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i4 == 1) {
            sb2.append("Audio");
        } else if (i4 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i4);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void a(ArrayList arrayList) {
        ((MediaCodec) this.f9978c).subscribeToVendorParameters(arrayList);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public ByteBuffer b(int i4) {
        return ((MediaCodec) this.f9978c).getOutputBuffer(i4);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void c(Bundle bundle) {
        ((sy1) this.f9980e).b(bundle);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void d(Surface surface) {
        ((MediaCodec) this.f9978c).setOutputSurface(surface);
    }

    public boolean e(int i4, int i10) {
        n0.f fVar = (n0.f) this.f9979d;
        int i11 = this.f9976a;
        return androidx.compose.ui.node.b.a((x0.m) fVar.f28281a[i4 + i11], (x0.m) ((n0.f) this.f9980e).f28281a[i11 + i10]) != 0;
    }

    public void f(MediaFormat mediaFormat, Surface surface, int i4) {
        u50 u50Var;
        LoudnessCodecController loudnessCodecController;
        oy1 oy1Var = (oy1) this.f9979d;
        MediaCodec mediaCodec = (MediaCodec) this.f9978c;
        iz.N(oy1Var.f11432c == null);
        HandlerThread handlerThread = oy1Var.f11431b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(oy1Var, handler);
        oy1Var.f11432c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i4);
        Trace.endSection();
        ((sy1) this.f9980e).mo39zza();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (u50Var = (u50) this.f9981f) != null && ((loudnessCodecController = (LoudnessCodecController) u50Var.f13492c) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            iz.N(((HashSet) u50Var.f13491b).add(mediaCodec));
        }
        this.f9976a = 1;
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void h(int i4) {
        ((MediaCodec) this.f9978c).releaseOutputBuffer(i4, false);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public int i(MediaCodec.BufferInfo bufferInfo) {
        ((sy1) this.f9980e).zzg();
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            try {
                oy1Var.b();
                if (oy1Var.f11440l > 0 || oy1Var.f11441m) {
                    return -1;
                }
                androidx.datastore.preferences.protobuf.k kVar = oy1Var.f11434e;
                int i4 = kVar.f1323b;
                int i10 = kVar.f1324c;
                if (i4 == i10) {
                    return -1;
                }
                if (i4 == i10) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i11 = ((int[]) kVar.f1326e)[i4];
                kVar.f1323b = kVar.f1325d & (i4 + 1);
                if (i11 >= 0) {
                    if (oy1Var.f11437h == null) {
                        throw null;
                    }
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) oy1Var.f11435f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i11 == -2) {
                    oy1Var.f11437h = (MediaFormat) oy1Var.f11436g.remove();
                    i11 = -2;
                }
                return i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void j(int i4) {
        ((MediaCodec) this.f9978c).setVideoScalingMode(i4);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public boolean l(ps0 ps0Var) {
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            oy1Var.f11443o = ps0Var;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void m(cr0 cr0Var) {
        yo0 yo0Var = new yo0(16, this, cr0Var);
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            oy1Var.b();
            yo0Var.run();
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void n(int i4, int i10, int i11, long j) {
        ((sy1) this.f9980e).e(i4, i10, i11, j);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void o(int i4, long j) {
        ((MediaCodec) this.f9978c).releaseOutputBuffer(i4, j);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void p(int i4, yt1 yt1Var, long j, int i10) {
        ((sy1) this.f9980e).a(i4, yt1Var, j, i10);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public int zze() {
        ((sy1) this.f9980e).zzg();
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            try {
                oy1Var.b();
                int i4 = -1;
                if (oy1Var.f11440l > 0 || oy1Var.f11441m) {
                    return -1;
                }
                androidx.datastore.preferences.protobuf.k kVar = oy1Var.f11433d;
                int i10 = kVar.f1323b;
                int i11 = kVar.f1324c;
                if (!(i10 == i11)) {
                    if (i10 == i11) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i4 = ((int[]) kVar.f1326e)[i10];
                    kVar.f1323b = (i10 + 1) & kVar.f1325d;
                }
                return i4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public MediaFormat zzg() {
        MediaFormat mediaFormat;
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            try {
                mediaFormat = oy1Var.f11437h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public ByteBuffer zzh(int i4) {
        return ((MediaCodec) this.f9978c).getInputBuffer(i4);
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzk() {
        ((sy1) this.f9980e).zze();
        MediaCodec mediaCodec = (MediaCodec) this.f9978c;
        mediaCodec.flush();
        oy1 oy1Var = (oy1) this.f9979d;
        synchronized (oy1Var.f11430a) {
            oy1Var.f11440l++;
            Handler handler = oy1Var.f11432c;
            String str = zr0.f15760a;
            handler.post(new wr0(oy1Var, 21));
        }
        mediaCodec.start();
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzl() {
        u50 u50Var;
        u50 u50Var2;
        u50 u50Var3;
        try {
            try {
                if (this.f9976a == 1) {
                    ((sy1) this.f9980e).zzf();
                    oy1 oy1Var = (oy1) this.f9979d;
                    synchronized (oy1Var.f11430a) {
                        oy1Var.f11441m = true;
                        oy1Var.f11431b.quit();
                        oy1Var.a();
                    }
                }
                this.f9976a = 2;
                if (this.f9977b) {
                    return;
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30 && i4 < 33) {
                    ((MediaCodec) this.f9978c).stop();
                }
                if (i4 >= 35 && (u50Var3 = (u50) this.f9981f) != null) {
                    u50Var3.B((MediaCodec) this.f9978c);
                }
                ((MediaCodec) this.f9978c).release();
                this.f9977b = true;
            } catch (Throwable th2) {
                if (!this.f9977b) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30 && i10 < 33) {
                        ((MediaCodec) this.f9978c).stop();
                    }
                    if (i10 >= 35 && (u50Var2 = (u50) this.f9981f) != null) {
                        u50Var2.B((MediaCodec) this.f9978c);
                    }
                    ((MediaCodec) this.f9978c).release();
                    this.f9977b = true;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (Build.VERSION.SDK_INT >= 35 && (u50Var = (u50) this.f9981f) != null) {
                u50Var.B((MediaCodec) this.f9978c);
            }
            ((MediaCodec) this.f9978c).release();
            this.f9977b = true;
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.ry1
    public void zzo() {
        ((MediaCodec) this.f9978c).detachOutputSurface();
    }

    public ky1(c10 c10Var, x0.n nVar, int i4, n0.f fVar, n0.f fVar2, boolean z2) {
        this.f9981f = c10Var;
        this.f9978c = nVar;
        this.f9976a = i4;
        this.f9979d = fVar;
        this.f9980e = fVar2;
        this.f9977b = z2;
    }
}
