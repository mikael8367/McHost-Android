package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oy1 extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f11431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f11432c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f11437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f11438i;
    public MediaCodec.CodecException j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f11439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IllegalStateException f11442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ps0 f11443o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11430a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.k f11433d = new androidx.datastore.preferences.protobuf.k(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.k f11434e = new androidx.datastore.preferences.protobuf.k(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f11435f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f11436g = new ArrayDeque();

    public oy1(HandlerThread handlerThread) {
        this.f11431b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f11436g;
        if (!arrayDeque.isEmpty()) {
            this.f11438i = (MediaFormat) arrayDeque.getLast();
        }
        androidx.datastore.preferences.protobuf.k kVar = this.f11433d;
        kVar.f1324c = kVar.f1323b;
        androidx.datastore.preferences.protobuf.k kVar2 = this.f11434e;
        kVar2.f1324c = kVar2.f1323b;
        this.f11435f.clear();
        arrayDeque.clear();
    }

    public final void b() {
        IllegalStateException illegalStateException = this.f11442n;
        if (illegalStateException != null) {
            this.f11442n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.j;
        if (codecException != null) {
            this.j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f11439k;
        if (cryptoException == null) {
            return;
        }
        this.f11439k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f11430a) {
            this.f11439k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f11430a) {
            this.j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i4) {
        xu1 xu1Var;
        synchronized (this.f11430a) {
            try {
                this.f11433d.v0(i4);
                ps0 ps0Var = this.f11443o;
                if (ps0Var != null && (xu1Var = ((yy1) ps0Var.f11737b).f15448e0) != null) {
                    xu1Var.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i4, MediaCodec.BufferInfo bufferInfo) {
        xu1 xu1Var;
        synchronized (this.f11430a) {
            try {
                MediaFormat mediaFormat = this.f11438i;
                if (mediaFormat != null) {
                    this.f11434e.v0(-2);
                    this.f11436g.add(mediaFormat);
                    this.f11438i = null;
                }
                this.f11434e.v0(i4);
                this.f11435f.add(bufferInfo);
                ps0 ps0Var = this.f11443o;
                if (ps0Var != null && (xu1Var = ((yy1) ps0Var.f11737b).f15448e0) != null) {
                    xu1Var.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f11430a) {
            this.f11434e.v0(-2);
            this.f11436g.add(mediaFormat);
            this.f11438i = null;
        }
    }
}
