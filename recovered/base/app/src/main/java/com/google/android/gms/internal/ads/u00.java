package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface u00 extends v7.a, v90, ar, gr, ei, u7.g {
    void A0(boolean z2);

    View B();

    void B0(m10 m10Var);

    void C0(String str, tp tpVar);

    void D0(y7.e eVar, boolean z2, boolean z8, String str);

    void E0();

    void F0(boolean z2, int i4, String str, boolean z8, boolean z10);

    void G0();

    qf H0();

    n8 I0();

    void K0(int i4);

    Context L();

    boolean L0();

    void M0(String str, wy0 wy0Var);

    tq0 N();

    void N0(boolean z2);

    yz O(String str);

    boolean O0();

    o10 P();

    void P0(boolean z2, long j);

    void Q(boolean z2, int i4, String str, String str2, boolean z8);

    wn Q0();

    void R(int i4);

    void R0();

    void S(zc0 zc0Var);

    void S0();

    void T(si0 si0Var);

    void T0(boolean z2);

    void U(String str, String str2);

    boolean U0();

    boolean V();

    void V0(boolean z2);

    void W(y7.d dVar);

    void W0(hq0 hq0Var, jq0 jq0Var);

    void X(ui uiVar);

    boolean X0();

    void Y(wn wnVar);

    oa0 a();

    ArrayList a0();

    int b0();

    void c0();

    boolean canGoBack();

    void d();

    void d0(ti0 ti0Var);

    void destroy();

    ui e0();

    void f0(y0 y0Var);

    void g0(String str, yz yzVar);

    Context getContext();

    ViewGroup.LayoutParams getLayoutParams();

    ViewParent getParent();

    int getWidth();

    void goBack();

    ListenableFuture h0();

    boolean isAttachedToWindow();

    void j0(boolean z2);

    void k0(int i4, boolean z2);

    y7.d l0();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    jq0 n0();

    int o();

    void o0();

    void onPause();

    void onResume();

    void p0(String str, String str2);

    hq0 q();

    ti0 q0();

    void r0(Context context);

    y7.d s0();

    void setBackgroundColor(int i4);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void t0(String str, tp tpVar);

    void v(int i4);

    si0 v0();

    boolean w0();

    void x0(int i4, boolean z2, boolean z8);

    void y0(y7.d dVar);

    void z0(int i4);

    WebView zzD();

    y0 zzN();

    String zzO();

    m10 zzh();

    bm zzi();

    Activity zzj();

    u0.m zzk();

    void zzl();

    String zzm();

    String zzn();

    int zzp();

    a8.a zzs();
}
