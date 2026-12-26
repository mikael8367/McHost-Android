package x1;

import android.content.res.Resources;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f35309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35310b;

    public b(Resources.Theme theme, int i4) {
        this.f35309a = theme;
        this.f35310b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return m.a(this.f35309a, bVar.f35309a) && this.f35310b == bVar.f35310b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35310b) + (this.f35309a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Key(theme=");
        sb2.append(this.f35309a);
        sb2.append(", id=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f35310b, ')');
    }
}
