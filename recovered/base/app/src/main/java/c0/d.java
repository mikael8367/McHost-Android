package c0;

import c1.f;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import d1.e0;
import d1.f0;
import d1.h0;
import d1.m0;
import ea.z;
import kotlin.jvm.internal.m;
import m2.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f2928d;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f2925a = aVar;
        this.f2926b = aVar2;
        this.f2927c = aVar3;
        this.f2928d = aVar4;
    }

    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i4) {
        a aVar = bVar;
        if ((i4 & 1) != 0) {
            aVar = dVar.f2925a;
        }
        a aVar2 = dVar.f2926b;
        a aVar3 = bVar2;
        if ((i4 & 4) != 0) {
            aVar3 = dVar.f2927c;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, bVar3);
    }

    @Override // d1.m0
    public final h0 e(long j, l lVar, m2.b bVar) {
        float fA = this.f2925a.a(j, bVar);
        float fA2 = this.f2926b.a(j, bVar);
        float fA3 = this.f2927c.a(j, bVar);
        float fA4 = this.f2928d.a(j, bVar);
        float fC = f.c(j);
        float f10 = fA + fA4;
        if (f10 > fC) {
            float f11 = fC / f10;
            fA *= f11;
            fA4 *= f11;
        }
        float f12 = fA2 + fA3;
        if (f12 > fC) {
            float f13 = fC / f12;
            fA2 *= f13;
            fA3 *= f13;
        }
        if (fA < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fA2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fA3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fA4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return new e0(z.b(c1.c.f2936b, j));
        }
        c1.d dVarB = z.b(c1.c.f2936b, j);
        l lVar2 = l.f28118a;
        float f14 = lVar == lVar2 ? fA : fA2;
        long jD = pj.d(f14, f14);
        if (lVar == lVar2) {
            fA = fA2;
        }
        long jD2 = pj.d(fA, fA);
        float f15 = lVar == lVar2 ? fA3 : fA4;
        long jD3 = pj.d(f15, f15);
        if (lVar != lVar2) {
            fA4 = fA3;
        }
        return new f0(new c1.e(dVarB.f2942a, dVarB.f2943b, dVarB.f2944c, dVarB.f2945d, jD, jD2, jD3, pj.d(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return m.a(this.f2925a, dVar.f2925a) && m.a(this.f2926b, dVar.f2926b) && m.a(this.f2927c, dVar.f2927c) && m.a(this.f2928d, dVar.f2928d);
    }

    public final int hashCode() {
        return this.f2928d.hashCode() + ((this.f2927c.hashCode() + ((this.f2926b.hashCode() + (this.f2925a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f2925a + ", topEnd = " + this.f2926b + ", bottomEnd = " + this.f2927c + ", bottomStart = " + this.f2928d + ')';
    }
}
