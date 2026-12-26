package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ImageView.ScaleType f12360k = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.b0 f12361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rq0 f12362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kb0 f12363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ib0 f12364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yb0 f12365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cc0 f12366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f12367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f12368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xn f12369i;
    public final gb0 j;

    public rb0(z7.b0 b0Var, rq0 rq0Var, kb0 kb0Var, ib0 ib0Var, yb0 yb0Var, cc0 cc0Var, Executor executor, jy jyVar, gb0 gb0Var) {
        this.f12361a = b0Var;
        this.f12362b = rq0Var;
        this.f12369i = rq0Var.j;
        this.f12363c = kb0Var;
        this.f12364d = ib0Var;
        this.f12365e = yb0Var;
        this.f12366f = cc0Var;
        this.f12367g = executor;
        this.f12368h = jyVar;
        this.j = gb0Var;
    }

    public static void b(RelativeLayout.LayoutParams layoutParams, int i4) {
        if (i4 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i4 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i4 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    public final void a(ec0 ec0Var) {
        if (ec0Var == null) {
            return;
        }
        Context context = ec0Var.E0().getContext();
        if (androidx.datastore.preferences.protobuf.l1.D(context, this.f12363c.f9773a)) {
            if (!(context instanceof Activity)) {
                int i4 = z7.z.f37050b;
                a8.m.a("Activity context is needed for policy validator.");
                return;
            }
            cc0 cc0Var = this.f12366f;
            if (cc0Var == null || ec0Var.n2() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(cc0Var.a(ec0Var.n2(), windowManager), androidx.datastore.preferences.protobuf.l1.F());
            } catch (d10 e10) {
                z7.z.l("web view can not be obtained", e10);
            }
        }
    }

    public final boolean c(ViewGroup viewGroup, boolean z2) {
        View view;
        if (z2) {
            ib0 ib0Var = this.f12364d;
            synchronized (ib0Var) {
                view = ib0Var.f8995o;
            }
        } else {
            ib0 ib0Var2 = this.f12364d;
            synchronized (ib0Var2) {
                view = ib0Var2.f8996p;
            }
        }
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        viewGroup.addView(view, ((Boolean) v7.r.f34166e.f34169c.a(yl.Y4)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }
}
