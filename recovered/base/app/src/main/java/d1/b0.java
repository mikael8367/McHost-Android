package d1;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f19290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19292e;

    public b0(List list, long j, long j10) {
        this.f19290c = list;
        this.f19291d = j;
        this.f19292e = j10;
    }

    @Override // d1.k0
    public final Shader b(long j) {
        long j10 = this.f19291d;
        float fD = c1.c.d(j10) == Float.POSITIVE_INFINITY ? c1.f.d(j) : c1.c.d(j10);
        float fB = c1.c.e(j10) == Float.POSITIVE_INFINITY ? c1.f.b(j) : c1.c.e(j10);
        long j11 = this.f19292e;
        float fD2 = c1.c.d(j11) == Float.POSITIVE_INFINITY ? c1.f.d(j) : c1.c.d(j11);
        float fB2 = c1.c.e(j11) == Float.POSITIVE_INFINITY ? c1.f.b(j) : c1.c.e(j11);
        long jA = d9.a.a(fD, fB);
        long jA2 = d9.a.a(fD2, fB2);
        List list = this.f19290c;
        if (list.size() < 2) {
            throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
        }
        float fD3 = c1.c.d(jA);
        float fE = c1.c.e(jA);
        float fD4 = c1.c.d(jA2);
        float fE2 = c1.c.e(jA2);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = h0.u(((u) list.get(i4)).f19351a);
        }
        return new LinearGradient(fD3, fE, fD4, fE2, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.m.a(this.f19290c, b0Var.f19290c) && c1.c.b(this.f19291d, b0Var.f19291d) && c1.c.b(this.f19292e, b0Var.f19292e);
    }

    public final int hashCode() {
        int iHashCode = this.f19290c.hashCode() * 961;
        int i4 = c1.c.f2939e;
        return Integer.hashCode(0) + s.f0.g(s.f0.g(iHashCode, this.f19291d, 31), this.f19292e, 31);
    }

    public final String toString() {
        String str;
        long j = this.f19291d;
        String str2 = "";
        if (d9.a.m(j)) {
            str = "start=" + ((Object) c1.c.i(j)) + ", ";
        } else {
            str = "";
        }
        long j10 = this.f19292e;
        if (d9.a.m(j10)) {
            str2 = "end=" + ((Object) c1.c.i(j10)) + ", ";
        }
        return "LinearGradient(colors=" + this.f19290c + ", stops=null, " + str + str2 + "tileMode=" + ((Object) "Clamp") + ')';
    }
}
