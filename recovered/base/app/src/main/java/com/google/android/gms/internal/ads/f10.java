package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.fatfrog.mchost.R;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f10 extends FrameLayout implements u00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k10 f7826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n8 f7827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f7828c;

    public f10(k10 k10Var, se0 se0Var) {
        super(k10Var.getContext());
        this.f7828c = new AtomicBoolean();
        this.f7826a = k10Var;
        this.f7827b = new n8(k10Var.f9611a.f13410c, this, this, se0Var);
        addView(k10Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void A0(boolean z2) {
        this.f7826a.A0(z2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void B0(m10 m10Var) {
        this.f7826a.B0(m10Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void C0(String str, tp tpVar) {
        this.f7826a.C0(str, tpVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void D0(y7.e eVar, boolean z2, boolean z8, String str) {
        this.f7826a.D0(eVar, z2, z8, str);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void E0() {
        this.f7826a.E0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void F0(boolean z2, int i4, String str, boolean z8, boolean z10) {
        this.f7826a.F0(z2, i4, str, z8, z10);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void G0() {
        setBackgroundColor(0);
        this.f7826a.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final qf H0() {
        return this.f7826a.f9613b;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final n8 I0() {
        return this.f7827b;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void K0(int i4) {
        this.f7826a.K0(i4);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final Context L() {
        return this.f7826a.f9611a.f13410c;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean L0() {
        return this.f7828c.get();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void M0(String str, wy0 wy0Var) {
        this.f7826a.M0(str, wy0Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final tq0 N() {
        return this.f7826a.f9615c;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void N0(boolean z2) {
        this.f7826a.J.f11095a0 = z2;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final yz O(String str) {
        return this.f7826a.O(str);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean O0() {
        return this.f7826a.O0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final o10 P() {
        return this.f7826a.J;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void P0(boolean z2, long j) {
        this.f7826a.P0(z2, j);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void Q(boolean z2, int i4, String str, String str2, boolean z8) {
        this.f7826a.Q(z2, i4, str, str2, z8);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final wn Q0() {
        return this.f7826a.Q0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void R(int i4) {
        this.f7826a.R(i4);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void R0() {
        this.f7826a.f9638x0 = true;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void S(zc0 zc0Var) {
        this.f7826a.S(zc0Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void S0() {
        this.f7826a.S0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void T(si0 si0Var) {
        this.f7826a.T(si0Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void T0(boolean z2) {
        this.f7826a.T0(z2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void U(String str, String str2) {
        this.f7826a.U(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean U0() {
        return this.f7826a.U0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean V() {
        return this.f7826a.V();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void V0(boolean z2) {
        this.f7826a.V0(z2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void W(y7.d dVar) {
        this.f7826a.W(dVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void W0(hq0 hq0Var, jq0 jq0Var) {
        k10 k10Var = this.f7826a;
        k10Var.F = hq0Var;
        k10Var.G = jq0Var;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void X(ui uiVar) {
        this.f7826a.X(uiVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean X0() {
        return this.f7826a.X0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void Y(wn wnVar) {
        this.f7826a.Y(wnVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final oa0 a() {
        return this.f7826a.f9625k0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != this.f7826a) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void b(String str, JSONObject jSONObject) {
        this.f7826a.zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final int b0() {
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.Z4)).booleanValue() ? this.f7826a.getMeasuredWidth() : getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.ar
    public final void c(String str, Map map) {
        this.f7826a.c(str, map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void c0() {
        this.f7826a.c0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean canGoBack() {
        return this.f7826a.canGoBack();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void d() {
        this.f7826a.d();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void d0(ti0 ti0Var) {
        this.f7826a.d0(ti0Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void destroy() {
        si0 si0VarV0;
        k10 k10Var = this.f7826a;
        ti0 ti0VarQ0 = k10Var.q0();
        if (ti0VarQ0 != null) {
            z7.a0 a0Var = z7.d0.f36977l;
            a0Var.post(new g(ti0VarQ0, 26));
            a0Var.postDelayed(new e10(k10Var, 1), ((Integer) v7.r.f34166e.f34169c.a(yl.f15296y6)).intValue());
        } else if (!((Boolean) v7.r.f34166e.f34169c.a(yl.A6)).booleanValue() || (si0VarV0 = k10Var.v0()) == null) {
            k10Var.destroy();
        } else {
            z7.d0.f36977l.post(new pa.k0(13, this, si0VarV0));
        }
    }

    @Override // com.google.android.gms.internal.ads.ar
    public final void e(String str, JSONObject jSONObject) {
        this.f7826a.e(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ui e0() {
        return this.f7826a.e0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void f0(y0 y0Var) {
        this.f7826a.f0(y0Var);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void g0(String str, yz yzVar) {
        this.f7826a.g0(str, yzVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void goBack() {
        this.f7826a.goBack();
    }

    public final void h() {
        n8 n8Var = this.f7827b;
        n8Var.getClass();
        w8.z.d("onDestroy must be called from the UI thread.");
        yy yyVar = (yy) n8Var.f10805f;
        if (yyVar != null) {
            yyVar.f15437e.a();
            vy vyVar = yyVar.C;
            if (vyVar != null) {
                vyVar.l();
            }
            yyVar.d();
            ((f10) n8Var.f10803d).removeView((yy) n8Var.f10805f);
            n8Var.f10805f = null;
        }
        this.f7826a.h();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ListenableFuture h0() {
        return this.f7826a.h0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void j0(boolean z2) {
        this.f7826a.j0(z2);
    }

    @Override // u7.g
    public final void k() {
        this.f7826a.k();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void k0(int i4, boolean z2) {
        this.f7826a.k0(i4, z2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final y7.d l0() {
        return this.f7826a.l0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void loadData(String str, String str2, String str3) {
        this.f7826a.loadData(str, "text/html", str3);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) throws Throwable {
        this.f7826a.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void loadUrl(String str) {
        this.f7826a.loadUrl(str);
    }

    @Override // u7.g
    public final void n() {
        this.f7826a.n();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final jq0 n0() {
        return this.f7826a.G;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final int o() {
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.Z4)).booleanValue() ? this.f7826a.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void o0() {
        ti0 ti0VarQ0;
        si0 si0VarV0;
        k10 k10Var = this.f7826a;
        TextView textView = new TextView(getContext());
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        Resources resourcesC = kVar.f33314h.c();
        textView.setText(resourcesC != null ? resourcesC.getString(R.string.s7) : "Test Ad");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        ul ulVar = yl.A6;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (si0VarV0 = k10Var.v0()) != null) {
            synchronized (si0VarV0) {
                av0 av0Var = si0VarV0.f12857f;
                if (av0Var != null) {
                    kVar.f33329x.getClass();
                    o90.p(new pa.k0(25, av0Var, textView));
                    return;
                }
                return;
            }
        }
        if (((Boolean) rVar.f34169c.a(yl.f15313z6)).booleanValue() && (ti0VarQ0 = k10Var.q0()) != null && ((tu0) ti0VarQ0.f13265b.C) == tu0.HTML) {
            o90 o90Var = kVar.f33329x;
            uu0 uu0Var = ti0VarQ0.f13264a;
            o90Var.getClass();
            o90.p(new ka1(26, uu0Var, textView));
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void onPause() {
        vy vyVar;
        n8 n8Var = this.f7827b;
        n8Var.getClass();
        w8.z.d("onPause must be called from the UI thread.");
        yy yyVar = (yy) n8Var.f10805f;
        if (yyVar != null && (vyVar = yyVar.C) != null) {
            vyVar.n();
        }
        this.f7826a.onPause();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void onResume() {
        this.f7826a.onResume();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void p0(String str, String str2) throws Throwable {
        this.f7826a.p0(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final hq0 q() {
        return this.f7826a.F;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ti0 q0() {
        return this.f7826a.q0();
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
        k10 k10Var = this.f7826a;
        if (k10Var != null) {
            k10Var.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void r0(Context context) {
        this.f7826a.r0(context);
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        this.f7826a.s(diVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final y7.d s0() {
        return this.f7826a.s0();
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.u00
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f7826a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.u00
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f7826a.setOnTouchListener(onTouchListener);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f7826a.setWebChromeClient(webChromeClient);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f7826a.setWebViewClient(webViewClient);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void t0(String str, tp tpVar) {
        this.f7826a.t0(str, tpVar);
    }

    @Override // v7.a
    public final void u() {
        k10 k10Var = this.f7826a;
        if (k10Var != null) {
            k10Var.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void v(int i4) {
        yy yyVar = (yy) this.f7827b.f10805f;
        if (yyVar != null) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15308z0)).booleanValue()) {
                yyVar.f15434b.setBackgroundColor(i4);
                yyVar.f15435c.setBackgroundColor(i4);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final si0 v0() {
        return this.f7826a.v0();
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        k10 k10Var = this.f7826a;
        if (k10Var != null) {
            k10Var.w();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean w0() {
        return this.f7826a.w0();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void x0(int i4, boolean z2, boolean z8) {
        this.f7826a.x0(i4, z2, z8);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void y0(y7.d dVar) {
        this.f7826a.y0(dVar);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void z0(int i4) {
        this.f7826a.z0(i4);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final WebView zzD() {
        return this.f7826a;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final y0 zzN() {
        return this.f7826a.zzN();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final String zzO() {
        return this.f7826a.zzO();
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void zza(String str) {
        this.f7826a.j(str);
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void zzc(String str, String str2) {
        this.f7826a.zzc("window.inspectorInfo", str2);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final m10 zzh() {
        return this.f7826a.zzh();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final bm zzi() {
        return this.f7826a.f9623i0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final Activity zzj() {
        return this.f7826a.f9611a.f13408a;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final u0.m zzk() {
        return this.f7826a.C;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void zzl() {
        this.f7826a.zzl();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final String zzm() {
        return this.f7826a.zzm();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final String zzn() {
        return this.f7826a.zzn();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final int zzp() {
        return this.f7826a.zzp();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final a8.a zzs() {
        return this.f7826a.f9619e;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final View B() {
        return this;
    }
}
