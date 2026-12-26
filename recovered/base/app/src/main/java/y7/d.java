package y7;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import cf.x5;
import com.fatfrog.mchost.R;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.av0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.cy;
import com.google.android.gms.internal.ads.ii0;
import com.google.android.gms.internal.ads.iu;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.km0;
import com.google.android.gms.internal.ads.kp;
import com.google.android.gms.internal.ads.lp;
import com.google.android.gms.internal.ads.mr;
import com.google.android.gms.internal.ads.o10;
import com.google.android.gms.internal.ads.o90;
import com.google.android.gms.internal.ads.pj;
import com.google.android.gms.internal.ads.pu;
import com.google.android.gms.internal.ads.q70;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.si0;
import com.google.android.gms.internal.ads.ti0;
import com.google.android.gms.internal.ads.tu0;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.uu0;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.y0;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import ea.n;
import java.util.Collections;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;
import pa.k0;
import u8.m;
import v7.r;
import x9.h3;
import z7.d0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends pu {
    public static final int V = Color.argb(0, 0, 0, 0);
    public FrameLayout D;
    public WebChromeClient.CustomViewCallback E;
    public h H;
    public h3 M;
    public boolean N;
    public boolean O;
    public Toolbar S;
    public final /* synthetic */ int U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f36527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AdOverlayInfoParcel f36528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u00 f36529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f36530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f36531f;
    public boolean C = false;
    public boolean F = false;
    public boolean G = false;
    public boolean I = false;
    public int T = 1;
    public int J = 0;
    public final Object K = new Object();
    public final n L = new n(this, 3);
    public boolean P = false;
    public boolean Q = false;
    public boolean R = true;

    public d(Activity activity, int i4) {
        this.U = i4;
        this.f36527b = activity;
    }

    public static final void k4(View view, ti0 ti0Var) {
        if (ti0Var == null || view == null) {
            return;
        }
        if (((Boolean) r.f34166e.f34169c.a(yl.f15313z6)).booleanValue() && ((tu0) ti0Var.f13265b.C) == tu0.HTML) {
            return;
        }
        o90 o90Var = u7.k.C.f33329x;
        uu0 uu0Var = ti0Var.f13264a;
        o90Var.getClass();
        o90.i(uu0Var, view);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
            kVar.O3();
        }
        u00 u00Var = this.f36529d;
        if (u00Var != null) {
            try {
                this.H.removeView(u00Var.B());
            } catch (NullPointerException unused) {
            }
        }
        d();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J3(int i4, int i10, Intent intent) {
        se0 se0Var;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i4 == 236) {
            ul ulVar = yl.f15024hf;
            r rVar = r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 66);
                sb2.append("Callback from intent launch with requestCode: 236 and resultCode: ");
                sb2.append(i10);
                z.k(sb2.toString());
                u00 u00Var = this.f36529d;
                if (u00Var == null || u00Var.P() == null || (se0Var = u00Var.P().V) == null || (adOverlayInfoParcel = this.f36528c) == null || !((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    return;
                }
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "hilca");
                String str = adOverlayInfoParcel.M;
                if (str == null) {
                    str = "";
                }
                bc0VarA.v("gqi", str);
                StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length());
                sb3.append(i10);
                bc0VarA.v("hilr", sb3.toString());
                if (i10 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        bc0VarA.v("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        bc0VarA.v("hills", stringExtra2);
                    }
                }
                bc0VarA.y();
            }
        }
    }

    public final void c() {
        this.T = 3;
        Activity activity = this.f36527b;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.G != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        u00 u00Var = this.f36529d;
        if (u00Var != null) {
            u00Var.y0(null);
        }
    }

    public final void d() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        k kVar;
        if (!this.f36527b.isFinishing() || this.P) {
            return;
        }
        this.P = true;
        u00 u00Var = this.f36529d;
        if (u00Var != null) {
            u00Var.K0(this.T - 1);
            synchronized (this.K) {
                try {
                    if (!this.N && this.f36529d.O0()) {
                        ul ulVar = yl.f15115n6;
                        r rVar = r.f34166e;
                        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && !this.Q && (adOverlayInfoParcel = this.f36528c) != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
                            kVar.i0();
                        }
                        h3 h3Var = new h3(this, 5);
                        this.M = h3Var;
                        d0.f36977l.postDelayed(h3Var, ((Long) rVar.f34169c.a(yl.R1)).longValue());
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        i4();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void e1(int i4, String[] strArr, int[] iArr) {
        if (i4 == 12345) {
            Activity activity = this.f36527b;
            if (activity == null) {
                throw new NullPointerException("Null activity");
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
            try {
                adOverlayInfoParcel.R.I3(strArr, iArr, new e9.b(new ii0(activity, adOverlayInfoParcel.G == 5 ? this : null, null, null)));
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public void g0(Bundle bundle) {
        k kVar;
        switch (this.U) {
            case 4:
                z.k("AdOverlayParcel is null or does not contain valid overlay type.");
                this.T = 4;
                this.f36527b.finish();
                return;
            default:
                if (!this.O) {
                    this.f36527b.requestWindowFeature(1);
                }
                this.F = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
                try {
                    Activity activity = this.f36527b;
                    AdOverlayInfoParcel adOverlayInfoParcelE = AdOverlayInfoParcel.e(activity.getIntent());
                    this.f36528c = adOverlayInfoParcelE;
                    if (adOverlayInfoParcelE == null) {
                        throw new g("Could not get info for ad overlay.");
                    }
                    if (adOverlayInfoParcelE.S) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            activity.setShowWhenLocked(true);
                        } else {
                            activity.getWindow().addFlags(524288);
                        }
                    }
                    if (this.f36528c.I.f276c > 7500000) {
                        this.T = 4;
                    }
                    if (activity.getIntent() != null) {
                        this.R = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
                    u7.f fVar = adOverlayInfoParcel.K;
                    if (fVar != null) {
                        boolean z2 = fVar.f33294a;
                        this.G = z2;
                        this.J = (int) fVar.f33298e;
                        if (z2) {
                            if (adOverlayInfoParcel.G != 5 && fVar.f33299f != -1) {
                                new cy(this).w();
                            }
                        }
                        String message = e.getMessage();
                        int i4 = z.f37050b;
                        a8.m.f(message);
                        this.T = 4;
                        this.f36527b.finish();
                        return;
                    }
                    if (adOverlayInfoParcel.G == 5) {
                        this.G = true;
                        if (adOverlayInfoParcel.G != 5) {
                            new cy(this).w();
                        }
                    } else {
                        this.G = false;
                    }
                    if (bundle == null) {
                        if (this.R) {
                            q70 q70Var = this.f36528c.P;
                            if (q70Var != null) {
                                synchronized (q70Var) {
                                    ScheduledFuture scheduledFuture = q70Var.f11946c;
                                    if (scheduledFuture != null) {
                                        scheduledFuture.cancel(true);
                                    }
                                }
                            }
                            k kVar2 = this.f36528c.f5900c;
                            if (kVar2 != null) {
                                kVar2.zzh();
                            }
                        }
                        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f36528c;
                        if (adOverlayInfoParcel2.G != 1) {
                            v7.a aVar = adOverlayInfoParcel2.f5899b;
                            if (aVar != null) {
                                aVar.u();
                            }
                            v90 v90Var = this.f36528c.Q;
                            if (v90Var != null) {
                                v90Var.w();
                            }
                        }
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel3 = this.f36528c;
                    if (adOverlayInfoParcel3 != null && (kVar = adOverlayInfoParcel3.f5900c) != null) {
                        kVar.z1();
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel4 = this.f36528c;
                    h hVar = new h(activity, adOverlayInfoParcel4.J, adOverlayInfoParcel4.I.f274a, adOverlayInfoParcel4.O);
                    this.H = hVar;
                    hVar.setId(1000);
                    u7.k.C.f33312f.w(activity);
                    AdOverlayInfoParcel adOverlayInfoParcel5 = this.f36528c;
                    int i10 = adOverlayInfoParcel5.G;
                    if (i10 == 1) {
                        o4(false);
                        return;
                    }
                    if (i10 == 2) {
                        this.f36530e = new m(adOverlayInfoParcel5.f5901d);
                        o4(false);
                        return;
                    } else if (i10 == 3) {
                        o4(true);
                        return;
                    } else {
                        if (i10 != 5) {
                            throw new g("Could not determine ad overlay type.");
                        }
                        o4(false);
                        return;
                    }
                } catch (g e10) {
                    String message2 = e10.getMessage();
                    int i11 = z.f37050b;
                    a8.m.f(message2);
                    this.T = 4;
                    this.f36527b.finish();
                    return;
                }
                break;
        }
    }

    public final void h() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && this.C) {
            v(adOverlayInfoParcel.F);
        }
        if (this.D != null) {
            this.f36527b.setContentView(this.H);
            this.O = true;
            this.D.removeAllViews();
            this.D = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.E;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.E = null;
        }
        this.C = false;
    }

    public final void i4() {
        u00 u00Var;
        k kVar;
        if (this.Q) {
            return;
        }
        this.Q = true;
        u00 u00Var2 = this.f36529d;
        if (u00Var2 != null) {
            this.H.removeView(u00Var2.B());
            m mVar = this.f36530e;
            if (mVar != null) {
                this.f36529d.r0((Context) mVar.f33375c);
                this.f36529d.T0(false);
                if (((Boolean) r.f34166e.f34169c.a(yl.Ae)).booleanValue() && this.f36529d.getParent() != null) {
                    ((ViewGroup) this.f36529d.getParent()).removeView(this.f36529d.B());
                }
                ViewGroup viewGroup = (ViewGroup) this.f36530e.f33377e;
                View viewB = this.f36529d.B();
                m mVar2 = this.f36530e;
                viewGroup.addView(viewB, mVar2.f33374b, (ViewGroup.LayoutParams) mVar2.f33376d);
                this.f36530e = null;
            } else {
                Activity activity = this.f36527b;
                if (activity.getApplicationContext() != null) {
                    this.f36529d.r0(activity.getApplicationContext());
                }
            }
            this.f36529d = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
            kVar.t2(this.T);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f36528c;
        if (adOverlayInfoParcel2 == null || (u00Var = adOverlayInfoParcel2.f5901d) == null) {
            return;
        }
        k4(this.f36528c.f5901d.B(), u00Var.q0());
    }

    public final void j4(View view) {
        ti0 ti0VarQ0;
        si0 si0VarV0;
        u00 u00Var = this.f36529d;
        if (u00Var == null) {
            return;
        }
        ul ulVar = yl.A6;
        r rVar = r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (si0VarV0 = u00Var.v0()) != null) {
            synchronized (si0VarV0) {
                av0 av0Var = si0VarV0.f12857f;
                if (av0Var != null) {
                    u7.k.C.f33329x.getClass();
                    o90.p(new k0(25, av0Var, view));
                    return;
                }
                return;
            }
        }
        if (((Boolean) rVar.f34169c.a(yl.f15313z6)).booleanValue() && (ti0VarQ0 = u00Var.q0()) != null && ((tu0) ti0VarQ0.f13265b.C) == tu0.HTML) {
            o90 o90Var = u7.k.C.f33329x;
            uu0 uu0Var = ti0VarQ0.f13264a;
            o90Var.getClass();
            o90.p(new ka1(26, uu0Var, view));
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void k() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
            kVar.J0();
        }
        if (((Boolean) r.f34166e.f34169c.a(yl.f15131o6)).booleanValue() && this.f36529d != null && (!this.f36527b.isFinishing() || this.f36530e == null)) {
            this.f36529d.onPause();
        }
        d();
    }

    public final void l4(boolean z2) {
        if (this.f36528c.S) {
            return;
        }
        ul ulVar = yl.f15165q6;
        r rVar = r.f34166e;
        int iIntValue = ((Integer) rVar.f34169c.a(ulVar)).intValue();
        boolean z8 = ((Boolean) rVar.f34169c.a(yl.U1)).booleanValue() || z2;
        km0 km0Var = new km0();
        km0Var.f9862a = 0;
        km0Var.f9863b = 0;
        km0Var.f9864c = 0;
        km0Var.f9865d = 50;
        km0Var.f9862a = true != z8 ? 0 : iIntValue;
        km0Var.f9863b = true != z8 ? iIntValue : 0;
        km0Var.f9864c = iIntValue;
        this.f36531f = new l(this.f36527b, km0Var, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z8 ? 9 : 11);
        m4(z2, this.f36528c.C);
        this.H.addView(this.f36531f, layoutParams);
        j4(this.f36531f);
    }

    public final void m4(boolean z2, boolean z8) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        u7.f fVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        u7.f fVar2;
        ul ulVar = yl.S1;
        r rVar = r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        boolean zBooleanValue = ((Boolean) wlVar.a(ulVar)).booleanValue();
        boolean z10 = true;
        boolean z11 = zBooleanValue && (adOverlayInfoParcel2 = this.f36528c) != null && (fVar2 = adOverlayInfoParcel2.K) != null && fVar2.D;
        boolean z12 = ((Boolean) wlVar2.a(yl.T1)).booleanValue() && (adOverlayInfoParcel = this.f36528c) != null && (fVar = adOverlayInfoParcel.K) != null && fVar.E;
        if (z2 && z8 && z11 && !z12) {
            u00 u00Var = this.f36529d;
            try {
                JSONObject jSONObjectPut = new JSONObject().put("message", "Custom close has been disabled for interstitial ads in this ad slot.").put(HandleInvocationsFromAdViewer.KEY_ACTION, "useCustomClose");
                if (u00Var != null) {
                    u00Var.e("onError", jSONObjectPut);
                }
            } catch (JSONException e10) {
                int i4 = z.f37050b;
                a8.m.d("Error occurred while dispatching error event.", e10);
            }
        }
        l lVar = this.f36531f;
        if (lVar != null) {
            if (!z12 && (!z8 || z11)) {
                z10 = false;
            }
            ImageButton imageButton = lVar.f36551a;
            if (!z10) {
                imageButton.setVisibility(0);
                return;
            }
            imageButton.setVisibility(8);
            if (((Long) wlVar2.a(yl.W1)).longValue() > 0) {
                imageButton.animate().cancel();
                imageButton.clearAnimation();
            }
        }
    }

    public final void n4(int i4, boolean z2) {
        if (!z2) {
            this.H.setBackgroundColor(-16777216);
            return;
        }
        this.H.setBackgroundColor(0);
        this.J = i4;
        Window window = this.f36527b.getWindow();
        if (!((Boolean) r.f34166e.f34169c.a(yl.C1)).booleanValue() || Build.VERSION.SDK_INT < 31 || window == null) {
            return;
        }
        window.setBackgroundBlurRadius(i4);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    public final void o4(boolean z2) throws g {
        boolean z8;
        boolean z10;
        boolean z11;
        Window window;
        int i4;
        int i10;
        boolean z12;
        Activity activity = this.f36527b;
        if (!this.O) {
            activity.requestWindowFeature(1);
        }
        Window window2 = activity.getWindow();
        if (window2 == null) {
            throw new g("Invalid activity, no window available.");
        }
        u00 u00Var = this.f36528c.f5901d;
        o10 o10VarP = u00Var != null ? u00Var.P() : null;
        if (o10VarP != null) {
            synchronized (o10VarP.f11100d) {
                z12 = o10VarP.M;
            }
            if (z12) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        this.I = false;
        if (z8) {
            int i11 = this.f36528c.F;
            if (i11 == 6) {
                z10 = activity.getResources().getConfiguration().orientation == 1;
                this.I = z10;
            } else if (i11 == 7) {
                z10 = activity.getResources().getConfiguration().orientation == 2;
                this.I = z10;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(z10).length() + 41);
        sb2.append("Delay onShow to next orientation change: ");
        sb2.append(z10);
        String string = sb2.toString();
        int i12 = z.f37050b;
        a8.m.a(string);
        v(this.f36528c.F);
        window2.setFlags(16777216, 16777216);
        a8.m.a("Hardware acceleration on the AdActivity window enabled.");
        activity.setContentView(this.H);
        this.O = true;
        if (this.G) {
            this.H.setBackgroundColor(V);
            if (((Boolean) r.f34166e.f34169c.a(yl.C1)).booleanValue() && Build.VERSION.SDK_INT >= 31) {
                window2.setBackgroundBlurRadius(this.J);
            }
        } else {
            this.H.setBackgroundColor(-16777216);
        }
        if (z2) {
            try {
                mr mrVar = u7.k.C.f33310d;
                u00 u00Var2 = this.f36528c.f5901d;
                y0 y0VarZzN = u00Var2 != null ? u00Var2.zzN() : null;
                u00 u00Var3 = this.f36528c.f5901d;
                String strZzO = u00Var3 != null ? u00Var3.zzO() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
                z11 = z8;
                String str = strZzO;
                a8.a aVar = adOverlayInfoParcel.I;
                u00 u00Var4 = adOverlayInfoParcel.f5901d;
                window = window2;
                i4 = 31;
                u00 u00VarE = mr.e(activity, y0VarZzN, str, true, z11, null, null, aVar, null, u00Var4 != null ? u00Var4.zzk() : null, new pj(), null, null, null, null, null);
                this.f36529d = u00VarE;
                o10 o10VarP2 = u00VarE.P();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f36528c;
                kp kpVar = adOverlayInfoParcel2.L;
                lp lpVar = adOverlayInfoParcel2.f5902e;
                c cVar = adOverlayInfoParcel2.E;
                u00 u00Var5 = adOverlayInfoParcel2.f5901d;
                o10VarP2.j(null, kpVar, null, lpVar, cVar, true, null, u00Var5 != null ? u00Var5.P().S : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                this.f36529d.P().C = new n6.a(this, 21);
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f36528c;
                String str2 = adOverlayInfoParcel3.H;
                if (str2 != null) {
                    this.f36529d.loadUrl(str2);
                } else {
                    String str3 = adOverlayInfoParcel3.D;
                    if (str3 == null) {
                        throw new g("No URL or HTML to display in ad overlay.");
                    }
                    this.f36529d.loadDataWithBaseURL(adOverlayInfoParcel3.f5903f, str3, "text/html", "UTF-8", null);
                }
                u00 u00Var6 = this.f36528c.f5901d;
                if (u00Var6 != null) {
                    u00Var6.W(this);
                }
            } catch (Exception e10) {
                a8.m.d("Error obtaining webview.", e10);
                throw new g("Could not obtain webview for the overlay.", e10);
            }
        } else {
            window = window2;
            z11 = z8;
            i4 = 31;
            u00 u00Var7 = this.f36528c.f5901d;
            this.f36529d = u00Var7;
            u00Var7.r0(activity);
        }
        if (this.f36528c.S) {
            i10 = 0;
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.f36529d.zzD(), false);
            ul ulVar = yl.J1;
            r rVar = r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && Build.VERSION.SDK_INT >= 27) {
                this.f36529d.zzD().setTextClassifier(TextClassifier.NO_OP);
            }
            if (((Boolean) rVar.f34169c.a(yl.K1)).booleanValue()) {
                this.f36529d.zzD().setDownloadListener(f.f36538a);
            }
        } else {
            i10 = 0;
        }
        this.f36529d.y0(this);
        u00 u00Var8 = this.f36528c.f5901d;
        if (u00Var8 != null) {
            k4(this.H, u00Var8.q0());
        }
        if (this.f36528c.G != 5) {
            ViewParent parent = this.f36529d.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f36529d.B());
            }
            if (this.G) {
                this.f36529d.G0();
                if (((Boolean) r.f34166e.f34169c.a(yl.C1)).booleanValue() && Build.VERSION.SDK_INT >= i4) {
                    window.setBackgroundBlurRadius(this.J);
                }
            }
            if (this.f36528c.S) {
                Toolbar toolbar = new Toolbar(activity);
                this.S = toolbar;
                toolbar.setId(View.generateViewId());
                this.f36529d.B().setId(View.generateViewId());
                this.S.setBackgroundColor(-12303292);
                this.S.setVisibility(i10);
                try {
                    this.S.setNavigationIcon(u7.k.C.f33314h.c().getDrawable(R.drawable.admob_close_button_white_cross, null));
                } catch (Resources.NotFoundException | NullPointerException e11) {
                    z.l("Error obtaining close icon.", e11);
                }
                this.S.setNavigationOnClickListener(this.L);
                this.S.setTitleMarginStart(i10);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(10);
                this.H.addView(this.S, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(3, this.S.getId());
                layoutParams2.addRule(12);
                this.H.addView(this.f36529d.B(), layoutParams2);
                j4(this.S);
            } else {
                this.H.addView(this.f36529d.B(), -1, -1);
            }
        }
        if (!z2 && !this.I) {
            if (!((Boolean) r.f34166e.f34169c.a(yl.f15306yg)).booleanValue()) {
                this.f36529d.c0();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel4 = this.f36528c;
        if (adOverlayInfoParcel4.G != 5) {
            l4(z11);
            if (this.f36529d.X0()) {
                m4(z11, true);
                return;
            }
            return;
        }
        ii0 ii0Var = new ii0(activity, this, adOverlayInfoParcel4.M, adOverlayInfoParcel4.N);
        if (adOverlayInfoParcel4 != null) {
            try {
                iu iuVar = adOverlayInfoParcel4.R;
                if (iuVar != null) {
                    iuVar.D(new e9.b(ii0Var));
                    return;
                }
            } catch (RemoteException | g e12) {
                throw new g(e12.getMessage(), e12);
            }
        }
        throw new g("noioou");
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void p1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.F);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void u() {
        this.O = true;
    }

    public final void v(int i4) {
        int i10;
        Activity activity = this.f36527b;
        int i11 = activity.getApplicationInfo().targetSdkVersion;
        ul ulVar = yl.f15033i7;
        r rVar = r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (i11 < ((Integer) wlVar.a(ulVar)).intValue() || activity.getApplicationInfo().targetSdkVersion > ((Integer) wlVar2.a(yl.f15048j7)).intValue() || (i10 = Build.VERSION.SDK_INT) < ((Integer) wlVar2.a(yl.f15065k7)).intValue() || i10 > ((Integer) wlVar2.a(yl.f15083l7)).intValue()) {
            try {
                activity.setRequestedOrientation(i4);
            } catch (Throwable th2) {
                u7.k.C.f33314h.e("AdOverlay.setRequestedOrientation", th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzd() {
        this.T = 1;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zze() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel == null || (kVar = adOverlayInfoParcel.f5900c) == null) {
            return;
        }
        kVar.g1();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final boolean zzf() {
        this.T = 1;
        if (this.f36529d == null) {
            return true;
        }
        if (((Boolean) r.f34166e.f34169c.a(yl.Ca)).booleanValue() && this.f36529d.canGoBack()) {
            this.f36529d.goBack();
            return false;
        }
        boolean zU0 = this.f36529d.U0();
        if (!zU0) {
            this.f36529d.c("onbackblocked", Collections.EMPTY_MAP);
        }
        return zU0;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzh() {
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel == null || (kVar = adOverlayInfoParcel.f5900c) == null) {
            return;
        }
        kVar.u0();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzi() {
        k kVar;
        if (((Boolean) r.f34166e.f34169c.a(yl.f15131o6)).booleanValue()) {
            u00 u00Var = this.f36529d;
            if (u00Var == null || u00Var.V()) {
                int i4 = z.f37050b;
                a8.m.f("The webview does not exist. Ignoring action.");
            } else {
                this.f36529d.onResume();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel == null || (kVar = adOverlayInfoParcel.f5900c) == null) {
            return;
        }
        kVar.Z();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzj() {
        int i4;
        u7.f fVar;
        k kVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
            kVar.m0();
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f36528c;
        boolean z2 = (adOverlayInfoParcel2 == null || (fVar = adOverlayInfoParcel2.K) == null || !fVar.C) ? false : true;
        Window window = this.f36527b.getWindow();
        ul ulVar = yl.Y1;
        r rVar = r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            window.getDecorView().setSystemUiVisibility(true != z2 ? 5380 : 5894);
        } else {
            window.addFlags(1024);
            window.clearFlags(2048);
            if (z2) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        }
        if (((Boolean) wlVar2.a(yl.f15272wf)).booleanValue() && (i4 = Build.VERSION.SDK_INT) <= 34 && i4 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
            x5.m(window, false);
        }
        if (((Boolean) wlVar2.a(yl.f15131o6)).booleanValue()) {
            return;
        }
        u00 u00Var = this.f36529d;
        if (u00Var != null && !u00Var.V()) {
            this.f36529d.onResume();
        } else {
            int i10 = z.f37050b;
            a8.m.f("The webview does not exist. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzk() {
        k kVar;
        h();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36528c;
        if (adOverlayInfoParcel != null && (kVar = adOverlayInfoParcel.f5900c) != null) {
            kVar.M1();
        }
        if (!((Boolean) r.f34166e.f34169c.a(yl.f15131o6)).booleanValue() && this.f36529d != null && (!this.f36527b.isFinishing() || this.f36530e == null)) {
            this.f36529d.onPause();
        }
        d();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void O(e9.a aVar) {
    }
}
