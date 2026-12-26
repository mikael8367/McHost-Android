package sg;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f32172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f32173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f32174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Charset f32175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Charset f32176e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
        f32172a = charsetForName;
        kotlin.jvm.internal.m.e(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.m.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.m.e(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.m.e(charsetForName2, "forName(...)");
        f32173b = charsetForName2;
        Charset charsetForName3 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.m.e(charsetForName3, "forName(...)");
        f32174c = charsetForName3;
    }
}
