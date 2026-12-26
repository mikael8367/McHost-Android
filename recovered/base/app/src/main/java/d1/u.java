package d1;

import cf.x5;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f19344b = h0.d(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f19345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f19346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f19347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f19348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f19349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f19350h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19351a;

    static {
        h0.d(4282664004L);
        h0.d(4287137928L);
        h0.d(4291611852L);
        f19345c = h0.d(4294967295L);
        f19346d = h0.d(4294901760L);
        h0.d(4278255360L);
        f19347e = h0.d(4278190335L);
        h0.d(4294967040L);
        h0.d(4278255615L);
        h0.d(4294902015L);
        f19348f = h0.c(0);
        f19349g = h0.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, e1.d.f20458s);
    }

    public /* synthetic */ u(long j) {
        this.f19351a = j;
    }

    public static final /* synthetic */ u a(long j) {
        return new u(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    public static final long b(long j, e1.c cVar) {
        e1.g eVar;
        long j10;
        long j11;
        e1.g gVar;
        e1.c cVarG = g(j);
        if (kotlin.jvm.internal.m.a(cVar, cVarG)) {
            return j;
        }
        e1.p pVar = e1.d.f20443c;
        if (cVarG == pVar) {
            if (cVar == pVar) {
                eVar = e1.g.f20463e;
            } else if (cVar == e1.d.f20459t) {
                eVar = e1.g.f20464f;
            } else if (cVarG == cVar) {
                e1.e eVar2 = e1.g.f20463e;
                eVar = new e1.e(cVarG, cVarG, 1);
            } else {
                j10 = cVarG.f20439b;
                j11 = e1.b.f20433a;
                if (e1.b.a(j10, j11) || !e1.b.a(cVar.f20439b, j11)) {
                    gVar = new e1.g(cVarG, cVar, 0);
                } else {
                    gVar = new e1.f((e1.p) cVarG, (e1.p) cVar);
                }
                eVar = gVar;
            }
        } else if (cVarG == e1.d.f20459t && cVar == pVar) {
            eVar = e1.g.f20465g;
        } else if (cVarG == cVar) {
            e1.e eVar3 = e1.g.f20463e;
            eVar = new e1.e(cVarG, cVarG, 1);
        } else {
            j10 = cVarG.f20439b;
            j11 = e1.b.f20433a;
            if (e1.b.a(j10, j11)) {
                gVar = new e1.g(cVarG, cVar, 0);
            } else {
                gVar = new e1.g(cVarG, cVar, 0);
            }
            eVar = gVar;
        }
        return eVar.a(i(j), h(j), f(j), e(j));
    }

    public static long c(float f10, long j) {
        return h0.b(i(j), h(j), f(j), f10, g(j));
    }

    public static final boolean d(long j, long j10) {
        return j == j10;
    }

    public static final float e(long j) {
        float fN;
        float f10;
        if ((63 & j) == 0) {
            fN = (float) x5.n((j >>> 56) & 255);
            f10 = 255.0f;
        } else {
            fN = (float) x5.n((j >>> 6) & 1023);
            f10 = 1023.0f;
        }
        return fN / f10;
    }

    public static final float f(long j) {
        return (63 & j) == 0 ? ((float) x5.n((j >>> 32) & 255)) / 255.0f : y.b((short) ((j >>> 16) & 65535));
    }

    public static final e1.c g(long j) {
        float[] fArr = e1.d.f20441a;
        return e1.d.f20460u[(int) (j & 63)];
    }

    public static final float h(long j) {
        return (63 & j) == 0 ? ((float) x5.n((j >>> 40) & 255)) / 255.0f : y.b((short) ((j >>> 32) & 65535));
    }

    public static final float i(long j) {
        return (63 & j) == 0 ? ((float) x5.n((j >>> 48) & 255)) / 255.0f : y.b((short) ((j >>> 48) & 65535));
    }

    public static String j(long j) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(i(j));
        sb2.append(", ");
        sb2.append(h(j));
        sb2.append(", ");
        sb2.append(f(j));
        sb2.append(", ");
        sb2.append(e(j));
        sb2.append(", ");
        return l.c.m(sb2, g(j).f20438a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f19351a == ((u) obj).f19351a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19351a);
    }

    public final String toString() {
        return j(this.f19351a);
    }
}
