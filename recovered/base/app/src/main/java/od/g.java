package od;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f28632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f28633b;

    static {
        String strName = Charset.defaultCharset().name();
        f28632a = strName;
        f28633b = "SJIS".equalsIgnoreCase(strName) || "EUC_JP".equalsIgnoreCase(strName);
    }
}
