package qf;

import java.time.LocalDate;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDate f30888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30889b;

    public o5(LocalDate localDate, int i4) {
        this.f30888a = localDate;
        this.f30889b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        return kotlin.jvm.internal.m.a(this.f30888a, o5Var.f30888a) && this.f30889b == o5Var.f30889b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30889b) + (this.f30888a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Day(date=");
        sb2.append(this.f30888a);
        sb2.append(", players=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f30889b, ')');
    }
}
