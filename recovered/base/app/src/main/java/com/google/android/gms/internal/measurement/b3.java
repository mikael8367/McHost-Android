package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zc f17063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f17064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m6 f17065c;

    static {
        a3 a3Var = a3.f17034b;
        int i4 = la.i.f26569c;
        dd ddVar = new dd(a3Var, true, la.y.F);
        v8.j jVar = new v8.j();
        jVar.f34218b = ddVar;
        f17065c = new m6(jVar, 12);
        f17063a = new zc("__phenotype_server_token", jVar, "");
        f17064b = null;
    }

    public static String a() {
        return (String) f17063a.get();
    }
}
