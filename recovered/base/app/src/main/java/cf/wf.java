package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class wf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f5209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5212h;

    public wf(String recipe, String originalSha256, String resultSha256, String originalBackup, List list, boolean z2, int i4, boolean z8) {
        kotlin.jvm.internal.m.f(recipe, "recipe");
        kotlin.jvm.internal.m.f(originalSha256, "originalSha256");
        kotlin.jvm.internal.m.f(resultSha256, "resultSha256");
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        this.f5205a = recipe;
        this.f5206b = originalSha256;
        this.f5207c = resultSha256;
        this.f5208d = originalBackup;
        this.f5209e = list;
        this.f5210f = z2;
        this.f5211g = i4;
        this.f5212h = z8;
    }

    public static wf a(wf wfVar) {
        String recipe = wfVar.f5205a;
        String originalSha256 = wfVar.f5206b;
        String resultSha256 = wfVar.f5207c;
        String originalBackup = wfVar.f5208d;
        List classPatches = wfVar.f5209e;
        boolean z2 = wfVar.f5210f;
        wfVar.getClass();
        kotlin.jvm.internal.m.f(recipe, "recipe");
        kotlin.jvm.internal.m.f(originalSha256, "originalSha256");
        kotlin.jvm.internal.m.f(resultSha256, "resultSha256");
        kotlin.jvm.internal.m.f(originalBackup, "originalBackup");
        kotlin.jvm.internal.m.f(classPatches, "classPatches");
        return new wf(recipe, originalSha256, resultSha256, originalBackup, classPatches, z2, 0, true);
    }

    public final List b() {
        return this.f5209e;
    }

    public final String c() {
        return this.f5208d;
    }

    public final String d() {
        return this.f5206b;
    }

    public final boolean e() {
        return this.f5210f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf)) {
            return false;
        }
        wf wfVar = (wf) obj;
        return kotlin.jvm.internal.m.a(this.f5205a, wfVar.f5205a) && kotlin.jvm.internal.m.a(this.f5206b, wfVar.f5206b) && kotlin.jvm.internal.m.a(this.f5207c, wfVar.f5207c) && kotlin.jvm.internal.m.a(this.f5208d, wfVar.f5208d) && kotlin.jvm.internal.m.a(this.f5209e, wfVar.f5209e) && this.f5210f == wfVar.f5210f && this.f5211g == wfVar.f5211g && this.f5212h == wfVar.f5212h;
    }

    public final String f() {
        return this.f5205a;
    }

    public final String g() {
        return this.f5207c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5212h) + com.google.android.recaptcha.internal.a.u(this.f5211g, s.f0.f(com.google.android.recaptcha.internal.a.e(this.f5209e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5205a.hashCode() * 31, 31, this.f5206b), 31, this.f5207c), 31, this.f5208d), 31), 31, this.f5210f), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Evidence(recipe=");
        sb2.append(this.f5205a);
        sb2.append(", originalSha256=");
        sb2.append(this.f5206b);
        sb2.append(", resultSha256=");
        sb2.append(this.f5207c);
        sb2.append(", originalBackup=");
        sb2.append(this.f5208d);
        sb2.append(", classPatches=");
        sb2.append(this.f5209e);
        sb2.append(", otherEntryPayloadsUnchanged=");
        sb2.append(this.f5210f);
        sb2.append(", changedAnnotations=");
        sb2.append(this.f5211g);
        sb2.append(", bytecodeChanged=");
        return l.c.o(sb2, this.f5212h, ')');
    }
}
