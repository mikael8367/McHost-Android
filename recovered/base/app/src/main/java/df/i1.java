package df;

import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f19917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f19918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f19919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sg.i f19920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sg.i f19921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sg.i f19922f;

    static {
        sg.j jVar = sg.j.IGNORE_CASE;
        f19917a = new sg.i("Mod ID:\\s*'([^']+)'.*Requested by:\\s*'([^']+)'.*Expected range:\\s*'([^']+)'.*Actual version:\\s*'\\Q[MISSING]\\E'", 0);
        f19918b = new sg.i("(?:ModLoadingException:\\s*)?Mod\\s+([A-Za-z0-9_.-]+)\\s+requires\\s+([A-Za-z0-9_.-]+)\\s+(.+)", 0);
        f19919c = new sg.i("Currently,\\s*([A-Za-z0-9_.-]+)\\s+is\\s+not installed", 0);
        f19920d = new sg.i("Attempted to load class\\s+([^\\s]+)\\s+for invalid dist DEDICATED_SERVER", 0);
        f19921e = new sg.i("ModID:\\s*([A-Za-z0-9_.-]+)", 0);
        f19922f = new sg.i("-- MOD ([A-Za-z0-9_.-]+) --", 0);
    }

    public static String a(String input) {
        Pattern patternCompile = Pattern.compile("\u001b\\[[0-9;]*[a-zA-Z]");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("§.");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("\\s+");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll(" ");
        kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
        return sg.k.V0(strReplaceAll3).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [sg.g] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r19v4, types: [df.j1, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [df.j1] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v4, types: [sg.g] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String] */
    public static j1 b(String str, List list) {
        j1 j1Var;
        int i4;
        String str2;
        j1 j1Var2;
        String str3;
        String str4;
        String str5;
        ?? r19;
        ?? r10;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!sg.k.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        sg.i iVar = n4.f20071a;
        j1 j1Var3 = null;
        j1Var3 = null;
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    j1Var = null;
                    break;
                }
                Object obj2 = arrayList2.get(i11);
                i11++;
                String line = (String) obj2;
                kotlin.jvm.internal.m.f(line, "line");
                if (n4.f20071a.e(sg.k.V0(line).toString())) {
                    j1Var = new j1("World data could not load", "Minecraft could not load the pack's world data. Check the original log for invalid datapacks or missing registry entries. The world has not been reset.");
                    break;
                }
            }
        } else {
            j1Var = null;
            break;
        }
        if (j1Var == null) {
            int size3 = arrayList2.size();
            int i12 = 0;
            while (true) {
                i4 = 1;
                if (i12 >= size3) {
                    int size4 = arrayList2.size();
                    int i13 = 0;
                    int i14 = 0;
                    loop10: while (true) {
                        if (i14 >= size4) {
                            j1Var = null;
                            break;
                        }
                        Object obj3 = arrayList2.get(i14);
                        i14++;
                        int i15 = i13 + 1;
                        if (i13 < 0) {
                            th.N();
                            throw null;
                        }
                        sg.g gVarB = f19918b.b((String) obj3);
                        if (gVarB != null) {
                            String str6 = (String) ((sg.f) gVarB.a()).get(1);
                            String str7 = (String) ((sg.f) gVarB.a()).get(2);
                            String strY0 = sg.k.Y0(sg.k.V0((String) ((sg.f) gVarB.a()).get(3)).toString(), '.');
                            List listI0 = wf.m.I0(wf.m.g0(i13, arrayList2), 6);
                            if (listI0.isEmpty()) {
                                continue;
                            } else {
                                Iterator it2 = listI0.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        sg.g gVarB2 = f19919c.b((String) it2.next());
                                        if (gVarB2 != null && (str2 = (String) wf.m.n0(1, gVarB2.a())) != null && str2.equalsIgnoreCase(str7)) {
                                            j1Var = d(str6, str7, strY0);
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        i13 = i15;
                    }
                } else {
                    Object obj4 = arrayList2.get(i12);
                    i12++;
                    sg.g gVarB3 = f19917a.b((String) obj4);
                    if (gVarB3 != null) {
                        j1Var = d((String) ((sg.f) gVarB3.a()).get(2), (String) ((sg.f) gVarB3.a()).get(1), (String) ((sg.f) gVarB3.a()).get(3));
                        break;
                    }
                }
            }
            if (j1Var == null) {
                if (!kotlin.jvm.internal.m.a(str, "1.19.2")) {
                    j1 j1Var4 = j1Var3;
                    j1Var = j1Var4;
                    r19 = j1Var4;
                    break;
                }
                Pattern patternCompile = Pattern.compile("^java\\.lang\\.RuntimeException: Could not execute entrypoint stage 'main' due to errors, provided by '([A-Za-z0-9_.-]{1,64})'!$");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                Pattern patternCompile2 = Pattern.compile("^Caused by: java\\.lang\\.NoClassDefFoundError: net[/.]minecraft[/.](class_[0-9]{1,6})$");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                Pattern patternCompile3 = Pattern.compile("^\\[[^\\]]+\\] \\[[^\\]]+/(INFO|WARN|ERROR|DEBUG|TRACE)\\]");
                kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                Map mapP0 = wf.z.p0(new vf.g("class_437", "Screen"), new vf.g("class_368", "Toast"), new vf.g("class_310", "MinecraftClient"), new vf.g("class_634", "ClientPlayNetworkHandler"));
                int size5 = arrayList2.size();
                int i16 = 0;
                loop7: while (true) {
                    if (i16 >= size5) {
                        j1 j1Var5 = j1Var3;
                        j1Var = j1Var5;
                        r19 = j1Var5;
                        break;
                    }
                    CharSequence input = (CharSequence) arrayList2.get(i16);
                    kotlin.jvm.internal.m.f(input, "input");
                    Matcher matcher = patternCompile.matcher(input);
                    kotlin.jvm.internal.m.e(matcher, "matcher(...)");
                    ?? gVar = !matcher.matches() ? j1Var3 : new sg.g(matcher, input);
                    if (gVar != 0 && (str3 = (String) ((sg.f) gVar.a()).get(i4)) != null) {
                        List listI1 = wf.m.I0(wf.m.g0(i16 + 1, arrayList2), 80);
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = listI1.iterator();
                        j1 j1Var6 = j1Var3;
                        while (true) {
                            j1Var2 = j1Var6;
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next = it3.next();
                            String input2 = (String) next;
                            kotlin.jvm.internal.m.f(input2, "input");
                            if (patternCompile3.matcher(input2).find()) {
                                break;
                            }
                            arrayList3.add(next);
                            j1Var6 = j1Var2;
                        }
                        int size6 = arrayList3.size();
                        int i17 = 0;
                        while (i17 < size6) {
                            Object obj5 = arrayList3.get(i17);
                            i17++;
                            String input3 = (String) obj5;
                            kotlin.jvm.internal.m.f(input3, "input");
                            Matcher matcher2 = patternCompile2.matcher(input3);
                            kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
                            ?? gVar2 = !matcher2.matches() ? j1Var2 : new sg.g(matcher2, input3);
                            if (gVar2 != 0 && (str4 = (String) ((sg.f) gVar2.a()).get(1)) != null && (str5 = (String) mapP0.get(str4)) != null) {
                                j1Var = new j1("Client feature on server", str3 + " tried to load Minecraft client class " + str5 + " on the server. Use the author's server pack or a compatible mod release; preserve gameplay mods and world data.");
                                r19 = j1Var2;
                                break loop7;
                            }
                        }
                    } else {
                        j1Var2 = j1Var3;
                    }
                    i16++;
                    j1Var3 = j1Var2;
                    i4 = 1;
                }
                if (j1Var == null) {
                    int size7 = arrayList2.size();
                    ?? r7 = r19;
                    int i18 = 0;
                    int i19 = 0;
                    while (i19 < size7) {
                        Object obj6 = arrayList2.get(i19);
                        i19++;
                        int i20 = i18 + 1;
                        if (i18 < 0) {
                            th.N();
                            throw r19;
                        }
                        sg.g gVarB4 = f19920d.b((String) obj6);
                        if (gVarB4 != null) {
                            String str8 = (String) ((sg.f) gVarB4.a()).get(1);
                            int i21 = i18 - 12;
                            if (i21 < 0) {
                                i21 = 0;
                            }
                            int i22 = i18 + 12;
                            int iB = th.B(arrayList2);
                            if (i22 > iB) {
                                i22 = iB;
                            }
                            List listSubList = arrayList2.subList(i21, i22 + 1);
                            Iterator it4 = listSubList.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = listSubList.iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            r10 = r19;
                                            break;
                                        }
                                        sg.g gVarB5 = f19922f.b((String) it5.next());
                                        if (gVarB5 != null && (r10 = (String) wf.m.n0(1, gVarB5.a())) != 0) {
                                            break;
                                        }
                                    }
                                } else {
                                    sg.g gVarB6 = f19921e.b((String) it4.next());
                                    if (gVarB6 != null && (r10 = (String) wf.m.n0(1, gVarB6.a())) != 0) {
                                        break;
                                    }
                                }
                            }
                            ?? r11 = r10 == 0 ? "a mod in this pack" : r10;
                            String strM0 = sg.k.M0('.', str8, str8);
                            if (!sg.k.s0(strM0)) {
                                str8 = strM0;
                            }
                            j1 j1Var7 = new j1("Modpack content error", l.c.j("Modpack content error: ", r11, " loads client-only Minecraft classes on a dedicated server (", str8, "). Use the author's server pack or a compatible release; preserve gameplay mods and world data."));
                            if (r10 != 0) {
                                r7 = j1Var7;
                                break;
                            }
                            if (r7 == 0) {
                                r7 = j1Var7;
                            }
                        }
                        i18 = i20;
                        r7 = r7;
                    }
                    if (r7 != 0) {
                        return r7;
                    }
                    j1 j1VarC = c(arrayList2);
                    if (j1VarC != null) {
                        return j1VarC;
                    }
                    String lowerCase = wf.m.s0(arrayList2, "\n", null, null, null, 62).toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    if (sg.k.e0(lowerCase, "hard_dep_no_candidate", false) || (sg.k.e0(lowerCase, "incompatible mods found", false) && sg.k.e0(lowerCase, "which is missing", false))) {
                        return new j1("Missing mod dependency", "The server pack is missing a required mod dependency. Check the original loader log and obtain a complete server pack from its author; McHost does not alter the pack's mods.");
                    }
                    if (sg.k.e0(lowerCase, "unsatisfiedlinkerror", false) || sg.k.e0(lowerCase, "wrong elf class", false)) {
                        return new j1("Native library incompatible", "A mod requires a native library that failed to load on Android ARM64. Check the original log for the library; Linux ARM64 compatibility is not sufficient.");
                    }
                    if (sg.k.e0(lowerCase, "unsupportedclassversionerror", false)) {
                        return new j1("Java version mismatch", "A mod requires a different Java version than the selected pack. Check the exact pack and loader requirements.");
                    }
                    return sg.k.e0(lowerCase, "outofmemoryerror", false) ? new j1("Modpack ran out of memory", "The pack exceeded its Java heap. Review the pack's RAM recommendation and the device's available memory.") : r19;
                }
            }
        }
        return j1Var;
    }

    public static j1 c(ArrayList arrayList) {
        Pattern patternCompile = Pattern.compile("^\\[[^\\]]+\\] \\[main/ERROR\\]( \\[Missing Mods Checker/\\])?: Error thrown while opening! Exiting$");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        Pattern patternCompile2 = Pattern.compile("^\\[[^\\]]+\\] \\[[^\\]]+/(INFO|WARN|ERROR|DEBUG|TRACE)\\]");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        Pattern patternCompile3 = Pattern.compile("^(Caused by: )?java\\.awt\\.HeadlessException(:.*)?$");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        Pattern patternCompile4 = Pattern.compile("^at toni\\.missingmodschecker\\.(MissingModsWindow|MissingModsChecker|Bootstrap)\\.[^(]+\\(.+\\).*$");
        kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            CharSequence input = (CharSequence) arrayList.get(i4);
            kotlin.jvm.internal.m.f(input, "input");
            if (patternCompile.matcher(input).matches()) {
                List listI0 = wf.m.I0(wf.m.g0(i4 + 1, arrayList), 128);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listI0) {
                    String input2 = (String) obj;
                    kotlin.jvm.internal.m.f(input2, "input");
                    if (patternCompile2.matcher(input2).find()) {
                        break;
                    }
                    arrayList2.add(obj);
                }
                if (!arrayList2.isEmpty()) {
                    int size2 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        CharSequence input3 = (CharSequence) obj2;
                        kotlin.jvm.internal.m.f(input3, "input");
                        if (patternCompile3.matcher(input3).matches()) {
                            if (!arrayList2.isEmpty()) {
                                int size3 = arrayList2.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj3 = arrayList2.get(i11);
                                    i11++;
                                    CharSequence input4 = (CharSequence) obj3;
                                    kotlin.jvm.internal.m.f(input4, "input");
                                    if (patternCompile4.matcher(input4).matches()) {
                                        return new j1("Additional mod files required", "This pack needs additional files listed by its author. Import a complete server pack or add those files; see the original log.");
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public static j1 d(String str, String str2, String str3) {
        return new j1("Missing mod dependency", l.c.n(a4.a.l("Modpack content error: ", str, " requires missing dependency ", str2, " ("), str3, "). Add the required mod or upload a server pack with all required dependencies included."));
    }
}
