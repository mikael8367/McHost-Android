package androidx.compose.foundation.layout;

import m2.e;
import s.f0;
import s1.s0;
import x.c1;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1146e;

    public SizeElement(float f10, float f11, float f12, float f13, boolean z2) {
        this.f1142a = f10;
        this.f1143b = f11;
        this.f1144c = f12;
        this.f1145d = f13;
        this.f1146e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f1142a, sizeElement.f1142a) && e.a(this.f1143b, sizeElement.f1143b) && e.a(this.f1144c, sizeElement.f1144c) && e.a(this.f1145d, sizeElement.f1145d) && this.f1146e == sizeElement.f1146e;
    }

    @Override // s1.s0
    public final n f() {
        c1 c1Var = new c1();
        c1Var.J = this.f1142a;
        c1Var.K = this.f1143b;
        c1Var.L = this.f1144c;
        c1Var.M = this.f1145d;
        c1Var.N = this.f1146e;
        return c1Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(this.f1146e) + f0.d(this.f1145d, f0.d(this.f1144c, f0.d(this.f1143b, Float.hashCode(this.f1142a) * 31, 31), 31), 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        c1 c1Var = (c1) nVar;
        c1Var.J = this.f1142a;
        c1Var.K = this.f1143b;
        c1Var.L = this.f1144c;
        c1Var.M = this.f1145d;
        c1Var.N = this.f1146e;
    }

    public /* synthetic */ SizeElement(float f10, float f11, float f12, float f13, boolean z2, int i4) {
        this((i4 & 1) != 0 ? Float.NaN : f10, (i4 & 2) != 0 ? Float.NaN : f11, (i4 & 4) != 0 ? Float.NaN : f12, (i4 & 8) != 0 ? Float.NaN : f13, z2);
    }
}
