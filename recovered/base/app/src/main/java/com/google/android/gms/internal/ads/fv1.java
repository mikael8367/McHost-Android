package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface fv1 {
    w a(qw1 qw1Var);

    boolean b(ev1 ev1Var);

    void c(ev1 ev1Var, s[] sVarArr);

    void d(qw1 qw1Var);

    void e(qw1 qw1Var);

    boolean f(ev1 ev1Var);

    void g(qw1 qw1Var);

    long zzf();

    default boolean zzj() {
        yv0.A("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }
}
