package qc;

import wc.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.a f30457d = oc.a.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f30458c;

    public a(j jVar) {
        this.f30458c = jVar;
    }

    @Override // qc.e
    public final boolean a() {
        oc.a aVar = f30457d;
        j jVar = this.f30458c;
        if (jVar == null) {
            aVar.f("ApplicationInfo is null");
        } else if (!jVar.hasGoogleAppId()) {
            aVar.f("GoogleAppId is null");
        } else if (!jVar.p()) {
            aVar.f("AppInstanceId is null");
        } else if (!jVar.q()) {
            aVar.f("ApplicationProcessState is null");
        } else {
            if (!jVar.o()) {
                return true;
            }
            if (!jVar.m().l()) {
                aVar.f("AndroidAppInfo.packageName is null");
            } else {
                if (jVar.m().m()) {
                    return true;
                }
                aVar.f("AndroidAppInfo.sdkVersion is null");
            }
        }
        aVar.f("ApplicationInfo is invalid");
        return false;
    }
}
