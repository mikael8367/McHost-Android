package t;

import cf.l3;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f32491c;

    public z(int i4, int i10, t tVar) {
        this.f32489a = i4;
        this.f32490b = i10;
        this.f32491c = tVar;
    }

    @Override // t.x
    public final float b(long j, float f10, float f11, float f12) {
        long jO = l3.o((j / 1000000) - ((long) this.f32490b), 0L, this.f32489a);
        if (jO < 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (jO == 0) {
            return f12;
        }
        return (e(jO * 1000000, f10, f11, f12) - e((jO - 1) * 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // t.x
    public final long c(float f10, float f11, float f12) {
        return ((long) (this.f32490b + this.f32489a)) * 1000000;
    }

    @Override // t.x
    public final float e(long j, float f10, float f11, float f12) {
        long j10 = (j / 1000000) - ((long) this.f32490b);
        int i4 = this.f32489a;
        float fA = this.f32491c.a(l3.m(i4 == 0 ? 1.0f : l3.o(j10, 0L, i4) / i4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f));
        c1 c1Var = d1.f32361a;
        return (f11 * fA) + ((1 - fA) * f10);
    }
}
