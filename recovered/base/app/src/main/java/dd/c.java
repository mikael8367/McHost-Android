package dd;

import android.os.Build;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f19533a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19534b = ub.c.a(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19535c = ub.c.a("versionName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f19536d = ub.c.a("appBuildVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f19537e = ub.c.a("deviceManufacturer");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f19538f = ub.c.a("currentProcessDetails");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f19539g = ub.c.a("appProcessDetails");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        a aVar = (a) obj;
        ub.e eVar = (ub.e) obj2;
        eVar.e(f19534b, aVar.f19520a);
        eVar.e(f19535c, aVar.f19521b);
        eVar.e(f19536d, aVar.f19522c);
        eVar.e(f19537e, Build.MANUFACTURER);
        eVar.e(f19538f, aVar.f19523d);
        eVar.e(f19539g, aVar.f19524e);
    }
}
