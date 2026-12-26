package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface y extends m {
    default int a(o0 o0Var, q1.g0 g0Var, int i4) {
        return e(new q1.q(o0Var, o0Var.getLayoutDirection()), new q1.k(g0Var, 1, 2, 2), cf.v.b(i4, 0, 13)).getHeight();
    }

    default int c(o0 o0Var, q1.g0 g0Var, int i4) {
        return e(new q1.q(o0Var, o0Var.getLayoutDirection()), new q1.k(g0Var, 1, 1, 2), cf.v.b(0, i4, 7)).getWidth();
    }

    q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j);

    default int g(o0 o0Var, q1.g0 g0Var, int i4) {
        return e(new q1.q(o0Var, o0Var.getLayoutDirection()), new q1.k(g0Var, 2, 2, 2), cf.v.b(i4, 0, 13)).getHeight();
    }

    default int h(o0 o0Var, q1.g0 g0Var, int i4) {
        return e(new q1.q(o0Var, o0Var.getLayoutDirection()), new q1.k(g0Var, 2, 1, 2), cf.v.b(0, i4, 7)).getWidth();
    }
}
