package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qe0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gy f12032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f12033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qf f12034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f12035e;

    public qe0(Context context, xe0 xe0Var, gy gyVar, rq0 rq0Var, String str, String str2, qf qfVar, g8.d dVar) {
        ActivityManager.MemoryInfo memoryInfoI;
        v7.b3 b3Var = rq0Var.f12490d;
        this.f12035e = new Bundle();
        xe0Var.getClass();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(xe0Var.f14548a);
        this.f12031a = concurrentHashMap;
        this.f12032b = gyVar;
        this.f12033c = rq0Var;
        this.f12034d = qfVar;
        concurrentHashMap.put("ad_format", str2.toUpperCase(Locale.ROOT));
        d();
        ul ulVar = yl.V2;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            b("rt_f", String.valueOf(runtime.freeMemory()));
            b("rt_m", String.valueOf(runtime.maxMemory()));
            b("rt_t", String.valueOf(runtime.totalMemory()));
            b("wv_c", String.valueOf(u7.k.C.f33314h.f7773k.get()));
            if (((Boolean) wlVar2.a(yl.f14964e3)).booleanValue() && (memoryInfoI = a8.f.i(context)) != null) {
                b("mem_avl", String.valueOf(memoryInfoI.availMem));
                b("mem_tt", String.valueOf(memoryInfoI.totalMem));
                b("low_m", true != memoryInfoI.lowMemory ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
        }
        if (((Boolean) wlVar2.a(yl.f15079l3)).booleanValue()) {
            b("ad_unit_id", rq0Var.f12493g);
        }
        if (((Boolean) wlVar2.a(yl.f14982f3)).booleanValue()) {
            b("mem_tier", ((g8.a) dVar.f22128c.get()).name());
        }
        if (((Boolean) wlVar2.a(yl.g3)).booleanValue()) {
            b("proc_tier", ((g8.c) dVar.f22130e.get()).name());
        }
        if (((Boolean) wlVar2.a(yl.f15002g8)).booleanValue()) {
            int iV = z7.e0.v(rq0Var) - 1;
            if (iV == 0) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("scar", "false");
                return;
            }
            if (iV == 1) {
                concurrentHashMap.put("request_id", str);
                concurrentHashMap.put("se", "query_g");
            } else if (iV == 2) {
                concurrentHashMap.put("se", "r_adinfo");
            } else if (iV != 3) {
                concurrentHashMap.put("se", "r_both");
            } else {
                concurrentHashMap.put("se", "r_adstring");
            }
            concurrentHashMap.put("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            b("ragent", b3Var.L);
            b("rtype", z7.e0.r(z7.e0.s(b3Var)));
        }
    }

    public final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("cnt")) {
            b("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            b("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }

    public final void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f12031a.put(str, str2);
    }

    public final synchronized void c(long j, String str) {
        this.f12035e.putLong(str, j);
    }

    public final void d() {
        String str;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15052jb)).booleanValue()) {
            of ofVar = this.f12034d.f12042b;
            boolean z2 = ofVar instanceof u7.e;
            ConcurrentHashMap concurrentHashMap = this.f12031a;
            if (z2) {
                int i4 = ((u7.e) ofVar).K;
                int i10 = i4 - 1;
                if (i4 == 0) {
                    throw null;
                }
                concurrentHashMap.put("asv", i10 != 0 ? CommonGetHeaderBiddingToken.HB_TOKEN_VERSION : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                return;
            }
            if (!(ofVar instanceof z10)) {
                concurrentHashMap.put("asv", "NA");
                return;
            }
            i01 i01Var = (i01) ((zy0) ((z10) ofVar).f15512b.f7314b).f15854b.f10412f.get();
            int iZzg = (i01Var == null ? 1 : i01Var.zzg()) - 1;
            if (iZzg == 1) {
                str = "1.0";
            } else if (iZzg != 2) {
                str = iZzg != 3 ? "uns" : "3.0";
            } else {
                str = "2.0";
            }
            concurrentHashMap.put("asv", str);
        }
    }
}
