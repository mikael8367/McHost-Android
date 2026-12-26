package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.n implements kg.e {
    public static final l1 C;
    public static final l1 D;
    public static final l1 E;
    public static final l1 F;
    public static final l1 G;
    public static final l1 H;
    public static final l1 I;
    public static final l1 J;
    public static final l1 K;
    public static final l1 L;
    public static final l1 M;
    public static final l1 N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f24300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l1 f24301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l1 f24302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l1 f24303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l1 f24304f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24305a;

    static {
        int i4 = 2;
        f24300b = new l1(i4, 0);
        f24301c = new l1(i4, 1);
        f24302d = new l1(i4, 2);
        f24303e = new l1(i4, 3);
        f24304f = new l1(i4, 4);
        C = new l1(i4, 5);
        D = new l1(i4, 6);
        E = new l1(i4, 7);
        F = new l1(i4, 8);
        G = new l1(i4, 9);
        H = new l1(i4, 10);
        I = new l1(i4, 11);
        J = new l1(i4, 12);
        K = new l1(i4, 13);
        L = new l1(i4, 14);
        M = new l1(i4, 15);
        N = new l1(i4, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(int i4, int i10) {
        super(i4);
        this.f24305a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24305a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                }
                return vf.r.f34459a;
            case 4:
                l0.o oVar5 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                }
                return vf.r.f34459a;
            case 5:
                l0.o oVar6 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 6:
                l0.o oVar7 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    l0.f24297a.a(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 0L, oVar7, 196608);
                }
                return vf.r.f34459a;
            case 7:
                l0.o oVar8 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                }
                return vf.r.f34459a;
            case 8:
                l0.o oVar9 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                }
                return vf.r.f34459a;
            case 9:
                l0.o oVar10 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar11 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                }
                return vf.r.f34459a;
            case 11:
                l0.o oVar12 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar12.E()) {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 12:
                return Integer.valueOf(((q1.g0) obj).c(((Number) obj2).intValue()));
            case 13:
                return Integer.valueOf(((q1.g0) obj).r(((Number) obj2).intValue()));
            case 14:
                return Integer.valueOf(((q1.g0) obj).S(((Number) obj2).intValue()));
            case 15:
                return Integer.valueOf(((q1.g0) obj).m(((Number) obj2).intValue()));
            default:
                return (g5) ((l0.a1) ((f5) obj2).f24123b.f6492f).getValue();
        }
    }
}
