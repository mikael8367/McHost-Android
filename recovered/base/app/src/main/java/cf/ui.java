package cf;

import com.unity3d.services.UnityAdsConstants;
import io.github.ladysnake.pal.AbilitySource;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ui {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f5034a = th.F("run.sh", "start.sh", "serverstart.sh", "startserver.sh", "launch.sh", "run.bat", "start.bat", "serverstart.bat", "startserver.bat");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5035b = wf.l.W(new String[]{"libraries", ".git", "logs", "crash-reports", "world", "mods", "plugins", "config", "cache", "versions", "defaultconfigs", "kubejs", "scripts", "shaderpacks", "resourcepacks"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f5036c = new sg.i("@(?:\"([^\"]+)\"|'([^']+)'|([^\\s\"']+))");

    public static final int a(String str) {
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", str, locale, "toLowerCase(...)");
        int i4 = (sg.r.P(strC, "/unix_args.txt", false) || strC.equals("unix_args.txt")) ? 1000 : 0;
        if (sg.k.e0(strC, "net/neoforged/neoforge", false) || sg.k.e0(strC, "net/minecraftforge/forge", false)) {
            i4 += UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        }
        if (sg.k.e0(strC, "libraries/", false)) {
            i4 += 100;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == '/') {
                i10++;
            }
        }
        return i4 - i10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public static final int b(String str, ni niVar, String str2) {
        int i4;
        int i10;
        String strM0 = sg.k.M0('/', str, str);
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", strM0, locale, "toLowerCase(...)");
        if (str2 != null) {
            String lowerCase = str2.toLowerCase(locale);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            if (strC.equals(lowerCase)) {
                i4 = 1000;
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == '/') {
                i11++;
            }
        }
        if (i11 == 0) {
            i4 += 50;
        }
        if (sg.k.e0(strC, "server", false)) {
            i4 += 30;
        }
        if (sg.k.e0(strC, "launcher", false) || sg.k.e0(strC, "launch", false)) {
            i4 += 25;
        }
        if (sg.k.e0(strC, "installer", false) || sg.k.e0(strC, "client", false) || sg.k.e0(strC, "sources", false) || sg.k.e0(strC, "javadoc", false)) {
            i4 -= 250;
        }
        switch (niVar.f4456d.ordinal()) {
            case 0:
            case 1:
                i10 = 200;
                break;
            case 2:
            case 3:
                i10 = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
                break;
            case 4:
            case 5:
                i10 = 160;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i10 = 650;
                break;
            case 11:
                i10 = 520;
                break;
            case 12:
                i10 = AbilitySource.CONSUMABLE;
                break;
            case 13:
                i10 = 20;
                break;
            default:
                throw new bb.m(false);
        }
        return i4 + i10;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x010b A[EDGE_INSN: B:43:0x010b->B:89:0x020e BREAK  A[LOOP:1: B:21:0x008b->B:110:?], PHI: r3
      0x010b: PHI (r3v24 java.lang.String) = (r3v11 java.lang.String), (r3v32 java.lang.String) binds: [B:87:0x020a, B:42:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0165  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:61:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf A[EDGE_INSN: B:78:0x01cf->B:89:0x020e BREAK  A[LOOP:1: B:21:0x008b->B:110:?]] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ni c(String str, String str2, List list) {
        lj ljVar;
        rg.r rVarG;
        Iterator it;
        Object objInvoke;
        String str3;
        sg.g gVarB;
        String str4;
        ArrayList arrayList;
        Iterator it2;
        int iIntValue;
        String string;
        String str5;
        Integer numA0;
        boolean z2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('\n');
        sb2.append(sg.k.T0(16384, str2));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            String str6 = (String) it3.next();
            sb2.append('\n');
            sb2.append(str6);
        }
        String string2 = sb2.toString();
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", string2, locale, "toLowerCase(...)");
        if (sg.k.e0(strC, "net/neoforged/neoforge", false) || sg.k.e0(strC, "neoforge", false)) {
            ljVar = lj.NEOFORGE;
        } else {
            ljVar = (sg.k.e0(strC, "net/minecraftforge/forge", false) || sg.k.e0(strC, "minecraftforge", false)) ? lj.FORGE : lj.UNKNOWN_JAVA;
        }
        lj ljVar2 = ljVar;
        String str7 = ljVar2.f4278a;
        Iterator it4 = th.F(new sg.i("(?i)--fml\\.mcVersion\\s+([0-9]+(?:\\.[0-9]+){1,3})"), new sg.i("(?i)(?:^|\\s)fml\\.mcVersion[=\\s]+([0-9]+(?:\\.[0-9]+){1,3})"), new sg.i("(?i)(?:minecraftVersion|mcVersion|minecraft_version)[^0-9]{0,24}([0-9]+(?:\\.[0-9]+){1,3})")).iterator();
        while (true) {
            int i4 = 24;
            Object obj = null;
            if (!it4.hasNext()) {
                String strU = sg.r.U(string2, '\\', '/');
                if (ljVar2 != lj.FORGE) {
                    if (ljVar2 == lj.NEOFORGE) {
                        Pattern patternCompile = Pattern.compile("(?i)net/neoforged/neoforge/([0-9]+(?:\\.[0-9]+){2,3})(?:-[^/\\s]+)?/(?:unix|win)_args\\.txt");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        Matcher matcher = patternCompile.matcher(strU);
                        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
                        gVarB = a5.b(matcher, 0, strU);
                        if (gVarB != null) {
                            List listG0 = sg.k.G0(str4, new char[]{'.'}, 6);
                            arrayList = new ArrayList();
                            it2 = listG0.iterator();
                            while (it2.hasNext()) {
                                numA0 = sg.r.a0((String) it2.next());
                                if (numA0 != null) {
                                    arrayList.add(numA0);
                                }
                            }
                            if (arrayList.size() < 3) {
                                string = null;
                            } else {
                                iIntValue = ((Number) arrayList.get(0)).intValue();
                                int iIntValue2 = ((Number) arrayList.get(1)).intValue();
                                int iIntValue3 = ((Number) arrayList.get(2)).intValue();
                                if (20 > iIntValue) {
                                    if (24 <= iIntValue) {
                                        string = null;
                                    } else {
                                        string = null;
                                    }
                                } else if (24 <= iIntValue) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                if (string != null) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                str5 = string;
                                break;
                            }
                        }
                    }
                    rVarG = rg.l.G(sg.i.c(new sg.i("(?i)\\b(?:minecraft|mc)[^0-9]{0,32}([0-9]+(?:\\.[0-9]+){1,3})"), string2), new of(25));
                    it = rVarG.f31631a.iterator();
                    do {
                        if (!it.hasNext()) {
                            objInvoke = null;
                            break;
                        }
                        objInvoke = rVarG.f31632b.invoke(it.next());
                    } while (!i((String) objInvoke));
                    str3 = (String) objInvoke;
                    if (str3 != null) {
                        str5 = str3;
                        break;
                    }
                } else {
                    Pattern patternCompile2 = Pattern.compile("(?i)net/minecraftforge/forge/([0-9]+(?:\\.[0-9]+){1,3})(?:-[^/\\s]+)?/(?:unix|win)_args\\.txt");
                    kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                    Matcher matcher2 = patternCompile2.matcher(strU);
                    kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
                    sg.g gVarB2 = a5.b(matcher2, 0, strU);
                    if (gVarB2 != null && (str3 = (String) wf.m.n0(1, gVarB2.a())) != null) {
                        if (!i(str3)) {
                            str3 = null;
                        }
                        if (str3 == null) {
                            if (ljVar2 == lj.NEOFORGE) {
                                Pattern patternCompile3 = Pattern.compile("(?i)net/neoforged/neoforge/([0-9]+(?:\\.[0-9]+){2,3})(?:-[^/\\s]+)?/(?:unix|win)_args\\.txt");
                                kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                                Matcher matcher3 = patternCompile3.matcher(strU);
                                kotlin.jvm.internal.m.e(matcher3, "matcher(...)");
                                gVarB = a5.b(matcher3, 0, strU);
                                if (gVarB != null) {
                                    List listG1 = sg.k.G0(str4, new char[]{'.'}, 6);
                                    arrayList = new ArrayList();
                                    it2 = listG1.iterator();
                                    while (it2.hasNext()) {
                                        numA0 = sg.r.a0((String) it2.next());
                                        if (numA0 != null) {
                                            arrayList.add(numA0);
                                        }
                                    }
                                    if (arrayList.size() < 3) {
                                        string = null;
                                    } else {
                                        iIntValue = ((Number) arrayList.get(0)).intValue();
                                        int iIntValue4 = ((Number) arrayList.get(1)).intValue();
                                        int iIntValue5 = ((Number) arrayList.get(2)).intValue();
                                        if (20 > iIntValue) {
                                            if (24 <= iIntValue) {
                                                string = null;
                                            } else {
                                                string = null;
                                            }
                                        } else if (24 <= iIntValue) {
                                            string = null;
                                        } else {
                                            string = null;
                                        }
                                        if (string != null) {
                                            string = null;
                                        } else {
                                            string = null;
                                        }
                                    }
                                    if (string != null) {
                                        str5 = string;
                                        break;
                                    }
                                }
                            }
                            rVarG = rg.l.G(sg.i.c(new sg.i("(?i)\\b(?:minecraft|mc)[^0-9]{0,32}([0-9]+(?:\\.[0-9]+){1,3})"), string2), new of(25));
                            it = rVarG.f31631a.iterator();
                            do {
                                if (!it.hasNext()) {
                                    objInvoke = null;
                                    break;
                                }
                                objInvoke = rVarG.f31632b.invoke(it.next());
                            } while (!i((String) objInvoke));
                            str3 = (String) objInvoke;
                            if (str3 != null) {
                                str5 = str3;
                                break;
                            }
                        } else {
                            str5 = str3;
                            break;
                        }
                    } else {
                        if (ljVar2 == lj.NEOFORGE) {
                            Pattern patternCompile4 = Pattern.compile("(?i)net/neoforged/neoforge/([0-9]+(?:\\.[0-9]+){2,3})(?:-[^/\\s]+)?/(?:unix|win)_args\\.txt");
                            kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
                            Matcher matcher4 = patternCompile4.matcher(strU);
                            kotlin.jvm.internal.m.e(matcher4, "matcher(...)");
                            gVarB = a5.b(matcher4, 0, strU);
                            if (gVarB != null && (str4 = (String) wf.m.n0(1, gVarB.a())) != null) {
                                List listG2 = sg.k.G0(str4, new char[]{'.'}, 6);
                                arrayList = new ArrayList();
                                it2 = listG2.iterator();
                                while (it2.hasNext()) {
                                    numA0 = sg.r.a0((String) it2.next());
                                    if (numA0 != null) {
                                        arrayList.add(numA0);
                                    }
                                }
                                if (arrayList.size() < 3) {
                                    string = null;
                                } else {
                                    iIntValue = ((Number) arrayList.get(0)).intValue();
                                    int iIntValue6 = ((Number) arrayList.get(1)).intValue();
                                    int iIntValue7 = ((Number) arrayList.get(2)).intValue();
                                    if (20 > iIntValue && iIntValue < 24) {
                                        StringBuilder sb3 = new StringBuilder("1.");
                                        sb3.append(iIntValue);
                                        if (iIntValue6 > 0) {
                                            sb3.append('.');
                                            sb3.append(iIntValue6);
                                        }
                                        string = sb3.toString();
                                    } else if (24 <= iIntValue || iIntValue >= 100) {
                                        string = null;
                                    } else {
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append(iIntValue);
                                        sb4.append('.');
                                        sb4.append(iIntValue6);
                                        if (iIntValue7 > 0) {
                                            sb4.append('.');
                                            sb4.append(iIntValue7);
                                        }
                                        string = sb4.toString();
                                    }
                                    if (string != null || !i(string)) {
                                        string = null;
                                    }
                                }
                                if (string != null) {
                                    str5 = string;
                                    break;
                                }
                            }
                        }
                        rVarG = rg.l.G(sg.i.c(new sg.i("(?i)\\b(?:minecraft|mc)[^0-9]{0,32}([0-9]+(?:\\.[0-9]+){1,3})"), string2), new of(25));
                        it = rVarG.f31631a.iterator();
                        do {
                            if (!it.hasNext()) {
                                objInvoke = null;
                                break;
                            }
                            objInvoke = rVarG.f31632b.invoke(it.next());
                        } while (!i((String) objInvoke));
                        str3 = (String) objInvoke;
                        if (str3 != null) {
                            str5 = str3;
                            break;
                        }
                    }
                }
            } else {
                rg.r rVarG2 = rg.l.G(sg.i.c((sg.i) it4.next(), string2), new of(i4));
                Iterator it5 = rVarG2.f31631a.iterator();
                while (it5.hasNext()) {
                    Object objInvoke2 = rVarG2.f31632b.invoke(it5.next());
                    if (i((String) objInvoke2)) {
                        obj = objInvoke2;
                        break;
                    }
                }
                obj = (String) obj;
                if (obj != null) {
                }
            }
            str5 = obj;
            break;
        }
        if (sg.k.e0(strC, "serverpackcreator", false) || sg.k.e0(strC, "serverstarter", false) || sg.k.e0(strC, "--installer-force", false)) {
            z2 = true;
        } else {
            Pattern patternCompile5 = Pattern.compile("(?m)^\\s*--installer\\s*$");
            kotlin.jvm.internal.m.e(patternCompile5, "compile(...)");
            if (patternCompile5.matcher(str2).find()) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return new ni(true, str5, ljVar2, l.c.y(str7, z2 ? " launch bootstrap detected. It downloads or installs server code during launch. Upload the complete generated server folder instead." : " launch argument file detected."), z2, 32);
    }

    public static String d(File file) {
        Object objI;
        try {
            objI = file.getCanonicalPath();
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            objI = file.getAbsolutePath();
        }
        kotlin.jvm.internal.m.e(objI, "getOrElse(...)");
        return (String) objI;
    }

    public static final void e(ArrayList arrayList, File file, String str, int i4) {
        File[] fileArrListFiles;
        if (i4 <= 6 && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                kotlin.jvm.internal.m.c(name);
                Locale locale = Locale.US;
                String strC = x8.b.c(locale, "US", name, locale, "toLowerCase(...)");
                String str2 = sg.k.s0(str) ? name : str + '/' + name;
                if (file2.isDirectory() && !f5035b.contains(strC)) {
                    kotlin.jvm.internal.m.c(str2);
                    e(arrayList, file2, str2, 1 + i4);
                } else if (file2.isFile() && sg.r.P(name, ".jar", true)) {
                    kotlin.jvm.internal.m.c(str2);
                    arrayList.add(new si(file2, str2));
                }
            }
        }
    }

    public static lj f(String str) {
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", str, locale, "toLowerCase(...)");
        if (sg.k.e0(strC, "net/neoforged/neoforge", false) || sg.k.e0(strC, "neoforge", false)) {
            return lj.NEOFORGE;
        }
        return (sg.k.e0(strC, "net/minecraftforge/forge", false) || sg.k.e0(strC, "minecraftforge", false) || sg.k.e0(strC, "forge", false)) ? lj.FORGE : lj.UNKNOWN_JAVA;
    }

    public static final void g(ArrayList arrayList, File file, String str, int i4) {
        File[] fileArrListFiles;
        if (i4 <= 10 && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = sg.k.s0(str) ? file2.getName() : str + '/' + file2.getName();
                if (file2.isDirectory()) {
                    kotlin.jvm.internal.m.c(name);
                    g(arrayList, file2, name, i4 + 1);
                } else if (file2.isFile() && sg.r.R(file2.getName(), "unix_args.txt")) {
                    kotlin.jvm.internal.m.c(name);
                    arrayList.add(new si(file2, name));
                } else if (file2.isFile() && sg.r.R(file2.getName(), "win_args.txt")) {
                    kotlin.jvm.internal.m.c(name);
                    arrayList.add(new si(file2, name));
                }
            }
        }
    }

    public static ri h(File file, File file2) {
        File file3;
        Object next;
        ti tiVar;
        String str;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Iterator it = f5034a.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (file2 != null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                g(arrayList, file, "", 0);
                si siVar = (si) wf.m.m0(wf.m.H0(arrayList, new b(26)));
                if (siVar != null) {
                    qi qiVarM = m(file, siVar.f4864a);
                    String str2 = qiVarM.f4716c;
                    wf.t tVar = wf.t.f35060a;
                    if (str2 != null) {
                        return new ri(null, tVar, qiVarM.f4715b, null, str2);
                    }
                    File file4 = qiVarM.f4714a;
                    if (file4 != null) {
                        String strO = o(file, file4);
                        ni niVarC = c(strO, k(file4, 16384), tVar);
                        return new ri(strO, tVar, niVarC.f4456d, niVarC.f4455c, niVarC.f4459g ? niVarC.g() : null);
                    }
                }
                return null;
            }
            String str3 = (String) it.next();
            int length = fileArrListFiles.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    file3 = null;
                    break;
                }
                file3 = fileArrListFiles[i4];
                if (file3.isFile() && sg.r.R(file3.getName(), str3)) {
                    break;
                }
                i4++;
            }
            if (file3 != null) {
                List listK = rg.l.K(rg.l.H(sg.i.c(f5036c, rg.l.F(new rg.h(sg.k.w0(k(file3, 16384)), false, new of(22)), "\n")), new of(23)));
                Iterator it2 = listK.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    str = (String) next;
                    if (sg.r.P(str, "/unix_args.txt", true) || sg.r.P(str, "/win_args.txt", true) || str.equalsIgnoreCase("unix_args.txt")) {
                        break;
                    }
                } while (!str.equalsIgnoreCase("win_args.txt"));
                String str4 = (String) next;
                if (str4 == null) {
                    tiVar = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listK) {
                        String str5 = (String) obj;
                        if (sg.r.P(str5, "/user_jvm_args.txt", true) || str5.equalsIgnoreCase("user_jvm_args.txt")) {
                            arrayList2.add(obj);
                        }
                    }
                    tiVar = new ti(str4, arrayList2);
                }
                if (tiVar == null) {
                    continue;
                } else {
                    ArrayList arrayList3 = tiVar.f4949b;
                    qi qiVarM2 = m(file, tiVar.f4948a);
                    String str6 = qiVarM2.f4716c;
                    if (str6 != null) {
                        return new ri(null, arrayList3, qiVarM2.f4715b, null, str6);
                    }
                    File file5 = qiVarM2.f4714a;
                    if (file5 != null && (file2 == null || d(file5).equals(d(file2)))) {
                        String strO2 = o(file, file5);
                        ni niVarC2 = c(strO2, k(file5, 16384), arrayList3);
                        return new ri(strO2, arrayList3, niVarC2.f4456d, niVarC2.f4455c, niVarC2.f4459g ? niVarC2.g() : null);
                    }
                }
            }
        }
    }

    public static boolean i(String str) {
        List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 != null) {
                arrayList.add(numA0);
            }
        }
        if (arrayList.size() >= 2) {
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            int iIntValue2 = ((Number) arrayList.get(1)).intValue();
            if ((iIntValue == 1 || (24 <= iIntValue && iIntValue < 100)) && iIntValue2 >= 0 && iIntValue2 < 100) {
                return true;
            }
        }
        return false;
    }

    public static String j(String str) {
        String strU = sg.r.U(sg.k.W0(sg.k.V0(str).toString(), '\"', '\''), '\\', '/');
        int i4 = 0;
        if (sg.r.Y(strU, "/", false)) {
            return null;
        }
        String strB0 = sg.k.B0(strU, "./");
        if (sg.k.s0(strB0) || sg.k.e0(strB0, ":", false)) {
            return null;
        }
        for (int i10 = 0; i10 < strB0.length(); i10++) {
            char cCharAt = strB0.charAt(i10);
            if (cCharAt == '$' || cCharAt == '{' || cCharAt == '}' || cCharAt == '%') {
                return null;
            }
        }
        List listG0 = sg.k.G0(strB0, new char[]{'/'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG0) {
            if (!sg.k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                String str2 = (String) obj2;
                if (kotlin.jvm.internal.m.a(str2, ".") || kotlin.jvm.internal.m.a(str2, "..")) {
                    return null;
                }
            }
        }
        return wf.m.s0(arrayList, "/", null, null, null, 62);
    }

    public static String k(File file, int i4) {
        if (!file.isFile()) {
            return "";
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        int i10 = i4 + 1;
        try {
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = bufferedInputStream.read(bArr, i11, i10 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            String strT0 = sg.k.T0(i4, new String(bArrCopyOf, sg.a.f32172a));
            bufferedInputStream.close();
            return strT0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Iterable, java.lang.Object] */
    public static ki l(File serverDir, String configuredName) {
        Object objI;
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(configuredName, "configuredName");
        String strJ = j(sg.k.B0(configuredName, "@"));
        if (strJ == null) {
            throw new IllegalStateException("Invalid launch argument file path.");
        }
        File fileN = n(serverDir, strJ);
        if (sg.r.R(fileN.getName(), "win_args.txt")) {
            File file = new File(fileN.getParentFile(), "unix_args.txt");
            if (!file.isFile()) {
                if (fileN.isFile()) {
                    throw new IllegalStateException("Windows launch argument file detected. Android requires unix_args.txt.");
                }
                throw new IllegalStateException("Windows-only Forge/NeoForge launch script detected. Android requires a prepared Linux/Unix server folder with unix_args.txt. Run the server pack setup outside McHost, then upload the generated runnable folder.");
            }
            fileN = file;
        } else if (!fileN.isFile()) {
            throw new IllegalStateException("Launch argument file not found: " + fileN.getAbsolutePath());
        }
        ri riVarH = h(serverDir, fileN);
        xf.b bVarR = th.r();
        if (riVarH != null) {
            ?? r7 = riVarH.f4787b;
            ArrayList arrayList = new ArrayList();
            Iterator it = r7.iterator();
            while (it.hasNext()) {
                try {
                    objI = n(serverDir, (String) it.next());
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                File file2 = (File) objI;
                if (file2 != null) {
                    arrayList.add(file2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                File file3 = (File) obj;
                if (file3.isFile() && sg.r.R(file3.getName(), "user_jvm_args.txt")) {
                    arrayList2.add(obj);
                }
            }
            bVarR.addAll(arrayList2);
        }
        File file4 = new File(serverDir, "user_jvm_args.txt");
        if (file4.isFile()) {
            bVarR.add(file4);
        }
        xf.b bVarG = th.g(bVarR);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        ListIterator listIterator = bVarG.listIterator(0);
        while (true) {
            s1.q qVar = (s1.q) listIterator;
            if (!qVar.hasNext()) {
                return new ki(fileN, arrayList3);
            }
            Object next = qVar.next();
            if (hashSet.add(d((File) next))) {
                arrayList3.add(next);
            }
        }
    }

    public static qi m(File file, String str) {
        Object objI;
        String strJ = j(str);
        if (strJ == null) {
            return new qi(null, lj.UNKNOWN_JAVA, "Invalid launch argument file path.");
        }
        try {
            objI = n(file, strJ);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        File file2 = (File) objI;
        if (file2 == null) {
            return new qi(null, f(strJ), "Invalid launch argument file path.");
        }
        if (sg.r.R(file2.getName(), "win_args.txt")) {
            File file3 = new File(file2.getParentFile(), "unix_args.txt");
            if (file3.isFile()) {
                return new qi(file3, f(o(file, file3)), null);
            }
            return file2.isFile() ? new qi(null, f(strJ), "Windows launch argument file detected. Android requires unix_args.txt.") : new qi(null, f(strJ), "Windows-only Forge/NeoForge launch script detected. Android requires a prepared Linux/Unix server folder with unix_args.txt. Run the server pack setup outside McHost, then upload the generated runnable folder.");
        }
        if (file2.isFile()) {
            return new qi(file2, f(strJ), null);
        }
        return new qi(null, f(strJ), "Launch argument file not found: " + file2.getAbsolutePath());
    }

    public static File n(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath())) {
            return file2;
        }
        throw new SecurityException("Invalid launch argument file path.");
    }

    public static String o(File file, File file2) {
        Path path = file.getCanonicalFile().toPath();
        Path path2 = file2.getCanonicalFile().toPath();
        if (!path2.startsWith(path)) {
            throw new SecurityException("Invalid launch argument file path.");
        }
        Path pathRelativize = path.relativize(path2);
        kotlin.jvm.internal.m.e(pathRelativize, "relativize(...)");
        return wf.m.s0(pathRelativize, "/", null, null, null, 62);
    }

    public static ni p(String str) {
        return new ni(false, null, null, str, false, 104);
    }
}
