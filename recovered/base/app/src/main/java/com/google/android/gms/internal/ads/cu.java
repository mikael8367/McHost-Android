package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.unity3d.ads.BuildConfig;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cu extends zu {
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public final Object I;
    public final u00 J;
    public final Activity K;
    public y0 L;
    public ImageView M;
    public LinearLayout N;
    public final dl0 O;
    public PopupWindow P;
    public RelativeLayout Q;
    public ViewGroup R;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6998f;

    static {
        q.f fVar = new q.f(7);
        Collections.addAll(fVar, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        Collections.unmodifiableSet(fVar);
    }

    public cu(f10 f10Var, dl0 dl0Var) {
        super(f10Var, "resize");
        this.f6997e = "top-right";
        this.f6998f = true;
        this.C = 0;
        this.D = 0;
        this.E = -1;
        this.F = 0;
        this.G = 0;
        this.H = -1;
        this.I = new Object();
        this.J = f10Var;
        this.K = f10Var.zzj();
        this.O = dl0Var;
    }

    public final void B(boolean z2) {
        synchronized (this.I) {
            try {
                if (this.P != null) {
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Bc)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        C(z2);
                    } else {
                        ky.f9968f.k(new bu(0, this, z2));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(boolean z2) {
        ul ulVar = yl.Cc;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        boolean zBooleanValue = ((Boolean) wlVar.a(ulVar)).booleanValue();
        u00 u00Var = this.J;
        if (zBooleanValue) {
            this.Q.removeView((View) u00Var);
            this.P.dismiss();
        } else {
            this.P.dismiss();
            this.Q.removeView((View) u00Var);
        }
        if (((Boolean) wlVar2.a(yl.Dc)).booleanValue()) {
            View view = (View) u00Var;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.R;
        if (viewGroup != null) {
            viewGroup.removeView(this.M);
            if (((Boolean) wlVar2.a(yl.Ec)).booleanValue()) {
                try {
                    this.R.addView((View) u00Var);
                    u00Var.f0(this.L);
                } catch (IllegalStateException e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.d("Unable to add webview back to view hierarchy.", e10);
                    u7.k.C.f33314h.d("MraidCallResizeHandler.collapseInternal", e10);
                }
            } else {
                this.R.addView((View) u00Var);
                u00Var.f0(this.L);
            }
        }
        if (z2) {
            z(BuildConfig.FLAVOR);
            dl0 dl0Var = this.O;
            if (dl0Var != null) {
                ((xd0) dl0Var.f7314b).f14523c.v1(x70.f14475e);
            }
        }
        this.P = null;
        this.Q = null;
        this.R = null;
        this.N = null;
    }
}
