package ze;

import android.content.Context;
import android.os.Build;
import cf.a5;
import cf.n5;
import cf.th;
import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f37368a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f37369b = wf.l.W(new String[]{"INSTALL_FAILED", "DOWNLOAD_FAILED", "CHECKSUM_MISMATCH", "INVALID_ARTIFACT", "DEPENDENCY_MISSING", "JAVA_VERSION_MISMATCH", "API_MISMATCH", "NATIVE_LOAD_FAILED", "JVM_HEAP_OOM", "PORT_IN_USE", "PLUGIN_LOAD_FAILED", "PLUGIN_RUNTIME_FAILED", "MOD_LOADING_FAILED", "MIXIN_FAILED", "MODPACK_INCOMPATIBLE", "PROCESS_EXIT_UNEXPECTED", "UNCLEAN_EXIT", "NETWORK_ADDON_FAILED", "USER_REPORTED_FUNCTIONAL_FAILURE"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f37370c = new sg.i("^(?:caused by: |suppressed: |exception in thread \"[^\"]{1,60}\" )?[a-z_$][\\w$]*(?:\\.[\\w$]+)+(?:exception|error|throwable): attempted to load class \\S+ for invalid dist dedicated_server");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f37371d = th.F("device", "ramMb", "heapMb", "contentCount", "cfProject");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f37372e = th.E("stopReason");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f37373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashSet f37374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sg.i f37375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final sg.i f37376i;
    public static final sg.i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final sg.i f37377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final sg.i f37378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List f37379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final sg.i f37380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List f37381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final sg.i f37382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final sg.i f37383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final sg.i f37384r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final sg.i f37385s;

    static {
        Set setW = wf.l.W(new String[]{"SERVER_START_ATTEMPT", "SERVER_START_OBSERVED", "SERVER_RUNNING_60S", "START_CANCELLED"});
        f37373f = setW;
        f37374g = wf.d0.F(setW, "SERVER_START_ATTEMPT");
        f37375h = new sg.i("at [a-zA-Z_$][a-zA-Z0-9_.$/]{0,180}\\((?:[A-Za-z0-9_$]{1,80}\\.(?:java|kt):[0-9]{1,6}|Native Method|Unknown Source)\\)");
        f37376i = new sg.i("^\\[?[0-9]{1,2}:[0-9]{2}:[0-9]{2}(?:[.,][0-9]{1,3})?\\]? ?(?:\\[[^\\]]{0,60}\\] ?)?\\[?([A-Za-z0-9 ._#-]{0,60}?/)?(INFO|WARN|WARNING|ERROR|FATAL|SEVERE)\\]?:? ?");
        j = new sg.i("^(?:Caused by: |Suppressed: |Exception in thread \"[A-Za-z0-9 _#-]{1,60}\" )?[a-zA-Z_$][\\w$]*(?:\\.[\\w$]+)+(?:Exception|Error|Throwable)(?::.*)?$");
        f37377k = new sg.i("^#( |$)");
        f37378l = new sg.i("(?i)\\b(players?|joined|left the game|issued server command|logged in|login|lost connection|disconnect\\w*|kicked|banned|chat|whisper|said|moved|username|nick(name)?|uuid)\\b|<[^>\\s]{1,16}>|\\['[^']*'/");
        f37379m = th.F(new vf.g(new sg.i("(?i)\\b(password|passwd|secret|token|api[_-]?key|auth\\w*)\\s*[:=]\\s*\\S+"), "<secret>"), new vf.g(new sg.i("(?i)bearer\\s+\\S+"), "<secret>"), new vf.g(new sg.i("\\beyJ[\\w-]+\\.[\\w-]+\\.[\\w-]*"), "<secret>"), new vf.g(new sg.i("\\bAIza[\\w-]+"), "<secret>"), new vf.g(new sg.i("(?i)https?://\\S+"), "<url>"), new vf.g(new sg.i("[\\w.+-]+@[\\w-]+(?:\\.[\\w-]+)*\\.[a-zA-Z]{2,}"), "<email>"), new vf.g(new sg.i("(?i)\\b[0-9a-f]{8}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{12}\\b"), "<uuid>"), new vf.g(new sg.i("/?\\b(?:[0-9]{1,3}\\.){3}[0-9]{1,3}(?::[0-9]{1,5})?\\b"), "<ip>"), new vf.g(new sg.i("(?i)\\[?(?<![\\w:.])(?=[0-9a-f:]{3,}[0-9a-f])(?:[0-9a-f]{0,4}:){2,7}[0-9a-f]{0,4}(?:%\\w+)?\\]?(?::[0-9]{1,5})?"), "<ip>"), new vf.g(new sg.i("(?i)\\b[a-z]:[\\\\/]\\S*"), "<path>"), new vf.g(new sg.i("(?:/(?:home|data|storage|sdcard|mnt|Users)\\b|~/)\\S*"), "<path>"), new vf.g(new sg.i("\\b[A-Za-z0-9+/_-]{32,}={0,2}"), "<id>"));
        f37380n = new sg.i("(?i)(bearer\\s|password\\s*[:=]|secret\\s*[:=]|token\\s*[:=]|api[_-]?key\\s*[:=]|-----BEGIN|\\bAIza[\\w-]+|\\beyJ[\\w-]+\\.[\\w-]+\\.|https?://|[\\w.+-]+@[\\w.-]+\\.[a-z]{2,}|\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b|\\b(?:[0-9a-f]{1,4}:){4,7}[0-9a-f]{1,4}\\b|\\b[0-9a-f]{1,4}::(?:[0-9a-f]{1,4})?\\b|(?<![\\w:])::[0-9a-f]{1,4}\\b|\\b[0-9a-f]{8}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{4}-?[0-9a-f]{12}\\b|[a-z]:[\\\\/]|/(?:home|data|storage|sdcard)/)");
        f37381o = th.F("java.", "javax.", "android.", "kotlin.");
        f37382p = new sg.i("^\\[mixin/]: (?:Reference map '[^']*' for \\S+ could not be read\\b.*|@Mixin target \\S+ was not found\\b.*|Error loading class: \\S+ \\(java\\.lang\\.ClassNotFoundException: [^)]*\\))$");
        f37383q = new sg.i("^\\[[\\w.$]{0,120}RuntimeDistCleaner/DISTXFORM]: Attempted to load class \\S+ for invalid dist \\w+$");
        f37384r = new sg.i("\u001b\\[[0-9;]*[A-Za-z]");
        f37385s = new sg.i("[\\p{Cntrl}&&[^\t]]");
    }

    public static boolean a(String str, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12) {
        if (!sg.r.Y(str, "AUTO_", false)) {
            return true;
        }
        if (z10) {
            if (!z8) {
                if (str.equals("AUTO_V3")) {
                    return z12;
                }
                if (z2 && str.equals("AUTO_V2")) {
                    return z11;
                }
                return true;
            }
            if (str.equals("AUTO_V3") && z12) {
                return true;
            }
        }
        return false;
    }

    public static List b(Exception exc) {
        return rg.l.K(new rg.b(rg.l.J(rg.l.E(new ue.u(12), exc), 4), new p3.b(20), 4));
    }

    public static String c(String text, String str) {
        sg.e eVar;
        kotlin.jvm.internal.m.f(text, "text");
        String strU0 = sg.k.U0(32768, text);
        Locale locale = Locale.ROOT;
        String strC = x8.b.c(locale, "ROOT", strU0, locale, "toLowerCase(...)");
        if (sg.k.e0(strC, "unsupportedclassversionerror", false)) {
            return "JAVA_VERSION_MISMATCH";
        }
        if (sg.k.e0(strC, "outofmemoryerror", false)) {
            return "JVM_HEAP_OOM";
        }
        List listX0 = sg.k.x0(strC);
        Iterable iterableA = th.A(listX0);
        if (!(iterableA instanceof Collection) || !((Collection) iterableA).isEmpty()) {
            pg.f it = iterableA.iterator();
            while (it.f29952c) {
                int iNextInt = it.nextInt();
                if (sg.k.e0((CharSequence) listX0.get(iNextInt), "unsatisfiedlinkerror", false)) {
                    List listG0 = wf.m.g0(iNextInt + 1, listX0);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listG0) {
                        if (!sg.r.Y(sg.k.Z0((String) obj).toString(), "at ", false)) {
                            break;
                        }
                        arrayList.add(obj);
                    }
                    if (arrayList.isEmpty()) {
                        return "NATIVE_LOAD_FAILED";
                    }
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        if (sg.r.Y(sg.k.Z0((String) obj2).toString(), "at oshi.", false)) {
                        }
                    }
                    return "NATIVE_LOAD_FAILED";
                }
            }
        }
        if (sg.k.e0(strC, "wrong elf class", false)) {
            return "NATIVE_LOAD_FAILED";
        }
        if (sg.k.e0(strC, "unknown/missing dependency", false) || sg.k.e0(strC, "unknowndependencyexception", false) || sg.k.e0(strC, "missing plugin dependency", false) || sg.k.e0(strC, "hard_dep_no_candidate", false) || sg.k.e0(strC, "missing or unsupported mandatory dependencies", false)) {
            return "DEPENDENCY_MISSING";
        }
        if (sg.k.e0(strC, "unsupported api version", false)) {
            return "API_MISMATCH";
        }
        if (sg.k.e0(strC, "bindexception", false) || sg.k.e0(strC, "address already in use", false)) {
            return "PORT_IN_USE";
        }
        if (sg.k.e0(strC, "mixinapplyerror", false) || sg.k.e0(strC, "mixintransformererror", false) || sg.k.e0(strC, "critical injection failure", false)) {
            return "MIXIN_FAILED";
        }
        if (sg.k.e0(strC, "modresolutionexception", false) || sg.k.e0(strC, "incompatible mods found!", false) || sg.k.e0(strC, "incompatible mod set!", false)) {
            return "MODPACK_INCOMPATIBLE";
        }
        if (sg.k.e0(strC, "for invalid dist dedicated_server", false)) {
            Iterator it2 = sg.k.w0(strC).iterator();
            do {
                eVar = (sg.e) it2;
                if (eVar.hasNext()) {
                }
            } while (!f37370c.a(sg.k.V0((String) eVar.next()).toString()));
            return "MODPACK_INCOMPATIBLE";
        }
        if (sg.k.e0(strC, "modloadingexception", false) || sg.k.e0(strC, "loadingfailedexception", false) || sg.k.e0(strC, "could not execute entrypoint stage", false)) {
            return "MOD_LOADING_FAILED";
        }
        if (sg.k.e0(strC, "checksum", false) || sg.k.e0(strC, "hash mismatch", false)) {
            return "CHECKSUM_MISMATCH";
        }
        if (sg.k.e0(strC, "invalid or corrupt jarfile", false) || sg.k.e0(strC, "invalidpluginexception", false)) {
            return "INVALID_ARTIFACT";
        }
        if (sg.k.e0(strC, "sockettimeoutexception", false) || sg.k.e0(strC, "unknownhostexception", false)) {
            return "DOWNLOAD_FAILED";
        }
        if (!f37369b.contains(str)) {
            str = null;
        }
        return str == null ? "INSTALL_FAILED" : str;
    }

    public static String d(String str) {
        String upperCase;
        String str2;
        String string = sg.k.V0(f37385s.f(f37384r.f(sg.k.T0(CodedOutputStream.DEFAULT_BUFFER_SIZE, str), ""), "")).toString();
        sg.i iVar = f37375h;
        if (iVar.a(string) && sg.r.Y(string, "at ", false)) {
            sg.g gVarB = iVar.b(string);
            kotlin.jvm.internal.m.c(gVarB);
            return gVarB.c();
        }
        if (x8.b.g("^\\.\\.\\. [0-9]{1,6} more$", "compile(...)", string, "input", string)) {
            return string;
        }
        sg.g gVarB2 = f37376i.b(string);
        if (gVarB2 != null) {
            String strSubstring = string.substring(gVarB2.b().f29948b + 1);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            string = sg.k.V0(strSubstring).toString();
        }
        if (gVarB2 == null || (str2 = (String) ((sg.f) gVarB2.a()).get(2)) == null) {
            upperCase = null;
        } else {
            upperCase = str2.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        }
        if ((j.e(string) || f37377k.a(string) || wf.m.e0(wf.l.W(new String[]{"WARN", "WARNING", "ERROR", "FATAL", "SEVERE"}), upperCase)) && !sg.k.s0(string) && !f37378l.a(string) && (upperCase == null || !j(string, upperCase))) {
            for (vf.g gVar : f37379m) {
                string = ((sg.i) gVar.f34445a).f(string, (String) gVar.f34446b);
            }
            String strT0 = sg.k.T0(300, string);
            if (!f37380n.a(strT0)) {
                return strT0;
            }
        }
        return null;
    }

    public static String e(String str) {
        Pattern patternCompile = Pattern.compile("(?:Error occurred while enabling |Could not pass event .{1,120} to )([A-Za-z0-9_.-]{1,128})");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strT0 = sg.k.T0(CodedOutputStream.DEFAULT_BUFFER_SIZE, str);
        Matcher matcher = patternCompile.matcher(strT0);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, strT0);
        if (gVarB != null) {
            return (String) ((sg.f) gVarB.a()).get(1);
        }
        return null;
    }

    public static String f(String identity, String category, String run) {
        kotlin.jvm.internal.m.f(identity, "identity");
        kotlin.jvm.internal.m.f(category, "category");
        kotlin.jvm.internal.m.f(run, "run");
        if (!f37373f.contains(category) && !category.equals("UNCLEAN_EXIT")) {
            return identity;
        }
        return identity + '|' + run;
    }

    public static String g() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str == null) {
            str = "";
        }
        String string = sg.k.V0(str).toString();
        if (str2 == null) {
            str2 = "";
        }
        String input = sg.k.V0(str2).toString();
        if (!sg.r.Y(input, string, true)) {
            input = string + ' ' + input;
        }
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9 ._()+-]");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        String strT0 = sg.k.T0(48, sg.k.V0(strReplaceAll).toString());
        if (x8.b.f("[A-Za-z0-9][A-Za-z0-9 ._()+-]{0,47}", "compile(...)", strT0)) {
            return strT0;
        }
        return null;
    }

    public static LinkedHashSet h() {
        return f37374g;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049 A[RETURN] */
    public static String i(String str) {
        if (str == null) {
            return "INSTALL_FAILED";
        }
        switch (str.hashCode()) {
            case -2093369835:
                return !str.equals("UNSUPPORTED") ? "INSTALL_FAILED" : "MODPACK_INCOMPATIBLE";
            case -1421040767:
                return !str.equals("INVALID_PACK") ? "INSTALL_FAILED" : "INVALID_ARTIFACT";
            case -276346401:
                if (str.equals("HASH_MISMATCH")) {
                    return "CHECKSUM_MISMATCH";
                }
                return "INSTALL_FAILED";
            case 8614807:
                return !str.equals("INVALID_MANIFEST") ? "INSTALL_FAILED" : "INVALID_ARTIFACT";
            case 150057961:
                return !str.equals("LOADER_UNSUPPORTED") ? "INSTALL_FAILED" : "MODPACK_INCOMPATIBLE";
            case 393314890:
                if (str.equals("CHECKSUM_MISMATCH")) {
                    return "CHECKSUM_MISMATCH";
                }
                return "INSTALL_FAILED";
            case 1326172730:
                return !str.equals("INVALID_ARCHIVE") ? "INSTALL_FAILED" : "INVALID_ARTIFACT";
            case 1772850142:
                return !str.equals("CONFLICTING_METADATA") ? "INSTALL_FAILED" : "MODPACK_INCOMPATIBLE";
            case 2074145808:
                if (str.equals("ARTIFACT_CHECKSUM")) {
                    return "CHECKSUM_MISMATCH";
                }
                return "INSTALL_FAILED";
            default:
                return "INSTALL_FAILED";
        }
    }

    public static boolean j(String str, String str2) {
        if (f37383q.e(str)) {
            return true;
        }
        return (str2.equals("WARN") || str2.equals("WARNING")) && f37382p.e(str);
    }

    public static boolean k(String category, String run, int i4, String str) {
        kotlin.jvm.internal.m.f(category, "category");
        kotlin.jvm.internal.m.f(run, "run");
        if (f37374g.contains(category)) {
            return run.equals(str);
        }
        return i4 < 18;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String l(String category) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        Object objI9;
        Object objI10;
        Object objI11;
        Object objI12;
        Object objI13;
        Object objI14;
        Object objI15;
        Object objI16;
        Object objI17;
        Object objI18;
        Object objI19;
        Object objI20;
        Object objI21;
        Object objI22;
        Object objI23;
        Object objI24;
        kotlin.jvm.internal.m.f(category, "category");
        switch (category.hashCode()) {
            case -2110907523:
                if (category.equals("MODPACK_INCOMPATIBLE")) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.dt_modpack);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        String str = (String) (objI instanceof vf.h ? null : objI);
                        if (str != null) {
                            return str;
                        }
                        break;
                    }
                    return "The modpack's requirements do not fit together";
                }
                break;
            case -1981737612:
                if (category.equals("START_CANCELLED")) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.sr_start_cancelled);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 != null) {
                            return str2;
                        }
                        break;
                    }
                    return "Server start cancelled";
                }
                break;
            case -1901501966:
                if (category.equals("JAVA_VERSION_MISMATCH")) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.dt_java_mismatch);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 != null) {
                            return str3;
                        }
                        break;
                    }
                    return "Wrong Java version";
                }
                break;
            case -1603702581:
                if (category.equals("PORT_IN_USE")) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.dt_port);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 != null) {
                            return str4;
                        }
                        break;
                    }
                    return "The port is already in use";
                }
                break;
            case -1433705576:
                if (category.equals("JVM_HEAP_OOM")) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.dt_oom);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        String str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 != null) {
                            return str5;
                        }
                        break;
                    }
                    return "Server ran out of memory";
                }
                break;
            case -1350808774:
                if (category.equals("INVALID_ARTIFACT")) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI6 = context6.getString(R.string.dt_artifact);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        String str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str6 != null) {
                            return str6;
                        }
                        break;
                    }
                    return "A file could not be read";
                }
                break;
            case -1330190032:
                if (category.equals("PLUGIN_RUNTIME_FAILED")) {
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI7 = context7.getString(R.string.dt_plugin_runtime);
                        } catch (Throwable th8) {
                            objI7 = n5.i(th8);
                        }
                        String str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str7 != null) {
                            return str7;
                        }
                        break;
                    }
                    return "A plugin reported an error";
                }
                break;
            case -1185941422:
                if (category.equals("DEPENDENCY_MISSING")) {
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI8 = context8.getString(R.string.dt_dependency);
                        } catch (Throwable th9) {
                            objI8 = n5.i(th9);
                        }
                        String str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str8 != null) {
                            return str8;
                        }
                        break;
                    }
                    return "Required dependency missing";
                }
                break;
            case -912428581:
                if (category.equals("MIXIN_FAILED")) {
                    Context context9 = qf.c.f30553c;
                    if (context9 != null) {
                        try {
                            objI9 = context9.getString(R.string.dt_mixin);
                        } catch (Throwable th10) {
                            objI9 = n5.i(th10);
                        }
                        String str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str9 != null) {
                            return str9;
                        }
                        break;
                    }
                    return "A mod could not apply its changes";
                }
                break;
            case -674267955:
                if (category.equals("UNCLEAN_EXIT")) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI10 = context10.getString(R.string.dt_unclean);
                        } catch (Throwable th11) {
                            objI10 = n5.i(th11);
                        }
                        String str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str10 != null) {
                            return str10;
                        }
                        break;
                    }
                    return "The previous session ended unexpectedly";
                }
                break;
            case -412532275:
                if (category.equals("NETWORK_ADDON_FAILED")) {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI11 = context11.getString(R.string.dt_network_addon);
                        } catch (Throwable th12) {
                            objI11 = n5.i(th12);
                        }
                        String str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str11 != null) {
                            return str11;
                        }
                        break;
                    }
                    return "An extra plugin connection failed";
                }
                break;
            case -390487084:
                if (category.equals("DOWNLOAD_FAILED")) {
                    Context context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI12 = context12.getString(R.string.dt_download);
                        } catch (Throwable th13) {
                            objI12 = n5.i(th13);
                        }
                        String str12 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str12 != null) {
                            return str12;
                        }
                        break;
                    }
                    return "Download interrupted";
                }
                break;
            case -132525682:
                if (category.equals("NATIVE_LOAD_FAILED")) {
                    Context context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI13 = context13.getString(R.string.dt_native);
                        } catch (Throwable th14) {
                            objI13 = n5.i(th14);
                        }
                        String str13 = (String) (objI13 instanceof vf.h ? null : objI13);
                        if (str13 != null) {
                            return str13;
                        }
                        break;
                    }
                    return "A native library could not load";
                }
                break;
            case -101166856:
                if (category.equals("PLUGIN_ENABLE_OBSERVED")) {
                    Context context14 = qf.c.f30553c;
                    if (context14 != null) {
                        try {
                            objI14 = context14.getString(R.string.dt_plugin_enabled);
                        } catch (Throwable th15) {
                            objI14 = n5.i(th15);
                        }
                        String str14 = (String) (objI14 instanceof vf.h ? null : objI14);
                        if (str14 != null) {
                            return str14;
                        }
                        break;
                    }
                    return "Plugin turned on";
                }
                break;
            case 48200614:
                if (category.equals("USER_REPORTED_FUNCTIONAL_FAILURE")) {
                    Context context15 = qf.c.f30553c;
                    if (context15 != null) {
                        try {
                            objI15 = context15.getString(R.string.dt_user_report);
                        } catch (Throwable th16) {
                            objI15 = n5.i(th16);
                        }
                        String str15 = (String) (objI15 instanceof vf.h ? null : objI15);
                        if (str15 != null) {
                            return str15;
                        }
                        break;
                    }
                    return "Reported problem";
                }
                break;
            case 273206899:
                if (category.equals("API_MISMATCH")) {
                    Context context16 = qf.c.f30553c;
                    if (context16 != null) {
                        try {
                            objI16 = context16.getString(R.string.dt_api);
                        } catch (Throwable th17) {
                            objI16 = n5.i(th17);
                        }
                        String str16 = (String) (objI16 instanceof vf.h ? null : objI16);
                        if (str16 != null) {
                            return str16;
                        }
                        break;
                    }
                    return "A plugin needs another server version";
                }
                break;
            case 280831658:
                if (category.equals("PLUGIN_LOAD_FAILED")) {
                    Context context17 = qf.c.f30553c;
                    if (context17 != null) {
                        try {
                            objI17 = context17.getString(R.string.dt_plugin_load);
                        } catch (Throwable th18) {
                            objI17 = n5.i(th18);
                        }
                        String str17 = (String) (objI17 instanceof vf.h ? null : objI17);
                        if (str17 != null) {
                            return str17;
                        }
                        break;
                    }
                    return "A plugin could not load";
                }
                break;
            case 393314890:
                if (category.equals("CHECKSUM_MISMATCH")) {
                    Context context18 = qf.c.f30553c;
                    if (context18 != null) {
                        try {
                            objI18 = context18.getString(R.string.dt_checksum);
                        } catch (Throwable th19) {
                            objI18 = n5.i(th19);
                        }
                        String str18 = (String) (objI18 instanceof vf.h ? null : objI18);
                        if (str18 != null) {
                            return str18;
                        }
                        break;
                    }
                    return "A file failed its check";
                }
                break;
            case 470021044:
                if (category.equals("SERVER_START_ATTEMPT")) {
                    Context context19 = qf.c.f30553c;
                    if (context19 != null) {
                        try {
                            objI19 = context19.getString(R.string.dt_start_attempt);
                        } catch (Throwable th20) {
                            objI19 = n5.i(th20);
                        }
                        String str19 = (String) (objI19 instanceof vf.h ? null : objI19);
                        if (str19 != null) {
                            return str19;
                        }
                        break;
                    }
                    return "Server start attempted";
                }
                break;
            case 846283709:
                if (category.equals("MOD_LOADING_FAILED")) {
                    Context context20 = qf.c.f30553c;
                    if (context20 != null) {
                        try {
                            objI20 = context20.getString(R.string.dt_mod_loading);
                        } catch (Throwable th21) {
                            objI20 = n5.i(th21);
                        }
                        String str20 = (String) (objI20 instanceof vf.h ? null : objI20);
                        if (str20 != null) {
                            return str20;
                        }
                        break;
                    }
                    return "A mod could not start";
                }
                break;
            case 1260285757:
                if (category.equals("SERVER_RUNNING_60S")) {
                    Context context21 = qf.c.f30553c;
                    if (context21 != null) {
                        try {
                            objI21 = context21.getString(R.string.dt_running_60s);
                        } catch (Throwable th22) {
                            objI21 = n5.i(th22);
                        }
                        String str21 = (String) (objI21 instanceof vf.h ? null : objI21);
                        if (str21 != null) {
                            return str21;
                        }
                        break;
                    }
                    return "Server stayed running for one minute";
                }
                break;
            case 1491619489:
                if (category.equals("SERVER_START_OBSERVED")) {
                    Context context22 = qf.c.f30553c;
                    if (context22 != null) {
                        try {
                            objI22 = context22.getString(R.string.dt_start_observed);
                        } catch (Throwable th23) {
                            objI22 = n5.i(th23);
                        }
                        String str22 = (String) (objI22 instanceof vf.h ? null : objI22);
                        if (str22 != null) {
                            return str22;
                        }
                        break;
                    }
                    return "Server started";
                }
                break;
            case 1815561089:
                if (category.equals("INSTALL_FAILED")) {
                    Context context23 = qf.c.f30553c;
                    if (context23 != null) {
                        try {
                            objI23 = context23.getString(R.string.dt_install);
                        } catch (Throwable th24) {
                            objI23 = n5.i(th24);
                        }
                        String str23 = (String) (objI23 instanceof vf.h ? null : objI23);
                        if (str23 != null) {
                            return str23;
                        }
                        break;
                    }
                    return "Setup did not finish";
                }
                break;
            case 2058977314:
                if (category.equals("PROCESS_EXIT_UNEXPECTED")) {
                    Context context24 = qf.c.f30553c;
                    if (context24 != null) {
                        try {
                            objI24 = context24.getString(R.string.dt_exit);
                        } catch (Throwable th25) {
                            objI24 = n5.i(th25);
                        }
                        String str24 = (String) (objI24 instanceof vf.h ? null : objI24);
                        if (str24 != null) {
                            return str24;
                        }
                        break;
                    }
                    return "The server stopped unexpectedly";
                }
                break;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = category.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        String strU = sg.r.U(lowerCase, '_', ' ');
        if (strU.length() <= 0) {
            return strU;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(strU.charAt(0));
        kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        sb2.append((Object) upperCase);
        String strSubstring = strU.substring(1);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static String m(String str) {
        if (str == null) {
            return "unknown";
        }
        if (!x8.b.f("[0-9][0-9a-z.\\-]{0,31}", "compile(...)", str)) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public static String n(String payload) {
        Object objI;
        kotlin.jvm.internal.m.f(payload, "payload");
        try {
            JSONObject jSONObject = new JSONObject(payload);
            List list = f37371d;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (jSONObject.has((String) it.next())) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            jSONObject.remove((String) it2.next());
                        }
                        objI = jSONObject.toString();
                    }
                    return (String) (objI instanceof vf.h ? null : objI);
                }
            }
            return null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    public static String o(String payload) {
        Object objI;
        kotlin.jvm.internal.m.f(payload, "payload");
        try {
            JSONObject jSONObject = new JSONObject(payload);
            List list = f37372e;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (jSONObject.has((String) it.next())) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                jSONObject.remove((String) it2.next());
                            }
                            objI = jSONObject.toString();
                            break;
                        }
                    }
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                return (String) objI;
            }
            objI = n(payload);
            break;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        return (String) objI;
    }
}
