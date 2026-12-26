package qf;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f30941i = {DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, 60000, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 300000, 600000};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f30948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public vf.g f30949h;

    public final long a(long j) {
        if (this.f30942a || !this.f30943b) {
            this.f30943b = false;
            return 0L;
        }
        this.f30943b = false;
        int i4 = this.f30944c;
        this.f30944c = i4 + 1;
        long j10 = f30941i[cf.l3.n(i4, 0, 4)];
        this.f30945d = j + j10;
        return j10;
    }
}
