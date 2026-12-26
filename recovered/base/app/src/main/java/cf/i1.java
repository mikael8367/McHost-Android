package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3955b;

    public i1(int i4, ArrayList arrayList) {
        this.f3954a = arrayList;
        this.f3955b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f3954a.equals(i1Var.f3954a) && this.f3955b == i1Var.f3955b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3955b) + (this.f3954a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SearchPage(mods=");
        sb2.append(this.f3954a);
        sb2.append(", total=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f3955b, ')');
    }
}
