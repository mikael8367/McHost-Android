package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f16160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f16161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f16162c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f16165f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16163d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f16164e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16166g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16167h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public zb.d f16168i = new zb.d(24);

    public z2(h hVar, d dVar, q qVar, a0 a0Var) {
        this.f16160a = hVar;
        this.f16161b = dVar;
        this.f16162c = qVar;
        this.f16165f = a0Var;
    }

    public final boolean a() {
        h hVar = this.f16160a;
        if (!hVar.f15955b.getBoolean("is_pub_misconfigured", false)) {
            int i4 = !d() ? 0 : hVar.f15955b.getInt("consent_status", 0);
            if (i4 != 1 && i4 != 3) {
                return false;
            }
        }
        return true;
    }

    public final int b() {
        if (!d()) {
            return 1;
        }
        String string = this.f16160a.f15955b.getString("privacy_options_requirement_status", "UNKNOWN");
        if (string == null) {
            throw new NullPointerException("Name is null");
        }
        if (string.equals("UNKNOWN")) {
            return 1;
        }
        if (string.equals("NOT_REQUIRED")) {
            return 2;
        }
        if (string.equals("REQUIRED")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.google.android.ump.ConsentInformation.PrivacyOptionsRequirementStatus.".concat(string));
    }

    public final void c(Activity activity, zb.d dVar, ja.b bVar, ja.a aVar) {
        synchronized (this.f16163d) {
            this.f16166g = true;
        }
        this.f16168i = dVar;
        ((Queue) this.f16165f.f15887f.get()).add(Long.valueOf(System.currentTimeMillis()));
        d dVar2 = this.f16161b;
        dVar2.getClass();
        ((Executor) dVar2.f15909c).execute(new e7(dVar2, activity, dVar, bVar, aVar, 0));
    }

    public final boolean d() {
        boolean z2;
        synchronized (this.f16163d) {
            z2 = this.f16166g;
        }
        return z2;
    }
}
