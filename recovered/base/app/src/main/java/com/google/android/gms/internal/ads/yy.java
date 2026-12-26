package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yy extends FrameLayout implements uy {
    public final vy C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public long H;
    public long I;
    public String J;
    public String[] K;
    public Bitmap L;
    public final ImageView M;
    public boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u00 f15433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f15434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f15435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dm f15436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xy f15437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15438f;

    public yy(Context context, u00 u00Var, int i4, boolean z2, dm dmVar, dz dzVar, se0 se0Var) {
        dm dmVar2;
        vy tyVar;
        vy o00Var;
        super(context);
        this.f15433a = u00Var;
        this.f15436d = dmVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f15434b = frameLayout;
        ul ulVar = yl.f15209t;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            frameLayout.setBackgroundColor(-16777216);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        w8.z.h(u00Var.zzk());
        Object obj = u00Var.zzk().f33225a;
        ez ezVar = new ez(context, u00Var.zzs(), u00Var.zzm(), dmVar, u00Var.zzi());
        if (i4 == 3) {
            o00Var = new o00(context, ezVar);
            dmVar2 = dmVar;
        } else {
            if (i4 == 2) {
                u00Var.zzN().getClass();
                tyVar = new kz(context, ezVar, u00Var, z2, dzVar, se0Var);
                dmVar2 = dmVar;
            } else {
                dmVar2 = dmVar;
                tyVar = new ty(context, u00Var, z2, u00Var.zzN().b(), new ez(context, u00Var.zzs(), u00Var.zzm(), dmVar, u00Var.zzi()), se0Var);
            }
            o00Var = tyVar;
        }
        this.C = o00Var;
        View view = new View(context);
        this.f15435c = view;
        view.setBackgroundColor(0);
        frameLayout.addView(o00Var, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) wlVar2.a(yl.f15308z0)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) wlVar2.a(yl.f15258w0)).booleanValue()) {
            a();
        }
        this.M = new ImageView(context);
        this.f15438f = ((Long) wlVar2.a(yl.B0)).longValue();
        boolean zBooleanValue = ((Boolean) wlVar2.a(yl.f15291y0)).booleanValue();
        this.G = zBooleanValue;
        dmVar2.c("spinner_used", true != zBooleanValue ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        this.f15437e = new xy(this);
        o00Var.j(this);
    }

    public final void a() {
        vy vyVar = this.C;
        if (vyVar == null) {
            return;
        }
        TextView textView = new TextView(vyVar.getContext());
        Resources resourcesC = u7.k.C.f33314h.c();
        textView.setText(String.valueOf(resourcesC == null ? "AdMob - " : resourcesC.getString(R.string.watermark_label_prefix)).concat(vyVar.i()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        FrameLayout frameLayout = this.f15434b;
        frameLayout.addView(textView, layoutParams);
        frameLayout.bringChildToFront(textView);
    }

    public final void b() {
        vy vyVar = this.C;
        if (vyVar == null) {
            return;
        }
        long jP = vyVar.p();
        if (this.H == jP || jP <= 0) {
            return;
        }
        float f10 = jP / 1000.0f;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue()) {
            String strValueOf = String.valueOf(f10);
            String strValueOf2 = String.valueOf(vyVar.w());
            String strValueOf3 = String.valueOf(vyVar.v());
            String strValueOf4 = String.valueOf(vyVar.u());
            String strValueOf5 = String.valueOf(vyVar.y());
            u7.k.C.f33316k.getClass();
            c("timeupdate", "time", strValueOf, "totalBytes", strValueOf2, "qoeCachedBytes", strValueOf3, "qoeLoadedBytes", strValueOf4, "droppedFrames", strValueOf5, "reportTime", String.valueOf(System.currentTimeMillis()));
        } else {
            c("timeupdate", "time", String.valueOf(f10));
        }
        this.H = jP;
    }

    public final void c(String str, String... strArr) {
        HashMap map = new HashMap();
        vy vyVar = this.C;
        Integer numZ = vyVar != null ? vyVar.z() : null;
        if (numZ != null) {
            map.put("playerId", numZ.toString());
        }
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.f15433a.c("onVideoEvent", map);
    }

    public final void d() {
        u00 u00Var = this.f15433a;
        if (u00Var.zzj() == null || !this.E || this.F) {
            return;
        }
        u00Var.zzj().getWindow().clearFlags(128);
        this.E = false;
    }

    public final void e() {
        vy vyVar = this.C;
        if (vyVar != null && this.I == 0) {
            c("canplaythrough", "duration", String.valueOf(vyVar.o() / 1000.0f), "videoWidth", String.valueOf(vyVar.s()), "videoHeight", String.valueOf(vyVar.t()));
        }
    }

    public final void f() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.L2)).booleanValue()) {
            xy xyVar = this.f15437e;
            xyVar.f14664c = false;
            z7.a0 a0Var = z7.d0.f36977l;
            a0Var.removeCallbacks(xyVar);
            a0Var.postDelayed(xyVar, 250L);
        }
        u00 u00Var = this.f15433a;
        if (u00Var.zzj() != null && !this.E) {
            boolean z2 = (u00Var.zzj().getWindow().getAttributes().flags & 128) != 0;
            this.F = z2;
            if (!z2) {
                u00Var.zzj().getWindow().addFlags(128);
                this.E = true;
            }
        }
        this.D = true;
    }

    public final void finalize() throws Throwable {
        try {
            this.f15437e.a();
            vy vyVar = this.C;
            if (vyVar != null) {
                ky.f9968f.execute(new g(vyVar, 20));
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        c("pause", new String[0]);
        d();
        this.D = false;
    }

    public final void h() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.L2)).booleanValue()) {
            this.f15437e.a();
        }
        c("ended", new String[0]);
        d();
    }

    public final void i() {
        if (this.N && this.L != null) {
            ImageView imageView = this.M;
            if (imageView.getParent() == null) {
                imageView.setImageBitmap(this.L);
                imageView.invalidate();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.f15434b;
                frameLayout.addView(imageView, layoutParams);
                frameLayout.bringChildToFront(imageView);
            }
        }
        this.f15437e.a();
        this.I = this.H;
        z7.d0.f36977l.post(new wy(this, 1));
    }

    public final void j(int i4, int i10) {
        if (this.G) {
            ul ulVar = yl.A0;
            v7.r rVar = v7.r.f34166e;
            int iMax = Math.max(i4 / ((Integer) rVar.f34169c.a(ulVar)).intValue(), 1);
            int iMax2 = Math.max(i10 / ((Integer) rVar.f34169c.a(ulVar)).intValue(), 1);
            Bitmap bitmap = this.L;
            if (bitmap != null && bitmap.getWidth() == iMax && this.L.getHeight() == iMax2) {
                return;
            }
            this.L = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.N = false;
        }
    }

    public final void k() {
        this.f15435c.setVisibility(4);
        z7.d0.f36977l.post(new wy(this, 2));
    }

    public final void l(int i4, int i10, int i11, int i12) {
        if (z7.z.m()) {
            int length = String.valueOf(i4).length();
            StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(i10).length() + 3 + String.valueOf(i11).length() + 3 + String.valueOf(i12).length());
            a4.a.t(sb2, "Set video bounds to x:", i4, ";y:", i10);
            sb2.append(";w:");
            sb2.append(i11);
            sb2.append(";h:");
            sb2.append(i12);
            z7.z.k(sb2.toString());
        }
        if (i11 == 0 || i12 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i12);
        layoutParams.setMargins(i4, i10, 0, 0);
        this.f15434b.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        xy xyVar = this.f15437e;
        if (z2) {
            xyVar.f14664c = false;
            z7.a0 a0Var = z7.d0.f36977l;
            a0Var.removeCallbacks(xyVar);
            a0Var.postDelayed(xyVar, 250L);
        } else {
            xyVar.a();
            this.I = this.H;
        }
        z7.d0.f36977l.post(new xy(this, z2, 1));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
        boolean z2 = false;
        xy xyVar = this.f15437e;
        if (i4 == 0) {
            xyVar.f14664c = false;
            z7.a0 a0Var = z7.d0.f36977l;
            a0Var.removeCallbacks(xyVar);
            a0Var.postDelayed(xyVar, 250L);
            z2 = true;
        } else {
            xyVar.a();
            this.I = this.H;
        }
        z7.d0.f36977l.post(new xy(this, z2, 0));
    }
}
