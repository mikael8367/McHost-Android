package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zb0 implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15616a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cc0 f15617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f15618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager f15619d;

    public /* synthetic */ zb0(cc0 cc0Var, View view, WindowManager windowManager) {
        this.f15617b = cc0Var;
        this.f15618c = view;
        this.f15619d = windowManager;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.internal.ads.ac0] */
    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        int i4 = this.f15616a;
        cc0 cc0Var = this.f15617b;
        switch (i4) {
            case 0:
                u00 u00Var = (u00) obj;
                int i10 = z7.z.f37050b;
                a8.m.a("Hide native ad policy validator overlay.");
                u00Var.B().setVisibility(8);
                if (u00Var.B().getWindowToken() != null) {
                    this.f15619d.removeView(u00Var.B());
                }
                u00Var.destroy();
                ViewTreeObserver viewTreeObserver = this.f15618c.getViewTreeObserver();
                if (cc0Var.f6851c != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(cc0Var.f6851c);
                    break;
                }
                break;
            default:
                final u00 u00Var2 = (u00) obj;
                u00Var2.P().C = new bc0(0, cc0Var, map);
                if (map != null) {
                    final View view = this.f15618c;
                    Context context = view.getContext();
                    String str = (String) map.get("validator_width");
                    ul ulVar = yl.D9;
                    wl wlVar = v7.r.f34166e.f34169c;
                    int iB = cc0.b(((Integer) wlVar.a(ulVar)).intValue(), context, str);
                    int iB2 = cc0.b(((Integer) wlVar.a(yl.E9)).intValue(), context, (String) map.get("validator_height"));
                    int iB3 = cc0.b(0, context, (String) map.get("validator_x"));
                    int iB4 = cc0.b(0, context, (String) map.get("validator_y"));
                    u00Var2.f0(new y0(1, iB, iB2));
                    try {
                        u00Var2.zzD().getSettings().setUseWideViewPort(((Boolean) wlVar.a(yl.F9)).booleanValue());
                        u00Var2.zzD().getSettings().setLoadWithOverviewMode(((Boolean) wlVar.a(yl.G9)).booleanValue());
                        break;
                    } catch (NullPointerException unused) {
                    }
                    final WindowManager.LayoutParams layoutParamsF = androidx.datastore.preferences.protobuf.l1.F();
                    layoutParamsF.x = iB3;
                    layoutParamsF.y = iB4;
                    View viewB = u00Var2.B();
                    final WindowManager windowManager = this.f15619d;
                    windowManager.updateViewLayout(viewB, layoutParamsF);
                    final String str2 = (String) map.get("orientation");
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        final int i11 = ((UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(str2) || CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str2)) ? rect.bottom : rect.top) - iB4;
                        cc0Var.f6851c = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.ac0
                            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                            public final /* synthetic */ void onScrollChanged() {
                                Rect rect2 = new Rect();
                                if (view.getGlobalVisibleRect(rect2)) {
                                    u00 u00Var3 = u00Var2;
                                    if (u00Var3.B().getWindowToken() == null) {
                                        return;
                                    }
                                    String str3 = str2;
                                    boolean zEquals = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(str3);
                                    int i12 = i11;
                                    WindowManager.LayoutParams layoutParams = layoutParamsF;
                                    if (zEquals || CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str3)) {
                                        layoutParams.y = rect2.bottom - i12;
                                    } else {
                                        layoutParams.y = rect2.top - i12;
                                    }
                                    windowManager.updateViewLayout(u00Var3.B(), layoutParams);
                                }
                            }
                        };
                        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                        if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                            viewTreeObserver2.addOnScrollChangedListener(cc0Var.f6851c);
                        }
                    }
                    String str3 = (String) map.get("overlay_url");
                    if (!TextUtils.isEmpty(str3)) {
                        u00Var2.loadUrl(str3);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zb0(cc0 cc0Var, WindowManager windowManager, View view) {
        this.f15617b = cc0Var;
        this.f15619d = windowManager;
        this.f15618c = view;
    }
}
