package cf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e5 f4741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4744d;

    public r4(e5 e5Var, Map map, List list, List list2) {
        this.f4741a = e5Var;
        this.f4742b = map;
        this.f4743c = list;
        this.f4744d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return kotlin.jvm.internal.m.a(this.f4741a, r4Var.f4741a) && kotlin.jvm.internal.m.a(this.f4742b, r4Var.f4742b) && kotlin.jvm.internal.m.a(this.f4743c, r4Var.f4743c) && kotlin.jvm.internal.m.a(this.f4744d, r4Var.f4744d);
    }

    public final int hashCode() {
        return this.f4744d.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4743c, l.c.c(this.f4741a.hashCode() * 31, 31, this.f4742b), 31);
    }

    public final String toString() {
        return "Component(library=" + this.f4741a + ", provided=" + this.f4742b + ", required=" + this.f4743c + ", conditional=" + this.f4744d + ')';
    }
}
