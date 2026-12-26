package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mr implements ny, oy, vr, wr, ev, s2, ja1, f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ mr f10679b = new mr(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ mr f10680c = new mr(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ mr f10681d = new mr(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ mr f10682e = new mr(21);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ mr f10683f = new mr(25);
    public static final /* synthetic */ mr C = new mr(26);
    public static final /* synthetic */ mr D = new mr(27);
    public static final /* synthetic */ mr E = new mr(28);
    public static final /* synthetic */ mr F = new mr(29);

    public /* synthetic */ mr(int i4) {
        this.f10684a = i4;
    }

    public static final u00 e(final Context context, final y0 y0Var, final String str, final boolean z2, final boolean z8, final qf qfVar, final nm nmVar, final a8.a aVar, final vf vfVar, final u0.m mVar, final pj pjVar, final hq0 hq0Var, final jq0 jq0Var, final oi0 oi0Var, final tq0 tq0Var, final se0 se0Var) throws d10 {
        yl.a(context);
        try {
            j51 j51Var = new j51() { // from class: com.google.android.gms.internal.ads.a10
                @Override // com.google.android.gms.internal.ads.j51
                /* JADX INFO: renamed from: zza */
                public final Object mo48zza() {
                    y0 y0Var2 = y0Var;
                    String str2 = str;
                    boolean z10 = z2;
                    boolean z11 = z8;
                    oi0 oi0Var2 = oi0Var;
                    se0 se0Var2 = se0Var;
                    u7.g gVar = vfVar;
                    u0.m mVar2 = mVar;
                    pj pjVar2 = pjVar;
                    hq0 hq0Var2 = hq0Var;
                    jq0 jq0Var2 = jq0Var;
                    tq0 tq0Var2 = tq0Var;
                    qf qfVar2 = qfVar;
                    nm nmVar2 = nmVar;
                    a8.a aVar2 = aVar;
                    Context context2 = context;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i4 = k10.f9610z0;
                        u10 u10Var = new u10(context2);
                        u10Var.setBaseContext(context2);
                        f10 f10Var = new f10(new k10(u10Var, y0Var2, str2, z10, qfVar2, nmVar2, aVar2, gVar, mVar2, pjVar2, hq0Var2, jq0Var2, tq0Var2), se0Var2);
                        u7.k.C.f33312f.getClass();
                        f10Var.setWebViewClient(new o10(f10Var, pjVar2, z11, oi0Var2));
                        f10Var.setWebChromeClient(new t00(f10Var));
                        return f10Var;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return (u00) j51Var.mo48zza();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            throw new d10("Webview initialization failed.", th2);
        }
    }

    public static final void f(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i4));
            }
            Collections.unmodifiableList(arrayList);
        }
    }

    @Override // com.google.android.gms.internal.ads.vr
    public /* synthetic */ Object a(JSONObject jSONObject) {
        switch (this.f10684a) {
            case 3:
                return jSONObject;
            default:
                return new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        }
    }

    @Override // com.google.android.gms.internal.ads.ny
    public void zza() {
        int i4 = this.f10684a;
    }

    @Override // com.google.android.gms.internal.ads.wr
    public /* bridge */ /* synthetic */ JSONObject zzb(Object obj) {
        return (JSONObject) obj;
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f10684a) {
            case 1:
                z7.z.k("Ending javascript session.");
                tr trVar = (tr) ((rr) obj);
                HashSet<AbstractMap.SimpleEntry> hashSet = trVar.f13303b;
                for (AbstractMap.SimpleEntry simpleEntry : hashSet) {
                    z7.z.k("Unregistering eventhandler: ".concat(String.valueOf(((tp) simpleEntry.getValue()).toString())));
                    trVar.f13302a.f((String) simpleEntry.getKey(), (tp) simpleEntry.getValue());
                }
                hashSet.clear();
                break;
            case 2:
                ky.f9968f.execute(new jr((fr) obj, 2));
                break;
            case 25:
                ((v7.a) obj).u();
                break;
            case 26:
                ((o70) obj).zze();
                break;
            case 27:
                ((r70) obj).e(s80.M(11, null, null));
                break;
            case 28:
                ((t70) obj).x();
                break;
            default:
                ((k70) obj).i();
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb, reason: collision with other method in class */
    public /* synthetic */ void mo41zzb(Object obj) {
        ((q50) obj).zzm();
    }

    @Override // com.google.android.gms.internal.ads.s2
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public p2[] mo40zza() {
        switch (this.f10684a) {
            case 20:
                AtomicInteger atomicInteger = k00.Q;
                return new p2[]{new s6(), new s5()};
            default:
                AtomicInteger atomicInteger2 = k00.Q;
                return new p2[]{new s6(), new s5(), new o6(p7.f11546n, 32, r71.f12346e)};
        }
    }

    private final /* synthetic */ void h() {
    }

    private final void i() {
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.ev
    public void b(String str, Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.ev
    public void c(Throwable th2, String str, float f10) {
    }
}
