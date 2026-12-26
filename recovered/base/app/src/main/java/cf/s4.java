package cf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4813e;

    public s4(Map map, List list, List list2, List list3, List list4) {
        this.f4809a = map;
        this.f4810b = list;
        this.f4811c = list2;
        this.f4812d = list3;
        this.f4813e = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return kotlin.jvm.internal.m.a(this.f4809a, s4Var.f4809a) && kotlin.jvm.internal.m.a(this.f4810b, s4Var.f4810b) && kotlin.jvm.internal.m.a(this.f4811c, s4Var.f4811c) && kotlin.jvm.internal.m.a(this.f4812d, s4Var.f4812d) && kotlin.jvm.internal.m.a(this.f4813e, s4Var.f4813e);
    }

    public final int hashCode() {
        return this.f4813e.hashCode() + com.google.android.recaptcha.internal.a.e(this.f4812d, com.google.android.recaptcha.internal.a.e(this.f4811c, com.google.android.recaptcha.internal.a.e(this.f4810b, this.f4809a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Origin(rootProvided=" + this.f4809a + ", rootRequired=" + this.f4810b + ", components=" + this.f4811c + ", libraries=" + this.f4812d + ", rootConditional=" + this.f4813e + ')';
    }
}
