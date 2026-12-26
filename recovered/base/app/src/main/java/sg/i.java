package sg;

import cf.a5;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f32197a;

    public i(String pattern) {
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        this.f32197a = patternCompile;
    }

    public static rg.b c(i iVar, String input) {
        iVar.getClass();
        kotlin.jvm.internal.m.f(input, "input");
        if (input.length() >= 0) {
            return new rg.b(new qf.h(2, iVar, input), h.f32196a);
        }
        StringBuilder sbD = x8.b.d("Start index out of bounds: ", 0, ", input length: ");
        sbD.append(input.length());
        throw new IndexOutOfBoundsException(sbD.toString());
    }

    public final boolean a(String input) {
        kotlin.jvm.internal.m.f(input, "input");
        return this.f32197a.matcher(input).find();
    }

    public final g b(CharSequence input) {
        kotlin.jvm.internal.m.f(input, "input");
        Matcher matcher = this.f32197a.matcher(input);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        return a5.b(matcher, 0, input);
    }

    public final g d(String input) {
        kotlin.jvm.internal.m.f(input, "input");
        Matcher matcher = this.f32197a.matcher(input);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new g(matcher, input);
        }
        return null;
    }

    public final boolean e(CharSequence input) {
        kotlin.jvm.internal.m.f(input, "input");
        return this.f32197a.matcher(input).matches();
    }

    public final String f(String input, String replacement) {
        kotlin.jvm.internal.m.f(input, "input");
        kotlin.jvm.internal.m.f(replacement, "replacement");
        String strReplaceAll = this.f32197a.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String g(String input, kg.c cVar) {
        kotlin.jvm.internal.m.f(input, "input");
        g gVarB = b(input);
        if (gVarB == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i4 = 0;
        do {
            sb2.append((CharSequence) input, i4, gVarB.b().f29947a);
            sb2.append((CharSequence) cVar.invoke(gVarB));
            i4 = gVarB.b().f29948b + 1;
            gVarB = gVarB.d();
            if (i4 >= length) {
                break;
            }
        } while (gVarB != null);
        if (i4 < length) {
            sb2.append((CharSequence) input, i4, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final String toString() {
        String string = this.f32197a.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public i(String str, int i4) {
        j jVar = j.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile(str, 66);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        this.f32197a = patternCompile;
    }

    public i(Set set) {
        Iterator it = set.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 |= ((j) ((d) it.next())).f32201a;
        }
        Pattern patternCompile = Pattern.compile("<service\\b[^>]*>(.*?)</service>", (i4 & 2) != 0 ? i4 | 64 : i4);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        this.f32197a = patternCompile;
    }
}
