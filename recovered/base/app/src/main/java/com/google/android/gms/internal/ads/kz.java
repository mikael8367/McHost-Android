package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kz extends vy implements TextureView.SurfaceTextureListener, zy {
    public yy C;
    public Surface D;
    public k00 E;
    public String F;
    public String[] G;
    public boolean H;
    public int I;
    public cz J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public float P;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u00 f9982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ez f9983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dz f9984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final se0 f9985f;

    public kz(Context context, ez ezVar, u00 u00Var, boolean z2, dz dzVar, se0 se0Var) {
        super(context);
        this.I = 1;
        this.f9982c = u00Var;
        this.f9983d = ezVar;
        this.K = z2;
        this.f9984e = dzVar;
        ezVar.a(this);
        this.f9985f = se0Var;
    }

    public static String J(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb2 = new StringBuilder(a4.a.b(str.length(), 1, String.valueOf(canonicalName).length(), 1, String.valueOf(message).length()));
        a4.a.u(sb2, str, "/", canonicalName, ":");
        sb2.append(message);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void A(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.G = new String[]{str};
        } else {
            this.G = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.F;
        boolean z2 = false;
        if (this.f9984e.f7474k && str2 != null && !str.equals(str2) && this.I == 4) {
            z2 = true;
        }
        this.F = str;
        F(z2, num);
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void B(int i4) {
        k00 k00Var = this.E;
        if (k00Var != null) {
            f00 f00Var = k00Var.f9587b;
            synchronized (f00Var) {
                f00Var.f7818b = ((long) i4) * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void C(int i4) {
        k00 k00Var = this.E;
        if (k00Var != null) {
            f00 f00Var = k00Var.f9587b;
            synchronized (f00Var) {
                f00Var.f7819c = ((long) i4) * 1000;
            }
        }
    }

    public final boolean D() {
        k00 k00Var = this.E;
        return (k00Var == null || k00Var.C == null || this.H) ? false : true;
    }

    public final boolean E() {
        return D() && this.I != 1;
    }

    public final void F(boolean z2, Integer num) {
        k00 k00Var = this.E;
        if (k00Var != null && !z2) {
            k00Var.M = num;
            return;
        }
        if (this.F == null || this.D == null) {
            return;
        }
        if (z2) {
            if (!D()) {
                int i4 = z7.z.f37050b;
                a8.m.f("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                dw1 dw1Var = k00Var.C;
                dw1Var.f7445c.b();
                dw1Var.f7444b.T1();
                G();
            }
        }
        if (this.F.startsWith("cache:")) {
            yz yzVarO = this.f9982c.O(this.F);
            if (yzVarO instanceof c00) {
                c00 c00Var = (c00) yzVarO;
                synchronized (c00Var) {
                    c00Var.C = true;
                    c00Var.notify();
                }
                k00 k00Var2 = c00Var.f6730d;
                k00Var2.F = null;
                c00Var.f6730d = null;
                this.E = k00Var2;
                k00Var2.M = num;
                if (k00Var2.C == null) {
                    int i10 = z7.z.f37050b;
                    a8.m.f("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(yzVarO instanceof b00)) {
                    String strValueOf = String.valueOf(this.F);
                    int i11 = z7.z.f37050b;
                    a8.m.f("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                b00 b00Var = (b00) yzVarO;
                u00 u00Var = this.f9982c;
                u7.k.C.f33309c.E(u00Var.getContext(), u00Var.zzs().f274a);
                synchronized (b00Var.G) {
                    try {
                        ByteBuffer byteBuffer = b00Var.E;
                        if (byteBuffer != null && !b00Var.F) {
                            byteBuffer.flip();
                            b00Var.F = true;
                        }
                        b00Var.f6390f = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ByteBuffer byteBuffer2 = b00Var.E;
                boolean z8 = b00Var.J;
                String str = b00Var.f6388d;
                if (str == null) {
                    int i12 = z7.z.f37050b;
                    a8.m.f("Stream cache URL is null.");
                    return;
                }
                dz dzVar = this.f9984e;
                u00 u00Var2 = this.f9982c;
                k00 k00Var3 = new k00(u00Var2.getContext(), dzVar, u00Var2, num);
                int i13 = z7.z.f37050b;
                a8.m.e("ExoPlayerAdapter initialized.");
                this.E = k00Var3;
                k00Var3.t(new Uri[]{Uri.parse(str)}, byteBuffer2, z8);
            }
        } else {
            dz dzVar2 = this.f9984e;
            u00 u00Var3 = this.f9982c;
            k00 k00Var4 = new k00(u00Var3.getContext(), dzVar2, u00Var3, num);
            int i14 = z7.z.f37050b;
            a8.m.e("ExoPlayerAdapter initialized.");
            this.E = k00Var4;
            u00 u00Var4 = this.f9982c;
            u7.k.C.f33309c.E(u00Var4.getContext(), u00Var4.zzs().f274a);
            Uri[] uriArr = new Uri[this.G.length];
            int i15 = 0;
            while (true) {
                String[] strArr = this.G;
                if (i15 >= strArr.length) {
                    break;
                }
                uriArr[i15] = Uri.parse(strArr[i15]);
                i15++;
            }
            k00 k00Var5 = this.E;
            k00Var5.getClass();
            k00Var5.t(uriArr, ByteBuffer.allocate(0), false);
        }
        this.E.F = this;
        H(this.D);
        dw1 dw1Var2 = this.E.C;
        if (dw1Var2 != null) {
            int iD1 = dw1Var2.d1();
            this.I = iD1;
            if (iD1 == 3) {
                I();
            }
        }
    }

    public final void G() {
        if (this.E != null) {
            H(null);
            k00 k00Var = this.E;
            if (k00Var != null) {
                k00Var.F = null;
                dw1 dw1Var = k00Var.C;
                if (dw1Var != null) {
                    dw1Var.f7445c.b();
                    dw1Var.f7444b.C1(k00Var);
                    dw1 dw1Var2 = k00Var.C;
                    dw1Var2.f7445c.b();
                    dw1Var2.f7444b.D1();
                    k00Var.C = null;
                    k00.R.decrementAndGet();
                }
                this.E = null;
            }
            this.I = 1;
            this.H = false;
            this.L = false;
            this.M = false;
        }
    }

    public final void H(Surface surface) {
        if (surface != null && !surface.isValid()) {
            int i4 = z7.z.f37050b;
            a8.m.a("Trying to set an invalid surface to player adapter.");
            return;
        }
        k00 k00Var = this.E;
        if (k00Var == null) {
            int i10 = z7.z.f37050b;
            a8.m.f("Trying to set surface before player is initialized.");
            return;
        }
        if (surface != null) {
            try {
                if (!surface.isValid()) {
                    int i11 = z7.z.f37050b;
                    a8.m.a("Skipping setVideoSurface on invalid surface.");
                    return;
                }
            } catch (IOException e10) {
                int i12 = z7.z.f37050b;
                a8.m.g("", e10);
                return;
            }
        }
        dw1 dw1Var = k00Var.C;
        if (dw1Var != null) {
            dw1Var.f7445c.b();
            wu1 wu1Var = dw1Var.f7444b;
            wu1Var.Q1();
            wu1Var.O1(surface);
            int i13 = surface == null ? 0 : -1;
            wu1Var.P1(i13, i13);
        }
    }

    public final void I() {
        if (this.L) {
            return;
        }
        this.L = true;
        z7.d0.f36977l.post(new hz(this, 0));
        a();
        ez ezVar = this.f9983d;
        if (ezVar.f7799i && !ezVar.j) {
            r41.l(ezVar.f7795e, ezVar.f7794d, "vfr2");
            ezVar.j = true;
        }
        if (this.M) {
            m();
        }
    }

    @Override // com.google.android.gms.internal.ads.fz
    public final void a() {
        z7.d0.f36977l.post(new hz(this, 7));
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void b(int i4, int i10) {
        this.N = i4;
        this.O = i10;
        float f10 = i10 > 0 ? i4 / i10 : 1.0f;
        if (this.P != f10) {
            this.P = f10;
            requestLayout();
        }
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void c(String str, Exception exc) {
        k00 k00Var;
        String strJ = J(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strJ);
        int i4 = z7.z.f37050b;
        a8.m.f(strConcat);
        this.H = true;
        if (this.f9984e.f7465a && (k00Var = this.E) != null) {
            k00Var.r(false);
        }
        z7.d0.f36977l.post(new pa.k0(12, this, strJ));
        u7.k.C.f33314h.e("AdExoPlayerView.onError", exc);
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void d(boolean z2, long j) {
        if (this.f9982c != null) {
            ky.f9968f.execute(new jz(this, z2, j, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void e(IOException iOException) {
        String strJ = J("onLoadException", iOException);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strJ);
        int i4 = z7.z.f37050b;
        a8.m.f(strConcat);
        u7.k.C.f33314h.e("AdExoPlayerView.onException", iOException);
        z7.d0.f36977l.post(new ka1(12, this, strJ));
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void f(int i4) {
        k00 k00Var = this.E;
        if (k00Var != null) {
            f00 f00Var = k00Var.f9587b;
            synchronized (f00Var) {
                f00Var.f7820d = ((long) i4) * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void g(int i4) {
        k00 k00Var = this.E;
        if (k00Var != null) {
            f00 f00Var = k00Var.f9587b;
            synchronized (f00Var) {
                f00Var.f7821e = ((long) i4) * 1000;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void h(int i4) {
        k00 k00Var = this.E;
        if (k00Var != null) {
            Iterator it = k00Var.P.iterator();
            while (it.hasNext()) {
                e00 e00Var = (e00) ((WeakReference) it.next()).get();
                if (e00Var != null) {
                    e00Var.N = i4;
                    for (Socket socket : e00Var.O) {
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(e00Var.N);
                            } catch (SocketException e10) {
                                int i10 = z7.z.f37050b;
                                a8.m.g("Failed to update receive buffer size.", e10);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final String i() {
        return "ExoPlayer/2".concat(true != this.K ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void j(yy yyVar) {
        this.C = yyVar;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void k(String str) {
        if (str != null) {
            A(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void l() {
        if (D()) {
            dw1 dw1Var = this.E.C;
            dw1Var.f7445c.b();
            dw1Var.f7444b.T1();
            G();
        }
        ez ezVar = this.f9983d;
        ezVar.f7802m = false;
        gz gzVar = this.f14007b;
        gzVar.f8458d = false;
        gzVar.a();
        ezVar.b();
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void m() {
        k00 k00Var;
        if (!E()) {
            this.M = true;
            return;
        }
        if (this.f9984e.f7465a && (k00Var = this.E) != null) {
            k00Var.r(true);
        }
        dw1 dw1Var = this.E.C;
        dw1Var.f7445c.b();
        dw1Var.f7444b.S1(true);
        this.f9983d.d();
        gz gzVar = this.f14007b;
        gzVar.f8458d = true;
        gzVar.a();
        this.f14006a.f6384c = true;
        z7.d0.f36977l.post(new hz(this, 3));
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void n() {
        k00 k00Var;
        if (E()) {
            if (this.f9984e.f7465a && (k00Var = this.E) != null) {
                k00Var.r(false);
            }
            dw1 dw1Var = this.E.C;
            dw1Var.f7445c.b();
            dw1Var.f7444b.S1(false);
            this.f9983d.f7802m = false;
            gz gzVar = this.f14007b;
            gzVar.f8458d = false;
            gzVar.a();
            z7.d0.f36977l.post(new hz(this, 4));
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int o() {
        if (E()) {
            return (int) this.E.C.B1();
        }
        return 0;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        super.onMeasure(i4, i10);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f10 = this.P;
        if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.J == null) {
            float f11 = measuredWidth;
            float f12 = f11 / measuredHeight;
            if (f10 > f12) {
                measuredHeight = (int) (f11 / f10);
            }
            if (f10 < f12) {
                measuredWidth = (int) (measuredHeight * f10);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        cz czVar = this.J;
        if (czVar != null) {
            czVar.a(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i10) {
        k00 k00Var;
        float f10;
        int i11;
        SurfaceTexture surfaceTexture2;
        se0 se0Var;
        if (this.K) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15140of)).booleanValue() && (se0Var = this.f9985f) != null) {
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "svp_aepv");
                bc0VarA.w();
            }
            cz czVar = new cz(getContext());
            this.J = czVar;
            czVar.I = i4;
            czVar.H = i10;
            czVar.K = surfaceTexture;
            czVar.start();
            if (czVar.K == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    czVar.P.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = czVar.J;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.J.b();
                this.J = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.D = surface;
        if (this.E == null) {
            F(false, null);
        } else {
            H(surface);
            if (!this.f9984e.f7465a && (k00Var = this.E) != null) {
                k00Var.r(true);
            }
        }
        int i12 = this.N;
        if (i12 == 0 || (i11 = this.O) == 0) {
            f10 = i10 > 0 ? i4 / i10 : 1.0f;
            if (this.P != f10) {
                this.P = f10;
                requestLayout();
            }
        } else {
            f10 = i11 > 0 ? i12 / i11 : 1.0f;
            if (this.P != f10) {
                this.P = f10;
                requestLayout();
            }
        }
        z7.d0.f36977l.post(new hz(this, 5));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        n();
        cz czVar = this.J;
        if (czVar != null) {
            czVar.b();
            this.J = null;
        }
        k00 k00Var = this.E;
        if (k00Var != null) {
            if (k00Var != null) {
                k00Var.r(false);
            }
            Surface surface = this.D;
            if (surface != null) {
                surface.release();
            }
            this.D = null;
            H(null);
        }
        z7.d0.f36977l.post(new hz(this, 6));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i10) {
        cz czVar = this.J;
        if (czVar != null) {
            czVar.a(i4, i10);
        }
        z7.d0.f36977l.post(new sy(this, i4, i10, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f9983d.c(this);
        this.f14006a.a(surfaceTexture, this.C);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 46);
        sb2.append("AdExoPlayerView3 window visibility changed to ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
        z7.d0.f36977l.post(new b3.a(this, i4, 6));
        super.onWindowVisibilityChanged(i4);
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int p() {
        if (E()) {
            return (int) this.E.C.C1();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void q(int i4) {
        if (E()) {
            long j = i4;
            dw1 dw1Var = this.E.C;
            dw1Var.J(dw1Var.t1(), j);
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void r(float f10, float f11) {
        cz czVar = this.J;
        if (czVar != null) {
            czVar.c(f10, f11);
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int s() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int t() {
        return this.O;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long u() {
        k00 k00Var = this.E;
        if (k00Var == null) {
            return -1L;
        }
        if (k00Var.O == null || !k00Var.O.L) {
            return k00Var.G;
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long v() {
        k00 k00Var = this.E;
        if (k00Var != null) {
            return k00Var.p();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long w() {
        k00 k00Var = this.E;
        if (k00Var != null) {
            return k00Var.q();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void x(int i4) {
        k00 k00Var;
        if (this.I != i4) {
            this.I = i4;
            if (i4 == 3) {
                I();
                return;
            }
            if (i4 != 4) {
                return;
            }
            if (this.f9984e.f7465a && (k00Var = this.E) != null) {
                k00Var.r(false);
            }
            this.f9983d.f7802m = false;
            gz gzVar = this.f14007b;
            gzVar.f8458d = false;
            gzVar.a();
            z7.d0.f36977l.post(new hz(this, 2));
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int y() {
        k00 k00Var = this.E;
        if (k00Var != null) {
            return k00Var.H;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final Integer z() {
        k00 k00Var = this.E;
        if (k00Var != null) {
            return k00Var.M;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void zzD() {
        z7.d0.f36977l.post(new hz(this, 1));
    }
}
