package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p30 implements k30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11512b;

    public /* synthetic */ p30(Object obj, int i4) {
        this.f11511a = i4;
        this.f11512b = obj;
    }

    @Override // com.google.android.gms.internal.ads.k30
    public final void a(HashMap map) {
        switch (this.f11511a) {
            case 0:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15006gc)).booleanValue()) {
                    r41.Q(ga1.s(((xl) this.f11512b).a(true)), Throwable.class, o30.f11154b, ky.f9963a);
                    return;
                }
                return;
            case 1:
                String str = (String) map.get("render_in_browser");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    ((gq0) this.f11512b).a(Boolean.parseBoolean(str));
                    return;
                } catch (Exception e10) {
                    throw new IllegalStateException("Invalid render_in_browser state", e10);
                }
            default:
                CookieManager cookieManager = (CookieManager) this.f11512b;
                if (cookieManager == null) {
                    return;
                }
                if (((String) map.get("clear")) == null) {
                    String str2 = (String) map.get("cookie");
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    cookieManager.setCookie((String) v7.r.f34166e.f34169c.a(yl.H1), str2);
                    return;
                }
                String str3 = (String) v7.r.f34166e.f34169c.a(yl.H1);
                String cookie = cookieManager.getCookie(str3);
                if (cookie != null) {
                    List listO = b1.p.d(new u41(';')).o(cookie);
                    for (int i4 = 0; i4 < listO.size(); i4++) {
                        String str4 = (String) listO.get(i4);
                        b1.p pVarD = b1.p.d(new u41('='));
                        str4.getClass();
                        h51 h51Var = (h51) ((i51) pVarD.f1848c).d(pVarD, str4);
                        if (!h51Var.hasNext()) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(0).length() + 70);
                            sb2.append("position (0) must be less than the number of elements that remained (0)");
                            throw new IndexOutOfBoundsException(sb2.toString());
                        }
                        cookieManager.setCookie(str3, String.valueOf((String) h51Var.next()).concat(String.valueOf((String) v7.r.f34166e.f34169c.a(yl.f15178r1))));
                    }
                    return;
                }
                return;
        }
    }

    public p30(Context context) {
        this.f11511a = 2;
        this.f11512b = u7.k.C.f33312f.q();
    }
}
