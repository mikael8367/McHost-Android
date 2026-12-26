package df;

import cf.pi;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pi f20110d;

    public p1(List args, String description, boolean z2, pi piVar) {
        kotlin.jvm.internal.m.f(args, "args");
        kotlin.jvm.internal.m.f(description, "description");
        this.f20107a = args;
        this.f20108b = description;
        this.f20109c = z2;
        this.f20110d = piVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return kotlin.jvm.internal.m.a(this.f20107a, p1Var.f20107a) && kotlin.jvm.internal.m.a(this.f20108b, p1Var.f20108b) && this.f20109c == p1Var.f20109c && kotlin.jvm.internal.m.a(this.f20110d, p1Var.f20110d);
    }

    public final int hashCode() {
        int iF = s.f0.f(com.google.android.recaptcha.internal.a.d(this.f20107a.hashCode() * 31, 31, this.f20108b), 31, this.f20109c);
        pi piVar = this.f20110d;
        return iF + (piVar == null ? 0 : piVar.hashCode());
    }

    public final String toString() {
        return "LaunchTarget(args=" + this.f20107a + ", description=" + this.f20108b + ", heavyServer=" + this.f20109c + ", profile=" + this.f20110d + ')';
    }
}
