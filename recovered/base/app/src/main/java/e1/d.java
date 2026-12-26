package e1;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f20441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f20442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f20443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f20444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f20445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f20446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f20447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p f20448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p f20449i;
    public static final p j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f20450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f20451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f20452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f20453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f20454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f20455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f20456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final j f20457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f20458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f20459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c[] f20460u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f20441a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f20442b = fArr2;
        q qVar = new q(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        q qVar2 = new q(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar = i.f20473d;
        p pVar = new p("sRGB IEC61966-2.1", fArr, rVar, qVar, 0);
        f20443c = pVar;
        p pVar2 = new p("sRGB IEC61966-2.1 (Linear)", fArr, rVar, 1.0d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1);
        f20444d = pVar2;
        p pVar3 = new p("scRGB-nl IEC 61966-2-2:2003", fArr, rVar, null, new a6.o(14), new a6.o(15), -0.799f, 2.399f, qVar, 2);
        f20445e = pVar3;
        p pVar4 = new p("scRGB IEC 61966-2-2:2003", fArr, rVar, 1.0d, -0.5f, 7.499f, 3);
        f20446f = pVar4;
        p pVar5 = new p("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, rVar, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f20447g = pVar5;
        p pVar6 = new p("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, rVar, new q(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f20448h = pVar6;
        p pVar7 = new p("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new r(0.314f, 0.351f), 2.6d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 6);
        f20449i = pVar7;
        p pVar8 = new p("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, rVar, qVar, 7);
        j = pVar8;
        p pVar9 = new p("NTSC (1953)", fArr2, i.f20470a, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f20450k = pVar9;
        p pVar10 = new p("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, rVar, new q(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f20451l = pVar10;
        p pVar11 = new p("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, rVar, 2.2d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 10);
        f20452m = pVar11;
        p pVar12 = new p("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, i.f20471b, new q(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f20453n = pVar12;
        float[] fArr3 = {0.7347f, 0.2653f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0E-4f, -0.077f};
        r rVar2 = i.f20472c;
        p pVar13 = new p("SMPTE ST 2065-1:2012 ACES", fArr3, rVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f20454o = pVar13;
        p pVar14 = new p("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, rVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f20455p = pVar14;
        j jVar = new j(14, 1, b.f20434b, "Generic XYZ");
        f20456q = jVar;
        long j10 = b.f20435c;
        j jVar2 = new j(15, 0, j10, "Generic L*a*b*");
        f20457r = jVar2;
        p pVar15 = new p("None", fArr, rVar, qVar2, 16);
        f20458s = pVar15;
        k kVar = new k("Oklab", j10, 17);
        f20459t = kVar;
        f20460u = new c[]{pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9, pVar10, pVar11, pVar12, pVar13, pVar14, jVar, jVar2, pVar15, kVar};
    }
}
