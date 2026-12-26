package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class sp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final np f12872a = new np(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final np f12873b = new np(13);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final np f12874c = new np(14);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final np f12875d = new np(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final np f12876e = new np(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final np f12877f = new np(17);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final oz f12878g = new oz();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final np f12879h = new np(25);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final mp f12880i = new mp();
    public static final qp j = new qp();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final np f12881k = new np(18);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final np f12882l = new np(19);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final np f12883m = new np(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final np f12884n = new np(1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final np f12885o = new np(2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final np f12886p = new np(3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final np f12887q = new np(4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final np f12888r = new np(5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final np f12889s = new np(6);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final np f12890t = new np(7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final np f12891u = new np(8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final np f12892v = new np(9);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final np f12893w = new np(10);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final np f12894x = new np(11);

    public static ListenableFuture a(u00 u00Var, String str) {
        String strD;
        String strReplace;
        Uri uriB = Uri.parse(str);
        try {
            qf qfVarH0 = u00Var.H0();
            tq0 tq0VarN = u00Var.N();
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Qd)).booleanValue() || tq0VarN == null) {
                if (qfVarH0 != null && qfVarH0.a(uriB)) {
                    uriB = qfVarH0.b(uriB, u00Var.getContext(), u00Var.B(), u00Var.zzj());
                }
            } else if (qfVarH0 != null && qfVarH0.a(uriB)) {
                uriB = tq0VarN.a(uriB, u00Var.getContext(), u00Var.B(), u00Var.zzj());
            }
        } catch (rf unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i4 = z7.z.f37050b;
            a8.m.f(strConcat);
        }
        HashMap map = new HashMap();
        if (u00Var.q() != null) {
            map = u00Var.q().f8771w0;
        }
        Context context = u00Var.getContext();
        kx kxVar = u7.k.C.f33330y;
        if (kxVar.a(context) && (strD = kxVar.d(context)) != null) {
            ul ulVar = yl.f14908b1;
            wl wlVar = v7.r.f34166e.f34169c;
            String str2 = (String) wlVar.a(ulVar);
            String string = uriB.toString();
            if (((Boolean) wlVar.a(yl.f14890a1)).booleanValue() && string.contains(str2)) {
                kxVar.h(context, kx.f((Map) map.get("_ac")), "_ac", strD);
                strReplace = iz.A(context, string).replace(str2, strD);
            } else if (!TextUtils.isEmpty(uriB.getQueryParameter("fbs_aeid")) || ((Boolean) wlVar.a(yl.Z0)).booleanValue()) {
                strReplace = string;
            } else {
                String string2 = iz.y(iz.A(context, string), "fbs_aeid", strD).toString();
                kxVar.h(context, kx.f((Map) map.get("_ac")), "_ac", strD);
                strReplace = string2;
            }
        } else {
            strReplace = uriB.toString();
        }
        long jLongValue = ((Long) bn.f6608e.o()).longValue();
        if (jLongValue <= 0 || jLongValue > 263305000) {
            return r41.f(strReplace);
        }
        ga1 ga1VarS = ga1.s(u00Var.h0());
        k6 k6Var = k6.f9696b;
        jy jyVar = ky.f9970h;
        return r41.N(r41.V(r41.N(ga1VarS, Throwable.class, k6Var, jyVar), new pp(strReplace, 0), jyVar), Throwable.class, new pp(strReplace, 1), jyVar);
    }

    public static void b(Map map, v90 v90Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15285xc)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION) && v90Var != null) {
            v90Var.w();
        }
    }
}
