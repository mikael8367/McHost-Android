package kb;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f25736a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25737b = ub.c.a("baseAddress");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25738c = ub.c.a("size");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25739d = ub.c.a(MediationMetaData.KEY_NAME);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f25740e = ub.c.a("uuid");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        x0 x0Var = (x0) ((d2) obj);
        eVar.c(f25737b, x0Var.f25885a);
        eVar.c(f25738c, x0Var.f25886b);
        eVar.e(f25739d, x0Var.f25887c);
        String str = x0Var.f25888d;
        eVar.e(f25740e, str != null ? str.getBytes(u2.f25857a) : null);
    }
}
