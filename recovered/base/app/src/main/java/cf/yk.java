package cf;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f5393a = new sg.i("[A-Za-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5394b = wf.l.W(new String[]{"plugins", "libraries", "versions", "cache", "config", "logs", "crash-reports", "mods", "bundler", "debug"});

    public static void a(File file, File file2, File file3, kg.a aVar) throws IOException {
        aVar.invoke();
        if (kotlin.jvm.internal.m.a(file2, new File(file, ".mchost-backup-v1"))) {
            return;
        }
        if (Files.isSymbolicLink(file2.toPath())) {
            throw new IllegalStateException("World contains a symbolic link");
        }
        if (file2.isDirectory()) {
            if (!file3.isDirectory() && !file3.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles == null) {
                throw new IllegalStateException("Cannot list world directory");
            }
            for (File file4 : fileArrListFiles) {
                kotlin.jvm.internal.m.c(file4);
                a(file, file4, new File(file3, file4.getName()), aVar);
            }
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    aVar.invoke();
                    int i4 = fileInputStream.read(bArr);
                    if (i4 < 0) {
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i4);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        v6.a.e(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(fileOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static void b(File source, File destination, vk vkVar, kg.a aVar) throws IOException {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(destination, "destination");
        if (!source.isDirectory()) {
            throw new IllegalArgumentException("World directory is missing");
        }
        if (Files.isSymbolicLink(source.toPath())) {
            throw new IllegalStateException("World contains a symbolic link");
        }
        File canonicalFile = source.getCanonicalFile();
        File canonicalFile2 = destination.getCanonicalFile();
        if (!kotlin.jvm.internal.m.a(canonicalFile2, canonicalFile)) {
            String path = canonicalFile2.getPath();
            StringBuilder sbP = l.c.p(path, "getPath(...)");
            sbP.append(canonicalFile.getPath());
            sbP.append(File.separator);
            if (!sg.r.Y(path, sbP.toString(), false)) {
                if (canonicalFile2.exists()) {
                    throw new IllegalStateException("Backup destination already exists");
                }
                File parentFile = canonicalFile2.getParentFile();
                if (parentFile == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                    throw new IllegalStateException("Cannot create backup directory");
                }
                vk vkVar2 = new File(canonicalFile, ".mchost-backup-v1").exists() ? h(canonicalFile, aVar).f5225c : null;
                if (vkVar == null) {
                    vkVar = vkVar2;
                }
                if (vkVar != null) {
                    vkVar.a();
                }
                ArrayList arrayList = new ArrayList();
                e(aVar, canonicalFile, arrayList, canonicalFile, 0);
                int size = arrayList.size();
                long jAddExact = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    jAddExact = Math.addExact(jAddExact, ((File) obj).length());
                }
                long usableSpace = parentFile.getUsableSpace();
                if (usableSpace <= jAddExact || usableSpace - jAddExact <= 16777216) {
                    throw new IllegalStateException("Not enough space for a safe backup");
                }
                File file = new File(parentFile, "." + canonicalFile2.getName() + '.' + UUID.randomUUID() + ".part");
                if (!file.mkdir()) {
                    throw new IllegalStateException("Check failed.");
                }
                try {
                    a(source, source, file, aVar);
                    ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        File file2 = (File) obj2;
                        arrayList2.add(new vf.g(hg.l.w(hg.l.B(file2, canonicalFile)), file2));
                    }
                    j(file, arrayList2, aVar, new uk(vkVar, 1));
                    h(file, aVar);
                    aVar.invoke();
                    Files.move(file.toPath(), canonicalFile2.toPath(), StandardCopyOption.ATOMIC_MOVE);
                    return;
                } finally {
                    hg.l.u(file);
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c A[LOOP:1: B:18:0x0056->B:20:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4 A[LOOP:2: B:24:0x0089->B:36:0x00f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174 A[LOOP:4: B:59:0x016e->B:61:0x0174, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc A[LOOP:5: B:66:0x01ba->B:67:0x01bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x026c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0274  */
    /* JADX WARN: Code duplicated, block: B:92:0x027c  */
    public static void c(List list, File destination, vk vkVar, kg.a aVar) throws IOException {
        ArrayList arrayList;
        int i4;
        Iterator it;
        File canonicalFile;
        ArrayList arrayList2;
        Iterator it2;
        File parentFile;
        ArrayList arrayList3;
        int size;
        int i10;
        int size2;
        long jAddExact;
        int i11;
        long usableSpace;
        String str;
        File file;
        ArrayList arrayList4;
        String str2;
        File file2;
        File canonicalFile2;
        String path;
        StringBuilder sbP;
        String str3;
        String path2;
        StringBuilder sbP2;
        kotlin.jvm.internal.m.f(destination, "destination");
        vf.g gVar = (vf.g) wf.m.m0(list);
        if (kotlin.jvm.internal.m.a(gVar != null ? (String) gVar.f34445a : null, "world")) {
            if (list.isEmpty()) {
                i4 = 10;
                arrayList = new ArrayList(wf.n.T(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((vf.g) it.next()).f34445a);
                }
                if (wf.m.S0(arrayList).size() == list.size()) {
                    canonicalFile = destination.getCanonicalFile();
                    arrayList2 = new ArrayList(wf.n.T(list, 10));
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        vf.g gVar2 = (vf.g) it2.next();
                        str2 = (String) gVar2.f34445a;
                        file2 = (File) gVar2.f34446b;
                        if (file2.isDirectory()) {
                            throw new IllegalArgumentException("World directory is missing");
                        }
                        if (!Files.isSymbolicLink(file2.toPath())) {
                            throw new IllegalStateException("World contains a symbolic link");
                        }
                        canonicalFile2 = file2.getCanonicalFile();
                        if (!kotlin.jvm.internal.m.a(canonicalFile, canonicalFile2)) {
                            path = canonicalFile.getPath();
                            sbP = l.c.p(path, "getPath(...)");
                            sbP.append(canonicalFile2.getPath());
                            str3 = File.separator;
                            sbP.append(str3);
                            if (!sg.r.Y(path, sbP.toString(), false)) {
                                path2 = canonicalFile2.getPath();
                                sbP2 = l.c.p(path2, "getPath(...)");
                                sbP2.append(canonicalFile.getPath());
                                sbP2.append(str3);
                                if (!sg.r.Y(path2, sbP2.toString(), false)) {
                                    ArrayList arrayList5 = new ArrayList();
                                    e(aVar, canonicalFile2, arrayList5, canonicalFile2, 0);
                                    arrayList2.add(new vf.l(str2, canonicalFile2, arrayList5));
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!canonicalFile.exists()) {
                        throw new IllegalStateException("Backup destination already exists");
                    }
                    parentFile = canonicalFile.getParentFile();
                    if (parentFile != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    if (parentFile.isDirectory() && !parentFile.mkdirs()) {
                        throw new IllegalStateException("Cannot create backup directory");
                    }
                    if (vkVar != null) {
                        vkVar.a();
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList2.get(i10);
                        i10++;
                        vf.l lVar = (vf.l) obj;
                        str = (String) lVar.f34455a;
                        file = (File) lVar.f34456b;
                        List<File> list2 = (List) lVar.f34457c;
                        arrayList4 = new ArrayList(wf.n.T(list2, i4));
                        for (File file3 : list2) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append('/');
                            kotlin.jvm.internal.m.c(file);
                            sb2.append(hg.l.w(hg.l.B(file3, file)));
                            arrayList4.add(new vf.g(sb2.toString(), file3));
                        }
                        wf.r.Y(arrayList4, arrayList3);
                        i4 = 10;
                    }
                    if (arrayList3.size() <= 100000) {
                        throw new IllegalStateException("World has too many files for a backup");
                    }
                    size2 = arrayList3.size();
                    jAddExact = 0;
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList3.get(i11);
                        i11++;
                        jAddExact = Math.addExact(jAddExact, ((File) ((vf.g) obj2).f34446b).length());
                    }
                    usableSpace = parentFile.getUsableSpace();
                    if (usableSpace > jAddExact || usableSpace - jAddExact <= 16777216) {
                        throw new IllegalStateException("Not enough space for a safe backup");
                    }
                    File file4 = new File(parentFile, "." + canonicalFile.getName() + '.' + UUID.randomUUID() + ".part");
                    if (!file4.mkdir()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    try {
                        int size3 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj3 = arrayList2.get(i12);
                            i12++;
                            vf.l lVar2 = (vf.l) obj3;
                            String str4 = (String) lVar2.f34455a;
                            File file5 = (File) lVar2.f34456b;
                            kotlin.jvm.internal.m.c(file5);
                            a(file5, file5, new File(file4, str4), aVar);
                        }
                        j(file4, arrayList3, aVar, new uk(vkVar, 0));
                        h(file4, aVar);
                        aVar.invoke();
                        Files.move(file4.toPath(), canonicalFile.toPath(), StandardCopyOption.ATOMIC_MOVE);
                        return;
                    } finally {
                        hg.l.u(file4);
                    }
                }
            } else {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (i((String) ((vf.g) it3.next()).f34445a)) {
                    }
                }
                i4 = 10;
                arrayList = new ArrayList(wf.n.T(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((vf.g) it.next()).f34445a);
                }
                if (wf.m.S0(arrayList).size() == list.size()) {
                    canonicalFile = destination.getCanonicalFile();
                    arrayList2 = new ArrayList(wf.n.T(list, 10));
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        vf.g gVar3 = (vf.g) it2.next();
                        str2 = (String) gVar3.f34445a;
                        file2 = (File) gVar3.f34446b;
                        if (file2.isDirectory()) {
                            throw new IllegalArgumentException("World directory is missing");
                        }
                        if (!Files.isSymbolicLink(file2.toPath())) {
                            throw new IllegalStateException("World contains a symbolic link");
                        }
                        canonicalFile2 = file2.getCanonicalFile();
                        if (!kotlin.jvm.internal.m.a(canonicalFile, canonicalFile2)) {
                            path = canonicalFile.getPath();
                            sbP = l.c.p(path, "getPath(...)");
                            sbP.append(canonicalFile2.getPath());
                            str3 = File.separator;
                            sbP.append(str3);
                            if (!sg.r.Y(path, sbP.toString(), false)) {
                                path2 = canonicalFile2.getPath();
                                sbP2 = l.c.p(path2, "getPath(...)");
                                sbP2.append(canonicalFile.getPath());
                                sbP2.append(str3);
                                if (!sg.r.Y(path2, sbP2.toString(), false)) {
                                    ArrayList arrayList6 = new ArrayList();
                                    e(aVar, canonicalFile2, arrayList6, canonicalFile2, 0);
                                    arrayList2.add(new vf.l(str2, canonicalFile2, arrayList6));
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!canonicalFile.exists()) {
                        throw new IllegalStateException("Backup destination already exists");
                    }
                    parentFile = canonicalFile.getParentFile();
                    if (parentFile != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    if (parentFile.isDirectory()) {
                    }
                    if (vkVar != null) {
                        vkVar.a();
                    }
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList2.get(i10);
                        i10++;
                        vf.l lVar3 = (vf.l) obj4;
                        str = (String) lVar3.f34455a;
                        file = (File) lVar3.f34456b;
                        List<File> list3 = (List) lVar3.f34457c;
                        arrayList4 = new ArrayList(wf.n.T(list3, i4));
                        while (r10.hasNext()) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(str);
                            sb3.append('/');
                            kotlin.jvm.internal.m.c(file);
                            sb3.append(hg.l.w(hg.l.B(file3, file)));
                            arrayList4.add(new vf.g(sb3.toString(), file3));
                        }
                        wf.r.Y(arrayList4, arrayList3);
                        i4 = 10;
                    }
                    if (arrayList3.size() <= 100000) {
                        throw new IllegalStateException("World has too many files for a backup");
                    }
                    size2 = arrayList3.size();
                    jAddExact = 0;
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList3.get(i11);
                        i11++;
                        jAddExact = Math.addExact(jAddExact, ((File) ((vf.g) obj5).f34446b).length());
                    }
                    usableSpace = parentFile.getUsableSpace();
                    if (usableSpace > jAddExact) {
                    }
                    throw new IllegalStateException("Not enough space for a safe backup");
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static String d(File file, kg.a aVar) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                aVar.invoke();
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new oj(1), 30);
                }
                messageDigest.update(bArr, 0, i4);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static final void e(kg.a aVar, File file, ArrayList arrayList, File file2, int i4) {
        aVar.invoke();
        if (i4 > 64 || Files.isSymbolicLink(file2.toPath())) {
            throw new IllegalStateException("Unsafe world directory");
        }
        if (!file2.isDirectory()) {
            if (!file2.isFile()) {
                throw new IllegalStateException("Unsupported world file");
            }
            if (file2.equals(new File(file, ".mchost-backup-v1"))) {
                return;
            }
            if (arrayList.size() >= 100000) {
                throw new IllegalStateException("World has too many files for a backup");
            }
            arrayList.add(file2);
            return;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            throw new IllegalStateException("Cannot list world directory");
        }
        for (File file3 : fileArrListFiles) {
            kotlin.jvm.internal.m.c(file3);
            e(aVar, file, arrayList, file3, i4 + 1);
        }
    }

    public static vk f(DataInputStream dataInputStream) throws IOException {
        String utf = dataInputStream.readUTF();
        kotlin.jvm.internal.m.e(utf, "readUTF(...)");
        String utf2 = dataInputStream.readUTF();
        kotlin.jvm.internal.m.e(utf2, "readUTF(...)");
        int i4 = dataInputStream.readInt();
        int i10 = dataInputStream.readInt();
        String utf3 = dataInputStream.readUTF();
        kotlin.jvm.internal.m.e(utf3, "readUTF(...)");
        vk vkVar = new vk(i4, i10, utf, utf2, utf3);
        vkVar.a();
        return vkVar;
    }

    public static void g(File source, File file, kg.a aVar) {
        kotlin.jvm.internal.m.f(source, "source");
        if (h(source, aVar).f5226d != null) {
            throw new IllegalStateException("Unknown backup format");
        }
        File canonicalFile = file.getCanonicalFile();
        if (canonicalFile.exists()) {
            throw new IllegalStateException("Restore destination already exists");
        }
        File parentFile = canonicalFile.getParentFile();
        if (parentFile == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File file2 = new File(parentFile, ".restore-" + UUID.randomUUID() + ".part");
        try {
            b(source, file2, null, aVar);
            if (!new File(file2, ".mchost-backup-v1").delete()) {
                throw new IllegalStateException("Could not finish restored world");
            }
            aVar.invoke();
            Files.move(file2.toPath(), canonicalFile.toPath(), StandardCopyOption.ATOMIC_MOVE);
            hg.l.u(file2);
        } catch (Throwable th2) {
            hg.l.u(file2);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0140
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static cf.wk h(java.io.File r21, kg.a r22) {
        /*
            Method dump skipped, instruction units count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.yk.h(java.io.File, kg.a):cf.wk");
    }

    public static boolean i(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        if (!f5393a.e(name)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return !f5394b.contains(x8.b.c(locale, "ROOT", name, locale, "toLowerCase(...)"));
    }

    public static void j(File file, ArrayList arrayList, kg.a aVar, kg.c cVar) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(file, ".mchost-backup-v1"));
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
            cVar.invoke(dataOutputStream);
            dataOutputStream.writeInt(arrayList.size());
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                vf.g gVar = (vf.g) obj;
                String str = (String) gVar.f34445a;
                File file2 = (File) gVar.f34446b;
                aVar.invoke();
                File file3 = new File(file, str);
                String strD = d(file2, aVar);
                if (file2.length() != file3.length() || !kotlin.jvm.internal.m.a(strD, d(file3, aVar))) {
                    throw new IllegalStateException("World changed or backup copy is corrupt");
                }
                dataOutputStream.writeUTF(str);
                dataOutputStream.writeLong(file3.length());
                dataOutputStream.writeUTF(strD);
            }
            dataOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileOutputStream, th2);
                throw th3;
            }
        }
    }
}
