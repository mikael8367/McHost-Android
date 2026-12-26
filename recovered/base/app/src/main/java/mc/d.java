package mc;

import cf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static d f28146h;

    public static synchronized d r() {
        try {
            if (f28146h == null) {
                f28146h = new d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28146h;
    }

    @Override // cf.t5
    public final String h() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // cf.t5
    public final String j() {
        return "experiment_app_start_ttid";
    }
}
