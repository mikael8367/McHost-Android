package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f4186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f4187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4189d;

    public l0(k0 k0Var, h0 h0Var, List list, String str) {
        this.f4186a = k0Var;
        this.f4187b = h0Var;
        this.f4188c = list;
        this.f4189d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.m.a(this.f4186a, l0Var.f4186a) && kotlin.jvm.internal.m.a(this.f4187b, l0Var.f4187b) && kotlin.jvm.internal.m.a(this.f4188c, l0Var.f4188c) && kotlin.jvm.internal.m.a(this.f4189d, l0Var.f4189d);
    }

    public final int hashCode() {
        int iHashCode = this.f4186a.hashCode() * 31;
        h0 h0Var = this.f4187b;
        int iE = com.google.android.recaptcha.internal.a.e(this.f4188c, (iHashCode + (h0Var == null ? 0 : h0Var.hashCode())) * 31, 31);
        String str = this.f4189d;
        return iE + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CfPluginDetail(mod=");
        sb2.append(this.f4186a);
        sb2.append(", file=");
        sb2.append(this.f4187b);
        sb2.append(", required=");
        sb2.append(this.f4188c);
        sb2.append(", reason=");
        return l.c.m(sb2, this.f4189d, ')');
    }
}
