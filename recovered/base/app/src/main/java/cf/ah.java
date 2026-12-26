package cf;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3245a = th.F(new zg("reviewed-worldedit-watcher-12111", "1.21.11", "0.19.2", 21, 6970159, "79f206c283421e68972e7df2b7f4c393506ff450ea5e58b8f6baafd762092eef07015edcdced6a4f536904ac048d69b2a86fa2fbf74e9d159cef9d2372042a2a", "reviewed-worldedit-watcher-12111.jar", "deacda6d5508b42b4e37aa7a94b9d1899f6f543006855ff3afd9f46567b6f190", "McHostReviewedWorldEditShutdown.jar"), new zg("reviewed-config-watcher-1211", "1.21.1", "0.18.4", 21, 1303092, "27e8e8afb93e4fe57fb5e7281e50fc1b2d4881609691cabda914692bfac805b6c63ddf4ae622596d7fa950870f1ad824b443e8973499daa4d44cb6f274694ea2", "reviewed-config-watcher-1211.jar", "2f3c1d941b8ed4eabdd092d8cae645871b025d9256efcc7ffca72bac662f90ed", "McHostReviewedWatcherShutdown.jar"), new zg("reviewed-config-watcher-1211", "1.21.1", "0.17.2", 21, 1303092, "27e8e8afb93e4fe57fb5e7281e50fc1b2d4881609691cabda914692bfac805b6c63ddf4ae622596d7fa950870f1ad824b443e8973499daa4d44cb6f274694ea2", "reviewed-config-watcher-1211.jar", "2f3c1d941b8ed4eabdd092d8cae645871b025d9256efcc7ffca72bac662f90ed", "McHostReviewedWatcherShutdown.jar"), new zg("reviewed-tps-timer-120", "1.20", "0.19.3", 17, 724673, "66c91fd5f5258b4c6202a25458235d3fd3f074c0dd7d96ddd7f4062ee349539698f70aad0d4ddd64caafecbd9865b3e410d25f04c06ccd0e18e55658ed51a2c1", "reviewed-tps-timer-120.jar", "884f70ef6f4295546f40a385eecd5646dafbb71aa26b52dea7d7d170beb5ed2e", "McHostReviewedTimerShutdown.jar"));

    public static yg a(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var == q7.f4674c) {
            Iterator it = f3245a.iterator();
            boolean z2 = false;
            Object obj = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z2) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                zg zgVar = (zg) next;
                if (zgVar.f5441b.equals(minecraft) && zgVar.f5442c.equals(str)) {
                    if (zgVar.f5443d != i4) {
                        continue;
                    } else if (!z2) {
                        obj = next;
                        z2 = true;
                    }
                }
                obj = null;
                break;
            }
            zg zgVar2 = (zg) obj;
            if (zgVar2 != null) {
                String str2 = zgVar2.f5447h;
                if (file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                    File file2 = new File(file, "mods");
                    if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File file3 : fileArrListFiles) {
                            if (a4.a.w(file3, file3, "jar")) {
                                arrayList.add(file3);
                            }
                        }
                        int size = arrayList.size();
                        if (1 <= size && size < 513) {
                            if (!arrayList.isEmpty()) {
                                int size2 = arrayList.size();
                                int i11 = 0;
                                while (i11 < size2) {
                                    Object obj2 = arrayList.get(i11);
                                    i11++;
                                    File file4 = (File) obj2;
                                    if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                                    }
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int size3 = arrayList.size();
                            int i12 = 0;
                            while (i12 < size3) {
                                Object obj3 = arrayList.get(i12);
                                i12++;
                                File file5 = (File) obj3;
                                if (file5.length() == zgVar2.f5444e && kotlin.jvm.internal.m.a(d.m(file5, "SHA-512", new af.w0(8)), zgVar2.f5445f)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            if (arrayList2.size() != 1) {
                                return null;
                            }
                            File file6 = new File(file2, zgVar2.f5448i);
                            if (file6.exists() || Files.isSymbolicLink(file6.toPath())) {
                                return null;
                            }
                            int iJ0 = wf.a0.j0(wf.n.T(arrayList, 10));
                            if (iJ0 < 16) {
                                iJ0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                            int size4 = arrayList.size();
                            int i13 = 0;
                            while (i13 < size4) {
                                Object obj4 = arrayList.get(i13);
                                i13++;
                                File file7 = (File) obj4;
                                a4.a.p(file7, file7, "SHA-256", linkedHashMap, obj4);
                            }
                            InputStream resourceAsStream = ah.class.getResourceAsStream("/mchost-compat/".concat(zgVar2.f5446g));
                            if (resourceAsStream == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            try {
                                byte[] bArr = new byte[65537];
                                int i14 = 0;
                                while (i14 < 65537 && (i10 = resourceAsStream.read(bArr, i14, 65537 - i14)) >= 0) {
                                    if (i10 <= 0) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    i14 += i10;
                                }
                                if (1 > i14 || i14 >= 65537) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                byte[] bArrCopyOf = Arrays.copyOf(bArr, i14);
                                kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                                if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new of(9), 30), str2)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (!file6.createNewFile()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                                    try {
                                        fileOutputStream.write(bArrCopyOf);
                                        fileOutputStream.getFD().sync();
                                        fileOutputStream.close();
                                        if (!kotlin.jvm.internal.m.a(d.m(file6, "SHA-256", new af.w0(8)), str2)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (!linkedHashMap.isEmpty()) {
                                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                File file8 = (File) entry.getKey();
                                                String str3 = (String) entry.getValue();
                                                kotlin.jvm.internal.m.c(file8);
                                                if (!kotlin.jvm.internal.m.a(d.m(file8, "SHA-256", new af.w0(8)), str3)) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                            }
                                        }
                                        File[] fileArrListFiles2 = file2.listFiles();
                                        kotlin.jvm.internal.m.c(fileArrListFiles2);
                                        int i15 = 0;
                                        for (File file9 : fileArrListFiles2) {
                                            kotlin.jvm.internal.m.c(file9);
                                            if (hg.l.v(file9).equalsIgnoreCase("jar")) {
                                                i15++;
                                            }
                                        }
                                        if (i15 == arrayList.size() + 1) {
                                            return new yg(zgVar2.f5440a, arrayList.size(), str2);
                                        }
                                        throw new IllegalStateException("Check failed.");
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            v6.a.e(fileOutputStream, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (Exception e10) {
                                    file6.delete();
                                    throw e10;
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    v6.a.e(resourceAsStream, th4);
                                    throw th5;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
