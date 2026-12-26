package qf;

import com.unity3d.ads.adplayer.DisplayRecoverer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i5 {
    public static final long[] j = {5000, 15000, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f30723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f30728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f30730i;

    public final Long a(long j10) {
        this.f30722a = false;
        this.f30728g = null;
        int i4 = this.f30729h;
        this.f30729h = i4 + 1;
        Long lValueOf = (i4 < 0 || i4 >= 3) ? null : Long.valueOf(j[i4]);
        if (lValueOf == null) {
            return null;
        }
        this.f30730i = lValueOf.longValue() + j10;
        return lValueOf;
    }

    public final boolean b(long j10) {
        Long l10 = this.f30728g;
        if (l10 != null) {
            long jLongValue = j10 - l10.longValue();
            if (0 <= jLongValue && jLongValue < 3300000) {
                return true;
            }
        }
        return false;
    }
}
