package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p40 implements ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u00 f11516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f11517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j40 f11518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b9.a f11519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11520e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11521f = false;
    public final m40 C = new m40();

    public p40(Executor executor, j40 j40Var, b9.a aVar) {
        this.f11517b = executor;
        this.f11518c = j40Var;
        this.f11519d = aVar;
    }

    public final void b() {
        try {
            JSONObject jSONObjectZzb = this.f11518c.zzb(this.C);
            if (this.f11516a != null) {
                this.f11517b.execute(new ka1(18, this, jSONObjectZzb));
            }
        } catch (JSONException e10) {
            z7.z.l("Failed to call video active view js", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        boolean z2 = this.f11521f ? false : diVar.j;
        m40 m40Var = this.C;
        m40Var.f10459a = z2;
        this.f11519d.getClass();
        m40Var.f10461c = SystemClock.elapsedRealtime();
        m40Var.f10463e = diVar;
        if (this.f11520e) {
            b();
        }
    }
}
