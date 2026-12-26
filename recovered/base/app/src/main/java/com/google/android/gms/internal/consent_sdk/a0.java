package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f15883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f15884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f15885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f15887f = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f15888g = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f15889h = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f15890i = new AtomicReference(new ArrayDeque());
    public final AtomicReference j = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference f15891k = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicReference f15892l = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f15882a = new AtomicReference(null);

    public a0(Application application, Executor executor, z zVar, boolean z2) {
        this.f15886e = z2;
        this.f15883b = application;
        this.f15884c = zVar;
        this.f15885d = executor;
    }

    public final void a(Queue queue, int i4, int i10, String str) {
        Bundle bundle;
        Long l10 = (Long) queue.poll();
        if (l10 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
            if (str != null) {
                i4 = i10;
            }
            AtomicReference atomicReference = this.f15891k;
            Queue queue2 = (Queue) atomicReference.get();
            z zVar = this.f15884c;
            Application application = zVar.f16155a;
            r2 r2VarM = s2.m();
            w1 w1VarM = e2.m();
            z1 z1VarM = a2.m();
            z1VarM.d();
            a2.p((a2) z1VarM.f16059b, i4);
            if (str != null) {
                z1VarM.d();
                a2.n((a2) z1VarM.f16059b, str);
            }
            if (jCurrentTimeMillis > 0) {
                z1VarM.d();
                a2.o((a2) z1VarM.f16059b, jCurrentTimeMillis);
            }
            a2 a2Var = (a2) z1VarM.b();
            w1VarM.d();
            e2.r((e2) w1VarM.f16059b, a2Var);
            String str2 = zVar.f16159e;
            PackageInfo packageInfo = null;
            if (str2 == null) {
                try {
                    bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle = null;
                }
                if (bundle != null) {
                    zVar.f16159e = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
                }
                if (TextUtils.isEmpty(zVar.f16159e)) {
                    Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
                }
                str2 = zVar.f16159e;
            }
            if (str2 != null) {
                w1VarM.d();
                e2.o((e2) w1VarM.f16059b, str2);
            }
            d2 d2Var = zVar.f16156b;
            if (d2Var == null) {
                b2 b2VarM = d2.m();
                b2VarM.d();
                d2.n((d2) b2VarM.f16059b);
                d2Var = (d2) b2VarM.b();
                zVar.f16156b = d2Var;
            }
            w1VarM.d();
            e2.s((e2) w1VarM.f16059b, d2Var);
            y1 y1Var = zVar.f16158d;
            if (y1Var == null) {
                x1 x1VarM = y1.m();
                int i11 = Build.VERSION.SDK_INT;
                x1VarM.d();
                y1.n((y1) x1VarM.f16059b, i11);
                String str3 = Build.MODEL;
                x1VarM.d();
                y1.o((y1) x1VarM.f16059b);
                x1VarM.d();
                y1.q((y1) x1VarM.f16059b);
                String str4 = Build.VERSION.RELEASE;
                x1VarM.d();
                y1.p((y1) x1VarM.f16059b);
                y1Var = (y1) x1VarM.b();
                zVar.f16158d = y1Var;
            }
            w1VarM.d();
            e2.q((e2) w1VarM.f16059b, y1Var);
            v1 v1Var = zVar.f16157c;
            if (v1Var == null) {
                String packageName = application.getPackageName();
                try {
                    packageInfo = application.getPackageManager().getPackageInfo(packageName, 0);
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo != null) {
                    u1 u1VarM = v1.m();
                    String string = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
                    u1VarM.d();
                    v1.o((v1) u1VarM.f16059b, string);
                    u1VarM.d();
                    v1.n((v1) u1VarM.f16059b, packageName);
                    zVar.f16157c = (v1) u1VarM.b();
                }
                v1Var = zVar.f16157c;
            }
            if (v1Var != null) {
                w1VarM.d();
                e2.p((e2) w1VarM.f16059b, v1Var);
            }
            String string2 = PreferenceManager.getDefaultSharedPreferences(application).getString("UMP_eids", "");
            if (string2 != null && !string2.isEmpty()) {
                i0 i0Var = new i0(string2);
                while (i0Var.hasNext()) {
                    String str5 = (String) i0Var.next();
                    w1VarM.d();
                    e2.n((e2) w1VarM.f16059b, str5);
                }
            }
            e2 e2Var = (e2) w1VarM.b();
            r2VarM.d();
            s2.n((s2) r2VarM.f16059b, e2Var);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            r2VarM.d();
            s2.o((s2) r2VarM.f16059b, jCurrentTimeMillis2);
            queue2.add((s2) r2VarM.b());
            if (this.f15886e) {
                ((ArrayDeque) this.f15892l.get()).addAll((Collection) atomicReference.get());
            }
            this.f15885d.execute(new j(this, 2));
        }
    }
}
