package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ty extends vy implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final HashMap P;
    public int C;
    public int D;
    public MediaPlayer E;
    public Uri F;
    public int G;
    public int H;
    public int I;
    public cz J;
    public final boolean K;
    public int L;
    public yy M;
    public boolean N;
    public Integer O;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u00 f13365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ez f13366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final se0 f13368f;

    static {
        HashMap map = new HashMap();
        P = map;
        map.put(-1004, "MEDIA_ERROR_IO");
        map.put(-1007, "MEDIA_ERROR_MALFORMED");
        map.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        map.put(-110, "MEDIA_ERROR_TIMED_OUT");
        map.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        map.put(100, "MEDIA_ERROR_SERVER_DIED");
        map.put(1, "MEDIA_ERROR_UNKNOWN");
        map.put(1, "MEDIA_INFO_UNKNOWN");
        map.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        map.put(701, "MEDIA_INFO_BUFFERING_START");
        map.put(702, "MEDIA_INFO_BUFFERING_END");
        map.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        map.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        map.put(802, "MEDIA_INFO_METADATA_UPDATE");
        map.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        map.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public ty(Context context, u00 u00Var, boolean z2, boolean z8, ez ezVar, se0 se0Var) {
        super(context);
        this.C = 0;
        this.D = 0;
        this.N = false;
        this.O = null;
        this.f13365c = u00Var;
        this.f13366d = ezVar;
        this.K = z2;
        this.f13367e = z8;
        ezVar.a(this);
        this.f13368f = se0Var;
    }

    public final void D() {
        SurfaceTexture surfaceTexture;
        se0 se0Var;
        z7.z.k("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture2 = getSurfaceTexture();
        if (this.F == null || surfaceTexture2 == null) {
            return;
        }
        E(false);
        try {
            x9.a0 a0Var = u7.k.C.f33326u;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.E = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.E.setOnCompletionListener(this);
            this.E.setOnErrorListener(this);
            this.E.setOnInfoListener(this);
            this.E.setOnPreparedListener(this);
            this.E.setOnVideoSizeChangedListener(this);
            this.I = 0;
            if (this.K) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15140of)).booleanValue() && (se0Var = this.f13368f) != null) {
                    bc0 bc0VarA = se0Var.a();
                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "svp_ampv");
                    bc0VarA.w();
                }
                cz czVar = new cz(getContext());
                this.J = czVar;
                int width = getWidth();
                int height = getHeight();
                czVar.I = width;
                czVar.H = height;
                czVar.K = surfaceTexture2;
                cz czVar2 = this.J;
                czVar2.start();
                if (czVar2.K == null) {
                    surfaceTexture = null;
                } else {
                    try {
                        czVar2.P.await();
                    } catch (InterruptedException unused) {
                    }
                    surfaceTexture = czVar2.J;
                }
                if (surfaceTexture != null) {
                    surfaceTexture2 = surfaceTexture;
                } else {
                    this.J.b();
                    this.J = null;
                }
            }
            this.E.setDataSource(getContext(), this.F);
            this.E.setSurface(new Surface(surfaceTexture2));
            this.E.setAudioStreamType(3);
            this.E.setScreenOnWhilePlaying(true);
            this.E.prepareAsync();
            G(1);
        } catch (IOException e10) {
            e = e10;
            a8.m.g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.F)), e);
            onError(this.E, 1, 0);
        } catch (IllegalArgumentException e11) {
            e = e11;
            a8.m.g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.F)), e);
            onError(this.E, 1, 0);
        } catch (IllegalStateException e12) {
            e = e12;
            a8.m.g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.F)), e);
            onError(this.E, 1, 0);
        } catch (SecurityException e13) {
            e = e13;
            a8.m.g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.F)), e);
            onError(this.E, 1, 0);
        }
    }

    public final void E(boolean z2) {
        z7.z.k("AdMediaPlayerView release");
        cz czVar = this.J;
        if (czVar != null) {
            czVar.b();
            this.J = null;
        }
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.E.release();
            this.E = null;
            G(0);
            if (z2) {
                this.D = 0;
            }
        }
    }

    public final boolean F() {
        int i4;
        return (this.E == null || (i4 = this.C) == -1 || i4 == 0 || i4 == 1) ? false : true;
    }

    public final void G(int i4) {
        gz gzVar = this.f14007b;
        ez ezVar = this.f13366d;
        if (i4 == 3) {
            if (ezVar != null) {
                ezVar.d();
            }
            gzVar.f8458d = true;
            gzVar.a();
        } else if (this.C == 3) {
            if (ezVar != null) {
                ezVar.f7802m = false;
            }
            gzVar.f8458d = false;
            gzVar.a();
        }
        this.C = i4;
    }

    @Override // com.google.android.gms.internal.ads.fz
    public final void a() {
        gz gzVar = this.f14007b;
        boolean z2 = gzVar.f8459e;
        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f11 = z2 ? 0.0f : gzVar.f8460f;
        if (gzVar.f8457c) {
            f10 = f11;
        }
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f10, f10);
            } catch (IllegalStateException unused) {
            }
        } else {
            int i4 = z7.z.f37050b;
            a8.m.f("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final String i() {
        return "MediaPlayer".concat(true != this.K ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void j(yy yyVar) {
        this.M = yyVar;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void k(String str) {
        Uri uri = Uri.parse(str);
        jj jjVarE = jj.e(uri);
        if (jjVarE == null || jjVarE.f9403a != null) {
            if (jjVarE != null) {
                uri = Uri.parse(jjVarE.f9403a);
            }
            this.F = uri;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.F0)).booleanValue()) {
                Uri uri2 = this.F;
                String scheme = uri2 == null ? null : uri2.getScheme();
                if (scheme == null || (!scheme.equals("http") && !scheme.equals(HttpRequest.DEFAULT_SCHEME) && !scheme.equals("gcache"))) {
                    String strValueOf = String.valueOf(scheme);
                    int i4 = z7.z.f37050b;
                    a8.m.f("Unsupported scheme: ".concat(strValueOf));
                    return;
                }
            }
            this.L = 0;
            D();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void l() {
        z7.z.k("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.E.release();
            this.E = null;
            G(0);
            this.D = 0;
        }
        ez ezVar = this.f13366d;
        if (ezVar != null) {
            ezVar.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void m() {
        z7.z.k("AdMediaPlayerView play");
        if (F()) {
            this.E.start();
            G(3);
            this.f14006a.f6384c = true;
            z7.d0.f36977l.post(new ry(this, 3));
        }
        this.D = 3;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void n() {
        z7.z.k("AdMediaPlayerView pause");
        if (F() && this.E.isPlaying()) {
            this.E.pause();
            G(4);
            z7.d0.f36977l.post(new ry(this, 4));
        }
        this.D = 4;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int o() {
        if (F()) {
            return this.E.getDuration();
        }
        return -1;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i4) {
        this.I = i4;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        z7.z.k("AdMediaPlayerView completion");
        G(5);
        this.D = 5;
        z7.d0.f36977l.post(new ry(this, 0));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i4, int i10) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = P;
        String str = (String) map.get(numValueOf);
        String str2 = (String) map.get(Integer.valueOf(i10));
        String strQ = s.f0.q(new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length()), "AdMediaPlayerView MediaPlayer error: ", str, ":", str2);
        int i11 = z7.z.f37050b;
        a8.m.f(strQ);
        G(-1);
        this.D = -1;
        z7.d0.f36977l.post(new s1(this, str, str2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i4, int i10) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = P;
        String str = (String) map.get(numValueOf);
        String str2 = (String) map.get(Integer.valueOf(i10));
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb2.append("AdMediaPlayerView MediaPlayer info: ");
        sb2.append(str);
        sb2.append(":");
        sb2.append(str2);
        z7.z.k(sb2.toString());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int defaultSize = View.getDefaultSize(this.G, i4);
        int defaultSize2 = View.getDefaultSize(this.H, i10);
        if (this.G > 0 && this.H > 0 && this.J == null) {
            int mode = View.MeasureSpec.getMode(i4);
            int size = View.MeasureSpec.getSize(i4);
            int mode2 = View.MeasureSpec.getMode(i10);
            int size2 = View.MeasureSpec.getSize(i10);
            if (mode != 1073741824) {
                if (mode == 1073741824) {
                    i14 = (this.H * size) / this.G;
                    if (mode2 == Integer.MIN_VALUE || i14 <= size2) {
                        defaultSize2 = i14;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                } else {
                    if (mode2 == 1073741824) {
                        i13 = (this.G * size2) / this.H;
                        if (mode != Integer.MIN_VALUE && i13 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        i11 = this.G;
                        i12 = this.H;
                        if (mode2 == Integer.MIN_VALUE || i12 <= size2) {
                            i13 = i11;
                            size2 = i12;
                        } else {
                            i13 = (size2 * i11) / i12;
                        }
                        if (mode == Integer.MIN_VALUE && i13 > size) {
                            defaultSize2 = (i12 * size) / i11;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i13;
                    defaultSize2 = size2;
                }
            } else if (mode2 == 1073741824) {
                int i15 = this.G;
                int i16 = i15 * size2;
                int i17 = this.H;
                int i18 = size * i17;
                if (i16 < i18) {
                    defaultSize = i16 / i17;
                } else {
                    if (i16 > i18) {
                        defaultSize2 = i18 / i15;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else {
                mode = 1073741824;
                if (mode == 1073741824) {
                    i14 = (this.H * size) / this.G;
                    if (mode2 == Integer.MIN_VALUE) {
                    }
                    defaultSize2 = i14;
                    defaultSize = size;
                } else {
                    if (mode2 == 1073741824) {
                        i13 = (this.G * size2) / this.H;
                        if (mode != Integer.MIN_VALUE) {
                        }
                    } else {
                        i11 = this.G;
                        i12 = this.H;
                        if (mode2 == Integer.MIN_VALUE) {
                            i13 = i11;
                            size2 = i12;
                        } else {
                            i13 = i11;
                            size2 = i12;
                        }
                        if (mode == Integer.MIN_VALUE) {
                            defaultSize2 = (i12 * size) / i11;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i13;
                    defaultSize2 = size2;
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        cz czVar = this.J;
        if (czVar != null) {
            czVar.a(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        z7.z.k("AdMediaPlayerView prepared");
        G(2);
        ez ezVar = this.f13366d;
        if (ezVar != null && ezVar.f7799i && !ezVar.j) {
            r41.l(ezVar.f7795e, ezVar.f7794d, "vfr2");
            ezVar.j = true;
        }
        z7.d0.f36977l.post(new ka1(11, this, mediaPlayer, false));
        this.G = mediaPlayer.getVideoWidth();
        this.H = mediaPlayer.getVideoHeight();
        int i4 = this.L;
        if (i4 != 0) {
            q(i4);
        }
        if (this.f13367e && F() && this.E.getCurrentPosition() > 0 && this.D != 3) {
            z7.z.k("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer2 = this.E;
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.setVolume(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } catch (IllegalStateException unused) {
                }
            } else {
                a8.m.f("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.E.start();
            int currentPosition = this.E.getCurrentPosition();
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (F() && this.E.getCurrentPosition() == currentPosition) {
                u7.k.C.f33316k.getClass();
                if (System.currentTimeMillis() - jCurrentTimeMillis > 250) {
                    break;
                }
            }
            this.E.pause();
            a();
        }
        int i10 = this.G;
        int i11 = this.H;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 40 + String.valueOf(i11).length());
        sb2.append("AdMediaPlayerView stream dimensions: ");
        sb2.append(i10);
        sb2.append(" x ");
        sb2.append(i11);
        a8.m.e(sb2.toString());
        if (this.D == 3) {
            m();
        }
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i10) {
        z7.z.k("AdMediaPlayerView surface created");
        D();
        z7.d0.f36977l.post(new ry(this, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        z7.z.k("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null && this.L == 0) {
            this.L = mediaPlayer.getCurrentPosition();
        }
        cz czVar = this.J;
        if (czVar != null) {
            czVar.b();
        }
        z7.d0.f36977l.post(new ry(this, 2));
        E(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i10) {
        z7.z.k("AdMediaPlayerView surface changed");
        int i11 = this.D;
        boolean z2 = false;
        if (this.G == i4 && this.H == i10) {
            z2 = true;
        }
        if (this.E != null && i11 == 3 && z2) {
            int i12 = this.L;
            if (i12 != 0) {
                q(i12);
            }
            m();
        }
        cz czVar = this.J;
        if (czVar != null) {
            czVar.a(i4, i10);
        }
        z7.d0.f36977l.post(new sy(this, i4, i10, 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ez ezVar = this.f13366d;
        if (ezVar != null) {
            ezVar.c(this);
        }
        this.f14006a.a(surfaceTexture, this.M);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i4, int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 35 + String.valueOf(i10).length());
        sb2.append("AdMediaPlayerView size changed: ");
        sb2.append(i4);
        sb2.append(" x ");
        sb2.append(i10);
        z7.z.k(sb2.toString());
        this.G = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.H = videoHeight;
        if (this.G == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 47);
        sb2.append("AdMediaPlayerView window visibility changed to ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
        z7.d0.f36977l.post(new b3.a(this, i4, 5));
        super.onWindowVisibilityChanged(i4);
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int p() {
        if (F()) {
            return this.E.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final void q(int i4) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 23);
        sb2.append("AdMediaPlayerView seek ");
        sb2.append(i4);
        z7.z.k(sb2.toString());
        if (!F()) {
            this.L = i4;
        } else {
            this.E.seekTo(i4);
            this.L = 0;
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
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int t() {
        MediaPlayer mediaPlayer = this.E;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // android.view.View
    public final String toString() {
        String name = ty.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return a4.a.j(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long u() {
        if (this.O != null) {
            return (w() * ((long) this.I)) / 100;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long v() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final long w() {
        if (this.O != null) {
            return ((long) o()) * ((long) this.O.intValue());
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.vy
    public final int y() {
        if (F()) {
            return this.E.getMetrics().getInt("android.media.mediaplayer.dropped");
        }
        return -1;
    }
}
