package cf;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f5216a = wf.z.o0(new vf.g("META-INF/MANIFEST.MF", "6b75c91b101a53ab80280e4c6c1225fa7bc2202b4506418f75ff54af6d74595d"), new vf.g("META-INF/", "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"), new vf.g("LICENSE_cursepatch", "a545dba1e827e4773964753648d44ad28f56f3f673ed7fe4d60eded795d8b109"), new vf.g("fabric.mod.json", "37abe9181ad27fb39fd6dcb2cbfbe95a4aa6f9edafb7dd429a78f55020b0f2bf"), new vf.g("cursepatch.mixins.json", "7fc89e693a201ce365488cf6aa9d67502c8d0f26c800b55af95973e95e3a2dc6"), new vf.g("cursepatch-refmap.json", "4e118a7847fca170a793f4ab829ad7f5f905bcaba84ef6f68b973673468c3fb9"), new vf.g("moriyashiine/", "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"), new vf.g("moriyashiine/cursepatch/", "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"), new vf.g("moriyashiine/cursepatch/mixin/", "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"), new vf.g("moriyashiine/cursepatch/mixin/ItemStackMixin.class", "04c0349e4244c87f2ad4982ac6b18b25b3bfcc9881d965830c4b939b6e152140"), new vf.g("moriyashiine/cursepatch/mixin/EnchantmentHelperMixin.class", "13e9dabd27a40a06c1931655c8a8320b6ea9f3dcc7d958078cb4e3c29115af8e"), new vf.g("moriyashiine/cursepatch/mixin/EnchantmentMixin.class", "ba2dbbcb5119fcad250c4c599593a8fdf489a5b3052793341152ec316f9a3089"));

    public static vh a(File file, String minecraft, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (minecraft.equals("1.19.2") && q7Var == q7.f4675d && str.equals("0.20.0-beta.4") && i4 == 17) {
            if (!kotlin.jvm.internal.m.a(file.getName(), "prepared-server") || !file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file2 = new File(file, "mods");
            if (file2.exists()) {
                if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    throw new IllegalStateException("Unable to inspect staging mods");
                }
                ArrayList arrayList = new ArrayList();
                for (File file3 : fileArrListFiles) {
                    if (file3.isFile() && hg.l.v(file3).equalsIgnoreCase("jar")) {
                        arrayList.add(file3);
                    }
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        if (Files.isSymbolicLink(((File) obj).toPath())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    File file4 = (File) obj2;
                    kotlin.jvm.internal.m.c(file4);
                    byte[] bArrD = d(file4);
                    vf.g gVar = bArrD != null ? new vf.g(file4, bArrD) : null;
                    if (gVar != null) {
                        arrayList2.add(gVar);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() != 1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    vf.g gVar2 = (vf.g) wf.m.E0(arrayList2);
                    File file5 = (File) gVar2.f34445a;
                    byte[] bArr = (byte[]) gVar2.f34446b;
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj3 = arrayList.get(i12);
                        i12++;
                        if (!kotlin.jvm.internal.m.a((File) obj3, file5)) {
                            arrayList3.add(obj3);
                        }
                    }
                    int iJ0 = wf.a0.j0(wf.n.T(arrayList3, 10));
                    if (iJ0 < 16) {
                        iJ0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                    int size4 = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj4 = arrayList3.get(i13);
                        i13++;
                        File file6 = (File) obj4;
                        kotlin.jvm.internal.m.c(file6);
                        linkedHashMap.put(obj4, b(file6));
                    }
                    File file7 = new File(file, ".mchost-compat-backups");
                    if (file7.exists()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!file7.mkdir()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    File file8 = new File(file7, "c386b2ac37d46424f28470c1581e803670adf146c18f774a12c4c53109b7d20f.jar.original");
                    if (!file8.createNewFile()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file8);
                    try {
                        kotlin.jvm.internal.m.c(file5);
                        fileOutputStream.write(hg.l.y(file5));
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        if (!kotlin.jvm.internal.m.a(c(hg.l.y(file8)), "c386b2ac37d46424f28470c1581e803670adf146c18f774a12c4c53109b7d20f")) {
                            throw new IllegalStateException("Check failed.");
                        }
                        File fileCreateTempFile = File.createTempFile(".mchost-directory-", ".tmp", file2);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile);
                            try {
                                fileOutputStream2.write(bArr);
                                fileOutputStream2.getFD().sync();
                                fileOutputStream2.close();
                                kotlin.jvm.internal.m.c(fileCreateTempFile);
                                e(fileCreateTempFile);
                                if (!kotlin.jvm.internal.m.a(c(hg.l.y(file5)), "c386b2ac37d46424f28470c1581e803670adf146c18f774a12c4c53109b7d20f")) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                try {
                                    Files.move(fileCreateTempFile.toPath(), file5.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                } catch (AtomicMoveNotSupportedException unused) {
                                    Files.move(fileCreateTempFile.toPath(), file5.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                e(file5);
                                fileCreateTempFile.delete();
                                if (!linkedHashMap.isEmpty()) {
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        File file9 = (File) entry.getKey();
                                        String str2 = (String) entry.getValue();
                                        if (!file9.isFile() || Files.isSymbolicLink(file9.toPath()) || !kotlin.jvm.internal.m.a(b(file9), str2)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    }
                                }
                                return new vh(".mchost-compat-backups/" + file8.getName());
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(fileOutputStream2, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            fileCreateTempFile.delete();
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            v6.a.e(fileOutputStream, th5);
                            throw th6;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String b(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = bufferedInputStream.read(bArr);
                if (i4 < 0) {
                    bufferedInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new of(17), 30);
                }
                messageDigest.update(bArr, 0, i4);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedInputStream, th2);
                throw th3;
            }
        }
    }

    public static String c(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(18), 30);
    }

    public static byte[] d(File file) {
        if (Files.isSymbolicLink(file.toPath()) || !file.isFile() || file.length() != 5956) {
            return null;
        }
        byte[] bArrY = hg.l.y(file);
        if (bArrY.length != 5956 || !kotlin.jvm.internal.m.a(c(bArrY), "c386b2ac37d46424f28470c1581e803670adf146c18f774a12c4c53109b7d20f")) {
            return null;
        }
        byte[] bArrC = wf.l.C(bArrY, 0, 5106);
        byte[] bArrDecode = Base64.getDecoder().decode("UEsBAhQAFAAICAgAtk1jVgGeglW0AAAAXgEAABQAEQAAAAAAAAAAAAAAAAAAAE1FVEEtSU5GL01BTklGRVNULk1GVVQNAAcpFgJkKRYCZCkWAmRQSwECFAAKAAAICAC2TWNWAAAAAAIAAAAAAAAACQAAAAAAAAAAABAAAAAHAQAATUVUQS1JTkYvUEsBAhQAFAAICAgAtk1jVtXOr+I0AAAANQAAABIAEQAAAAAAAAAAAAAAMAEAAExJQ0VOU0VfY3Vyc2VwYXRjaFVUDQAHKRYCZCkWAmQpFgJkUEsBAhQAFAAICAgAtk1jVgnKic7tAAAAegEAAA8AEQAAAAAAAAAAAAAAtQEAAGZhYnJpYy5tb2QuanNvblVUDQAHKRYCZCkWAmQpFgJkUEsBAhQAFAAICAgAtk1jViAQWZvAAAAAMAEAABYAEQAAAAAAAAAAAAAA8AIAAGN1cnNlcGF0Y2gubWl4aW5zLmpzb25VVA0ABykWAmQpFgJkKRYCZFBLAQIUABQACAgIALZNY1ZMd+W1/wAAAAwEAAAWABEAAAAAAAAAAAAAAAUEAABjdXJzZXBhdGNoLXJlZm1hcC5qc29uVVQNAAcpFgJkKRYCZCkWAmRQSwECFAAKAAAAAAC3TWNWAAAAAAAAAAAAAAAADQARAAAAAAAAABAAAABZBQAAbW9yaXlhc2hpaW5lL1VUDQAHKhYCZCoWAmQqFgJkUEsBAhQACgAAAAAAt01jVgAAAAAAAAAAAAAAABgAEQAAAAAAAAAQAAAAlQUAAG1vcml5YXNoaWluZS9jdXJzZXBhdGNoL1VUDQAHKhYCZCoWAmQqFgJkUEsBAhQACgAAAAAAt01jVgAAAAAAAAAAAAAAAB4AEQAAAAAAAAAQAAAA3AUAAG1vcml5YXNoaWluZS9jdXJzZXBhdGNoL21peGluL1VUDQAHKhYCZCoWAmQqFgJkUEsBAhQAFAAICAgAt01jVieY92xtBAAA3QgAADIAEQAAAAAAAAAAAAAAKQYAAG1vcml5YXNoaWluZS9jdXJzZXBhdGNoL21peGluL0l0ZW1TdGFja01peGluLmNsYXNzVVQNAAcqFgJkKhYCZCoWAmRQSwECFAAUAAgICAC3TWNWK7Rq/dIEAADDCgAAOgARAAAAAAAAAAAAAAAHCwAAbW9yaXlhc2hpaW5lL2N1cnNlcGF0Y2gvbWl4aW4vRW5jaGFudG1lbnRIZWxwZXJNaXhpbi5jbGFzc1VUDQAHKhYCZCoWAmQqFgJkUEsBAhQAFAAICAgAt01jVtUMo3QtAwAA6gYAADQAEQAAAAAAAAAAAAAAUhAAAG1vcml5YXNoaWluZS9jdXJzZXBhdGNoL21peGluL0VuY2hhbnRtZW50TWl4aW4uY2xhc3NVVA0AByoWAmQqFgJkKhYCZFBLBQYAAAAADAAMADAEAADyEwAAAAA=");
        kotlin.jvm.internal.m.e(bArrDecode, "decode(...)");
        byte[] bArrP = wf.l.P(bArrC, bArrDecode);
        if (bArrP.length == 6200 && kotlin.jvm.internal.m.a(c(bArrP), "e546eef3cde0a2bdc77e5d40d43abafdf56ba9cb9ea6db4cae16079ec3dc536c")) {
            return bArrP;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static void e(File file) throws IOException {
        LinkedHashMap linkedHashMap = f5216a;
        if (file.length() != 6200 || !kotlin.jvm.internal.m.a(c(hg.l.y(file)), "e546eef3cde0a2bdc77e5d40d43abafdf56ba9cb9ea6db4cae16079ec3dc536c")) {
            throw new IllegalStateException("Check failed.");
        }
        ZipFile zipFile = new ZipFile(file);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
            List<ZipEntry> listK = rg.l.K(rg.l.B(new h1.g0(enumerationEntries)));
            if (listK.size() == 12) {
                ArrayList arrayList = new ArrayList(wf.n.T(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ZipEntry) it.next()).getName());
                }
                if (wf.m.S0(arrayList).equals(linkedHashMap.keySet())) {
                    for (ZipEntry zipEntry : listK) {
                        long size = zipEntry.getSize();
                        if (0 > size || size >= 4194305) {
                            throw new IllegalStateException("Check failed.");
                        }
                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                        try {
                            kotlin.jvm.internal.m.c(inputStream);
                            byte[] bArrN = s5.r.n(inputStream);
                            inputStream.close();
                            if (bArrN.length != zipEntry.getSize() || !kotlin.jvm.internal.m.a(c(bArrN), wf.z.m0(zipEntry.getName(), linkedHashMap))) {
                                throw new IllegalStateException("Check failed.");
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(inputStream, th2);
                                throw th3;
                            }
                        }
                    }
                    zipFile.close();
                    return;
                }
            }
            throw new IllegalStateException("Check failed.");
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
