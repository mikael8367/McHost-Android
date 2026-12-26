package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f6403e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f6405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6406c;

    public /* synthetic */ b1(a1 a1Var, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.f6405b = a1Var;
        this.f6404a = z2;
    }

    public static synchronized boolean a() {
        int i4;
        try {
            if (!f6403e) {
                try {
                    if (hf1.F("EGL_EXT_protected_content")) {
                        i4 = hf1.F("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i4 = 0;
                    }
                } catch (sd0 e10) {
                    yv0.H("PlaceholderSurface", "Failed to determine secure mode due to GL error: ".concat(String.valueOf(e10.getMessage())));
                }
                f6402d = i4;
                f6403e = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f6402d != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        a1 a1Var = this.f6405b;
        synchronized (a1Var) {
            try {
                if (!this.f6406c) {
                    Handler handler = a1Var.f6079b;
                    handler.getClass();
                    handler.sendEmptyMessage(2);
                    this.f6406c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
