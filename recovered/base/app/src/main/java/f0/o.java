package f0;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0.g f21409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0.g f21410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a2.y f21411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21412e = -1;

    public o(long j, e0.g gVar, e0.g gVar2) {
        this.f21408a = j;
        this.f21409b = gVar;
        this.f21410c = gVar2;
    }

    public final long a(s sVar, boolean z2) {
        r rVar = sVar.f21440b;
        r rVar2 = sVar.f21439a;
        long j = this.f21408a;
        if ((z2 && rVar2.f21434c != j) || (!z2 && rVar.f21434c != j)) {
            return c1.c.f2938d;
        }
        if (c() == null) {
            return c1.c.f2938d;
        }
        a2.y yVar = (a2.y) this.f21410c.invoke();
        if (yVar == null) {
            return c1.c.f2938d;
        }
        return y0.t(yVar, l3.n(z2 ? rVar2.f21433b : rVar.f21433b, 0, b(yVar)), z2, sVar.f21441c);
    }

    public final synchronized int b(a2.y yVar) {
        try {
            if (this.f21411d != yVar) {
                a2.l lVar = yVar.f156b;
                boolean z2 = lVar.f92c;
                int i4 = 0;
                if (!(z2 || ((float) ((int) (yVar.f157c & 4294967295L))) < lVar.f94e) || z2) {
                    i4 = lVar.f95f - 1;
                } else {
                    int iH = yVar.h((int) (yVar.f157c & 4294967295L));
                    int i10 = yVar.f156b.f95f - 1;
                    if (iH > i10) {
                        iH = i10;
                    }
                    while (iH >= 0 && yVar.l(iH) >= ((int) (yVar.f157c & 4294967295L))) {
                        iH--;
                    }
                    if (iH >= 0) {
                        i4 = iH;
                    }
                }
                this.f21412e = yVar.f(i4, true);
                this.f21411d = yVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f21412e;
    }

    public final q1.r c() {
        q1.r rVar = (q1.r) this.f21409b.invoke();
        if (rVar == null || !rVar.i()) {
            return null;
        }
        return rVar;
    }
}
