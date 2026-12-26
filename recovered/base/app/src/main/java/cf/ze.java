package cf;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Properties;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f5435a = new sg.i("21\\.[01]\\.[0-9]+");

    public static pi a(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        if (new File(root, "manifest.json").exists() || new File(root, "modrinth.index.json").exists()) {
            d("Client export manifests are not supported; choose the author's complete server pack.");
            throw null;
        }
        File[] fileArrListFiles = new File(root, "libraries/net/neoforged/neoforge").listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (f5435a.e(name)) {
                    arrayList.add(file);
                }
            }
        }
        if (arrayList.size() != 1) {
            d("Requires one fully prepared NeoForge 21.1.x server. Installer-only/bootstrap packs are not supported yet.");
            throw null;
        }
        String name2 = ((File) wf.m.E0(arrayList)).getName();
        kotlin.jvm.internal.m.c(name2);
        String str = sg.r.Y(name2, "21.0.", false) ? "1.21" : "1.21.1";
        String strO = s.f0.o("libraries/net/neoforged/neoforge/", name2, "/unix_args.txt");
        File file2 = new File(root, strO);
        String str2 = "Missing or oversized launch metadata.";
        if (!file2.isFile() || file2.length() > 65536) {
            d("Missing or oversized launch metadata.");
            throw null;
        }
        ArrayList arrayListC = c(hg.l.A(file2));
        int iIndexOf = arrayListC.indexOf("cpw.mods.bootstraplauncher.BootstrapLauncher");
        if (iIndexOf < 1 || arrayListC.lastIndexOf("cpw.mods.bootstraplauncher.BootstrapLauncher") != iIndexOf) {
            d("Unsupported NeoForge entry point.");
            throw null;
        }
        List listI0 = wf.m.I0(arrayListC, iIndexOf);
        f(root, listI0);
        List listG0 = wf.m.g0(iIndexOf + 1, arrayListC);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listG0.size() % 2 != 0) {
            d("Invalid NeoForge program arguments.");
            throw null;
        }
        ArrayList arrayListT0 = wf.m.T0(listG0, 2, 2);
        int size = arrayListT0.size();
        int i4 = 0;
        while (true) {
            List list = listG0;
            String str3 = str2;
            if (i4 >= size) {
                String str4 = strO;
                List list2 = listI0;
                if (!kotlin.jvm.internal.m.a(linkedHashMap.get("--launchTarget"), "forgeserver") || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.mcVersion"), str) || !kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.neoForgeVersion"), name2) || linkedHashMap.size() != 5) {
                    d("This adapter supports only NeoForge 21.1.x for Minecraft 1.21.1 with exact loader metadata.");
                    throw null;
                }
                File file3 = new File(root, "user_jvm_args.txt");
                if (file3.exists()) {
                    if (!file3.isFile() || file3.length() > 65536) {
                        d(str3);
                        throw null;
                    }
                    ArrayList arrayListC2 = c(hg.l.A(file3));
                    if (!arrayListC2.isEmpty()) {
                        int size2 = arrayListC2.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayListC2.get(i10);
                            i10++;
                            String str5 = (String) obj;
                            if (!x8.b.g("-Xm[sx][0-9]+[mMgG]", "compile(...)", str5, "input", str5)) {
                                d("Custom JVM options require review. Only Xms/Xmx are replaced by McHost's RAM setting.");
                                throw null;
                            }
                        }
                    }
                }
                Iterator it = th.F(l.c.j("libraries/net/neoforged/neoforge/", name2, "/neoforge-", name2, "-universal.jar"), l.c.j("libraries/net/neoforged/neoforge/", name2, "/neoforge-", name2, "-server.jar"), l.c.j("libraries/net/minecraft/server/", str, "/server-", str, ".jar")).iterator();
                while (it.hasNext()) {
                    e(root, (String) it.next());
                }
                File[] fileArrListFiles2 = new File(root, "libraries/net/minecraft/server/".concat(str)).listFiles();
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                int length = fileArrListFiles2.length;
                int i11 = 0;
                while (i11 < length) {
                    File file4 = fileArrListFiles2[i11];
                    if (a4.a.z(file4, "getName(...)", ".jar", false) && file4.length() > 0) {
                        return new pi(str, name2, 21, str4, list2, "cpw.mods.bootstraplauncher.BootstrapLauncher", list, null, null, null, null, 16256);
                    }
                    i11++;
                    list = list;
                }
                d("Prepared Minecraft 1.21.1 server libraries are missing.");
                throw null;
            }
            Object obj2 = arrayListT0.get(i4);
            int i12 = i4 + 1;
            List list3 = (List) obj2;
            ArrayList arrayList2 = arrayListT0;
            String str6 = (String) list3.get(0);
            String str7 = strO;
            String str8 = (String) list3.get(1);
            List list4 = listI0;
            if (!wf.l.W(new String[]{"--launchTarget", "--fml.neoForgeVersion", "--fml.fmlVersion", "--fml.mcVersion", "--fml.neoFormVersion"}).contains(str6) || linkedHashMap.put(str6, str8) != null || !x8.b.g("[A-Za-z0-9._-]{1,80}", "compile(...)", str8, "input", str8)) {
                d("Unsupported NeoForge argument: " + str6);
                throw null;
            }
            listG0 = list;
            str2 = str3;
            arrayListT0 = arrayList2;
            i4 = i12;
            strO = str7;
            listI0 = list4;
        }
    }

    public static void b(File root, boolean z2) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        File file = new File(root, "server.properties");
        if (file.length() > 65536) {
            d("Oversized server.properties.");
            throw null;
        }
        Properties properties = new Properties();
        if (file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        if (kotlin.jvm.internal.m.a(properties.getProperty("online-mode", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE), AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE) && kotlin.jvm.internal.m.a(properties.getProperty("enable-rcon", "false"), "false")) {
            String property = properties.getProperty("rcon.password", "");
            kotlin.jvm.internal.m.e(property, "getProperty(...)");
            if (sg.k.s0(property)) {
                hg.l.H(new File(root, "eula.txt"), z2 ? "# Accepted by the user in McHost (Minecraft EULA consent saved in the app).\n# Minecraft EULA: https://aka.ms/MinecraftEULA\neula=true\n" : "# Accept the Minecraft EULA in McHost before first start.\neula=false\n");
                return;
            }
        }
        d("Pack requests offline authentication or RCON credentials. Review these settings with the author before importing.");
        throw null;
    }

    public static ArrayList c(String str) {
        if (str.length() > 65536 || sg.k.f0(str, (char) 0) || sg.k.f0(str, '\\')) {
            d("Unsupported argument file escaping or size.");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = false;
        boolean z8 = false;
        Character chValueOf = null;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z2) {
                if (cCharAt == '\n') {
                    z2 = false;
                }
            } else if (chValueOf == null) {
                if (cCharAt == '\'' || cCharAt == '\"') {
                    chValueOf = Character.valueOf(cCharAt);
                } else if (cCharAt == '#') {
                    if (z8) {
                        arrayList.add(sb2.toString());
                        sg.o.K(sb2);
                        z8 = false;
                    }
                    z2 = true;
                } else if (!l3.F(cCharAt)) {
                    sb2.append(cCharAt);
                } else if (z8) {
                    arrayList.add(sb2.toString());
                    sg.o.K(sb2);
                    z8 = false;
                }
                z8 = true;
            } else if (cCharAt == chValueOf.charValue()) {
                chValueOf = null;
            } else {
                sb2.append(cCharAt);
            }
        }
        if (chValueOf != null) {
            d("Unclosed quote in Java arguments.");
            throw null;
        }
        if (z8) {
            arrayList.add(sb2.toString());
            sg.o.K(sb2);
        }
        return arrayList;
    }

    public static void d(String str) throws sc {
        throw new sc("UNSUPPORTED", str, wf.u.f35061a);
    }

    public static void e(File root, String path) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(path, "path");
        if (sg.r.Y(path, "libraries/", false) && sg.r.P(path, ".jar", false) && !sg.k.f0(path, '\\')) {
            List listG0 = sg.k.G0(path, new char[]{'/'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it.next())) {
                    }
                }
            }
            File file = new File(root, path);
            if (!file.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath()) || !file.isFile() || file.length() == 0) {
                d("Required server library is missing: ".concat(path));
                throw null;
            }
            try {
                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
                try {
                    if (zipInputStream.getNextEntry() != null) {
                        zipInputStream.close();
                        return;
                    }
                    d("Empty JAR: " + path);
                    throw null;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(zipInputStream, th2);
                        throw th3;
                    }
                }
            } catch (ZipException unused) {
                d("Corrupt library: ".concat(path));
                throw null;
            }
            d("Corrupt library: ".concat(path));
            throw null;
        }
        d("Unsafe library path.");
        throw null;
    }

    public static void f(File root, List list) {
        kotlin.jvm.internal.m.f(root, "root");
        int i4 = 0;
        boolean z2 = false;
        while (i4 < list.size()) {
            int i10 = i4 + 1;
            String str = (String) list.get(i4);
            if (kotlin.jvm.internal.m.a(str, "-p") || kotlin.jvm.internal.m.a(str, "--module-path")) {
                if (z2 || i10 >= list.size()) {
                    d("Invalid module path.");
                    throw null;
                }
                i4 += 2;
                g(root, (String) list.get(i10));
                z2 = true;
            } else if (!wf.l.W(new String[]{"--add-modules", "--add-opens", "--add-exports"}).contains(str)) {
                if (sg.r.Y(str, "-DlegacyClassPath=", false)) {
                    g(root, sg.k.K0('=', str, str));
                } else if (!str.equals("-DlibraryDirectory=libraries") && !str.equals("-Dfml.pluginLayerLibraries=") && !str.equals("-Dfml.gameLayerLibraries=") && !str.equals("-Djava.net.preferIPv6Addresses=system") && (!sg.r.Y(str, "-DignoreList=", false) || !x8.b.f("[A-Za-z0-9._,+-]{0,2048}", "compile(...)", sg.k.K0('=', str, str)))) {
                    d("Unsupported JVM option: " + sg.k.T0(80, str) + ". Agents, native hooks and external paths are not accepted.");
                    throw null;
                }
                i4 = i10;
            } else {
                if (i10 >= list.size()) {
                    d("Missing module option value.");
                    throw null;
                }
                i4 += 2;
                String str2 = (String) list.get(i10);
                if (!x8.b.g("[A-Za-z0-9_./=,-]{1,256}", "compile(...)", str2, "input", str2)) {
                    d("Unsupported module option.");
                    throw null;
                }
                if (kotlin.jvm.internal.m.a(str, "--add-modules") && !str2.equals("ALL-MODULE-PATH")) {
                    d("Unsupported modules.");
                    throw null;
                }
            }
        }
        if (z2) {
            return;
        }
        d("NeoForge module path is missing.");
        throw null;
    }

    public static void g(File file, String str) throws IOException {
        if (sg.k.s0(str)) {
            d("Empty library path.");
            throw null;
        }
        Iterator it = sg.k.G0(str, new char[]{':'}, 6).iterator();
        while (it.hasNext()) {
            e(file, (String) it.next());
        }
    }
}
