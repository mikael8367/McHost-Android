package q1;

import cf.c1;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static void c(q0 q0Var, int i4, int i10, float f10) {
        long jA = c1.a(i4, i10);
        long j = q0Var.f30212e;
        int i11 = m2.i.f28111c;
        q0Var.c0(c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), f10, null);
    }

    public static /* synthetic */ void d(p0 p0Var, q0 q0Var, int i4, int i10) {
        p0Var.getClass();
        c(q0Var, i4, i10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public static void e(q0 q0Var, long j, float f10) {
        long j10 = q0Var.f30212e;
        int i4 = m2.i.f28111c;
        q0Var.c0(c1.a(((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L))), f10, null);
    }

    public static /* synthetic */ void f(p0 p0Var, q0 q0Var, long j) {
        p0Var.getClass();
        e(q0Var, j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public static void g(p0 p0Var, q0 q0Var, int i4, int i10) {
        p0Var.getClass();
        long jA = c1.a(i4, i10);
        if (p0Var.a() == m2.l.f28118a || p0Var.b() == 0) {
            long j = q0Var.f30212e;
            int i11 = m2.i.f28111c;
            q0Var.c0(c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
        } else {
            int iB = p0Var.b() - q0Var.f30208a;
            int i12 = m2.i.f28111c;
            long jA2 = c1.a(iB - ((int) (jA >> 32)), (int) (jA & 4294967295L));
            long j10 = q0Var.f30212e;
            q0Var.c0(c1.a(((int) (jA2 >> 32)) + ((int) (j10 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j10 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
        }
    }

    public static void h(p0 p0Var, q0 q0Var, int i4, int i10) {
        int i11 = s0.f30217b;
        r0 r0Var = r0.f30213b;
        p0Var.getClass();
        long jA = c1.a(i4, i10);
        if (p0Var.a() == m2.l.f28118a || p0Var.b() == 0) {
            long j = q0Var.f30212e;
            int i12 = m2.i.f28111c;
            q0Var.c0(c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, r0Var);
        } else {
            int iB = p0Var.b() - q0Var.f30208a;
            int i13 = m2.i.f28111c;
            long jA2 = c1.a(iB - ((int) (jA >> 32)), (int) (jA & 4294967295L));
            long j10 = q0Var.f30212e;
            q0Var.c0(c1.a(((int) (jA2 >> 32)) + ((int) (j10 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j10 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, r0Var);
        }
    }

    public static void i(q0 q0Var, int i4, int i10, kg.c cVar) {
        long jA = c1.a(i4, i10);
        long j = q0Var.f30212e;
        int i11 = m2.i.f28111c;
        q0Var.c0(c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, cVar);
    }

    public static /* synthetic */ void j(p0 p0Var, q0 q0Var, int i4, int i10, kg.c cVar, int i11) {
        if ((i11 & 8) != 0) {
            int i12 = s0.f30217b;
            cVar = r0.f30213b;
        }
        p0Var.getClass();
        i(q0Var, i4, i10, cVar);
    }

    public static void k(q0 q0Var, long j, float f10, kg.c cVar) {
        long j10 = q0Var.f30212e;
        int i4 = m2.i.f28111c;
        q0Var.c0(c1.a(((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L))), f10, cVar);
    }

    public abstract m2.l a();

    public abstract int b();
}
