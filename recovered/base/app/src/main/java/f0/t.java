package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21446a;

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    public final s a(m0 m0Var) {
        r rVarL;
        r rVarL2;
        boolean z2;
        s sVarA;
        switch (this.f21446a) {
            case 0:
                return new s(m0Var.j().a(m0Var.j().f21426c), m0Var.g().a(m0Var.g().f21427d), m0Var.i() == 1);
            case 1:
                return y0.h(m0Var, u.f21449c);
            case 2:
                return y0.h(m0Var, u.f21448b);
            default:
                s sVarC = m0Var.c();
                if (sVarC == null) {
                    return y0.h(m0Var, u.f21449c);
                }
                r rVar = sVarC.f21440b;
                r rVar2 = sVarC.f21439a;
                if (m0Var.a()) {
                    rVarL2 = y0.l(m0Var, m0Var.j(), rVar2);
                    rVarL = rVar;
                    rVar = rVar2;
                    rVar2 = rVarL2;
                } else {
                    rVarL = y0.l(m0Var, m0Var.g(), rVar);
                    rVarL2 = rVarL;
                }
                if (kotlin.jvm.internal.m.a(rVarL2, rVar)) {
                    return sVarC;
                }
                boolean z8 = true;
                if (m0Var.i() != 1 && (m0Var.i() != 3 || rVar2.f21433b <= rVarL.f21433b)) {
                    z8 = false;
                }
                s sVar = new s(rVar2, rVarL, z8);
                boolean z10 = false;
                r rVar3 = sVar.f21439a;
                long j = rVar3.f21434c;
                r rVar4 = sVar.f21440b;
                if (j != rVar4.f21434c) {
                    boolean z11 = sVar.f21441c;
                    if ((z11 ? rVar3 : rVar4).f21433b == 0) {
                        if (z11) {
                            rVar3 = rVar4;
                        }
                        if (m0Var.d().f21429f.f155a.f146a.f79a.length() != rVar3.f21433b) {
                            z2 = false;
                        } else {
                            kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
                            xVar.f26132a = true;
                            m0Var.f(new o0(xVar, 0));
                            z2 = xVar.f26132a;
                        }
                    } else {
                        z2 = false;
                    }
                } else if (rVar3.f21433b == rVar4.f21433b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return sVar;
                }
                String str = m0Var.b().f21429f.f155a.f146a.f79a;
                if (m0Var.m() > 1 || m0Var.c() == null) {
                    return sVar;
                }
                if (str.length() == 0) {
                    return sVar;
                }
                q qVarB = m0Var.b();
                String str2 = qVarB.f21429f.f155a.f146a.f79a;
                int i4 = qVarB.f21426c;
                int length = str2.length();
                if (i4 == 0) {
                    int iO = d0.z0.o(0, str2);
                    sVarA = m0Var.a() ? s.a(sVar, y0.o(sVar.f21439a, qVarB, iO), null, true, 2) : s.a(sVar, null, y0.o(sVar.f21440b, qVarB, iO), false, 1);
                } else if (i4 == length) {
                    int iR = d0.z0.r(length, str2);
                    sVarA = m0Var.a() ? s.a(sVar, y0.o(sVar.f21439a, qVarB, iR), null, false, 2) : s.a(sVar, null, y0.o(sVar.f21440b, qVarB, iR), true, 1);
                } else {
                    s sVarC2 = m0Var.c();
                    if (sVarC2 != null && sVarC2.f21441c) {
                        z10 = true;
                    }
                    int iR2 = m0Var.a() ^ z10 ? d0.z0.r(i4, str2) : d0.z0.o(i4, str2);
                    sVarA = m0Var.a() ? s.a(sVar, y0.o(sVar.f21439a, qVarB, iR2), null, z10, 2) : s.a(sVar, null, y0.o(sVar.f21440b, qVarB, iR2), z10, 1);
                }
                return sVarA;
        }
    }
}
