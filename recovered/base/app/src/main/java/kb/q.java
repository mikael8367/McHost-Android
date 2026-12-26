package kb;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f25779a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25780b = ub.c.a(MediationMetaData.KEY_NAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25781c = ub.c.a("code");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25782d = ub.c.a("address");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        z0 z0Var = (z0) ((f2) obj);
        eVar.e(f25780b, z0Var.f25899a);
        eVar.e(f25781c, z0Var.f25900b);
        eVar.c(f25782d, z0Var.f25901c);
    }
}
