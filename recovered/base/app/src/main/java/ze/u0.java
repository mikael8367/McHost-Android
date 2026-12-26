package ze;

import android.content.Context;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f37491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37493g;

    public u0(int i4, String str, int i10, String str2, t0 t0Var, int i11) {
        t0Var = (i11 & 16) != 0 ? t0.f37462a : t0Var;
        boolean z2 = (i11 & 32) == 0;
        boolean z8 = (i11 & 64) == 0;
        this.f37487a = i4;
        this.f37488b = str;
        this.f37489c = i10;
        this.f37490d = str2;
        this.f37491e = t0Var;
        this.f37492f = z2;
        this.f37493g = z8;
    }

    public final String a(int i4) {
        Object objI;
        num = null;
        Integer num = null;
        if (this.f37493g) {
            int i10 = this.f37489c;
            String str = this.f37490d;
            Integer numValueOf = Integer.valueOf(i4);
            if (i4 >= 0 && i4 < 6) {
                num = numValueOf;
            }
            return qf.c.b(new Object[]{Integer.valueOf(num != null ? num.intValue() : 5)}, i10, str);
        }
        int i11 = this.f37489c;
        String fallback = this.f37490d;
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = qf.c.f30553c;
        if (context == null) {
            return fallback;
        }
        try {
            objI = context.getString(i11);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        String str2 = (String) (objI instanceof vf.h ? null : objI);
        return str2 == null ? fallback : str2;
    }

    public final String b() {
        Object objI;
        int i4 = this.f37487a;
        String fallback = this.f37488b;
        kotlin.jvm.internal.m.f(fallback, "fallback");
        Context context = qf.c.f30553c;
        if (context == null) {
            return fallback;
        }
        try {
            objI = context.getString(i4);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        return str == null ? fallback : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f37487a == u0Var.f37487a && kotlin.jvm.internal.m.a(this.f37488b, u0Var.f37488b) && this.f37489c == u0Var.f37489c && kotlin.jvm.internal.m.a(this.f37490d, u0Var.f37490d) && this.f37491e == u0Var.f37491e && this.f37492f == u0Var.f37492f && this.f37493g == u0Var.f37493g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37493g) + s.f0.f((this.f37491e.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.f37489c, com.google.android.recaptcha.internal.a.d(Integer.hashCode(this.f37487a) * 31, 31, this.f37488b), 31), 31, this.f37490d)) * 31, 31, this.f37492f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Text(titleId=");
        sb2.append(this.f37487a);
        sb2.append(", title=");
        sb2.append(this.f37488b);
        sb2.append(", bodyId=");
        sb2.append(this.f37489c);
        sb2.append(", body=");
        sb2.append(this.f37490d);
        sb2.append(", action=");
        sb2.append(this.f37491e);
        sb2.append(", error=");
        sb2.append(this.f37492f);
        sb2.append(", percent=");
        return l.c.o(sb2, this.f37493g, ')');
    }
}
