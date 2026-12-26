package kb;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f25798a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25799b = ub.c.a(MediationMetaData.KEY_NAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25800c = ub.c.a("importance");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25801d = ub.c.a("frames");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        a1 a1Var = (a1) ((h2) obj);
        eVar.e(f25799b, a1Var.f25539a);
        eVar.d(f25800c, a1Var.f25540b);
        eVar.e(f25801d, a1Var.f25541c);
    }
}
