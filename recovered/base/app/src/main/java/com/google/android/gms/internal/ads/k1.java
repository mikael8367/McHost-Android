package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f9597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p1 f9598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9599c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9602f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9605i;
    public boolean j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9600d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9601e = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9603g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bc1 f9604h = bc1.f6538c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9606k = -9223372036854775807L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9607l = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9608m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f9609n = -9223372036854775807L;

    public k1(Context context, z0 z0Var) {
        this.f9597a = z0Var;
        this.f9598b = new p1(context);
    }

    public final void a(int i4) {
        if (i4 == 0) {
            this.f9600d = 1;
        } else if (i4 != 1) {
            this.f9600d = Math.min(this.f9600d, 2);
        } else {
            this.f9600d = 0;
        }
        this.f9598b.a();
    }

    public final void b() {
        this.f9599c = true;
        this.f9604h.getClass();
        this.f9602f = zr0.u(SystemClock.elapsedRealtime());
        p1 p1Var = this.f9598b;
        p1Var.f11476d = true;
        p1Var.a();
        if (!p1Var.f11474b) {
            DisplayManager displayManager = (DisplayManager) p1Var.f11473a.getSystemService("display");
            m1 o1Var = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    o1Var = Build.VERSION.SDK_INT >= 33 ? new o1(choreographer, displayManager) : new n1(choreographer, displayManager);
                } catch (RuntimeException e10) {
                    yv0.E("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
                }
            }
            p1Var.f11475c = o1Var;
            p1Var.f11474b = true;
        }
        m1 m1Var = p1Var.f11475c;
        if (m1Var != null) {
            m1Var.a();
        }
        p1Var.b(false);
    }

    public final void c(Surface surface) {
        this.f9605i = surface != null;
        this.j = false;
        p1 p1Var = this.f9598b;
        if (p1Var.f11477e != surface) {
            p1Var.c();
            p1Var.f11477e = surface;
            p1Var.b(true);
        }
        this.f9600d = Math.min(this.f9600d, 1);
    }

    public final boolean d(boolean z2) {
        if (!z2) {
            return false;
        }
        if (this.f9600d != 3) {
            return this.j && !this.f9605i;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a6  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
    
        if (r18 > 100000) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
    
        if (r33 >= r37) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ae, code lost:
    
        if (r30.f9599c != false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e(long r31, long r33, long r35, long r37, boolean r39, boolean r40, long r41, long r43, com.google.android.gms.internal.ads.j1 r45) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.k1.e(long, long, long, long, boolean, boolean, long, long, com.google.android.gms.internal.ads.j1):int");
    }

    public final void f(float f10) {
        iz.l(f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (f10 == this.f9603g) {
            return;
        }
        this.f9603g = f10;
        p1 p1Var = this.f9598b;
        p1Var.f11480h = f10;
        p1Var.b(false);
    }
}
