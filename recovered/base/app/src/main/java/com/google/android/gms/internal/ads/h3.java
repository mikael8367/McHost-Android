package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.ay;
import com.google.android.gms.internal.ads.h3;
import com.google.android.gms.internal.ads.ms0;
import com.google.android.gms.internal.ads.na1;
import com.google.android.gms.internal.ads.rs0;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;
import z7.b0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h3 implements q2, r2, vr0, OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8520b;

    public /* synthetic */ h3(long j, Object obj) {
        this.f8519a = j;
        this.f8520b = obj;
    }

    public static final void n(se0 se0Var, String str, long j) {
        if (se0Var != null) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15320ze)).booleanValue()) {
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "lat_init");
                bc0VarA.v(str, Long.toString(j));
                bc0VarA.w();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void A(c3 c3Var) {
        ((r2) this.f8520b).A(new i3(this, c3Var, c3Var));
    }

    @Override // com.google.android.gms.internal.ads.r2
    public l3 b(int i4, int i10) {
        return ((r2) this.f8520b).b(i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public void c(int i4) {
        ((q2) this.f8520b).c(i4);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public void d(byte[] bArr, int i4, int i10) {
        ((q2) this.f8520b).d(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public void e(int i4) {
        ((q2) this.f8520b).e(i4);
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public int f(byte[] bArr, int i4, int i10) {
        return ((q2) this.f8520b).f(bArr, i4, i10);
    }

    public void g(Context context, a8.a aVar, boolean z2, ay ayVar, String str, String str2, Runnable runnable, final rs0 rs0Var, final se0 se0Var, final Long l10, boolean z8) {
        PackageInfo packageInfoC;
        u7.k kVar = u7.k.C;
        b9.a aVar2 = kVar.f33316k;
        b9.a aVar3 = kVar.f33316k;
        aVar2.getClass();
        if (SystemClock.elapsedRealtime() - this.f8519a < 5000) {
            int i4 = z7.z.f37050b;
            a8.m.f("Not retrying to fetch app settings");
            return;
        }
        aVar3.getClass();
        this.f8519a = SystemClock.elapsedRealtime();
        if (ayVar != null && !TextUtils.isEmpty(ayVar.f6375e)) {
            long j = ayVar.f6376f;
            aVar3.getClass();
            if (System.currentTimeMillis() - j <= ((Long) v7.r.f34166e.f34169c.a(yl.f15164q5)).longValue() && ayVar.f6378h) {
                return;
            }
        }
        if (context == null) {
            int i10 = z7.z.f37050b;
            a8.m.f("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i11 = z7.z.f37050b;
            a8.m.f("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.f8520b = applicationContext;
        final ms0 ms0VarC = ms0.c(context, 4);
        ms0VarC.zza();
        xr xrVarL = kVar.f33323r.l((Context) this.f8520b, aVar, rs0Var);
        mr mrVar = bp1.f6648c;
        zr zrVarA = xrVarL.a("google.afma.config.fetchAppSettings", mrVar, mrVar);
        int i12 = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("app_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z2);
            jSONObject.put("pn", context.getPackageName());
            ul ulVar = yl.f14888a;
            v7.r rVar = v7.r.f34166e;
            jSONObject.put("experiment_ids", TextUtils.join(",", rVar.f34167a.w()));
            jSONObject.put("js", aVar.f274a);
            if (((Boolean) rVar.f34169c.a(yl.f15037ib)).booleanValue()) {
                jSONObject.put("inspector_enabled", z8);
            }
            try {
                ApplicationInfo applicationInfo = ((Context) this.f8520b).getApplicationInfo();
                if (applicationInfo != null && (packageInfoC = d9.b.a(context).c(0, applicationInfo.packageName)) != null) {
                    jSONObject.put("version", packageInfoC.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                z7.z.k("Error fetching PackageInfo.");
            }
            ListenableFuture listenableFutureA = zrVarA.a(jSONObject);
            y91 y91Var = new y91() { // from class: u7.c
                @Override // com.google.android.gms.internal.ads.y91
                public final ListenableFuture zza(Object obj) throws JSONException {
                    Long l11 = l10;
                    se0 se0Var2 = se0Var;
                    ms0 ms0Var = ms0VarC;
                    rs0 rs0Var2 = rs0Var;
                    JSONObject jSONObject2 = (JSONObject) obj;
                    int i13 = 0;
                    boolean zOptBoolean = jSONObject2.optBoolean("isSuccessful", false);
                    if (zOptBoolean) {
                        String string = jSONObject2.getString("appSettingsJson");
                        k kVar2 = k.C;
                        b0 b0VarG = kVar2.f33314h.g();
                        b0VarG.i();
                        synchronized (b0VarG.f36945a) {
                            try {
                                kVar2.f33316k.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (string == null || string.equals(b0VarG.f36957n.f6375e)) {
                                    b0VarG.f36957n.f6376f = jCurrentTimeMillis;
                                } else {
                                    b0VarG.f36957n = new ay(string, jCurrentTimeMillis);
                                    SharedPreferences.Editor editor = b0VarG.f36951g;
                                    if (editor != null) {
                                        editor.putString("app_settings_json", string);
                                        b0VarG.f36951g.putLong("app_settings_last_update_ms", jCurrentTimeMillis);
                                        b0VarG.f36951g.apply();
                                    }
                                    b0VarG.j();
                                    ArrayList arrayList = b0VarG.f36947c;
                                    int size = arrayList.size();
                                    while (i13 < size) {
                                        Object obj2 = arrayList.get(i13);
                                        i13++;
                                        ((Runnable) obj2).run();
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (l11 != null) {
                            k.C.f33316k.getClass();
                            h3.n(se0Var2, "cld_s", SystemClock.elapsedRealtime() - l11.longValue());
                        }
                    }
                    String strOptString = jSONObject2.optString("errorReason", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        ms0Var.m(strOptString);
                    }
                    ms0Var.a(zOptBoolean);
                    rs0Var2.b(ms0Var.zzm());
                    return na1.f10830b;
                }
            };
            jy jyVar = ky.f9970h;
            q91 q91VarT = r41.T(listenableFutureA, y91Var, jyVar);
            if (runnable != null) {
                ((my) listenableFutureA).f10714a.a(runnable, jyVar);
            }
            if (l10 != null) {
                ((my) listenableFutureA).f10714a.a(new yo0(29, se0Var, l10), jyVar);
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.T8)).booleanValue()) {
                q91VarT.a(new ka1(i12, q91VarT, new mc1("ConfigLoader.maybeFetchNewAppSettings", 5)), jyVar);
            } else {
                s80.p(q91VarT, "ConfigLoader.maybeFetchNewAppSettings", jyVar);
            }
        } catch (Exception e10) {
            int i13 = z7.z.f37050b;
            a8.m.d("Error requesting application settings", e10);
            ms0VarC.b(e10);
            ms0VarC.a(false);
            rs0Var.b(ms0VarC.zzm());
        }
    }

    @Override // com.google.android.gms.internal.ads.q2
    public boolean h(int i4, boolean z2) {
        return ((q2) this.f8520b).h(i4, true);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public void i(byte[] bArr, int i4, int i10) {
        ((q2) this.f8520b).i(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public boolean j(byte[] bArr, int i4, int i10, boolean z2) {
        return ((q2) this.f8520b).j(bArr, 0, i10, z2);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public int k(byte[] bArr, int i4, int i10) {
        return ((q2) this.f8520b).k(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public boolean l(byte[] bArr, int i4, int i10, boolean z2) {
        return ((q2) this.f8520b).l(bArr, i4, i10, z2);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public /* synthetic */ void onFailure(Exception exc) {
        ze.f fVar = (ze.f) this.f8520b;
        ((AtomicLong) fVar.f37298d).set(this.f8519a);
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void z() {
        ((r2) this.f8520b).z();
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((z7.b0) ((ei0) this.f8520b).f12057b).t()) {
            return null;
        }
        long j = this.f8519a;
        wj wjVarP = xj.P();
        wjVarP.c();
        ((xj) wjVarP.f6964b).L(j);
        byte[] bArrB = ((xj) wjVarP.e()).b();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'total_requests'");
        yv0.G(sQLiteDatabase, j, bArrB);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public int zzd() {
        return ((q2) this.f8520b).zzd();
    }

    @Override // com.google.android.gms.internal.ads.q2
    public void zzl() {
        ((q2) this.f8520b).zzl();
    }

    @Override // com.google.android.gms.internal.ads.q2
    public long zzm() {
        return ((q2) this.f8520b).zzm() - this.f8519a;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public long zzn() {
        return ((q2) this.f8520b).zzn() - this.f8519a;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public long zzo() {
        return ((q2) this.f8520b).zzo() - this.f8519a;
    }

    public h3(q2 q2Var, long j) {
        this.f8520b = q2Var;
        iz.l(q2Var.zzn() >= j);
        this.f8519a = j;
    }

    public /* synthetic */ h3(Object obj, long j) {
        this.f8520b = obj;
        this.f8519a = j;
    }

    public h3(b9.a aVar) {
        w8.z.h(aVar);
        this.f8520b = aVar;
    }
}
