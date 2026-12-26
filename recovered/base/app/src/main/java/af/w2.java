package af;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f905c;

    public /* synthetic */ w2(String str, boolean z2) {
        this.f903a = 3;
        this.f905c = str;
        this.f904b = z2;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.Map] */
    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f903a) {
            case 0:
                boolean z2 = this.f904b;
                g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE map_sources SET enabled=? WHERE id=?");
                try {
                    cVarJ0.e(1, z2 ? 1L : 0L);
                    String str = this.f905c;
                    if (str == null) {
                        cVarJ0.f(2);
                    } else {
                        cVarJ0.x(2, str);
                    }
                    cVarJ0.c0();
                    return vf.r.f34459a;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                if (this.f904b) {
                    y1.s.g(semantics, true);
                }
                String str2 = this.f905c;
                if (str2.length() > 0) {
                    y1.s.h(semantics, str2);
                }
                return vf.r.f34459a;
            case 2:
                y1.j semantics2 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics2, "$this$semantics");
                y1.s.g(semantics2, this.f904b);
                String str3 = this.f905c;
                if (str3.length() > 0) {
                    y1.s.h(semantics2, str3);
                }
                return vf.r.f34459a;
            default:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                float fD = c1.f.d(Canvas.f()) / 24;
                float fB = c1.f.b(Canvas.f()) / 14;
                String str4 = this.f905c;
                int length = str4.length();
                for (int i4 = 0; i4 < length; i4++) {
                    Long l10 = (Long) mf.b.f28182a.get(Character.valueOf(str4.charAt(i4)));
                    long jD = d1.h0.d(l10 != null ? l10.longValue() : 4278190080L);
                    if (this.f904b) {
                        jD = d1.u.c(0.35f, jD);
                    }
                    f1.d.s(Canvas, jD, d9.a.a((i4 % 24) * fD, (i4 / 24) * fB), kb.a2.a(fD + 0.5f, 0.5f + fB), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ w2(String str, boolean z2, int i4) {
        this.f903a = i4;
        this.f904b = z2;
        this.f905c = str;
    }
}
