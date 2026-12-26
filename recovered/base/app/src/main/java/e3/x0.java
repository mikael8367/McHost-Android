package e3;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f20616b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f20617a;

    static {
        r0 p0Var;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            p0Var = new q0();
        } else {
            p0Var = i4 >= 29 ? new p0() : new o0();
        }
        f20616b = p0Var.b().f20619a.a().f20619a.b().f20619a.c();
    }

    public x0(z0 z0Var) {
        this.f20617a = z0Var;
    }

    public z0 a() {
        return this.f20617a;
    }

    public z0 b() {
        return this.f20617a;
    }

    public z0 c() {
        return this.f20617a;
    }

    public d e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return o() == x0Var.o() && n() == x0Var.n() && Objects.equals(k(), x0Var.k()) && Objects.equals(i(), x0Var.i()) && Objects.equals(e(), x0Var.e());
    }

    public x2.c f(int i4) {
        return x2.c.f35313e;
    }

    public x2.c g(int i4) {
        if ((i4 & 8) == 0) {
            return x2.c.f35313e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public x2.c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public x2.c i() {
        return x2.c.f35313e;
    }

    public x2.c j() {
        return k();
    }

    public x2.c k() {
        return x2.c.f35313e;
    }

    public x2.c l() {
        return k();
    }

    public z0 m(int i4, int i10, int i11, int i12) {
        return f20616b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i4) {
        return true;
    }

    public void d(View view) {
    }

    public void q(x2.c[] cVarArr) {
    }

    public void r(z0 z0Var) {
    }

    public void s(x2.c cVar) {
    }
}
