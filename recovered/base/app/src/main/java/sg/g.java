package sg;

import cf.a5;
import cf.l3;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f32193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f32194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f32195c;

    public g(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.m.f(input, "input");
        this.f32193a = matcher;
        this.f32194b = input;
    }

    public final List a() {
        if (this.f32195c == null) {
            this.f32195c = new f(this);
        }
        f fVar = this.f32195c;
        kotlin.jvm.internal.m.c(fVar);
        return fVar;
    }

    public final pg.g b() {
        Matcher matcher = this.f32193a;
        return l3.L(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.f32193a.group();
        kotlin.jvm.internal.m.e(strGroup, "group(...)");
        return strGroup;
    }

    public final g d() {
        Matcher matcher = this.f32193a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f32194b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
        return a5.b(matcher2, iEnd, charSequence);
    }
}
