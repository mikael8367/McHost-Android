package p7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum a {
    BANNER(0),
    INTERSTITIAL(1),
    REWARDED(2),
    REWARDED_INTERSTITIAL(3),
    NATIVE(4),
    APP_OPEN_AD(6);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29733a;

    a(int i4) {
        this.f29733a = i4;
    }

    public static a a(int i4) {
        for (a aVar : values()) {
            if (aVar.f29733a == i4) {
                return aVar;
            }
        }
        return null;
    }
}
