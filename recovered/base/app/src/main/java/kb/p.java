package kb;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f25770a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25771b = ub.c.a(HandleInvocationsFromAdViewer.KEY_AD_TYPE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25772c = ub.c.a("reason");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25773d = ub.c.a("frames");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f25774e = ub.c.a("causedBy");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f25775f = ub.c.a("overflowCount");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        y0 y0Var = (y0) ((e2) obj);
        eVar.e(f25771b, y0Var.f25892a);
        eVar.e(f25772c, y0Var.f25893b);
        eVar.e(f25773d, y0Var.f25894c);
        eVar.e(f25774e, y0Var.f25895d);
        eVar.d(f25775f, y0Var.f25896e);
    }
}
