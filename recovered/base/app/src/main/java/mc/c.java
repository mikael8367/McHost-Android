package mc;

import cf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static c f28145h;

    public static synchronized c r() {
        try {
            if (f28145h == null) {
                f28145h = new c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28145h;
    }

    @Override // cf.t5
    public final String h() {
        return "isEnabled";
    }

    @Override // cf.t5
    public final String j() {
        return "firebase_performance_collection_enabled";
    }
}
