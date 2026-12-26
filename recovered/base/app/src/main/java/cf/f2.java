package cf;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f3650a = new sg.i("[0-9a-f]{40}");

    public static e2 a(File dir, File file, List list) {
        Object obj;
        kotlin.jvm.internal.m.f(dir, "dir");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((e2) obj2).f3565d == file.length()) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                file.delete();
                return null;
            }
            String lowerCase = d.m(file, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, new af.w0(8)).toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            int size = arrayList.size();
            int i4 = 0;
            do {
                if (i4 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i4);
                i4++;
            } while (!((e2) obj).f3562a.equals(lowerCase));
            e2 e2Var = (e2) obj;
            if (e2Var == null) {
                file.delete();
                return null;
            }
            if (!dir.isDirectory() && !dir.mkdirs()) {
                throw new IllegalStateException("Check failed.");
            }
            Files.move(file.toPath(), new File(dir, lowerCase + ".jar").toPath(), StandardCopyOption.REPLACE_EXISTING);
            file.delete();
            return e2Var;
        } catch (Throwable th2) {
            file.delete();
            throw th2;
        }
    }

    public static File b(File dir, String sha1, long j) {
        kotlin.jvm.internal.m.f(dir, "dir");
        kotlin.jvm.internal.m.f(sha1, "sha1");
        Locale locale = Locale.ROOT;
        String lowerCase = sha1.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        File file = new File(dir, lowerCase.concat(".jar"));
        String lowerCase2 = sha1.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
        if (f3650a.e(lowerCase2) && file.isFile() && file.length() == j) {
            return file;
        }
        return null;
    }

    public static File c(File file, String str) throws NoSuchAlgorithmException {
        StringBuilder sb2 = new StringBuilder("wanted-");
        MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        byte[] bytes = sg.k.T0(200, str).getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        sb2.append(sg.k.T0(16, wf.l.N(bArrDigest, "", new r(8), 30)));
        sb2.append(".json");
        return new File(file, sb2.toString());
    }

    public static String d(long j, String websiteUrl) {
        kotlin.jvm.internal.m.f(websiteUrl, "websiteUrl");
        String strY0 = sg.k.Y0(websiteUrl, '/');
        if (!x8.b.g("https://www\\.curseforge\\.com/minecraft/[a-z0-9-]+/[a-z0-9_-]+", "compile(...)", strY0, "input", strY0)) {
            strY0 = null;
        }
        if (strY0 == null) {
            return null;
        }
        return strY0 + "/files/" + j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static List e(File file) {
        ?? I;
        try {
            JSONArray jSONArray = new JSONObject(hg.l.A(file)).getJSONArray("files");
            pg.g gVarL = l3.L(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                arrayList.add(jSONArray.getJSONObject(it.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("sha1");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                String string2 = jSONObject.getString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(string2, "getString(...)");
                String string3 = jSONObject.getString("fileName");
                kotlin.jvm.internal.m.e(string3, "getString(...)");
                long j = jSONObject.getLong("bytes");
                String string4 = jSONObject.getString("url");
                kotlin.jvm.internal.m.e(string4, "getString(...)");
                arrayList2.add(new e2(string, string2, string3, string4, j));
            }
            I = new ArrayList();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                e2 e2Var = (e2) obj2;
                if (f3650a.e(e2Var.f3562a) && e2Var.f3565d > 0 && sg.r.Y(e2Var.f3566e, "https://www.curseforge.com/", false)) {
                    I.add(obj2);
                }
            }
        } catch (Throwable th2) {
            I = n5.i(th2);
        }
        boolean z2 = I instanceof vf.h;
        ?? r7 = I;
        if (z2) {
            r7 = wf.t.f35060a;
        }
        return (List) r7;
    }

    public static void f(File file, String str, ArrayList arrayList) throws NoSuchAlgorithmException {
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File fileC = c(file, str);
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            e2 e2Var = (e2) obj;
            arrayList2.add(new JSONObject().put("sha1", e2Var.f3562a).put(MediationMetaData.KEY_NAME, sg.k.T0(80, e2Var.f3563b)).put("fileName", sg.k.T0(200, e2Var.f3564c)).put("bytes", e2Var.f3565d).put("url", e2Var.f3566e));
        }
        String string = jSONObject.put("files", new JSONArray((Collection) arrayList2)).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        hg.l.H(fileC, string);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            if (sg.r.Y(name, "wanted-", false) && a4.a.z(file2, "getName(...)", ".json", false)) {
                arrayList3.add(file2);
            }
        }
        List listH0 = wf.m.H0(arrayList3, new b(5));
        Iterator it = wf.m.g0(5, listH0).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        List<File> listI0 = wf.m.I0(listH0, 5);
        ArrayList arrayList4 = new ArrayList();
        for (File file3 : listI0) {
            kotlin.jvm.internal.m.c(file3);
            wf.r.Y(e(file3), arrayList4);
        }
        ArrayList arrayList5 = new ArrayList(wf.n.T(arrayList4, 10));
        int size2 = arrayList4.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList4.get(i11);
            i11++;
            arrayList5.add(((e2) obj2).f3562a);
        }
        Set setS0 = wf.m.S0(arrayList5);
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        ArrayList arrayList6 = new ArrayList();
        for (File file4 : fileArrListFiles2) {
            if (a4.a.z(file4, "getName(...)", ".jar", false)) {
                String name2 = file4.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                if (!setS0.contains(sg.k.C0(name2, ".jar"))) {
                    arrayList6.add(file4);
                }
            }
        }
        int size3 = arrayList6.size();
        while (i4 < size3) {
            Object obj3 = arrayList6.get(i4);
            i4++;
            ((File) obj3).delete();
        }
        new File(file, "wanted.json").delete();
    }
}
