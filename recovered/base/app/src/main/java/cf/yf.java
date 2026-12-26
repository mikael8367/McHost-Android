package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f5367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5370h;

    public yf(String recipe, long j, String str, List list, Integer num, int i4) {
        num = (i4 & 16) != 0 ? null : num;
        boolean z2 = (i4 & 32) == 0;
        boolean z8 = (i4 & 64) == 0;
        boolean z10 = (i4 & 128) == 0;
        kotlin.jvm.internal.m.f(recipe, "recipe");
        this.f5363a = recipe;
        this.f5364b = j;
        this.f5365c = str;
        this.f5366d = list;
        this.f5367e = num;
        this.f5368f = z2;
        this.f5369g = z8;
        this.f5370h = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf)) {
            return false;
        }
        yf yfVar = (yf) obj;
        return kotlin.jvm.internal.m.a(this.f5363a, yfVar.f5363a) && this.f5364b == yfVar.f5364b && kotlin.jvm.internal.m.a(this.f5365c, yfVar.f5365c) && kotlin.jvm.internal.m.a(this.f5366d, yfVar.f5366d) && kotlin.jvm.internal.m.a(this.f5367e, yfVar.f5367e) && this.f5368f == yfVar.f5368f && this.f5369g == yfVar.f5369g && this.f5370h == yfVar.f5370h;
    }

    public final int hashCode() {
        int iE = com.google.android.recaptcha.internal.a.e(this.f5366d, com.google.android.recaptcha.internal.a.d(s.f0.g(this.f5363a.hashCode() * 31, this.f5364b, 31), 31, this.f5365c), 31);
        Integer num = this.f5367e;
        return Boolean.hashCode(this.f5370h) + s.f0.f(s.f0.f((iE + (num == null ? 0 : num.hashCode())) * 31, 31, this.f5368f), 31, this.f5369g);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rule(recipe=");
        sb2.append(this.f5363a);
        sb2.append(", bytes=");
        sb2.append(this.f5364b);
        sb2.append(", jarHash=");
        sb2.append(this.f5365c);
        sb2.append(", patches=");
        sb2.append(this.f5366d);
        sb2.append(", changedAnnotations=");
        sb2.append(this.f5367e);
        sb2.append(", reviewedMethodReference=");
        sb2.append(this.f5368f);
        sb2.append(", reviewedPluginSideMetadata=");
        sb2.append(this.f5369g);
        sb2.append(", reviewedNeoClientMetadata=");
        return l.c.o(sb2, this.f5370h, ')');
    }
}
