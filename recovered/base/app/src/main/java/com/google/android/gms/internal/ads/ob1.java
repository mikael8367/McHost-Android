package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ob1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ob1 f11271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ob1 f11272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ob1 f11273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ob1 f11274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ob1 f11275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ob1 f11276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ob1 f11277i;
    public static final ob1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ob1 f11278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ob1 f11279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ob1 f11280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ob1 f11281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ob1 f11282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ob1 f11283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ob1 f11284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ob1 f11285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ob1 f11286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ob1 f11287t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11289b;

    static {
        int i4 = 0;
        f11271c = new ob1("ENABLED", i4);
        f11272d = new ob1("DISABLED", i4);
        f11273e = new ob1("DESTROYED", i4);
        int i10 = 1;
        f11274f = new ob1("TINK", i10);
        f11275g = new ob1("CRUNCHY", i10);
        f11276h = new ob1("NO_PREFIX", i10);
        int i11 = 2;
        f11277i = new ob1("TINK", i11);
        j = new ob1("CRUNCHY", i11);
        f11278k = new ob1("NO_PREFIX", i11);
        int i12 = 3;
        f11279l = new ob1("TINK", i12);
        f11280m = new ob1("NO_PREFIX", i12);
        int i13 = 4;
        f11281n = new ob1("SHA256", i13);
        f11282o = new ob1("SHA384", i13);
        f11283p = new ob1("SHA512", i13);
        int i14 = 5;
        f11284q = new ob1("TINK", i14);
        f11285r = new ob1("CRUNCHY", i14);
        f11286s = new ob1("LEGACY", i14);
        f11287t = new ob1("NO_PREFIX", i14);
    }

    public String toString() {
        switch (this.f11288a) {
            case 0:
                return this.f11289b;
            case 1:
                return this.f11289b;
            case 2:
                return this.f11289b;
            case 3:
                return this.f11289b;
            case 4:
                return this.f11289b;
            case 5:
                return this.f11289b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ob1(String str, int i4) {
        this.f11288a = i4;
        this.f11289b = str;
    }
}
