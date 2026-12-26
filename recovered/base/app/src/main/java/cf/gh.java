package cf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3820f;

    public gh(String recipe, String originalSha256, String resultSha256, String originalBackup, ArrayList arrayList, boolean z2) {
        kotlin.jvm.internal.m.f(recipe, "recipe");
        kotlin.jvm.internal.m.f(originalSha256, "originalSha256");
        kotlin.jvm.internal.m.f(resultSha256, "resultSha256");
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f3815a = recipe;
        this.f3816b = originalSha256;
        this.f3817c = resultSha256;
        this.f3818d = originalBackup;
        this.f3819e = arrayList;
        this.f3820f = z2;
    }

    public final List a() {
        return this.f3819e;
    }

    public final String b() {
        return this.f3818d;
    }

    public final String c() {
        return this.f3816b;
    }

    public final boolean d() {
        return this.f3820f;
    }

    public final String e() {
        return this.f3815a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh)) {
            return false;
        }
        gh ghVar = (gh) obj;
        return kotlin.jvm.internal.m.a(this.f3815a, ghVar.f3815a) && kotlin.jvm.internal.m.a(this.f3816b, ghVar.f3816b) && kotlin.jvm.internal.m.a(this.f3817c, ghVar.f3817c) && kotlin.jvm.internal.m.a(this.f3818d, ghVar.f3818d) && this.f3819e.equals(ghVar.f3819e) && this.f3820f == ghVar.f3820f;
    }

    public final String f() {
        return this.f3817c;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + com.google.android.recaptcha.internal.a.u(0, com.google.android.recaptcha.internal.a.u(0, s.f0.f((this.f3819e.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3815a.hashCode() * 31, 31, this.f3816b), 31, this.f3817c), 31, this.f3818d)) * 31, 31, this.f3820f), 31), 31);
    }

    public final String toString() {
        return "Evidence(recipe=" + this.f3815a + ", originalSha256=" + this.f3816b + ", resultSha256=" + this.f3817c + ", originalBackup=" + this.f3818d + ", changedEntries=" + this.f3819e + ", otherEntryPayloadsUnchanged=" + this.f3820f + ", changedClasses=0, changedAnnotations=0, bytecodeChanged=false)";
    }
}
