package cf;

import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f4643a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f4644b = th.F(new j("geyser", "Geyser-Spigot.jar"), new j("floodgate", "floodgate-spigot.jar"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f4645c = new sg.i("Java_tel_schich_libdatachannel_[A-Za-z0-9_]+");

    public static final OkHttpClient a(OkHttpClient okHttpClient) {
        OkHttpClient.Builder builderC = okHttpClient.c();
        builderC.f28991h = false;
        builderC.f28992i = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderC.c(20L, timeUnit);
        builderC.d(60L, timeUnit);
        return new OkHttpClient(builderC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(OkHttpClient okHttpClient, File file, j jVar, i iVar, cg.c cVar) throws Throwable {
        k kVar;
        Throwable th2;
        File file2;
        j jVar2;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i4 = kVar.f4093e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kVar.f4093e = i4 - Integer.MIN_VALUE;
            } else {
                kVar = new k(cVar);
            }
        } else {
            kVar = new k(cVar);
        }
        Object obj = kVar.f4092d;
        bg.a aVar = bg.a.f2840a;
        int i10 = kVar.f4093e;
        if (i10 == 0) {
            n5.y(obj);
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IllegalStateException("Check failed.");
            }
            File file3 = new File(file, ".mchost-" + jVar.f4007a + '-' + UUID.randomUUID() + ".tmp");
            ug.i1 i1Var = (ug.i1) kVar.getContext().get(ug.h1.f33558a);
            try {
                String str = "/v2/projects/" + jVar.f4007a + "/versions/" + iVar.f3943b + "/builds/" + iVar.f3944c + "/downloads/spigot";
                af.e1 e1Var = new af.e1(jVar, okHttpClient, iVar, i1Var, file3);
                kVar.f4089a = file;
                kVar.f4090b = jVar;
                kVar.f4091c = file3;
                kVar.f4093e = 1;
                try {
                    if (ug.e0.m(new n(str, okHttpClient, e1Var, null), kVar) == aVar) {
                        return aVar;
                    }
                    jVar2 = jVar;
                    file2 = file3;
                } catch (Throwable th3) {
                    th2 = th3;
                    file2 = file3;
                    file2.delete();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = kVar.f4091c;
            jVar2 = kVar.f4090b;
            file = kVar.f4089a;
            try {
                n5.y(obj);
            } catch (Throwable th5) {
                th2 = th5;
                file2.delete();
                throw th2;
            }
        }
        ug.e0.o(kVar.getContext());
        Files.move(file2.toPath(), new File(file, jVar2.f4008b).toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        file2.delete();
        return vf.r.f34459a;
    }

    public static String c(File file) {
        File file2 = new File(file, ".mchost-bedrock-config");
        if (!file2.isFile()) {
            File file3 = new File(file, "Geyser-Spigot");
            File file4 = new File(file3, "config.yml");
            if (!file4.exists()) {
                if (!file3.isDirectory() && !file3.mkdirs()) {
                    throw new IllegalStateException("Check failed.");
                }
                l(file4, "# McHost: Bedrock players over NetherNet (new) and RakNet (older versions); Floodgate sign-in.\nbedrock:\n  port: 19132\n  webrtc-port: 19133\n  transport: both\njava:\n  auth-type: floodgate\n");
                return null;
            }
            if (!file4.isFile() || file4.length() > 1000000) {
                throw new IllegalArgumentException("Unexpected Geyser config");
            }
            String strA = hg.l.A(file4);
            String strS0 = wf.m.s0(sg.k.x0(strA), "\n", null, null, new af.l(25), 30);
            if (!kotlin.jvm.internal.m.a(strS0, strA)) {
                l(file4, strS0);
            }
            l(file2, "1\n");
            if (!kotlin.jvm.internal.m.a(strS0, strA)) {
                return "[Bedrock] Geyser set up for NetherNet and Floodgate sign-in.";
            }
        }
        return null;
    }

    public static boolean d(File file) {
        Object objI;
        j jVar;
        File file2;
        try {
            Properties propertiesJ = j(file);
            boolean z2 = false;
            if (propertiesJ == null) {
                return false;
            }
            List list = f4644b;
            if (list != null && list.isEmpty()) {
                z2 = true;
                break;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    z2 = true;
                    break;
                }
                jVar = (j) it.next();
                file2 = new File(file, jVar.f4008b);
                if (!file2.isFile()) {
                    break;
                }
            } while (kotlin.jvm.internal.m.a(k(file2), propertiesJ.getProperty(jVar.f4007a + ".sha256")));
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

    public static boolean e(File file, File file2) {
        Object objI;
        Properties propertiesJ;
        try {
            File parentFile = file2.getParentFile();
            Object obj = null;
            boolean z2 = false;
            if (kotlin.jvm.internal.m.a(parentFile != null ? parentFile.getCanonicalFile() : null, file.getCanonicalFile())) {
                for (Object obj2 : f4644b) {
                    if (((j) obj2).f4008b.equals(file2.getName())) {
                        obj = obj2;
                        break;
                    }
                }
                j jVar = (j) obj;
                if (jVar != null && (propertiesJ = j(file)) != null) {
                    if (file2.isFile()) {
                        if (kotlin.jvm.internal.m.a(k(file2), propertiesJ.getProperty(jVar.f4007a + ".sha256"))) {
                            z2 = true;
                        }
                    }
                    objI = Boolean.valueOf(z2);
                    Object obj3 = Boolean.FALSE;
                    if (objI instanceof vf.h) {
                        objI = obj3;
                    }
                    return ((Boolean) objI).booleanValue();
                }
            }
            return false;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static Set f(byte[] bArr) {
        return rg.l.L(rg.l.G(sg.i.c(f4645c, new String(bArr, sg.a.f32174c)), new af.l(24)));
    }

    public static String g(j jVar) {
        return jVar.f4007a.equals("geyser") ? "Geyser" : "Floodgate";
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
    public static boolean i(File file, File file2) {
        Object objI;
        Object obj;
        Object next;
        Object next2;
        try {
            Iterator it = f4644b.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                next = it.next();
                obj = Boolean.FALSE;
                if (objI instanceof vf.h) {
                    objI = obj;
                }
                return ((Boolean) objI).booleanValue();
            } while (!((j) next).f4007a.equals("geyser"));
            File file3 = new File(file, ((j) next).f4008b);
            boolean z2 = true;
            if (!file3.isFile()) {
                return true;
            }
            ZipFile zipFile = new ZipFile(file3);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                Iterator it2 = ((rg.a) rg.l.B(new h1.g0(enumerationEntries))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    ZipEntry zipEntry = (ZipEntry) next2;
                    if (!zipEntry.isDirectory()) {
                        String name = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.P(name, "/libdatachannel-java.so", false)) {
                            long size = zipEntry.getSize();
                            if (1 <= size && size < 64000001) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                ZipEntry zipEntry2 = (ZipEntry) next2;
                if (zipEntry2 == null) {
                    zipFile.close();
                    return true;
                }
                InputStream inputStream = zipFile.getInputStream(zipEntry2);
                try {
                    kotlin.jvm.internal.m.c(inputStream);
                    Set setF = f(s5.r.n(inputStream));
                    inputStream.close();
                    zipFile.close();
                    File file4 = new File(file2, "libmchost_datachannel.so");
                    if (!file4.isFile() || file4.length() > 64000000 || !f(hg.l.y(file4)).containsAll(setF)) {
                        z2 = false;
                    }
                    objI = Boolean.valueOf(z2);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStream, th2);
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
            objI = n5.i(th);
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
        obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static Properties j(File file) {
        File file2 = new File(file, ".mchost-bedrock.properties");
        if (!file2.isFile() || file2.length() > 16384) {
            return null;
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (kotlin.jvm.internal.m.a(properties.getProperty("schema"), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) {
                return properties;
            }
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static String k(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new af.l(26), 30);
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

    public static void l(File file, String str) {
        File file2 = new File(file.getParentFile(), ".mchost-" + UUID.randomUUID() + ".tmp");
        try {
            hg.l.H(file2, str);
            Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            file2.delete();
        }
    }

    public static void m(File file, List list, long j) {
        Properties properties = new Properties();
        properties.setProperty("schema", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        properties.setProperty("checkedAt", String.valueOf(j));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            String str = iVar.f3942a;
            properties.setProperty(str.concat(".sha256"), iVar.f3945d);
            properties.setProperty(str.concat(".build"), String.valueOf(iVar.f3944c));
            properties.setProperty(str.concat(".version"), iVar.f3943b);
        }
        File file2 = new File(file, ".mchost-bedrock-" + UUID.randomUUID() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                properties.store(fileOutputStream, "McHost managed Geyser + Floodgate (Bedrock players)");
                fileOutputStream.close();
                Files.move(file2.toPath(), new File(file, ".mchost-bedrock.properties").toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                file2.delete();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            file2.delete();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(OkHttpClient okHttpClient, String project, cg.c cVar) throws JSONException {
        o oVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i4 = oVar.f4474d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oVar.f4474d = i4 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objM = oVar.f4472b;
        bg.a aVar = bg.a.f2840a;
        int i10 = oVar.f4474d;
        if (i10 == 0) {
            n5.y(objM);
            af.l lVar = new af.l(28);
            oVar.f4471a = project;
            oVar.f4474d = 1;
            objM = ug.e0.m(new n("/v2/projects/" + project + "/versions/latest/builds/latest", okHttpClient, lVar, null), oVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            project = oVar.f4471a;
            n5.y(objM);
        }
        JSONObject jSONObject = new JSONObject((String) objM);
        kotlin.jvm.internal.m.f(project, "project");
        String string = jSONObject.getJSONObject("downloads").getJSONObject("spigot").getString("sha256");
        kotlin.jvm.internal.m.e(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(lowerCase).matches()) {
            throw new IllegalArgumentException("Invalid GeyserMC checksum.");
        }
        int i11 = jSONObject.getInt("build");
        if (i11 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        String string2 = jSONObject.getString("version");
        kotlin.jvm.internal.m.c(string2);
        Pattern patternCompile2 = Pattern.compile("[0-9A-Za-z.+-]{1,40}");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        if (patternCompile2.matcher(string2).matches()) {
            return new i(project, string2, i11, lowerCase);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
