package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ve implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ve f5100a = new ve();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f5101b = q7.f4672a;

    public static final void d(String str) throws sc {
        throw new sc("UNKNOWN_INSTALL_FORMAT", str, wf.u.f35061a);
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Legacy NeoForge layout changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f5101b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x037d, code lost:
    
        if (r3 == false) goto L122;
     */
    @Override // cf.r7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final cf.pi c(java.io.File r28) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ve.c(java.io.File):cf.pi");
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-neoforge47-v1";
    }
}
