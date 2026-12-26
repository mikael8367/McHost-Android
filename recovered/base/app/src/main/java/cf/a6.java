package cf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f3206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f3207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3210e;

    public a6(Set set, Set set2, String str, int i4, String str2) {
        this.f3206a = set;
        this.f3207b = set2;
        this.f3208c = str;
        this.f3209d = i4;
        this.f3210e = str2;
    }

    public final Set a() {
        return this.f3207b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6)) {
            return false;
        }
        a6 a6Var = (a6) obj;
        return kotlin.jvm.internal.m.a(this.f3206a, a6Var.f3206a) && kotlin.jvm.internal.m.a(this.f3207b, a6Var.f3207b) && kotlin.jvm.internal.m.a(this.f3208c, a6Var.f3208c) && this.f3209d == a6Var.f3209d && kotlin.jvm.internal.m.a(this.f3210e, a6Var.f3210e);
    }

    public final int hashCode() {
        return this.f3210e.hashCode() + com.google.android.recaptcha.internal.a.u(this.f3209d, com.google.android.recaptcha.internal.a.d((this.f3207b.hashCode() + (this.f3206a.hashCode() * 31)) * 31, 31, this.f3208c), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FabricProof(required=");
        sb2.append(this.f3206a);
        sb2.append(", provided=");
        sb2.append(this.f3207b);
        sb2.append(", environment=");
        sb2.append(this.f3208c);
        sb2.append(", schema=");
        sb2.append(this.f3209d);
        sb2.append(", dependencyKey=");
        return l.c.m(sb2, this.f3210e, ')');
    }
}
