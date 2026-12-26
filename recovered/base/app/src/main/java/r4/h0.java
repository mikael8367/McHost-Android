package r4;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f31329a = new g0(1, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f31330b = new g0(2, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f31331c = new g0(0, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g0 f31332d = new g0(3, true);

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public abstract Object c(String str);

    public Object d(String str, Object obj) {
        return c(str);
    }

    public abstract void e(Bundle bundle, String str, Object obj);

    public final String toString() {
        return b();
    }
}
