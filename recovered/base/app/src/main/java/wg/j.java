package wg;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f35087a = new p(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35088b = zg.b.l(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35089c = zg.b.l(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ea.r f35090d = new ea.r("BUFFERED", 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ea.r f35091e = new ea.r("SHOULD_BUFFER", 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ea.r f35092f = new ea.r("S_RESUMING_BY_RCV", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ea.r f35093g = new ea.r("RESUMING_BY_EB", 4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ea.r f35094h = new ea.r("POISONED", 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ea.r f35095i = new ea.r("DONE_RCV", 4);
    public static final ea.r j = new ea.r("INTERRUPTED_SEND", 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ea.r f35096k = new ea.r("INTERRUPTED_RCV", 4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ea.r f35097l = new ea.r("CHANNEL_CLOSED", 4);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ea.r f35098m = new ea.r("SUSPEND", 4);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ea.r f35099n = new ea.r("SUSPEND_NO_WAITER", 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ea.r f35100o = new ea.r("FAILED", 4);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ea.r f35101p = new ea.r("NO_RECEIVE_RESULT", 4);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ea.r f35102q = new ea.r("CLOSE_HANDLER_CLOSED", 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ea.r f35103r = new ea.r("CLOSE_HANDLER_INVOKED", 4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ea.r f35104s = new ea.r("NO_CLOSE_CAUSE", 4);

    public static final boolean a(ug.l lVar, Object obj, kg.f fVar) {
        ea.r rVarD = lVar.d(obj, fVar);
        if (rVarD == null) {
            return false;
        }
        lVar.i(rVarD);
        return true;
    }
}
