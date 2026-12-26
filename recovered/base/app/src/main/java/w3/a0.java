package w3;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f34532a = new a0(1);

    @Override // kg.c
    public final Object invoke(Object obj) {
        File it = (File) obj;
        kotlin.jvm.internal.m.f(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath, "file.canonicalFile.absolutePath");
        return new x0(absolutePath);
    }
}
