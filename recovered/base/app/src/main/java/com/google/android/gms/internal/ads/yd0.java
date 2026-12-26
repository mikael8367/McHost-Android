package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebView;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qf f14836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nm f14837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f14838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0.m f14839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pj f14840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o80 f14841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oi0 f14842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tq0 f14843i;
    public final se0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s10 f14844k;

    public yd0(Context context, qf qfVar, nm nmVar, a8.a aVar, u0.m mVar, pj pjVar, o80 o80Var, oi0 oi0Var, tq0 tq0Var, se0 se0Var, s10 s10Var) {
        this.f14835a = context;
        this.f14836b = qfVar;
        this.f14837c = nmVar;
        this.f14838d = aVar;
        this.f14839e = mVar;
        this.f14840f = pjVar;
        this.f14841g = o80Var;
        this.f14842h = oi0Var;
        this.f14843i = tq0Var;
        this.j = se0Var;
        this.f14844k = s10Var;
    }

    public final u00 a(v7.e3 e3Var, hq0 hq0Var, jq0 jq0Var) {
        u00 u00VarE = mr.e(this.f14835a, y0.a(e3Var), e3Var.f34065a, false, false, this.f14836b, this.f14837c, this.f14838d, new vf(this, 21), this.f14839e, this.f14840f, hq0Var, jq0Var, this.f14842h, this.f14843i, this.j);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14941cg)).booleanValue()) {
            WebView webViewZzD = u00VarE.zzD();
            if (this.f14844k.f12591a != null) {
                try {
                    int i4 = p5.d.f29634a;
                    if (!q5.n.f30349i.b()) {
                        throw q5.n.a();
                    }
                    ((WebViewProviderBoundaryInterface) p5.d.a(webViewZzD).f28400a).setProfile("GMA_WEBVIEW_PROFILE");
                    z7.z.k("WebViewCompat Profile is defined");
                    return u00VarE;
                } catch (IllegalStateException e10) {
                    String strConcat = "WebViewCompat error: ".concat(e10.toString());
                    int i10 = z7.z.f37050b;
                    a8.m.f(strConcat);
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14923bg)).booleanValue()) {
                        u7.k.C.f33314h.d("WebViewCompat.setProfile", e10);
                    }
                }
            }
        }
        return u00VarE;
    }
}
