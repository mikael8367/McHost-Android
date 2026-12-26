package cf;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f3643a = new sg.i("mojang_[A-Za-z0-9._-]{1,40}\\.jar");

    public static void a(File file, File file2) {
        File file3 = new File(file2.getParentFile(), file2.getName() + ".tmp");
        try {
            hg.l.t(file, file3, true, 4);
            if (!file3.renameTo(file2)) {
                file2.delete();
                if (!file3.renameTo(file2)) {
                    throw new IllegalStateException("Check failed.");
                }
            }
            file3.delete();
        } catch (Throwable th2) {
            file3.delete();
            throw th2;
        }
    }

    public static String b(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = bufferedInputStream.read(bArr);
                if (i4 < 0) {
                    bufferedInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new af.l(22), 30);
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

    public static File c(File file) {
        File file2 = new File(file, "base-cache");
        file2.mkdirs();
        return file2;
    }

    public static boolean d(File file, String hash) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(hash, "hash");
        if (file.isFile()) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i4 = bufferedInputStream.read(bArr);
                    if (i4 < 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i4);
                }
                bufferedInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                if (sg.r.R(wf.l.N(bArrDigest, "", new af.l(23), 30), hash)) {
                    return true;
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
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    public static vf.g e(File file) {
        Object objI;
        String lowerCase;
        try {
            ZipFile zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry("META-INF/download-context");
                if (entry == null) {
                    zipFile.close();
                    return null;
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, sg.a.f32172a), 8192);
                try {
                    String strN = androidx.room.p0.n(bufferedReader);
                    bufferedReader.close();
                    List listG0 = sg.k.G0(sg.k.V0(strN).toString(), new char[]{'\t'}, 6);
                    String str = (String) wf.m.n0(0, listG0);
                    if (str != null) {
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        Pattern patternCompile = Pattern.compile("[0-9a-f]{64}");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        if (!patternCompile.matcher(lowerCase).matches()) {
                            lowerCase = null;
                        }
                    } else {
                        lowerCase = null;
                    }
                    String str2 = (String) wf.m.n0(2, listG0);
                    if (str2 == null || !f3643a.e(str2)) {
                        str2 = null;
                    }
                    objI = (lowerCase == null || str2 == null) ? null : new vf.g(lowerCase, str2);
                    zipFile.close();
                    return (vf.g) (objI instanceof vf.h ? null : objI);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(zipFile, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
        objI = n5.i(th6);
        return (vf.g) (objI instanceof vf.h ? null : objI);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002f  */
    public static boolean f(String str) {
        Object objI;
        try {
            URI uri = new URI(str);
            boolean z2 = false;
            if (kotlin.jvm.internal.m.a(uri.getScheme(), HttpRequest.DEFAULT_SCHEME)) {
                if (kotlin.jvm.internal.m.a(uri.getHost(), "mojang.com")) {
                    z2 = true;
                } else {
                    String host = uri.getHost();
                    kotlin.jvm.internal.m.e(host, "getHost(...)");
                    if (sg.r.P(host, ".mojang.com", false)) {
                        z2 = true;
                    }
                }
            }
            objI = Boolean.valueOf(z2);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static vf.l g(File file) {
        Object objI;
        String str;
        String str2;
        try {
            ZipFile zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry("META-INF/download-context");
                if (entry != null) {
                    InputStream inputStream = zipFile.getInputStream(entry);
                    kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, sg.a.f32172a), 8192);
                    try {
                        String strN = androidx.room.p0.n(bufferedReader);
                        bufferedReader.close();
                        List listG0 = sg.k.G0(sg.k.V0(strN).toString(), new char[]{'\t'}, 6);
                        String str3 = (String) wf.m.n0(0, listG0);
                        if (str3 != null) {
                            String lowerCase = str3.toLowerCase(Locale.ROOT);
                            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                            Pattern patternCompile = Pattern.compile("[0-9a-f]{64}");
                            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                            if (!patternCompile.matcher(lowerCase).matches()) {
                                lowerCase = null;
                            }
                            if (lowerCase != null && (str = (String) wf.m.n0(1, listG0)) != null && (str2 = (String) wf.m.n0(2, listG0)) != null) {
                                if (!f3643a.e(str2)) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    URI uri = new URI(str);
                                    if (kotlin.jvm.internal.m.a(uri.getScheme(), HttpRequest.DEFAULT_SCHEME) && uri.getHost() != null) {
                                        if (!kotlin.jvm.internal.m.a(uri.getHost(), "mojang.com")) {
                                            String host = uri.getHost();
                                            kotlin.jvm.internal.m.e(host, "getHost(...)");
                                            if (!sg.r.P(host, ".mojang.com", false)) {
                                            }
                                        }
                                        objI = new vf.l(lowerCase, str, str2);
                                        zipFile.close();
                                        return (vf.l) (objI instanceof vf.h ? null : objI);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(bufferedReader, th2);
                            throw th3;
                        }
                    }
                }
                zipFile.close();
                return null;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(zipFile, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
    }

    public static File h(File file, xc xcVar) {
        File fileC = c(file);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(xcVar.a());
        sb2.append('-');
        sb2.append(xcVar.f5276a);
        sb2.append('-');
        return new File(fileC, l.c.f(xcVar.f5277b, ".jar", sb2));
    }

    public static void i(File file, File serverDir, kg.e eVar, kg.a aVar) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        vf.l lVarG = g(new File(serverDir, "server.jar"));
        if (lVarG == null) {
            return;
        }
        String str = (String) lVarG.f34455a;
        Object obj = (String) lVarG.f34456b;
        String str2 = (String) lVarG.f34457c;
        File file2 = new File(new File(serverDir, "cache"), str2);
        if (d(file2, str)) {
            return;
        }
        File file3 = new File(c(file), str2);
        if (!d(file3, str)) {
            File file4 = new File(c(file), str2 + '.' + UUID.randomUUID() + ".part");
            try {
                eVar.invoke(obj, file4);
                if (!d(file4, str)) {
                    throw new IllegalStateException("Vanilla jar download is damaged.");
                }
                file3.delete();
                if (!file4.renameTo(file3)) {
                    throw new IllegalStateException("Vanilla jar could not be stored.");
                }
                file4.delete();
            } catch (Throwable th2) {
                file4.delete();
                throw th2;
            }
        }
        if (((Boolean) aVar.invoke()).booleanValue()) {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            a(file3, file2);
        }
    }

    public static void j(File file, File serversDir, File serverDir) {
        Object objInvoke;
        kotlin.jvm.internal.m.f(serversDir, "serversDir");
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        try {
            vf.g gVarE = e(new File(serverDir, "server.jar"));
            if (gVarE == null) {
                return;
            }
            String str = (String) gVarE.f34445a;
            String str2 = (String) gVarE.f34446b;
            File file2 = new File(new File(serverDir, "cache"), str2);
            if (d(file2, str)) {
                return;
            }
            File file3 = new File(c(file), str2);
            if (!d(file3, str)) {
                file3.delete();
                File[] fileArrListFiles = serversDir.listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                rg.r rVarG = rg.l.G(rg.l.C(wf.l.s(fileArrListFiles), new e(serverDir, 0)), new af.p2(str2, 11));
                Iterator it = rVarG.f31631a.iterator();
                do {
                    if (!it.hasNext()) {
                        objInvoke = null;
                        break;
                    }
                    objInvoke = rVarG.f31632b.invoke(it.next());
                } while (!d((File) objInvoke, str));
                File file4 = (File) objInvoke;
                if (file4 == null) {
                    return;
                }
                a(file4, file3);
                if (!d(file3, str)) {
                    file3.delete();
                    return;
                }
            }
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            a(file3, file2);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static boolean k(File file, xc xcVar, File part) {
        Object objI;
        af.w0 w0Var = new af.w0(4);
        kotlin.jvm.internal.m.f(part, "part");
        if (xcVar.f5280e != null) {
            File fileH = h(file, xcVar);
            if (fileH.isFile()) {
                try {
                    hg.l.t(fileH, part, true, 4);
                    objI = part;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    part.delete();
                    return false;
                }
                try {
                    yc ycVar = yc.f5358a;
                    yc.h(part, xcVar, w0Var);
                    return true;
                } catch (CancellationException e10) {
                    part.delete();
                    throw e10;
                } catch (Exception unused) {
                    part.delete();
                    fileH.delete();
                    return false;
                }
            }
        }
        return false;
    }

    public static void l(File file, xc xcVar, File file2) {
        if (xcVar.f5280e == null) {
            return;
        }
        try {
            File fileH = h(file, xcVar);
            File[] fileArrListFiles = c(file).listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                for (File file3 : fileArrListFiles) {
                    String name = file3.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    if (sg.r.Y(name, xcVar.a() + '-' + xcVar.f5276a + '-', false) && !file3.equals(fileH)) {
                        arrayList.add(file3);
                    }
                }
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((File) obj).delete();
                }
            }
            if (fileH.isFile() && fileH.length() == file2.length()) {
                return;
            }
            a(file2, fileH);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }
}
