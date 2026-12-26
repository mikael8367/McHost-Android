package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class td0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g70 f13210b;

    public /* synthetic */ td0(g70 g70Var, int i4) {
        this.f13209a = i4;
        this.f13210b = g70Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        String strValueOf;
        v7.o0 o0Var;
        switch (this.f13209a) {
            case 0:
                return this.f13210b.a().f12501p.f12355b == 3 ? qj.REWARDED_INTERSTITIAL : qj.REWARD_BASED_VIDEO_AD;
            case 1:
                return this.f13210b.a().f12501p.f12355b == 3 ? "rewarded_interstitial" : "rewarded";
            case 2:
                v7.b3 b3Var = this.f13210b.a().f12490d;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15298y8)).booleanValue()) {
                    String str = b3Var.T;
                    if (TextUtils.isEmpty(str)) {
                        o0Var = b3Var.O;
                        if (o0Var != null) {
                            strValueOf = new JSONObject(o0Var.f34153a).getString("request_id");
                            if (TextUtils.isEmpty(strValueOf)) {
                                strValueOf = String.valueOf(v7.p.f34156g.f34161e.nextInt() & Integer.MAX_VALUE);
                            }
                        } else {
                            strValueOf = String.valueOf(v7.p.f34156g.f34161e.nextInt() & Integer.MAX_VALUE);
                        }
                    } else {
                        try {
                            strValueOf = new JSONObject(str).getString("request_id");
                            if (TextUtils.isEmpty(strValueOf)) {
                                o0Var = b3Var.O;
                                if (o0Var != null) {
                                    try {
                                        strValueOf = new JSONObject(o0Var.f34153a).getString("request_id");
                                        if (TextUtils.isEmpty(strValueOf)) {
                                            strValueOf = String.valueOf(v7.p.f34156g.f34161e.nextInt() & Integer.MAX_VALUE);
                                        }
                                    } catch (JSONException unused) {
                                    }
                                } else {
                                    strValueOf = String.valueOf(v7.p.f34156g.f34161e.nextInt() & Integer.MAX_VALUE);
                                }
                            }
                        } catch (JSONException unused2) {
                        }
                    }
                } else {
                    strValueOf = String.valueOf(v7.p.f34156g.f34161e.nextInt() & Integer.MAX_VALUE);
                }
                nn1.c(strValueOf);
                return strValueOf;
            case 3:
                return new am0(this.f13210b.a(), 2);
            default:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new hm0(jyVar, this.f13210b.a(), 1);
        }
    }
}
