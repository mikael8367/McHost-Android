package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bb0 implements ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ db0 f6533b;

    public bb0(db0 db0Var, String str) {
        this.f6532a = str;
        this.f6533b = db0Var;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.C2)).booleanValue()) {
            if (diVar.j) {
                db0 db0Var = this.f6533b;
                if (db0Var.f7245w != null) {
                    db0Var.H.put(this.f6532a, Boolean.TRUE);
                    ?? r7 = db0Var.f7245w;
                    if (r7 == 0) {
                        return;
                    }
                    db0Var.s(r7.E0(), r7.zzh(), r7.zzi(), true);
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (diVar.j) {
                    db0 db0Var2 = this.f6533b;
                    if (db0Var2.f7245w != null) {
                        db0Var2.H.put(this.f6532a, Boolean.TRUE);
                        ?? r10 = db0Var2.f7245w;
                        if (r10 == 0) {
                        } else {
                            db0Var2.s(r10.E0(), db0Var2.f7245w.zzh(), db0Var2.f7245w.zzi(), true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
