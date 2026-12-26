package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jm extends p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f9428a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9429b = Arrays.asList(((String) v7.r.f34166e.f34169c.a(yl.Gb)).split(","));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lm f9430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p.a f9431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xe0 f9432e;

    public jm(lm lmVar, p.a aVar, xe0 xe0Var) {
        this.f9431d = aVar;
        this.f9430c = lmVar;
        this.f9432e = xe0Var;
    }

    @Override // p.a
    public final void a(Bundle bundle, String str) {
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.a(bundle, str);
        }
    }

    @Override // p.a
    public final Bundle b(Bundle bundle, String str) {
        p.a aVar = this.f9431d;
        if (aVar != null) {
            return aVar.b(bundle, str);
        }
        return null;
    }

    @Override // p.a
    public final void c(int i4, int i10, Bundle bundle) {
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.c(i4, i10, bundle);
        }
    }

    @Override // p.a
    public final void d(Bundle bundle) {
        this.f9428a.set(false);
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.d(bundle);
        }
    }

    @Override // p.a
    public final void e(int i4, Bundle bundle) {
        this.f9428a.set(false);
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.e(i4, bundle);
        }
        u7.k kVar = u7.k.C;
        kVar.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        lm lmVar = this.f9430c;
        lmVar.j = jCurrentTimeMillis;
        List list = this.f9429b;
        if (list == null || !list.contains(String.valueOf(i4))) {
            return;
        }
        kVar.f33316k.getClass();
        lmVar.f10259i = SystemClock.elapsedRealtime() + ((long) ((Integer) v7.r.f34166e.f34169c.a(yl.Db)).intValue());
        if (lmVar.f10255e == null) {
            lmVar.f10255e = new g(lmVar, 15);
        }
        lmVar.d();
        z7.e0.u(this.f9432e, "pact_action", new Pair("pe", "pact_reqpmc"));
    }

    @Override // p.a
    public final void f(Bundle bundle, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.f9428a.set(true);
                z7.e0.u(this.f9432e, "pact_action", new Pair("pe", "pact_con"));
                this.f9430c.a(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e10) {
            z7.z.l("Message is not in JSON format: ", e10);
        }
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.f(bundle, str);
        }
    }

    @Override // p.a
    public final void g(int i4, Uri uri, boolean z2, Bundle bundle) {
        p.a aVar = this.f9431d;
        if (aVar != null) {
            aVar.g(i4, uri, z2, bundle);
        }
    }
}
