package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f23989a = k0.n.f25311a;

    public static x4 a(long j, long j10, long j11, long j12, long j13, l0.o oVar, int i4) {
        oVar.W(-1831479801);
        long j14 = (i4 & 1) != 0 ? d1.u.f19349g : j;
        long j15 = (i4 & 2) != 0 ? d1.u.f19349g : j10;
        long j16 = d1.u.f19349g;
        long j17 = (i4 & 1024) != 0 ? j16 : j13;
        i1 i1Var = (i1) oVar.l(k1.f24278a);
        x4 x4Var = i1Var.P;
        if (x4Var == null) {
            long j18 = d1.u.f19348f;
            long jC = k1.c(i1Var, k0.n.f25320k);
            int i10 = k0.n.f25322m;
            long jC2 = k1.c(i1Var, i10);
            long jC3 = k1.c(i1Var, i10);
            long jC4 = d1.u.c(0.38f, k1.c(i1Var, 18));
            int i11 = k0.n.f25321l;
            long jC5 = d1.u.c(0.38f, k1.c(i1Var, i11));
            long jC6 = d1.u.c(0.38f, k1.c(i1Var, i11));
            long jC7 = k1.c(i1Var, k0.n.f25319i);
            long jC8 = d1.u.c(0.12f, k1.c(i1Var, k0.n.f25318h));
            long jC9 = k1.c(i1Var, k0.n.j);
            int i12 = k0.n.f25323n;
            x4 x4Var2 = new x4(j18, jC, jC2, jC3, j18, jC4, jC5, jC6, jC7, jC8, jC9, k1.c(i1Var, i12), k1.c(i1Var, i12));
            i1Var.P = x4Var2;
            x4Var = x4Var2;
        }
        long j19 = j14 != j16 ? j14 : x4Var.f24717a;
        long j20 = j15 != j16 ? j15 : x4Var.f24718b;
        long j21 = j16 != j16 ? j16 : x4Var.f24719c;
        long j22 = j16 != j16 ? j16 : x4Var.f24720d;
        long j23 = j16 != j16 ? j16 : x4Var.f24721e;
        long j24 = j16 != j16 ? j16 : x4Var.f24722f;
        long j25 = j16 != j16 ? j16 : x4Var.f24723g;
        long j26 = j16 != j16 ? j16 : x4Var.f24724h;
        long j27 = j11 != j16 ? j11 : x4Var.f24725i;
        long j28 = j16 != j16 ? j16 : x4Var.j;
        long j29 = j12 != j16 ? j12 : x4Var.f24726k;
        if (j17 == j16) {
            j17 = x4Var.f24727l;
        }
        long j30 = j17;
        if (j16 == j16) {
            j16 = x4Var.f24728m;
        }
        x4 x4Var3 = new x4(j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j16);
        oVar.s(false);
        return x4Var3;
    }

    public static y4 b(l0.o oVar) {
        oVar.W(-757972185);
        float f10 = k0.n.f25313c;
        y4 y4Var = new y4(f10, k0.n.f25316f, k0.n.f25314d, k0.n.f25315e, k0.n.f25312b, f10);
        oVar.s(false);
        return y4Var;
    }
}
