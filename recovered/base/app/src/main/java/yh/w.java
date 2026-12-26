package yh;

import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends ZipException {
    public w(v vVar, p0 p0Var) {
        super("Unsupported feature " + vVar + " used in entry " + p0Var.getName());
    }

    public w(u0 u0Var, p0 p0Var) {
        super("Unsupported compression method " + p0Var.f36740a + " (" + u0Var.name() + ") used in entry " + p0Var.getName());
    }
}
