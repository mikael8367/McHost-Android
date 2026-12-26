package cf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f5242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f5243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f5244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f5245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f5246e;

    public static w5 a(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.4.2")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(260744L, "07d78e356314de4e522dc686e2df58c7778a08a60c4c5cb46e2a8aceadb71cd3eba7e7d9c5e01122a38c1f0bc8f47827511af4729b322e66cfc6670f26a60510"));
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            if (mapK0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
                arrayList2.add(obj2);
            }
        }
        int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size4 = arrayList2.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj3 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj3;
            a4.a.p(file5, file5, "SHA-512", linkedHashMap, obj3);
        }
        if (mapK0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapK0.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            String str2 = (String) entry.getValue();
            if (linkedHashMap.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    File file6 = (File) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    if (file6.length() == jLongValue && kotlin.jvm.internal.m.a(str3, str2)) {
                        i10++;
                    }
                }
            }
            if (i10 != 1) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        File file7 = new File(file2, "McHostMineMenuClientKeys.jar");
        if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
            return null;
        }
        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 >= 16 ? iJ1 : 16);
        int size5 = arrayList.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj4 = arrayList.get(i15);
            i15++;
            File file8 = (File) obj4;
            a4.a.p(file8, file8, "SHA-256", linkedHashMap2, obj4);
        }
        InputStream resourceAsStream = x5.class.getResourceAsStream("/mchost-compat/minemenu-client-keys-1123.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[65537];
            int i16 = 0;
            while (i16 < 65537 && (i11 = resourceAsStream.read(bArr, i16, 65537 - i16)) >= 0) {
                if (!(i11 > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                i16 += i11;
            }
            if (!(1 <= i16 && i16 < 65537)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new c5(9), 30), "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d")) {
                    throw new IllegalStateException("Check failed.");
                }
                if (linkedHashMap2.isEmpty()) {
                    z8 = true;
                    break;
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    File file9 = (File) entry3.getKey();
                    if (!a4.a.x(file9, file9, "SHA-256", (String) entry3.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (!z8) {
                    throw new IllegalStateException("Check failed.");
                }
                File[] fileArrListFiles2 = file2.listFiles();
                kotlin.jvm.internal.m.c(fileArrListFiles2);
                int i17 = 0;
                for (File file10 : fileArrListFiles2) {
                    if (a4.a.w(file10, file10, "jar")) {
                        i17++;
                    }
                }
                if (i17 == arrayList.size() + 1) {
                    return new w5(arrayList.size());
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
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(resourceAsStream, th4);
                throw th5;
            }
        }
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a6 c(String str) {
        a6 a6Var;
        Object objI;
        BigDecimal bigDecimal;
        int i4;
        String strOptString;
        JSONObject jSONObject;
        int length;
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            if (bytes.length <= 65536) {
                JSONObject jSONObjectA = y3.a(str);
                String strOptString2 = jSONObjectA.optString("id");
                Object obj = jSONObjectA.has("schemaVersion") ? jSONObjectA.get("schemaVersion") : 0;
                if (obj instanceof Number) {
                    String string = ((Number) obj).toString();
                    kotlin.jvm.internal.m.f(string, "<this>");
                    try {
                        bigDecimal = sg.q.L(string) ? new BigDecimal(string) : null;
                    } catch (NumberFormatException unused) {
                    }
                    if (bigDecimal != null) {
                        int i10 = 1;
                        if (bigDecimal.compareTo(BigDecimal.ZERO) == 0) {
                            i4 = 0;
                        } else if (bigDecimal.compareTo(BigDecimal.ONE) == 0) {
                            i4 = 1;
                        }
                        kotlin.jvm.internal.m.c(strOptString2);
                        Pattern patternCompile = Pattern.compile("[a-z][a-z0-9_-]{1,63}");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        if (patternCompile.matcher(strOptString2).matches()) {
                            String strOptString3 = jSONObjectA.optString("version");
                            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                            if (!sg.k.s0(strOptString3)) {
                                try {
                                    if (i4 == 0) {
                                        String strOptString4 = jSONObjectA.has("side") ? jSONObjectA.optString("side") : "universal";
                                        if (strOptString4 != null) {
                                            int iHashCode = strOptString4.hashCode();
                                            a6Var = null;
                                            if (iHashCode == -1357712437) {
                                                if (!strOptString4.equals("client")) {
                                                    return null;
                                                }
                                                strOptString = "client";
                                            } else if (iHashCode == -905826493) {
                                                if (!strOptString4.equals("server")) {
                                                    return null;
                                                }
                                                strOptString = "server";
                                            } else if (iHashCode != -409534901 || !strOptString4.equals("universal")) {
                                                return null;
                                            }
                                        }
                                    } else {
                                        a6Var = null;
                                        strOptString = jSONObjectA.has("environment") ? jSONObjectA.optString("environment") : "*";
                                    }
                                    if (!wf.l.W(new String[]{"*", "server", "client"}).contains(strOptString)) {
                                        return a6Var;
                                    }
                                    String str2 = i4 == 0 ? "requires" : "depends";
                                    if (jSONObjectA.has(str2)) {
                                        jSONObject = jSONObjectA.optJSONObject(str2);
                                        if (jSONObject == null) {
                                            return a6Var;
                                        }
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (jSONObject.length() > 64) {
                                        return a6Var;
                                    }
                                    Iterator<String> itKeys = jSONObject.keys();
                                    kotlin.jvm.internal.m.e(itKeys, "keys(...)");
                                    Set setL = rg.l.L(rg.l.B(itKeys));
                                    Set<String> set = setL;
                                    if (!(set instanceof Collection) || !set.isEmpty()) {
                                        for (String str3 : set) {
                                            kotlin.jvm.internal.m.c(str3);
                                            Pattern patternCompile2 = Pattern.compile("[a-z][a-z0-9_-]{1,63}");
                                            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                            if (!patternCompile2.matcher(str3).matches()) {
                                                return a6Var;
                                            }
                                        }
                                    }
                                    Iterator it = setL.iterator();
                                    while (it.hasNext()) {
                                        Object obj2 = jSONObject.get((String) it.next());
                                        if (obj2 instanceof String) {
                                            if (!sg.k.s0((CharSequence) obj2) && ((String) obj2).length() <= 1024) {
                                            }
                                            return a6Var;
                                        }
                                        if (!(obj2 instanceof JSONArray) || i10 > (length = ((JSONArray) obj2).length())) {
                                            return a6Var;
                                        }
                                        int i11 = i10;
                                        if (length >= 33) {
                                            return a6Var;
                                        }
                                        pg.g gVarL = l3.L(0, ((JSONArray) obj2).length());
                                        if (!(gVarL instanceof Collection) || !((Collection) gVarL).isEmpty()) {
                                            pg.f fVarA = gVarL.iterator();
                                            while (fVarA.f29952c) {
                                                int iNextInt = fVarA.nextInt();
                                                if (!(((JSONArray) obj2).opt(iNextInt) instanceof String)) {
                                                    return a6Var;
                                                }
                                                String strOptString5 = ((JSONArray) obj2).optString(iNextInt);
                                                kotlin.jvm.internal.m.e(strOptString5, "optString(...)");
                                                if (!sg.k.s0(strOptString5) && ((JSONArray) obj2).optString(iNextInt).length() <= 1024) {
                                                }
                                                return a6Var;
                                            }
                                        }
                                        i10 = i11;
                                    }
                                    int i12 = i10;
                                    LinkedHashSet linkedHashSet = new LinkedHashSet(wf.a0.j0(i12));
                                    wf.l.R(new String[]{strOptString2}, linkedHashSet);
                                    if (i4 == i12 && jSONObjectA.has("provides")) {
                                        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("provides");
                                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 64) {
                                            int length2 = jSONArrayOptJSONArray.length();
                                            for (int i13 = 0; i13 < length2; i13++) {
                                                String strOptString6 = jSONArrayOptJSONArray.optString(i13);
                                                if (!(jSONArrayOptJSONArray.opt(i13) instanceof String)) {
                                                    return a6Var;
                                                }
                                                kotlin.jvm.internal.m.c(strOptString6);
                                                Pattern patternCompile3 = Pattern.compile("[a-z][a-z0-9_-]{1,63}");
                                                kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                                                if (!patternCompile3.matcher(strOptString6).matches()) {
                                                    return a6Var;
                                                }
                                                linkedHashSet.add(strOptString6);
                                            }
                                        }
                                        return a6Var;
                                    }
                                    kotlin.jvm.internal.m.c(strOptString);
                                    objI = new a6(setL, linkedHashSet, strOptString, i4, str2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    objI = n5.i(th);
                                }
                                return (a6) (objI instanceof vf.h ? a6Var : objI);
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            a6Var = null;
        }
    }

    public static boolean d(String str) {
        Object objI;
        String strG;
        mi.u uVarF;
        int size;
        int size2;
        int i4;
        String strG2;
        String strG3;
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            if (bytes.length <= 65536) {
                mi.q qVarB = mi.t.b(str);
                if (!qVarB.h() && kotlin.jvm.internal.m.a(qVarB.g("modLoader"), "javafml") && (strG = qVarB.g("loaderVersion")) != null && !sg.k.s0(strG) && (uVarF = qVarB.f(l("mods"))) != null && 1 <= (size = uVarF.size()) && size < 33) {
                    pg.g gVarL = l3.L(0, uVarF.size());
                    ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                    pg.f fVarA = gVarL.iterator();
                    while (fVarA.f29952c) {
                        String strG4 = uVarF.a(fVarA.nextInt()).g("modId");
                        if (strG4 != null) {
                            arrayList.add(strG4);
                        }
                    }
                    if (wf.m.f0(arrayList).size() == arrayList.size()) {
                        if (!arrayList.isEmpty()) {
                            int size3 = arrayList.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                String input = (String) obj;
                                Pattern patternCompile = Pattern.compile("[a-z][a-z0-9_]{1,63}");
                                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                kotlin.jvm.internal.m.f(input, "input");
                                if (!patternCompile.matcher(input).matches()) {
                                }
                            }
                        }
                        mi.y yVarE = qVarB.e("dependencies");
                        if (yVarE != null) {
                            Set setKeySet = yVarE.keySet();
                            kotlin.jvm.internal.m.e(setKeySet, "keySet(...)");
                            Set set = setKeySet;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    if (!arrayList.contains((String) it.next())) {
                                    }
                                }
                            }
                            int size4 = arrayList.size();
                            int i11 = 0;
                            while (i11 < size4) {
                                Object obj2 = arrayList.get(i11);
                                i11++;
                                mi.u uVarF2 = yVarE.f(th.E((String) obj2));
                                if (uVarF2 != null && 1 <= (size2 = uVarF2.size()) && size2 < 129) {
                                    int size5 = uVarF2.size();
                                    for (0; i4 < size5; i4 + 1) {
                                        mi.y yVarA = uVarF2.a(i4);
                                        Boolean boolA = yVarA.a(l("mandatory"));
                                        if (boolA != null) {
                                            boolean zBooleanValue = boolA.booleanValue();
                                            String strG5 = yVarA.g("side");
                                            i4 = (strG5 == null || !wf.l.W(new String[]{"BOTH", "SERVER", "CLIENT"}).contains(strG5) || (strG2 = yVarA.g("modId")) == null || (strG3 = yVarA.g("versionRange")) == null || sg.k.s0(strG3) || (zBooleanValue && !strG5.equals("CLIENT") && !wf.l.W(new String[]{"forge", "minecraft"}).contains(strG2))) ? 0 : i4 + 1;
                                        }
                                    }
                                }
                            }
                            objI = Boolean.TRUE;
                            Object obj3 = Boolean.FALSE;
                            if (objI instanceof vf.h) {
                                objI = obj3;
                            }
                            return ((Boolean) objI).booleanValue();
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static final int e(Bitmap bitmap) {
        int i4;
        if (bitmap.isRecycled()) {
            throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (Exception unused) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            Bitmap.Config config = bitmap.getConfig();
            if (config == Bitmap.Config.ALPHA_8) {
                i4 = 1;
            } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                i4 = 2;
            } else {
                i4 = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
            }
            return height * i4;
        }
    }

    public static ColorStateList f(Context context, int i4) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        w2.h hVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        w2.i iVar = new w2.i(resources, theme);
        synchronized (w2.k.f34521c) {
            try {
                SparseArray sparseArray = (SparseArray) w2.k.f34520b.get(iVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (hVar = (w2.h) sparseArray.get(i4)) == null) {
                    colorStateList = null;
                } else {
                    if (hVar.f34513b.equals(resources.getConfiguration())) {
                        if (theme != null || hVar.f34514c != 0) {
                            if (theme == null || hVar.f34514c != theme.hashCode()) {
                            }
                        }
                        colorStateList = hVar.f34512a;
                    }
                    sparseArray.remove(i4);
                    colorStateList = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = w2.k.f34519a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i4, typedValue, true);
        int i10 = typedValue.type;
        if (i10 < 28 || i10 > 31) {
            try {
                colorStateListA = w2.c.a(resources, resources.getXml(i4), theme);
            } catch (Exception e10) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i4, theme);
        }
        synchronized (w2.k.f34521c) {
            try {
                WeakHashMap weakHashMap = w2.k.f34520b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(iVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(iVar, sparseArray2);
                }
                sparseArray2.append(i4, new w2.h(colorStateListA, iVar.f34515a.getConfiguration(), theme));
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return colorStateListA;
    }

    public static Drawable g(Context context, int i4) {
        return m.j1.b().c(context, i4);
    }

    public static Set h() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final Object i(y1.j jVar, y1.t tVar) {
        Object obj = jVar.f36422a.get(tVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final h1.f j() {
        h1.f fVar = f5245d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 12.0f);
        gVarG.e(2.21f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.0f, -1.79f, 4.0f, -4.0f);
        gVarG.l(-1.79f, -4.0f, -4.0f, -4.0f);
        gVarG.l(-4.0f, 1.79f, -4.0f, 4.0f);
        gVarG.l(1.79f, 4.0f, 4.0f, 4.0f);
        gVarG.c();
        gVarG.j(12.0f, 14.0f);
        gVarG.e(-2.67f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, 1.34f, -8.0f, 4.0f);
        gVarG.o(2.0f);
        gVarG.g(16.0f);
        gVarG.o(-2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f5245d = fVarB;
        return fVarB;
    }

    public static String k(int i4) {
        switch (i4) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return s.f0.m(i4, "unknown status code: ", new StringBuilder(String.valueOf(i4).length() + 21));
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static List l(String str) {
        ni.a aVar = new ni.a(androidx.datastore.preferences.protobuf.l1.e(str));
        aVar.f31655o = 2;
        ni.k kVar = new ni.k(new com.google.android.gms.common.api.internal.m(aVar));
        kVar.f31673a.clear();
        mi.a aVar2 = new mi.a();
        kVar.f31673a.add(aVar2);
        com.google.android.gms.internal.ads.f7 f7Var = kVar.f31659d;
        ni.g gVar = new ni.g(kVar.f31662g, kVar.f31675c, 17);
        kVar.d(gVar, 4);
        try {
            try {
                kVar.c(gVar);
                kVar.f31675c = 148;
                kVar.H();
                kVar.f31675c = 149;
                kVar.h(-1);
            } catch (rh.n e10) {
                f7Var.g(kVar, e10);
                f7Var.e(kVar);
            }
            kVar.e();
            List list = (List) new mi.b(mi.b0.f28193c, 1).z(gVar);
            ArrayList arrayList = aVar2.f28185a;
            if (arrayList.isEmpty()) {
                return list;
            }
            mi.w wVar = (mi.w) arrayList.get(0);
            throw new IllegalArgumentException("Invalid key: " + wVar.getMessage(), wVar);
        } catch (Throwable th2) {
            kVar.e();
            throw th2;
        }
    }

    public static void m(Window window, boolean z2) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            a3.a.f(window, z2);
        } else {
            if (i4 >= 30) {
                a3.a.e(window, z2);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static final double n(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }
}
