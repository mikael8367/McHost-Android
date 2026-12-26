package cf;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ji {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4083a = new sg.i("\\S*[/\\\\]\\S*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f4084b = new sg.i("[0-9a-fA-F]{8}-?[0-9a-fA-F]{4}-?[0-9a-fA-F]{4}-?[0-9a-fA-F]{4}-?[0-9a-fA-F]{12}");

    /* JADX WARN: Code duplicated, block: B:16:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0042  */
    public static String a(Exception exc) {
        String strT0;
        String strConcat;
        String message = exc.getMessage();
        if (message != null) {
            String strF = f4084b.f(f4083a.f(message, "[path]"), "[id]");
            Pattern patternCompile = Pattern.compile("\\s+");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(strF).replaceAll(" ");
            kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
            String string = sg.k.V0(strReplaceAll).toString();
            if (string != null) {
                strT0 = sg.k.T0(200, string);
            } else {
                strT0 = null;
            }
        } else {
            strT0 = null;
        }
        String simpleName = exc.getClass().getSimpleName();
        if (strT0 == null) {
            strConcat = "";
        } else {
            String str = strT0.length() > 0 ? strT0 : null;
            if (str == null || (strConcat = ": ".concat(str)) == null) {
                strConcat = "";
            }
        }
        return simpleName.concat(strConcat);
    }
}
