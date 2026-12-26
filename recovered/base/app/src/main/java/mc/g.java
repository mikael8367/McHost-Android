package mc;

import cf.t5;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static g f28148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f28149i;

    static {
        f fVar = new f();
        fVar.put(461L, "FIREPERF_AUTOPUSH");
        fVar.put(462L, "FIREPERF");
        fVar.put(675L, "FIREPERF_INTERNAL_LOW");
        fVar.put(676L, "FIREPERF_INTERNAL_HIGH");
        f28149i = Collections.unmodifiableMap(fVar);
    }

    @Override // cf.t5
    public final String h() {
        return "com.google.firebase.perf.LogSourceName";
    }
}
