package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q50 implements kk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nq0 f11926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hq0 f11927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w70 f11928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a80 f11929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final op0 f11930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h70 f11931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t80 f11932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c80 f11933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q90 f11934i;
    public final u60 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final df0 f11935k;

    public q50(ib ibVar) {
        this.f11926a = (nq0) ibVar.f8972a;
        this.f11927b = (hq0) ibVar.f8973b;
        this.f11928c = (w70) ibVar.f8974c;
        this.f11929d = (a80) ibVar.f8975d;
        this.f11930e = (op0) ibVar.f8976e;
        this.f11931f = (h70) ibVar.f8977f;
        this.f11932g = (t80) ibVar.f8978g;
        this.f11933h = (c80) ibVar.f8979h;
        this.f11934i = (q90) ibVar.f8980i;
        this.j = (u60) ibVar.j;
        this.f11935k = (df0) ibVar.f8981k;
    }

    public void a() {
        this.f11929d.zzg();
        this.f11933h.z(this);
    }

    public final void b() {
        df0 df0Var;
        r71 r71Var = this.f11927b.C0;
        if (r71Var == null || r71Var.isEmpty() || (df0Var = this.f11935k) == null) {
            return;
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Y8)).booleanValue() || r71Var.isEmpty()) {
            return;
        }
        s61 s61VarListIterator = r71Var.listIterator(0);
        while (s61VarListIterator.hasNext()) {
            ff0 ff0Var = (ff0) s61VarListIterator.next();
            for (int i4 : ff0Var.f7998b) {
                if (i4 == 1) {
                    long j = ff0Var.f7997a;
                    u7.k.C.f33316k.getClass();
                    df0Var.a(1, j, System.currentTimeMillis());
                    break;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.kk0
    public final void zzm() {
        this.f11934i.zzi();
    }
}
