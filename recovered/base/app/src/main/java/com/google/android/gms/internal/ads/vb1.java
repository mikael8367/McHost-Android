package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vb1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vb1 f13845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vb1 f13846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final vb1 f13847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final vb1 f13848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final vb1 f13849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vb1 f13850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vb1 f13851i;
    public static final vb1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final vb1 f13852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final vb1 f13853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final vb1 f13854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final vb1 f13855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final vb1 f13856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final vb1 f13857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final vb1 f13858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final vb1 f13859r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final vb1 f13860s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final vb1 f13861t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final vb1 f13862u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13864b;

    static {
        int i4 = 0;
        f13845c = new vb1("UNKNOWN_KEYMATERIAL", i4);
        f13846d = new vb1("SYMMETRIC", i4);
        f13847e = new vb1("ASYMMETRIC_PRIVATE", i4);
        f13848f = new vb1("ASYMMETRIC_PUBLIC", i4);
        f13849g = new vb1("REMOTE", i4);
        int i10 = 1;
        f13850h = new vb1("TINK", i10);
        f13851i = new vb1("CRUNCHY", i10);
        j = new vb1("NO_PREFIX", i10);
        int i11 = 2;
        f13852k = new vb1("TINK", i11);
        f13853l = new vb1("NO_PREFIX", i11);
        int i12 = 3;
        f13854m = new vb1("TINK", i12);
        f13855n = new vb1("CRUNCHY", i12);
        f13856o = new vb1("NO_PREFIX", i12);
        int i13 = 4;
        f13857p = new vb1("IEEE_P1363", i13);
        f13858q = new vb1("DER", i13);
        int i14 = 5;
        f13859r = new vb1("TINK", i14);
        f13860s = new vb1("CRUNCHY", i14);
        f13861t = new vb1("LEGACY", i14);
        f13862u = new vb1("NO_PREFIX", i14);
    }

    public /* synthetic */ vb1(String str, int i4) {
        this.f13863a = i4;
        this.f13864b = str;
    }

    public String toString() {
        switch (this.f13863a) {
            case 0:
                return this.f13864b;
            case 1:
                return this.f13864b;
            case 2:
                return this.f13864b;
            case 3:
                return this.f13864b;
            case 4:
                return this.f13864b;
            case 5:
                return this.f13864b;
            default:
                return super.toString();
        }
    }
}
