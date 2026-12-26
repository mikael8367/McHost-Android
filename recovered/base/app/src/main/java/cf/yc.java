package cf;

import com.unity3d.ads.metadata.MediationMetaData;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yc f5358a = new yc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f5359b = new sg.i("[0-9]+(?:\\.[0-9]+){1,2}");

    public static void a(File part, File file, xc download, z3 z3Var) {
        kotlin.jvm.internal.m.f(part, "part");
        kotlin.jvm.internal.m.f(download, "download");
        try {
            h(part, download, z3Var);
            z3Var.invoke();
            try {
                Files.move(part.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                part.delete();
            } catch (IOException e10) {
                throw new ad(zc.FILESYSTEM_ERROR, e10);
            }
        } catch (Throwable th2) {
            part.delete();
            throw th2;
        }
    }

    public static int b(String json, String version) throws ad {
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(version, "version");
        try {
            JSONObject jSONObject = new JSONObject(json).getJSONObject("version");
            if (!kotlin.jvm.internal.m.a(jSONObject.getString("id"), version)) {
                throw new IllegalStateException("Version mismatch");
            }
            int i4 = jSONObject.getJSONObject("java").getJSONObject("version").getInt("minimum");
            if (8 > i4 || i4 >= 26) {
                throw new ad(zc.NO_SUPPORTED_PAPER_VERSION, null);
            }
            return Math.max(i4, c(version));
        } catch (ad e10) {
            throw e10;
        } catch (Exception e11) {
            throw new ad(zc.INVALID_API_RESPONSE, e11);
        }
    }

    public static int c(String version) throws ad {
        kotlin.jvm.internal.m.f(version, "version");
        if (!f5359b.e(version)) {
            throw new ad(zc.NO_SUPPORTED_PAPER_VERSION, null);
        }
        List listG0 = sg.k.G0(version, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        if (((Number) arrayList.get(0)).intValue() >= 26) {
            return 25;
        }
        if (((Number) arrayList.get(0)).intValue() == 1 && ((Number) arrayList.get(1)).intValue() >= 20) {
            return 21;
        }
        if (((Number) arrayList.get(0)).intValue() != 1 || ((Number) arrayList.get(1)).intValue() < 17) {
            throw new ad(zc.NO_SUPPORTED_PAPER_VERSION, null);
        }
        return 17;
    }

    public static int d(int i4, String version) {
        kotlin.jvm.internal.m.f(version, "version");
        List listG0 = sg.k.G0(version, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 != null) {
                arrayList.add(numA0);
            }
        }
        if (i4 == 21 && arrayList.size() == 3 && ((Number) arrayList.get(0)).intValue() == 1 && ((Number) arrayList.get(1)).intValue() == 21 && ((Number) arrayList.get(2)).intValue() >= 11) {
            return 25;
        }
        return i4;
    }

    public static int e(String version, Integer num) {
        kotlin.jvm.internal.m.f(version, "version");
        int iMax = Math.max(c(version), num != null ? num.intValue() : 0);
        if (iMax <= 17) {
            return 17;
        }
        if (iMax <= 21) {
            return 21;
        }
        if (iMax <= 25) {
            return 25;
        }
        throw new ad(zc.NO_SUPPORTED_PAPER_VERSION, null);
    }

    public static xc f(String json, int i4, String version, boolean z2) throws ad {
        Object next;
        String string;
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(version, "version");
        try {
            JSONArray jSONArray = new JSONArray(json);
            pg.g gVarL = l3.L(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                arrayList.add(jSONArray.getJSONObject(it.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                JSONObject jSONObject = (JSONObject) obj;
                if (kotlin.jvm.internal.m.a(jSONObject.getString("channel"), "STABLE") || (z2 && wf.l.W(new String[]{"ALPHA", "BETA"}).contains(jSONObject.getString("channel")))) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int i11 = ((JSONObject) next).getInt("id");
                    do {
                        Object next2 = it2.next();
                        int i12 = ((JSONObject) next2).getInt("id");
                        if (i11 < i12) {
                            next = next2;
                            i11 = i12;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            JSONObject jSONObject2 = (JSONObject) next;
            if (jSONObject2 == null) {
                throw new ad(zc.NO_STABLE_BUILD, null);
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("downloads").getJSONObject("server:default");
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("checksums");
            if (jSONObjectOptJSONObject != null) {
                string = jSONObjectOptJSONObject.has("sha256") ? jSONObjectOptJSONObject.getString("sha256") : null;
            } else {
                string = null;
            }
            if (string != null) {
                Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(string).matches()) {
                    throw new IllegalStateException("Invalid SHA-256");
                }
            }
            Long lValueOf = jSONObject3.has("size") ? Long.valueOf(jSONObject3.getLong("size")) : null;
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (1024 > jLongValue || jLongValue >= 536870913) {
                    throw new IllegalStateException("Invalid artifact size");
                }
            }
            String string2 = jSONObject3.getString(MediationMetaData.KEY_NAME);
            kotlin.jvm.internal.m.c(string2);
            if (!sg.r.P(string2, ".jar", false) || sg.k.f0(string2, '/') || sg.k.f0(string2, '\\') || sg.k.e0(string2, "..", false)) {
                throw new IllegalStateException("Invalid artifact name");
            }
            int i13 = jSONObject2.getInt("id");
            String string3 = jSONObject3.getString("url");
            kotlin.jvm.internal.m.e(string3, "getString(...)");
            return new xc(version, i13, g(string3).f28962i, string2, string, lValueOf, i4, null, null);
        } catch (ad e10) {
            throw e10;
        } catch (Exception e11) {
            throw new ad(zc.INVALID_API_RESPONSE, e11);
        }
    }

    public static HttpUrl g(String value) throws ad {
        kotlin.jvm.internal.m.f(value, "value");
        HttpUrl.f28952k.getClass();
        HttpUrl httpUrlE = HttpUrl.Companion.e(value);
        if (httpUrlE != null && httpUrlE.j && httpUrlE.f28958e == 443 && wf.l.W(new String[]{"fill.papermc.io", "fill-data.papermc.io"}).contains(httpUrlE.f28957d) && httpUrlE.f28955b.length() <= 0 && httpUrlE.f28956c.length() <= 0 && httpUrlE.f28961h == null) {
            Pattern patternCompile = Pattern.compile("(?i)(%2e|%2f|%5c|%25|\\\\|/\\.{1,2}(?:/|$|[?#]))");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(value).find()) {
                return httpUrlE;
            }
        }
        throw new ad(zc.INVALID_DOWNLOAD_URL, null);
    }

    public static void h(File file, xc download, kg.a aVar) {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(download, "download");
        String str = download.f5284i;
        Long l10 = download.f5281f;
        if (file.isFile() && file.canRead()) {
            long length = file.length();
            if (1024 <= length && length < 536870913 && (l10 == null || file.length() == l10.longValue())) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                MessageDigest messageDigest2 = str != null ? MessageDigest.getInstance("MD5") : null;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        aVar.invoke();
                        int i4 = bufferedInputStream.read(bArr);
                        if (i4 < 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i4);
                        if (messageDigest2 != null) {
                            messageDigest2.update(bArr, 0, i4);
                        }
                    }
                    bufferedInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    String strN = wf.l.N(bArrDigest, "", new ab(19), 30);
                    String str2 = download.f5280e;
                    if (str2 != null && !sg.r.R(strN, str2)) {
                        throw new ad(zc.CHECKSUM_MISMATCH, null);
                    }
                    if (messageDigest2 != null) {
                        byte[] bArrDigest2 = messageDigest2.digest();
                        kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                        if (!sg.r.R(wf.l.N(bArrDigest2, "", new ab(20), 30), str)) {
                            throw new ad(zc.CHECKSUM_MISMATCH, null);
                        }
                    }
                    try {
                        ZipFile zipFile = new ZipFile(file);
                        try {
                            if (zipFile.getEntry("META-INF/MANIFEST.MF") == null) {
                                throw new IOException("Missing manifest");
                            }
                            byte[] bArr2 = new byte[65536];
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                            rg.g gVar = new rg.g(new rg.h(rg.l.B(new h1.g0(enumerationEntries)), false, new ab(21)));
                            long j = 0;
                            while (gVar.hasNext()) {
                                ZipEntry zipEntry = (ZipEntry) gVar.next();
                                CRC32 crc32 = new CRC32();
                                InputStream inputStream = zipFile.getInputStream(zipEntry);
                                while (true) {
                                    try {
                                        aVar.invoke();
                                        int i10 = inputStream.read(bArr2);
                                        if (i10 >= 0) {
                                            j += (long) i10;
                                            if (j > 2147483648L) {
                                                throw new IOException("Archive too large");
                                            }
                                            crc32.update(bArr2, 0, i10);
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            v6.a.e(inputStream, th2);
                                            throw th3;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        v6.a.e(zipFile, th);
                                        throw th4;
                                    }
                                }
                                inputStream.close();
                                if (zipEntry.getCrc() != crc32.getValue()) {
                                    throw new IOException("Archive CRC mismatch");
                                }
                            }
                            zipFile.close();
                            return;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        throw new ad(zc.CORRUPT_JAR, e11);
                    }
                    throw e10;
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(bufferedInputStream, th6);
                        throw th7;
                    }
                }
            }
        }
        throw new ad(zc.CORRUPT_JAR, null);
    }
}
