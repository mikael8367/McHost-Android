package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.n0;
import com.google.android.gms.internal.ads.fl0;
import com.google.android.gms.internal.ads.h41;
import com.google.android.gms.internal.ads.j41;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.m41;
import com.google.android.gms.internal.ads.p41;
import com.google.android.gms.internal.ads.s1;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.yo0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements w8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6037f;

    @Override // w8.d
    public void a(v8.b bVar) {
        ((e) this.f6037f).I.post(new pa.k0(3, this, bVar, false));
    }

    public void b(v8.b bVar) {
        p pVar = (p) ((e) this.f6037f).F.get((a) this.f6034c);
        if (pVar != null) {
            pVar.k(bVar);
        }
    }

    public synchronized boolean c(Context context) {
        if (!p41.a(context)) {
            return false;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            this.f6036e = new fl0(new m41(context), 11);
        } catch (NullPointerException e10) {
            z7.z.k("Error connecting LMD Overlay service");
            u7.k.C.f33314h.d("LastMileDeliveryOverlay.bindLastMileDeliveryService", e10);
        }
        if (((fl0) this.f6036e) == null) {
            this.f6032a = false;
            return false;
        }
        if (((n6.d) this.f6037f) == null) {
            this.f6037f = new n6.d(this);
        }
        this.f6032a = true;
        return true;
    }

    public void d(u00 u00Var, h41 h41Var) {
        String str = h41Var.f8533b;
        if (u00Var == null) {
            e("adWebview missing", "onLMDShow");
            return;
        }
        this.f6035d = u00Var;
        if (!this.f6032a && !c(u00Var.getContext())) {
            e("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15172qd)).booleanValue()) {
            this.f6034c = str;
        }
        if (((n6.d) this.f6037f) == null) {
            this.f6037f = new n6.d(this);
        }
        fl0 fl0Var = (fl0) this.f6036e;
        if (fl0Var != null) {
            n6.d dVar = (n6.d) this.f6037f;
            m41 m41Var = (m41) fl0Var.f8039b;
            uj0 uj0Var = m41Var.f10466a;
            if (uj0Var == null) {
                m41.f10464c.c("error: %s", "Play Store not found.");
            } else if (m41.c(dVar, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, str))) {
                uj0Var.f(new yo0(9, uj0Var, new s1(13, m41Var, h41Var, dVar)));
            }
        }
    }

    public void e(String str, String str2) {
        z7.z.k(str);
        if (((u00) this.f6035d) != null) {
            HashMap map = new HashMap();
            map.put("message", str);
            map.put(HandleInvocationsFromAdViewer.KEY_ACTION, str2);
            f("onError", map);
        }
    }

    public void f(String str, HashMap map) {
        ky.f9968f.execute(new n0(25, this, str, map));
    }

    public j41 g() {
        String str;
        String str2 = null;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15172qd)).booleanValue() || TextUtils.isEmpty((String) this.f6034c)) {
            String str3 = (String) this.f6033b;
            if (str3 != null) {
                str2 = str3;
                str = null;
            } else {
                e("Missing session token and/or appId", "onLMDupdate");
                str = null;
            }
        } else {
            str = (String) this.f6034c;
        }
        return new j41(str2, str);
    }
}
