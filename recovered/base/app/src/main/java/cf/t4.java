package cf;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f4892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4893d;

    public t4(Map provided, List required, LinkedHashMap linkedHashMap, List conditional) {
        kotlin.jvm.internal.m.f(provided, "provided");
        kotlin.jvm.internal.m.f(required, "required");
        kotlin.jvm.internal.m.f(conditional, "conditional");
        this.f4890a = provided;
        this.f4891b = required;
        this.f4892c = linkedHashMap;
        this.f4893d = conditional;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) obj;
        return kotlin.jvm.internal.m.a(this.f4890a, t4Var.f4890a) && kotlin.jvm.internal.m.a(this.f4891b, t4Var.f4891b) && this.f4892c.equals(t4Var.f4892c) && kotlin.jvm.internal.m.a(this.f4893d, t4Var.f4893d);
    }

    public final int hashCode() {
        return this.f4893d.hashCode() + ((this.f4892c.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4891b, this.f4890a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "Selected(provided=" + this.f4890a + ", required=" + this.f4891b + ", identities=" + this.f4892c + ", conditional=" + this.f4893d + ')';
    }
}
