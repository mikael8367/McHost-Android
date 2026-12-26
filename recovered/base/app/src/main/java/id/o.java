package id;

import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23874b;

    public o(float f10, float f11) {
        this.f23873a = f10;
        this.f23874b = f11;
    }

    public static float a(o oVar, o oVar2) {
        return e1.q(oVar.f23873a, oVar.f23874b, oVar2.f23873a, oVar2.f23874b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f23873a == oVar.f23873a && this.f23874b == oVar.f23874b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f23874b) + (Float.floatToIntBits(this.f23873a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f23873a);
        sb2.append(',');
        return l.c.k(sb2, this.f23874b, ')');
    }
}
