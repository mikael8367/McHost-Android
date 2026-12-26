package cf;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.fatfrog.mchost.R;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f4558a = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f4559b = new ConcurrentHashMap();

    public p4() {
        yc ycVar = yc.f5358a;
    }

    public static List A(Context context) {
        yj yjVarU;
        kotlin.jvm.internal.m.f(context, "context");
        File file = new File(context.getFilesDir(), "paper_jars");
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                String strV = hg.l.v(file2);
                if (strV.equalsIgnoreCase("jar") || strV.equalsIgnoreCase("zip") || strV.equalsIgnoreCase("mrpack")) {
                    arrayList.add(file2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            File file3 = (File) obj;
            kotlin.jvm.internal.m.c(file3);
            int iOrdinal = l3.g(hg.l.v(file3)).ordinal();
            if (iOrdinal == 0) {
                yjVarU = U(file3);
            } else {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                yjVarU = T(file3);
            }
            if (yjVarU != null) {
                arrayList2.add(yjVarU);
            }
        }
        return wf.m.H0(arrayList2, new s3(new b(10), 1));
    }

    public static String B(String str) {
        String strU = sg.r.U(sg.k.W0(sg.k.V0(str).toString(), '\"', '\''), '\\', '/');
        if (sg.k.s0(strU)) {
            return null;
        }
        int i4 = 0;
        if (sg.r.Y(strU, "/", false) || sg.k.e0(strU, ":", false)) {
            return null;
        }
        List listG0 = sg.k.G0(strU, new char[]{'/'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG0) {
            if (!sg.k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                String str2 = (String) obj2;
                if (kotlin.jvm.internal.m.a(str2, ".") || kotlin.jvm.internal.m.a(str2, "..")) {
                    return null;
                }
            }
        }
        return wf.m.s0(arrayList, "/", null, null, null, 62);
    }

    public static String C(String str) {
        String string = sg.k.V0(str).toString();
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", string, locale, "toLowerCase(...)");
        if (x8.b.f("[0-9a-f]{64}", "compile(...)", strC)) {
            return strC;
        }
        return null;
    }

    public static ArrayList D(String str) {
        String strC;
        String strB;
        ArrayList arrayList = new ArrayList();
        rg.g gVar = new rg.g(rg.l.C(rg.l.G(sg.k.w0(str), new r(22)), new r(23)));
        while (gVar.hasNext()) {
            List listG0 = sg.k.G0((String) gVar.next(), new char[]{'\t'}, 6);
            if (listG0.size() != 3 || (strC = C((String) listG0.get(0))) == null || (strB = B((String) listG0.get(2))) == null) {
                return null;
            }
            arrayList.add(new k4(strC, strB));
        }
        return arrayList;
    }

    public static File E(Context context, xe.g config) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(config, "config");
        File file = new File(context.getExternalFilesDir(null), "servers");
        File file2 = new File(file, config.f35954a);
        File file3 = new File(file, config.f35955b);
        return (config.f35978z == null && config.E == null && !file2.exists() && file3.isDirectory()) ? file3 : file2;
    }

    public static String F(String str, String str2) {
        String strB = B(str2);
        if (strB == null) {
            return null;
        }
        return B(str + '/' + strB);
    }

    public static mi G(File file) {
        vi viVar;
        aj ajVar;
        String str;
        String strO;
        wi wiVarG = g(file);
        if (wiVarG != null && wiVarG.f5217a && (viVar = wiVarG.f5218b) != null && (str = (ajVar = viVar.f5116b).f3250a) != null) {
            int iOrdinal = ajVar.f3251b.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        String str2 = ajVar.f3252c;
                        if (str2 != null) {
                            if (str.equals("1.20") || str.equals("1.20.1")) {
                                strO = "libraries/net/neoforged/forge/" + str + '-' + str2 + "/unix_args.txt";
                            } else {
                                strO = s.f0.o("libraries/net/neoforged/neoforge/", str2, "/unix_args.txt");
                            }
                            String strB0 = sg.k.B0("@" + strO, "@");
                            if (!new File(file, sg.r.U(strB0, '/', File.separatorChar)).isFile()) {
                                String strE = l3.e("NeoForge", str, strB0);
                                return new mi(false, null, new ni(true, str, lj.NEOFORGE, strE, true, 32), strE);
                            }
                        }
                    } else if (iOrdinal != 3 && iOrdinal != 4) {
                        throw new bb.m(false);
                    }
                }
            } else if (!new File(file, "fabric-server-launch.jar").isFile()) {
                String strE2 = l3.e("Fabric", str, "fabric-server-launch.jar");
                return new mi(false, null, new ni(true, str, lj.FABRIC, strE2, true, 32), strE2);
            }
        }
        return null;
    }

    public static String H(JarFile jarFile, String str) throws IOException {
        ZipEntry entry = jarFile.getEntry(str);
        if (entry == null || entry.isDirectory()) {
            return null;
        }
        int i4 = 2097152;
        if (entry.getSize() > 2097152) {
            return null;
        }
        InputStream inputStream = jarFile.getInputStream(entry);
        kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
        BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
        try {
            byte[] bArr = new byte[2097153];
            int i10 = 0;
            while (i10 < 2097153) {
                int i11 = bufferedInputStream.read(bArr, i10, 2097153 - i10);
                if (i11 <= 0) {
                    break;
                }
                i10 += i11;
            }
            if (i10 <= 2097152) {
                i4 = i10;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            String str2 = new String(bArrCopyOf, sg.a.f32172a);
            bufferedInputStream.close();
            return str2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedInputStream, th2);
                throw th3;
            }
        }
    }

    public static n4 I(JarFile jarFile, String str) throws IOException {
        String property;
        String strC;
        String property2;
        String strC2;
        String strH = H(jarFile, "patch.properties");
        if (strH != null) {
            Properties properties = new Properties();
            properties.load(new StringReader(strH));
            if (str != null) {
                if (sg.k.s0(str)) {
                    str = null;
                }
                if (str != null) {
                    properties.load(new StringReader(str));
                }
            }
            String property3 = properties.getProperty("version");
            if (property3 != null) {
                if (sg.k.s0(property3)) {
                    property3 = null;
                }
                if (property3 != null && (property = properties.getProperty("originalHash")) != null && (strC = C(property)) != null && (property2 = properties.getProperty("patchedHash")) != null && (strC2 = C(property2)) != null) {
                    String strF = F("cache", "mojang_" + property3 + ".jar");
                    if (strF != null) {
                        String strF2 = F("cache", "patched_" + property3 + ".jar");
                        if (strF2 != null) {
                            return new n4(l3.G(property3) ? property3 : null, th.F(new m4(strF, strC), new m4(strF2, strC2)));
                        }
                    }
                }
            }
        }
        return null;
    }

    public static n4 J(JarFile jarFile) throws IOException {
        String string;
        String strH;
        Object next;
        String strC;
        String strF;
        String strH2;
        ArrayList arrayListD;
        ArrayList arrayList;
        String strB;
        String strC2;
        String strB2;
        String strH3 = H(jarFile, "META-INF/main-class");
        if (strH3 != null && (string = sg.k.V0(strH3).toString()) != null) {
            if (sg.k.s0(string)) {
                string = null;
            }
            if (string != null && (strH = H(jarFile, "META-INF/download-context")) != null) {
                Iterator it = sg.k.w0(strH).iterator();
                do {
                    sg.e eVar = (sg.e) it;
                    if (!eVar.hasNext()) {
                        next = null;
                        break;
                    }
                    next = eVar.next();
                } while (sg.k.s0((String) next));
                String str = (String) next;
                if (str != null) {
                    String string2 = sg.k.V0(str).toString();
                    int i4 = 1;
                    int i10 = 0;
                    List listG0 = sg.k.G0(string2, new char[]{'\t'}, 6);
                    m4 m4Var = (listG0.size() != 3 || (strC = C((String) listG0.get(0))) == null || (strF = F("cache", (String) listG0.get(2))) == null) ? null : new m4(strF, strC);
                    if (m4Var != null) {
                        String str2 = m4Var.f4306a;
                        String strH4 = H(jarFile, "META-INF/versions.list");
                        if (strH4 != null && (strH2 = H(jarFile, "META-INF/libraries.list")) != null) {
                            String strH5 = H(jarFile, "META-INF/patches.list");
                            if (strH5 == null) {
                                strH5 = "";
                            }
                            ArrayList arrayListD2 = D(strH4);
                            if (arrayListD2 != null && !arrayListD2.isEmpty() && (arrayListD = D(strH2)) != null) {
                                ArrayList arrayList2 = new ArrayList();
                                rg.g gVar = new rg.g(rg.l.C(rg.l.G(sg.k.w0(strH5), new r(20)), new r(21)));
                                while (gVar.hasNext()) {
                                    String str3 = (String) gVar.next();
                                    int i11 = i10;
                                    char[] cArr = new char[i4];
                                    cArr[i11] = '\t';
                                    List listG1 = sg.k.G0(str3, cArr, 6);
                                    if (listG1.size() != 7 || (strB = B((String) listG1.get(i11))) == null || !wf.l.W(new String[]{"versions", "libraries"}).contains(strB) || (strC2 = C((String) listG1.get(3))) == null || (strB2 = B((String) listG1.get(6))) == null) {
                                        arrayList2 = null;
                                        break;
                                    }
                                    arrayList2.add(new l4(strB, strC2, strB2));
                                    i4 = 1;
                                    i10 = 0;
                                }
                                if (arrayList2 == null) {
                                    return null;
                                }
                                ArrayList arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
                                int i12 = 0;
                                for (int size = arrayList2.size(); i12 < size; size = size) {
                                    Object obj = arrayList2.get(i12);
                                    i12++;
                                    l4 l4Var = (l4) obj;
                                    arrayList3.add(new vf.g(l4Var.f4205a, l4Var.f4207c));
                                }
                                Set setS0 = wf.m.S0(arrayList3);
                                xf.b bVarR = th.r();
                                bVarR.add(new m4(str2, m4Var.f4307b));
                                ArrayList arrayList4 = new ArrayList();
                                int size2 = arrayListD2.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj2 = arrayListD2.get(i13);
                                    int i14 = i13 + 1;
                                    int i15 = size2;
                                    if (!setS0.contains(new vf.g("versions", ((k4) obj2).f4119b))) {
                                        arrayList4.add(obj2);
                                    }
                                    size2 = i15;
                                    i13 = i14;
                                }
                                int size3 = arrayList4.size();
                                int i16 = 0;
                                while (i16 < size3) {
                                    Object obj3 = arrayList4.get(i16);
                                    i16++;
                                    k4 k4Var = (k4) obj3;
                                    String strF2 = F("versions", k4Var.f4119b);
                                    ArrayList arrayList5 = arrayList4;
                                    if (strF2 != null) {
                                        bVarR.add(new m4(strF2, k4Var.f4118a));
                                    }
                                    arrayList4 = arrayList5;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                int size4 = arrayListD.size();
                                int i17 = 0;
                                while (i17 < size4) {
                                    Object obj4 = arrayListD.get(i17);
                                    i17++;
                                    if (!setS0.contains(new vf.g("libraries", ((k4) obj4).f4119b))) {
                                        arrayList6.add(obj4);
                                    }
                                }
                                int size5 = arrayList6.size();
                                int i18 = 0;
                                while (i18 < size5) {
                                    Object obj5 = arrayList6.get(i18);
                                    i18++;
                                    k4 k4Var2 = (k4) obj5;
                                    String strF3 = F("libraries", k4Var2.f4119b);
                                    if (strF3 != null) {
                                        bVarR.add(new m4(strF3, k4Var2.f4118a));
                                    }
                                }
                                int size6 = arrayList2.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    Object obj6 = arrayList2.get(i19);
                                    i19++;
                                    l4 l4Var2 = (l4) obj6;
                                    String strF4 = F(l4Var2.f4205a, l4Var2.f4207c);
                                    if (strF4 != null) {
                                        bVarR.add(new m4(strF4, l4Var2.f4206b));
                                    }
                                }
                                xf.b bVarG = th.g(bVarR);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                ListIterator listIterator = bVarG.listIterator(0);
                                while (true) {
                                    s1.q qVar = (s1.q) listIterator;
                                    if (!qVar.hasNext()) {
                                        arrayList = new ArrayList(linkedHashMap.size());
                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                            arrayList.add(new m4((String) entry.getKey(), (String) entry.getValue()));
                                        }
                                        break;
                                    }
                                    m4 m4Var2 = (m4) qVar.next();
                                    String str4 = m4Var2.f4306a;
                                    String str5 = m4Var2.f4307b;
                                    String str6 = (String) linkedHashMap.get(str4);
                                    if (str6 != null && !str6.equals(str5)) {
                                        arrayList = null;
                                        break;
                                    }
                                    linkedHashMap.put(m4Var2.f4306a, str5);
                                }
                                if (arrayList == null) {
                                    return null;
                                }
                                return new n4(l3.a(string + '\n' + str2 + '\n' + strH4 + '\n' + strH2 + '\n' + strH5 + '\n', lj.PAPER), arrayList);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String K(File file, int i4) {
        Object objI;
        if (!file.isFile() || file.length() > 2097152) {
            return "";
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), sg.a.f32172a), 8192);
            try {
                objI = sg.k.T0(i4, androidx.room.p0.n(bufferedReader));
                bufferedReader.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
        return (String) (objI instanceof vf.h ? "" : objI);
    }

    public static String L(File file, int i4) throws IOException {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        try {
            byte[] bArr = new byte[i4];
            int i10 = bufferedInputStream.read(bArr);
            if (i10 <= 0) {
                str = "";
            } else {
                jg.f(0, i10, i4);
                str = new String(bArr, 0, i10, sg.a.f32172a);
            }
            bufferedInputStream.close();
            return str;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedInputStream, th2);
                throw th3;
            }
        }
    }

    public static boolean M(String str, String str2, String str3, lj ljVar, boolean z2) {
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", str, locale, "toLowerCase(...)");
        return (sg.k.e0(strC, "serverpackcreator.serverstarter", false) || sg.k.e0(str2, "serverstarter", false) || sg.k.e0(str3, "serverstarter", false)) || (wf.l.W(new lj[]{lj.PAPER, lj.PURPUR}).contains(ljVar) && (z2 || sg.k.e0(strC, "paperclip", false) || sg.k.e0(str2, "paperclip", false)));
    }

    public static File N(Context context, String str) throws IOException {
        File file = new File(context.getFilesDir(), "paper_jars");
        file.mkdirs();
        File canonicalFile = file.getCanonicalFile();
        File canonicalFile2 = new File(canonicalFile, str).getCanonicalFile();
        if (!kotlin.jvm.internal.m.a(canonicalFile2, canonicalFile)) {
            String path = canonicalFile2.getPath();
            StringBuilder sbP = l.c.p(path, "getPath(...)");
            sbP.append(canonicalFile.getPath());
            sbP.append(File.separator);
            if (sg.r.Y(path, sbP.toString(), false)) {
                return canonicalFile2;
            }
        }
        throw new SecurityException("Invalid saved server file path.");
    }

    public static boolean O(Context context, xe.g config) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(config, "config");
        File fileW = w(context, config);
        File file = new File(fileW, "server-icon.png");
        File file2 = new File(fileW, ".mchost-default-icon-v2");
        fileW.mkdirs();
        Drawable drawable = context.getDrawable(R.drawable.ic_launcher);
        if (drawable == null) {
            return false;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.m.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                hg.l.H(file2, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                bitmapCreateBitmap.recycle();
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            bitmapCreateBitmap.recycle();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    public static boolean P(Context context, xe.g config, Uri uri) throws IOException {
        Bitmap bitmapCopy;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(uri, "uri");
        File fileW = w(context, config);
        File file = new File(fileW, "server-icon.png");
        File file2 = new File(fileW, ".mchost-default-icon-v2");
        fileW.mkdirs();
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                inputStreamOpenInputStream.close();
                if (bitmapDecodeStream != null) {
                    if (bitmapDecodeStream.getWidth() == 64 && bitmapDecodeStream.getHeight() == 64) {
                        Bitmap.Config config2 = bitmapDecodeStream.getConfig();
                        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
                        if (config2 == config3) {
                            bitmapCopy = bitmapDecodeStream.copy(config3, false);
                            kotlin.jvm.internal.m.e(bitmapCopy, "copy(...)");
                        } else {
                            bitmapCopy = Bitmap.createScaledBitmap(bitmapDecodeStream, 64, 64, true).copy(Bitmap.Config.ARGB_8888, false);
                            kotlin.jvm.internal.m.e(bitmapCopy, "copy(...)");
                        }
                    } else {
                        bitmapCopy = Bitmap.createScaledBitmap(bitmapDecodeStream, 64, 64, true).copy(Bitmap.Config.ARGB_8888, false);
                        kotlin.jvm.internal.m.e(bitmapCopy, "copy(...)");
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.close();
                            file2.delete();
                            if (bitmapCopy != bitmapDecodeStream) {
                                bitmapDecodeStream.recycle();
                            }
                            bitmapCopy.recycle();
                            return true;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        if (bitmapCopy != bitmapDecodeStream) {
                            bitmapDecodeStream.recycle();
                        }
                        bitmapCopy.recycle();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    v6.a.e(inputStreamOpenInputStream, th5);
                    throw th6;
                }
            }
        }
        return false;
    }

    public static yj T(File file) {
        if (!file.isFile()) {
            return null;
        }
        xj xjVarG = l3.g(hg.l.v(file));
        xj xjVar = xj.f5309b;
        if (xjVarG != xjVar) {
            return null;
        }
        String name = file.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        String strB = l3.b(file);
        long length = file.length();
        long jLastModified = file.lastModified();
        String strV = hg.l.v(file);
        Locale locale = Locale.US;
        return new yj(name, strB, "", length, jLastModified, xjVar, x8.b.c(locale, "US", strV, locale, "toLowerCase(...)"));
    }

    public static yj U(File file) {
        if (!file.isFile()) {
            return null;
        }
        xj xjVarG = l3.g(hg.l.v(file));
        xj xjVar = xj.f5308a;
        if (xjVarG != xjVar) {
            return null;
        }
        String name = file.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        return new yj(name, l3.b(file), "", file.length(), file.lastModified(), xjVar, "jar");
    }

    public static ni V(String str, String str2, String str3, String str4) {
        String strF = null;
        if (str == null || sg.k.s0(str)) {
            str = null;
        }
        if (str2 == null || sg.k.s0(str2)) {
            str2 = null;
        }
        String strS0 = wf.m.s0(wf.l.H(new String[]{str, str2}), " ", null, null, null, 62);
        if (sg.k.s0(strS0)) {
            strS0 = "Modpack";
        }
        if (str3 != null) {
            if (sg.k.s0(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                strF = a4.a.f('.', " Loader: ", str3);
            }
        }
        if (strF == null) {
            strF = "";
        }
        return new ni(false, null, null, strS0 + " modpack " + str4 + " detected." + strF + " This is a launcher pack, not a complete runnable server pack. Upload runnable server files or a server JAR instead.", false, 104);
    }

    public static void W(File file, File file2) throws IOException {
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File canonicalFile = file2.getCanonicalFile();
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
        try {
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                File canonicalFile2 = new File(file2, nextEntry.getName()).getCanonicalFile();
                if (!kotlin.jvm.internal.m.a(canonicalFile2, canonicalFile)) {
                    String path = canonicalFile2.getPath();
                    kotlin.jvm.internal.m.e(path, "getPath(...)");
                    if (!sg.r.Y(path, canonicalFile.getPath() + File.separator, false)) {
                        throw new SecurityException("Zip Slip detected");
                    }
                }
                if (nextEntry.isDirectory()) {
                    canonicalFile2.mkdirs();
                } else {
                    File parentFile = canonicalFile2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(canonicalFile2);
                    try {
                        s5.r.g(zipInputStream, fileOutputStream, 8192);
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                }
                zipInputStream.closeEntry();
            }
            zipInputStream.close();
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(zipInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v3 */
    public static ni a(File file, String str, File file2, ni niVar) {
        Object objI;
        Object objI2;
        Object objI3;
        ni niVar2;
        Object objI4;
        String str2;
        boolean z2 = niVar.f4459g;
        lj ljVar = niVar.f4456d;
        if (z2 && wf.l.W(new lj[]{lj.PAPER, lj.PURPUR}).contains(ljVar)) {
            try {
                JarFile jarFile = new JarFile(file2);
                try {
                    objI = J(jarFile);
                    if (objI == null) {
                        File file3 = new File(file, "paperclip.properties");
                        if (!file3.isFile()) {
                            file3 = null;
                        }
                        objI = I(jarFile, file3 != null ? K(file3, 65536) : null);
                    }
                    jarFile.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(jarFile, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                objI = n5.i(th4);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            n4 n4Var = (n4) objI;
            if (n4Var != null) {
                List<m4> list = n4Var.f4389a;
                if (!list.isEmpty()) {
                    for (m4 m4Var : list) {
                        try {
                            File file4 = new File(file, m4Var.f4306a);
                            if (!file4.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath())) {
                                throw new SecurityException("Invalid Paperclip cache path.");
                            }
                            objI2 = file4;
                        } catch (Throwable th5) {
                            objI2 = n5.i(th5);
                        }
                        boolean z8 = objI2 instanceof vf.h;
                        Object obj = objI2;
                        if (z8) {
                            obj = null;
                        }
                        File file5 = (File) obj;
                        if (file5 != null && file5.isFile()) {
                            File file6 = new File(file, ".mchost-verified-files");
                            StringBuilder sb2 = new StringBuilder();
                            String str3 = m4Var.f4306a;
                            String str4 = m4Var.f4307b;
                            sb2.append(str3);
                            sb2.append('\t');
                            sb2.append(file5.length());
                            sb2.append('\t');
                            sb2.append(file5.lastModified());
                            sb2.append('\t');
                            sb2.append(str4);
                            String string = sb2.toString();
                            try {
                                objI3 = hg.l.z(file6);
                            } catch (Throwable th6) {
                                objI3 = n5.i(th6);
                            }
                            boolean z10 = objI3 instanceof vf.h;
                            wf.t tVar = wf.t.f35060a;
                            Object obj2 = objI3;
                            if (z10) {
                                obj2 = tVar;
                            }
                            if (!((List) obj2).contains(string)) {
                                if (file5.isFile()) {
                                    try {
                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                        FileInputStream fileInputStream = new FileInputStream(file5);
                                        try {
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int i4 = fileInputStream.read(bArr);
                                                if (i4 <= 0) {
                                                    break;
                                                }
                                                niVar2 = null;
                                                try {
                                                    messageDigest.update(bArr, 0, i4);
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    Throwable th8 = th;
                                                    try {
                                                        throw th8;
                                                    } catch (Throwable th9) {
                                                        v6.a.e(fileInputStream, th8);
                                                        throw th9;
                                                    }
                                                }
                                            }
                                            niVar2 = null;
                                            try {
                                                fileInputStream.close();
                                                byte[] bArrDigest = messageDigest.digest();
                                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                                objI4 = wf.l.N(bArrDigest, "", new r(19), 30);
                                            } catch (Throwable th10) {
                                                th = th10;
                                                objI4 = n5.i(th);
                                            }
                                            if (objI4 instanceof vf.h) {
                                                objI4 = niVar2;
                                            }
                                            str2 = (String) objI4;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            niVar2 = null;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        niVar2 = null;
                                    }
                                } else {
                                    str2 = null;
                                    niVar2 = null;
                                }
                                if (!kotlin.jvm.internal.m.a(str2, str4)) {
                                    return niVar2;
                                }
                                try {
                                    ?? r7 = file6.isFile() ? file6 : niVar2;
                                    Object objZ = r7 != 0 ? hg.l.z(r7) : niVar2;
                                    ?? r14 = objZ == null ? tVar : objZ;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj3 : r14) {
                                        String str5 = (String) obj3;
                                        if (!sg.k.s0(str5) && !sg.k.P0(str5, '\t').equals(m4Var.f4306a)) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    hg.l.H(file6, wf.m.s0(wf.m.B0(wf.m.J0(CommonGatewayClient.CODE_400, arrayList), string), "\n", null, "\n", null, 58));
                                } catch (Throwable th13) {
                                    n5.i(th13);
                                }
                            }
                        }
                    }
                }
                String str6 = niVar.f4455c;
                if (str6 == null) {
                    str6 = n4Var.f4390b;
                }
                return ni.a(niVar, str6, s.f0.q(new StringBuilder(), ljVar.f4278a, " prepared server folder detected in ", str, ". Verified Paperclip/Purpurclip cache and listed runtime files for offline launch."), 43);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x0246  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e1  */
    public static ni d(File file) {
        boolean zBooleanValue;
        Object objI;
        boolean z2;
        boolean z8;
        String str;
        boolean z10;
        boolean z11;
        Object objI2;
        Enumeration<JarEntry> enumeration;
        char c10;
        Attributes mainAttributes;
        Set<Map.Entry<Object, Object>> setEntrySet;
        Attributes mainAttributes2;
        Attributes mainAttributes3;
        Attributes mainAttributes4;
        Object objI3;
        kotlin.jvm.internal.m.f(file, "file");
        ni niVarQ = q(file);
        if (niVarQ != null) {
            return niVarQ;
        }
        if (!file.isFile() || file.length() <= 0) {
            zBooleanValue = false;
        } else {
            try {
                ZipFile zipFile = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    boolean z12 = false;
                    boolean z13 = false;
                    while (enumerationEntries.hasMoreElements() && (!z12 || !z13)) {
                        String name = enumerationEntries.nextElement().getName();
                        if (sg.r.R(name, "META-INF/MANIFEST.MF")) {
                            z12 = true;
                        }
                        kotlin.jvm.internal.m.c(name);
                        if (sg.r.P(name, ".class", true)) {
                            z13 = true;
                        }
                    }
                    boolean z14 = z12 || z13;
                    zipFile.close();
                    objI3 = Boolean.valueOf(z14);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(zipFile, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                objI3 = n5.i(th4);
            }
            Object obj = Boolean.FALSE;
            if (objI3 instanceof vf.h) {
                objI3 = obj;
            }
            zBooleanValue = ((Boolean) objI3).booleanValue();
        }
        if (!zBooleanValue) {
            return new ni(false, null, null, null, false, 120);
        }
        try {
            JarFile jarFile = new JarFile(file);
            try {
                StringBuilder sb2 = new StringBuilder(file.getName());
                sb2.append('\n');
                Manifest manifest = jarFile.getManifest();
                String value = null;
                String value2 = (manifest == null || (mainAttributes4 = manifest.getMainAttributes()) == null) ? null : mainAttributes4.getValue("Main-Class");
                String str2 = value2 == null ? "" : value2;
                Manifest manifest2 = jarFile.getManifest();
                String value3 = (manifest2 == null || (mainAttributes3 = manifest2.getMainAttributes()) == null) ? null : mainAttributes3.getValue("Implementation-Title");
                String str3 = value3 == null ? "" : value3;
                Manifest manifest3 = jarFile.getManifest();
                if (manifest3 != null && (mainAttributes2 = manifest3.getMainAttributes()) != null) {
                    value = mainAttributes2.getValue("Implementation-Version");
                }
                String str4 = value == null ? "" : value;
                Manifest manifest4 = jarFile.getManifest();
                if (manifest4 != null && (mainAttributes = manifest4.getMainAttributes()) != null && (setEntrySet = mainAttributes.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        kotlin.jvm.internal.m.c(entry);
                        Object key = entry.getKey();
                        Object value4 = entry.getValue();
                        sb2.append(key.toString());
                        sb2.append('=');
                        sb2.append(value4.toString());
                        sb2.append('\n');
                    }
                }
                Enumeration<JarEntry> enumerationEntries2 = jarFile.entries();
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                while (enumerationEntries2.hasMoreElements()) {
                    JarEntry jarEntryNextElement = enumerationEntries2.nextElement();
                    String name2 = jarEntryNextElement.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    Locale US = Locale.US;
                    kotlin.jvm.internal.m.e(US, "US");
                    String lowerCase = name2.toLowerCase(US);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    if (sg.k.e0(lowerCase, "paperclip", false)) {
                        enumeration = enumerationEntries2;
                    } else {
                        enumeration = enumerationEntries2;
                        if (lowerCase.equals("meta-inf/download-context") || lowerCase.equals("meta-inf/versions.list") || lowerCase.equals("meta-inf/libraries.list") || lowerCase.equals("meta-inf/patches.list")) {
                        }
                        boolean z18 = z15;
                        if (sg.k.e0(lowerCase, "io/papermc", false) || sg.k.e0(lowerCase, "com/destroystokyo/paper", false) || sg.k.e0(lowerCase, "paperclip", false) || sg.k.e0(lowerCase, "/paper/", false)) {
                            z17 = true;
                        }
                        if (!lowerCase.equals("install_profile.json") || sg.r.Y(lowerCase, "net/minecraftforge/installer/", false) || sg.r.Y(lowerCase, "net/neoforged/installer/", false)) {
                            sb2.append('\n');
                            sb2.append(jarEntryNextElement.getName());
                            z15 = true;
                        } else {
                            z15 = z18;
                        }
                        if (jarEntryNextElement.isDirectory() && l3.f(lowerCase)) {
                            InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
                            c10 = '\n';
                            try {
                                sb2.append('\n');
                                sb2.append(jarEntryNextElement.getName());
                                sb2.append('\n');
                                int i4 = lowerCase.equals("meta-inf/versions.list") || lowerCase.equals("meta-inf/libraries.list") || lowerCase.equals("meta-inf/patches.list") ? 262144 : 16384;
                                kotlin.jvm.internal.m.c(inputStream);
                                sb2.append(sg.k.T0(i4, new String(s5.r.n(inputStream), sg.a.f32172a)));
                                inputStream.close();
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    v6.a.e(inputStream, th5);
                                    throw th6;
                                }
                            }
                        } else {
                            c10 = '\n';
                        }
                        enumerationEntries2 = enumeration;
                    }
                    z16 = true;
                    boolean z19 = z15;
                    if (sg.k.e0(lowerCase, "io/papermc", false)) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (lowerCase.equals("install_profile.json")) {
                        sb2.append('\n');
                        sb2.append(jarEntryNextElement.getName());
                        z15 = true;
                    } else {
                        sb2.append('\n');
                        sb2.append(jarEntryNextElement.getName());
                        z15 = true;
                    }
                    if (jarEntryNextElement.isDirectory()) {
                        c10 = '\n';
                    } else {
                        c10 = '\n';
                    }
                    enumerationEntries2 = enumeration;
                }
                boolean z20 = z15;
                String string = sb2.toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                Locale US2 = Locale.US;
                kotlin.jvm.internal.m.e(US2, "US");
                String lowerCase2 = string.toLowerCase(US2);
                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                String name3 = file.getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                String lowerCase3 = name3.toLowerCase(US2);
                kotlin.jvm.internal.m.e(lowerCase3, "toLowerCase(...)");
                lj ljVarS = s(str2, str3, str4, lowerCase2, lowerCase3, z17);
                String string2 = sb2.toString();
                kotlin.jvm.internal.m.e(string2, "toString(...)");
                String strA = l3.a(string2, ljVarS);
                if (ljVarS != lj.PAPER) {
                    if (ljVarS == lj.PURPUR && strA != null) {
                        try {
                            yc ycVar = yc.f5358a;
                            objI2 = Integer.valueOf(yc.c(strA));
                        } catch (Throwable th7) {
                            objI2 = n5.i(th7);
                        }
                        z2 = objI2 instanceof vf.h ? false : true;
                    }
                }
                if (z20) {
                    z8 = true;
                } else {
                    Pattern patternCompile = Pattern.compile("(^|[-_.])installer([-_.]|$)");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(lowerCase3).find()) {
                        z10 = false;
                    } else {
                        z10 = false;
                        if (!sg.k.e0(lowerCase2, "install_profile.json", false) && !sg.k.e0(lowerCase2, "\nnet/minecraftforge/installer/", false) && !sg.k.e0(lowerCase2, "\nnet/neoforged/installer/", false)) {
                            z11 = false;
                        }
                        if (z11) {
                            z8 = true;
                        } else {
                            z8 = z10;
                        }
                    }
                    z11 = true;
                    if (z11) {
                        z8 = true;
                    } else {
                        z8 = z10;
                    }
                }
                boolean zM = M(str2, lowerCase2, lowerCase3, ljVarS, z16);
                if (z8) {
                    str = ljVarS.f4278a + " installer detected.";
                } else if (zM) {
                    str = ljVarS.f4278a + " bootstrap JAR detected. It downloads Mojang/server dependencies during launch. McHost requires complete runnable server files with no in-app server code downloads.";
                } else {
                    str = ljVarS.f4278a + " server JAR detected.";
                }
                objI = new ni(true, z2, strA, ljVarS, str, z8, zM);
                jarFile.close();
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    v6.a.e(jarFile, th8);
                    throw th9;
                }
            }
        } catch (Throwable th10) {
            objI = n5.i(th10);
        }
        if (vf.i.b(objI) != null) {
            objI = new ni(false, null, null, null, false, 120);
        }
        return (ni) objI;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x013f  */
    public static wi g(File file) {
        File file2;
        yi yiVar;
        String str;
        boolean z2;
        String str2;
        String str3;
        boolean z8;
        String str4;
        File file3 = new File(file, "variables.txt");
        if (!file3.isFile()) {
            file3 = null;
        }
        Iterator it = th.F("run.sh", "start.sh", "serverstart.sh", "startserver.sh", "launch.sh", "run.bat", "start.bat", "serverstart.bat", "startserver.bat").iterator();
        do {
            if (!it.hasNext()) {
                file2 = null;
                break;
            }
            file2 = new File(file, (String) it.next());
            if (!file2.isFile()) {
                file2 = null;
            }
        } while (file2 == null);
        if (file3 != null && file2 != null) {
            sg.i iVar = zi.f5452a;
            String strL = L(file3, 65536);
            String strL2 = L(file2, 131072);
            if (sg.k.s0(strL)) {
                strL = null;
            }
            vi viVarA = strL != null ? zi.a(strL) : null;
            if (sg.k.s0(strL2)) {
                strL2 = null;
            }
            if (strL2 != null) {
                String strT0 = sg.k.T0(131072, strL2);
                Locale locale = Locale.US;
                String strC = x8.b.c(locale, "US", strT0, locale, "toLowerCase(...)");
                sg.g gVarB = zi.f5453b.b(strT0);
                String strY0 = (gVarB == null || (str4 = (String) wf.m.n0(1, gVarB.a())) == null) ? null : sg.k.Y0(str4, '.');
                boolean z10 = strY0 != null || sg.k.e0(strC, "serverpackcreator", false) || sg.k.e0(strC, "github.com/griefed/serverpackcreator", false);
                Pattern patternCompile = Pattern.compile("(?i)(^|[^A-Za-z0-9_/-])variables\\.txt([^A-Za-z0-9_/-]|$)");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                boolean zFind = patternCompile.matcher(strT0).find();
                List listF = th.F("downloads and installs the modloader server", "download and install the modloader server", "install the modloader server", "serverstarterjar", "fabric installer", "forge installer", "neoforge installer", "quilt installer");
                if (!listF.isEmpty()) {
                    Iterator it2 = listF.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (sg.k.e0(strC, (String) it2.next(), false)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                boolean z11 = sg.k.e0(strC, "install_java.sh", false) || sg.k.e0(strC, "installjava", false) || sg.k.e0(strC, "jabba_install_url", false);
                if (!z10) {
                    str3 = "Start script is not recognized as a ServerPackCreator bootstrap script.";
                } else if (zFind) {
                    if (z2) {
                        str2 = null;
                    } else {
                        str3 = "ServerPackCreator start script does not look like a modloader bootstrap script.";
                    }
                    if (str2 == null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    yiVar = new yi(z8, strY0, zFind, z2, z11, str2);
                } else {
                    str3 = "ServerPackCreator start script does not reference variables.txt.";
                }
                str2 = str3;
                if (str2 == null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                yiVar = new yi(z8, strY0, zFind, z2, z11, str2);
            } else {
                yiVar = null;
            }
            if (viVarA == null) {
                str = "Missing ServerPackCreator variables.txt.";
            } else if (yiVar == null) {
                str = "Missing ServerPackCreator start.sh.";
            } else if (viVarA.f5115a) {
                str = !yiVar.f5380a ? yiVar.f5385f : null;
            } else {
                str = viVarA.f5119e;
            }
            boolean z12 = str == null;
            wi wiVar = new wi(z12, viVarA, yiVar, str);
            if (z12 || (yiVar != null && yiVar.f5380a)) {
                return wiVar;
            }
        }
        return null;
    }

    public static final void h(Set set, p4 p4Var, ArrayList arrayList, File file, int i4) {
        if (i4 > 4) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList2 = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                arrayList2.add(file2);
            }
        }
        for (File file3 : wf.m.H0(arrayList2, new b(9))) {
            String name = file3.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            Locale locale = Locale.US;
            if (!set.contains(x8.b.c(locale, "US", name, locale, "toLowerCase(...)"))) {
                p4Var.getClass();
                if (x(file3)) {
                    arrayList.add(file3);
                }
                h(set, p4Var, arrayList, file3, i4 + 1);
            }
        }
    }

    public static final boolean i(File file, int i4) {
        if (i4 <= 8) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                Locale locale = Locale.US;
                String strC = x8.b.c(locale, "US", name, locale, "toLowerCase(...)");
                if ((file2.isFile() && (strC.equals("unix_args.txt") || strC.equals("win_args.txt"))) || (file2.isDirectory() && i(file2, i4 + 1))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void j(File src, File file) throws IOException {
        kotlin.jvm.internal.m.f(src, "src");
        if (src.exists()) {
            String name = src.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            if (z(name)) {
                return;
            }
            if (src.isDirectory()) {
                if (!file.exists()) {
                    file.mkdirs();
                }
                String[] list = src.list();
                if (list != null) {
                    for (String str : list) {
                        j(new File(src, str), new File(file, str));
                    }
                    return;
                }
                return;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(src);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        s5.r.g(fileInputStream, fileOutputStream, 8192);
                        fileOutputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(fileInputStream, th4);
                        throw th5;
                    }
                }
            } catch (FileNotFoundException e10) {
                if (src.exists()) {
                    throw e10;
                }
            }
        }
    }

    public static void l(File file, InputStream inputStream) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                s5.r.g(inputStream, fileOutputStream, 8192);
                fileOutputStream.close();
                inputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(inputStream, th4);
                throw th5;
            }
        }
    }

    public static boolean n(File file, Set set) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory() && !set.contains(file2.getName())) {
                arrayList.add(file2);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            File file3 = (File) obj;
            kotlin.jvm.internal.m.c(file3);
            if (!hg.l.u(file3)) {
                return false;
            }
        }
        return true;
    }

    public static void o(Context context, List activeServers) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(activeServers, "activeServers");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return;
        }
        File file = new File(externalFilesDir, "servers");
        ArrayList arrayList = new ArrayList();
        Iterator it = activeServers.iterator();
        while (it.hasNext()) {
            xe.g gVar = (xe.g) it.next();
            wf.r.Y(th.F(gVar.f35954a, gVar.f35955b), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!sg.k.s0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setS0 = wf.m.S0(arrayList2);
        ArrayList arrayList3 = new ArrayList(wf.n.T(activeServers, 10));
        Iterator it2 = activeServers.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((xe.g) it2.next()).f35954a);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList3.get(i11);
            i11++;
            if (!sg.k.s0((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        Set setS1 = wf.m.S0(arrayList4);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList5 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory() && !setS0.contains(file2.getName()) && !f4558a.contains(file2.getName())) {
                    arrayList5.add(file2);
                }
            }
            if (!arrayList5.isEmpty()) {
                int size3 = arrayList5.size();
                while (i4 < size3) {
                    Object obj3 = arrayList5.get(i4);
                    i4++;
                    File file3 = (File) obj3;
                    kotlin.jvm.internal.m.c(file3);
                    if (!hg.l.u(file3)) {
                        break;
                    }
                }
            }
        }
        n(new File(context.getFilesDir(), "tunnels"), setS1);
        n(new File(externalFilesDir, "tunnels"), setS1);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0174 A[EDGE_INSN: B:62:0x0174->B:63:0x0175 BREAK  A[LOOP:3: B:58:0x015f->B:95:?]] */
    public static boolean p(Context context, xe.g config) {
        boolean z2;
        boolean z8;
        boolean z10;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(config, "config");
        String str = config.f35955b;
        String str2 = config.f35978z;
        String str3 = config.f35954a;
        File externalFilesDir = context.getExternalFilesDir(null);
        boolean z11 = false;
        if (externalFilesDir == null) {
            return false;
        }
        File file = new File(externalFilesDir, "servers");
        List listF = th.F(new File(file, str3), new File(file, str2 == null ? str : str3));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (hashSet.add(((File) obj).getAbsolutePath())) {
                arrayList.add(obj);
            }
        }
        List listF2 = th.F(new File(context.getFilesDir(), l.c.h("tunnels/", str3)), new File(externalFilesDir, l.c.h("tunnels/", str3)));
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listF2) {
            if (hashSet2.add(((File) obj2).getAbsolutePath())) {
                arrayList2.add(obj2);
            }
        }
        File file2 = new File(externalFilesDir, "backups");
        if (arrayList.isEmpty()) {
            z2 = true;
            break;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = true;
                break;
            }
            Object obj3 = arrayList.get(i4);
            i4++;
            File file3 = (File) obj3;
            if (file3.exists() && !hg.l.u(file3)) {
                z2 = false;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z8 = true;
            break;
        }
        int size2 = arrayList2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size2) {
                z8 = true;
                break;
            }
            Object obj4 = arrayList2.get(i10);
            i10++;
            File file4 = (File) obj4;
            if (file4.exists() && !hg.l.u(file4)) {
                z8 = false;
                break;
            }
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null) {
            z10 = true;
            break;
        }
        ArrayList arrayList3 = new ArrayList();
        for (File file5 : fileArrListFiles) {
            String name = file5.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            if (sg.r.Y(name, str3 + '_', false)) {
                arrayList3.add(file5);
            } else if (str2 == null) {
                String name2 = file5.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                if (sg.r.Y(name2, str + '_', false)) {
                    arrayList3.add(file5);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            z10 = true;
            break;
        }
        int size3 = arrayList3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                z10 = true;
                break;
            }
            Object obj5 = arrayList3.get(i11);
            i11++;
            File file6 = (File) obj5;
            kotlin.jvm.internal.m.c(file6);
            if (!hg.l.u(file6)) {
                z10 = false;
                break;
            }
        }
        File file7 = new File(context.getFilesDir(), l.c.h("server-checkpoints/", str3));
        boolean z12 = kotlin.jvm.internal.m.a(file7.getCanonicalFile().getParentFile(), new File(context.getFilesDir(), "server-checkpoints").getCanonicalFile()) && (!file7.exists() || hg.l.u(file7));
        if (z2 && z8 && z10 && z12) {
            z11 = true;
        }
        if (z11) {
            f4558a.remove(str3);
        }
        return z11;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    public static ni q(File file) {
        Object objI;
        if (!file.isFile() || file.length() <= 0) {
            return null;
        }
        try {
            ZipFile zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry("manifest.json");
                ZipEntry entry2 = zipFile.getEntry("modrinth.index.json");
                if (entry != null) {
                    InputStream inputStream = zipFile.getInputStream(entry);
                    try {
                        kotlin.jvm.internal.m.c(inputStream);
                        String strT0 = sg.k.T0(32768, new String(s5.r.n(inputStream), sg.a.f32172a));
                        inputStream.close();
                        if (sg.k.e0(strT0, "\"manifestType\"", true) && sg.k.e0(strT0, "minecraftModpack", true)) {
                            objI = V(u(strT0, MediationMetaData.KEY_NAME), u(strT0, "version"), u(strT0, "id"), "archive");
                        } else {
                            objI = null;
                        }
                        zipFile.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(inputStream, th2);
                            throw th3;
                        }
                    }
                } else {
                    if (entry2 != null) {
                        InputStream inputStream2 = zipFile.getInputStream(entry2);
                        try {
                            kotlin.jvm.internal.m.c(inputStream2);
                            String strT1 = sg.k.T0(32768, new String(s5.r.n(inputStream2), sg.a.f32172a));
                            inputStream2.close();
                            String strU = u(strT1, MediationMetaData.KEY_NAME);
                            String strU2 = u(strT1, "versionId");
                            if (strU2 == null) {
                                strU2 = u(strT1, "version");
                            }
                            objI = V(strU, strU2, u(strT1, "modLoader"), "archive");
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                v6.a.e(inputStream2, th4);
                                throw th5;
                            }
                        }
                    } else {
                        objI = null;
                    }
                    zipFile.close();
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    v6.a.e(zipFile, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            objI = n5.i(th8);
        }
        return (ni) (objI instanceof vf.h ? null : objI);
    }

    public static mi r(File file) {
        if (file.isDirectory()) {
            File file2 = new File(file, "manifest.json");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                String strK = K(file2, 32768);
                if (sg.k.e0(strK, "\"manifestType\"", true) && sg.k.e0(strK, "minecraftModpack", true)) {
                    ni niVarV = V(u(strK, MediationMetaData.KEY_NAME), u(strK, "version"), u(strK, "id"), "folder");
                    return new mi(false, null, niVarV, niVarV.g());
                }
            }
            File file3 = new File(file, "modrinth.index.json");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 != null) {
                String strK2 = K(file3, 32768);
                String strU = u(strK2, MediationMetaData.KEY_NAME);
                String strU2 = u(strK2, "versionId");
                if (strU2 == null) {
                    strU2 = u(strK2, "version");
                }
                ni niVarV2 = V(strU, strU2, u(strK2, "modLoader"), "folder");
                return new mi(false, null, niVarV2, niVarV2.g());
            }
        }
        return null;
    }

    public static lj s(String str, String str2, String str3, String str4, String str5, boolean z2) {
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", str, locale, "toLowerCase(...)");
        String lowerCase = str2.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        String lowerCase2 = str3.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
        if (sg.k.e0(strC, "mchost.minestomquickstart", false) || sg.k.e0(lowerCase, "minestom", false) || sg.k.e0(str4, "net/minestom", false) || sg.k.e0(str5, "minestom", false)) {
            return lj.MINESTOM;
        }
        if (sg.k.e0(str4, "mohist", false) || sg.k.e0(strC, "mohist", false) || sg.k.e0(str5, "mohist", false)) {
            return lj.MOHIST;
        }
        if (sg.k.e0(str4, "arclight", false) || sg.k.e0(strC, "arclight", false) || sg.k.e0(str5, "arclight", false)) {
            return lj.ARCLIGHT;
        }
        if (sg.k.e0(str4, "purpur", false) || sg.k.e0(lowerCase, "purpur", false) || sg.k.e0(lowerCase2, "purpur", false) || sg.k.e0(str5, "purpur", false)) {
            return lj.PURPUR;
        }
        if (sg.k.e0(strC, "paperclip", false) || sg.k.e0(lowerCase, "paper", false) || sg.k.e0(lowerCase2, "paper", false) || z2 || (sg.k.e0(str5, "paper", false) && sg.k.e0(str4, "paper", false))) {
            return lj.PAPER;
        }
        if (sg.k.e0(strC, "velocitypowered", false) || sg.k.e0(str4, "velocitypowered", false) || sg.k.e0(str5, "velocity", false)) {
            return lj.VELOCITY;
        }
        if (sg.k.e0(strC, "net.md_5.bungee", false) || sg.k.e0(str4, "bungeecord", false) || sg.k.e0(str5, "bungeecord", false)) {
            return lj.BUNGEECORD;
        }
        if (sg.k.e0(strC, "neoforge", false) || sg.k.e0(str5, "neoforge", false) || sg.k.e0(lowerCase, "neoforge", false) || sg.k.e0(lowerCase2, "neoforge", false)) {
            return lj.NEOFORGE;
        }
        if (sg.k.e0(strC, "minecraftforge", false) || sg.k.e0(str5, "forge", false) || sg.k.e0(lowerCase, "forge", false) || sg.k.e0(lowerCase2, "forge", false)) {
            return lj.FORGE;
        }
        if (sg.k.e0(str4, "fabric-loader", false) || sg.k.e0(strC, "fabric", false) || sg.k.e0(str5, "fabric", false)) {
            return lj.FABRIC;
        }
        if (sg.k.e0(str4, "neoforge", false) || sg.k.e0(strC, "neoforge", false) || sg.k.e0(str5, "neoforge", false)) {
            return lj.NEOFORGE;
        }
        if (sg.k.e0(str4, "net.minecraftforge", false) || sg.k.e0(str4, "minecraftforge", false) || sg.k.e0(strC, "bootstraplauncher", false) || sg.k.e0(str5, "forge", false)) {
            return lj.FORGE;
        }
        if (!sg.k.e0(str4, "snapshot", false)) {
            Pattern patternCompile = Pattern.compile("\\b\\d{2}w\\d{2}[a-z]\\b");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            String input = str4 + '\n' + str5;
            kotlin.jvm.internal.m.f(input, "input");
            if (!patternCompile.matcher(input).find()) {
                return (strC.equals("net.minecraft.server.main") || strC.equals("net.minecraft.bundler.main") || sg.k.e0(str4, "net/minecraft/server", false) || sg.k.e0(str4, "\"type\":\"release\"", false)) ? lj.VANILLA : lj.UNKNOWN_JAVA;
            }
        }
        return lj.SNAPSHOT;
    }

    public static void t(Context context, xe.g gVar) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        File fileW = w(context, gVar);
        File file = new File(fileW, "server-icon.png");
        File file2 = new File(fileW, ".mchost-default-icon-v2");
        if (!file.exists() || file.length() == 0) {
            O(context, gVar);
            return;
        }
        if (file2.exists()) {
            try {
                objI = sg.k.V0(hg.l.A(file2)).toString();
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            if (kotlin.jvm.internal.m.a(objI, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION)) {
                return;
            }
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        boolean z2 = false;
        if (bitmapDecodeFile != null) {
            try {
                if (bitmapDecodeFile.getWidth() == 64 && bitmapDecodeFile.getHeight() == 64) {
                    int height = bitmapDecodeFile.getHeight();
                    int i4 = 0;
                    int i10 = 0;
                    for (int i11 = 0; i11 < height; i11++) {
                        int width = bitmapDecodeFile.getWidth();
                        for (int i12 = 0; i12 < width; i12++) {
                            int pixel = bitmapDecodeFile.getPixel(i12, i11);
                            int iRed = Color.red(pixel);
                            int iGreen = Color.green(pixel);
                            int iBlue = Color.blue(pixel);
                            if (iGreen > 90 && iGreen > iRed + 30 && iGreen > iBlue + 30) {
                                i4++;
                            }
                            if (iRed < 18 && iGreen < 18 && iBlue < 18) {
                                i10++;
                            }
                        }
                    }
                    if (i4 > 350 && i10 > 1800) {
                        z2 = true;
                    }
                }
                bitmapDecodeFile.recycle();
            } catch (Throwable th3) {
                bitmapDecodeFile.recycle();
                throw th3;
            }
        }
        if (z2) {
            O(context, gVar);
        }
    }

    public static String u(String str, String str2) {
        StringBuilder sb2 = new StringBuilder("\"");
        String strQuote = Pattern.quote(str2);
        kotlin.jvm.internal.m.e(strQuote, "quote(...)");
        sb2.append(strQuote);
        sb2.append("\"\\s*:\\s*\"([^\"]+)\"");
        String pattern = sb2.toString();
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, str);
        if (gVarB != null) {
            return (String) wf.m.n0(1, gVarB.a());
        }
        return null;
    }

    public static final j4 v(p4 p4Var, File file, String str, int i4) {
        File file2;
        j4 j4Var;
        Object objI;
        g gVar;
        int i10;
        int i11;
        int i12;
        int i13;
        byte[] bArr;
        if (i4 > 2) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        int i14 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        int length = fileArrListFiles.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                file2 = null;
                break;
            }
            file2 = fileArrListFiles[i15];
            if (file2.isFile()) {
                Set set = t.f4874a;
                String name = file2.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (t.a(name)) {
                    break;
                }
            }
            i15++;
        }
        if (file2 != null) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                String name2 = file3.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                Locale locale = Locale.US;
                arrayList.add(x8.b.c(locale, "US", name2, locale, "toLowerCase(...)"));
            }
            j4Var = null;
            j4Var = null;
            j4Var = null;
            Set setS0 = wf.m.S0(arrayList);
            if (setS0.contains("server.properties")) {
                Set setW = wf.l.W(new String[]{"worlds", "behavior_packs", "resource_packs", "allowlist.json", "permissions.json", "valid_known_packs.json"});
                if (!(setW instanceof Collection) || !setW.isEmpty()) {
                    Iterator it = setW.iterator();
                    while (it.hasNext()) {
                        if (setS0.contains((String) it.next())) {
                            String name3 = sg.k.s0(str) ? file2.getName() : str + '/' + file2.getName();
                            kotlin.jvm.internal.m.c(name3);
                            String name4 = file2.getName();
                            kotlin.jvm.internal.m.e(name4, "getName(...)");
                            Locale locale2 = Locale.US;
                            String strC = x8.b.c(locale2, "US", name4, locale2, "toLowerCase(...)");
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                try {
                                    byte[] bArr2 = new byte[512];
                                    int i16 = fileInputStream.read(bArr2);
                                    if (i16 <= 0) {
                                        bArr = new byte[0];
                                    } else {
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr2, i16);
                                        kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                                        bArr = bArrCopyOf;
                                    }
                                    fileInputStream.close();
                                    objI = bArr;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(fileInputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                objI = n5.i(th4);
                            }
                            byte[] bArr3 = new byte[0];
                            boolean z2 = objI instanceof vf.h;
                            Object obj = objI;
                            if (z2) {
                                obj = bArr3;
                            }
                            byte[] bArr4 = (byte[]) obj;
                            if (sg.r.P(strC, ".exe", false)) {
                                gVar = (bArr4.length < 2 || bArr4[0] != 77 || bArr4[1] != 90 || bArr4.length < 64 || (i12 = (((bArr4[60] & 255) | ((bArr4[61] & 255) << 8)) | ((bArr4[62] & 255) << 16)) | ((bArr4[63] & 255) << 24)) < 0 || (i13 = i12 + 5) >= bArr4.length || bArr4[i12] != 80 || bArr4[i12 + 1] != 69) ? g.WINDOWS_OTHER : (((bArr4[i13] & 255) << 8) | (bArr4[i12 + 4] & 255)) == 34404 ? g.WINDOWS_X86_64 : g.WINDOWS_OTHER;
                            } else if (bArr4.length >= 20 && bArr4[0] == 127 && bArr4[1] == 69 && bArr4[2] == 76 && bArr4[3] == 70) {
                                Byte bValueOf = 5 < bArr4.length ? Byte.valueOf(bArr4[5]) : null;
                                if (bValueOf == null || bValueOf.byteValue() != 1) {
                                    i10 = (bArr4[18] & 255) << 8;
                                    i11 = bArr4[19] & 255;
                                } else {
                                    i10 = bArr4[18] & 255;
                                    i11 = (bArr4[19] & 255) << 8;
                                }
                                int i17 = i11 | i10;
                                gVar = i17 != 62 ? i17 != 183 ? g.LINUX_OTHER : g.LINUX_ARM64 : g.LINUX_X86_64;
                            } else {
                                gVar = g.UNKNOWN;
                            }
                            return new j4(name3, gVar);
                        }
                    }
                }
            }
        } else {
            j4Var = null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (File file4 : fileArrListFiles) {
            if (file4.isDirectory()) {
                arrayList2.add(file4);
            }
        }
        int size = arrayList2.size();
        while (i14 < size) {
            Object obj2 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj2;
            String name5 = file5.getName();
            Set setW2 = wf.l.W(new String[]{".git", "logs", "crash-reports", "world", "worlds"});
            kotlin.jvm.internal.m.c(name5);
            Locale locale3 = Locale.US;
            if (!setW2.contains(x8.b.c(locale3, "US", name5, locale3, "toLowerCase(...)"))) {
                if (!sg.k.s0(str)) {
                    name5 = str + '/' + name5;
                }
                kotlin.jvm.internal.m.c(name5);
                j4 j4VarV = v(p4Var, file5, name5, i4 + 1);
                if (j4VarV != null) {
                    return j4VarV;
                }
            }
        }
        return j4Var;
    }

    public static File w(Context context, xe.g config) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(config, "config");
        String str = config.E;
        File file = new File(context.getExternalFilesDir(null), "servers");
        file.mkdirs();
        File file2 = new File(file, config.f35954a);
        File file3 = new File(file, config.f35955b);
        if (config.f35978z == null && str == null && !file2.exists() && file3.exists() && file3.isDirectory() && !file3.renameTo(file2)) {
            j(file3, file2);
        }
        if (!file2.exists() && (str == null || kotlin.jvm.internal.m.a(config.F, "READY"))) {
            file2.mkdirs();
        }
        return file2;
    }

    public static boolean x(File file) {
        Set setW = wf.l.W(new String[]{"run.sh", "start.sh", "serverstart.sh", "startserver.sh", "launch.sh", "run.bat", "start.bat", "serverstart.bat", "startserver.bat"});
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            Locale locale = Locale.US;
            String strC = x8.b.c(locale, "US", name, locale, "toLowerCase(...)");
            if (file2.isFile() && (setW.contains(strC) || strC.equals("unix_args.txt") || strC.equals("win_args.txt") || sg.r.P(strC, ".jar", false))) {
                return true;
            }
            if (file2.isDirectory() && strC.equals("libraries") && i(file2, 0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean y(File file, int i4) {
        if (i4 <= 6) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                if ((file2.isFile() && sg.r.R(file2.getName(), "unix_args.txt")) ? true : (!file2.isDirectory() || wf.l.W(new String[]{".git", "logs", "crash-reports", "world"}).contains(file2.getName())) ? false : y(file2, i4 + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean z(String str) {
        return str.equals(".mchost_allow_paper_auto_setup") || sg.r.P(str, ".paper-auto-setup", false);
    }

    public final o4 Q(File file) {
        Object objI;
        mi miVarR;
        Set setW = wf.l.W(new String[]{"__macosx", ".git", "libraries", "mods", "plugins", "overrides", "config", "defaultconfigs", "kubejs", "scripts", "logs", "crash-reports", "world"});
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                String name = file2.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                Locale locale = Locale.US;
                if (!setW.contains(x8.b.c(locale, "US", name, locale, "toLowerCase(...)"))) {
                    arrayList.add(file2);
                }
            }
        }
        List listH0 = wf.m.H0(arrayList, new b(11));
        boolean zX = x(file);
        if (!zX && (miVarR = r(file)) != null) {
            return new o4(file, miVarR);
        }
        ArrayList arrayList2 = new ArrayList();
        h(wf.l.W(new String[]{"__macosx", ".git", "libraries", "mods", "overrides", "config", "logs", "crash-reports", "world"}), this, arrayList2, file, 1);
        ArrayList arrayListA0 = zX ? wf.m.A0(listH0, wf.m.A0(arrayList2, th.E(file))) : wf.m.B0(wf.m.A0(listH0, arrayList2), file);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayListA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListA0.get(i4);
            int i10 = i4 + 1;
            File file3 = (File) obj;
            kotlin.jvm.internal.m.c(file3);
            try {
                objI = file3.getCanonicalPath();
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            String absolutePath = file3.getAbsolutePath();
            if (objI instanceof vf.h) {
                objI = absolutePath;
            }
            kotlin.jvm.internal.m.e(objI, "getOrDefault(...)");
            if (hashSet.add((String) objI)) {
                arrayList3.add(obj);
            }
            i4 = i10;
        }
        int size2 = arrayList3.size();
        mi miVar = null;
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList3.get(i11);
            i11++;
            File file4 = (File) obj2;
            kotlin.jvm.internal.m.c(file4);
            mi miVarC = c(file4);
            if (miVarC.f4351a) {
                return new o4(file4, miVarC);
            }
            if (miVar == null && miVarC.f4353c != null) {
                miVar = miVarC;
            }
        }
        if (miVar == null) {
            miVar = new mi(false, null, null, "No runnable server files were found in this archive.");
        }
        return new o4(file, miVar);
    }

    public final yj R(Context context, File file, String str) throws NoSuchAlgorithmException, IOException {
        String str2;
        yj yjVarU;
        String strD = l3.d(str);
        xj xjVarG = l3.g(strD);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i4);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
            String strT0 = sg.k.T0(12, wf.l.N(bArrDigest, "", new r(24), 30));
            int iOrdinal = xjVarG.ordinal();
            if (iOrdinal == 0) {
                ni niVarD = d(file);
                if (!niVarD.i() && !niVarD.b()) {
                    throw new IllegalStateException(niVarD.g());
                }
                str2 = l3.c(str) + '-' + strT0 + ".jar";
            } else {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                mi miVarB = b(file);
                if (!miVarB.f4351a || miVarB.f4352b == null || miVarB.f4353c == null) {
                    throw new IllegalStateException(miVarB.f4354d);
                }
                str2 = l3.c(str) + '-' + strT0 + '.' + strD;
            }
            File file2 = new File(context.getFilesDir(), "paper_jars");
            file2.mkdirs();
            File file3 = new File(file2, str2);
            if (!file3.exists() || file3.length() != file.length()) {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    l(file3, fileInputStream2);
                    fileInputStream2.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileInputStream2, th2);
                        throw th3;
                    }
                }
            }
            new File(file3.getParentFile(), file3.getName() + ".paper-auto-setup").delete();
            file3.setLastModified(System.currentTimeMillis());
            int iOrdinal2 = xjVarG.ordinal();
            if (iOrdinal2 == 0) {
                yjVarU = U(file3);
            } else {
                if (iOrdinal2 != 1) {
                    throw new bb.m(false);
                }
                yjVarU = T(file3);
            }
            if (yjVarU != null) {
                return yjVarU;
            }
            throw new IllegalStateException("Saved server files are no longer valid. Upload them again.");
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(fileInputStream, th4);
                throw th5;
            }
        }
    }

    public final yj S(Context context, Uri uri) {
        Uri uri2;
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(uri, "uri");
        try {
            uri2 = uri;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        objI = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name")) : null;
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(cursorQuery, th2);
                            throw th3;
                        }
                    }
                } else {
                    objI = null;
                }
            } catch (Throwable th4) {
                th = th4;
                objI = n5.i(th);
            }
        } catch (Throwable th5) {
            th = th5;
            uri2 = uri;
        }
        String lastPathSegment = (String) (objI instanceof vf.h ? null : objI);
        if (lastPathSegment == null && (lastPathSegment = uri2.getLastPathSegment()) == null) {
            lastPathSegment = "server.jar";
        }
        String strD = l3.d(lastPathSegment);
        l3.g(strD);
        File file = new File(context.getCacheDir(), "mchost-server-content-" + System.nanoTime() + '.' + strD);
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri2);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException("Cannot open selected file.");
            }
            try {
                l(file, inputStreamOpenInputStream);
                inputStreamOpenInputStream.close();
                yj yjVarR = R(context, file, lastPathSegment);
                file.delete();
                return yjVarR;
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    v6.a.e(inputStreamOpenInputStream, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            file.delete();
            throw th8;
        }
    }

    public final mi X(File file, kg.c cVar) {
        mi miVar;
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            String property = System.getProperty("java.io.tmpdir");
            if (property == null) {
                property = ".";
            }
            parentFile = new File(property);
        }
        File file2 = new File(parentFile, "mchost-extracted-server-" + System.nanoTime());
        hg.l.u(file2);
        file2.mkdirs();
        try {
            W(file, file2);
            m(file2);
            return (mi) cVar.invoke(file2);
        } catch (Exception e10) {
            ni niVarQ = q(file);
            if (niVarQ != null) {
                miVar = new mi(false, null, niVarQ, niVarQ.g());
            } else {
                String message = e10.getMessage();
                if (message == null) {
                    message = "Selected server archive could not be read.";
                }
                miVar = new mi(false, null, null, message);
            }
            return miVar;
        } finally {
            hg.l.u(file2);
        }
    }

    public final mi b(File file) {
        return (!file.isFile() || file.length() <= 0) ? new mi(false, null, null, "Selected server archive is empty.") : X(file, new af.i(this, 7));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:153:0x0303  */
    /* JADX WARN: Code duplicated, block: B:196:0x03af  */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Type inference failed for: r8v10, types: [cf.ni, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final mi c(File file) {
        mi miVarR;
        boolean z2;
        File file2;
        boolean zFind;
        boolean z8;
        boolean z10;
        ?? r10;
        mi miVar;
        String str;
        lj ljVar;
        boolean z11;
        String strN;
        vf.g gVar;
        File file3;
        Object objI;
        String str2;
        j4 j4VarV = file.isDirectory() ? v(this, file, "", 0) : null;
        if (j4VarV != null) {
            String str3 = j4VarV.f4028a;
            if (sg.k.s0(str3)) {
                str3 = null;
            }
            String strF = str3 != null ? a4.a.f('.', " Found ", str3) : null;
            String str4 = strF != null ? strF : "";
            StringBuilder sb2 = new StringBuilder();
            Set set = t.f4874a;
            sb2.append(t.b(j4VarV.f4029b));
            sb2.append(str4);
            String string = sb2.toString();
            return new mi(false, null, new ni(false, null, lj.BEDROCK, string, false, 96), string);
        }
        mi miVarG = G(file);
        if (miVarG != null) {
            return miVarG;
        }
        if ((!file.isDirectory() || !y(file, 0)) && (miVarR = r(file)) != null) {
            return miVarR;
        }
        List list = ui.f5034a;
        androidx.room.h hVar = new androidx.room.h(1, this, p4.class, "analyzeServerJar", "analyzeServerJar(Ljava/io/File;)Lcom/mcdroid/repository/ServerJarAnalysis;", 0, 2);
        List list2 = ui.f5034a;
        if (!file.isDirectory()) {
            return new mi(false, null, null, "Selected item is not a folder.");
        }
        ri riVarH = ui.h(file, null);
        if (riVarH != null) {
            String str5 = riVarH.f4790e;
            lj ljVar2 = riVarH.f4788c;
            if (str5 != null) {
                return new mi(false, null, new ni(false, riVarH.f4789d, ljVar2, str5, false, 96), str5);
            }
            String str6 = riVarH.f4786a;
            if (str6 == null) {
                return new mi(false, null, null, "No Forge/NeoForge launch argument file was found in this folder.");
            }
            String strConcat = "@".concat(str6);
            ni niVar = new ni(true, riVarH.f4789d, riVarH.f4788c, l.c.n(new StringBuilder(), ljVar2.f4278a, " launch folder detected."), false, 96);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ljVar2.f4278a);
            sb3.append(' ');
            String str7 = riVarH.f4789d;
            sb3.append(str7 != null ? str7 : "");
            sb3.append(" launch folder detected via ");
            sb3.append(str6);
            sb3.append('.');
            return new mi(true, strConcat, niVar, sg.k.V0(sb3.toString()).toString());
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        int length = fileArrListFiles.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                z2 = false;
                break;
            }
            File file4 = fileArrListFiles[i4];
            if (file4.isFile() && sg.r.R(file4.getName(), "variables.txt")) {
                z2 = true;
                break;
            }
            i4++;
        }
        Iterator it = list2.iterator();
        do {
            if (!it.hasNext()) {
                file2 = null;
                break;
            }
            String str8 = (String) it.next();
            int length2 = fileArrListFiles.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length2) {
                    file2 = null;
                    break;
                }
                file2 = fileArrListFiles[i10];
                if (file2.isFile() && sg.r.R(file2.getName(), str8)) {
                    break;
                }
                i10++;
            }
        } while (file2 == null);
        if (file2 != null && z2) {
            String strK = ui.k(file2, 8192);
            Locale locale = Locale.US;
            String strC = x8.b.c(locale, "US", strK, locale, "toLowerCase(...)");
            if (sg.k.e0(strC, "serverpackcreator", false) || sg.k.e0(strC, "serverstarter", false)) {
                zFind = true;
            } else {
                Pattern patternCompile = Pattern.compile("(?i)(?:\\$\\{?|%)\\s*(minecraft_version|modloader|modloader_version)\\s*(?:\\}|%)?");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                zFind = patternCompile.matcher(strK).find();
            }
            if (zFind) {
                int length3 = fileArrListFiles.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length3) {
                        z8 = false;
                        break;
                    }
                    File file5 = fileArrListFiles[i11];
                    String name = file5.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    Locale locale2 = Locale.US;
                    String strC2 = x8.b.c(locale2, "US", name, locale2, "toLowerCase(...)");
                    if (file5.isFile() && sg.r.P(strC2, ".jar", false) && sg.k.e0(strC2, "fabric", false) && sg.k.e0(strC2, "server", false)) {
                        z8 = true;
                        break;
                    }
                    i11++;
                }
                if (z8) {
                    r10 = 0;
                    miVar = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ui.g(arrayList, file, "", 0);
                    List listH0 = wf.m.H0(arrayList, new b(26));
                    if (!listH0.isEmpty()) {
                        Iterator it2 = listH0.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z10 = false;
                                break;
                            }
                            if (sg.r.R(((si) it2.next()).f4865b.getName(), "unix_args.txt")) {
                                z10 = true;
                                break;
                            }
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                    if (z10) {
                        r10 = 0;
                        miVar = null;
                    } else {
                        ni niVar2 = new ni(false, null, lj.UNKNOWN_JAVA, "Server-pack setup script detected (" + file2.getName() + " + variables.txt). McHost cannot start this pack until the setup script has generated runnable server files. Run the server pack setup on a PC first, then upload the generated server folder.", false, 96);
                        r10 = 0;
                        miVar = new mi(false, null, niVar2, niVar2.g());
                    }
                }
            } else {
                r10 = 0;
                miVar = null;
            }
        } else {
            r10 = 0;
            miVar = null;
        }
        if (miVar != null) {
            return miVar;
        }
        ArrayList arrayList2 = new ArrayList();
        ui.e(arrayList2, file, "", 0);
        if (arrayList2.isEmpty()) {
            return new mi(false, r10, r10, "No server JAR or Forge/NeoForge launch argument file was found in this folder.");
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            int length4 = fileArrListFiles2.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length4) {
                    file3 = null;
                    break;
                }
                File file6 = fileArrListFiles2[i12];
                if (file6.isFile()) {
                    String name2 = file6.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    Locale locale3 = Locale.US;
                    if (list2.contains(x8.b.c(locale3, "US", name2, locale3, "toLowerCase(...)"))) {
                        file3 = file6;
                        break;
                    }
                }
                i12++;
            }
            if (file3 != null) {
                List list3 = ui.f5034a;
                try {
                    Pattern patternCompile2 = Pattern.compile("(?i)(?:java|jar).*?-jar\\s+[\"']?([^\"'\\s]+\\.jar)");
                    kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                    String strK2 = ui.k(file3, 8192);
                    Matcher matcher = patternCompile2.matcher(strK2);
                    kotlin.jvm.internal.m.e(matcher, "matcher(...)");
                    sg.g gVarB = a5.b(matcher, 0, strK2);
                    if (gVarB == null || (str2 = (String) wf.m.n0(1, gVarB.a())) == null) {
                        objI = null;
                    } else {
                        String strM0 = sg.k.M0('/', str2, str2);
                        objI = sg.k.M0('\\', strM0, strM0);
                    }
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i13 = 0;
        ni niVar3 = null;
        ni niVar4 = null;
        while (i13 < size) {
            Object obj = arrayList2.get(i13);
            i13++;
            si siVar = (si) obj;
            File file7 = siVar.f4865b;
            String str9 = siVar.f4864a;
            ni niVar5 = (ni) hVar.invoke(file7);
            if (niVar5.f4458f && niVar3 == null) {
                niVar3 = niVar5;
            }
            ni niVarA = a(file, str9, siVar.f4865b, niVar5);
            if (niVarA != null && niVarA.i()) {
                gVar = new vf.g(str9, niVarA);
            } else if (niVar5.i()) {
                gVar = new vf.g(str9, niVar5);
            } else {
                if (niVar5.f4459g && niVar4 == null) {
                    niVar4 = niVar5;
                }
                gVar = null;
            }
            if (gVar != null) {
                arrayList3.add(gVar);
            }
        }
        vf.g gVar2 = (vf.g) wf.m.x0(arrayList3, new s3(new g5(str, 2), 11));
        if (gVar2 != null) {
            String str10 = (String) gVar2.f34445a;
            ni niVar6 = (ni) gVar2.f34446b;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(niVar6.f4456d.f4278a);
            sb4.append(' ');
            String str11 = niVar6.f4455c;
            sb4.append(str11 != null ? str11 : "");
            sb4.append(" detected in ");
            sb4.append(str10);
            sb4.append('.');
            return new mi(true, str10, niVar6, sg.k.V0(sb4.toString()).toString());
        }
        if (niVar3 == null || (ljVar = niVar3.f4456d) == null) {
            ljVar = lj.UNKNOWN_JAVA;
        }
        if (niVar3 != null) {
            z11 = true;
            if (niVar3.f4458f) {
                strN = l.c.n(new StringBuilder(), ljVar.f4278a, " installer JAR detected. Run the installer with --installServer first, then choose the generated server folder.");
            }
            if (niVar3 == null) {
                niVar3 = niVar4;
            }
            return new mi(false, null, niVar3, strN);
        }
        z11 = true;
        strN = (niVar4 == null || niVar4.f4459g != z11) ? "No valid server JAR or Forge/NeoForge launch argument file was found in this folder." : l.c.n(new StringBuilder(), niVar4.f4456d.f4278a, " bootstrap JAR detected, but the folder is missing the verified cache/libraries needed for offline launch. Upload the complete prepared server folder after it has run successfully on a PC.");
        if (niVar3 == null) {
            niVar3 = niVar4;
        }
        return new mi(false, null, niVar3, strN);
    }

    public final ni e(File serverDir, String str) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        if (str != null && sg.r.Y(str, "@", false)) {
            return f(serverDir, str);
        }
        String str2 = serverDir.getAbsolutePath() + '|' + str;
        List listF = th.F(Long.valueOf(System.currentTimeMillis() / DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS), j3.p(new File(serverDir, str == null ? "server.jar" : str)), j3.p(new File(serverDir, "versions")), j3.p(new File(serverDir, "libraries")));
        ConcurrentHashMap concurrentHashMap = f4559b;
        vf.g gVar = (vf.g) concurrentHashMap.get(str2);
        if (gVar != null) {
            if (!kotlin.jvm.internal.m.a(gVar.f34445a, listF)) {
                gVar = null;
            }
            if (gVar != null) {
                return (ni) gVar.f34446b;
            }
        }
        ni niVarF = f(serverDir, str);
        concurrentHashMap.put(str2, new vf.g(listF, niVarF));
        return niVarF;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final ni f(File serverDir, String str) {
        Object objI;
        ni niVarP;
        String str2;
        vi viVar;
        Object objI2;
        List list = ui.f5034a;
        androidx.room.h hVar = new androidx.room.h(1, this, p4.class, "analyzeServerJar", "analyzeServerJar(Ljava/io/File;)Lcom/mcdroid/repository/ServerJarAnalysis;", 0, 3);
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        if (str == null) {
            str = "server.jar";
        } else {
            if (sg.k.s0(str)) {
                str = null;
            }
            if (str == null) {
                str = "server.jar";
            }
        }
        int i4 = 0;
        if (sg.r.Y(str, "@", false)) {
            try {
                ki kiVarL = ui.l(serverDir, str);
                File file = kiVarL.f4171a;
                String strO = ui.o(serverDir, file);
                String strK = ui.k(file, 16384);
                ArrayList arrayList = kiVarL.f4172b;
                ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    arrayList2.add(ui.o(serverDir, (File) obj));
                }
                objI = ui.c(strO, strK, arrayList2);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            Throwable thB = vf.i.b(objI);
            if (thB != null) {
                String message = thB.getMessage();
                if (message == null) {
                    message = "Launch argument file could not be read.";
                }
                objI = ui.p(message);
            }
            niVarP = (ni) objI;
        } else {
            String strJ = ui.j(str);
            if (strJ == null) {
                niVarP = ui.p("Invalid server JAR path.");
            } else {
                try {
                    objI2 = ui.n(serverDir, strJ);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                Throwable thB2 = vf.i.b(objI2);
                if (thB2 == null) {
                    File file2 = (File) objI2;
                    if (file2.isFile()) {
                        ni niVar = (ni) hVar.invoke(file2);
                        niVarP = a(serverDir, strJ, file2, niVar);
                        if (niVarP == null) {
                            niVarP = niVar;
                        }
                    } else {
                        niVarP = ui.p(strJ.concat(" was not found."));
                    }
                } else {
                    String message2 = thB2.getMessage();
                    niVarP = ui.p(message2 != null ? message2 : "Invalid server JAR path.");
                }
            }
        }
        if (niVarP.i() && niVarP.f4456d == lj.FABRIC && niVarP.f4455c == null) {
            wi wiVarG = g(serverDir);
            aj ajVar = (wiVarG == null || (viVar = wiVarG.f5218b) == null) ? null : viVar.f5116b;
            if ((ajVar != null ? ajVar.f3251b : null) == xi.f5302a && (str2 = ajVar.f3250a) != null) {
                return ni.a(niVarP, str2, l.c.n(new StringBuilder("Fabric "), ajVar.f3250a, " detected from server pack variables."), 107);
            }
        }
        return niVarP;
    }

    public final wj k(Context context, String storedFileName, File file, File file2) throws IOException {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(storedFileName, "storedFileName");
        File fileN = N(context, storedFileName);
        if (fileN.isFile()) {
            String strV = hg.l.v(fileN);
            if (strV.equalsIgnoreCase("jar") || strV.equalsIgnoreCase("zip") || strV.equalsIgnoreCase("mrpack")) {
                int iOrdinal = l3.g(hg.l.v(fileN)).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new bb.m(false);
                    }
                    File fileN2 = N(context, storedFileName);
                    if (!fileN2.isFile() || l3.g(hg.l.v(fileN2)) != xj.f5309b) {
                        throw new IllegalStateException("Saved server archive is no longer valid. Upload it again.");
                    }
                    mi miVar = (!fileN2.isFile() || fileN2.length() <= 0) ? new mi(false, null, null, "Selected server archive is empty.") : X(fileN2, new af.t2(10, this, file));
                    String str = miVar.f4352b;
                    ni niVar = miVar.f4353c;
                    if (!miVar.f4351a || str == null || niVar == null) {
                        throw new IllegalStateException(miVar.f4354d);
                    }
                    return new wj(niVar, str);
                }
                File fileN3 = N(context, storedFileName);
                if (!fileN3.isFile() || l3.g(hg.l.v(fileN3)) != xj.f5308a) {
                    throw new IllegalStateException("Saved server JAR is no longer valid. Upload it again.");
                }
                ni niVarD = d(fileN3);
                if (!niVarD.i() && !niVarD.b()) {
                    throw new IllegalStateException("Saved server JAR is no longer valid. Upload it again.");
                }
                FileInputStream fileInputStream = new FileInputStream(fileN3);
                try {
                    l(file2, fileInputStream);
                    fileInputStream.close();
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        new File(parentFile, ".mchost_allow_paper_auto_setup").delete();
                    }
                    String name = file2.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    return new wj(niVarD, name);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileInputStream, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalStateException("Saved server files are no longer valid. Upload them again.");
    }

    public final void m(File file) {
        if (file.exists()) {
            if (!file.isFile()) {
                rg.g gVar = new rg.g(rg.l.C(hg.l.F(file), new r(this)));
                while (gVar.hasNext()) {
                    ((File) gVar.next()).delete();
                }
            } else {
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (z(name)) {
                    file.delete();
                }
            }
        }
    }
}
