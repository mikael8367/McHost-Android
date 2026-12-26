package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gd0 f6078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f6079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Error f6080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RuntimeException f6081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b1 f6082e;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i4 = message.what;
        try {
            if (i4 == 1) {
                try {
                    int i10 = message.arg1;
                    gd0 gd0Var = this.f6078a;
                    if (gd0Var == null) {
                        throw null;
                    }
                    gd0Var.a(i10);
                    SurfaceTexture surfaceTexture = this.f6078a.f8256f;
                    surfaceTexture.getClass();
                    this.f6082e = new b1(this, surfaceTexture, i10 != 0);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (sd0 e10) {
                    yv0.I("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f6081d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    yv0.I("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f6080c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    yv0.I("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f6081d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i4 == 2) {
                try {
                    gd0 gd0Var2 = this.f6078a;
                    if (gd0Var2 == null) {
                        throw null;
                    }
                    gd0Var2.b();
                    return true;
                } catch (Throwable th2) {
                    try {
                        yv0.I("PlaceholderSurface", "Failed to release placeholder surface", th2);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th3) {
            synchronized (this) {
                notify();
                throw th3;
            }
        }
    }
}
