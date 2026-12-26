package df;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f19846a = new sg.i("^\\[[0-9]{2}:[0-9]{2}:[0-9]{2} INFO]: ");

    public static String a(String line) {
        kotlin.jvm.internal.m.f(line, "line");
        if (line.length() > 8192) {
            return null;
        }
        for (int i4 = 0; i4 < line.length(); i4++) {
            char cCharAt = line.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == 0) {
                return null;
            }
        }
        if (sg.k.e0(line, "[USER]", false) || sg.k.e0(line, " > ", false)) {
            return null;
        }
        Pattern patternCompile = Pattern.compile("\u001b\\[[0-9;]*[A-Za-z]");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(line).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        if (!sg.k.e0(strReplaceAll, "[Server thread/INFO]", false) && !f19846a.a(strReplaceAll)) {
            return null;
        }
        String string = sg.k.V0(sg.k.O0(strReplaceAll, "]:")).toString();
        int iHashCode = string.hashCode();
        if (iHashCode == -1369259464) {
            if (string.equals("commands.save.success")) {
                return "SAVE_TRANSLATION_KEY";
            }
            return null;
        }
        if (iHashCode == -1101735671) {
            if (string.equals("System chat: Saved the game")) {
                return "SYSTEM_CHAT_SAVE_COMPLETE";
            }
            return null;
        }
        if (iHashCode == 398835674 && string.equals("Saved the game")) {
            return "SAVE_COMPLETE";
        }
        return null;
    }
}
