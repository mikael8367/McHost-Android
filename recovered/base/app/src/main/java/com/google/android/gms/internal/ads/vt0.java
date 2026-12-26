package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk0 f13979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f13983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oq0 f13984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final pq0 f13985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b9.a f13986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qf f13987i;

    public vt0(jk0 jk0Var, a8.a aVar, String str, String str2, Context context, oq0 oq0Var, pq0 pq0Var, b9.a aVar2, qf qfVar) {
        this.f13979a = jk0Var;
        this.f13980b = aVar.f274a;
        this.f13981c = str;
        this.f13982d = str2;
        this.f13983e = context;
        this.f13984f = oq0Var;
        this.f13985g = pq0Var;
        this.f13986h = aVar2;
        this.f13987i = qfVar;
    }

    public static String b(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167  */
    /* JADX WARN: Code duplicated, block: B:61:0x0178  */
    /* JADX WARN: Code duplicated, block: B:63:0x0182  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    public final ArrayList a(nq0 nq0Var, hq0 hq0Var, boolean z2, String str, String str2, List list, u60 u60Var, y0 y0Var) {
        String str3;
        long j;
        Uri.Builder builderBuildUpon;
        String str4 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strB = b(b(b((String) it.next(), "@gw_adlocid@", ((rq0) nq0Var.f10970a.f8039b).f12493g), "@gw_adnetrefresh@", true != z2 ? "0" : str4), "@gw_sdkver@", this.f13980b);
            if (hq0Var != null) {
                String strB2 = b(b(b(strB, "@gw_qdata@", hq0Var.f8774y), "@gw_adnetid@", hq0Var.f8772x), "@gw_allocid@", hq0Var.f8770w);
                Context context = this.f13983e;
                strB = iz.i(strB2, context, hq0Var.W, hq0Var.f8771w0);
                ul ulVar = yl.Cf;
                v7.r rVar = v7.r.f34166e;
                str3 = str4;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && hq0Var.f8737e == 4) {
                    z7.d0 d0Var = u7.k.C.f33309c;
                    strB = b(strB, "@gw_aps@", true != z7.d0.g(context) ? "0" : str3);
                }
                if (((Boolean) rVar.f34169c.a(yl.Nf)).booleanValue() && y0Var != 0) {
                    int i4 = y0Var.f14685a;
                    String strB3 = b(strB, "@gw_is@", i4 >= 0 ? Integer.toString(i4) : "");
                    int i10 = y0Var.f14686b;
                    String strB4 = b(strB3, "@gw_fis@", i10 >= 0 ? Integer.toString(i10) : "");
                    int i11 = y0Var.f14687c;
                    strB = b(strB4, "@gw_sfis@", i11 >= 0 ? Integer.toString(i11) : "");
                }
            } else {
                str3 = str4;
            }
            jk0 jk0Var = this.f13979a;
            String strB5 = b(strB, "@gw_adnetstatus@", jk0Var.d());
            synchronized (jk0Var) {
                j = jk0Var.f9419h;
            }
            String strB6 = b(b(b(strB5, "@gw_ttr@", Long.toString(j, 10)), "@gw_seqnum@", this.f13981c), "@gw_sessid@", this.f13982d);
            ul ulVar2 = yl.Lf;
            v7.r rVar2 = v7.r.f34166e;
            if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                if (u60Var != 0) {
                    AtomicLong atomicLong = u60Var.f13495a;
                    if (atomicLong.get() > 0) {
                        strB6 = b(strB6, "@gw_placement_id@", Long.toString(atomicLong.get(), 10));
                    } else {
                        strB6 = b(strB6, "@gw_placement_id@", "");
                    }
                } else {
                    strB6 = b(strB6, "@gw_placement_id@", "");
                }
            }
            boolean z8 = false;
            if (((Boolean) rVar2.f34169c.a(yl.H4)).booleanValue() && !TextUtils.isEmpty(str)) {
                z8 = true;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean z10 = !zIsEmpty;
            if (z8) {
                if (this.f13987i.a(Uri.parse(strB6))) {
                    builderBuildUpon = Uri.parse(strB6).buildUpon();
                    if (z8) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z10) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strB6 = builderBuildUpon.build().toString();
                }
            } else if (!zIsEmpty) {
                z10 = true;
                if (this.f13987i.a(Uri.parse(strB6))) {
                    builderBuildUpon = Uri.parse(strB6).buildUpon();
                    if (z8) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z10) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strB6 = builderBuildUpon.build().toString();
                }
            }
            arrayList.add(strB6);
            str4 = str3;
        }
        return arrayList;
    }
}
