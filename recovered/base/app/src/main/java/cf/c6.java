package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q7 f3367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pi f3371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3374h;

    public c6(q7 q7Var, String str, String str2, String str3, pi piVar, List list, List list2, List list3) {
        this.f3367a = q7Var;
        this.f3368b = str;
        this.f3369c = str2;
        this.f3370d = str3;
        this.f3371e = piVar;
        this.f3372f = list;
        this.f3373g = list2;
        this.f3374h = list3;
    }

    public final String a() {
        return this.f3370d;
    }

    public final q7 b() {
        return this.f3367a;
    }

    public final String c() {
        return this.f3368b;
    }

    public final pi d() {
        return this.f3371e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return this.f3367a == c6Var.f3367a && kotlin.jvm.internal.m.a(this.f3368b, c6Var.f3368b) && kotlin.jvm.internal.m.a(this.f3369c, c6Var.f3369c) && kotlin.jvm.internal.m.a(this.f3370d, c6Var.f3370d) && kotlin.jvm.internal.m.a(this.f3371e, c6Var.f3371e) && this.f3372f.equals(c6Var.f3372f) && this.f3373g.equals(c6Var.f3373g) && this.f3374h.equals(c6Var.f3374h);
    }

    public final int hashCode() {
        int iHashCode = this.f3367a.hashCode() * 31;
        String str = this.f3368b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3369c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3370d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        pi piVar = this.f3371e;
        return this.f3374h.hashCode() + com.google.android.recaptcha.internal.a.e(this.f3373g, com.google.android.recaptcha.internal.a.e(this.f3372f, (iHashCode4 + (piVar != null ? piVar.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        return "ModpackAnalysis(loader=" + this.f3367a + ", minecraft=" + this.f3368b + ", loaderVersion=" + this.f3369c + ", adapterId=" + this.f3370d + ", profile=" + this.f3371e + ", nativeArtifacts=" + this.f3372f + ", indicators=" + this.f3373g + ", issues=" + this.f3374h + ')';
    }
}
