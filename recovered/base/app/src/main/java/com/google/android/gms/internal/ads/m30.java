package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m30 implements k30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z7.b0 f10455b;

    public /* synthetic */ m30(z7.b0 b0Var, int i4) {
        this.f10454a = i4;
        this.f10455b = b0Var;
    }

    @Override // com.google.android.gms.internal.ads.k30
    public final void a(HashMap map) {
        int iIntValue;
        int iIntValue2;
        switch (this.f10454a) {
            case 0:
                boolean z2 = Boolean.parseBoolean((String) map.get("content_url_opted_out"));
                z7.b0 b0Var = this.f10455b;
                b0Var.i();
                synchronized (b0Var.f36945a) {
                    try {
                        if (b0Var.f36964u == z2) {
                            return;
                        }
                        b0Var.f36964u = z2;
                        SharedPreferences.Editor editor = b0Var.f36951g;
                        if (editor != null) {
                            editor.putBoolean("content_url_opted_out", z2);
                            b0Var.f36951g.apply();
                        }
                        b0Var.j();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 1:
                boolean z8 = Boolean.parseBoolean((String) map.get("content_vertical_opted_out"));
                z7.b0 b0Var2 = this.f10455b;
                b0Var2.i();
                synchronized (b0Var2.f36945a) {
                    try {
                        if (b0Var2.f36965v == z8) {
                            return;
                        }
                        b0Var2.f36965v = z8;
                        SharedPreferences.Editor editor2 = b0Var2.f36951g;
                        if (editor2 != null) {
                            editor2.putBoolean("content_vertical_opted_out", z8);
                            b0Var2.f36951g.apply();
                        }
                        b0Var2.j();
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 2:
                String str = (String) map.get("default_queue_capacity");
                if (str == null || (iIntValue = Float.valueOf(str).intValue()) <= 0) {
                    return;
                }
                z7.b0 b0Var3 = this.f10455b;
                b0Var3.i();
                synchronized (b0Var3.f36945a) {
                    try {
                        if (b0Var3.G == iIntValue) {
                            return;
                        }
                        b0Var3.G = iIntValue;
                        SharedPreferences.Editor editor3 = b0Var3.f36951g;
                        if (editor3 != null) {
                            editor3.putInt("default_queue_capacity", iIntValue);
                            b0Var3.f36951g.apply();
                        }
                        b0Var3.j();
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            default:
                String str2 = (String) map.get("total_inflight_ad_limit");
                if (str2 == null || (iIntValue2 = Float.valueOf(str2).intValue()) <= 0) {
                    return;
                }
                z7.b0 b0Var4 = this.f10455b;
                b0Var4.i();
                synchronized (b0Var4.f36945a) {
                    try {
                        if (b0Var4.F == iIntValue2) {
                            return;
                        }
                        b0Var4.F = iIntValue2;
                        SharedPreferences.Editor editor4 = b0Var4.f36951g;
                        if (editor4 != null) {
                            editor4.putInt("total_inflight_ad_limit", iIntValue2);
                            b0Var4.f36951g.apply();
                        }
                        b0Var4.j();
                        return;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
        }
    }
}
