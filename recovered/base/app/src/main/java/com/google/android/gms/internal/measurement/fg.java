package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fg extends gg {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final gg f17200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final gg f17201f;

    static {
        gg ggVarB = new fg(null, new q.u(0)).b();
        f17200e = ggVarB;
        fg fgVar = new fg(ggVarB, new q.u(0));
        boolean z2 = !fgVar.f17258c;
        Boolean bool = Boolean.TRUE;
        cf.th.p("Can't mutate after handing to trace", z2);
        cf.th.p("Key already present", !fgVar.c());
        fgVar.f17257b.put(gg.f17255d, bool);
        f17201f = fgVar.b();
    }
}
