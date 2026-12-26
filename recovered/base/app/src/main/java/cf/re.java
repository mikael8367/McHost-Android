package cf;

import com.google.android.gms.internal.ads.zu;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.StringReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class re implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final re f4775a = new re();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f4776b = q7.f4674c;

    public static final void d(String str) throws sc {
        throw new sc("UNSUPPORTED", str, wf.u.f35061a);
    }

    public static final File e(File file, String str) throws sc {
        if (!sg.k.s0(str) && !sg.k.J0(str) && !sg.k.f0(str, ':') && !sg.k.f0(str, '\\')) {
            List listG0 = sg.k.G0(str, new char[]{'/'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it.next())) {
                    }
                }
            }
            File file2 = new File(file, str);
            if (file2.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath()) && file2.isFile()) {
                return file2;
            }
            d("Fabric server library missing: ".concat(str));
            throw null;
        }
        d("Unsafe Fabric path.");
        throw null;
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Fabric layout changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f4776b;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x030a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0316  */
    /* JADX WARN: Code duplicated, block: B:158:0x0396  */
    /* JADX WARN: Code duplicated, block: B:163:0x03ae A[Catch: all -> 0x0480, TRY_ENTER, TryCatch #0 {all -> 0x0480, blocks: (B:160:0x03a4, B:163:0x03ae, B:166:0x03b8, B:170:0x03c9, B:172:0x03d3), top: B:315:0x03a4 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b8 A[Catch: all -> 0x0480, TryCatch #0 {all -> 0x0480, blocks: (B:160:0x03a4, B:163:0x03ae, B:166:0x03b8, B:170:0x03c9, B:172:0x03d3), top: B:315:0x03a4 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0417  */
    /* JADX WARN: Code duplicated, block: B:238:0x04bf A[LOOP:7: B:156:0x0390->B:238:0x04bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:246:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:249:0x050c  */
    /* JADX WARN: Code duplicated, block: B:251:0x051e A[LOOP:10: B:250:0x051c->B:251:0x051e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:254:0x0534 A[EDGE_INSN: B:254:0x0534->B:124:0x02b0 BREAK  A[LOOP:7: B:156:0x0390->B:238:0x04bf]] */
    /* JADX WARN: Code duplicated, block: B:258:0x0564  */
    /* JADX WARN: Code duplicated, block: B:260:0x0584  */
    /* JADX WARN: Code duplicated, block: B:261:0x0588  */
    /* JADX WARN: Code duplicated, block: B:264:0x05ab A[LOOP:11: B:256:0x055e->B:264:0x05ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x05be  */
    /* JADX WARN: Code duplicated, block: B:269:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:375:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x04ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:? A[LOOP:9: B:240:0x04d0->B:390:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x059a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cf.r7
    public final pi c(File root) throws Throwable {
        x3 x3VarE;
        File file;
        File[] fileArrListFiles;
        int i4;
        List<File> listH0;
        Iterator it;
        Throwable th2;
        ArrayList arrayList;
        Iterator it2;
        boolean z2;
        Throwable th3;
        int size;
        int i10;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet;
        e4 e4Var;
        long j;
        int iQ;
        String strE;
        Set setR0;
        c4 c4VarH;
        d4 d4Var;
        ArrayList arrayList3;
        int size2;
        int i11;
        File file2;
        Boolean boolM;
        String strE2;
        Throwable th4;
        File file3;
        String str;
        Object objI;
        JarFile jarFile;
        Throwable th5;
        ZipEntry entry;
        long size3;
        Object objOpt;
        List listE;
        File file4;
        String str2 = "fabric.mod.json";
        kotlin.jvm.internal.m.f(root, "root");
        boolean z8 = false;
        JarFile jarFile2 = new JarFile(e(root, "fabric-server-launch.jar"), false);
        try {
            byte[] bytes = d.f0(jarFile2, "META-INF/MANIFEST.MF").getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            Manifest manifest = new Manifest(new ByteArrayInputStream(bytes));
            Throwable th6 = null;
            if (!kotlin.jvm.internal.m.a(manifest.getMainAttributes().getValue("Main-Class"), "net.fabricmc.loader.impl.launch.server.FabricServerLauncher")) {
                d("Unsupported Fabric bootstrap format.");
                throw null;
            }
            Properties properties = new Properties();
            StringReader stringReader = new StringReader(d.f0(jarFile2, "fabric-server-launch.properties"));
            try {
                properties.load(stringReader);
                stringReader.close();
                if (!kotlin.jvm.internal.m.a(properties.getProperty("launch.mainClass"), "net.fabricmc.loader.impl.launch.knot.KnotServer")) {
                    d("Unsupported Fabric main class.");
                    throw null;
                }
                String value = manifest.getMainAttributes().getValue("Class-Path");
                if (value == null) {
                    d("Fabric classpath missing.");
                    throw null;
                }
                List listG0 = sg.k.G0(value, new char[]{' '}, 6);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : listG0) {
                    if (!sg.k.s0((String) obj)) {
                        arrayList4.add(obj);
                    }
                }
                jarFile2.close();
                if (arrayList4.isEmpty() || arrayList4.size() > 256 || wf.m.f0(arrayList4).size() != arrayList4.size()) {
                    d("Invalid Fabric library list.");
                    throw null;
                }
                int size4 = arrayList4.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj2 = arrayList4.get(i12);
                    i12++;
                    String str3 = (String) obj2;
                    if (!sg.r.Y(str3, "libraries/", false) || !sg.r.P(str3, ".jar", false)) {
                        d("Unexpected Fabric classpath entry.");
                        throw null;
                    }
                    JarFile jarFile3 = new JarFile(e(root, str3));
                    try {
                        if (!jarFile3.entries().hasMoreElements()) {
                            d("Empty Fabric library.");
                            throw null;
                        }
                        jarFile3.close();
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            v6.a.e(jarFile3, th7);
                            throw th8;
                        }
                    }
                }
                int size5 = arrayList4.size();
                boolean z10 = false;
                int i13 = 0;
                Object obj3 = null;
                while (true) {
                    if (i13 >= size5) {
                        if (!z10) {
                            break;
                        }
                        break;
                    }
                    Object obj4 = arrayList4.get(i13);
                    i13++;
                    if (sg.r.Y((String) obj4, "libraries/net/fabricmc/fabric-loader/", false)) {
                        if (!z10) {
                            z10 = true;
                            obj3 = obj4;
                        }
                    }
                    obj3 = null;
                    break;
                }
                String str4 = (String) obj3;
                if (str4 == null) {
                    d("Ambiguous Fabric loader version.");
                    throw null;
                }
                JarFile jarFile4 = new JarFile(e(root, str4), false);
                try {
                    String string = new JSONObject(d.f0(jarFile4, "fabric.mod.json")).getString("version");
                    jarFile4.close();
                    kotlin.jvm.internal.m.c(string);
                    Pattern patternCompile = Pattern.compile("[0-9]+\\.[0-9]+\\.[0-9]+");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(string).matches() || !str4.equals(l.c.j("libraries/net/fabricmc/fabric-loader/", string, "/fabric-loader-", string, ".jar"))) {
                        d("Conflicting Fabric loader metadata.");
                        throw null;
                    }
                    File file5 = new File(root, "fabric-server-launcher.properties");
                    Properties properties2 = new Properties();
                    if (file5.exists()) {
                        if (file5.length() > 65536) {
                            d("Oversized Fabric settings.");
                            throw null;
                        }
                        FileInputStream fileInputStream = new FileInputStream(file5);
                        try {
                            properties2.load(fileInputStream);
                            fileInputStream.close();
                            Set setKeySet = properties2.keySet();
                            kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                            Set set = setKeySet;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it3 = set.iterator();
                                while (it3.hasNext()) {
                                    if (!kotlin.jvm.internal.m.a(it3.next(), "serverJar")) {
                                        d("Unrecognized Fabric launcher settings.");
                                        throw null;
                                    }
                                }
                            }
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                v6.a.e(fileInputStream, th9);
                                throw th10;
                            }
                        }
                    }
                    String property = properties2.getProperty("serverJar", "server.jar");
                    kotlin.jvm.internal.m.c(property);
                    JarFile jarFile5 = new JarFile(e(root, property), false);
                    try {
                        JSONObject jSONObject = new JSONObject(d.f0(jarFile5, "version.json"));
                        jarFile5.close();
                        String string2 = jSONObject.getString("id");
                        Integer numX = jg.x(string2, f4776b);
                        if (numX == null) {
                            d("Minecraft Java requirements are unknown.");
                            throw null;
                        }
                        int iIntValue = numX.intValue();
                        if (jSONObject.optInt("java_version", iIntValue) > iIntValue) {
                            d("Minecraft Java metadata conflicts with runtime requirement.");
                            throw null;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size6 = arrayList4.size();
                        int i14 = 0;
                        while (i14 < size6) {
                            Object obj5 = arrayList4.get(i14);
                            i14++;
                            Throwable th11 = th6;
                            if (sg.r.Y((String) obj5, "libraries/net/fabricmc/intermediary/", false)) {
                                arrayList5.add(obj5);
                            }
                            th6 = th11;
                        }
                        Throwable th12 = th6;
                        kotlin.jvm.internal.m.c(string2);
                        String strW = e1.w(string2);
                        if (!arrayList5.equals(th.E("libraries/net/fabricmc/intermediary/" + strW + "/intermediary-" + strW + ".jar"))) {
                            d("Minecraft and Fabric intermediary generations differ.");
                            throw th12;
                        }
                        int i15 = 21;
                        if (iIntValue == 17 && x8.b.f("1\\.(?:18|19|20)(?:\\.[0-9]+)?", "compile(...)", string2) && x8.b.f("0\\.19\\.[0-9]+", "compile(...)", string)) {
                            file = new File(root, "mods");
                            if (!file.isDirectory()) {
                                fileArrListFiles = file.listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                ArrayList arrayList6 = new ArrayList();
                                while (i4 < r7) {
                                    if (!file.isFile()) {
                                    }
                                }
                                listH0 = wf.m.H0(arrayList6, new b(7));
                                if (listH0.size() > 512) {
                                    it = listH0.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            file4 = (File) it.next();
                                            if (!Files.isSymbolicLink(file4.toPath())) {
                                            }
                                            x3VarE = c1.e(iIntValue, "UNSAFE_MOD_PATH", file4, null, null, 24);
                                            break;
                                        }
                                        th2 = th12;
                                        arrayList = new ArrayList();
                                        it2 = listH0.iterator();
                                        z2 = false;
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                th4 = th2;
                                                file3 = (File) it2.next();
                                                jarFile = new JarFile(file3, z8);
                                                if (jarFile.size() <= 65536) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                entry = jarFile.getEntry(str2);
                                                if (entry != null) {
                                                    size3 = entry.getSize();
                                                    if (1 <= size3) {
                                                    }
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                str = str2;
                                                jarFile.close();
                                                objI = vf.r.f34459a;
                                                if (objI instanceof vf.h) {
                                                    x3VarE = c1.e(iIntValue, "ROOT_METADATA_UNVERIFIED", file3, null, null, 24);
                                                    break;
                                                }
                                                th2 = th4;
                                                str2 = str;
                                                z8 = false;
                                                th5 = th;
                                                throw th5;
                                            }
                                            th3 = th2;
                                            size = arrayList.size();
                                            i10 = 0;
                                            while (true) {
                                                if (i10 < size) {
                                                    if (!z2) {
                                                        arrayList3 = new ArrayList(wf.n.T(arrayList, 10));
                                                        size2 = arrayList.size();
                                                        i11 = 0;
                                                        while (i11 < size2) {
                                                            Object obj6 = arrayList.get(i11);
                                                            i11++;
                                                            arrayList3.add((List) ((vf.g) obj6).f34446b);
                                                        }
                                                        if (c1.q(iIntValue, arrayList3) != i15) {
                                                            x3VarE = c1.e(iIntValue, "NO_NEWER_JAVA_REQUEST", null, null, null, 28);
                                                            break;
                                                        }
                                                    }
                                                    arrayList2 = new ArrayList();
                                                    linkedHashSet = new LinkedHashSet();
                                                    e4Var = new e4();
                                                    e4Var.f3573a = 0L;
                                                    j = 67108864;
                                                    while (r3.hasNext()) {
                                                        kotlin.jvm.internal.m.c(file);
                                                        long jMin = Math.min(j, 33554432L);
                                                        setR0 = wf.m.R0(linkedHashSet);
                                                        c4VarH = d.H(file, jMin, true, new zu(setR0, e4Var));
                                                        if (c4VarH == null) {
                                                            d4Var = th3;
                                                        } else {
                                                            linkedHashSet.clear();
                                                            linkedHashSet.addAll(setR0);
                                                            d4Var = new d4(c4VarH.f3362f, c4VarH.f3363g);
                                                        }
                                                        if (d4Var == 0) {
                                                            x3VarE = c1.e(iIntValue, "NESTED_GRAPH_UNVERIFIED", file, null, Long.valueOf(j), 8);
                                                            break;
                                                        }
                                                        j -= d4Var.f3477b;
                                                        arrayList2.addAll(d4Var.f3476a);
                                                        string2 = string2;
                                                    }
                                                    string2 = string2;
                                                    iQ = c1.q(iIntValue, arrayList2);
                                                    if (iQ == i15) {
                                                        strE = l.c.e(i15, "SELECTED_JAVA_");
                                                    } else {
                                                        strE = "NESTED_BASELINE_OR_CONFLICT";
                                                    }
                                                    x3VarE = new x3(iQ, strE, null, null, null);
                                                    break;
                                                }
                                                Object obj7 = arrayList.get(i10);
                                                i10++;
                                                vf.g gVar = (vf.g) obj7;
                                                file2 = (File) gVar.f34445a;
                                                boolM = c1.m(i15, (List) gVar.f34446b);
                                                if (!kotlin.jvm.internal.m.a(boolM, Boolean.TRUE)) {
                                                    if (boolM == null) {
                                                        strE2 = "ROOT_JAVA_PREDICATE_UNKNOWN";
                                                    } else {
                                                        strE2 = l.c.e(i15, "ROOT_REJECTS_JAVA_");
                                                    }
                                                    x3VarE = c1.e(iIntValue, strE2, file2, null, null, 24);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    x3VarE = c1.e(iIntValue, "MOD_COUNT_LIMIT", null, Long.valueOf(listH0.size()), 512L, 4);
                                }
                            } else {
                                x3VarE = c1.e(iIntValue, "NO_MOD_DIRECTORY", null, null, null, 28);
                            }
                            string2 = string2;
                            break;
                        }
                        if (iIntValue == 21 && x8.b.f("1\\.21(?:\\.[0-9]+)?", "compile(...)", string2) && x8.b.f("0\\.19\\.[0-9]+", "compile(...)", string)) {
                            i15 = 25;
                            file = new File(root, "mods");
                            if (!file.isDirectory()) {
                                fileArrListFiles = file.listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                ArrayList arrayList7 = new ArrayList();
                                for (File file6 : fileArrListFiles) {
                                    if (!file6.isFile() && hg.l.v(file6).equalsIgnoreCase("jar")) {
                                        arrayList7.add(file6);
                                    }
                                }
                                listH0 = wf.m.H0(arrayList7, new b(7));
                                if (listH0.size() > 512) {
                                    it = listH0.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            file4 = (File) it.next();
                                            if (!Files.isSymbolicLink(file4.toPath()) || !file4.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                                                x3VarE = c1.e(iIntValue, "UNSAFE_MOD_PATH", file4, null, null, 24);
                                                break;
                                            }
                                            if (file4.length() > 268435456) {
                                                Long lValueOf = Long.valueOf(file4.length());
                                                String name = file4.getName();
                                                string2 = string2;
                                                x3VarE = new x3(iIntValue, "ROOT_SIZE_LIMIT", name != null ? sg.k.T0(128, name) : th12, lValueOf, 268435456L);
                                                break;
                                            }
                                        } else {
                                            th2 = th12;
                                            arrayList = new ArrayList();
                                            it2 = listH0.iterator();
                                            z2 = false;
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    th3 = th2;
                                                    size = arrayList.size();
                                                    i10 = 0;
                                                    while (true) {
                                                        if (i10 < size) {
                                                            if (!z2) {
                                                                arrayList3 = new ArrayList(wf.n.T(arrayList, 10));
                                                                size2 = arrayList.size();
                                                                i11 = 0;
                                                                while (i11 < size2) {
                                                                    Object obj8 = arrayList.get(i11);
                                                                    i11++;
                                                                    arrayList3.add((List) ((vf.g) obj8).f34446b);
                                                                }
                                                                if (c1.q(iIntValue, arrayList3) != i15) {
                                                                    x3VarE = c1.e(iIntValue, "NO_NEWER_JAVA_REQUEST", null, null, null, 28);
                                                                    break;
                                                                }
                                                            }
                                                            arrayList2 = new ArrayList();
                                                            linkedHashSet = new LinkedHashSet();
                                                            e4Var = new e4();
                                                            e4Var.f3573a = 0L;
                                                            j = 67108864;
                                                            for (File file7 : listH0) {
                                                                kotlin.jvm.internal.m.c(file7);
                                                                long jMin2 = Math.min(j, 33554432L);
                                                                setR0 = wf.m.R0(linkedHashSet);
                                                                c4VarH = d.H(file7, jMin2, true, new zu(setR0, e4Var));
                                                                if (c4VarH == null) {
                                                                    d4Var = th3;
                                                                } else {
                                                                    linkedHashSet.clear();
                                                                    linkedHashSet.addAll(setR0);
                                                                    d4Var = new d4(c4VarH.f3362f, c4VarH.f3363g);
                                                                }
                                                                if (d4Var == 0) {
                                                                    x3VarE = c1.e(iIntValue, "NESTED_GRAPH_UNVERIFIED", file7, null, Long.valueOf(j), 8);
                                                                    break;
                                                                }
                                                                j -= d4Var.f3477b;
                                                                arrayList2.addAll(d4Var.f3476a);
                                                                string2 = string2;
                                                            }
                                                            string2 = string2;
                                                            iQ = c1.q(iIntValue, arrayList2);
                                                            if (iQ == i15) {
                                                                strE = l.c.e(i15, "SELECTED_JAVA_");
                                                            } else {
                                                                strE = "NESTED_BASELINE_OR_CONFLICT";
                                                            }
                                                            x3VarE = new x3(iQ, strE, null, null, null);
                                                            break;
                                                        }
                                                        Object obj9 = arrayList.get(i10);
                                                        i10++;
                                                        vf.g gVar2 = (vf.g) obj9;
                                                        file2 = (File) gVar2.f34445a;
                                                        boolM = c1.m(i15, (List) gVar2.f34446b);
                                                        if (!kotlin.jvm.internal.m.a(boolM, Boolean.TRUE)) {
                                                            if (boolM == null) {
                                                                strE2 = "ROOT_JAVA_PREDICATE_UNKNOWN";
                                                            } else {
                                                                strE2 = l.c.e(i15, "ROOT_REJECTS_JAVA_");
                                                            }
                                                            x3VarE = c1.e(iIntValue, strE2, file2, null, null, 24);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    th4 = th2;
                                                    file3 = (File) it2.next();
                                                    try {
                                                        jarFile = new JarFile(file3, z8);
                                                        try {
                                                            if (jarFile.size() <= 65536) {
                                                                throw new IllegalArgumentException("Failed requirement.");
                                                            }
                                                            entry = jarFile.getEntry(str2);
                                                            if (entry != null) {
                                                                str = str2;
                                                            } else {
                                                                size3 = entry.getSize();
                                                                if (1 <= size3 || size3 >= 65537) {
                                                                    throw new IllegalArgumentException("Failed requirement.");
                                                                }
                                                                String strF0 = d.f0(jarFile, str2);
                                                                a6 a6VarC = x5.c(strF0);
                                                                if (a6VarC == null) {
                                                                    throw new IllegalStateException("Unrecognized Fabric metadata");
                                                                }
                                                                JSONObject jSONObjectA = y3.a(strF0);
                                                                str = str2;
                                                                try {
                                                                    if (!a6VarC.f3208c.equals("client")) {
                                                                        if (a6VarC.f3209d == 1) {
                                                                            try {
                                                                                if (jSONObjectA.has("jars")) {
                                                                                    JSONArray jSONArray = jSONObjectA.getJSONArray("jars");
                                                                                    if (jSONArray.length() > 128) {
                                                                                        throw new IllegalArgumentException("Failed requirement.");
                                                                                    }
                                                                                    z2 = z2 || jSONArray.length() > 0;
                                                                                }
                                                                            } catch (Throwable th13) {
                                                                                th = th13;
                                                                                th5 = th;
                                                                                throw th5;
                                                                            }
                                                                        }
                                                                        JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(a6VarC.f3210e);
                                                                        if (jSONObjectOptJSONObject != null && (objOpt = jSONObjectOptJSONObject.opt("java")) != null) {
                                                                            if (objOpt instanceof String) {
                                                                                listE = th.E(objOpt);
                                                                            } else {
                                                                                if (!(objOpt instanceof JSONArray)) {
                                                                                    throw new IllegalStateException("Invalid Java dependency");
                                                                                }
                                                                                pg.g gVarL = l3.L(0, ((JSONArray) objOpt).length());
                                                                                ArrayList arrayList8 = new ArrayList(wf.n.T(gVarL, 10));
                                                                                pg.f it4 = gVarL.iterator();
                                                                                while (it4.f29952c) {
                                                                                    arrayList8.add(((JSONArray) objOpt).getString(it4.nextInt()));
                                                                                }
                                                                                listE = arrayList8;
                                                                            }
                                                                            arrayList.add(new vf.g(file3, listE));
                                                                        }
                                                                    }
                                                                } catch (Throwable th14) {
                                                                    th = th14;
                                                                }
                                                            }
                                                            try {
                                                                jarFile.close();
                                                                objI = vf.r.f34459a;
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                                objI = n5.i(th);
                                                            }
                                                            if (objI instanceof vf.h) {
                                                                x3VarE = c1.e(iIntValue, "ROOT_METADATA_UNVERIFIED", file3, null, null, 24);
                                                                break;
                                                            }
                                                            th2 = th4;
                                                            str2 = str;
                                                            z8 = false;
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                            str = str2;
                                                        }
                                                        th5 = th;
                                                        try {
                                                            throw th5;
                                                        } catch (Throwable th17) {
                                                            v6.a.e(jarFile, th5);
                                                            throw th17;
                                                        }
                                                    } catch (Throwable th18) {
                                                        th = th18;
                                                        str = str2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    x3VarE = c1.e(iIntValue, "MOD_COUNT_LIMIT", null, Long.valueOf(listH0.size()), 512L, 4);
                                }
                            } else {
                                x3VarE = c1.e(iIntValue, "NO_MOD_DIRECTORY", null, null, null, 28);
                            }
                            string2 = string2;
                            break;
                        }
                        string2 = string2;
                        x3VarE = c1.e(iIntValue, "GENERATION_NOT_ELIGIBLE", null, null, null, 28);
                        int i16 = x3VarE.f5235a;
                        p7 p7Var = p7.f4570a;
                        wf.t tVar = wf.t.f35060a;
                        return new pi(string2, string, i16, "", tVar, "", tVar, "fabric-server-launch.jar", null, f4776b, "prepared-fabric-v1", 3584);
                    } catch (Throwable th19) {
                        try {
                            throw th19;
                        } catch (Throwable th20) {
                            v6.a.e(jarFile5, th19);
                            throw th20;
                        }
                    }
                } catch (Throwable th21) {
                    try {
                        throw th21;
                    } catch (Throwable th22) {
                        v6.a.e(jarFile4, th21);
                        throw th22;
                    }
                }
            } catch (Throwable th23) {
                try {
                    throw th23;
                } catch (Throwable th24) {
                    v6.a.e(stringReader, th23);
                    throw th24;
                }
            }
        } catch (Throwable th25) {
            try {
                throw th25;
            } catch (Throwable th26) {
                v6.a.e(jarFile2, th25);
                throw th26;
            }
        }
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-fabric-v1";
    }
}
