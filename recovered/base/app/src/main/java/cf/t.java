package cf;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4874a = wf.l.W(new String[]{"bedrock_server", "bedrock_server.exe"});

    public static boolean a(String str) {
        Locale locale = Locale.US;
        return f4874a.contains(x8.b.c(locale, "US", str, locale, "toLowerCase(...)"));
    }

    public static String b(g gVar) {
        String str;
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            str = "Bedrock Linux x86_64 server detected.";
        } else if (iOrdinal == 1) {
            str = "Bedrock ARM64 server binary detected.";
        } else if (iOrdinal == 2) {
            str = "Bedrock Linux native server detected.";
        } else if (iOrdinal == 3) {
            str = "Bedrock Windows x86_64 server detected.";
        } else if (iOrdinal == 4) {
            str = "Bedrock Windows native server detected.";
        } else {
            if (iOrdinal != 5) {
                throw new bb.m(false);
            }
            str = "Bedrock Dedicated Server detected.";
        }
        return l.c.i(str, " Official Bedrock Dedicated Server is a native Windows/Ubuntu binary, not a Java JAR. ", gVar.f3736a ? "McHost still needs a separate Bedrock launcher before this can be started." : "McHost on Android ARM64 cannot run it without a separate x86_64 Linux emulation layer such as proot/qemu, which is not included.");
    }
}
