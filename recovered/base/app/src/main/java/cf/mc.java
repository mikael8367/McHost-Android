package cf;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4330a = wf.z.p0(new vf.g("data/apotheosis/worldgen/structure_set/tower_leaf.json", "d678eafb539ddccd7f2c427cd04a322d2b562454bd4ab966f316b2017f630b11"), new vf.g("data/apotheosis/worldgen/structure_set/tower_main.json", "a25b001a29e5ece6a3d7b41038c0df2cef163529fd78f5b8cdd63325af072079"), new vf.g("data/apotheosis/worldgen/structure_set/tower_sand.json", "9c5e4234437fb18edf9768f97dc5aeed52bc3b7b563f3137ed6d8a42eb16364c"), new vf.g("data/apotheosis/worldgen/structure_set/tower_spruce.json", "afd66495f852e3616b7c21cf5ba313bff8de4f1b04ecc9ff7094d141cfdd0b18"));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    public static lc a(File file, String minecraft, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (!minecraft.equals("1.20.1") || q7Var != q7.f4673b || !str.equals("47.3.12") || i4 != 17 || !file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        Iterator it = th.F("config", "paxi", "datapacks").iterator();
        File file2 = file;
        while (it.hasNext()) {
            File file3 = new File(file2, (String) it.next());
            if (!file3.isDirectory() || Files.isSymbolicLink(file3.toPath()) || !kotlin.jvm.internal.m.a(file3.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                return null;
            }
            file2 = file3;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file4 : fileArrListFiles) {
            if (a4.a.w(file4, file4, "zip")) {
                arrayList.add(file4);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 129) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj = arrayList.get(i10);
                i10++;
                File file5 = (File) obj;
                if (!file5.isFile() || Files.isSymbolicLink(file5.toPath()) || !kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj2 = arrayList.get(i11);
            i11++;
            File file6 = (File) obj2;
            if (file6.length() == 7063 && a4.a.y(file6, "SHA-256", "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32")) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() != 1) {
            return null;
        }
        File file7 = (File) wf.m.E0(arrayList2);
        kotlin.jvm.internal.m.c(file7);
        byte[] bArrY = hg.l.y(file7);
        if (!kotlin.jvm.internal.m.a(b(bArrY), "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32")) {
            throw new IllegalStateException("Check failed.");
        }
        ArrayList arrayListC = c(file7);
        ?? r11 = f4330a;
        if (!r11.isEmpty()) {
            for (Map.Entry entry : r11.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                int size4 = arrayListC.size();
                int i12 = 0;
                boolean z2 = false;
                Object obj3 = null;
                while (true) {
                    if (i12 >= size4) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Object obj4 = arrayListC.get(i12);
                    i12++;
                    if (((kc) obj4).f4147a.equals(str2)) {
                        if (!z2) {
                            z2 = true;
                            obj3 = obj4;
                        }
                    }
                    obj3 = null;
                    break;
                }
                kc kcVar = (kc) obj3;
                if (!kotlin.jvm.internal.m.a(kcVar != null ? b(kcVar.f4148b) : null, str3)) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(wf.n.T(arrayListC, 10));
        int size5 = arrayListC.size();
        int i13 = 0;
        ?? r12 = r11;
        while (i13 < size5) {
            Object obj5 = arrayListC.get(i13);
            int i14 = i13 + 1;
            kc kcVar2 = (kc) obj5;
            if (r12.containsKey(kcVar2.f4147a)) {
                JSONObject jSONObject = new JSONObject(new String(kcVar2.f4148b, sg.a.f32172a));
                JSONArray jSONArray = jSONObject.getJSONArray("forge:conditions");
                if (jSONArray.length() != 1) {
                    throw new IllegalStateException("Check failed.");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                Iterator<String> itKeys = jSONObject2.keys();
                kotlin.jvm.internal.m.e(itKeys, "keys(...)");
                if (!rg.l.L(rg.l.B(itKeys)).equals(wf.l.W(new String[]{HandleInvocationsFromAdViewer.KEY_AD_TYPE, "module"})) || !kotlin.jvm.internal.m.a(jSONObject2.getString(HandleInvocationsFromAdViewer.KEY_AD_TYPE), "apotheosis:module") || !kotlin.jvm.internal.m.a(jSONObject2.getString("module"), "adventure")) {
                    throw new IllegalStateException("Check failed.");
                }
                JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, "forge:mod_loaded").put("modid", "apotheosis"));
                int length = jSONArray.length();
                for (int i15 = 0; i15 < length; i15++) {
                    jSONArrayPut.put(jSONArray.get(i15));
                }
                jSONObject.put("forge:conditions", jSONArrayPut);
                String string = jSONObject.toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                byte[] bytes = string.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                kcVar2 = new kc(kcVar2.f4147a, bytes, kcVar2.f4149c, kcVar2.f4150d);
            }
            arrayList3.add(kcVar2);
            file2 = file2;
            size5 = size5;
            i13 = i14;
            file7 = file7;
            r12 = r12;
        }
        File file8 = file7;
        File file9 = file2;
        ?? r21 = r12;
        File file10 = new File(file, ".mchost-compat-backups");
        if (Files.isSymbolicLink(file10.toPath()) || !kotlin.jvm.internal.m.a(file10.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
            throw new IllegalStateException("Check failed.");
        }
        if (!file10.isDirectory() && !file10.mkdir()) {
            throw new IllegalStateException("Check failed.");
        }
        File file11 = new File(file10, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32.zip.original");
        if (Files.isSymbolicLink(file11.toPath())) {
            throw new IllegalStateException("Check failed.");
        }
        if (!file11.exists()) {
            if (!file11.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file11);
            try {
                fileOutputStream.write(bArrY);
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
        } else if (!file11.isFile() || !a4.a.y(file11, "SHA-256", "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32")) {
            throw new IllegalStateException("Check failed.");
        }
        if (!a4.a.y(file11, "SHA-256", "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32")) {
            throw new IllegalStateException("Check failed.");
        }
        File file12 = Files.createTempFile(file9.toPath(), "mchost-optional-condition-", ".tmp", new FileAttribute[0]).toFile();
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file12);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream2);
                try {
                    int size6 = arrayList3.size();
                    int i16 = 0;
                    while (i16 < size6) {
                        Object obj6 = arrayList3.get(i16);
                        i16++;
                        kc kcVar3 = (kc) obj6;
                        ZipEntry zipEntry = new ZipEntry(kcVar3.f4147a);
                        long j = kcVar3.f4149c;
                        if (j >= 0) {
                            zipEntry.setTime(j);
                        }
                        zipOutputStream.putNextEntry(zipEntry);
                        zipOutputStream.write(kcVar3.f4148b);
                        zipOutputStream.closeEntry();
                    }
                    zipOutputStream.close();
                    fileOutputStream2.close();
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file12, "rw");
                    try {
                        randomAccessFile.getFD().sync();
                        randomAccessFile.close();
                        kotlin.jvm.internal.m.c(file12);
                        ArrayList arrayListC2 = c(file12);
                        int iJ0 = wf.a0.j0(wf.n.T(arrayListC2, 10));
                        if (iJ0 < 16) {
                            iJ0 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                        int size7 = arrayListC2.size();
                        int i17 = 0;
                        while (i17 < size7) {
                            Object obj7 = arrayListC2.get(i17);
                            i17++;
                            kc kcVar4 = (kc) obj7;
                            linkedHashMap.put(kcVar4.f4147a, kcVar4.f4148b);
                        }
                        Set setKeySet = linkedHashMap.keySet();
                        ArrayList arrayList4 = new ArrayList(wf.n.T(arrayListC, 10));
                        int size8 = arrayListC.size();
                        int i18 = 0;
                        while (i18 < size8) {
                            Object obj8 = arrayListC.get(i18);
                            i18++;
                            arrayList4.add(((kc) obj8).f4147a);
                        }
                        if (!kotlin.jvm.internal.m.a(setKeySet, wf.m.S0(arrayList4))) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (!arrayList3.isEmpty()) {
                            int size9 = arrayList3.size();
                            int i19 = 0;
                            while (i19 < size9) {
                                Object obj9 = arrayList3.get(i19);
                                i19++;
                                kc kcVar5 = (kc) obj9;
                                if (!Arrays.equals((byte[]) wf.z.m0(kcVar5.f4147a, linkedHashMap), kcVar5.f4148b)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size10 = arrayListC.size();
                        int i20 = 0;
                        while (i20 < size10) {
                            Object obj10 = arrayListC.get(i20);
                            i20++;
                            ?? r14 = r21;
                            if (!r14.containsKey(((kc) obj10).f4147a)) {
                                arrayList5.add(obj10);
                            }
                            r21 = r14;
                        }
                        ?? r15 = r21;
                        if (!arrayList5.isEmpty()) {
                            int size11 = arrayList5.size();
                            int i21 = 0;
                            while (i21 < size11) {
                                Object obj11 = arrayList5.get(i21);
                                i21++;
                                kc kcVar6 = (kc) obj11;
                                if (!Arrays.equals((byte[]) wf.z.m0(kcVar6.f4147a, linkedHashMap), kcVar6.f4148b)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                        }
                        if (!kotlin.jvm.internal.m.a(d.m(file8, "SHA-256", new af.w0(8)), "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32")) {
                            throw new IllegalStateException("Check failed.");
                        }
                        int i22 = 0;
                        Files.move(file12.toPath(), file8.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        if (file12.exists() && !file12.delete()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        ArrayList arrayListC3 = c(file8);
                        if (!arrayListC3.isEmpty()) {
                            int size12 = arrayListC3.size();
                            int i23 = 0;
                            while (i23 < size12) {
                                Object obj12 = arrayListC3.get(i23);
                                i23++;
                                kc kcVar7 = (kc) obj12;
                                int size13 = arrayList3.size();
                                Object obj13 = null;
                                int i24 = i22;
                                int i25 = i24;
                                while (i24 < size13) {
                                    Object obj14 = arrayList3.get(i24);
                                    i24++;
                                    if (((kc) obj14).f4147a.equals(kcVar7.f4147a)) {
                                        if (i25 != 0) {
                                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                                        }
                                        obj13 = obj14;
                                        i25 = 1;
                                    }
                                }
                                if (i25 == 0) {
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                                if (!Arrays.equals(((kc) obj13).f4148b, kcVar7.f4148b)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                i22 = 0;
                            }
                        }
                        return new lc(d.m(file8, "SHA-256", new af.w0(8)), r15.size(), hg.l.w(hg.l.B(file11, file)));
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            v6.a.e(randomAccessFile, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(zipOutputStream, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    v6.a.e(fileOutputStream2, th8);
                    throw th9;
                }
            }
        } catch (Throwable th10) {
            if (!file12.exists() || file12.delete()) {
                throw th10;
            }
            throw new IllegalStateException("Check failed.");
        }
    }

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new ab(15), 30);
    }

    public static ArrayList c(File file) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
            ArrayList list = Collections.list(enumerationEntries);
            kotlin.jvm.internal.m.e(list, "list(...)");
            int size = list.size();
            int i4 = 1;
            if (1 > size || size >= 513) {
                throw new IllegalStateException("Check failed.");
            }
            int size2 = list.size();
            long size3 = 0;
            int i10 = 0;
            while (i10 < size2) {
                Object obj = list.get(i10);
                i10++;
                size3 += ((ZipEntry) obj).getSize();
            }
            if (1 > size3 || size3 >= 4194305) {
                throw new IllegalStateException("Check failed.");
            }
            ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
            int size4 = list.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj2 = list.get(i11);
                i11++;
                arrayList.add(((ZipEntry) obj2).getName());
            }
            if (wf.m.f0(arrayList).size() != list.size()) {
                throw new IllegalStateException("Check failed.");
            }
            ArrayList arrayList2 = new ArrayList(wf.n.T(list, 10));
            int size5 = list.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj3 = list.get(i12);
                i12++;
                ZipEntry zipEntry = (ZipEntry) obj3;
                long size6 = zipEntry.getSize();
                if (0 <= size6 && size6 < 1048577) {
                    String name = zipEntry.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    if (!sg.r.Y(name, "/", false)) {
                        String name2 = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name2, "getName(...)");
                        if (!sg.k.f0(name2, '\\')) {
                            String name3 = zipEntry.getName();
                            kotlin.jvm.internal.m.e(name3, "getName(...)");
                            if (!sg.k.f0(name3, ':')) {
                                String name4 = zipEntry.getName();
                                kotlin.jvm.internal.m.e(name4, "getName(...)");
                                char[] cArr = new char[i4];
                                cArr[0] = '/';
                                List listG0 = sg.k.G0(name4, cArr, 6);
                                if (!listG0.isEmpty()) {
                                    Iterator it = listG0.iterator();
                                    while (it.hasNext()) {
                                        if (wf.l.W(new String[]{".", ".."}).contains((String) it.next())) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    }
                                }
                                InputStream inputStream = zipFile.getInputStream(zipEntry);
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int i13 = inputStream.read(bArr);
                                        if (i13 >= 0) {
                                            if (i13 <= 0) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i13);
                                            if (byteArrayOutputStream.size() > 1048576) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                        }
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    inputStream.close();
                                    if (byteArray.length != zipEntry.getSize()) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    String name5 = zipEntry.getName();
                                    kotlin.jvm.internal.m.e(name5, "getName(...)");
                                    arrayList2.add(new kc(name5, byteArray, zipEntry.getTime(), zipEntry.isDirectory()));
                                    i4 = 1;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(inputStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                    }
                }
                throw new IllegalStateException("Check failed.");
            }
            zipFile.close();
            return arrayList2;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(zipFile, th4);
                throw th5;
            }
        }
    }
}
