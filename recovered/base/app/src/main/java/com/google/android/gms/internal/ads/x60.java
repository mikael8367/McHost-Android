package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x60 implements b80, u70, t70 {
    public final se0 C;
    public final String D;
    public final t60 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ev f14462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ev f14463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hq0 f14464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u00 f14465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b9.a f14466f;

    public x60(Context context, hq0 hq0Var, u00 u00Var, nq0 nq0Var, b9.a aVar, se0 se0Var, t60 t60Var) {
        this.f14461a = context;
        this.f14464d = hq0Var;
        this.f14465e = u00Var;
        this.f14466f = aVar;
        this.C = se0Var;
        this.E = t60Var;
        this.D = ((jq0) nq0Var.f10971b.f8822c).f9467b;
    }

    public final void a(long j, Bundle bundle, String str, String str2) {
        String string = bundle != null ? new a8.f().l(bundle, new JSONObject()).toString() : null;
        this.f14466f.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        String strEncodeToString = string != null ? Base64.encodeToString(string.getBytes(), 1) : null;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            bc0 bc0VarA = this.C.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str);
            bc0VarA.v("ppwpfl", String.valueOf(jElapsedRealtime));
            bc0VarA.v("ppwpfst", str2);
            String str3 = this.D;
            if (str3 != null) {
                bc0VarA.v("gqi", str3);
            }
            if (strEncodeToString != null) {
                bc0VarA.v("ppwpferr", strEncodeToString);
            }
            bc0VarA.y();
        }
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void b(Context context) {
        uu uuVar = this.f14464d.f8736d0;
        if (uuVar == null || !g()) {
            return;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Pe)).booleanValue()) {
            String str = uuVar.f13682e;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                t60 t60Var = this.E;
                Context context2 = this.f14461a;
                w7.c cVarA = t60Var.a(context2);
                if (cVarA != null) {
                    cVarA.endSession(new e9.b(context2), str);
                }
            } catch (Throwable th2) {
                f("invokeEndSession", th2);
            }
        }
    }

    public final void c(boolean z2, boolean z8) {
        u00 u00Var;
        Activity activityZzj;
        uu uuVar = this.f14464d.f8736d0;
        if (uuVar == null) {
            return;
        }
        if (z2) {
            String str = uuVar.f13682e;
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str);
                bundle.putString("referrer", uuVar.f13684g);
                bundle.putBundle("extra_query_params", uuVar.f13685h);
                if (z8 && (u00Var = this.f14465e) != null && (activityZzj = u00Var.zzj()) != null && activityZzj.getWindow() != null && activityZzj.getWindow().getDecorView() != null) {
                    bundle.putBinder("window_token", activityZzj.getWindow().getDecorView().getWindowToken());
                }
                d(bundle, "ppfla");
                return;
            }
        }
        d(null, "ppwla");
    }

    public final void d(Bundle bundle, String str) {
        try {
            this.f14466f.getClass();
            v60 v60Var = new v60(this, str, SystemClock.elapsedRealtime());
            ArrayList arrayList = new ArrayList();
            if (bundle != null) {
                arrayList.add(bundle);
            }
            t60 t60Var = this.E;
            Context context = this.f14461a;
            w7.c cVarA = t60Var.a(context);
            if (cVarA != null) {
                cVarA.prewarm(new e9.b(context), arrayList, v60Var);
            }
        } catch (Throwable th2) {
            f("invokeHsdpPrewarmOrPrefetch", th2);
        }
    }

    public final void f(String str, Throwable th2) {
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.Re)).booleanValue();
        Context context = this.f14461a;
        if (zBooleanValue) {
            if (this.f14463c == null) {
                this.f14463c = dv.e(context);
            }
            this.f14463c.b("HsdpServiceUnsampled.".concat(str), th2);
        } else {
            if (this.f14462b == null) {
                this.f14462b = dv.a(context);
            }
            this.f14462b.b("HsdpService.".concat(str), th2);
        }
    }

    public final boolean g() {
        uu uuVar;
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.Me)).booleanValue() && (uuVar = this.f14464d.f8736d0) != null && uuVar.f13681d;
    }

    public final boolean h(int i4) {
        uu uuVar = this.f14464d.f8736d0;
        return (uuVar == null || (i4 & uuVar.f13683f) == 0) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        uu uuVar = this.f14464d.f8736d0;
        if (uuVar == null || !uuVar.f13678a) {
            return;
        }
        if (g()) {
            if (h(4)) {
                c(h(8), ((Boolean) v7.r.f34166e.f34169c.a(yl.Se)).booleanValue());
                return;
            }
            return;
        }
        if (h(256)) {
            ArrayList arrayList = new ArrayList();
            if (h(512)) {
                String str = uuVar.f13679b;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                arrayList.add(str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        uu uuVar = this.f14464d.f8736d0;
        if (uuVar == null || !uuVar.f13678a) {
            return;
        }
        if (g()) {
            if (h(1)) {
                c(h(2), ((Boolean) v7.r.f34166e.f34169c.a(yl.Te)).booleanValue());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = uuVar.f13679b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void e(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void k(Context context) {
    }
}
