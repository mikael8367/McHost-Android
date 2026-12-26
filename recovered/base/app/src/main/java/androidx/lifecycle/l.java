package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static n a(o state) {
        kotlin.jvm.internal.m.f(state, "state");
        int iOrdinal = state.ordinal();
        if (iOrdinal == 2) {
            return n.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return n.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return n.ON_PAUSE;
    }
}
