package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f21 implements y41 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f21 f7833b = new f21(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f21 f7834c = new f21(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f21 f7835d = new f21(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f21 f7836e = new f21(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f21 f7837f = new f21(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f21 f7838g = new f21(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f21 f7839h = new f21(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f21 f7840i = new f21(7);
    public static final /* synthetic */ f21 j = new f21(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ f21 f7841k = new f21(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7842a;

    public /* synthetic */ f21(int i4) {
        this.f7842a = i4;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        switch (this.f7842a) {
            case 0:
                return h21.f8517e;
            case 1:
                return h21.f8516d;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return x21.a(5);
            case 6:
                iz1 iz1Var = (iz1) obj;
                int i4 = jy1.R;
                String str = iz1Var.f9225a;
                String str2 = iz1Var.f9226b;
                return a4.a.j(new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length()), str, ": ", str2);
            case 7:
                p2 p2Var = (p2) obj;
                p2Var.getClass();
                return p2Var.getClass().getSimpleName();
            case 8:
                return v61.n(s80.E(((uz1) obj).zzn().f15509b, f7841k));
            default:
                z02 z02Var = z02.f15507d;
                return Integer.valueOf(((ii) obj).f9063c);
        }
    }
}
