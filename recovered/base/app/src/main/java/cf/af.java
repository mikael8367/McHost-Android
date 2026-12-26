package cf;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class af implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f3242a = new af();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f3243b = q7.f4675d;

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
            Iterator it2 = sg.k.G0(str, new char[]{'/'}, 6).iterator();
            File file2 = file;
            while (it2.hasNext()) {
                File file3 = new File(file2, (String) it2.next());
                if (Files.isSymbolicLink(file3.toPath())) {
                    d("Quilt library is a symbolic link.");
                    throw null;
                }
                file2 = file3;
            }
            if (file2.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath()) && file2.isFile()) {
                return file2;
            }
            d("Quilt server file missing: ".concat(str));
            throw null;
        }
        d("Unsafe Quilt library path.");
        throw null;
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Quilt installation changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f3243b;
    }

    @Override // cf.r7
    public final pi c(File root) throws JSONException, IOException {
        kotlin.jvm.internal.m.f(root, "root");
        File fileE = e(root, "mchost-quilt-installation.json");
        long length = fileE.length();
        if (1 > length || length >= 262145) {
            d("Quilt installation record exceeds limit.");
            throw null;
        }
        JSONObject jSONObject = new JSONObject(hg.l.A(fileE));
        String string = jSONObject.getString("minecraft");
        String string2 = jSONObject.getString("loader");
        if (!d.w(string, string2)) {
            d("Unverified Quilt generation.");
            throw null;
        }
        if (!kotlin.jvm.internal.m.a(jSONObject.getString("hashSource"), "OFFICIAL_CANONICAL_MAVEN")) {
            d("Unknown Quilt library hash source.");
            throw null;
        }
        String string3 = jSONObject.getJSONObject("serverMetadata").toString();
        kotlin.jvm.internal.m.e(string3, "toString(...)");
        kotlin.jvm.internal.m.c(string);
        kotlin.jvm.internal.m.c(string2);
        ArrayList arrayListL = d.L(string3, string, string2);
        JSONArray jSONArray = jSONObject.getJSONArray("libraries");
        if (jSONArray.length() != arrayListL.size()) {
            d("Incomplete Quilt library verification record.");
            throw null;
        }
        ArrayList arrayList = new ArrayList(wf.n.T(arrayListL, 10));
        int size = arrayListL.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListL.get(i4);
            i4++;
            arrayList.add(((kf) obj).f4164b);
        }
        Iterator it = arrayListL.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            kf kfVar = (kf) it.next();
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string4 = jSONObject2.getString("path");
            JSONArray jSONArray2 = jSONArray;
            String str = kfVar.f4164b;
            Iterator it2 = it;
            String str2 = kfVar.f4163a;
            if (!kotlin.jvm.internal.m.a(string4, str) || !kotlin.jvm.internal.m.a(jSONObject2.getString("coordinate"), str2)) {
                d("Quilt library order or identity changed.");
                throw null;
            }
            File fileE2 = e(root, kfVar.f4164b);
            long length2 = fileE2.length();
            if (1 > length2 || length2 >= 16777217 || fileE2.length() != jSONObject2.getLong("bytes")) {
                d("Quilt library size changed.");
                throw null;
            }
            List listF = th.F(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, "SHA-256", "SHA-512");
            int iJ0 = wf.a0.j0(wf.n.T(listF, 10));
            if (iJ0 < 16) {
                iJ0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
            for (Iterator it3 = listF.iterator(); it3.hasNext(); it3 = it3) {
                Object next = it3.next();
                linkedHashMap.put(next, MessageDigest.getInstance((String) next));
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileE2), 8192);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i12 = bufferedInputStream.read(bArr);
                    if (i12 < 0) {
                        break;
                    }
                    Iterator it4 = linkedHashMap.values().iterator();
                    while (it4.hasNext()) {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        String str3 = string;
                        ((MessageDigest) it4.next()).update(bArr, 0, i12);
                        string = str3;
                        linkedHashMap = linkedHashMap2;
                    }
                }
                String str4 = string;
                bufferedInputStream.close();
                Iterator it5 = linkedHashMap.entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry = (Map.Entry) it5.next();
                    String str5 = (String) entry.getKey();
                    MessageDigest messageDigest = (MessageDigest) entry.getValue();
                    String string5 = jSONObject2.getString(str5);
                    kotlin.jvm.internal.m.e(string5, "getString(...)");
                    String strH = d.h(string5, str5);
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    Iterator it6 = it5;
                    if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new ab(27), 30), strH)) {
                        d("Quilt library checksum changed: ".concat(str2));
                        throw null;
                    }
                    it5 = it6;
                }
                jSONArray = jSONArray2;
                it = it2;
                i10 = i11;
                string = str4;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(bufferedInputStream, th2);
                    throw th3;
                }
            }
        }
        String str6 = string;
        JarFile jarFile = new JarFile(e(root, "quilt-server-launch.jar"), false);
        try {
            byte[] bytes = d.f0(jarFile, "META-INF/MANIFEST.MF").getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            Manifest manifest = new Manifest(new ByteArrayInputStream(bytes));
            if (kotlin.jvm.internal.m.a(manifest.getMainAttributes().getValue("Main-Class"), "org.quiltmc.loader.impl.launch.server.QuiltServerLauncher")) {
                String value = manifest.getMainAttributes().getValue("Class-Path");
                if (kotlin.jvm.internal.m.a(value != null ? sg.k.G0(value, new char[]{' '}, 6) : null, arrayList)) {
                    Properties properties = new Properties();
                    StringReader stringReader = new StringReader(d.f0(jarFile, "quilt-server-launch.properties"));
                    try {
                        properties.load(stringReader);
                        stringReader.close();
                        if (properties.size() != 1 || !kotlin.jvm.internal.m.a(properties.getProperty("launch.mainClass"), "org.quiltmc.loader.impl.launch.knot.KnotServer")) {
                            d("Conflicting Quilt main class.");
                            throw null;
                        }
                        jarFile.close();
                        File file = new File(root, "quilt-server-launcher.properties");
                        if (file.exists()) {
                            if (e(root, "quilt-server-launcher.properties").length() > 65536) {
                                d("Oversized Quilt launcher settings.");
                                throw null;
                            }
                            Properties properties2 = new Properties();
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                properties2.load(fileInputStream);
                                fileInputStream.close();
                                if (properties2.size() != 1 || !kotlin.jvm.internal.m.a(properties2.getProperty("serverJar"), "server.jar")) {
                                    d("Conflicting Quilt vanilla server path.");
                                    throw null;
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    v6.a.e(fileInputStream, th4);
                                    throw th5;
                                }
                            }
                        }
                        int size2 = arrayListL.size();
                        Object obj2 = null;
                        boolean z2 = false;
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj3 = arrayListL.get(i13);
                            i13++;
                            if (((kf) obj3).f4163a.equals("org.quiltmc:quilt-loader:".concat(string2))) {
                                if (z2) {
                                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                                }
                                obj2 = obj3;
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        JarFile jarFile2 = new JarFile(e(root, ((kf) obj2).f4164b), false);
                        try {
                            JSONObject jSONObject3 = new JSONObject(d.f0(jarFile2, "quilt.mod.json")).getJSONObject("quilt_loader");
                            if (kotlin.jvm.internal.m.a(jSONObject3.getString("id"), "quilt_loader") && kotlin.jvm.internal.m.a(jSONObject3.getString("version"), string2)) {
                                if (jarFile2.getJarEntry(sg.r.U("org.quiltmc.loader.impl.launch.server.QuiltServerLauncher", '.', '/') + ".class") != null) {
                                    if (jarFile2.getJarEntry(sg.r.U("org.quiltmc.loader.impl.launch.knot.KnotServer", '.', '/') + ".class") != null) {
                                        jarFile2.close();
                                        JarFile jarFile3 = new JarFile(e(root, "server.jar"), false);
                                        try {
                                            JSONObject jSONObject4 = new JSONObject(d.f0(jarFile3, "version.json"));
                                            jarFile3.close();
                                            q7 q7Var = f3243b;
                                            Integer numX = jg.x(str6, q7Var);
                                            if (numX == null) {
                                                d("Unknown Quilt Java requirement.");
                                                throw null;
                                            }
                                            int iIntValue = numX.intValue();
                                            if (!kotlin.jvm.internal.m.a(jSONObject4.getString("id"), str6) || jSONObject4.optInt("java_version", iIntValue) != iIntValue) {
                                                d("Quilt Minecraft/runtime mismatch.");
                                                throw null;
                                            }
                                            p7 p7Var = p7.f4570a;
                                            wf.t tVar = wf.t.f35060a;
                                            return new pi(str6, string2, iIntValue, "", tVar, "", tVar, "quilt-server-launch.jar", null, q7Var, "prepared-quilt-v1", 3584);
                                        } catch (Throwable th6) {
                                            try {
                                                throw th6;
                                            } catch (Throwable th7) {
                                                v6.a.e(jarFile3, th6);
                                                throw th7;
                                            }
                                        }
                                    }
                                }
                            }
                            d("Quilt loader identity conflicts with exact selection.");
                            throw null;
                        } catch (Throwable th8) {
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                v6.a.e(jarFile2, th8);
                                throw th9;
                            }
                        }
                    } catch (Throwable th10) {
                        try {
                            throw th10;
                        } catch (Throwable th11) {
                            v6.a.e(stringReader, th10);
                            throw th11;
                        }
                    }
                }
            }
            d("Conflicting Quilt launcher.");
            throw null;
        } catch (Throwable th12) {
            try {
                throw th12;
            } catch (Throwable th13) {
                v6.a.e(jarFile, th12);
                throw th13;
            }
        }
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-quilt-v1";
    }
}
