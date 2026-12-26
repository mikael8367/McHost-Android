package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f6823a = Pattern.compile("\\{([^}]*)\\}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f6824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f6825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f6826d;

    static {
        String str = zr0.f15760a;
        Locale locale = Locale.US;
        f6824b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f6825c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f6826d = Pattern.compile("\\\\an(\\d+)");
    }
}
