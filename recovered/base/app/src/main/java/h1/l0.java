package h1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends j0 {
    public final float C;
    public final float D;
    public final int E;
    public final int F;
    public final float G;
    public final float H;
    public final float I;
    public final float J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f23025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d1.q f23027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d1.q f23029f;

    public l0(String str, List list, int i4, d1.q qVar, float f10, d1.q qVar2, float f11, float f12, int i10, int i11, float f13, float f14, float f15, float f16) {
        this.f23024a = str;
        this.f23025b = list;
        this.f23026c = i4;
        this.f23027d = qVar;
        this.f23028e = f10;
        this.f23029f = qVar2;
        this.C = f11;
        this.D = f12;
        this.E = i10;
        this.F = i11;
        this.G = f13;
        this.H = f14;
        this.I = f15;
        this.J = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass()) {
            l0 l0Var = (l0) obj;
            return kotlin.jvm.internal.m.a(this.f23024a, l0Var.f23024a) && kotlin.jvm.internal.m.a(this.f23027d, l0Var.f23027d) && this.f23028e == l0Var.f23028e && kotlin.jvm.internal.m.a(this.f23029f, l0Var.f23029f) && this.C == l0Var.C && this.D == l0Var.D && this.E == l0Var.E && this.F == l0Var.F && this.G == l0Var.G && this.H == l0Var.H && this.I == l0Var.I && this.J == l0Var.J && this.f23026c == l0Var.f23026c && kotlin.jvm.internal.m.a(this.f23025b, l0Var.f23025b);
        }
        return false;
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f23025b, this.f23024a.hashCode() * 31, 31);
        d1.q qVar = this.f23027d;
        int iD = s.f0.d(this.f23028e, (iE + (qVar != null ? qVar.hashCode() : 0)) * 31, 31);
        d1.q qVar2 = this.f23029f;
        return Integer.hashCode(this.f23026c) + s.f0.d(this.J, s.f0.d(this.I, s.f0.d(this.H, s.f0.d(this.G, com.google.android.recaptcha.internal.a.u(this.F, com.google.android.recaptcha.internal.a.u(this.E, s.f0.d(this.D, s.f0.d(this.C, (iD + (qVar2 != null ? qVar2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
