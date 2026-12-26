package ei;

import java.io.File;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends v6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21232e;

    public a(File file) {
        Objects.requireNonNull(file, "origin");
        this.f21232e = file;
    }

    public final String toString() {
        return getClass().getSimpleName() + "[" + this.f21232e.toString() + "]";
    }
}
