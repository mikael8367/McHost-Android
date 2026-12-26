package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h40 implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i40 f8531b;

    public /* synthetic */ h40(i40 i40Var, int i4) {
        this.f8530a = i4;
        this.f8531b = i40Var;
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        switch (this.f8530a) {
            case 0:
                i40 i40Var = this.f8531b;
                i40Var.getClass();
                if (map != null) {
                    String str = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str) && str.equals(i40Var.f8909a)) {
                        i40Var.f8911c.execute(new g40(this, 0));
                        break;
                    }
                }
                break;
            default:
                i40 i40Var2 = this.f8531b;
                i40Var2.getClass();
                if (map != null) {
                    String str2 = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str2) && str2.equals(i40Var2.f8909a)) {
                        i40Var2.f8911c.execute(new g40(this, 1));
                        break;
                    }
                }
                break;
        }
    }
}
