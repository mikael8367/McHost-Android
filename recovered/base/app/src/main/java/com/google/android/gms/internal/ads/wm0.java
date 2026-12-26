package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f14255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z7.b0 f14258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j60 f14260g;

    public wm0(Context context, Bundle bundle, String str, String str2, z7.b0 b0Var, String str3, j60 j60Var) {
        this.f14254a = context;
        this.f14255b = bundle;
        this.f14256c = str;
        this.f14257d = str2;
        this.f14258e = b0Var;
        this.f14259f = str3;
        this.f14260g = j60Var;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBundle("quality_signals", this.f14255b);
        bundle.putString("seq_num", this.f14256c);
        z7.b0 b0Var = this.f14258e;
        if (!b0Var.t()) {
            bundle.putString("session_id", this.f14257d);
        }
        bundle.putBoolean("client_purpose_one", !b0Var.t());
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.S6)).booleanValue()) {
            try {
                z7.d0 d0Var = u7.k.C.f33309c;
                bundle.putString("_app_id", z7.d0.M(this.f14254a));
            } catch (RemoteException | RuntimeException e10) {
                u7.k.C.f33314h.d("AppStatsSignal_AppId", e10);
            }
        }
        String str = this.f14259f;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            j60 j60Var = this.f14260g;
            Long l10 = (Long) j60Var.f9291d.get(str);
            bundle2.putLong("dload", l10 == null ? -1L : l10.longValue());
            Integer num = (Integer) j60Var.f9289b.get(str);
            bundle2.putInt("pcc", num == null ? 0 : num.intValue());
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15301yb)).booleanValue()) {
            u7.k kVar = u7.k.C;
            if (kVar.f33314h.f7774l.get() > 0) {
                bundle.putInt("nrwv", kVar.f33314h.f7774l.get());
            }
        }
    }
}
