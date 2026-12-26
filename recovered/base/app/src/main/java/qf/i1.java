package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f30705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f30707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f30709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f30710f;

    public /* synthetic */ i1(h1 h1Var, String str, Boolean bool, int i4) {
        this(h1Var, str, (i4 & 4) != 0 ? null : bool, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.m.a(this.f30705a, i1Var.f30705a) && kotlin.jvm.internal.m.a(this.f30706b, i1Var.f30706b) && kotlin.jvm.internal.m.a(this.f30707c, i1Var.f30707c) && kotlin.jvm.internal.m.a(this.f30708d, i1Var.f30708d) && kotlin.jvm.internal.m.a(this.f30709e, i1Var.f30709e) && kotlin.jvm.internal.m.a(this.f30710f, i1Var.f30710f);
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(this.f30705a.hashCode() * 31, 31, this.f30706b);
        Boolean bool = this.f30707c;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f30708d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.f30709e;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f30710f;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        return "PlanTapTrace(decision=" + this.f30705a + ", reason=" + this.f30706b + ", own=" + this.f30707c + ", period=" + this.f30708d + ", localAck=" + this.f30709e + ", serverAck=" + this.f30710f + ')';
    }

    public i1(h1 h1Var, String str, Boolean bool, String str2, Boolean bool2, Boolean bool3) {
        this.f30705a = h1Var;
        this.f30706b = str;
        this.f30707c = bool;
        this.f30708d = str2;
        this.f30709e = bool2;
        this.f30710f = bool3;
    }
}
