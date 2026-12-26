package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lr implements oy, ny {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pr f10308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ms0 f10309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ qr f10310c;

    public /* synthetic */ lr(qr qrVar, pr prVar, ms0 ms0Var) {
        this.f10308a = prVar;
        this.f10309b = ms0Var;
        this.f10310c = qrVar;
    }

    @Override // com.google.android.gms.internal.ads.ny
    public void zza() {
        rs0 rs0Var;
        z7.z.k("loadNewJavascriptEngine (failure): Trying to acquire lock");
        qr qrVar = this.f10310c;
        synchronized (qrVar.f12154a) {
            try {
                z7.z.k("loadNewJavascriptEngine (failure): Lock acquired");
                qrVar.f12160g = 1;
                z7.z.k("Failed loading new engine. Marking new engine destroyable.");
                this.f10308a.u();
                if (((Boolean) xm.f14594d.o()).booleanValue() && (rs0Var = qrVar.f12158e) != null) {
                    ms0 ms0Var = this.f10309b;
                    ms0Var.m("Failed loading new engine");
                    ms0Var.a(false);
                    rs0Var.b(ms0Var.zzm());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z7.z.k("loadNewJavascriptEngine (failure): Lock released");
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        rs0 rs0Var;
        z7.z.k("loadNewJavascriptEngine (success): Trying to acquire lock");
        qr qrVar = this.f10310c;
        synchronized (qrVar.f12154a) {
            try {
                z7.z.k("loadNewJavascriptEngine (success): Lock acquired");
                qrVar.f12160g = 0;
                pr prVar = qrVar.f12159f;
                if (prVar != null && this.f10308a != prVar) {
                    z7.z.k("New JS engine is loaded, marking previous one as destroyable.");
                    qrVar.f12159f.u();
                }
                qrVar.f12159f = this.f10308a;
                if (((Boolean) xm.f14594d.o()).booleanValue() && (rs0Var = qrVar.f12158e) != null) {
                    ms0 ms0Var = this.f10309b;
                    ms0Var.a(true);
                    rs0Var.b(ms0Var.zzm());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z7.z.k("loadNewJavascriptEngine (success): Lock released");
    }
}
