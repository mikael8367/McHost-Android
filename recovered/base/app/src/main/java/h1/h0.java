package h1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends j0 implements Iterable, lg.a {
    public final float C;
    public final float D;
    public final List E;
    public final List F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f22986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22989f;

    public h0(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, ArrayList arrayList) {
        this.f22984a = str;
        this.f22985b = f10;
        this.f22986c = f11;
        this.f22987d = f12;
        this.f22988e = f13;
        this.f22989f = f14;
        this.C = f15;
        this.D = f16;
        this.E = list;
        this.F = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h0)) {
            h0 h0Var = (h0) obj;
            return kotlin.jvm.internal.m.a(this.f22984a, h0Var.f22984a) && this.f22985b == h0Var.f22985b && this.f22986c == h0Var.f22986c && this.f22987d == h0Var.f22987d && this.f22988e == h0Var.f22988e && this.f22989f == h0Var.f22989f && this.C == h0Var.C && this.D == h0Var.D && kotlin.jvm.internal.m.a(this.E, h0Var.E) && kotlin.jvm.internal.m.a(this.F, h0Var.F);
        }
        return false;
    }

    public final int hashCode() {
        return this.F.hashCode() + com.google.android.recaptcha.internal.a.e(this.E, s.f0.d(this.D, s.f0.d(this.C, s.f0.d(this.f22989f, s.f0.d(this.f22988e, s.f0.d(this.f22987d, s.f0.d(this.f22986c, s.f0.d(this.f22985b, this.f22984a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g0(this);
    }
}
