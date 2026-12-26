package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3179b;

    public a0(int i4, ArrayList arrayList) {
        this.f3178a = arrayList;
        this.f3179b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f3178a.equals(a0Var.f3178a) && this.f3179b == a0Var.f3179b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3179b) + (this.f3178a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CatalogPage(projects=");
        sb2.append(this.f3178a);
        sb2.append(", total=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f3179b, ')');
    }
}
