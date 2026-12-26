package n;

import cf.pc;
import i3.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends pc {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile a f28266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f28267g = new d(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f28268e = new b();

    public static a w() {
        if (f28266f != null) {
            return f28266f;
        }
        synchronized (a.class) {
            try {
                if (f28266f == null) {
                    f28266f = new a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f28266f;
    }
}
