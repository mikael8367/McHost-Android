package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bf0 implements q7.d, r80, v7.a, k70, t70, u70, b80, n70, fs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ze0 f6559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6560c;

    public bf0(ze0 ze0Var, q20 q20Var) {
        this.f6559b = ze0Var;
        this.f6558a = Collections.singletonList(q20Var);
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void b(Context context) {
        r(u70.class, "onDestroy", context);
    }

    @Override // q7.d
    public final void c(String str, String str2) {
        r(q7.d.class, "onAppEvent", str, str2);
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void e(Context context) {
        r(u70.class, "onPause", context);
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void f(cs0 cs0Var, String str) {
        r(ds0.class, "onTaskStarted", str);
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        u7.k.C.f33316k.getClass();
        this.f6560c = SystemClock.elapsedRealtime();
        r(r80.class, "onAdRequest", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
        r(k70.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
        r(k70.class, "onAdOpened", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final void k(Context context) {
        r(u70.class, "onResume", context);
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void l(String str) {
        r(ds0.class, "onTaskCreated", str);
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        r(n70.class, "onAdFailedToLoad", Integer.valueOf(z1Var.f34185a), z1Var.f34186b, z1Var.f34187c);
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void n(cs0 cs0Var, String str) {
        r(ds0.class, "onTaskSucceeded", str);
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void p(cs0 cs0Var, String str, Throwable th2) {
        r(ds0.class, "onTaskFailed", str, th2.getClass().getSimpleName());
    }

    public final void r(Class cls, String str, Object... objArr) {
        String simpleName = cls.getSimpleName();
        List list = this.f6558a;
        String strConcat = "Event-".concat(simpleName);
        ze0 ze0Var = this.f6559b;
        ze0Var.getClass();
        if (((Boolean) en.f7677a.o()).booleanValue()) {
            ze0Var.f15649a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(jCurrentTimeMillis);
                jsonWriter.name("source").value(strConcat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                int length = objArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    Object obj = objArr[i4];
                    jsonWriter.value(obj != null ? obj.toString() : null);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException e10) {
                int i10 = z7.z.f37050b;
                a8.m.d("unable to log", e10);
            }
            String strValueOf = String.valueOf(stringWriter.toString());
            int i11 = z7.z.f37050b;
            a8.m.e("AD-DBG ".concat(strValueOf));
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        r(k70.class, "onAdClosed", new Object[0]);
    }

    @Override // v7.a
    public final void u() {
        r(v7.a.class, "onAdClicked", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        r(t70.class, "onAdImpression", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
        r(k70.class, "onRewarded", vvVar, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
        r(k70.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
        r(k70.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        u7.k.C.f33316k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f6560c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime).length() + 21);
        sb2.append("Ad Request Latency : ");
        sb2.append(jElapsedRealtime);
        z7.z.k(sb2.toString());
        r(b80.class, "onAdLoaded", new Object[0]);
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
    }
}
