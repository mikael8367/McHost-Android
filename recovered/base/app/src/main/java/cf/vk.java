package cf;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5127e;

    public vk(int i4, int i10, String serverId, String minecraft, String jarSha256) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(jarSha256, "jarSha256");
        this.f5123a = serverId;
        this.f5124b = minecraft;
        this.f5125c = i4;
        this.f5126d = i10;
        this.f5127e = jarSha256;
    }

    public final void a() {
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9-]{1,64}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String input = this.f5123a;
        kotlin.jvm.internal.m.f(input, "input");
        if (!patternCompile.matcher(input).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Pattern patternCompile2 = Pattern.compile("[0-9][A-Za-z0-9.\\-]{0,31}");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        String input2 = this.f5124b;
        kotlin.jvm.internal.m.f(input2, "input");
        if (!patternCompile2.matcher(input2).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f5125c <= 0 || !wf.l.W(new Integer[]{17, 21, 25}).contains(Integer.valueOf(this.f5126d))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Pattern patternCompile3 = Pattern.compile("[a-fA-F0-9]{64}");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String input3 = this.f5127e;
        kotlin.jvm.internal.m.f(input3, "input");
        if (!patternCompile3.matcher(input3).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk)) {
            return false;
        }
        vk vkVar = (vk) obj;
        return kotlin.jvm.internal.m.a(this.f5123a, vkVar.f5123a) && kotlin.jvm.internal.m.a(this.f5124b, vkVar.f5124b) && this.f5125c == vkVar.f5125c && this.f5126d == vkVar.f5126d && kotlin.jvm.internal.m.a(this.f5127e, vkVar.f5127e);
    }

    public final int hashCode() {
        return this.f5127e.hashCode() + com.google.android.recaptcha.internal.a.u(this.f5126d, com.google.android.recaptcha.internal.a.u(this.f5125c, com.google.android.recaptcha.internal.a.d(this.f5123a.hashCode() * 31, 31, this.f5124b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Origin(serverId=");
        sb2.append(this.f5123a);
        sb2.append(", minecraft=");
        sb2.append(this.f5124b);
        sb2.append(", paperBuild=");
        sb2.append(this.f5125c);
        sb2.append(", javaVersion=");
        sb2.append(this.f5126d);
        sb2.append(", jarSha256=");
        return l.c.m(sb2, this.f5127e, ')');
    }
}
