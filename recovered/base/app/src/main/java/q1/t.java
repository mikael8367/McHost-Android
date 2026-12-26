package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface t extends x0.m {
    default int a(s1.o0 o0Var, g0 g0Var, int i4) {
        return e(new q(o0Var, o0Var.getLayoutDirection()), new k(g0Var, 1, 2, 1), cf.v.b(i4, 0, 13)).getHeight();
    }

    default int c(s1.o0 o0Var, g0 g0Var, int i4) {
        return e(new q(o0Var, o0Var.getLayoutDirection()), new k(g0Var, 1, 1, 1), cf.v.b(0, i4, 7)).getWidth();
    }

    i0 e(j0 j0Var, g0 g0Var, long j);

    default int g(s1.o0 o0Var, g0 g0Var, int i4) {
        return e(new q(o0Var, o0Var.getLayoutDirection()), new k(g0Var, 2, 2, 1), cf.v.b(i4, 0, 13)).getHeight();
    }

    default int h(s1.o0 o0Var, g0 g0Var, int i4) {
        return e(new q(o0Var, o0Var.getLayoutDirection()), new k(g0Var, 2, 1, 1), cf.v.b(0, i4, 7)).getWidth();
    }
}
