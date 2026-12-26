package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f7 f9298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3 f9299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r2 f9300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h7 f9301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9306i;
    public zu j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9309m;

    public j7() {
        f7 f7Var = new f7();
        f7Var.f7904d = new g7();
        f7Var.f7905e = new bn0(new byte[65025], 0);
        f7Var.f7902b = -1;
        this.f9298a = f7Var;
        this.j = new zu();
    }

    public void a(boolean z2) {
        int i4;
        if (z2) {
            this.j = new zu();
            this.f9303f = 0L;
            i4 = 0;
        } else {
            i4 = 1;
        }
        this.f9305h = i4;
        this.f9302e = -1L;
        this.f9304g = 0L;
    }

    public abstract long b(bn0 bn0Var);

    public abstract boolean c(bn0 bn0Var, long j, zu zuVar);

    public void d(long j) {
        this.f9304g = j;
    }
}
