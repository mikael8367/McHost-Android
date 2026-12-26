package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x2 f5233a = new x2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f5234b = new sg.i("1\\.(2[0-9])(\\.[0-9]+)?|[2-9][0-9]\\.[0-9]+(\\.[0-9]+)?");

    /* JADX WARN: Code duplicated, block: B:120:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    /* JADX WARN: Code duplicated, block: B:51:0x011e  */
    /* JADX WARN: Code duplicated, block: B:53:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc A[LOOP:7: B:70:0x01a9->B:86:0x01dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0204  */
    /* JADX WARN: Code duplicated, block: B:99:0x0218  */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object, java.util.List] */
    public static h0 a(String mc2, List files) {
        StringBuilder sb2;
        Object obj;
        String string;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i4;
        Iterator it;
        Object next;
        String str;
        Object next2;
        String str2;
        Object obj2;
        int size2;
        int i10;
        Object obj3;
        ?? r10;
        Integer numValueOf;
        ArrayList arrayList3;
        Iterator it2;
        ArrayList arrayList4;
        Iterator it3;
        int iMax;
        int i11;
        Object obj4;
        Object obj5;
        int iG;
        Integer numA0;
        int iIntValue;
        Integer numA1;
        int iIntValue2;
        int size3;
        int i12;
        Object obj6;
        Object obj7;
        h0 h0Var;
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(mc2, "mc");
        int i13 = 1;
        int i14 = 0;
        List listG0 = sg.k.G0(mc2, new char[]{'.'}, 6);
        if (!kotlin.jvm.internal.m.a(listG0.get(0), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION) || listG0.size() < 2) {
            sb2 = new StringBuilder();
            sb2.append((String) listG0.get(0));
            sb2.append('.');
            if (1 >= listG0.size()) {
                obj = "0";
            }
            sb2.append((String) obj);
            string = sb2.toString();
            arrayList = new ArrayList();
            for (Object obj8 : files) {
                h0Var = (h0) obj8;
                if (h0Var.f3835e != 1 && h0Var.f3842m && !h0Var.f3841l && sg.r.P(h0Var.f3834d, ".jar", true)) {
                    long j = h0Var.f3836f;
                    if (1 <= j && j < 268435457) {
                        arrayList.add(obj8);
                    }
                }
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i4 = 0;
            while (i4 < size) {
                obj7 = arrayList.get(i4);
                i4++;
                if (((h0) obj7).f3839i.contains(mc2)) {
                    arrayList2.add(obj7);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
                size3 = arrayList.size();
                i12 = 0;
                while (i12 < size3) {
                    obj6 = arrayList.get(i12);
                    i12++;
                    if (((h0) obj6).f3839i.contains(string)) {
                        arrayList2.add(obj6);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
                size2 = arrayList.size();
                i10 = 0;
                while (i10 < size2) {
                    obj3 = arrayList.get(i10);
                    i10++;
                    r10 = ((h0) obj3).f3839i;
                    if (r10.isEmpty()) {
                        for (String str3 : r10) {
                            if (f5234b.e(str3)) {
                                numValueOf = Integer.valueOf(i14);
                                char[] cArr = new char[i13];
                                cArr[i14] = '.';
                                List listG1 = sg.k.G0(str3, cArr, 6);
                                arrayList3 = new ArrayList(wf.n.T(listG1, 10));
                                it2 = listG1.iterator();
                                while (it2.hasNext()) {
                                    numA1 = sg.r.a0((String) it2.next());
                                    if (numA1 != null) {
                                        iIntValue2 = numA1.intValue();
                                    } else {
                                        iIntValue2 = i14;
                                    }
                                    arrayList3.add(Integer.valueOf(iIntValue2));
                                }
                                char[] cArr2 = new char[i13];
                                cArr2[i14] = '.';
                                List listG2 = sg.k.G0(mc2, cArr2, 6);
                                arrayList4 = new ArrayList(wf.n.T(listG2, 10));
                                it3 = listG2.iterator();
                                while (it3.hasNext()) {
                                    numA0 = sg.r.a0((String) it3.next());
                                    if (numA0 != null) {
                                        iIntValue = numA0.intValue();
                                    } else {
                                        iIntValue = i14;
                                    }
                                    arrayList4.add(Integer.valueOf(iIntValue));
                                }
                                iMax = Math.max(arrayList3.size(), arrayList4.size());
                                i11 = i14;
                                while (true) {
                                    if (i11 >= iMax) {
                                        if (i11 >= 0 || i11 >= arrayList3.size()) {
                                            obj4 = numValueOf;
                                        } else {
                                            obj4 = arrayList3.get(i11);
                                        }
                                        int iIntValue3 = ((Number) obj4).intValue();
                                        if (i11 >= 0 || i11 >= arrayList4.size()) {
                                            obj5 = numValueOf;
                                        } else {
                                            obj5 = arrayList4.get(i11);
                                        }
                                        iG = kotlin.jvm.internal.m.g(iIntValue3, ((Number) obj5).intValue());
                                        if (iG != 0) {
                                            i11++;
                                        } else if (iG < 0) {
                                        }
                                    }
                                    arrayList2.add(obj3);
                                    break;
                                }
                            }
                            i13 = 1;
                            i14 = 0;
                        }
                    }
                    i13 = 1;
                    i14 = 0;
                }
            }
            it = arrayList2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    str = ((h0) next).f3843n;
                    do {
                        next2 = it.next();
                        str2 = ((h0) next2).f3843n;
                        if (str.compareTo(str2) < 0) {
                            next = next2;
                            str = str2;
                        }
                    } while (it.hasNext());
                }
                obj2 = next;
            } else {
                obj2 = null;
            }
            return (h0) obj2;
        }
        sb2 = new StringBuilder();
        sb2.append((String) listG0.get(0));
        sb2.append('.');
        obj = listG0.get(1);
        sb2.append((String) obj);
        string = sb2.toString();
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            h0Var = (h0) obj8;
            if (h0Var.f3835e != 1) {
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i4 = 0;
        while (i4 < size) {
            obj7 = arrayList.get(i4);
            i4++;
            if (((h0) obj7).f3839i.contains(mc2)) {
                arrayList2.add(obj7);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = new ArrayList();
            size3 = arrayList.size();
            i12 = 0;
            while (i12 < size3) {
                obj6 = arrayList.get(i12);
                i12++;
                if (((h0) obj6).f3839i.contains(string)) {
                    arrayList2.add(obj6);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = new ArrayList();
            size2 = arrayList.size();
            i10 = 0;
            while (i10 < size2) {
                obj3 = arrayList.get(i10);
                i10++;
                r10 = ((h0) obj3).f3839i;
                if (r10.isEmpty()) {
                    while (r10.hasNext()) {
                        if (f5234b.e(str3)) {
                            numValueOf = Integer.valueOf(i14);
                            char[] cArr3 = new char[i13];
                            cArr3[i14] = '.';
                            List listG3 = sg.k.G0(str3, cArr3, 6);
                            arrayList3 = new ArrayList(wf.n.T(listG3, 10));
                            it2 = listG3.iterator();
                            while (it2.hasNext()) {
                                numA1 = sg.r.a0((String) it2.next());
                                if (numA1 != null) {
                                    iIntValue2 = numA1.intValue();
                                } else {
                                    iIntValue2 = i14;
                                }
                                arrayList3.add(Integer.valueOf(iIntValue2));
                            }
                            char[] cArr4 = new char[i13];
                            cArr4[i14] = '.';
                            List listG4 = sg.k.G0(mc2, cArr4, 6);
                            arrayList4 = new ArrayList(wf.n.T(listG4, 10));
                            it3 = listG4.iterator();
                            while (it3.hasNext()) {
                                numA0 = sg.r.a0((String) it3.next());
                                if (numA0 != null) {
                                    iIntValue = numA0.intValue();
                                } else {
                                    iIntValue = i14;
                                }
                                arrayList4.add(Integer.valueOf(iIntValue));
                            }
                            iMax = Math.max(arrayList3.size(), arrayList4.size());
                            i11 = i14;
                            while (true) {
                                if (i11 >= iMax) {
                                    if (i11 >= 0) {
                                        obj4 = numValueOf;
                                    } else {
                                        obj4 = numValueOf;
                                    }
                                    int iIntValue4 = ((Number) obj4).intValue();
                                    if (i11 >= 0) {
                                        obj5 = numValueOf;
                                    } else {
                                        obj5 = numValueOf;
                                    }
                                    iG = kotlin.jvm.internal.m.g(iIntValue4, ((Number) obj5).intValue());
                                    if (iG != 0) {
                                        i11++;
                                    } else if (iG < 0) {
                                    }
                                }
                                arrayList2.add(obj3);
                                break;
                                break;
                            }
                        }
                        i13 = 1;
                        i14 = 0;
                    }
                }
                i13 = 1;
                i14 = 0;
            }
        }
        it = arrayList2.iterator();
        if (it.hasNext()) {
            obj2 = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                str = ((h0) next).f3843n;
                do {
                    next2 = it.next();
                    str2 = ((h0) next2).f3843n;
                    if (str.compareTo(str2) < 0) {
                        next = next2;
                        str = str2;
                    }
                } while (it.hasNext());
            }
            obj2 = next;
        }
        return (h0) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    public static List b(File file) {
        wf.t tVar;
        ?? I;
        boolean z2;
        ?? r7;
        wf.t tVar2 = wf.t.f35060a;
        try {
            File file2 = new File(file, ".mchost-curseforge.json");
            if (!file2.isFile() || file2.length() > 1048576) {
                return tVar2;
            }
            JSONArray jSONArray = new JSONObject(hg.l.A(file2)).getJSONArray("plugins");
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
                long j = jSONObject.getLong("modId");
                long j10 = jSONObject.getLong("fileId");
                String string = jSONObject.getString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(string, "getString(...)");
                String strOptString = jSONObject.optString("author");
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                tVar = tVar2;
                try {
                    String string2 = jSONObject.getString("fileName");
                    kotlin.jvm.internal.m.e(string2, "getString(...)");
                    String strOptString2 = jSONObject.optString("version");
                    kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                    String strOptString3 = jSONObject.optString("webUrl");
                    kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                    String strOptString4 = jSONObject.optString("sha1");
                    kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                    arrayList2.add(new i0(j, j10, string, strOptString, string2, strOptString2, strOptString3, strOptString4));
                    tVar2 = tVar;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            tVar = tVar2;
            I = new ArrayList();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                i0 i0Var = (i0) obj2;
                if (c(i0Var.f3950e) && new File(file, i0Var.f3950e).isFile()) {
                    I.add(obj2);
                }
            }
            z2 = I instanceof vf.h;
            r7 = I;
            if (z2) {
                r7 = tVar;
            }
            return (List) r7;
        } catch (Throwable th3) {
            th = th3;
            tVar = tVar2;
        }
        I = n5.i(th);
        z2 = I instanceof vf.h;
        r7 = I;
        if (z2) {
            r7 = tVar;
        }
        return (List) r7;
    }

    public static boolean c(String str) {
        int length = str.length();
        if (5 <= length && length < 201 && sg.r.P(str, ".jar", true) && !sg.r.Y(str, ".", false)) {
            for (int i4 = 0; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (cCharAt != '/' && cCharAt != '\\' && cCharAt != ':' && cCharAt >= ' ') {
                }
            }
            return true;
        }
        return false;
    }

    public static String d(File file) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new r(9), 30);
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

    /* JADX WARN: Code duplicated, block: B:22:0x00cc  */
    public static void e(File dir, ArrayList arrayList) {
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(dir, "dir");
        File file = new File(dir, ".mchost-curseforge.json");
        File file2 = new File(dir, ".mchost-curseforge.json.tmp");
        JSONObject jSONObjectPut = new JSONObject().put("version", 1);
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            i0 i0Var = (i0) obj;
            i0Var.getClass();
            JSONObject jSONObjectPut2 = new JSONObject().put("modId", i0Var.f3946a).put("fileId", i0Var.f3947b).put(MediationMetaData.KEY_NAME, i0Var.f3948c).put("author", i0Var.f3949d).put("fileName", i0Var.f3950e).put("version", i0Var.f3951f).put("webUrl", i0Var.f3952g).put("sha1", i0Var.f3953h);
            kotlin.jvm.internal.m.e(jSONObjectPut2, "put(...)");
            arrayList2.add(jSONObjectPut2);
        }
        String string = jSONObjectPut.put("plugins", new JSONArray((Collection) arrayList2)).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        hg.l.H(file2, string);
        if (file2.renameTo(file)) {
            return;
        }
        file.delete();
        if (file2.renameTo(file)) {
            return;
        }
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.cf_e_save);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Cannot save the plugin. Check free storage and retry.";
            }
        } else {
            str = "Cannot save the plugin. Check free storage and retry.";
        }
        throw new be(str, null);
    }
}
