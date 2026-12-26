package d7;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19468a;

    @Override // uf.a
    public final Object get() {
        switch (this.f19468a) {
            case 0:
                return new c6.b(Executors.newSingleThreadExecutor(), 2);
            default:
                kj.d dVar = new kj.d(6);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(a7.d.f270a, new j7.b(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, 86400000L, set));
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(a7.d.f272c, new j7.b(1000L, 86400000L, set));
                if (set == null) {
                    throw new NullPointerException("Null flags");
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(j7.c.f24877b)));
                if (setUnmodifiableSet == null) {
                    throw new NullPointerException("Null flags");
                }
                map.put(a7.d.f271b, new j7.b(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() < a7.d.values().length) {
                    throw new IllegalStateException("Not all priorities have been configured");
                }
                new HashMap();
                return new j7.a(dVar, map);
        }
    }
}
