package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ny1 implements sy1 {
    public static final ArrayDeque C = new ArrayDeque();
    public static final Object D = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f11055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f11056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ly1 f11057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f11058d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dc0 f11059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11060f;

    public ny1(MediaCodec mediaCodec, HandlerThread handlerThread, dc0 dc0Var) {
        this.f11055a = mediaCodec;
        this.f11056b = handlerThread;
        this.f11059e = dc0Var;
    }

    public static my1 c() {
        ArrayDeque arrayDeque = C;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new my1();
                }
                return (my1) arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void a(int i4, yt1 yt1Var, long j, int i10) {
        int length;
        int length2;
        int length3;
        int length4;
        zzg();
        my1 my1VarC = c();
        my1VarC.f10719a = i4;
        my1VarC.f10720b = 0;
        my1VarC.f10722d = j;
        my1VarC.f10723e = i10;
        MediaCodec.CryptoInfo cryptoInfo = my1VarC.f10721c;
        cryptoInfo.numSubSamples = yt1Var.f15385f;
        int[] iArr = yt1Var.f15383d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < (length4 = iArr.length)) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, length4);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = yt1Var.f15384e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < (length3 = iArr2.length)) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, length3);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = yt1Var.f15381b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < (length2 = bArr.length)) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, length2);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = yt1Var.f15380a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < (length = bArr2.length)) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = yt1Var.f15382c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(yt1Var.f15386g, yt1Var.f15387h));
        ly1 ly1Var = this.f11057c;
        String str = zr0.f15760a;
        ly1Var.obtainMessage(2, my1VarC).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void b(Bundle bundle) {
        zzg();
        ly1 ly1Var = this.f11057c;
        String str = zr0.f15760a;
        ly1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void e(int i4, int i10, int i11, long j) {
        zzg();
        my1 my1VarC = c();
        my1VarC.f10719a = i4;
        my1VarC.f10720b = i10;
        my1VarC.f10722d = j;
        my1VarC.f10723e = i11;
        ly1 ly1Var = this.f11057c;
        String str = zr0.f15760a;
        ly1Var.obtainMessage(1, my1VarC).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.sy1
    /* JADX INFO: renamed from: zza */
    public final void mo39zza() {
        if (this.f11060f) {
            return;
        }
        HandlerThread handlerThread = this.f11056b;
        handlerThread.start();
        this.f11057c = new ly1(this, handlerThread.getLooper(), 0);
        this.f11060f = true;
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void zze() {
        if (this.f11060f) {
            try {
                ly1 ly1Var = this.f11057c;
                if (ly1Var == null) {
                    throw null;
                }
                ly1Var.removeCallbacksAndMessages(null);
                dc0 dc0Var = this.f11059e;
                synchronized (dc0Var) {
                    dc0Var.f7249a = false;
                }
                ly1 ly1Var2 = this.f11057c;
                if (ly1Var2 == null) {
                    throw null;
                }
                ly1Var2.obtainMessage(3).sendToTarget();
                synchronized (dc0Var) {
                    while (!dc0Var.f7249a) {
                        dc0Var.wait();
                    }
                }
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void zzf() {
        if (this.f11060f) {
            zze();
            this.f11056b.quit();
        }
        this.f11060f = false;
    }

    @Override // com.google.android.gms.internal.ads.sy1
    public final void zzg() {
        RuntimeException runtimeException = (RuntimeException) this.f11058d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}
