package cf;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.jar.JarFile;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ye implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ye f5361a = new ye();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f5362b = q7.f4672a;

    public static final void d(String str) throws sc {
        throw new sc("UNSUPPORTED", str, wf.u.f35061a);
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("NeoForge installation changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f5362b;
    }

    /* JADX WARN: Code duplicated, block: B:204:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x012d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cf.r7
    public final pi c(File root) throws IOException {
        String name;
        int i4;
        String str;
        String str2;
        kotlin.jvm.internal.m.f(root, "root");
        if (new File(root, "manifest.json").exists() || new File(root, "modrinth.index.json").exists()) {
            d("Unprepared client export.");
            throw null;
        }
        File[] fileArrListFiles = new File(root, "libraries/net/neoforged/neoforge").listFiles();
        int i10 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                arrayList.add(file);
            }
        }
        File file2 = (File) wf.m.F0(arrayList);
        if (file2 == null || (name = file2.getName()) == null) {
            d("Requires exactly one NeoForge installation.");
            throw null;
        }
        String strI = o5.i(name);
        if (strI == null) {
            d("This NeoForge classpath generation is not enabled.");
            throw null;
        }
        String strO = s.f0.o("libraries/net/neoforged/neoforge/", name, "/unix_args.txt");
        File file3 = new File(root, strO);
        if (file3.isFile()) {
            long length = file3.length();
            if (1 <= length && length < 65537 && file3.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                sg.i iVar = ze.f5435a;
                ArrayList arrayListC = ze.c(hg.l.A(file3));
                int iIndexOf = arrayListC.indexOf("net.neoforged.fml.startup.Server");
                int i11 = 1;
                if (iIndexOf < 1 || arrayListC.lastIndexOf("net.neoforged.fml.startup.Server") != iIndexOf) {
                    d("Unexpected NeoForge entry point.");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                List listG0 = null;
                while (i12 < iIndexOf) {
                    int i13 = i12 + 1;
                    String str3 = (String) arrayListC.get(i12);
                    switch (str3.hashCode()) {
                        case -979822585:
                            if (!str3.equals("-Djava.net.preferIPv6Addresses=system")) {
                                d("Unsupported NeoForge JVM option.");
                                throw null;
                            }
                            arrayList2.add(str3);
                            i12 = i13;
                            break;
                        case -603340387:
                            if (!str3.equals("--add-opens")) {
                                d("Unsupported NeoForge JVM option.");
                                throw null;
                            }
                            i12 += 2;
                            str = (String) wf.m.n0(i13, arrayListC);
                            if (str != null) {
                                d("Missing module option.");
                                throw null;
                            }
                            if (str3.equals("--add-opens")) {
                                str2 = "java.base/java.lang.invoke=ALL-UNNAMED";
                            } else {
                                str2 = "jdk.naming.dns/com.sun.jndi.dns=java.naming";
                            }
                            if (str.equals(str2)) {
                                d("Unsupported NeoForge module access.");
                                throw null;
                            }
                            arrayList2.add(str3);
                            arrayList2.add(str);
                            break;
                            break;
                        case -262048752:
                            if (!str3.equals("-classpath")) {
                                d("Unsupported NeoForge JVM option.");
                                throw null;
                            }
                            if (listG0 != null) {
                                d("Duplicate NeoForge classpath.");
                                throw null;
                            }
                            i12 += 2;
                            String str4 = (String) wf.m.n0(i13, arrayListC);
                            if (str4 == null) {
                                d("Missing classpath.");
                                throw null;
                            }
                            listG0 = sg.k.G0(str4, new char[]{':'}, 6);
                            break;
                            break;
                        case -35404685:
                            if (!str3.equals("--add-exports")) {
                                d("Unsupported NeoForge JVM option.");
                                throw null;
                            }
                            i12 += 2;
                            str = (String) wf.m.n0(i13, arrayListC);
                            if (str != null) {
                                d("Missing module option.");
                                throw null;
                            }
                            if (str3.equals("--add-opens")) {
                                str2 = "java.base/java.lang.invoke=ALL-UNNAMED";
                            } else {
                                str2 = "jdk.naming.dns/com.sun.jndi.dns=java.naming";
                            }
                            if (str.equals(str2)) {
                                d("Unsupported NeoForge module access.");
                                throw null;
                            }
                            arrayList2.add(str3);
                            arrayList2.add(str);
                            break;
                            break;
                        case 39050085:
                            if (!str3.equals("-DlibraryDirectory=libraries")) {
                                d("Unsupported NeoForge JVM option.");
                                throw null;
                            }
                            arrayList2.add(str3);
                            i12 = i13;
                            break;
                        default:
                            d("Unsupported NeoForge JVM option.");
                            throw null;
                    }
                }
                if (listG0 == null) {
                    d("NeoForge classpath missing.");
                    throw null;
                }
                if (listG0.isEmpty() || listG0.size() > 256 || wf.m.f0(listG0).size() != listG0.size()) {
                    d("Invalid NeoForge classpath.");
                    throw null;
                }
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    ze.e(root, (String) it.next());
                }
                Iterator it2 = listG0.iterator();
                int i14 = 0;
                Object obj = null;
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        i4 = i11;
                        if (!sg.r.Y((String) next, "libraries/net/neoforged/fancymodloader/loader/", false)) {
                            i11 = i4;
                        } else if (i14 == 0) {
                            obj = next;
                            i11 = i4;
                            i14 = i11;
                        }
                    } else {
                        i4 = i11;
                        if (i14 == 0) {
                        }
                    }
                    obj = null;
                }
                String str5 = (String) obj;
                if (str5 == null) {
                    d("Ambiguous NeoForge FML loader.");
                    throw null;
                }
                JarFile jarFile = new JarFile(new File(root, str5), false);
                try {
                    if (jarFile.getEntry("net/neoforged/fml/startup/Server.class") == null) {
                        d("NeoForge server entrypoint missing.");
                        throw null;
                    }
                    jarFile.close();
                    List listG1 = wf.m.g0(iIndexOf + 1, arrayListC);
                    if (listG1.size() != 6) {
                        d("Unexpected NeoForge program arguments.");
                        throw null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayListT0 = wf.m.T0(listG1, 2, 2);
                    int size = arrayListT0.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj2 = arrayListT0.get(i15);
                        i15++;
                        ArrayList arrayList3 = arrayListT0;
                        List list = (List) obj2;
                        String str6 = (String) list.get(i10);
                        ArrayList arrayList4 = arrayList2;
                        int i16 = i4;
                        String str7 = (String) list.get(i16);
                        if (!wf.l.W(new String[]{"--fml.neoForgeVersion", "--fml.mcVersion", "--fml.neoFormVersion"}).contains(str6) || linkedHashMap.put(str6, str7) != null) {
                            d("Unknown or duplicate NeoForge argument.");
                            throw null;
                        }
                        i4 = i16;
                        arrayList2 = arrayList4;
                        arrayListT0 = arrayList3;
                        i10 = 0;
                    }
                    ArrayList arrayList5 = arrayList2;
                    if (kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.neoForgeVersion"), name) && kotlin.jvm.internal.m.a(linkedHashMap.get("--fml.mcVersion"), strI)) {
                        String str8 = (String) linkedHashMap.get("--fml.neoFormVersion");
                        if (str8 == null) {
                            str8 = "";
                        }
                        if (x8.b.f("[1-9][0-9]{0,5}", "compile(...)", str8)) {
                            sg.i iVar2 = ze.f5435a;
                            ze.e(root, l.c.j("libraries/net/neoforged/neoforge/", name, "/neoforge-", name, "-universal.jar"));
                            String str9 = "libraries/net/neoforged/minecraft-server-patched/" + name + "/minecraft-server-patched-" + name + ".jar";
                            ze.e(root, str9);
                            File file4 = new File(root, str9);
                            int i17 = 0;
                            JarFile jarFile2 = new JarFile(file4, false);
                            try {
                                JSONObject jSONObject = new JSONObject(d.f0(jarFile2, "version.json"));
                                if (!kotlin.jvm.internal.m.a(jSONObject.getString("id"), strI) || jSONObject.optInt("java_version", 25) != 25 || jarFile2.getEntry("net/minecraft/server/Main.class") == null) {
                                    d("Minecraft patched server metadata differs.");
                                    throw null;
                                }
                                jarFile2.close();
                                File file5 = new File(root, "user_jvm_args.txt");
                                if (file5.exists()) {
                                    if (file5.length() <= 65536) {
                                        ArrayList arrayListC2 = ze.c(hg.l.A(file5));
                                        if (!arrayListC2.isEmpty()) {
                                            int size2 = arrayListC2.size();
                                            while (i17 < size2) {
                                                Object obj3 = arrayListC2.get(i17);
                                                i17++;
                                                String str10 = (String) obj3;
                                                if (x8.b.g("-Xm[sx][0-9]+[mMgG]", "compile(...)", str10, "input", str10)) {
                                                }
                                            }
                                        }
                                    }
                                    d("Custom NeoForge JVM settings require review.");
                                    throw null;
                                }
                                return new pi(strI, name, 25, strO, arrayList5, "net.neoforged.fml.startup.Server", listG1, null, listG0, f5362b, "prepared-neoforge-classpath-v1", 3456);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(jarFile2, th2);
                                    throw th3;
                                }
                            }
                        }
                    }
                    d("Conflicting NeoForge version metadata.");
                    throw null;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(jarFile, th4);
                        throw th5;
                    }
                }
            }
        }
        d("Missing or unsafe NeoForge launch metadata.");
        throw null;
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-neoforge-classpath-v1";
    }
}
