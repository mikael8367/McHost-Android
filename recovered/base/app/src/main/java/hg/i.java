package hg;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f23448a;

    public i(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        this.f23448a = root;
    }

    public abstract File a();
}
