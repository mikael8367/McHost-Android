package f0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.e0 f21297a = new l0.e0(d0.f21277c);

    public static final boolean a(b1 b1Var, long j) {
        Map mapA = ((d1) b1Var).a();
        if (mapA != null) {
            return mapA.containsKey(Long.valueOf(j));
        }
        return false;
    }
}
