package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uf f16880b = new uf(new p3(5));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final uf f16881c = new uf(new p3(9));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final uf f16882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final uf f16883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final uf f16884f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wf f16885a;

    static {
        new uf(new p3(10));
        new uf(new p3(8));
        f16882d = new uf(new u6(22));
        f16883e = new uf(new p3(6));
        f16884f = new uf(new p3(7));
    }

    public uf(xf xfVar) {
        if (q5.a()) {
            this.f16885a = new wf(xfVar, 2);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f16885a = new wf(xfVar, 1);
        } else {
            this.f16885a = new wf(xfVar, 0);
        }
    }
}
