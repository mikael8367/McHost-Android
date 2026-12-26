package gf;

import cf.u8;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22287a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f22288b = new LinkedHashMap();

    public static String a(cf.c0 c0Var, u8 u8Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(u8Var);
        sb2.append('|');
        String lowerCase = sg.k.V0(c0Var.f3338a).toString().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        sb2.append(lowerCase);
        sb2.append('|');
        sb2.append(c0Var.f3341d);
        sb2.append('|');
        sb2.append(c0Var.f3342e);
        sb2.append('|');
        sb2.append(c0Var.f3343f);
        sb2.append('|');
        sb2.append(c0Var.f3339b);
        sb2.append('|');
        sb2.append(c0Var.f3340c);
        sb2.append('|');
        sb2.append(c0Var.f3344g);
        return sb2.toString();
    }
}
