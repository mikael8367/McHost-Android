package cf;

import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4427a = wf.l.W(new String[]{"85b0749e46b872620bf81a46f51d611512d648f25d0c5fd62e4c25f64dcb6bdd2fd0f10afa73defefdad5c7d0194adb8e2a83b8b0eccad10f36ebb9ea5b3a6a8", "32e9503512045d3698e46f4d3f4409aa81c04c8a6c4b0521bc05416d025dd3ec6271fcac5eebacf61b91d74638a6a2db64e6899acaaafe0aa4cc1491251b4f8e"});

    public static String a(File file, n6 n6Var, String abi) throws IOException {
        File[] fileArrListFiles;
        Object objI;
        String str;
        Long lB;
        String string;
        kotlin.jvm.internal.m.f(abi, "abi");
        if (abi.equals("arm64-v8a") && n6Var.j == q7.f4674c && kotlin.jvm.internal.m.a(n6Var.f4404i, "1.21.11")) {
            Pattern patternCompile = Pattern.compile("0\\.19\\.[0-9]+");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            String str2 = n6Var.f4405k;
            if (str2 == null) {
                str2 = "";
            }
            if (patternCompile.matcher(str2).matches()) {
                File file2 = new File(file, "mods");
                if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles(new jc(1))) != null && fileArrListFiles.length <= 32) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int length = fileArrListFiles.length;
                    int i4 = 0;
                    while (true) {
                        Set set = f4427a;
                        if (i4 >= length) {
                            if (!linkedHashSet.equals(set)) {
                                break;
                            }
                            File file3 = new File(file, "config");
                            if (Files.isSymbolicLink(file3.toPath()) || !kotlin.jvm.internal.m.a(file3.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (!file3.mkdirs() && !file3.isDirectory()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            File file4 = new File(file3, "c2me.toml");
                            if (Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file3.getCanonicalFile())) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (file4.exists() && (!file4.isFile() || file4.length() > 65536)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strA = file4.exists() ? hg.l.A(file4) : "version = 3\n";
                            byte[] bytes = strA.getBytes(sg.a.f32172a);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            if (bytes.length > 65536) {
                                str = null;
                            } else {
                                try {
                                    mi.q qVarB = mi.t.b(strA);
                                    if (qVarB.h() || (lB = qVarB.b()) == null || lB.longValue() != 3) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    Object objD = qVarB.f28227a.d(x5.l("openclAccel.allowIncompatibilityFallback"));
                                    Boolean bool = Boolean.TRUE;
                                    if (kotlin.jvm.internal.m.a(objD, bool)) {
                                        str = strA;
                                    } else if (objD == null || objD.equals(BuildConfig.FLAVOR)) {
                                        sg.i iVar = new sg.i("(?m)^([ \\t]*allowIncompatibilityFallback[ \\t]*=[ \\t]*)\"default\"([ \\t]*(?:#[^\\r\\n]*)?)(\\r*)$");
                                        if (objD == null) {
                                            string = "openclAccel.allowIncompatibilityFallback = true\n".concat(strA);
                                        } else {
                                            sg.g gVar = (sg.g) wf.m.E0(rg.l.K(sg.i.c(iVar, strA)));
                                            pg.g range = gVar.b();
                                            String replacement = ((String) ((sg.f) gVar.a()).get(1)) + AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE + ((String) ((sg.f) gVar.a()).get(2)) + ((String) ((sg.f) gVar.a()).get(3));
                                            kotlin.jvm.internal.m.f(range, "range");
                                            kotlin.jvm.internal.m.f(replacement, "replacement");
                                            string = sg.k.D0(strA, range.f29947a, range.f29948b + 1, replacement).toString();
                                        }
                                        mi.q qVarB2 = mi.t.b(string);
                                        if (qVarB2.h() || !kotlin.jvm.internal.m.a(qVarB2.a(x5.l("openclAccel.allowIncompatibilityFallback")), bool)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        objI = string;
                                        boolean z2 = objI instanceof vf.h;
                                        Object obj = objI;
                                        if (z2) {
                                            obj = null;
                                        }
                                        str = (String) obj;
                                    } else {
                                        str = null;
                                    }
                                } catch (Throwable th2) {
                                    objI = n5.i(th2);
                                }
                            }
                            if (str == null) {
                                break;
                            }
                            if (str.equals(strA)) {
                                return "OPENCL_CPU_FALLBACK: Optional OpenCL acceleration uses CPU world generation on Android.";
                            }
                            Path pathCreateTempFile = Files.createTempFile(file3.toPath(), ".mchost-c2me-", ".tmp", new FileAttribute[0]);
                            try {
                                File file5 = pathCreateTempFile.toFile();
                                kotlin.jvm.internal.m.e(file5, "toFile(...)");
                                hg.l.H(file5, str);
                                Files.move(pathCreateTempFile, file4.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                return "OPENCL_CPU_FALLBACK: Optional OpenCL acceleration uses CPU world generation on Android.";
                            } finally {
                                Files.deleteIfExists(pathCreateTempFile);
                            }
                        }
                        File file6 = fileArrListFiles[i4];
                        if (!file6.isFile() || Files.isSymbolicLink(file6.toPath()) || !kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                            break;
                        }
                        long length2 = file6.length();
                        if (1 <= length2 && length2 < 16777217) {
                            String strM = d.m(file6, "SHA-512", new af.w0(8));
                            if (set.contains(strM) && !linkedHashSet.add(strM)) {
                                break;
                            }
                        }
                        i4++;
                    }
                }
            }
        }
        return null;
    }
}
