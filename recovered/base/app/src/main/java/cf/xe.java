package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xe implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xe f5290a = new xe();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f5291b = q7.f4672a;

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Installed loader metadata changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f5291b;
    }

    @Override // cf.r7
    public final pi c(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        return ze.a(root);
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-neoforge-v1";
    }
}
