package y;

import cf.c1;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import q1.p0;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f36328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0.c f36330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0.f f36331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m2.l f36332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f36333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f36335i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f36336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final nb.c f36337l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36338m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f36339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f36340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f36341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f36342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f36343r = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f36344s;

    public r(int i4, List list, boolean z2, x0.c cVar, x0.f fVar, m2.l lVar, boolean z8, int i10, int i11, int i12, long j, Object obj, Object obj2, nb.c cVar2) {
        this.f36327a = i4;
        this.f36328b = list;
        this.f36329c = z2;
        this.f36330d = cVar;
        this.f36331e = fVar;
        this.f36332f = lVar;
        this.f36333g = z8;
        this.f36334h = i12;
        this.f36335i = j;
        this.j = obj;
        this.f36336k = obj2;
        this.f36337l = cVar2;
        int size = list.size();
        int i13 = 0;
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            q0 q0Var = (q0) list.get(i14);
            boolean z10 = this.f36329c;
            i13 += z10 ? q0Var.f30209b : q0Var.f30208a;
            iMax = Math.max(iMax, !z10 ? q0Var.f30209b : q0Var.f30208a);
        }
        this.f36339n = i13;
        int i15 = i13 + this.f36334h;
        this.f36340o = i15 >= 0 ? i15 : 0;
        this.f36341p = iMax;
        this.f36344s = new int[this.f36328b.size() * 2];
    }

    public final long a(int i4) {
        int i10 = i4 * 2;
        int[] iArr = this.f36344s;
        return c1.a(iArr[i10], iArr[i10 + 1]);
    }

    public final void b(p0 p0Var) {
        if (this.f36343r == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.f36328b;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            q0 q0Var = (q0) list.get(i4);
            boolean z2 = this.f36329c;
            if (z2) {
                int i10 = q0Var.f30209b;
            } else {
                int i11 = q0Var.f30208a;
            }
            long jA = a(i4);
            z.k kVar = z.l.f36842a;
            if (this.f36333g) {
                int i12 = m2.i.f28111c;
                jA = c1.a(z2 ? (int) (jA >> 32) : (this.f36343r - ((int) (jA >> 32))) - (z2 ? q0Var.f30209b : q0Var.f30208a), z2 ? (this.f36343r - ((int) (jA & 4294967295L))) - (z2 ? q0Var.f30209b : q0Var.f30208a) : (int) (jA & 4294967295L));
            }
            int i13 = m2.i.f28111c;
            long j = this.f36335i;
            long jA2 = c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L)));
            if (z2) {
                p0Var.getClass();
                p0.k(q0Var, jA2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, kVar);
            } else if (p0Var.a() == m2.l.f28118a || p0Var.b() == 0) {
                long j10 = q0Var.f30212e;
                q0Var.c0(c1.a(((int) (jA2 >> 32)) + ((int) (j10 >> 32)), ((int) (jA2 & 4294967295L)) + ((int) (j10 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, kVar);
            } else {
                long jA3 = c1.a((p0Var.b() - q0Var.f30208a) - ((int) (jA2 >> 32)), (int) (jA2 & 4294967295L));
                long j11 = q0Var.f30212e;
                q0Var.c0(c1.a(((int) (jA3 >> 32)) + ((int) (j11 >> 32)), ((int) (jA3 & 4294967295L)) + ((int) (j11 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, kVar);
            }
        }
    }

    public final void c(int i4, int i10, int i11) {
        int i12;
        this.f36338m = i4;
        boolean z2 = this.f36329c;
        this.f36343r = z2 ? i11 : i10;
        List list = this.f36328b;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            q0 q0Var = (q0) list.get(i13);
            int i14 = i13 * 2;
            int[] iArr = this.f36344s;
            if (z2) {
                x0.c cVar = this.f36330d;
                if (cVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i14] = cVar.a(q0Var.f30208a, i10, this.f36332f);
                iArr[i14 + 1] = i4;
                i12 = q0Var.f30209b;
            } else {
                iArr[i14] = i4;
                int i15 = i14 + 1;
                x0.f fVar = this.f36331e;
                if (fVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr[i15] = fVar.a(q0Var.f30209b, i11);
                i12 = q0Var.f30208a;
            }
            i4 += i12;
        }
    }
}
