package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f17296b = new i0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f17297c = new i0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f17298d = new i0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f17299e = new i0(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i0 f17300f = new i0(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i0 f17301g = new i0(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i0 f17302h = new i0(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i0 f17303i = new i0(7);
    public static final i0 j = new i0(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i0 f17304k = new i0(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i0 f17305l = new i0(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i0 f17306m = new i0(11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i0 f17307n = new i0(12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i0 f17308o = new i0(13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i0 f17309p = new i0(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17310a;

    public /* synthetic */ i0(int i4) {
        this.f17310a = i4;
    }

    @Override // com.google.android.gms.internal.measurement.i1
    public final boolean zza(int i4) {
        switch (this.f17310a) {
            case 0:
                return j0.a(i4) != null;
            case 1:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4;
            case 2:
                switch (i4) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 3:
                return i4 == 0 || i4 == 1 || i4 == 2;
            case 4:
                return fb.a(i4) != 0;
            case 5:
                return i4 == 0 || i4 == 1 || i4 == 2;
            case 6:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4 || i4 == 5;
            case 7:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4;
            case 8:
                return i4 == 0 || i4 == 1 || i4 == 2;
            case 9:
                return i4 == 0 || i4 == 1;
            case 10:
                return i4 == 1 || i4 == 2;
            case 11:
                return com.google.android.gms.internal.ads.hc.i(i4) != 0;
            case 12:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4 || i4 == 5;
            case 13:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4;
            default:
                return i4 == 0 || i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4;
        }
    }
}
