package cf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3634i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3635k;

    public eg(String recipe, String originalSha256, String resultSha256, String originalBackup, String classPath, String originalClassSha256, String patchClassSha256, ArrayList arrayList, boolean z2, int i4, boolean z8) {
        kotlin.jvm.internal.m.f(recipe, "recipe");
        kotlin.jvm.internal.m.f(originalSha256, "originalSha256");
        kotlin.jvm.internal.m.f(resultSha256, "resultSha256");
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        kotlin.jvm.internal.m.f(classPath, "classPath");
        kotlin.jvm.internal.m.f(originalClassSha256, "originalClassSha256");
        kotlin.jvm.internal.m.f(patchClassSha256, "patchClassSha256");
        this.f3626a = recipe;
        this.f3627b = originalSha256;
        this.f3628c = resultSha256;
        this.f3629d = originalBackup;
        this.f3630e = classPath;
        this.f3631f = originalClassSha256;
        this.f3632g = patchClassSha256;
        this.f3633h = arrayList;
        this.f3634i = z2;
        this.j = i4;
        this.f3635k = z8;
    }

    public final boolean a() {
        return this.f3635k;
    }

    public final int b() {
        return this.j;
    }

    public final List c() {
        return this.f3633h;
    }

    public final String d() {
        return this.f3630e;
    }

    public final String e() {
        return this.f3629d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg)) {
            return false;
        }
        eg egVar = (eg) obj;
        return kotlin.jvm.internal.m.a(this.f3626a, egVar.f3626a) && kotlin.jvm.internal.m.a(this.f3627b, egVar.f3627b) && kotlin.jvm.internal.m.a(this.f3628c, egVar.f3628c) && kotlin.jvm.internal.m.a(this.f3629d, egVar.f3629d) && kotlin.jvm.internal.m.a(this.f3630e, egVar.f3630e) && kotlin.jvm.internal.m.a(this.f3631f, egVar.f3631f) && kotlin.jvm.internal.m.a(this.f3632g, egVar.f3632g) && this.f3633h.equals(egVar.f3633h) && this.f3634i == egVar.f3634i && this.j == egVar.j && this.f3635k == egVar.f3635k;
    }

    public final String f() {
        return this.f3631f;
    }

    public final String g() {
        return this.f3627b;
    }

    public final boolean h() {
        return this.f3634i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3635k) + com.google.android.recaptcha.internal.a.u(this.j, s.f0.f((this.f3633h.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f3626a.hashCode() * 31, 31, this.f3627b), 31, this.f3628c), 31, this.f3629d), 31, this.f3630e), 31, this.f3631f), 31, this.f3632g)) * 31, 31, this.f3634i), 31);
    }

    public final String i() {
        return this.f3632g;
    }

    public final String j() {
        return this.f3626a;
    }

    public final String k() {
        return this.f3628c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=");
        sb2.append(this.f3626a);
        sb2.append(", originalSha256=");
        sb2.append(this.f3627b);
        sb2.append(", resultSha256=");
        sb2.append(this.f3628c);
        sb2.append(", originalBackup=");
        sb2.append(this.f3629d);
        sb2.append(", classPath=");
        sb2.append(this.f3630e);
        sb2.append(", originalClassSha256=");
        sb2.append(this.f3631f);
        sb2.append(", patchClassSha256=");
        sb2.append(this.f3632g);
        sb2.append(", classPatches=");
        sb2.append(this.f3633h);
        sb2.append(", otherEntryPayloadsUnchanged=");
        sb2.append(this.f3634i);
        sb2.append(", changedAnnotations=");
        sb2.append(this.j);
        sb2.append(", bytecodeChanged=");
        return l.c.o(sb2, this.f3635k, ')');
    }
}
