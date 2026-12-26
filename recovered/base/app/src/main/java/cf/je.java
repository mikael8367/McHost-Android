package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4066b;

    public je(int i4, List hits) {
        kotlin.jvm.internal.m.f(hits, "hits");
        this.f4065a = hits;
        this.f4066b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je)) {
            return false;
        }
        je jeVar = (je) obj;
        return kotlin.jvm.internal.m.a(this.f4065a, jeVar.f4065a) && this.f4066b == jeVar.f4066b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4066b) + (this.f4065a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PluginPage(hits=");
        sb2.append(this.f4065a);
        sb2.append(", total=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f4066b, ')');
    }
}
