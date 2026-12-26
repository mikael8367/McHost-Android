package qf;

import com.unity3d.ads.adplayer.DisplayRecoverer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sg.i f31030f = new sg.i("Can't keep up! .*Running \\d+ms or \\d+ ticks behind");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f31031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f31032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f31033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f31034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31035e;

    public final t0 a(long j) {
        Long l10 = this.f31032b;
        if (l10 == null || j - l10.longValue() > 45000) {
            this.f31031a = Long.valueOf(j);
        }
        this.f31032b = Long.valueOf(j);
        this.f31033c = null;
        Long l11 = this.f31031a;
        long jLongValue = l11 != null ? l11.longValue() : j;
        if (this.f31035e || j - jLongValue < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
            return t0.f31013a;
        }
        Long l12 = this.f31034d;
        if (l12 != null && j - l12.longValue() < 600000) {
            return t0.f31013a;
        }
        this.f31035e = true;
        this.f31034d = Long.valueOf(j);
        return t0.f31014b;
    }

    public final t0 b(long j) {
        long jLongValue;
        this.f31031a = null;
        this.f31032b = null;
        if (!this.f31035e) {
            return t0.f31013a;
        }
        Long l10 = this.f31033c;
        if (l10 != null) {
            jLongValue = l10.longValue();
        } else {
            this.f31033c = Long.valueOf(j);
            jLongValue = j;
        }
        if (j - jLongValue < 60000) {
            return t0.f31013a;
        }
        this.f31035e = false;
        this.f31033c = null;
        return t0.f31015c;
    }

    public final synchronized void c() {
        this.f31031a = null;
        this.f31032b = null;
        this.f31033c = null;
        this.f31034d = null;
        this.f31035e = false;
    }
}
