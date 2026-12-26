package z;

import v.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements r1.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f36848f = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.e f36849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1.g f36850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m2.l f36852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r0 f36853e;

    public p(y.e eVar, n1.g gVar, boolean z2, m2.l lVar, r0 r0Var) {
        this.f36849a = eVar;
        this.f36850b = gVar;
        this.f36851c = z2;
        this.f36852d = lVar;
        this.f36853e = r0Var;
    }

    public final boolean f(m mVar, int i4) {
        r0 r0Var = this.f36853e;
        if (i4 == 5 || i4 == 6) {
            if (r0Var == r0.f33812b) {
                return false;
            }
        } else if (i4 == 3 || i4 == 4) {
            if (r0Var == r0.f33811a) {
                return false;
            }
        } else if (i4 != 1 && i4 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (m(i4)) {
            if (mVar.f36844b >= this.f36849a.f36281a.j().j - 1) {
                return false;
            }
        } else if (mVar.f36843a <= 0) {
            return false;
        }
        return true;
    }

    @Override // r1.f
    public final r1.h getKey() {
        return q1.f.f30182a;
    }

    public final boolean m(int i4) {
        if (i4 == 1) {
            return false;
        }
        if (i4 != 2) {
            boolean z2 = this.f36851c;
            if (i4 != 5) {
                if (i4 != 6) {
                    m2.l lVar = this.f36852d;
                    if (i4 == 3) {
                        int iOrdinal = lVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new bb.m(false);
                            }
                            if (z2) {
                                return false;
                            }
                        }
                    } else {
                        if (i4 != 4) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int iOrdinal2 = lVar.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new bb.m(false);
                            }
                        } else if (z2) {
                            return false;
                        }
                    }
                } else if (z2) {
                    return false;
                }
            }
            return z2;
        }
        return true;
    }

    @Override // r1.f
    public final Object getValue() {
        return this;
    }
}
