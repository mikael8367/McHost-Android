package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.zu;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3453a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f3454b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f3455c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f3456d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f3457e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f3458f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f3459g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f3460h = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f3461i = new d();
    public static final d j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f3462k = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f3463l = new d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f3464m = new d();

    public static c4 A(File file, boolean z2) {
        kotlin.jvm.internal.m.f(file, "file");
        return H(file, 33554432L, z2, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    public static File A0(File extracted) throws sc {
        String str;
        String str2;
        Object objI;
        kotlin.jvm.internal.m.f(extracted, "extracted");
        File fileY = y(extracted);
        File[] fileArrListFiles = fileY.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        if (new File(fileY, "mods").isDirectory()) {
            return fileY;
        }
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.cf_m_manual);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "This server pack cannot be set up automatically. Open it on CurseForge to set it up manually.";
            }
        } else {
            str = "This server pack cannot be set up automatically. Open it on CurseForge to set it up manually.";
        }
        for (File file : fileArrListFiles) {
            if (file.isFile() && hg.l.v(file).equalsIgnoreCase("zip")) {
                str2 = "nested-archive";
                throw new sc("UNSUPPORTED_FORMAT", str, a4.a.m("reason", str2));
            }
        }
        str2 = "no-mods-folder";
        throw new sc("UNSUPPORTED_FORMAT", str, a4.a.m("reason", str2));
    }

    public static d5 B(File file, boolean z2, int i4) {
        Object objI;
        boolean z8 = (i4 & 2) != 0 ? false : z2;
        boolean z10 = (i4 & 4) == 0;
        kotlin.jvm.internal.m.f(file, "file");
        try {
            if (z8 && z10) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
            kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
            kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
            xVar.f26132a = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ArrayList arrayList4 = new ArrayList();
            E(a0Var, xVar, z8, z10, linkedHashMap, arrayList, arrayList2, c0Var, arrayList4, b0Var, arrayList3, file, file, 0, false, null);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size = arrayList3.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList3.get(i10);
                i10++;
                String str = ((e5) obj).f3574a;
                Object obj2 = linkedHashMap2.get(str);
                if (obj2 == null) {
                    ArrayList arrayList5 = new ArrayList();
                    linkedHashMap2.put(str, arrayList5);
                    obj2 = arrayList5;
                }
                ((List) obj2).add(obj);
            }
            if (!linkedHashMap2.isEmpty()) {
                Iterator it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    List<e5> list = (List) ((Map.Entry) it.next()).getValue();
                    ArrayList arrayList6 = new ArrayList(wf.n.T(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(((e5) it2.next()).f3575b);
                    }
                    if (wf.m.f0(arrayList6).size() == 1) {
                        if (!list.isEmpty()) {
                            for (e5 e5Var : list) {
                                sg.i iVar = y4.f5329a;
                                if (y4.c(((e5) wf.m.k0(list)).f3575b, e5Var.f3576c)) {
                                }
                            }
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            w4 w4Var = (w4) c0Var.f26126a;
            if (w4Var == null) {
                throw new IllegalStateException("Missing root descriptor");
            }
            objI = new d5(new w4(linkedHashMap, arrayList, new s4(wf.z.y0(w4Var.f5155a), wf.m.N0(w4Var.f5156b), wf.m.N0(arrayList4), wf.m.N0(arrayList3), wf.m.N0(w4Var.f5158d)), wf.m.N0(arrayList2)), arrayList3, b0Var.f26124a, a0Var.f26120a, xVar.f26132a);
            if (objI instanceof vf.h) {
                objI = null;
            }
            return (d5) objI;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static boolean B0(String str) {
        List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
        if (!listG0.isEmpty()) {
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                int[] array = ((String) it.next()).codePoints().toArray();
                kotlin.jvm.internal.m.c(array);
                if (array.length != 0 && Character.isJavaIdentifierStart(array[0])) {
                    for (int i4 : array) {
                        if (!Character.isISOControl(i4) && Character.isJavaIdentifierPart(i4)) {
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static void C0(hj.d dVar, ArrayList arrayList, boolean z2) throws be {
        D0(new IdentityHashMap(), Collections.newSetFromMap(new IdentityHashMap()), z2, wf.l.W(new String[]{"description", "author", "authors", "contributors", "website", "prefix", "commands", "permissions", "permission", "softdepend", "loadbefore", "load", "folia-supported", "default-permission"}), arrayList, dVar, 0, false, false);
    }

    public static final byte[] D(v5 v5Var, String str, int i4) throws IOException {
        ZipEntry zipEntryI = v5Var.I(str);
        if (zipEntryI == null) {
            throw new IllegalStateException("Declared metadata missing");
        }
        if (!zipEntryI.isDirectory()) {
            long j10 = i4;
            long size = zipEntryI.getSize();
            if (1 <= size && size <= j10) {
                InputStream inputStreamQ = v5Var.Q(zipEntryI);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                    while (true) {
                        int i10 = inputStreamQ.read(bArr);
                        if (i10 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStreamQ.close();
                            if (byteArray.length == zipEntryI.getSize()) {
                                CRC32 crc32 = new CRC32();
                                crc32.update(byteArray);
                                if (crc32.getValue() == zipEntryI.getCrc()) {
                                    return byteArray;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (byteArrayOutputStream.size() + i10 > i4) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamQ, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    public static final void D0(IdentityHashMap identityHashMap, Set set, boolean z2, Set set2, ArrayList arrayList, hj.d dVar, int i4, boolean z8, boolean z10) throws be {
        boolean z11;
        IdentityHashMap identityHashMap2 = identityHashMap;
        if (kotlin.jvm.internal.m.a(dVar != null ? dVar.f23477a : null, new hj.i("!@UTF8")) && (!z8 || !(dVar instanceof hj.g))) {
            throw new be("Awareness tag is only valid in the plugin awareness list.", null);
        }
        if (dVar != null) {
            Object linkedHashSet = identityHashMap2.get(dVar);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                identityHashMap2.put(dVar, linkedHashSet);
            }
            if (((Set) linkedHashSet).add(new vf.g(Boolean.valueOf(z8), Boolean.valueOf(z10)))) {
                Set set3 = set;
                set3.add(dVar);
                if (set3.size() > 20000 || i4 > 20) {
                    throw new be("Plugin descriptor is too complex.", null);
                }
                int i10 = 0;
                if (!(dVar instanceof hj.c)) {
                    if (dVar instanceof hj.h) {
                        ArrayList arrayList2 = ((hj.h) dVar).j;
                        kotlin.jvm.internal.m.e(arrayList2, "getValue(...)");
                        int size = arrayList2.size();
                        while (i10 < size) {
                            Object obj = arrayList2.get(i10);
                            i10++;
                            D0(identityHashMap, set, z2, set2, arrayList, (hj.d) obj, i4 + 1, z8, z10);
                        }
                        return;
                    }
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<hj.f> list = ((hj.c) dVar).j;
                kotlin.jvm.internal.m.e(list, "getValue(...)");
                for (hj.f fVar : list) {
                    hj.d dVar2 = fVar.f23491a;
                    hj.d dVar3 = fVar.f23492b;
                    hj.g gVar = dVar2 instanceof hj.g ? (hj.g) dVar2 : null;
                    if (gVar == null) {
                        throw new be("Plugin descriptor has a non-scalar key.", null);
                    }
                    String str = gVar.j;
                    if (kotlin.jvm.internal.m.a(gVar.f23477a, new hj.i("!@UTF8"))) {
                        throw new be("Awareness tag cannot be a descriptor key.", null);
                    }
                    kotlin.jvm.internal.m.e(str, "getValue(...)");
                    kotlin.jvm.internal.m.e(dVar3, "getValueNode(...)");
                    hj.d dVar4 = (hj.d) linkedHashMap.put(str, dVar3);
                    if (dVar4 != null) {
                        if (z2 && (dVar4 instanceof hj.g) && (dVar3 instanceof hj.g)) {
                            hj.g gVar2 = (hj.g) dVar4;
                            if (kotlin.jvm.internal.m.a(gVar2.f23477a, dVar3.f23477a) && kotlin.jvm.internal.m.a(gVar2.j, ((hj.g) dVar3).j)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else {
                            z11 = false;
                        }
                        boolean z12 = z2 && (z10 || (i4 == 0 && set2.contains(str)));
                        if (!z11 && !z12) {
                            throw new be(a4.a.f('.', "Conflicting duplicate plugin field: ", str), null);
                        }
                        arrayList.add("Repeated descriptor field " + str + "; Paper uses the last value.");
                    }
                    D0(identityHashMap2, set3, z2, set2, arrayList, fVar.f23492b, i4 + 1, i4 == 0 && str.equals("awareness") && (dVar3 instanceof hj.h), z10 || (z2 && i4 == 0 && set2.contains(str)));
                    identityHashMap2 = identityHashMap;
                    set3 = set;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0303 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:32:0x00b5, B:34:0x00c4, B:36:0x00d0, B:40:0x00dc, B:45:0x00e7, B:47:0x0108, B:49:0x0110, B:54:0x011d, B:56:0x0123, B:58:0x0129, B:61:0x0130, B:62:0x0135, B:65:0x013c, B:68:0x0154, B:72:0x0160, B:75:0x0169, B:76:0x016e, B:83:0x017b, B:85:0x018a, B:88:0x0195, B:89:0x01a3, B:91:0x01a9, B:94:0x01c4, B:95:0x01c9, B:96:0x01ca, B:98:0x01d8, B:125:0x027c, B:127:0x028d, B:131:0x02a1, B:133:0x02c1, B:135:0x02c8, B:139:0x02f2, B:165:0x03b1, B:166:0x03b6, B:141:0x0303, B:143:0x0317, B:145:0x0337, B:147:0x0350, B:149:0x0357, B:151:0x035d, B:154:0x0366, B:155:0x036b, B:156:0x036c, B:158:0x0393, B:159:0x039f, B:160:0x03a4, B:161:0x03a5, B:162:0x03aa, B:163:0x03ab, B:164:0x03b0, B:167:0x03b7, B:168:0x03bc, B:100:0x01e1, B:101:0x0206, B:102:0x020d, B:86:0x018f, B:105:0x0218, B:108:0x021f, B:109:0x0223, B:111:0x0229, B:114:0x0246, B:115:0x024b, B:17:0x0068, B:19:0x0079, B:21:0x0088, B:26:0x009e), top: B:232:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0317 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:32:0x00b5, B:34:0x00c4, B:36:0x00d0, B:40:0x00dc, B:45:0x00e7, B:47:0x0108, B:49:0x0110, B:54:0x011d, B:56:0x0123, B:58:0x0129, B:61:0x0130, B:62:0x0135, B:65:0x013c, B:68:0x0154, B:72:0x0160, B:75:0x0169, B:76:0x016e, B:83:0x017b, B:85:0x018a, B:88:0x0195, B:89:0x01a3, B:91:0x01a9, B:94:0x01c4, B:95:0x01c9, B:96:0x01ca, B:98:0x01d8, B:125:0x027c, B:127:0x028d, B:131:0x02a1, B:133:0x02c1, B:135:0x02c8, B:139:0x02f2, B:165:0x03b1, B:166:0x03b6, B:141:0x0303, B:143:0x0317, B:145:0x0337, B:147:0x0350, B:149:0x0357, B:151:0x035d, B:154:0x0366, B:155:0x036b, B:156:0x036c, B:158:0x0393, B:159:0x039f, B:160:0x03a4, B:161:0x03a5, B:162:0x03aa, B:163:0x03ab, B:164:0x03b0, B:167:0x03b7, B:168:0x03bc, B:100:0x01e1, B:101:0x0206, B:102:0x020d, B:86:0x018f, B:105:0x0218, B:108:0x021f, B:109:0x0223, B:111:0x0229, B:114:0x0246, B:115:0x024b, B:17:0x0068, B:19:0x0079, B:21:0x0088, B:26:0x009e), top: B:232:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0337 A[Catch: all -> 0x0098, TryCatch #4 {all -> 0x0098, blocks: (B:32:0x00b5, B:34:0x00c4, B:36:0x00d0, B:40:0x00dc, B:45:0x00e7, B:47:0x0108, B:49:0x0110, B:54:0x011d, B:56:0x0123, B:58:0x0129, B:61:0x0130, B:62:0x0135, B:65:0x013c, B:68:0x0154, B:72:0x0160, B:75:0x0169, B:76:0x016e, B:83:0x017b, B:85:0x018a, B:88:0x0195, B:89:0x01a3, B:91:0x01a9, B:94:0x01c4, B:95:0x01c9, B:96:0x01ca, B:98:0x01d8, B:125:0x027c, B:127:0x028d, B:131:0x02a1, B:133:0x02c1, B:135:0x02c8, B:139:0x02f2, B:165:0x03b1, B:166:0x03b6, B:141:0x0303, B:143:0x0317, B:145:0x0337, B:147:0x0350, B:149:0x0357, B:151:0x035d, B:154:0x0366, B:155:0x036b, B:156:0x036c, B:158:0x0393, B:159:0x039f, B:160:0x03a4, B:161:0x03a5, B:162:0x03aa, B:163:0x03ab, B:164:0x03b0, B:167:0x03b7, B:168:0x03bc, B:100:0x01e1, B:101:0x0206, B:102:0x020d, B:86:0x018f, B:105:0x0218, B:108:0x021f, B:109:0x0223, B:111:0x0229, B:114:0x0246, B:115:0x024b, B:17:0x0068, B:19:0x0079, B:21:0x0088, B:26:0x009e), top: B:232:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r43v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v16 */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v6 */
    public static final void E(kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.x xVar, boolean z2, boolean z8, LinkedHashMap linkedHashMap, ArrayList arrayList, ArrayList arrayList2, kotlin.jvm.internal.c0 c0Var, ArrayList arrayList3, kotlin.jvm.internal.b0 b0Var, ArrayList arrayList4, File file, File file2, int i4, boolean z10, e5 e5Var) {
        Throwable th2;
        ?? r43;
        ArrayList arrayList5;
        String str;
        File file3;
        Pattern patternCompile;
        String string;
        String string2;
        String string3;
        int i10 = a0Var.f26120a + 1;
        a0Var.f26120a = i10;
        String str2 = "Failed requirement.";
        if (i10 > 128 || i4 > 8) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        v5 v5VarP = t5.p(file2);
        try {
            try {
                if (v5VarP.X() > 65536) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                boolean z11 = false;
                List<String> listK = rg.l.K(rg.l.G(rg.l.B(new h1.g0(v5VarP.k())), new c5(false ? 1 : 0)));
                if (listK.size() != wf.m.f0(listK).size()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!listK.isEmpty()) {
                    for (String str3 : listK) {
                        try {
                            kotlin.jvm.internal.m.c(str3);
                            if (sg.r.Y(str3, "META-INF/services/", z11) && (sg.k.e0(sg.k.M0('/', str3, str3), "locat", true) || sg.k.e0(sg.k.M0('/', str3, str3), "discover", true))) {
                                xVar.f26132a = false;
                                break;
                            }
                            z11 = false;
                        } catch (Throwable th3) {
                            th2 = th3;
                            r43 = v5VarP;
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj : listK) {
                    String str4 = (String) obj;
                    if (kotlin.jvm.internal.m.a(str4, "module-info.class")) {
                        arrayList6.add(obj);
                    } else {
                        kotlin.jvm.internal.m.c(str4);
                        if (sg.r.Y(str4, "META-INF/versions/", false) && sg.r.P(str4, "/module-info.class", false)) {
                            arrayList6.add(obj);
                        }
                    }
                }
                int size = arrayList6.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList6.get(i11);
                    i11++;
                    String str5 = (String) obj2;
                    kotlin.jvm.internal.m.c(str5);
                    String str6 = new String(D(v5VarP, str5, 65536), sg.a.f32174c);
                    if (sg.k.e0(str6, "net/neoforged/neoforgespi/locating/", false) || sg.k.e0(str6, "net/minecraftforge/forgespi/locating/", false)) {
                        xVar.f26132a = false;
                    }
                }
                String str7 = "quilt.mod.json";
                if (!z2 && !z8 && (listK.contains("META-INF/neoforge.mods.toml") || listK.contains("fabric.mod.json") || listK.contains("quilt.mod.json"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Attributes mainAttributes = listK.contains("META-INF/MANIFEST.MF") ? new Manifest(new ByteArrayInputStream(D(v5VarP, "META-INF/MANIFEST.MF", 1048576))).getMainAttributes() : null;
                String value = mainAttributes != null ? mainAttributes.getValue("Implementation-Version") : null;
                if (e5Var != null && value != null && !value.equals(e5Var.f3575b)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String str8 = z8 ? "META-INF/neoforge.mods.toml" : "META-INF/mods.toml";
                if (listK.contains(str8)) {
                    String str9 = new String(D(v5VarP, str8, 65536), sg.a.f32172a);
                    w4 w4VarA = z8 ? ac.a(str9, value) : y4.d(str9, value);
                    if (w4VarA == null) {
                        throw new IllegalStateException("Unknown selected loader descriptor");
                    }
                    List list = w4VarA.f5158d;
                    ArrayList arrayList7 = w4VarA.f5156b;
                    LinkedHashMap linkedHashMap2 = w4VarA.f5155a;
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        if (linkedHashMap.put((String) entry.getKey(), (String) entry.getValue()) != null) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    wf.r.Y(arrayList7, arrayList);
                    arrayList5 = arrayList2;
                    wf.r.Y(list, arrayList5);
                    if (e5Var == null) {
                        c0Var.f26126a = w4VarA;
                    } else {
                        arrayList3.add(new r4(e5.a(e5Var, true, null, 23), wf.z.y0(linkedHashMap2), wf.m.N0(arrayList7), wf.m.N0(list)));
                    }
                } else {
                    arrayList5 = arrayList2;
                    if (z8 && !listK.isEmpty()) {
                        Iterator it = listK.iterator();
                        while (it.hasNext()) {
                            String str10 = str7;
                            if (wf.l.W(new String[]{"META-INF/mods.toml", "fabric.mod.json", str7}).contains((String) it.next())) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            str7 = str10;
                        }
                    }
                    if (!z10 || e5Var == null || mainAttributes == null || !wf.l.W(new String[]{null, "LIBRARY", "GAMELIBRARY"}).contains(mainAttributes.getValue("FMLModType"))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it2 = listK.iterator();
                while (true) {
                    str = ".jar";
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    String str11 = (String) next;
                    kotlin.jvm.internal.m.c(str11);
                    if (sg.r.P(str11, ".jar", true)) {
                        arrayList8.add(next);
                    }
                }
                Set setS0 = wf.m.S0(arrayList8);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (listK.contains("META-INF/jarjar/metadata.json")) {
                    JSONArray jSONArray = new JSONObject(new String(D(v5VarP, "META-INF/jarjar/metadata.json", 65536), sg.a.f32172a)).getJSONArray("jars");
                    if (jSONArray.length() > 128) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    int length = jSONArray.length();
                    int i12 = 0;
                    while (i12 < length) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i12);
                        JSONObject jSONObject2 = jSONObject.getJSONObject("identifier");
                        JSONArray jSONArray2 = jSONArray;
                        String string4 = jSONObject2.getString("group");
                        int i13 = length;
                        String string5 = jSONObject2.getString("artifact");
                        kotlin.jvm.internal.m.c(string4);
                        int i14 = i12;
                        if (string4.length() == 0) {
                            kotlin.jvm.internal.m.c(string5);
                            patternCompile = Pattern.compile("[A-Za-z0-9_.-]{1,128}");
                            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                            if (patternCompile.matcher(string5).matches()) {
                                JSONObject jSONObject3 = jSONObject.getJSONObject("version");
                                string = jSONObject3.getString("artifactVersion");
                                string2 = jSONObject3.getString("range");
                                sg.i iVar = y4.f5329a;
                                kotlin.jvm.internal.m.c(string);
                                kotlin.jvm.internal.m.c(string2);
                                if (y4.c(string, string2)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                string3 = jSONObject.getString("path");
                                kotlin.jvm.internal.m.e(string3, "getString(...)");
                                sj.p(string3);
                                if (sg.r.Y(string3, "META-INF/", false) || !sg.r.P(string3, ".jar", true)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (jSONObject.has("isObfuscated") && !(jSONObject.get("isObfuscated") instanceof Boolean)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (linkedHashMap3.put(string3, new e5(string4 + ':' + string5, string, string2, null, false)) != null) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                i12 = i14 + 1;
                                jSONArray = jSONArray2;
                                length = i13;
                            }
                        } else {
                            Pattern patternCompile2 = Pattern.compile("[A-Za-z0-9_.-]{1,128}");
                            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                            if (patternCompile2.matcher(string4).matches()) {
                                kotlin.jvm.internal.m.c(string5);
                                patternCompile = Pattern.compile("[A-Za-z0-9_.-]{1,128}");
                                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                if (patternCompile.matcher(string5).matches()) {
                                    JSONObject jSONObject4 = jSONObject.getJSONObject("version");
                                    string = jSONObject4.getString("artifactVersion");
                                    string2 = jSONObject4.getString("range");
                                    sg.i iVar2 = y4.f5329a;
                                    kotlin.jvm.internal.m.c(string);
                                    kotlin.jvm.internal.m.c(string2);
                                    if (y4.c(string, string2)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    string3 = jSONObject.getString("path");
                                    kotlin.jvm.internal.m.e(string3, "getString(...)");
                                    sj.p(string3);
                                    if (sg.r.Y(string3, "META-INF/", false)) {
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                if (!setS0.equals(linkedHashMap3.keySet())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    String str12 = (String) entry2.getKey();
                    e5 e5Var2 = (e5) entry2.getValue();
                    ZipEntry zipEntryI = v5VarP.I(str12);
                    if (zipEntryI == null) {
                        throw new IllegalStateException("Declared nested JAR missing");
                    }
                    long size2 = zipEntryI.getSize();
                    if (1 > size2 || size2 >= 16777217) {
                        throw new IllegalArgumentException(str2);
                    }
                    long size3 = b0Var.f26124a + zipEntryI.getSize();
                    b0Var.f26124a = size3;
                    if (size3 > 33554432) {
                        throw new IllegalArgumentException(str2);
                    }
                    int size4 = arrayList4.size();
                    arrayList4.add(e5Var2);
                    int size5 = linkedHashMap.size();
                    byte[] bArrD = D(v5VarP, str12, 16777216);
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-512").digest(bArrD);
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    e5 e5VarA = e5.a(e5Var2, false, wf.l.N(bArrDigest, "", new c5(1), 30), 15);
                    File fileCreateTempFile = File.createTempFile("forge-nested-proof-", str, file.getParentFile());
                    try {
                        kotlin.jvm.internal.m.c(fileCreateTempFile);
                        hg.l.G(fileCreateTempFile, bArrD);
                        String str13 = str;
                        v5 v5Var = v5VarP;
                        String str14 = str2;
                        file3 = fileCreateTempFile;
                        try {
                            E(a0Var, xVar, z2, z8, linkedHashMap, arrayList, arrayList5, c0Var, arrayList3, b0Var, arrayList4, file, file3, i4 + 1, true, e5VarA);
                            arrayList4.set(size4, e5.a(e5VarA, linkedHashMap.size() > size5, null, 23));
                            file3.delete();
                            arrayList5 = arrayList2;
                            v5VarP = v5Var;
                            str = str13;
                            str2 = str14;
                        } catch (Throwable th4) {
                            th = th4;
                            file3.delete();
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        file3 = fileCreateTempFile;
                    }
                }
                v5VarP.close();
                return;
            } catch (Throwable th6) {
                th = th6;
                th2 = th;
                r43 = file2;
            }
        } catch (Throwable th7) {
            th = th7;
            file2 = v5VarP;
        }
        th2 = th;
        r43 = file2;
        try {
            throw th2;
        } catch (Throwable th8) {
            v6.a.e(r43, th2);
            throw th8;
        }
    }

    public static void E0(List pending, ArrayList arrayList, List available) throws be {
        kotlin.jvm.internal.m.f(pending, "pending");
        kotlin.jvm.internal.m.f(available, "available");
        ArrayList arrayList2 = new ArrayList(wf.n.T(pending, 10));
        Iterator it = pending.iterator();
        while (it.hasNext()) {
            arrayList2.add(K(((he) it.next()).f3898a));
        }
        if (wf.m.f0(arrayList2).size() == arrayList2.size()) {
            if (!available.isEmpty()) {
                Iterator it2 = available.iterator();
                while (it2.hasNext()) {
                    if (!arrayList2.contains(K(((he) it2.next()).f3898a))) {
                    }
                }
            }
            ArrayList arrayListA0 = wf.m.A0(arrayList, pending);
            ArrayList arrayListA1 = wf.m.A0(pending, available);
            ArrayList arrayList3 = new ArrayList();
            int size = arrayListA1.size();
            int i4 = 0;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListA1.get(i10);
                i10++;
                he heVar = (he) obj;
                wf.r.Y(wf.m.A0(heVar.f3901d, th.E(heVar.f3898a)), arrayList3);
            }
            ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
            int size2 = arrayList3.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList3.get(i11);
                i11++;
                arrayList4.add(K((String) obj2));
            }
            Set setS0 = wf.m.S0(arrayList4);
            int size3 = arrayListA0.size();
            while (i4 < size3) {
                Object obj3 = arrayListA0.get(i4);
                i4++;
                he heVar2 = (he) obj3;
                Set set = heVar2.f3899b;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : set) {
                    if (!setS0.contains(K((String) obj4))) {
                        arrayList5.add(obj4);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(heVar2.f3898a);
                    sb2.append(" requires ");
                    throw new be(l.c.n(sb2, wf.m.s0(arrayList5, null, null, null, null, 63), ". Install these dependencies first."), null);
                }
            }
            return;
        }
        throw new be("Another installed plugin uses the same plugin name. Remove it explicitly first.", null);
    }

    public static final Set F(String str, Map map) {
        Object obj = map.get(str);
        Set setS0 = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            setS0 = wf.m.S0(arrayList);
        }
        return setS0 == null ? wf.v.f35062a : setS0;
    }

    public static li F0(xe.g config, File file, kg.a aVar) throws JSONException, be {
        kotlin.jvm.internal.m.f(config, "config");
        sg.i iVar = yk.f5393a;
        wk wkVarH = yk.h(file, aVar);
        File file2 = new File(file, "server");
        vk vkVar = yk.h(file2, aVar).f5225c;
        if (!kotlin.jvm.internal.m.a(vkVar, R(config))) {
            throw new IllegalArgumentException("The server version changed. This checkpoint cannot be restored automatically.");
        }
        File file3 = new File(file, "plugins.json");
        if (file3.length() > 4194304) {
            throw new IllegalArgumentException("Checkpoint metadata is too large");
        }
        JSONObject jSONObject = new JSONObject(hg.l.A(file3));
        if (jSONObject.getInt("format") != 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        String str = "plugins";
        JSONArray jSONArray = jSONObject.getJSONArray("plugins");
        if (jSONArray.length() > 1000) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(it.nextInt());
            kotlin.jvm.internal.m.e(jSONObject2, "getJSONObject(...)");
            String string = jSONObject2.getString("serverId");
            String strI = a4.a.i(string, "getString(...)", jSONObject2, "projectId", "getString(...)");
            String string2 = jSONObject2.getString("versionId");
            String strI2 = a4.a.i(string2, "getString(...)", jSONObject2, MediationMetaData.KEY_NAME, "getString(...)");
            String string3 = jSONObject2.getString("fileName");
            JSONArray jSONArray2 = jSONArray;
            String strI3 = a4.a.i(string3, "getString(...)", jSONObject2, "sha512", "getString(...)");
            String string4 = jSONObject2.getString("metadata");
            pg.f fVar = it;
            String strI4 = a4.a.i(string4, "getString(...)", jSONObject2, "source", "getString(...)");
            String string5 = jSONObject2.getString("projectSlug");
            String strI5 = a4.a.i(string5, "getString(...)", jSONObject2, "versionNumber", "getString(...)");
            String string6 = jSONObject2.getString("installedFilePath");
            String strI6 = a4.a.i(string6, "getString(...)", jSONObject2, "minecraftVersion", "getString(...)");
            String string7 = jSONObject2.getString("platform");
            kotlin.jvm.internal.m.e(string7, "getString(...)");
            arrayList.add(new we.b(string, strI, string2, strI2, string3, strI3, string4, strI4, string5, strI5, string6, strI6, string7, jSONObject2.getLong("installedAt")));
            jSONArray = jSONArray2;
            it = fVar;
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(((we.b) obj).f34972b);
        }
        if (wf.m.f0(arrayList2).size() != arrayList.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            we.b bVar = (we.b) obj2;
            if (!kotlin.jvm.internal.m.a(bVar.f34971a, config.f35954a)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            za zaVar = za.f5422a;
            JSONObject jSONObject3 = new JSONObject(bVar.f34977g);
            String str2 = config.f35973u;
            if (str2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ne neVarN = za.n(str2, jSONObject3);
            if (!neVarN.f4434a.equals(bVar.f34972b) || !neVarN.f4435b.equals(bVar.f34973c) || !neVarN.f4442i.equalsIgnoreCase(bVar.f34976f)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file4 = new File(file2, str);
            String name = bVar.f34975e;
            kotlin.jvm.internal.m.f(name, "name");
            za.e(name);
            File file5 = new File(file4, name);
            int i11 = size2;
            String str3 = str;
            if (!kotlin.jvm.internal.m.a(file5.getCanonicalFile(), new File(file4.getCanonicalFile(), name)) || !kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file4.getCanonicalFile())) {
                throw new be("Unsafe plugin path. Symbolic links are not managed.", null);
            }
            za.m(file5, neVarN);
            size2 = i11;
            str = str3;
        }
        String str4 = config.f35972t;
        if (str4 == null) {
            str4 = "server.jar";
        }
        File file6 = new File(file2, str4);
        if (!kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        yc ycVar = yc.f5358a;
        kotlin.jvm.internal.m.c(vkVar);
        String str5 = vkVar.f5124b;
        int i12 = vkVar.f5125c;
        String name2 = file6.getName();
        kotlin.jvm.internal.m.e(name2, "getName(...)");
        yc.h(file6, new xc(str5, i12, "", name2, vkVar.f5127e, Long.valueOf(file6.length()), vkVar.f5126d), aVar);
        return new li(arrayList, wkVarH.f5224b);
    }

    public static final String G(String str, Map map) {
        String string;
        Object obj = map.get(str);
        if (obj != null) {
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                obj = null;
            }
            if (obj != null && (string = obj.toString()) != null) {
                return sg.k.V0(string).toString();
            }
        }
        return null;
    }

    public static String G0(File file, n6 descriptor, kg.a aVar) throws sc {
        long j10;
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        long j11 = descriptor.f4399d;
        Map mapP0 = wf.z.p0(new vf.g("SHA-512", 128), new vf.g("SHA-256", 64), new vf.g(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, 40), new vf.g("MD5", 32));
        a aVar2 = descriptor.f4400e;
        String str = aVar2.f3175a;
        String str2 = aVar2.f3175a;
        String input = aVar2.f3176b;
        Integer num = (Integer) mapP0.get(str);
        Map mapP1 = wf.u.f35061a;
        if (num == null) {
            throw new sc("MISSING_HASH", "Unsupported archive hash.", mapP1);
        }
        String pattern = "[a-fA-F0-9]{" + num.intValue() + '}';
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        if (!patternCompile.matcher(input).matches()) {
            throw new sc("MISSING_HASH", "Invalid archive hash.", mapP1);
        }
        if (file.isFile()) {
            long length = file.length();
            boolean zO = s5.r.o(aVar2);
            if (length > 0) {
                if (j11 == length) {
                    j10 = j11;
                } else if (zO && j11 > 0) {
                    j10 = j11;
                    if (length >= Math.max(1L, j10 - 65536) && length <= j10 + 65536) {
                    }
                }
                if (file.length() > 0) {
                    String strM = m(file, str2, aVar);
                    if (sg.r.R(strM, input)) {
                        return kotlin.jvm.internal.m.a(str2, "SHA-256") ? strM : m(file, "SHA-256", aVar);
                    }
                    if (descriptor.f4396a == u8.f4992b && aVar2.f3177c) {
                        String name = file.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        mapP1 = wf.z.p0(new vf.g("file", sg.k.T0(128, name)), new vf.g("algorithm", str2), new vf.g("expectedHash", input), new vf.g("actualHash", strM), new vf.g("expectedBytes", String.valueOf(j10)), new vf.g("actualBytes", String.valueOf(file.length())));
                    }
                    throw new sc("CHECKSUM_MISMATCH", "Archive checksum does not match the selected release.", mapP1);
                }
            }
        }
        throw new sc("INCOMPLETE_DOWNLOAD", "Incomplete archive.", mapP1);
    }

    public static c4 H(File file, long j10, boolean z2, zu zuVar) {
        Object objI;
        LinkedHashSet linkedHashSet;
        Set linkedHashSet2;
        Iterator it;
        LinkedHashSet linkedHashSet3;
        List list;
        try {
            if (0 > j10 || j10 >= 33554433) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
            kotlin.jvm.internal.b0 b0Var = new kotlin.jvm.internal.b0();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            J(a0Var, z2, linkedHashSet5, linkedHashSet6, linkedHashMap2, linkedHashSet4, linkedHashSet7, linkedHashMap3, arrayList, linkedHashSet8, linkedHashMap4, linkedHashMap, zuVar, b0Var, j10, file, file, 0, false);
            Set setG = wf.d0.G(linkedHashSet7, linkedHashSet4);
            if (z2) {
                linkedHashSet2 = new LinkedHashSet();
                Iterator it2 = setG.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    String str = (String) next;
                    if (linkedHashSet8.contains(str) || (list = (List) linkedHashMap4.get(str)) == null) {
                        it = it2;
                        linkedHashSet3 = linkedHashSet5;
                    } else if (list.isEmpty()) {
                        it = it2;
                        linkedHashSet3 = linkedHashSet5;
                        linkedHashSet2.add(next);
                    } else {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                List list2 = (List) it3.next();
                                Set set = (Set) linkedHashMap2.get(str);
                                if (set != null) {
                                    it = it2;
                                    Set set2 = set;
                                    linkedHashSet3 = linkedHashSet5;
                                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                        Iterator it4 = set2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                String str2 = (String) it4.next();
                                                if (list2 == null || !list2.isEmpty()) {
                                                    Iterator it5 = list2.iterator();
                                                    while (true) {
                                                        if (it5.hasNext()) {
                                                            Iterator it6 = it4;
                                                            if (a(str2, (String) it5.next())) {
                                                                it2 = it;
                                                                linkedHashSet5 = linkedHashSet3;
                                                            } else {
                                                                it4 = it6;
                                                            }
                                                        }
                                                    }
                                                }
                                                it4 = it4;
                                            }
                                        }
                                    }
                                } else {
                                    it = it2;
                                    linkedHashSet3 = linkedHashSet5;
                                }
                            } else {
                                it = it2;
                                linkedHashSet3 = linkedHashSet5;
                                linkedHashSet2.add(next);
                            }
                        }
                    }
                    it2 = it;
                    linkedHashSet5 = linkedHashSet3;
                }
                linkedHashSet = linkedHashSet5;
            } else {
                linkedHashSet = linkedHashSet5;
                linkedHashSet2 = wf.v.f35062a;
            }
            Set setG2 = wf.d0.G(linkedHashSet6, linkedHashSet4);
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap5.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashSet linkedHashSetP0 = wf.m.p0(linkedHashMap5.keySet(), setG);
            long j11 = b0Var.f26124a;
            LinkedHashMap linkedHashMap6 = new LinkedHashMap(wf.a0.j0(linkedHashMap3.size()));
            for (Object obj : linkedHashMap3.entrySet()) {
                linkedHashMap6.put(((Map.Entry) obj).getKey(), wf.m.S0((Iterable) ((Map.Entry) obj).getValue()));
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                String str3 = (String) entry2.getKey();
                if (setG.contains(str3) && !linkedHashSet8.contains(str3)) {
                    linkedHashMap7.put(entry2.getKey(), entry2.getValue());
                }
            }
            LinkedHashMap linkedHashMap8 = new LinkedHashMap(wf.a0.j0(linkedHashMap7.size()));
            for (Object obj2 : linkedHashMap7.entrySet()) {
                Object key = ((Map.Entry) obj2).getKey();
                Iterable iterable = (Iterable) ((Map.Entry) obj2).getValue();
                ArrayList arrayList2 = new ArrayList(wf.n.T(iterable, 10));
                Iterator it7 = iterable.iterator();
                while (it7.hasNext()) {
                    arrayList2.add(wf.m.N0((List) it7.next()));
                }
                linkedHashMap8.put(key, arrayList2);
            }
            objI = new c4(setG, linkedHashSet4, linkedHashSet, setG2, linkedHashSetP0, arrayList, j11, linkedHashSet2, linkedHashMap6, linkedHashMap8);
            if (objI instanceof vf.h) {
                objI = null;
            }
            return (c4) objI;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static void H0(File file) throws sc {
        kotlin.jvm.internal.m.f(file, "file");
        if (!file.isFile() || Files.isSymbolicLink(file.toPath()) || file.length() != 12243 || !a4.a.y(file, "SHA-512", "e7a9ca0449f1fcde00f242043e6f2890993aed4d98621e77a46858c7c9f4a1e5134cc77c33dd2d3b83b2e7164e99a616e3aaefbe860bb209be23e74f7b32a29f") || !a4.a.y(file, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, "3cad216e3a7f0c19b4b394388bc9ffc446f13b14")) {
            throw new sc("SERVER_JAVA_LIBRARY_UNVERIFIED", "The reviewed server Java library is missing or changed.", wf.u.f35061a);
        }
    }

    public static final byte[] I(v5 v5Var) throws IOException {
        ZipEntry zipEntryI = v5Var.I("fabric.mod.json");
        if (zipEntryI == null) {
            throw new IllegalStateException("Missing declared nested metadata");
        }
        if (!zipEntryI.isDirectory()) {
            long j10 = 65536;
            long size = zipEntryI.getSize();
            if (1 <= size && size <= j10) {
                InputStream inputStreamQ = v5Var.Q(zipEntryI);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i4 = inputStreamQ.read(bArr);
                        if (i4 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStreamQ.close();
                            if (byteArray.length == zipEntryI.getSize()) {
                                CRC32 crc32 = new CRC32();
                                crc32.update(byteArray);
                                if (crc32.getValue() == zipEntryI.getCrc()) {
                                    return byteArray;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (byteArrayOutputStream.size() + i4 > 65536) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byteArrayOutputStream.write(bArr, 0, i4);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamQ, th2);
                        throw th3;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static Set I0(hk hkVar, String str) {
        Set set = hkVar.f3921e;
        Map map = hkVar.D;
        if (set.contains(str)) {
            if (map.isEmpty()) {
                w3 w3Var = hkVar.f3934s;
                if (w3Var != null && w3Var.f5150a.equals(str)) {
                    return hj.r(w3Var.f5151b);
                }
            } else {
                Set set2 = (Set) map.get(str);
                if (set2 != null) {
                    int size = set2.size();
                    if (1 > size || size >= 129) {
                        set2 = null;
                        break;
                    }
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        Iterator it = set3.iterator();
                        while (it.hasNext()) {
                            int length = ((String) it.next()).length();
                            if (1 > length || length >= 129) {
                                set2 = null;
                                break;
                            }
                        }
                    }
                    if (set2 != null) {
                        return set2;
                    }
                }
            }
        }
        return wf.v.f35062a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:191:0x037e A[Catch: all -> 0x05e0, TRY_ENTER, TryCatch #0 {all -> 0x05e0, blocks: (B:64:0x0130, B:66:0x0141, B:73:0x015b, B:192:0x0383, B:197:0x0390, B:198:0x03a8, B:206:0x03d5, B:211:0x03e8, B:212:0x03f1, B:218:0x0409, B:220:0x0417, B:222:0x041e, B:224:0x042c, B:253:0x049c, B:258:0x04b0, B:191:0x037e, B:89:0x01a8, B:106:0x01f6, B:141:0x0289, B:142:0x028d, B:31:0x00b0, B:33:0x00b8), top: B:360:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x044c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8 A[Catch: all -> 0x05e0, TRY_LEAVE, TryCatch #0 {all -> 0x05e0, blocks: (B:64:0x0130, B:66:0x0141, B:73:0x015b, B:192:0x0383, B:197:0x0390, B:198:0x03a8, B:206:0x03d5, B:211:0x03e8, B:212:0x03f1, B:218:0x0409, B:220:0x0417, B:222:0x041e, B:224:0x042c, B:253:0x049c, B:258:0x04b0, B:191:0x037e, B:89:0x01a8, B:106:0x01f6, B:141:0x0289, B:142:0x028d, B:31:0x00b0, B:33:0x00b8), top: B:360:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:350:0x0632 A[Catch: all -> 0x05b2, TryCatch #2 {all -> 0x05b2, blocks: (B:305:0x0598, B:327:0x05dc, B:328:0x05df, B:331:0x05e4, B:332:0x05ec, B:333:0x05ed, B:334:0x05f5, B:335:0x05f6, B:336:0x05fe, B:337:0x05ff, B:338:0x0608, B:342:0x0610, B:343:0x0615, B:344:0x0616, B:345:0x061e, B:346:0x061f, B:347:0x0627, B:348:0x0628, B:349:0x0631, B:350:0x0632, B:351:0x063a, B:352:0x063b, B:353:0x0643), top: B:364:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:352:0x063b A[Catch: all -> 0x05b2, TryCatch #2 {all -> 0x05b2, blocks: (B:305:0x0598, B:327:0x05dc, B:328:0x05df, B:331:0x05e4, B:332:0x05ec, B:333:0x05ed, B:334:0x05f5, B:335:0x05f6, B:336:0x05fe, B:337:0x05ff, B:338:0x0608, B:342:0x0610, B:343:0x0615, B:344:0x0616, B:345:0x061e, B:346:0x061f, B:347:0x0627, B:348:0x0628, B:349:0x0631, B:350:0x0632, B:351:0x063a, B:352:0x063b, B:353:0x0643), top: B:364:0x0032 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r56v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r56v1 */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r56v24 */
    /* JADX WARN: Type inference failed for: r56v25 */
    /* JADX WARN: Type inference failed for: r56v5 */
    public static final void J(kotlin.jvm.internal.a0 a0Var, boolean z2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet3, LinkedHashSet linkedHashSet4, LinkedHashMap linkedHashMap2, ArrayList arrayList, LinkedHashSet linkedHashSet5, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4, zu zuVar, kotlin.jvm.internal.b0 b0Var, long j10, File file, File file2, int i4, boolean z8) {
        ?? r56;
        Throwable th2;
        String str;
        int size;
        int size2;
        Collection collectionH;
        List listE;
        boolean z10;
        List listE2;
        int length;
        JSONArray jSONArray;
        boolean z11;
        zu zuVar2;
        String string;
        Throwable th3;
        int length2;
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        LinkedHashMap linkedHashMap6 = linkedHashMap4;
        String str2 = "jars";
        int i10 = a0Var.f26120a + 1;
        a0Var.f26120a = i10;
        String str3 = "Failed requirement.";
        if (i10 > 128 || i4 > 8) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        v5 v5VarP = t5.p(file2);
        try {
            if (z2 && i4 == 0) {
                try {
                    if (v5VarP.X() > 65536 || file2.length() > 134217728) {
                        long length3 = file2.length();
                        if (1 > length3 || length3 >= 268435457) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        Set nestedJars = (Set) v.E(v5VarP.X(), v5VarP.k()).f3707a;
                        kotlin.jvm.internal.m.e(nestedJars, "nestedJars");
                        List listF = th.F("fabric.mod.json", "META-INF/jarjar/metadata.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml");
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listF) {
                            String str4 = str2;
                            if (v5VarP.I((String) obj) != null) {
                                arrayList2.add(obj);
                            }
                            str2 = str4;
                        }
                        str = str2;
                        collectionH = wf.d0.H(nestedJars, arrayList2);
                    } else {
                        str = "jars";
                        if (v5VarP.X() <= 65536) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        List listK = rg.l.K(rg.l.G(rg.l.B(new h1.g0(v5VarP.k())), new r(16)));
                        size = wf.m.f0(listK).size();
                        size2 = listK.size();
                        collectionH = listK;
                        if (size != size2) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    r56 = v5VarP;
                    throw th2;
                }
            } else {
                str = "jars";
                try {
                    if (v5VarP.X() <= 65536) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    List listK2 = rg.l.K(rg.l.G(rg.l.B(new h1.g0(v5VarP.k())), new r(16)));
                    size = wf.m.f0(listK2).size();
                    size2 = listK2.size();
                    collectionH = listK2;
                    if (size != size2) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z8 = v5VarP;
                    th2 = th;
                    r56 = z8;
                    try {
                        throw th2;
                    } catch (Throwable th6) {
                        v6.a.e(r56, th2);
                        throw th6;
                    }
                }
            }
            if (!z2) {
                if (collectionH.contains("META-INF/jarjar/metadata.json")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (collectionH.contains("META-INF/mods.toml") || collectionH.contains("META-INF/neoforge.mods.toml")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            if (!z2 || i4 <= 0 || collectionH.contains("fabric.mod.json")) {
                if (i4 > 0) {
                    if (file2.length() > (z2 ? 33554432L : 16777216L)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                String str5 = new String(I(v5VarP), sg.a.f32172a);
                a6 a6VarC = x5.c(str5);
                if (a6VarC == null) {
                    throw new IllegalStateException("Unrecognized Fabric descriptor");
                }
                Set set = a6VarC.f3206a;
                int i11 = a6VarC.f3209d;
                Set<String> set2 = a6VarC.f3207b;
                JSONObject jSONObjectA = y3.a(str5);
                boolean z12 = z8 != 0 || a6VarC.f3208c.equals("client");
                Collection collection = collectionH;
                wf.r.Y(set2, linkedHashSet);
                if (z12) {
                    String string2 = jSONObjectA.getString("id");
                    linkedHashSet2.add(string2);
                    Object objOpt = jSONObjectA.opt("version");
                    String str6 = objOpt instanceof String ? (String) objOpt : null;
                    if (str6 != null && 1 <= (length2 = str6.length()) && length2 < 257) {
                        Object linkedHashSet6 = linkedHashMap.get(string2);
                        if (linkedHashSet6 == null) {
                            linkedHashSet6 = new LinkedHashSet();
                            linkedHashMap.put(string2, linkedHashSet6);
                        }
                        ((Set) linkedHashSet6).add(str6);
                    }
                } else {
                    wf.r.Y(set2, linkedHashSet3);
                    wf.r.Y(set, linkedHashSet4);
                    Object objOpt2 = jSONObjectA.opt("version");
                    String str7 = objOpt2 instanceof String ? (String) objOpt2 : null;
                    if (str7 != null && 1 <= (length = str7.length()) && length < 257) {
                        for (String str8 : set2) {
                            Object linkedHashSet7 = linkedHashMap2.get(str8);
                            if (linkedHashSet7 == null) {
                                linkedHashSet7 = new LinkedHashSet();
                                linkedHashMap2.put(str8, linkedHashSet7);
                            }
                            ((Set) linkedHashSet7).add(str7);
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(a6VarC.f3210e);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("java")) {
                        Object obj2 = jSONObjectOptJSONObject.get("java");
                        if (obj2 instanceof String) {
                            listE2 = th.E(obj2);
                        } else {
                            if (!(obj2 instanceof JSONArray)) {
                                throw new IllegalStateException("Invalid Java dependency");
                            }
                            pg.g gVarL = l3.L(0, ((JSONArray) obj2).length());
                            ArrayList arrayList3 = new ArrayList(wf.n.T(gVarL, 10));
                            pg.f it = gVarL.iterator();
                            while (it.f29952c) {
                                arrayList3.add(((JSONArray) obj2).getString(it.nextInt()));
                            }
                            listE2 = arrayList3;
                        }
                        int size3 = listE2.size();
                        if (1 <= size3 && size3 < 17) {
                            if (!listE2.isEmpty()) {
                                Iterator it2 = listE2.iterator();
                                while (it2.hasNext()) {
                                    int length4 = ((String) it2.next()).length();
                                    if (1 > length4 || length4 >= 257) {
                                    }
                                }
                            }
                            arrayList.add(listE2);
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Iterator it3 = set.iterator();
                    while (it3.hasNext()) {
                        String str9 = (String) it3.next();
                        kotlin.jvm.internal.m.c(jSONObjectOptJSONObject);
                        Object obj3 = jSONObjectOptJSONObject.get(str9);
                        if (i11 != 1) {
                            linkedHashSet5.add(str9);
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                            it3 = it3;
                        } else {
                            if (obj3 instanceof String) {
                                listE = th.E(obj3);
                            } else {
                                kotlin.jvm.internal.m.d(obj3, "null cannot be cast to non-null type org.json.JSONArray");
                                pg.g gVarL2 = l3.L(0, ((JSONArray) obj3).length());
                                ArrayList arrayList4 = new ArrayList(wf.n.T(gVarL2, 10));
                                pg.f it4 = gVarL2.iterator();
                                while (it4.f29952c) {
                                    arrayList4.add(((JSONArray) obj3).getString(it4.nextInt()));
                                }
                                listE = arrayList4;
                            }
                            Object arrayList5 = linkedHashMap5.get(str9);
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                                linkedHashMap5.put(str9, arrayList5);
                            }
                            ((List) arrayList5).add(listE);
                        }
                        if (i11 != 1) {
                            z10 = false;
                        } else {
                            if (!kotlin.jvm.internal.m.a(obj3, "*")) {
                                if (obj3 instanceof JSONArray) {
                                    Iterable iterableL = l3.L(0, ((JSONArray) obj3).length());
                                    if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                                        pg.f it5 = iterableL.iterator();
                                        while (true) {
                                            if (it5.f29952c) {
                                                if (kotlin.jvm.internal.m.a(((JSONArray) obj3).opt(it5.nextInt()), "*")) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z10 = false;
                            }
                            z10 = true;
                        }
                        Boolean bool = (Boolean) linkedHashMap6.get(str9);
                        linkedHashMap6.put(str9, Boolean.valueOf((bool != null ? bool.booleanValue() : true) && z10));
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                        it3 = it3;
                    }
                }
                LinkedHashSet linkedHashSet8 = linkedHashSet5;
                if (i11 == 1) {
                    String str10 = str;
                    if (jSONObjectA.has(str10)) {
                        jSONArray = jSONObjectA.getJSONArray(str10);
                    } else {
                        jSONArray = new JSONArray();
                    }
                } else {
                    jSONArray = new JSONArray();
                }
                if (!(jSONArray.length() <= 128)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                pg.g gVarL3 = l3.L(0, jSONArray.length());
                ArrayList arrayList6 = new ArrayList(wf.n.T(gVarL3, 10));
                pg.f it6 = gVarL3.iterator();
                while (true) {
                    String str11 = ".jar";
                    if (!it6.f29952c) {
                        if (!(wf.m.f0(arrayList6).size() == arrayList6.size())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : collection) {
                            if (sg.r.P((String) obj4, ".jar", true)) {
                                arrayList7.add(obj4);
                            }
                        }
                        if (!wf.m.S0(arrayList7).equals(wf.m.S0(arrayList6))) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        int size4 = arrayList6.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            i12++;
                            String str12 = (String) arrayList6.get(i12);
                            ZipEntry zipEntryI = v5VarP.I(str12);
                            if (zipEntryI == null) {
                                throw new IllegalStateException("Missing nested JAR");
                            }
                            if (zipEntryI.isDirectory()) {
                                z11 = false;
                            } else {
                                long j11 = z2 ? 33554432L : 16777216L;
                                long size5 = zipEntryI.getSize();
                                if (1 <= size5 && size5 <= j11) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                            if (!z11) {
                                throw new IllegalArgumentException(str3);
                            }
                            int i13 = i4 + 1;
                            if (!(i13 <= 8)) {
                                throw new IllegalArgumentException(str3);
                            }
                            if (zuVar != null) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(i13);
                                sb2.append('/');
                                zuVar2 = zuVar;
                                sb2.append(k(file2, str12, zipEntryI, z12, zuVar2));
                                string = sb2.toString();
                            } else {
                                zuVar2 = zuVar;
                                string = null;
                            }
                            if (zuVar2 == null || string == null || !((Set) zuVar2.f15778a).contains(string)) {
                                long size6 = b0Var.f26124a + zipEntryI.getSize();
                                b0Var.f26124a = size6;
                                if (!(size6 <= j10)) {
                                    throw new IllegalArgumentException(str3);
                                }
                                File fileCreateTempFile = File.createTempFile("nested-descriptor-", str11, file.getParentFile());
                                try {
                                    CRC32 crc32 = new CRC32();
                                    String str13 = string;
                                    InputStream inputStreamQ = v5VarP.Q(zipEntryI);
                                    ArrayList arrayList8 = arrayList6;
                                    try {
                                        kotlin.jvm.internal.m.c(fileCreateTempFile);
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                        try {
                                            byte[] bArr = new byte[65536];
                                            long j12 = 0;
                                            while (true) {
                                                int i14 = inputStreamQ.read(bArr);
                                                if (i14 < 0) {
                                                    String str14 = str11;
                                                    int i15 = i13;
                                                    fileOutputStream.close();
                                                    inputStreamQ.close();
                                                    if (!(j12 == zipEntryI.getSize() && crc32.getValue() == zipEntryI.getCrc())) {
                                                        throw new IllegalArgumentException(str3);
                                                    }
                                                    int i16 = size4;
                                                    String str15 = str3;
                                                    LinkedHashSet linkedHashSet9 = linkedHashSet8;
                                                    boolean z13 = z12;
                                                    zu zuVar3 = zuVar2;
                                                    v5 v5Var = v5VarP;
                                                    fileCreateTempFile = fileCreateTempFile;
                                                    try {
                                                        J(a0Var, z2, linkedHashSet, linkedHashSet2, linkedHashMap, linkedHashSet3, linkedHashSet4, linkedHashMap2, arrayList, linkedHashSet9, linkedHashMap5, linkedHashMap6, zuVar3, b0Var, j10, file, fileCreateTempFile, i15, z13);
                                                        if (str13 != null) {
                                                            kotlin.jvm.internal.m.c(zuVar3);
                                                            Set set3 = (Set) zuVar3.f15778a;
                                                            if (!(set3.size() < 4096)) {
                                                                throw new IllegalArgumentException(str15);
                                                            }
                                                            set3.add(str13);
                                                        }
                                                        fileCreateTempFile.delete();
                                                        linkedHashSet8 = linkedHashSet5;
                                                        linkedHashMap5 = linkedHashMap3;
                                                        linkedHashMap6 = linkedHashMap4;
                                                        v5VarP = v5Var;
                                                        str3 = str15;
                                                        z12 = z13;
                                                        arrayList6 = arrayList8;
                                                        size4 = i16;
                                                        str11 = str14;
                                                        break;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        fileCreateTempFile.delete();
                                                        throw th;
                                                    }
                                                }
                                                String str16 = str11;
                                                int i17 = i13;
                                                j12 += (long) i14;
                                                try {
                                                    if (!(j12 <= zipEntryI.getSize() && j12 <= 33554432)) {
                                                        throw new IllegalArgumentException(str3);
                                                    }
                                                    crc32.update(bArr, 0, i14);
                                                    fileOutputStream.write(bArr, 0, i14);
                                                    str11 = str16;
                                                    i13 = i17;
                                                } catch (Throwable th8) {
                                                    th3 = th8;
                                                    try {
                                                        throw th3;
                                                    } catch (Throwable th9) {
                                                        try {
                                                            v6.a.e(fileOutputStream, th3);
                                                            throw th9;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                        }
                                                    }
                                                }
                                                Throwable th11 = th;
                                                try {
                                                    throw th11;
                                                } catch (Throwable th12) {
                                                    v6.a.e(inputStreamQ, th11);
                                                    throw th12;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th3 = th13;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        fileCreateTempFile = fileCreateTempFile;
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    fileCreateTempFile = fileCreateTempFile;
                                }
                            } else {
                                size4 = size4;
                            }
                        }
                        break;
                    }
                    String string3 = jSONArray.getJSONObject(it6.nextInt()).getString("file");
                    kotlin.jvm.internal.m.e(string3, "getString(...)");
                    sj.p(string3);
                    if (!sg.r.P(string3, ".jar", true)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    arrayList6.add(string3);
                }
            }
            v5VarP.close();
        } catch (Throwable th16) {
            th = th16;
        }
    }

    public static String K(String str) {
        Locale locale = Locale.ROOT;
        return x8.b.c(locale, "ROOT", str, locale, "toLowerCase(...)");
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x022d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0285  */
    public static ArrayList L(String text, String minecraft, String loader) throws JSONException {
        int i4;
        boolean z2;
        int i10;
        boolean z8;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loader, "loader");
        if (!w(minecraft, loader)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONObject jSONObject = new JSONObject(text);
        if (!kotlin.jvm.internal.m.a(jSONObject.getString("id"), "quilt-loader-" + loader + '-' + minecraft) || !kotlin.jvm.internal.m.a(jSONObject.getString("inheritsFrom"), minecraft)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!kotlin.jvm.internal.m.a(jSONObject.getString("mainClass"), "org.quiltmc.loader.impl.launch.knot.KnotServer") || !kotlin.jvm.internal.m.a(jSONObject.getString("launcherMainClass"), "org.quiltmc.loader.impl.launch.server.QuiltServerLauncher")) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("arguments");
        Iterator<String> itKeys = jSONObject2.keys();
        kotlin.jvm.internal.m.e(itKeys, "keys(...)");
        if (!rg.l.L(rg.l.B(itKeys)).equals(hj.r("game")) || jSONObject2.getJSONArray("game").length() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONArray jSONArray = jSONObject.getJSONArray("libraries");
        int length = jSONArray.length();
        boolean z14 = true;
        if (1 > length || length >= 65) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(it.nextInt());
            String string = jSONObject3.getString(MediationMetaData.KEY_NAME);
            kotlin.jvm.internal.m.c(string);
            List<String> listG0 = sg.k.G0(string, new char[]{':'}, 6);
            if (listG0.size() == 3) {
                if (!listG0.isEmpty()) {
                    for (String str : listG0) {
                        if (x8.b.g("[A-Za-z0-9_.+-]+", "compile(...)", str, "input", str)) {
                        }
                    }
                }
                String string2 = jSONObject3.getString("url");
                if (!wf.l.W(new String[]{"https://maven.fabricmc.net/", "https://maven.quiltmc.org/repository/release/"}).contains(string2)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(sg.r.U((String) listG0.get(0), '.', '/'));
                sb2.append('/');
                sb2.append((String) listG0.get(1));
                sb2.append('/');
                sb2.append((String) listG0.get(2));
                sb2.append('/');
                sb2.append((String) listG0.get(1));
                sb2.append('-');
                String strN = l.c.n(sb2, (String) listG0.get(2), ".jar");
                String strH = l.c.h("libraries/", strN);
                w8 w8Var = w8.f5168a;
                arrayList.add(new kf(string, strH, w8.a(string2 + strN)));
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            arrayList2.add(((kf) obj).f4164b);
        }
        if (wf.m.f0(arrayList2).size() != arrayList.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (arrayList.isEmpty()) {
            i4 = 0;
        } else {
            int size2 = arrayList.size();
            i4 = 0;
            int i14 = 0;
            while (i14 < size2) {
                Object obj2 = arrayList.get(i14);
                i14++;
                if (sg.r.Y(((kf) obj2).f4163a, "org.quiltmc:quilt-loader:", false) && (i4 = i4 + 1) < 0) {
                    th.M();
                    throw null;
                }
            }
        }
        if (i4 != 1) {
            z2 = false;
        } else {
            if (arrayList.isEmpty()) {
                z13 = false;
                break;
            }
            int size3 = arrayList.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size3) {
                    z13 = false;
                    break;
                }
                Object obj3 = arrayList.get(i15);
                i15++;
                if (((kf) obj3).f4163a.equals("org.quiltmc:quilt-loader:".concat(loader))) {
                    z13 = true;
                    break;
                }
            }
            if (z13) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (arrayList.isEmpty()) {
            i10 = 0;
        } else {
            int size4 = arrayList.size();
            i10 = 0;
            int i16 = 0;
            while (i16 < size4) {
                Object obj4 = arrayList.get(i16);
                i16++;
                if (sg.r.Y(((kf) obj4).f4163a, "org.quiltmc:hashed:", false) && (i10 = i10 + 1) < 0) {
                    th.M();
                    throw null;
                }
            }
        }
        if (i10 != 1) {
            z8 = false;
        } else {
            if (arrayList.isEmpty()) {
                z12 = false;
                break;
            }
            int size5 = arrayList.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size5) {
                    z12 = false;
                    break;
                }
                Object obj5 = arrayList.get(i17);
                i17++;
                if (((kf) obj5).f4163a.equals("org.quiltmc:hashed:".concat(minecraft))) {
                    z12 = true;
                    break;
                }
            }
            if (z12) {
                z8 = true;
            } else {
                z8 = false;
            }
        }
        if (!z8) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (arrayList.isEmpty()) {
            i11 = 0;
        } else {
            int size6 = arrayList.size();
            i11 = 0;
            int i18 = 0;
            while (i18 < size6) {
                Object obj6 = arrayList.get(i18);
                i18++;
                if (sg.r.Y(((kf) obj6).f4163a, "net.fabricmc:intermediary:", false) && (i11 = i11 + 1) < 0) {
                    th.M();
                    throw null;
                }
            }
        }
        if (i11 != 1) {
            z10 = false;
        } else {
            if (arrayList.isEmpty()) {
                z11 = false;
                break;
            }
            int size7 = arrayList.size();
            int i19 = 0;
            while (true) {
                if (i19 >= size7) {
                    z11 = false;
                    break;
                }
                Object obj7 = arrayList.get(i19);
                i19++;
                if (((kf) obj7).f4163a.equals("net.fabricmc:intermediary:".concat(minecraft))) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!arrayList.isEmpty()) {
            int size8 = arrayList.size();
            int i20 = 0;
            while (i20 < size8) {
                Object obj8 = arrayList.get(i20);
                i20++;
                if (sg.r.Y(((kf) obj8).f4163a, "net.fabricmc:fabric-loader:", false)) {
                    z14 = false;
                    break;
                }
            }
        }
        if (!z14) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        boolean zEquals = loader.equals("0.20.0-beta.4");
        String str2 = zEquals ? "0.8.6" : "0.10.1";
        String str3 = zEquals ? "1.1.0-beta.2" : "1.2.0";
        String str4 = zEquals ? "9.5" : "9.6";
        Set setW = wf.l.W(new String[]{"net.fabricmc:tiny-mappings-parser:0.3.0+build.17", "net.fabricmc:sponge-mixin:0.12.5+mixin.0.8.5", "net.fabricmc:tiny-remapper:".concat(str2), "net.fabricmc:access-widener:2.1.0", "org.quiltmc:quilt-json5:1.0.4+final", "org.quiltmc:quilt-config:".concat(str3), "org.quiltmc:quilt-loader:".concat(loader), "org.quiltmc:hashed:".concat(minecraft), "net.fabricmc:intermediary:".concat(minecraft)});
        List listF = th.F("asm", "asm-analysis", "asm-commons", "asm-tree", "asm-util");
        ArrayList arrayList3 = new ArrayList(wf.n.T(listF, 10));
        Iterator it2 = listF.iterator();
        while (it2.hasNext()) {
            arrayList3.add("org.ow2.asm:" + ((String) it2.next()) + ':' + str4);
        }
        LinkedHashSet linkedHashSetH = wf.d0.H(setW, arrayList3);
        ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList, 10));
        int size9 = arrayList.size();
        while (i12 < size9) {
            Object obj9 = arrayList.get(i12);
            i12++;
            arrayList4.add(((kf) obj9).f4163a);
        }
        if (wf.m.S0(arrayList4).equals(linkedHashSetH)) {
            return arrayList;
        }
        throw new IllegalArgumentException("Quilt server library generation changed.");
    }

    public static void M(File file, String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (file.isDirectory()) {
            String name = file.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            if (e(name, serverId)) {
                File[] fileArrListFiles = parentFile.listFiles();
                int i4 = 0;
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && a4.a.z(file2, "getName(...)", ".mchost-auto", false)) {
                        arrayList.add(file2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    String name2 = ((File) obj).getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    Long lY0 = y0(parentFile, sg.k.C0(name2, ".mchost-auto"), serverId);
                    if (lY0 != null) {
                        arrayList2.add(lY0);
                    }
                }
                Long l10 = (Long) wf.m.v0(arrayList2);
                long jLongValue = l10 != null ? l10.longValue() : 0L;
                String name3 = file.getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                hg.l.H(N(parentFile, name3), serverId + '\n' + (jLongValue + 1) + '\n');
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static File N(File file, String str) {
        return new File(file, str.concat(".mchost-auto"));
    }

    public static String O(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbP = l.c.p(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbP.append(cCharAt);
            }
        }
        return sbP.toString();
    }

    public static ArrayList P(String str) {
        if (!x8.b.g("[0-9]+(\\.[0-9]+)*", "compile(...)", str, "input", str)) {
            return null;
        }
        List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 == null) {
                return null;
            }
            arrayList.add(numA0);
        }
        return arrayList;
    }

    public static boolean Q(File file, int i4) {
        File[] fileArrListFiles;
        Path path = file.toPath();
        if (i4 <= 16 && !Files.isSymbolicLink(path) && Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS) && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length <= 256) {
            for (File file2 : fileArrListFiles) {
                kotlin.jvm.internal.m.c(file2);
                if (Q(file2, 1 + i4)) {
                }
            }
            return true;
        }
        return false;
    }

    public static vk R(xe.g gVar) {
        Integer num;
        xe.k kVar = gVar.f35958e;
        String str = gVar.B;
        Integer num2 = gVar.C;
        if (kVar != xe.k.f35995a || gVar.E != null || !kotlin.jvm.internal.m.a(gVar.f35978z, "READY")) {
            throw new IllegalArgumentException("Checkpoints require a ready managed Paper server.");
        }
        String str2 = gVar.f35973u;
        if (str2 == null || (num = gVar.A) == null || num2 == null || str == null) {
            throw new IllegalArgumentException("This server has no recorded Paper build. Automatic checkpoints are unavailable.");
        }
        vk vkVar = new vk(num.intValue(), num2.intValue(), gVar.f35954a, str2, str);
        vkVar.a();
        return vkVar;
    }

    public static void S(File file, String hash) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(hash, "hash");
        if (file.isFile()) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i4 = bufferedInputStream.read(bArr);
                    if (i4 < 0) {
                        break;
                    } else {
                        messageDigest.update(bArr, 0, i4);
                    }
                }
                bufferedInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                if (sg.r.R(wf.l.N(bArrDigest, "", new ab(24), 30), hash)) {
                    return;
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
        throw new be("A managed plugin was removed or changed outside McHost. Restore it before managing it.", null);
    }

    public static w2 T(h0 f10) {
        kotlin.jvm.internal.m.f(f10, "f");
        long j10 = f10.f3832b;
        long j11 = f10.f3831a;
        Long l10 = f10.f3840k;
        boolean z2 = f10.f3841l;
        boolean z8 = f10.f3842m;
        long j12 = f10.f3836f;
        String str = f10.f3837g;
        Map mapK0 = str != null ? wf.a0.k0(new vf.g(1, str)) : null;
        if (mapK0 == null) {
            mapK0 = wf.u.f35061a;
        }
        return new w2(j10, j11, l10, z2, z8, j12, mapK0, f10.f3838h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object V(Map map, ob obVar, kg.e eVar, JSONObject jSONObject, cg.c cVar) throws JSONException, sc {
        qb qbVar;
        String string;
        jb jbVarA;
        Object objInvoke;
        Map map2 = map;
        if (cVar instanceof qb) {
            qbVar = (qb) cVar;
            int i4 = qbVar.f4700e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                qbVar.f4700e = i4 - Integer.MIN_VALUE;
            } else {
                qbVar = new qb(cVar);
            }
        } else {
            qbVar = new qb(cVar);
        }
        Object obj = qbVar.f4699d;
        Object obj2 = bg.a.f2840a;
        int i10 = qbVar.f4700e;
        wf.u uVar = wf.u.f35061a;
        if (i10 == 0) {
            n5.y(obj);
            string = jSONObject.getString("path");
            hk hkVar = (hk) map2.get(string);
            if (hkVar != null) {
                return hkVar;
            }
            if (map2.size() >= 8) {
                throw new sc("INVALID_MANIFEST", "Too many artifacts need additional inspection.", uVar);
            }
            ArrayList arrayList = obVar.f4511e;
            int size = arrayList.size();
            boolean z2 = false;
            Object obj3 = null;
            int i11 = 0;
            while (i11 < size) {
                Object obj4 = arrayList.get(i11);
                i11++;
                if (((jb) obj4).f4056a.equals(string)) {
                    if (z2) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    z2 = true;
                    obj3 = obj4;
                }
            }
            if (!z2) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            jbVarA = jb.a((jb) obj3, jSONObject.getLong("fileSize"), 61);
            qbVar.f4696a = map2;
            qbVar.f4697b = string;
            qbVar.f4698c = jbVarA;
            qbVar.f4700e = 1;
            objInvoke = eVar.invoke(jbVarA, qbVar);
            if (objInvoke == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jb jbVar = qbVar.f4698c;
            String str = qbVar.f4697b;
            Map map3 = qbVar.f4696a;
            n5.y(obj);
            jbVarA = jbVar;
            map2 = map3;
            objInvoke = obj;
            string = str;
        }
        hk hkVar2 = (hk) objInvoke;
        if (hkVar2 == null) {
            return null;
        }
        long j10 = hkVar2.f3917a;
        if (1 <= j10 && j10 < 16777217) {
            long j11 = jbVarA.f4057b;
            if (j11 <= 0 || j10 == j11) {
                map2.put(string, hkVar2);
                return hkVar2;
            }
        }
        throw new sc("INVALID_MANIFEST", "Invalid inspected artifact size.", uVar);
    }

    public static final String W(String str, JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("env");
        return (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString(str)) == null) ? "required" : strOptString;
    }

    public static LinkedHashMap X(hk hkVar) {
        Set set = hkVar.f3921e;
        Map map = hkVar.D;
        w3 w3Var = hkVar.f3934s;
        if (w3Var == null) {
            return null;
        }
        String str = w3Var.f5150a;
        if (!hkVar.f3923g || !str.equals("fabric-api") || !wf.l.W(new String[]{"*", "server"}).contains(w3Var.f5152c) || !kotlin.jvm.internal.m.a(map.keySet(), set) || !kotlin.jvm.internal.m.a(map.get(str), hj.r(w3Var.f5151b))) {
            return null;
        }
        Set set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (wf.l.W(new String[]{"minecraft", "java", "fabricloader"}).contains((String) it.next())) {
                    return null;
                }
            }
        }
        Collection<Set> collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (Set set3 : collectionValues) {
                if (set3.size() != 1) {
                    return null;
                }
                Set set4 = set3;
                if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                    Iterator it2 = set4.iterator();
                    while (it2.hasNext()) {
                        int length = ((String) it2.next()).length();
                        if (1 > length || length >= 129) {
                            return null;
                        }
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(wf.a0.j0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), wf.m.S0((Iterable) entry.getValue()));
        }
        return linkedHashMap;
    }

    public static void Z(File file) {
        Path path = file.toPath();
        if (Files.isSymbolicLink(path) || !Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
            throw new IllegalStateException("Restore destination must be empty");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IllegalStateException("Restore destination must be empty");
        }
        if (fileArrListFiles.length <= 256) {
            for (File file2 : fileArrListFiles) {
                kotlin.jvm.internal.m.c(file2);
                if (Q(file2, 1)) {
                }
            }
            for (File file3 : fileArrListFiles) {
                g0(file3);
            }
            String[] list = file.list();
            if (list == null || list.length != 0) {
                throw new IllegalStateException("Restore destination must be empty");
            }
            return;
        }
        throw new IllegalStateException("Restore destination must be empty");
    }

    public static boolean a(String version, String predicate) {
        int length;
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(predicate, "predicate");
        int length2 = version.length();
        if (1 > length2 || length2 >= 257 || 1 > (length = predicate.length()) || length >= 1025) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("[0-9]+\\.[0-9]+\\.[0-9]+(?:\\+[A-Za-z0-9._-]+)?");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        Pattern patternCompile2 = Pattern.compile("[0-9]+\\.[0-9]+\\.[0-9]+(?:-[A-Za-z0-9]+(?:[._-][A-Za-z0-9]+)*)?(?:\\+[A-Za-z0-9._-]+)?");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        if (predicate.equals("*")) {
            return patternCompile2.matcher(version).matches();
        }
        if (!patternCompile.matcher(version).matches() || !x8.b.f("(?:>=|=)?[0-9]+\\.[0-9]+\\.[0-9]+(?:\\+[A-Za-z0-9._-]+)?", "compile(...)", predicate)) {
            return false;
        }
        sg.i iVar = ff.f3708a;
        return ff.a(sg.k.P0(version, '+'), sg.k.P0(predicate, '+'));
    }

    public static cc a0(k0 mod) {
        kotlin.jvm.internal.m.f(mod, "mod");
        StringBuilder sb2 = new StringBuilder("CURSEFORGE:");
        long j10 = mod.f4094a;
        sb2.append(j10);
        String string = sb2.toString();
        String str = mod.f4096c;
        String str2 = mod.f4098e;
        String str3 = mod.f4101h;
        String str4 = mod.f4099f;
        u8 u8Var = u8.f4991a;
        String strValueOf = String.valueOf(j10);
        String strValueOf2 = mod.f4097d;
        if (sg.k.s0(strValueOf2)) {
            strValueOf2 = String.valueOf(j10);
        }
        List listE = th.E(new qj(u8Var, strValueOf, strValueOf2));
        List list = mod.f4104l;
        List list2 = mod.f4105m;
        Map mapK0 = wf.a0.k0(new vf.g(u8Var, Long.valueOf(mod.f4102i)));
        String str5 = mod.f4100g;
        boolean z2 = mod.j;
        String str6 = mod.f4106n;
        long j11 = mod.f4103k;
        Long lValueOf = Long.valueOf(j11);
        if (j11 <= 0) {
            lValueOf = null;
        }
        return new cc(string, str, str2, str3, str4, listE, list, list2, mapK0, str5, z2, str6, lValueOf != null ? String.valueOf(lValueOf.longValue()) : null, 512);
    }

    public static boolean b(String version, String str) {
        int length;
        String predicate = str;
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(predicate, "predicate");
        int length2 = version.length();
        if (1 <= length2 && length2 < 129 && 1 <= (length = predicate.length()) && length < 129 && x8.b.f("[0-9]+(?:\\.[0-9]+){0,2}(?:\\+[A-Za-z0-9._-]+)?", "compile(...)", version)) {
            List listG0 = sg.k.G0(sg.k.P0(version, '+'), new char[]{'.'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (sg.r.a0((String) it.next()) == null) {
                    }
                }
            }
            int size = 3 - listG0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add("0");
            }
            String strS0 = wf.m.s0(wf.m.A0(arrayList, listG0), ".", null, null, null, 62);
            if (predicate.equals("*")) {
                return true;
            }
            Pattern patternCompile = Pattern.compile("(>=|=)?([0-9]+(?:\\.[0-9]+){0,2})(?:\\+[A-Za-z0-9._-]+)?");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(predicate);
            kotlin.jvm.internal.m.e(matcher, "matcher(...)");
            sg.g gVar = !matcher.matches() ? null : new sg.g(matcher, predicate);
            if (gVar != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) ((sg.f) gVar.a()).get(1));
                List listG1 = sg.k.G0((CharSequence) ((sg.f) gVar.a()).get(2), new char[]{'.'}, 6);
                int size2 = 3 - listG1.size();
                ArrayList arrayList2 = new ArrayList(size2);
                for (int i10 = 0; i10 < size2; i10++) {
                    arrayList2.add("0");
                }
                sb2.append(wf.m.s0(wf.m.A0(arrayList2, listG1), ".", null, null, null, 62));
                predicate = sb2.toString();
            }
            return a(strS0, predicate);
        }
        return false;
    }

    public static final void c(File file, File file2) throws IOException {
        Files.move(file.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE);
    }

    public static void c0(File root, String str) {
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = root.listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (e(name, str)) {
                    arrayList.add(file);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            File file2 = (File) obj;
            String name2 = file2.getName();
            kotlin.jvm.internal.m.e(name2, "getName(...)");
            Long lY0 = y0(root, name2, str);
            vf.g gVar = lY0 != null ? new vf.g(file2, Long.valueOf(lY0.longValue())) : null;
            if (gVar != null) {
                arrayList2.add(gVar);
            }
        }
        List listG0 = wf.m.g0(3, wf.m.H0(arrayList2, new b(0)));
        ArrayList arrayList3 = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            arrayList3.add((File) ((vf.g) it.next()).f34445a);
        }
        int size2 = arrayList3.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList3.get(i11);
            i11++;
            File file3 = (File) obj2;
            File file4 = new File(root, "." + file3.getName() + '.' + UUID.randomUUID() + ".del");
            if (file3.renameTo(file4)) {
                String name3 = file3.getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                N(root, name3).delete();
                hg.l.u(file4);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (File file5 : fileArrListFiles) {
            if (file5.isFile() && a4.a.z(file5, "getName(...)", ".mchost-auto", false)) {
                String name4 = file5.getName();
                kotlin.jvm.internal.m.e(name4, "getName(...)");
                if (e(sg.k.C0(name4, ".mchost-auto"), str)) {
                    String name5 = file5.getName();
                    kotlin.jvm.internal.m.e(name5, "getName(...)");
                    if (!new File(root, sg.k.C0(name5, ".mchost-auto")).exists()) {
                        arrayList4.add(file5);
                    }
                }
            }
        }
        int size3 = arrayList4.size();
        while (i4 < size3) {
            Object obj3 = arrayList4.get(i4);
            i4++;
            ((File) obj3).delete();
        }
    }

    public static final int d(jb jbVar, String str) {
        Character chL0;
        String str2 = jbVar.f4056a;
        String strO = O(sg.k.C0(sg.k.M0('/', str2, str2), ".jar"));
        String strO2 = O(str);
        return (kotlin.jvm.internal.m.a(strO, strO2) || (sg.r.Y(strO, strO2, false) && (chL0 = sg.k.l0(sg.k.g0(strO2.length(), strO))) != null && Character.isDigit(chL0.charValue()))) ? 0 : 1;
    }

    public static List d0(hk hkVar, String str) {
        Map map;
        String str2;
        Map map2 = hkVar.E;
        if (map2 != null) {
            return (List) map2.get(str);
        }
        w3 w3Var = hkVar.f3934s;
        if (w3Var == null || (map = w3Var.f5153d) == null || (str2 = (String) map.get(str)) == null) {
            return null;
        }
        return th.E(th.E(str2));
    }

    public static boolean e(String str, String str2) {
        String literal = str2 + '_';
        kotlin.jvm.internal.m.f(literal, "literal");
        String strQuote = Pattern.quote(literal);
        kotlin.jvm.internal.m.e(strQuote, "quote(...)");
        String pattern = strQuote.concat("[0-9]{8}_[0-9]{6}");
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        return patternCompile.matcher(str).matches();
    }

    public static String e0(JarFile jarFile, String name, int i4) throws IOException {
        kotlin.jvm.internal.m.f(name, "name");
        JarEntry jarEntry = jarFile.getJarEntry(name);
        wf.u uVar = wf.u.f35061a;
        if (jarEntry == null) {
            throw new sc("UNSUPPORTED", "Required metadata missing: ".concat(name), uVar);
        }
        long j10 = i4;
        long size = jarEntry.getSize();
        if (1 > size || size > j10) {
            throw new sc("UNSUPPORTED", "Invalid metadata size: ".concat(name), uVar);
        }
        InputStream inputStream = jarFile.getInputStream(jarEntry);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 < 0) {
                    String string = byteArrayOutputStream.toString("UTF-8");
                    inputStream.close();
                    kotlin.jvm.internal.m.e(string, "use(...)");
                    return string;
                }
                if (byteArrayOutputStream.size() + i10 > i4) {
                    throw new sc("ARCHIVE_LIMIT", "Expanded metadata exceeds limit.", uVar);
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(inputStream, th2);
                throw th3;
            }
        }
    }

    public static boolean f(String str, String str2) {
        if (kotlin.jvm.internal.m.a(str, "1.18.2")) {
            return str2 == null || str2.equals("0.20.0-beta.4");
        }
        return false;
    }

    public static String f0(JarFile jarFile, String str) {
        return e0(jarFile, str, str.equals("META-INF/MANIFEST.MF") ? 4194304 : 65536);
    }

    public static void g(File serverPack, File server) {
        kotlin.jvm.internal.m.f(serverPack, "serverPack");
        kotlin.jvm.internal.m.f(server, "server");
        File fileY = y(serverPack);
        for (String str : v2.f5055i) {
            l(new File(fileY, str), new File(server, str));
        }
    }

    public static void g0(File file) {
        Path path = file.toPath();
        if (Files.isSymbolicLink(path) || !Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                g0(file2);
            }
        }
        file.delete();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    public static String h(String text, String algorithm) {
        int i4;
        String lowerCase;
        Pattern patternCompile;
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(algorithm, "algorithm");
        int iHashCode = algorithm.hashCode();
        if (iHashCode == -1523887726) {
            if (algorithm.equals("SHA-256")) {
                i4 = 64;
                lowerCase = sg.k.V0(text).toString().toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                String pattern = "[0-9a-f]{" + i4 + '}';
                kotlin.jvm.internal.m.f(pattern, "pattern");
                patternCompile = Pattern.compile(pattern);
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (patternCompile.matcher(lowerCase).matches()) {
                    return lowerCase;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalStateException("Unsupported hash");
        }
        if (iHashCode == -1523884971) {
            if (algorithm.equals("SHA-512")) {
                i4 = 128;
                lowerCase = sg.k.V0(text).toString().toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                String pattern2 = "[0-9a-f]{" + i4 + '}';
                kotlin.jvm.internal.m.f(pattern2, "pattern");
                patternCompile = Pattern.compile(pattern2);
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (patternCompile.matcher(lowerCase).matches()) {
                    return lowerCase;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalStateException("Unsupported hash");
        }
        if (iHashCode == 78861104 && algorithm.equals(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1)) {
            i4 = 40;
            lowerCase = sg.k.V0(text).toString().toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            String pattern3 = "[0-9a-f]{" + i4 + '}';
            kotlin.jvm.internal.m.f(pattern3, "pattern");
            patternCompile = Pattern.compile(pattern3);
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (patternCompile.matcher(lowerCase).matches()) {
                return lowerCase;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        throw new IllegalStateException("Unsupported hash");
    }

    public static void h0(File root, String serverId) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        StringBuilder sb2 = new StringBuilder("\\.");
        String literal = serverId.concat("_");
        kotlin.jvm.internal.m.f(literal, "literal");
        String strQuote = Pattern.quote(literal);
        kotlin.jvm.internal.m.e(strQuote, "quote(...)");
        sb2.append(strQuote);
        sb2.append("[0-9]{8}_[0-9]{6}\\.[0-9a-f-]{36}\\.(part|del)");
        String pattern = sb2.toString();
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        File[] fileArrListFiles = root.listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                String name = file.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (patternCompile.matcher(name).matches()) {
                    arrayList.add(file);
                }
            }
        }
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            File file2 = (File) obj;
            kotlin.jvm.internal.m.c(file2);
            hg.l.u(file2);
        }
    }

    public static sb i(File file, ob obVar, boolean z2, kg.a aVar) throws NoSuchAlgorithmException, IOException {
        Path path;
        Iterator it;
        String str;
        File extracted = file;
        kotlin.jvm.internal.m.f(extracted, "extracted");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Path path2 = extracted.getCanonicalFile().toPath();
        String str2 = "overrides";
        Iterator it2 = th.F("overrides", "server-overrides").iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            wf.u uVar = wf.u.f35061a;
            if (!zHasNext) {
                String str3 = str2;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = obVar.f4511e;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    jb jbVar = (jb) obj;
                    String str4 = jbVar.f4056a;
                    rb rbVar = (rb) linkedHashMap.get(str4);
                    if (rbVar == null) {
                        Locale locale = Locale.ROOT;
                        if (linkedHashMap2.get(x8.b.c(locale, "ROOT", str4, locale, "toLowerCase(...)")) != null) {
                            throw new sc("PATH_COLLISION", "Manifest/override mod path case differs.", uVar);
                        }
                    }
                    if (rbVar != null) {
                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                        if (jbVar.f4061f.equals("unsupported")) {
                            String str5 = str3;
                            if (kotlin.jvm.internal.m.a(rbVar.f4764c, str5)) {
                                if (!sg.r.R(rbVar.f4762a.f4058c, jbVar.f4058c)) {
                                    throw new sc("CONFLICTING_METADATA", "Generic override replaces an explicitly unsupported server mod.", uVar);
                                }
                                linkedHashSet.add(str4);
                            }
                            str3 = str5;
                            linkedHashMap2 = linkedHashMap3;
                        } else {
                            linkedHashMap2 = linkedHashMap3;
                        }
                    }
                }
                String str6 = str3;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str7 = (String) entry.getKey();
                    rb rbVar2 = (rb) entry.getValue();
                    zf zfVarF = c1.f(rbVar2.f4762a, obVar.b(), (q7) obVar.a().f34445a, (String) obVar.a().f34446b);
                    if (zfVarF != null) {
                        if (!kotlin.jvm.internal.m.a(rbVar2.f4764c, str6)) {
                            throw new sc("CONFLICTING_METADATA", "An explicitly server-provided override is a verified client-only rendering component: " + sg.k.T0(100, sg.k.M0('/', str7, str7)) + '.', uVar);
                        }
                        linkedHashMap4.put(str7, zfVarF);
                        linkedHashSet.add(str7);
                    }
                }
                ArrayList arrayListC = obVar.c(z2);
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayListC.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayListC.get(i10);
                    i10++;
                    if (!linkedHashMap.containsKey(((jb) obj2).f4056a)) {
                        arrayList2.add(obj2);
                    }
                }
                int size3 = arrayList2.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayList2.get(i11);
                    i11++;
                    jb jbVar2 = (jb) obj3;
                    zf zfVarF2 = c1.f(jbVar2, obVar.b(), (q7) obVar.a().f34445a, (String) obVar.a().f34446b);
                    String str8 = jbVar2.f4056a;
                    if (zfVarF2 != null) {
                        linkedHashMap4.put(str8, zfVarF2);
                        linkedHashSet.add(str8);
                    }
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!linkedHashSet.contains((String) entry2.getKey())) {
                        linkedHashMap5.put(entry2.getKey(), entry2.getValue());
                    }
                }
                ArrayList arrayListC2 = obVar.c(z2);
                ArrayList arrayList3 = new ArrayList();
                int size4 = arrayListC2.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj4 = arrayListC2.get(i12);
                    i12++;
                    jb jbVar3 = (jb) obj4;
                    if (!linkedHashMap.containsKey(jbVar3.f4056a) && !linkedHashMap4.containsKey(jbVar3.f4056a)) {
                        arrayList3.add(obj4);
                    }
                }
                Collection collectionValues = linkedHashMap5.values();
                ArrayList arrayList4 = new ArrayList(wf.n.T(collectionValues, 10));
                Iterator it3 = collectionValues.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((rb) it3.next()).f4762a);
                }
                ArrayList arrayListA0 = wf.m.A0(arrayList4, arrayList3);
                int size5 = arrayListA0.size();
                long j10 = 0;
                int i13 = 0;
                while (i13 < size5) {
                    Object obj5 = arrayListA0.get(i13);
                    i13++;
                    j10 += ((jb) obj5).f4057b;
                }
                if (j10 <= 4294967296L) {
                    return new sb(linkedHashMap, arrayListA0, linkedHashSet, linkedHashMap4);
                }
                throw new sc("INVALID_MANIFEST", "Effective server files exceed limit.", uVar);
            }
            String str9 = (String) it2.next();
            File file2 = new File(extracted, str9);
            if (file2.exists()) {
                if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath())) {
                    throw new sc("UNSAFE_PATH", "Unsafe override directory.", uVar);
                }
                hg.h hVar = new hg.h(hg.l.F(file2));
                while (hVar.hasNext()) {
                    File file3 = (File) hVar.next();
                    aVar.invoke();
                    if (Files.isSymbolicLink(file3.toPath()) || !file3.getCanonicalFile().toPath().startsWith(path2)) {
                        throw new sc("UNSAFE_PATH", "Override escapes archive staging.", uVar);
                    }
                    if (file3.isFile()) {
                        String strW = hg.l.w(hg.l.B(file3, file2));
                        sj.p(strW);
                        path = path2;
                        it = it2;
                        if (sg.r.Y(strW, "mods/", false) && sg.r.P(strW, ".jar", true)) {
                            Locale locale2 = Locale.ROOT;
                            String strC = x8.b.c(locale2, "ROOT", strW, locale2, "toLowerCase(...)");
                            String str10 = (String) linkedHashMap2.get(strC);
                            if (str10 != null && (!str10.equals(strW))) {
                                throw new sc("PATH_COLLISION", "Conflicting override mod path case.", uVar);
                            }
                            linkedHashMap2.put(strC, strW);
                            if (linkedHashMap.size() >= 1024 && !linkedHashMap.containsKey(strW)) {
                                throw new sc("INVALID_MANIFEST", "Too many override mods.", uVar);
                            }
                            long length = file3.length();
                            if (1 > length || length >= 1073741825) {
                                throw new sc("INVALID_MANIFEST", "Override mod size exceeds limit.", uVar);
                            }
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
                            MessageDigest messageDigest2 = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3), 8192);
                            try {
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    aVar.invoke();
                                    int i14 = bufferedInputStream.read(bArr);
                                    if (i14 < 0) {
                                        break;
                                    }
                                    String str11 = str2;
                                    messageDigest.update(bArr, 0, i14);
                                    messageDigest2.update(bArr, 0, i14);
                                    str2 = str11;
                                }
                                str = str2;
                                bufferedInputStream.close();
                                long length2 = file3.length();
                                kotlin.jvm.internal.m.c(messageDigest);
                                byte[] bArrDigest = messageDigest.digest();
                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                String strN = wf.l.N(bArrDigest, "", new ab(10), 30);
                                kotlin.jvm.internal.m.c(messageDigest2);
                                byte[] bArrDigest2 = messageDigest2.digest();
                                kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                                linkedHashMap.put(strW, new rb(new jb(strW, length2, strN, wf.l.N(bArrDigest2, "", new ab(10), 30), wf.t.f35060a, "required"), file3, str9));
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    v6.a.e(bufferedInputStream, th2);
                                    throw th3;
                                }
                            }
                        }
                        path2 = path;
                        it2 = it;
                        hVar = hVar;
                        file2 = file2;
                        str2 = str;
                    } else {
                        path = path2;
                        it = it2;
                    }
                    str = str2;
                    hVar = hVar;
                    path2 = path;
                    it2 = it;
                    hVar = hVar;
                    file2 = file2;
                    str2 = str;
                }
            }
            extracted = file;
        }
    }

    public static void i0(File root) {
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = root.listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile() && hg.l.v(file).equalsIgnoreCase("jar")) {
                arrayList.add(file);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((File) obj).delete();
        }
        List listF = th.F(".fabric", "libraries", "versions");
        ArrayList arrayList2 = new ArrayList(wf.n.T(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            arrayList2.add(new File(root, (String) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            if (((File) obj2).exists()) {
                arrayList3.add(obj2);
            }
        }
        int size3 = arrayList3.size();
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            hg.l.u((File) obj3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x003d A[EDGE_INSN: B:124:0x003d->B:120:0x003d BREAK  A[LOOP:9: B:47:0x00e8->B:143:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x012e A[LOOP:11: B:64:0x0128->B:66:0x012e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x017d  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a4 A[LOOP:8: B:90:0x01a2->B:91:0x01a4, LOOP_END] */
    public static boolean j(ArrayList arrayList) {
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        int i4;
        e5 e5Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = ((e5) obj).f3574a;
            Object arrayList5 = linkedHashMap.get(str);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(str, arrayList5);
            }
            ((List) arrayList5).add(obj);
        }
        if (!linkedHashMap.isEmpty()) {
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                List list = (List) ((Map.Entry) it2.next()).getValue();
                ArrayList arrayList6 = new ArrayList(wf.n.T(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(((e5) it3.next()).f3575b);
                }
                List listF0 = wf.m.f0(arrayList6);
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : listF0) {
                    String str2 = (String) obj2;
                    if (!list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        do {
                            if (it4.hasNext()) {
                                e5Var = (e5) it4.next();
                                sg.i iVar = y4.f5329a;
                            }
                        } while (y4.c(str2, e5Var.f3576c));
                    }
                    arrayList7.add(obj2);
                }
                if (!list.isEmpty()) {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((e5) it5.next()).f3577d) {
                                if (listF0.size() == 1) {
                                    if (arrayList7.size() == 1) {
                                        if (list.isEmpty()) {
                                            continue;
                                        } else {
                                            Iterator it6 = list.iterator();
                                            while (it6.hasNext()) {
                                                if (((e5) it6.next()).f3578e != null) {
                                                    if (!list.isEmpty()) {
                                                        Iterator it7 = list.iterator();
                                                        while (it7.hasNext()) {
                                                            String str3 = ((e5) it7.next()).f3578e;
                                                            if (str3 == null || !x8.b.f("[0-9a-f]{128}", "compile(...)", str3)) {
                                                            }
                                                        }
                                                        arrayList2 = new ArrayList(wf.n.T(list, 10));
                                                        it = list.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList2.add(((e5) it.next()).f3578e);
                                                        }
                                                        if (wf.m.f0(arrayList2).size() == 1) {
                                                            break;
                                                            break;
                                                        }
                                                    } else {
                                                        arrayList2 = new ArrayList(wf.n.T(list, 10));
                                                        it = list.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList2.add(((e5) it.next()).f3578e);
                                                        }
                                                        if (wf.m.f0(arrayList2).size() == 1) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return false;
                                }
                                if (arrayList7.size() == 1) {
                                    if (list.isEmpty()) {
                                        arrayList3 = new ArrayList();
                                        for (Object obj3 : list) {
                                            if (kotlin.jvm.internal.m.a(((e5) obj3).f3575b, wf.m.E0(arrayList7))) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                        arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
                                        size = arrayList3.size();
                                        i4 = 0;
                                        while (i4 < size) {
                                            Object obj4 = arrayList3.get(i4);
                                            i4++;
                                            arrayList4.add(((e5) obj4).f3578e);
                                        }
                                        if (wf.m.f0(arrayList4).size() == 1) {
                                        }
                                    } else {
                                        Iterator it8 = list.iterator();
                                        while (it8.hasNext()) {
                                            String str4 = ((e5) it8.next()).f3578e;
                                            if (str4 == null || !x8.b.f("[0-9a-f]{128}", "compile(...)", str4)) {
                                            }
                                        }
                                        arrayList3 = new ArrayList();
                                        while (r0.hasNext()) {
                                            if (kotlin.jvm.internal.m.a(((e5) obj3).f3575b, wf.m.E0(arrayList7))) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                        arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
                                        size = arrayList3.size();
                                        i4 = 0;
                                        while (i4 < size) {
                                            Object obj5 = arrayList3.get(i4);
                                            i4++;
                                            arrayList4.add(((e5) obj5).f3578e);
                                        }
                                        if (wf.m.f0(arrayList4).size() == 1) {
                                        }
                                    }
                                }
                                return false;
                            }
                        }
                    }
                }
                if (arrayList7.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static li j0(xe.g config, File file, File file2, z3 z3Var) throws JSONException, IOException {
        kotlin.jvm.internal.m.f(config, "config");
        li liVarF0 = F0(config, file, z3Var);
        if (file2.exists()) {
            throw new IllegalArgumentException("Restore target already exists");
        }
        sg.i iVar = yk.f5393a;
        yk.g(new File(file, "server"), file2, z3Var);
        Iterator it = th.F("private.path", "connection.key").iterator();
        while (it.hasNext()) {
            File file3 = new File(file2, l.c.h("plugins/McHostBridge/", (String) it.next()));
            if (file3.exists() && !file3.delete()) {
                throw new IllegalStateException("Could not reset the local bridge identity");
            }
        }
        g1.q(file2);
        return liVarF0;
    }

    public static String k(File file, String str, ZipEntry zipEntry, boolean z2, zu zuVar) {
        yh.o0 o0VarK = yh.s0.k();
        o0VarK.f21233e = new ei.a(file);
        yh.s0 s0VarX = o0VarK.x();
        try {
            yh.p0 p0VarI = s0VarX.I(str);
            if (p0VarI == null) {
                throw new IllegalStateException("Missing raw nested entry");
            }
            if (p0VarI.F.f36708c || !wf.l.W(new Integer[]{0, 8}).contains(Integer.valueOf(p0VarI.f36740a))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (p0VarI.f36741b != zipEntry.getSize() || p0VarI.getCompressedSize() != zipEntry.getCompressedSize() || p0VarI.getCrc() != zipEntry.getCrc()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
            ci.c cVarX = s0VarX.X(p0VarI);
            try {
                byte[] bArr = new byte[65536];
                long j10 = 0;
                while (true) {
                    int i4 = cVarX.read(bArr);
                    if (i4 < 0) {
                        cVarX.close();
                        if (j10 != p0VarI.getCompressedSize()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(p0VarI.f36740a);
                        sb2.append('/');
                        sb2.append(p0VarI.f36741b);
                        sb2.append('/');
                        sb2.append(p0VarI.getCrc());
                        sb2.append('/');
                        sb2.append(z2);
                        sb2.append('/');
                        byte[] bArrDigest = messageDigest.digest();
                        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                        sb2.append(wf.l.N(bArrDigest, "", new r(17), 30));
                        String string = sb2.toString();
                        s0VarX.close();
                        return string;
                    }
                    long j11 = i4;
                    j10 += j11;
                    ((e4) zuVar.f15779b).f3573a += j11;
                    if (j10 > p0VarI.getCompressedSize() || ((e4) zuVar.f15779b).f3573a > 67108864) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    messageDigest.update(bArr, 0, i4);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        v6.a.e(s0VarX, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(cVarX, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static void l(File file, File file2) {
        if (Files.isSymbolicLink(file.toPath())) {
            return;
        }
        if (!file.isDirectory()) {
            if (!file.isFile() || file2.exists()) {
                return;
            }
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            hg.l.t(file, file2, false, 6);
            return;
        }
        if (file2.isDirectory() || file2.mkdirs()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file3 : fileArrListFiles) {
                d dVar = v2.f5054h;
                kotlin.jvm.internal.m.c(file3);
                l(file3, new File(file2, file3.getName()));
            }
        }
    }

    public static boolean l0(JSONObject jSONObject, JSONObject jSONObject2) {
        if (!kotlin.jvm.internal.m.a(jSONObject.getString("path"), jSONObject2.getString("path")) || jSONObject.getLong("fileSize") != jSONObject2.getLong("fileSize")) {
            return false;
        }
        for (String str : th.F("sha512", "sha1")) {
            if (!kotlin.jvm.internal.m.a(jSONObject.getJSONObject("hashes").getString(str), jSONObject2.getJSONObject("hashes").getString(str))) {
                return false;
            }
        }
        return m0(jSONObject).equals(m0(jSONObject2));
    }

    public static String m(File file, String algorithm, kg.a aVar) {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                aVar.invoke();
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new c5(14), 30);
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

    public static final ArrayList m0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("downloads");
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArray.getString(it.nextInt()));
        }
        return arrayList;
    }

    public static JSONObject n(we.b bVar) {
        return new JSONObject().put("serverId", bVar.f34971a).put("projectId", bVar.f34972b).put("versionId", bVar.f34973c).put(MediationMetaData.KEY_NAME, bVar.f34974d).put("fileName", bVar.f34975e).put("sha512", bVar.f34976f).put("metadata", bVar.f34977g).put("source", bVar.f34978h).put("projectSlug", bVar.f34979i).put("versionNumber", bVar.j).put("installedFilePath", bVar.f34980k).put("minecraftVersion", bVar.f34981l).put("platform", bVar.f34982m).put("installedAt", bVar.f34983n);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0252  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.util.Collection] */
    public static z0 o(n6 descriptor, o6 device, c6 c6Var) {
        String str;
        q7 q7Var;
        long jLongValue;
        Object obj;
        a1 a1Var;
        Object obj2;
        boolean z2;
        vf.g gVar;
        String str2;
        pi piVar;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        q7 q7Var2 = descriptor.j;
        String str3 = descriptor.f4404i;
        String str4 = descriptor.f4405k;
        kotlin.jvm.internal.m.f(device, "device");
        int i4 = device.f4492c;
        Set set = device.f4490a;
        ArrayList arrayListP0 = c6Var != null ? wf.m.P0(c6Var.f3374h) : new ArrayList();
        if (c6Var == null || (str = c6Var.f3368b) == null) {
            str = str3;
        }
        if (c6Var != null) {
            q7Var = c6Var.f3367a;
        } else {
            q7Var = q7Var2 == null ? q7.f4676e : q7Var2;
        }
        Integer numY = jg.y(str, q7Var, c6Var != null ? c6Var.f3369c : null, (c6Var == null || (piVar = c6Var.f3371e) == null) ? null : Integer.valueOf(piVar.f4623c));
        boolean z8 = true;
        if (q7Var == q7.f4675d) {
            if (c6Var == null || (str2 = c6Var.f3369c) == null) {
                str2 = str4;
            }
            if (!f(str, str2)) {
                arrayListP0.add(new u0(y0.f5318f, "This Quilt generation has no publicly verified installer and launch adapter.", true));
            }
        }
        if (c6Var == null && str != null) {
            q7 q7Var3 = q7.f4673b;
            if (wf.l.W(new q7[]{q7Var3, q7.f4672a}).contains(q7Var)) {
                if (!(q7Var == q7Var3 ? o5.a(str, str4) : o5.g(str, str4))) {
                    arrayListP0.add(new u0(q7Var == q7Var3 ? y0.f5316d : y0.f5317e, "This exact loader generation is not provisioned by McHost.", true));
                }
            }
        }
        if (c6Var != null && numY == null) {
            arrayListP0.add(new u0(y0.f5313a, "No verified Java requirement is known for this Minecraft version.", true));
        }
        if ((c6Var != null ? c6Var.f3371e : null) != null) {
            int i10 = c6Var.f3371e.f4623c;
            if (numY == null || numY.intValue() != i10) {
                arrayListP0.add(new u0(y0.E, "Launch profile and Java requirement disagree.", true));
            }
        }
        if (numY != null && numY.intValue() == 8 && !set.contains(8)) {
            arrayListP0.add(new u0(y0.f5315c, "Requires Java 8, which this McHost build does not include.", true));
        } else if (numY != null && !set.contains(numY)) {
            arrayListP0.add(new u0(y0.f5314b, "Required Java " + numY.intValue() + " is not available; newer Java is not assumed compatible.", true));
        }
        if (!device.f4491b.equals("arm64-v8a")) {
            arrayListP0.add(new u0(y0.F, "This runtime requires Android ARM64.", true));
        }
        if (i4 < 768) {
            arrayListP0.add(new u0(y0.G, "Insufficient safe Java heap for a modded server.", true));
        }
        Integer num = descriptor.f4406l;
        if (num != null && i4 < num.intValue()) {
            arrayListP0.add(new u0(y0.G, "Available heap is below the pack recommendation.", false));
        }
        Long l10 = descriptor.f4408n;
        if (l10 != null) {
            jLongValue = l10.longValue();
        } else {
            long j10 = descriptor.f4399d;
            if (j10 < 0) {
                j10 = 0;
            }
            if (j10 > 2305843009146585087L) {
                j10 = 2305843009146585087L;
            }
            jLongValue = (j10 * ((long) 4)) + 268435456;
        }
        if (device.f4493d < jLongValue) {
            arrayListP0.add(new u0(y0.H, "Estimated required free storage is " + jLongValue + " bytes, including staging and a reserve.", true));
        }
        if (c6Var != null && str3 != null && !str3.equals(c6Var.f3368b)) {
            arrayListP0.add(new u0(y0.E, "Source and archive Minecraft versions differ.", true));
        }
        if (c6Var != null && q7Var2 != null && q7Var2 != c6Var.f3367a) {
            arrayListP0.add(new u0(y0.E, "Source and archive loaders differ.", true));
        }
        if (c6Var != null) {
            String str5 = c6Var.f3369c;
            if (str4 != null && !str4.equals(str5)) {
                ArrayList arrayListU0 = wf.m.U0(p(str5), p(str4));
                int size = arrayListU0.size();
                int i11 = 0;
                do {
                    if (i11 >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayListU0.get(i11);
                    i11++;
                    gVar = (vf.g) obj2;
                } while (!(((Number) gVar.f34445a).intValue() != ((Number) gVar.f34446b).intValue()));
                vf.g gVar2 = (vf.g) obj2;
                boolean z10 = gVar2 == null || ((Number) gVar2.f34445a).intValue() > ((Number) gVar2.f34446b).intValue();
                if (q7Var != q7.f4673b || str == null) {
                    z2 = false;
                } else {
                    pi piVar2 = c6Var.f3371e;
                    String str6 = piVar2 != null ? piVar2.f4632m : null;
                    te teVar = te.f4940a;
                    if (kotlin.jvm.internal.m.a(str6, "prepared-forge-legacyjar-v1") && o5.d(str, str4) && o5.d(str, str5) && z10) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                arrayListP0.add(new u0(y0.E, "Source and archive loader versions differ.", !z2));
            }
        }
        List list = c6Var != null ? c6Var.f3372f : null;
        if (!(list == null || list.isEmpty())) {
            arrayListP0.add(new u0(y0.J, "Native resources were found. Their runtime necessity and Android compatibility are unverified; packaged resources alone do not prove incompatibility.", false));
        }
        if (!arrayListP0.isEmpty()) {
            int size2 = arrayListP0.size();
            int i12 = 0;
            do {
                if (i12 >= size2) {
                    z8 = false;
                    break;
                }
                obj = arrayListP0.get(i12);
                i12++;
            } while (!((u0) obj).f4959c);
        } else {
            z8 = false;
            break;
        }
        if (z8) {
            a1Var = a1.f3183d;
        } else if (c6Var == null) {
            a1Var = a1.f3182c;
        } else {
            a1Var = !arrayListP0.isEmpty() ? a1.f3181b : a1.f3180a;
        }
        return new z0(a1Var, arrayListP0);
    }

    public static final List p(String str) {
        ArrayList arrayList;
        if (str != null) {
            List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
            arrayList = new ArrayList(wf.n.T(listG0, 10));
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                Integer numA0 = sg.r.a0((String) it.next());
                arrayList.add(Integer.valueOf(numA0 != null ? numA0.intValue() : -1));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? wf.t.f35060a : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static void q(File backup, OutputStream outputStream, kg.a aVar) throws IOException {
        ?? E;
        kotlin.jvm.internal.m.f(backup, "backup");
        sg.i iVar = yk.f5393a;
        List list = yk.h(backup, aVar).f5226d;
        if (!new File(list == null ? backup : new File(backup, "world"), "level.dat").isFile()) {
            throw new IllegalStateException("Only primary world backups can be exported.");
        }
        if (list != null) {
            E = new ArrayList(wf.n.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                E.add(new File(backup, (String) it.next()));
            }
        } else {
            E = th.E(backup);
        }
        for (File file : E) {
            if (new File(file, "server.jar").exists() || new File(file, "plugins").exists()) {
                throw new IllegalStateException("A server checkpoint cannot be exported as a world.");
            }
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192));
        try {
            rg.g gVar = new rg.g(rg.l.C(hg.l.F(backup), new oj(4)));
            while (gVar.hasNext()) {
                File file2 = (File) gVar.next();
                aVar.invoke();
                if (Files.isSymbolicLink(file2.toPath())) {
                    throw new IllegalStateException("Check failed.");
                }
                String strW = hg.l.w(hg.l.B(file2, backup));
                if (list == null) {
                    strW = "world/" + strW;
                }
                zipOutputStream.putNextEntry(new ZipEntry(strW));
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[65536];
                    long j10 = 0;
                    while (true) {
                        aVar.invoke();
                        int i4 = fileInputStream.read(bArr);
                        if (i4 >= 0) {
                            long j11 = i4;
                            if (j10 > 4294967296L - j11) {
                                throw new IllegalStateException("World archive exceeds the storage limit.");
                            }
                            zipOutputStream.write(bArr, 0, i4);
                            j10 += j11;
                        }
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            v6.a.e(zipOutputStream, th);
                            throw th2;
                        }
                    }
                    fileInputStream.close();
                    zipOutputStream.closeEntry();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        v6.a.e(fileInputStream, th3);
                        throw th4;
                    }
                }
            }
            zipOutputStream.close();
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static File s(File archive, File file, ej ejVar, boolean z2, kg.a aVar, int i4) throws Exception {
        LinkedList linkedList;
        int i10;
        char c10;
        char c11;
        int i11;
        File destination = file;
        boolean z8 = (i4 & 8) != 0 ? false : z2;
        boolean z10 = (i4 & 16) != 0 ? z8 : true;
        kg.a w0Var = (i4 & 32) != 0 ? new af.w0(8) : aVar;
        kotlin.jvm.internal.m.f(archive, "archive");
        kotlin.jvm.internal.m.f(destination, "destination");
        if (destination.exists()) {
            throw new IllegalArgumentException("Extraction requires a fresh staging directory");
        }
        if (!destination.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z11 = File.separatorChar == '\\';
        try {
            yh.o0 o0VarK = yh.s0.k();
            o0VarK.f21233e = new ei.a(archive);
            yh.s0 s0VarX = o0VarK.x();
            try {
                LinkedList linkedList2 = s0VarX.f36752a;
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                if (z10) {
                    Enumeration enumeration = Collections.enumeration(linkedList2);
                    kotlin.jvm.internal.m.e(enumeration, "getEntries(...)");
                    ArrayList list = Collections.list(enumeration);
                    kotlin.jvm.internal.m.e(list, "list(...)");
                    ArrayList arrayList = new ArrayList();
                    i10 = 0;
                    int size = list.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = list.get(i12);
                        i12++;
                        if (!((yh.p0) obj).isDirectory()) {
                            arrayList.add(obj);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size2 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj2 = arrayList.get(i13);
                        i13++;
                        yh.p0 p0Var = (yh.p0) obj2;
                        kotlin.jvm.internal.m.c(p0Var);
                        String strT = t(z8, p0Var);
                        LinkedList linkedList3 = linkedList2;
                        Locale ROOT = Locale.ROOT;
                        kotlin.jvm.internal.m.e(ROOT, "ROOT");
                        String lowerCase = strT.toLowerCase(ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        Object arrayList2 = linkedHashMap.get(lowerCase);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap.put(lowerCase, arrayList2);
                        }
                        ((List) arrayList2).add(obj2);
                        linkedList2 = linkedList3;
                    }
                    linkedList = linkedList2;
                    Collection collectionValues = linkedHashMap.values();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : collectionValues) {
                        List<yh.p0> list2 = (List) obj3;
                        if (list2.size() > 1) {
                            ArrayList arrayList4 = new ArrayList(wf.n.T(list2, 10));
                            for (yh.p0 p0Var2 : list2) {
                                kotlin.jvm.internal.m.c(p0Var2);
                                arrayList4.add(t(z8, p0Var2));
                            }
                            if (wf.m.S0(arrayList4).size() == list2.size()) {
                                arrayList3.add(obj3);
                            }
                        }
                    }
                    int size3 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size3) {
                        Object obj4 = arrayList3.get(i14);
                        i14++;
                        setNewSetFromMap.addAll(wf.m.h0(1, (List) obj4));
                    }
                } else {
                    linkedList = linkedList2;
                    i10 = 0;
                }
                Enumeration enumeration2 = Collections.enumeration(linkedList);
                int i15 = i10;
                long j10 = 0;
                while (true) {
                    boolean zHasMoreElements = enumeration2.hasMoreElements();
                    wf.u uVar = wf.u.f35061a;
                    if (!zHasMoreElements) {
                        s0VarX.close();
                        if (i15 == 0) {
                            throw new sc("EMPTY_ARCHIVE", "Server pack is empty.", uVar);
                        }
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles == null) {
                            c10 = 0;
                            fileArrListFiles = new File[0];
                        } else {
                            c10 = 0;
                        }
                        return (fileArrListFiles.length == 1 && fileArrListFiles[c10].isDirectory()) ? fileArrListFiles[c10] : file;
                    }
                    w0Var.invoke();
                    yh.p0 p0Var3 = (yh.p0) enumeration2.nextElement();
                    if (!setNewSetFromMap.contains(p0Var3)) {
                        int i16 = i15 + 1;
                        if (i16 <= 40000) {
                            if (p0Var3.f36743d != 3) {
                                i11 = i10;
                                c11 = 16;
                            } else {
                                c11 = 16;
                                i11 = (int) ((p0Var3.f36744e >> 16) & 65535);
                            }
                            if ((i11 & 61440) != 40960) {
                                if (!z8) {
                                    byte[] bArr = p0Var3.E;
                                    byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
                                    kotlin.jvm.internal.m.e(bArrCopyOf, "getRawName(...)");
                                    int length = bArrCopyOf.length;
                                    int i17 = i10;
                                    while (i17 < length) {
                                        Enumeration enumeration3 = enumeration2;
                                        if (bArrCopyOf[i17] != 92) {
                                            i17++;
                                            enumeration2 = enumeration3;
                                        }
                                    }
                                }
                                Enumeration enumeration4 = enumeration2;
                                if (wf.l.W(new Integer[]{Integer.valueOf(i10), 32768, 16384}).contains(Integer.valueOf((p0Var3.f36743d != 3 ? i10 : (int) ((p0Var3.f36744e >> c11) & 65535)) & 61440))) {
                                    int i18 = yh.x0.f36785b;
                                    if (((p0Var3.F.f36708c || !yh.x0.e(p0Var3)) ? i10 : 1) != 0) {
                                        String strT2 = t(z8, p0Var3);
                                        if (strT2.length() != 0 && strT2.length() <= 1024 && !sg.k.J0(strT2) && !sg.k.f0(strT2, '\\')) {
                                            for (int i19 = i10; i19 < strT2.length(); i19++) {
                                                char cCharAt = strT2.charAt(i19);
                                                if (cCharAt >= ' ' && cCharAt != ':') {
                                                }
                                            }
                                            char[] cArr = new char[1];
                                            cArr[i10] = '/';
                                            List<String> listG0 = sg.k.G0(strT2, cArr, 6);
                                            if (!listG0.isEmpty()) {
                                                for (String str : listG0) {
                                                    if (str.length() != 0) {
                                                        boolean z12 = z8;
                                                        if (!wf.l.W(new String[]{".", ".."}).contains(str) && ((!z11 || !sg.k.j0(str, '.')) && !sg.k.j0(str, ' '))) {
                                                            z8 = z12;
                                                        }
                                                    }
                                                }
                                            }
                                            boolean z13 = z8;
                                            Locale ROOT2 = Locale.ROOT;
                                            kotlin.jvm.internal.m.e(ROOT2, "ROOT");
                                            String lowerCase2 = strT2.toLowerCase(ROOT2);
                                            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                                            if (linkedHashSet.add(lowerCase2)) {
                                                File file2 = new File(destination, strT2);
                                                if (!file2.getCanonicalFile().toPath().startsWith(destination.getCanonicalFile().toPath())) {
                                                    throw new sc("UNSAFE_PATH", "Archive path escapes staging.", uVar);
                                                }
                                                if (!p0Var3.isDirectory()) {
                                                    if (!file2.exists()) {
                                                        File parentFile = file2.getParentFile();
                                                        kotlin.jvm.internal.m.c(parentFile);
                                                        if (!parentFile.isDirectory()) {
                                                            File parentFile2 = file2.getParentFile();
                                                            kotlin.jvm.internal.m.c(parentFile2);
                                                            if (!parentFile2.mkdirs()) {
                                                            }
                                                        }
                                                        CRC32 crc32 = new CRC32();
                                                        InputStream inputStreamQ = s0VarX.Q(p0Var3);
                                                        try {
                                                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                                            try {
                                                                byte[] bArr2 = new byte[65536];
                                                                long j11 = 0;
                                                                while (true) {
                                                                    w0Var.invoke();
                                                                    int i20 = inputStreamQ.read(bArr2);
                                                                    if (i20 < 0) {
                                                                        fileOutputStream.close();
                                                                        inputStreamQ.close();
                                                                        if (p0Var3.f36741b != j11 || p0Var3.getCrc() != crc32.getValue()) {
                                                                            throw new sc("CORRUPT_ARCHIVE", "Server pack archive is corrupt.", uVar);
                                                                        }
                                                                        i15 = i16;
                                                                        destination = file;
                                                                        z8 = z13;
                                                                        enumeration2 = enumeration4;
                                                                        i10 = 0;
                                                                        break;
                                                                    }
                                                                    byte[] bArr3 = bArr2;
                                                                    long j12 = i20;
                                                                    j11 += j12;
                                                                    j10 += j12;
                                                                    if (j11 > 1073741824 || j10 > 4294967296L) {
                                                                        throw new sc("ARCHIVE_LIMIT", "Expanded server pack exceeds device limits.", uVar);
                                                                    }
                                                                    if (j11 > 1048576) {
                                                                        long compressedSize = p0Var3.getCompressedSize();
                                                                        if (compressedSize < 1) {
                                                                            compressedSize = 1;
                                                                        }
                                                                        if (j11 / compressedSize > 1000) {
                                                                            throw new sc("ARCHIVE_LIMIT", "Server pack compression ratio exceeds safe limits.", uVar);
                                                                        }
                                                                    }
                                                                    if (file.getUsableSpace() < j12 + 67108864) {
                                                                        throw new sc("INSUFFICIENT_STORAGE", "Not enough storage to extract the server pack.", uVar);
                                                                    }
                                                                    int i21 = i10;
                                                                    crc32.update(bArr3, i21, i20);
                                                                    fileOutputStream.write(bArr3, i21, i20);
                                                                    bArr2 = bArr3;
                                                                    i10 = 0;
                                                                }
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
                                                                v6.a.e(inputStreamQ, th4);
                                                                throw th5;
                                                            }
                                                        }
                                                    }
                                                    throw new sc("PATH_COLLISION", "Server pack contains conflicting paths.", uVar);
                                                }
                                                if (file2.isFile() || !(file2.isDirectory() || file2.mkdirs())) {
                                                    throw new IOException("Directory collision");
                                                }
                                                i15 = i16;
                                                z8 = z13;
                                                enumeration2 = enumeration4;
                                            }
                                        }
                                        throw new sc("UNSAFE_PATH", "Server pack contains an unsafe or duplicate path.", uVar);
                                    }
                                }
                            }
                        }
                        throw new sc("UNSAFE_ARCHIVE", "Server pack contains unsupported archive entries.", uVar);
                    }
                    i15++;
                    hg.l.u(file);
                    throw e;
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    v6.a.e(s0VarX, th6);
                    throw th7;
                }
            }
        } catch (Exception e10) {
            hg.l.u(file);
            throw e10;
        }
    }

    public static final String t(boolean z2, yh.p0 p0Var) {
        String name;
        if (z2) {
            String name2 = p0Var.getName();
            kotlin.jvm.internal.m.e(name2, "getName(...)");
            name = sg.r.U(name2, '\\', '/');
        } else {
            name = p0Var.getName();
        }
        kotlin.jvm.internal.m.c(name);
        return sg.k.C0(name, "/");
    }

    public static final Object t0(kg.e eVar, q7 q7Var, ob obVar, kg.e eVar2, sb sbVar, kg.e eVar3, ArrayList arrayList, ub ubVar) {
        ib ibVar = ib.f3981a;
        af.k2 k2Var = new af.k2(sbVar, eVar3, q7Var, (ag.c) null, 19);
        String str = (String) obVar.a().f34446b;
        ArrayList arrayList2 = obVar.f4511e;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            jb jbVar = (jb) obj;
            if (jbVar.f4061f.equals("unsupported") && !sbVar.f4841a.containsKey(jbVar.f4056a)) {
                arrayList3.add(obj);
            }
        }
        return ibVar.c(arrayList, true, eVar, q7Var, k2Var, str, arrayList3, obVar.b(), eVar2, ubVar);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x029c A[Catch: all -> 0x01cc, LOOP:0: B:59:0x012e->B:131:0x029c, LOOP_END, TryCatch #15 {all -> 0x01cc, blocks: (B:61:0x0136, B:63:0x0148, B:65:0x0153, B:67:0x0173, B:69:0x017b, B:73:0x0198, B:75:0x019e, B:77:0x01a4, B:79:0x01aa, B:86:0x01c6, B:87:0x01cb, B:92:0x01d6, B:94:0x01de, B:96:0x01f9, B:98:0x0205, B:100:0x020b, B:103:0x0215, B:105:0x021f, B:109:0x0229, B:110:0x022e, B:129:0x0286, B:131:0x029c, B:113:0x0243, B:114:0x0247, B:116:0x024d, B:118:0x0259, B:120:0x0261, B:122:0x0269, B:124:0x0271, B:126:0x0279, B:132:0x02ae, B:133:0x02b3, B:134:0x02b4, B:135:0x02b9, B:136:0x02ba, B:137:0x02bf, B:138:0x02c0, B:139:0x02c5, B:140:0x02c6, B:141:0x02cb, B:142:0x02cc, B:143:0x02d1, B:144:0x02d2, B:145:0x02d7, B:146:0x02d8, B:147:0x02dd), top: B:428:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:385:0x074a  */
    /* JADX WARN: Code duplicated, block: B:387:0x074e  */
    /* JADX WARN: Code duplicated, block: B:440:0x0783 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x02ae A[SYNTHETIC] */
    public static fj u(File archive, File file, n6 descriptor, kg.a aVar) throws Exception {
        ej ejVar;
        boolean z2;
        bk bkVar;
        IOException iOException;
        Throwable th2;
        long j10;
        String str;
        byte[] bArr;
        int i4;
        String lowerCase;
        ej ejVar2 = new ej();
        kotlin.jvm.internal.m.f(archive, "archive");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        u8 u8Var = descriptor.f4396a;
        File file2 = null;
        try {
            aVar = aVar;
            try {
                File fileS = s(archive, file, ejVar2, wf.l.W(new u8[]{u8.f4992b, u8.f4991a}).contains(u8Var), aVar, 16);
                ejVar2 = ejVar2;
                try {
                    return new fj(fileS, null);
                } catch (IOException e10) {
                    e = e10;
                    IOException iOException2 = e;
                    boolean z8 = iOException2 instanceof sc;
                    String str2 = "CORRUPT_ARCHIVE";
                    if (z8 && !kotlin.jvm.internal.m.a(((sc) iOException2).f4845a, "CORRUPT_ARCHIVE")) {
                        throw iOException2;
                    }
                    File file3 = new File(archive.getParentFile(), "zip-size-recovery-" + UUID.randomUUID() + ".zip");
                    if (u8Var != u8.f4992b || !s5.r.o(descriptor.f4400e)) {
                        ejVar = ejVar2;
                        iOException2 = iOException2;
                        z2 = z8;
                        str2 = "CORRUPT_ARCHIVE";
                        file2 = file3;
                        bkVar = null;
                        break;
                    }
                    String str3 = "Failed requirement.";
                    if (file3.exists() || Files.isSymbolicLink(file3.toPath())) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!archive.isFile() || Files.isSymbolicLink(archive.toPath())) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strG0 = G0(archive, descriptor, aVar);
                    ArrayList arrayList = new ArrayList();
                    try {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(archive, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                            try {
                                try {
                                    long length = randomAccessFile.length();
                                    try {
                                        if (22 > length || length >= 2147483649L) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        long length2 = randomAccessFile.length() - ((long) 22);
                                        try {
                                            randomAccessFile.seek(length2);
                                            if (a5.z(randomAccessFile) != 101010256 || a5.y(randomAccessFile) != 0 || a5.y(randomAccessFile) != 0) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            int iY = a5.y(randomAccessFile);
                                            int iY2 = a5.y(randomAccessFile);
                                            if (1 > iY2 || iY2 > Math.min(40000, 40000) || iY2 != iY) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            long jZ = a5.z(randomAccessFile);
                                            long jZ2 = a5.z(randomAccessFile);
                                            if (a5.y(randomAccessFile) != 0 || jZ2 + jZ != length2) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            ArrayList arrayList2 = new ArrayList(iY2);
                                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                                            randomAccessFile.seek(jZ2);
                                            ejVar = ejVar2;
                                            z2 = z8;
                                            int i10 = 0;
                                            int i11 = 0;
                                            while (true) {
                                                int i12 = 16;
                                                int i13 = 2056;
                                                if (i10 < iY2) {
                                                    try {
                                                        aVar.invoke();
                                                        long filePointer = randomAccessFile.getFilePointer();
                                                        if (a5.z(randomAccessFile) != 33639248) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        a5.y(randomAccessFile);
                                                        int i14 = i10;
                                                        if (a5.y(randomAccessFile) != 20) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        int iY3 = a5.y(randomAccessFile);
                                                        if (!wf.l.W(new Integer[]{2048, 2056}).contains(Integer.valueOf(iY3)) || a5.y(randomAccessFile) != 8) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        a5.y(randomAccessFile);
                                                        a5.y(randomAccessFile);
                                                        long jZ3 = a5.z(randomAccessFile);
                                                        long jZ4 = a5.z(randomAccessFile);
                                                        long jZ5 = a5.z(randomAccessFile);
                                                        int iY4 = a5.y(randomAccessFile);
                                                        if (1 > iY4 || iY4 >= 1025) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        if (a5.y(randomAccessFile) != 0 || a5.y(randomAccessFile) != 0 || a5.y(randomAccessFile) != 0) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        a5.y(randomAccessFile);
                                                        long j11 = jZ2;
                                                        int iZ = ((int) (a5.z(randomAccessFile) >>> 16)) & 61440;
                                                        if (iZ != 0 && iZ != 32768 && iZ != 16384) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        long jZ6 = a5.z(randomAccessFile);
                                                        if (jZ6 >= j11) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        byte[] bArr2 = new byte[iY4];
                                                        randomAccessFile.readFully(bArr2);
                                                        Charset charset = sg.a.f32172a;
                                                        String str4 = new String(bArr2, charset);
                                                        byte[] bytes = str4.getBytes(charset);
                                                        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                                                        if (!Arrays.equals(bytes, bArr2)) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        String strC0 = sg.k.C0(str4, "/");
                                                        if (strC0.length() > 0 && !sg.k.J0(strC0) && !sg.k.f0(strC0, '\\')) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                bArr = bArr2;
                                                                if (i15 < strC0.length()) {
                                                                    char cCharAt = strC0.charAt(i15);
                                                                    if (cCharAt >= ' ' && cCharAt != ':') {
                                                                        i15++;
                                                                        bArr2 = bArr;
                                                                    }
                                                                }
                                                            }
                                                            List<String> listG0 = sg.k.G0(strC0, new char[]{'/'}, 6);
                                                            if (listG0.isEmpty()) {
                                                                i4 = iY2;
                                                                Locale ROOT = Locale.ROOT;
                                                                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                                                                lowerCase = strC0.toLowerCase(ROOT);
                                                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                                                if (linkedHashSet.add(lowerCase)) {
                                                                    arrayList2.add(new zj(filePointer, jZ6, bArr, iY3, jZ3, jZ4, jZ5));
                                                                    i10 = i14 + 1;
                                                                    jZ2 = j11;
                                                                    iY2 = i4;
                                                                }
                                                            } else {
                                                                for (String str5 : listG0) {
                                                                    if (str5.length() != 0 && !str5.equals(".") && !str5.equals("..") && !sg.k.j0(str5, ' ')) {
                                                                        int i16 = iY2;
                                                                        if (File.separatorChar != '\\' || !sg.k.j0(str5, '.')) {
                                                                            iY2 = i16;
                                                                        }
                                                                    }
                                                                }
                                                                i4 = iY2;
                                                                Locale ROOT2 = Locale.ROOT;
                                                                kotlin.jvm.internal.m.e(ROOT2, "ROOT");
                                                                lowerCase = strC0.toLowerCase(ROOT2);
                                                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                                                if (linkedHashSet.add(lowerCase)) {
                                                                    arrayList2.add(new zj(filePointer, jZ6, bArr, iY3, jZ3, jZ4, jZ5));
                                                                    i10 = i14 + 1;
                                                                    jZ2 = j11;
                                                                    iY2 = i4;
                                                                }
                                                            }
                                                        }
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        th2 = th;
                                                        iOException2 = iOException2;
                                                        str2 = str2;
                                                        file2 = file3;
                                                        throw th2;
                                                    }
                                                }
                                                long j12 = jZ2;
                                                try {
                                                    if (randomAccessFile.getFilePointer() != length2) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    List listH0 = wf.m.H0(arrayList2, new b(27));
                                                    long j13 = 0;
                                                    if (((zj) wf.m.k0(listH0)).f5455b != 0) {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    }
                                                    Iterator it = listH0.iterator();
                                                    long j14 = 0;
                                                    int i17 = 0;
                                                    int i18 = 0;
                                                    while (it.hasNext()) {
                                                        int i19 = i17 + 1;
                                                        try {
                                                            j13 = j13;
                                                            zj zjVar = (zj) it.next();
                                                            aVar.invoke();
                                                            zj zjVar2 = (zj) wf.m.n0(i19, listH0);
                                                            if (zjVar2 != null) {
                                                                try {
                                                                    j10 = zjVar2.f5455b;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    th2 = th;
                                                                    iOException2 = iOException2;
                                                                    str2 = str2;
                                                                    file2 = file3;
                                                                    throw th2;
                                                                }
                                                            } else {
                                                                j10 = j12;
                                                            }
                                                            randomAccessFile.seek(zjVar.f5455b);
                                                            if (a5.z(randomAccessFile) != 67324752 || a5.y(randomAccessFile) != 20 || a5.y(randomAccessFile) != zjVar.f5457d || a5.y(randomAccessFile) != 8) {
                                                                throw new IllegalArgumentException(str3);
                                                            }
                                                            a5.y(randomAccessFile);
                                                            a5.y(randomAccessFile);
                                                            long jZ7 = a5.z(randomAccessFile);
                                                            long jZ8 = a5.z(randomAccessFile);
                                                            long jZ9 = a5.z(randomAccessFile);
                                                            listH0 = listH0;
                                                            if (a5.y(randomAccessFile) != zjVar.f5456c.length || a5.y(randomAccessFile) != 0) {
                                                                throw new IllegalArgumentException(str3);
                                                            }
                                                            byte[] bArr3 = new byte[zjVar.f5456c.length];
                                                            randomAccessFile.readFully(bArr3);
                                                            if (!Arrays.equals(bArr3, zjVar.f5456c)) {
                                                                throw new IllegalArgumentException(str3);
                                                            }
                                                            long filePointer2 = randomAccessFile.getFilePointer();
                                                            int i20 = zjVar.f5457d == i13 ? i12 : i11;
                                                            Iterator it2 = it;
                                                            i17 = i19;
                                                            long j15 = (j10 - filePointer2) - ((long) i20);
                                                            if (j15 <= j13 || j15 > 1073741824) {
                                                                throw new IllegalArgumentException(str3);
                                                            }
                                                            int i21 = i12;
                                                            if (i20 != i21) {
                                                                iOException2 = iOException2;
                                                                if (jZ7 != zjVar.f5458e || jZ8 != zjVar.f5459f || jZ9 != zjVar.f5460g) {
                                                                    throw new IllegalArgumentException(str3);
                                                                }
                                                            } else {
                                                                if (jZ7 != j13 || jZ8 != j13 || jZ9 != j13) {
                                                                    throw new IllegalArgumentException(str3);
                                                                }
                                                                IOException iOException3 = iOException2;
                                                                try {
                                                                    randomAccessFile.seek(j10 - ((long) i21));
                                                                    if (a5.z(randomAccessFile) == 134695760) {
                                                                        iOException2 = iOException3;
                                                                        try {
                                                                            if (a5.z(randomAccessFile) != zjVar.f5458e || a5.z(randomAccessFile) != zjVar.f5459f || a5.z(randomAccessFile) != zjVar.f5460g) {
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            th2 = th;
                                                                            str2 = str2;
                                                                            file2 = file3;
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                    throw new IllegalArgumentException(str3);
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    iOException2 = iOException3;
                                                                }
                                                            }
                                                            try {
                                                                CRC32 crc32 = new CRC32();
                                                                Inflater inflater = new Inflater(true);
                                                                int i22 = 65536;
                                                                byte[] bArr4 = new byte[65536];
                                                                it = it2;
                                                                byte[] bArr5 = new byte[65536];
                                                                randomAccessFile.seek(filePointer2);
                                                                long j16 = j13;
                                                                long j17 = j15;
                                                                while (!inflater.finished()) {
                                                                    try {
                                                                        aVar.invoke();
                                                                        if (!inflater.needsInput()) {
                                                                            str = str3;
                                                                        } else {
                                                                            if (j17 <= j13) {
                                                                                throw new IllegalArgumentException(str3);
                                                                            }
                                                                            try {
                                                                                int iMin = (int) Math.min(i22, j17);
                                                                                int i23 = i11;
                                                                                randomAccessFile.readFully(bArr4, i23, iMin);
                                                                                j17 -= (long) iMin;
                                                                                inflater.setInput(bArr4, i23, iMin);
                                                                                str = str3;
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                inflater.end();
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        int iInflate = inflater.inflate(bArr5);
                                                                        long j18 = iInflate;
                                                                        j16 += j18;
                                                                        j14 += j18;
                                                                        if (j16 > 1073741824 || j14 > 4294967296L || (j16 > 1048576 && j16 / j15 > 1000)) {
                                                                            throw new IllegalArgumentException(str);
                                                                        }
                                                                        crc32.update(bArr5, 0, iInflate);
                                                                        if (iInflate <= 0 && !inflater.finished() && !inflater.needsInput()) {
                                                                            throw new IllegalArgumentException(str);
                                                                        }
                                                                        str3 = str;
                                                                        str2 = str2;
                                                                        strG0 = strG0;
                                                                        i22 = 65536;
                                                                        i11 = 0;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                    }
                                                                }
                                                                str2 = str2;
                                                                strG0 = strG0;
                                                                str3 = str3;
                                                                if (j17 != j13 || inflater.getRemaining() != 0 || crc32.getValue() != zjVar.f5458e) {
                                                                    throw new IllegalArgumentException(str3);
                                                                }
                                                                try {
                                                                    inflater.end();
                                                                    long j19 = zjVar.f5459f;
                                                                    if (j19 == j15 && zjVar.f5460g == j16) {
                                                                        i11 = 0;
                                                                        i12 = 16;
                                                                        i13 = 2056;
                                                                    } else {
                                                                        if (zjVar.f5457d != 2056 || j19 != j16 || zjVar.f5460g != j15) {
                                                                            throw new IllegalArgumentException(str3);
                                                                        }
                                                                        arrayList.add(new ak(zjVar.f5454a + ((long) 20), j15, j16));
                                                                        arrayList.add(new ak(j10 - ((long) 8), j15, j16));
                                                                        i18++;
                                                                        i13 = 2056;
                                                                        i11 = 0;
                                                                        i12 = 16;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    th2 = th;
                                                                    file2 = file3;
                                                                    throw th2;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                str2 = str2;
                                                                th2 = th;
                                                                file2 = file3;
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            iOException2 = iOException2;
                                                        }
                                                        str2 = str2;
                                                        th2 = th;
                                                        file2 = file3;
                                                        throw th2;
                                                    }
                                                    iOException2 = iOException2;
                                                    str2 = str2;
                                                    String str6 = strG0;
                                                    String str7 = str3;
                                                    try {
                                                        randomAccessFile.close();
                                                        if (i18 != 0) {
                                                            aVar.invoke();
                                                            if (!file3.getParentFile().isDirectory() || Files.isSymbolicLink(file3.getParentFile().toPath())) {
                                                                throw new IllegalArgumentException(str7);
                                                            }
                                                            if (file3.getParentFile().getUsableSpace() < archive.length() + 67108864) {
                                                                throw new sc("INSUFFICIENT_STORAGE", "Not enough storage to recover the server pack archive.", wf.u.f35061a);
                                                            }
                                                            int i24 = 4;
                                                            file2 = file3;
                                                            int i25 = 0;
                                                            try {
                                                                hg.l.t(archive, file2, false, 4);
                                                                if (!kotlin.jvm.internal.m.a(m(file2, "SHA-256", aVar), str6)) {
                                                                    throw new IllegalStateException("Check failed.");
                                                                }
                                                                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                                                                try {
                                                                    int size = arrayList.size();
                                                                    int i26 = 0;
                                                                    while (i26 < size) {
                                                                        Object obj = arrayList.get(i26);
                                                                        i26++;
                                                                        ak akVar = (ak) obj;
                                                                        aVar.invoke();
                                                                        randomAccessFile2.seek(akVar.f3258a);
                                                                        long j20 = akVar.f3259b;
                                                                        while (i25 < i24) {
                                                                            randomAccessFile2 = randomAccessFile2;
                                                                            randomAccessFile2.write(((int) (j20 >>> (i25 * 8))) & 255);
                                                                            i25++;
                                                                            i24 = 4;
                                                                        }
                                                                        long j21 = akVar.f3260c;
                                                                        int i27 = 0;
                                                                        while (true) {
                                                                            i24 = 4;
                                                                            if (i27 < 4) {
                                                                                randomAccessFile2 = randomAccessFile2;
                                                                                randomAccessFile2.write(((int) (j21 >>> (i27 * 8))) & 255);
                                                                                i27++;
                                                                            }
                                                                        }
                                                                        i25 = 0;
                                                                    }
                                                                    randomAccessFile2.getFD().sync();
                                                                    randomAccessFile2.close();
                                                                    if (!kotlin.jvm.internal.m.a(m(archive, "SHA-256", aVar), str6)) {
                                                                        throw new IllegalStateException("Check failed.");
                                                                    }
                                                                    bkVar = new bk(file2, i18, str6, m(file2, "SHA-256", aVar));
                                                                    break;
                                                                } catch (Throwable th12) {
                                                                    try {
                                                                        throw th12;
                                                                    } catch (Throwable th13) {
                                                                        v6.a.e(randomAccessFile2, th12);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Exception e11) {
                                                                file2.delete();
                                                                throw e11;
                                                            }
                                                        }
                                                        file2 = file3;
                                                    } catch (Exception unused) {
                                                    }
                                                    bkVar = null;
                                                    break;
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    iOException2 = iOException2;
                                                    str2 = str2;
                                                    file2 = file3;
                                                    th2 = th;
                                                    throw th2;
                                                }
                                                th2 = th;
                                                iOException2 = iOException2;
                                                str2 = str2;
                                                file2 = file3;
                                                throw th2;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            ejVar = ejVar2;
                                            iOException2 = iOException2;
                                            z2 = z8;
                                        }
                                        str2 = str2;
                                        file2 = file3;
                                    } catch (Throwable th16) {
                                        th = th16;
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    ejVar = ejVar2;
                                    iOException2 = iOException2;
                                    z2 = z8;
                                    str2 = "CORRUPT_ARCHIVE";
                                    file2 = file3;
                                }
                                throw th2;
                            } catch (Throwable th18) {
                                try {
                                    v6.a.e(randomAccessFile, th2);
                                    throw th18;
                                } catch (Exception unused2) {
                                    bkVar = null;
                                    if (bkVar == null) {
                                        iOException = iOException2;
                                        if (z2) {
                                        }
                                        throw iOException;
                                    }
                                    try {
                                        return new fj(s(bkVar.f3325a, file, ejVar, true, aVar, 16), bkVar);
                                    } finally {
                                        file2.delete();
                                    }
                                }
                            }
                            th2 = th;
                        } catch (Exception unused3) {
                            ejVar = ejVar2;
                            iOException2 = iOException2;
                            z2 = z8;
                            str2 = "CORRUPT_ARCHIVE";
                            file2 = file3;
                            bkVar = null;
                            if (bkVar == null) {
                                return new fj(s(bkVar.f3325a, file, ejVar, true, aVar, 16), bkVar);
                            }
                            iOException = iOException2;
                            if (z2 && ((iOException instanceof EOFException) || (iOException instanceof ZipException))) {
                                throw new sc(str2, "The modpack archive contains damaged compressed data. Try another release.", wf.z.p0(new vf.g("archiveFormat", "ZIP"), new vf.g("failureType", iOException.getClass().getSimpleName())));
                            }
                            throw iOException;
                        }
                    } catch (CancellationException e12) {
                        throw e12;
                    }
                    if (bkVar == null) {
                        return new fj(s(bkVar.f3325a, file, ejVar, true, aVar, 16), bkVar);
                    }
                    iOException = iOException2;
                    if (z2) {
                    }
                    throw iOException;
                }
            } catch (IOException e13) {
                e = e13;
                ejVar2 = ejVar2;
            }
        } catch (IOException e14) {
            e = e14;
            aVar = aVar;
        }
    }

    public static final boolean u0(jb jbVar) {
        return sg.r.Y(jbVar.f4056a, "mods/", false) && sg.r.P(jbVar.f4056a, ".jar", true);
    }

    public static File v(File directory, String name) throws be {
        kotlin.jvm.internal.m.f(directory, "directory");
        kotlin.jvm.internal.m.f(name, "name");
        za zaVar = za.f5422a;
        za.e(name);
        File file = new File(directory, name);
        if (kotlin.jvm.internal.m.a(file.getCanonicalFile(), new File(directory.getCanonicalFile(), name)) && kotlin.jvm.internal.m.a(file.getCanonicalFile().getParentFile(), directory.getCanonicalFile())) {
            return file;
        }
        throw new be("Unsafe plugin path. Symbolic links are not managed.", null);
    }

    public static final String v0(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbP = l.c.p(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbP.append(cCharAt);
            }
        }
        return sbP.toString();
    }

    public static boolean w(String str, String str2) {
        if (kotlin.jvm.internal.m.a(str, "1.19.2") && (str2 == null || str2.equals("0.25.0-beta.1"))) {
            return true;
        }
        if (wf.m.e0(wf.l.W(new String[]{"1.18.2", "1.19.2"}), str)) {
            return str2 == null || str2.equals("0.20.0-beta.4");
        }
        return false;
    }

    public static final Object w0(sb sbVar, kg.e eVar, q7 q7Var, jb jbVar, ag.c cVar) {
        long j10;
        rb rbVar = (rb) sbVar.f4841a.get(jbVar.f4056a);
        if (rbVar != null) {
            if (!kotlin.jvm.internal.m.a(rbVar.f4762a.f4058c, jbVar.f4058c)) {
                rbVar = null;
            }
            if (rbVar != null) {
                File file = rbVar.f4763b;
                if (q7Var == q7.f4674c) {
                    j10 = 268435456;
                } else {
                    j10 = wf.m.e0(wf.l.W(new q7[]{q7.f4673b, q7.f4672a}), q7Var) ? 134217728L : 16777216L;
                }
                return d9.a.k(file, jbVar, j10, q7Var);
            }
        }
        return eVar.invoke(jbVar, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    public static void x(InputStream inputStream, File file, File file2, vk vkVar, z3 z3Var) {
        ?? E;
        File file3 = file2;
        vk vkVar2 = vkVar;
        vkVar2.a();
        if (file3.exists()) {
            throw new IllegalStateException("Check failed.");
        }
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File file4 = new File(file, "world-import-" + UUID.randomUUID());
        if (!file4.mkdir()) {
            throw new IllegalStateException("Check failed.");
        }
        try {
            HashSet hashSet = new HashSet();
            ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
            long j10 = 0;
            while (true) {
                try {
                    z3Var.invoke();
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    boolean z2 = true;
                    boolean z8 = false;
                    if (nextEntry == null) {
                        zipInputStream.close();
                        boolean zIsFile = new File(file4, ".mchost-backup-v1").isFile();
                        if (!zIsFile) {
                            File[] fileArrListFiles = file4.listFiles();
                            if (fileArrListFiles == null) {
                                fileArrListFiles = new File[0];
                            }
                            for (File file5 : fileArrListFiles) {
                                if (!kotlin.jvm.internal.m.a(file5.getName(), "world")) {
                                    throw new IllegalStateException("This is not a primary world backup.");
                                }
                            }
                        }
                        File file6 = zIsFile ? file4 : new File(file4, "world");
                        sg.i iVar = yk.f5393a;
                        wk wkVarH = yk.h(file6, z3Var);
                        List<String> list = wkVarH.f5226d;
                        if (list == null) {
                            z2 = false;
                        }
                        if (z2 != zIsFile) {
                            throw new IllegalStateException("This is not a primary world backup.");
                        }
                        vk vkVar3 = wkVarH.f5225c;
                        if (vkVar3 == null) {
                            throw new IllegalStateException("This archive has no recorded Paper version.");
                        }
                        String serverId = vkVar2.f5123a;
                        String minecraft = vkVar3.f5124b;
                        int i4 = vkVar3.f5125c;
                        int i10 = vkVar3.f5126d;
                        String jarSha256 = vkVar3.f5127e;
                        kotlin.jvm.internal.m.f(serverId, "serverId");
                        kotlin.jvm.internal.m.f(minecraft, "minecraft");
                        kotlin.jvm.internal.m.f(jarSha256, "jarSha256");
                        if (!new vk(i4, i10, serverId, minecraft, jarSha256).equals(vkVar2)) {
                            throw new IllegalStateException("Choose a server with the same Minecraft, Paper build and Java version as this backup.");
                        }
                        if (list != null) {
                            E = new ArrayList(wf.n.T(list, 10));
                            for (String str : list) {
                                E.add(new vf.g(str, new File(file4, str)));
                            }
                        } else {
                            E = th.E(new vf.g("world", file6));
                        }
                        if (new File((File) ((vf.g) wf.m.k0(E)).f34446b, "level.dat").isFile()) {
                            if (!E.isEmpty()) {
                                Iterator it = E.iterator();
                                while (it.hasNext()) {
                                    File file7 = (File) ((vf.g) it.next()).f34446b;
                                    if (new File(file7, "plugins").exists() || new File(file7, "server.jar").exists()) {
                                    }
                                }
                            }
                            if (zIsFile) {
                                sg.i iVar2 = yk.f5393a;
                                yk.c(E, file3, vkVar2, z3Var);
                            } else {
                                sg.i iVar3 = yk.f5393a;
                                yk.b(file6, file3, vkVar2, z3Var);
                            }
                            hg.l.u(file4);
                            return;
                        }
                        throw new IllegalStateException("This is not a primary world backup.");
                    }
                    String name = nextEntry.getName();
                    char c10 = '/';
                    if (kotlin.jvm.internal.m.a(name, ".mchost-backup-v1")) {
                        kotlin.jvm.internal.m.c(name);
                        if (sg.k.f0(name, '\\')) {
                        }
                    } else {
                        kotlin.jvm.internal.m.c(name);
                        if (sg.k.f0(name, '/')) {
                            sg.i iVar4 = yk.f5393a;
                            if (yk.i(sg.k.P0(name, '/'))) {
                                kotlin.jvm.internal.m.c(name);
                                if (sg.k.f0(name, '\\') && !sg.k.f0(name, ':') && !sg.k.f0(name, (char) 0) && name.length() <= 2048) {
                                    String strC0 = sg.k.C0(name, "/");
                                    if (!strC0.equals(sg.k.P0(name, '/')) || !nextEntry.isDirectory()) {
                                        List<String> listG0 = sg.k.G0(strC0, new char[]{'/'}, 6);
                                        if (!listG0.isEmpty()) {
                                            for (String str2 : listG0) {
                                                char c11 = c10;
                                                if (str2.length() > 0) {
                                                    boolean z10 = z8;
                                                    if (!str2.equals(".") && !str2.equals("..")) {
                                                        z8 = z10;
                                                        c10 = c11;
                                                    }
                                                }
                                                throw new IllegalStateException("Unsafe or duplicate archive entry.");
                                            }
                                        }
                                        char c12 = c10;
                                        boolean z11 = z8;
                                        char[] cArr = new char[1];
                                        cArr[z11 ? 1 : 0] = c12;
                                        if (sg.k.G0(strC0, cArr, 6).size() <= 65) {
                                            Locale ROOT = Locale.ROOT;
                                            kotlin.jvm.internal.m.e(ROOT, "ROOT");
                                            String lowerCase = strC0.toLowerCase(ROOT);
                                            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                            if (hashSet.add(lowerCase)) {
                                                if (hashSet.size() > 100001) {
                                                    throw new IllegalStateException("Too many world files.");
                                                }
                                                File file8 = new File(file4, strC0);
                                                String canonicalPath = file8.getCanonicalPath();
                                                kotlin.jvm.internal.m.e(canonicalPath, "getCanonicalPath(...)");
                                                if (!sg.r.Y(canonicalPath, file4.getCanonicalPath() + File.separator, z11)) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                if (!nextEntry.isDirectory()) {
                                                    File parentFile = file8.getParentFile();
                                                    kotlin.jvm.internal.m.c(parentFile);
                                                    if (!parentFile.mkdirs()) {
                                                        File parentFile2 = file8.getParentFile();
                                                        kotlin.jvm.internal.m.c(parentFile2);
                                                        if (!parentFile2.isDirectory()) {
                                                            throw new IllegalStateException("Check failed.");
                                                        }
                                                    }
                                                    if (file8.exists()) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file8);
                                                    long j11 = 4294967296L - j10;
                                                    try {
                                                        byte[] bArr = new byte[65536];
                                                        long j12 = 0;
                                                        while (true) {
                                                            z3Var.invoke();
                                                            if (file4.getUsableSpace() <= 33554432) {
                                                                throw new IllegalStateException("Not enough free storage.");
                                                            }
                                                            int i11 = zipInputStream.read(bArr);
                                                            if (i11 < 0) {
                                                                j10 += j12;
                                                                fileOutputStream.getFD().sync();
                                                                fileOutputStream.close();
                                                                break;
                                                            } else {
                                                                long j13 = i11;
                                                                if (j12 > j11 - j13) {
                                                                    throw new IllegalStateException("World archive exceeds the storage limit.");
                                                                }
                                                                fileOutputStream.write(bArr, 0, i11);
                                                                j12 += j13;
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            v6.a.e(fileOutputStream, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                } else if (!file8.mkdirs() && !file8.isDirectory()) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                zipInputStream.closeEntry();
                                                file3 = file2;
                                                vkVar2 = vkVar;
                                            }
                                        }
                                        throw new IllegalStateException("Unsafe or duplicate archive entry.");
                                    }
                                    zipInputStream.closeEntry();
                                }
                            }
                        }
                    }
                    throw new IllegalStateException("Invalid world archive path.");
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(zipInputStream, th4);
                        throw th5;
                    }
                }
                hg.l.u(file4);
                throw th;
            }
        } catch (Throwable th6) {
            hg.l.u(file4);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x0(kg.e eVar, jb jbVar, cg.c cVar) {
        qg qgVar;
        w4 w4Var;
        if (cVar instanceof qg) {
            qgVar = (qg) cVar;
            int i4 = qgVar.f4711c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                qgVar.f4711c = i4 - Integer.MIN_VALUE;
            } else {
                qgVar = new qg(cVar);
            }
        } else {
            qgVar = new qg(cVar);
        }
        Object objInvoke = qgVar.f4710b;
        Object obj = bg.a.f2840a;
        int i10 = qgVar.f4711c;
        if (i10 == 0) {
            n5.y(objInvoke);
            qgVar.f4709a = jbVar;
            qgVar.f4711c = 1;
            objInvoke = eVar.invoke(jbVar, qgVar);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jbVar = qgVar.f4709a;
            n5.y(objInvoke);
        }
        hk hkVar = (hk) objInvoke;
        if (hkVar == null || hkVar.f3917a != jbVar.f4057b || !kotlin.jvm.internal.m.a(hkVar.f3937v, jbVar.f4056a) || !kotlin.jvm.internal.m.a(hkVar.f3938w, jbVar.f4058c) || !kotlin.jvm.internal.m.a(hkVar.f3939x, jbVar.f4059d) || !hkVar.f3926k.isEmpty() || (w4Var = hkVar.j) == null) {
            return null;
        }
        s4 s4Var = w4Var.f5157c;
        if (s4Var == null || (s4Var.f4809a.equals(w4Var.f5155a) && s4Var.f4810b.equals(w4Var.f5156b) && s4Var.f4813e.equals(w4Var.f5158d) && s4Var.f4811c.isEmpty() && s4Var.f4812d.isEmpty())) {
            return w4Var;
        }
        return null;
    }

    public static File y(File extracted) {
        kotlin.jvm.internal.m.f(extracted, "extracted");
        int i4 = 0;
        Object obj = extracted;
        while (i4 < 2) {
            File file = (File) obj;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (!kotlin.jvm.internal.m.a(file2.getName(), "__MACOSX")) {
                    arrayList.add(file2);
                }
            }
            if (arrayList.size() == 1 && ((File) arrayList.get(0)).isDirectory() && !new File(file, "mods").isDirectory()) {
                obj = arrayList.get(0);
                kotlin.jvm.internal.m.e(obj, "get(...)");
            }
            i4++;
            obj = obj;
        }
        return (File) obj;
    }

    public static Long y0(File file, String str, String str2) {
        Object objI;
        String str3;
        String string;
        Long lC0;
        File fileN = N(file, str);
        if (!fileN.isFile() || fileN.length() > 256) {
            return null;
        }
        try {
            objI = sg.k.x0(hg.l.A(fileN));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        List list = (List) objI;
        if (list == null || (str3 = (String) wf.m.n0(1, list)) == null || (string = sg.k.V0(str3).toString()) == null || (lC0 = sg.r.c0(string)) == null) {
            return null;
        }
        long jLongValue = lC0.longValue();
        if (!kotlin.jvm.internal.m.a(sg.k.V0((String) list.get(0)).toString(), str2) || jLongValue <= 0) {
            return null;
        }
        return lC0;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x034b A[Catch: all -> 0x02a1, TryCatch #0 {all -> 0x02a1, blocks: (B:84:0x01d3, B:88:0x020f, B:90:0x021d, B:92:0x0248, B:102:0x029d, B:114:0x02bc, B:116:0x02c2, B:118:0x02ca, B:120:0x02d2, B:121:0x02db, B:123:0x02e1, B:128:0x0333, B:130:0x0342, B:134:0x034b, B:140:0x035a, B:143:0x0363, B:126:0x032c, B:144:0x0368, B:156:0x03a4, B:158:0x03a8, B:164:0x03b5, B:166:0x03cc, B:187:0x044c, B:193:0x0477, B:194:0x047a, B:147:0x0375, B:150:0x0380, B:151:0x038b, B:154:0x039e, B:110:0x02a9, B:111:0x02ac, B:195:0x047b, B:196:0x0492, B:197:0x0493, B:198:0x04a7, B:200:0x04ad, B:202:0x04ba, B:204:0x04da, B:206:0x04e2, B:208:0x04ea, B:218:0x04fe, B:219:0x0502, B:220:0x0517, B:222:0x051d, B:223:0x052b, B:93:0x024c, B:94:0x0264, B:96:0x026a, B:98:0x0278, B:99:0x0281, B:100:0x0289, B:101:0x028a, B:191:0x0475, B:108:0x02a7, B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:244:0x01d3, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0357  */
    /* JADX WARN: Code duplicated, block: B:140:0x035a A[Catch: all -> 0x02a1, TryCatch #0 {all -> 0x02a1, blocks: (B:84:0x01d3, B:88:0x020f, B:90:0x021d, B:92:0x0248, B:102:0x029d, B:114:0x02bc, B:116:0x02c2, B:118:0x02ca, B:120:0x02d2, B:121:0x02db, B:123:0x02e1, B:128:0x0333, B:130:0x0342, B:134:0x034b, B:140:0x035a, B:143:0x0363, B:126:0x032c, B:144:0x0368, B:156:0x03a4, B:158:0x03a8, B:164:0x03b5, B:166:0x03cc, B:187:0x044c, B:193:0x0477, B:194:0x047a, B:147:0x0375, B:150:0x0380, B:151:0x038b, B:154:0x039e, B:110:0x02a9, B:111:0x02ac, B:195:0x047b, B:196:0x0492, B:197:0x0493, B:198:0x04a7, B:200:0x04ad, B:202:0x04ba, B:204:0x04da, B:206:0x04e2, B:208:0x04ea, B:218:0x04fe, B:219:0x0502, B:220:0x0517, B:222:0x051d, B:223:0x052b, B:93:0x024c, B:94:0x0264, B:96:0x026a, B:98:0x0278, B:99:0x0281, B:100:0x0289, B:101:0x028a, B:191:0x0475, B:108:0x02a7, B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:244:0x01d3, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0360  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b5 A[Catch: all -> 0x02a1, TryCatch #0 {all -> 0x02a1, blocks: (B:84:0x01d3, B:88:0x020f, B:90:0x021d, B:92:0x0248, B:102:0x029d, B:114:0x02bc, B:116:0x02c2, B:118:0x02ca, B:120:0x02d2, B:121:0x02db, B:123:0x02e1, B:128:0x0333, B:130:0x0342, B:134:0x034b, B:140:0x035a, B:143:0x0363, B:126:0x032c, B:144:0x0368, B:156:0x03a4, B:158:0x03a8, B:164:0x03b5, B:166:0x03cc, B:187:0x044c, B:193:0x0477, B:194:0x047a, B:147:0x0375, B:150:0x0380, B:151:0x038b, B:154:0x039e, B:110:0x02a9, B:111:0x02ac, B:195:0x047b, B:196:0x0492, B:197:0x0493, B:198:0x04a7, B:200:0x04ad, B:202:0x04ba, B:204:0x04da, B:206:0x04e2, B:208:0x04ea, B:218:0x04fe, B:219:0x0502, B:220:0x0517, B:222:0x051d, B:223:0x052b, B:93:0x024c, B:94:0x0264, B:96:0x026a, B:98:0x0278, B:99:0x0281, B:100:0x0289, B:101:0x028a, B:191:0x0475, B:108:0x02a7, B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:244:0x01d3, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03cc A[Catch: all -> 0x02a1, TRY_LEAVE, TryCatch #0 {all -> 0x02a1, blocks: (B:84:0x01d3, B:88:0x020f, B:90:0x021d, B:92:0x0248, B:102:0x029d, B:114:0x02bc, B:116:0x02c2, B:118:0x02ca, B:120:0x02d2, B:121:0x02db, B:123:0x02e1, B:128:0x0333, B:130:0x0342, B:134:0x034b, B:140:0x035a, B:143:0x0363, B:126:0x032c, B:144:0x0368, B:156:0x03a4, B:158:0x03a8, B:164:0x03b5, B:166:0x03cc, B:187:0x044c, B:193:0x0477, B:194:0x047a, B:147:0x0375, B:150:0x0380, B:151:0x038b, B:154:0x039e, B:110:0x02a9, B:111:0x02ac, B:195:0x047b, B:196:0x0492, B:197:0x0493, B:198:0x04a7, B:200:0x04ad, B:202:0x04ba, B:204:0x04da, B:206:0x04e2, B:208:0x04ea, B:218:0x04fe, B:219:0x0502, B:220:0x0517, B:222:0x051d, B:223:0x052b, B:93:0x024c, B:94:0x0264, B:96:0x026a, B:98:0x0278, B:99:0x0281, B:100:0x0289, B:101:0x028a, B:191:0x0475, B:108:0x02a7, B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:244:0x01d3, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03de A[Catch: all -> 0x03ef, TryCatch #6 {all -> 0x03ef, blocks: (B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:255:0x03d0, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03ea A[Catch: all -> 0x03ef, TryCatch #6 {all -> 0x03ef, blocks: (B:167:0x03d0, B:169:0x03de, B:171:0x03ea, B:175:0x03f4, B:179:0x0403, B:180:0x042a, B:185:0x0434, B:186:0x044b, B:189:0x045d, B:190:0x0474), top: B:255:0x03d0, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:264:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x04a7 A[SYNTHETIC] */
    public static he z(File file, String minecraft, int i4, boolean z2) throws be {
        boolean z8;
        boolean z10;
        String str;
        Integer num;
        Manifest manifest;
        yh.p0 p0Var;
        InputStream inputStreamQ;
        DataInputStream dataInputStream;
        int iIntValue;
        Object next;
        yh.p0 p0Var2;
        boolean z11;
        Integer numA0;
        vf.g gVar;
        int iIntValue2;
        boolean z12;
        Attributes mainAttributes;
        int iG;
        Collection collectionValues;
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        za zaVar = za.f5422a;
        vf.g gVarC = za.c(file);
        if (gVarC == null) {
            throw new be("Missing plugin descriptor.", null);
        }
        String str2 = (String) gVarC.f34445a;
        boolean zBooleanValue = ((Boolean) gVarC.f34446b).booleanValue();
        r4.c0 c0Var = new r4.c0();
        c0Var.f31308e = new zb.d(14);
        c0Var.f31304a = true;
        c0Var.f31305b = 20;
        c0Var.f31306c = 20;
        c0Var.f31307d = 262144;
        ArrayList arrayList = new ArrayList();
        try {
            boolean z13 = !zBooleanValue;
            ic.v vVar = new ic.v(new ie(c0Var, z13));
            jj.b bVar = new jj.b(new StringReader(str2));
            r4.c0 c0Var2 = (r4.c0) vVar.f23816e;
            C0(new zi.a(new ij.e(bVar, c0Var2), (lj.a) vVar.f23814c, c0Var2).b(), arrayList, z13);
            Object objE = vVar.e(str2);
            Map map = objE instanceof Map ? (Map) objE : null;
            if (map == null) {
                throw new be("Plugin descriptor must be a mapping.", null);
            }
            String strG = G(MediationMetaData.KEY_NAME, map);
            if (strG != null) {
                String str3 = !sg.k.s0(strG) ? strG : null;
                if (str3 != null) {
                    String strG2 = G("main", map);
                    if (strG2 == null) {
                        throw new be(str3.concat(" has no entry point."), null);
                    }
                    Set setR0 = wf.m.R0(F("depend", map));
                    Set setR1 = wf.m.R0(F("softdepend", map));
                    Object obj = map.get("dependencies");
                    Map map2 = obj instanceof Map ? (Map) obj : null;
                    if (map2 != null && (collectionValues = map2.values()) != null) {
                        for (Object obj2 : collectionValues) {
                            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
                            if (map3 != null) {
                                for (Map.Entry entry : map3.entrySet()) {
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (key instanceof String) {
                                        Map map4 = value instanceof Map ? (Map) value : null;
                                        if (map4 != null ? kotlin.jvm.internal.m.a(map4.get("required"), Boolean.FALSE) : false) {
                                            setR1.add(key);
                                        } else {
                                            setR0.add(key);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ArrayList arrayListP0 = wf.m.P0(arrayList);
                    String strG3 = G("api-version", map);
                    if (strG3 != null) {
                        ArrayList arrayListP = P(strG3);
                        ArrayList arrayListP2 = P(minecraft);
                        if (z2 && arrayListP != null && arrayListP2 != null) {
                            int iMax = Math.max(arrayListP.size(), arrayListP2.size());
                            int i10 = 0;
                            while (true) {
                                if (i10 >= iMax) {
                                    iG = 0;
                                    break;
                                }
                                int i11 = iMax;
                                iG = kotlin.jvm.internal.m.g(((Number) ((i10 < 0 || i10 >= arrayListP.size()) ? 0 : arrayListP.get(i10))).intValue(), ((Number) ((i10 < 0 || i10 >= arrayListP2.size()) ? 0 : arrayListP2.get(i10))).intValue());
                                if (iG != 0) {
                                    break;
                                }
                                i10++;
                                iMax = i11;
                            }
                            if (iG > 0) {
                                throw new be(str3 + " requires Paper API " + strG3 + "; this server uses " + minecraft + '.', null);
                            }
                        }
                        if (arrayListP == null) {
                            arrayListP0.add("Paper API requirement needs runtime verification.");
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    yh.o0 o0VarK = yh.s0.k();
                    o0VarK.f21233e = new ei.a(file);
                    yh.s0 s0VarX = o0VarK.x();
                    try {
                        Enumeration enumeration = Collections.enumeration(s0VarX.f36752a);
                        kotlin.jvm.internal.m.e(enumeration, "getEntries(...)");
                        List<yh.p0> listK = rg.l.K(rg.l.B(new h1.g0(enumeration)));
                        ArrayList arrayListH = wf.l.H(new String[]{strG2, G("bootstrapper", map), G("loader", map), G("paper-plugin-loader", map)});
                        int size = arrayListH.size();
                        int i12 = 0;
                        Integer numValueOf = null;
                        while (i12 < size) {
                            Object obj3 = arrayListH.get(i12);
                            i12++;
                            String str4 = (String) obj3;
                            if (!B0(str4)) {
                                throw new be(str3 + " has an invalid entry point.", null);
                            }
                            listK = listK;
                            StringBuilder sb2 = new StringBuilder();
                            arrayListH = arrayListH;
                            size = size;
                            sb2.append(sg.r.U(str4, '.', '/'));
                            sb2.append(".class");
                            String literal = sb2.toString();
                            yh.p0 p0VarI = s0VarX.I(literal);
                            yh.p0 p0VarI2 = s0VarX.I("META-INF/MANIFEST.MF");
                            if (p0VarI2 != null) {
                                InputStream inputStreamQ2 = s0VarX.Q(p0VarI2);
                                try {
                                    kotlin.jvm.internal.m.c(inputStreamQ2);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                    while (true) {
                                        int i13 = inputStreamQ2.read(bArr);
                                        if (i13 < 0) {
                                            str = strG3;
                                            num = numValueOf;
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                                            manifest = new Manifest(new ByteArrayInputStream(byteArray));
                                            inputStreamQ2.close();
                                            break;
                                        }
                                        String str5 = strG3;
                                        Integer num2 = numValueOf;
                                        if (byteArrayOutputStream.size() + i13 > 1048576) {
                                            throw new be("Plugin manifest is too large.", null);
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i13);
                                        numValueOf = num2;
                                        strG3 = str5;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            v6.a.e(s0VarX, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        v6.a.e(inputStreamQ2, th3);
                                        throw th4;
                                    }
                                }
                            }
                            str = strG3;
                            num = numValueOf;
                            manifest = null;
                            if (sg.r.R((manifest == null || (mainAttributes = manifest.getMainAttributes()) == null) ? null : mainAttributes.getValue("Multi-Release"), AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE)) {
                                ArrayList arrayList3 = new ArrayList();
                                for (yh.p0 p0Var3 : listK) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("META-INF/versions/([0-9]+)/");
                                    kotlin.jvm.internal.m.f(literal, "literal");
                                    String strQuote = Pattern.quote(literal);
                                    kotlin.jvm.internal.m.e(strQuote, "quote(...)");
                                    sb3.append(strQuote);
                                    String pattern = sb3.toString();
                                    kotlin.jvm.internal.m.f(pattern, "pattern");
                                    Pattern patternCompile = Pattern.compile(pattern);
                                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                    String name = p0Var3.getName();
                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                    Matcher matcher = patternCompile.matcher(name);
                                    kotlin.jvm.internal.m.e(matcher, "matcher(...)");
                                    sg.g gVar2 = !matcher.matches() ? null : new sg.g(matcher, name);
                                    if (gVar2 != null) {
                                        z11 = true;
                                        String str6 = (String) ((sg.f) gVar2.a()).get(1);
                                        numA0 = str6 != null ? sg.r.a0(str6) : null;
                                        if (numA0 == null) {
                                            gVar = null;
                                        } else {
                                            iIntValue2 = numA0.intValue();
                                            if (9 <= iIntValue2 || iIntValue2 > i4) {
                                                z12 = false;
                                            } else {
                                                z12 = z11;
                                            }
                                            if (z12) {
                                                gVar = new vf.g(numA0, p0Var3);
                                            } else {
                                                gVar = null;
                                            }
                                        }
                                        if (gVar != null) {
                                            arrayList3.add(gVar);
                                        }
                                    } else {
                                        z11 = true;
                                    }
                                    if (numA0 == null) {
                                        gVar = null;
                                    } else {
                                        iIntValue2 = numA0.intValue();
                                        if (9 <= iIntValue2) {
                                            z12 = false;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z12) {
                                            gVar = new vf.g(numA0, p0Var3);
                                        } else {
                                            gVar = null;
                                        }
                                    }
                                    if (gVar != null) {
                                        arrayList3.add(gVar);
                                    }
                                }
                                Iterator it = arrayList3.iterator();
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        int iIntValue3 = ((Number) ((vf.g) next).f34445a).intValue();
                                        do {
                                            Object next2 = it.next();
                                            int iIntValue4 = ((Number) ((vf.g) next2).f34445a).intValue();
                                            if (iIntValue3 < iIntValue4) {
                                                next = next2;
                                                iIntValue3 = iIntValue4;
                                            }
                                        } while (it.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                vf.g gVar3 = (vf.g) next;
                                if (gVar3 != null && (p0Var2 = (yh.p0) gVar3.f34446b) != null) {
                                    p0Var = p0Var2;
                                }
                                if (p0Var == null) {
                                    arrayListP0.add("Entry point requires runtime verification.");
                                    numValueOf = num;
                                } else {
                                    inputStreamQ = s0VarX.Q(p0Var);
                                    try {
                                        dataInputStream = new DataInputStream(inputStreamQ);
                                        if (dataInputStream.readInt() == -889275714) {
                                            throw new be(str3 + " has an invalid class header.", null);
                                        }
                                        int unsignedShort = dataInputStream.readUnsignedShort();
                                        int unsignedShort2 = dataInputStream.readUnsignedShort() - 44;
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        numValueOf = Integer.valueOf(Math.max(iIntValue, unsignedShort2));
                                        if (!z2 && unsignedShort2 > i4) {
                                            throw new be(str3 + " requires Java " + unsignedShort2 + "; this server runs Java " + i4 + '.', null);
                                        }
                                        if (!z2 && unsignedShort == 65535) {
                                            throw new be(str3 + " uses preview Java classes, unsupported by this server runtime.", null);
                                        }
                                        v6.a.e(inputStreamQ, null);
                                    } catch (Throwable th5) {
                                        try {
                                            throw th5;
                                        } catch (Throwable th6) {
                                            v6.a.e(inputStreamQ, th5);
                                            throw th6;
                                        }
                                    }
                                }
                                strG3 = str;
                            }
                            p0Var = p0VarI;
                            if (p0Var == null) {
                                arrayListP0.add("Entry point requires runtime verification.");
                                numValueOf = num;
                            } else {
                                inputStreamQ = s0VarX.Q(p0Var);
                                dataInputStream = new DataInputStream(inputStreamQ);
                                if (dataInputStream.readInt() == -889275714) {
                                    throw new be(str3 + " has an invalid class header.", null);
                                }
                                int unsignedShort3 = dataInputStream.readUnsignedShort();
                                int unsignedShort4 = dataInputStream.readUnsignedShort() - 44;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numValueOf = Integer.valueOf(Math.max(iIntValue, unsignedShort4));
                                if (!z2) {
                                }
                                if (!z2) {
                                }
                                v6.a.e(inputStreamQ, null);
                            }
                            strG3 = str;
                        }
                        List list = listK;
                        Set set = setR0;
                        Set set2 = setR1;
                        String str7 = strG3;
                        Integer num3 = numValueOf;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : list) {
                            yh.p0 p0Var4 = (yh.p0) obj4;
                            if (p0Var4.isDirectory()) {
                                z8 = false;
                            } else {
                                String name2 = p0Var4.getName();
                                kotlin.jvm.internal.m.e(name2, "getName(...)");
                                Locale ROOT = Locale.ROOT;
                                kotlin.jvm.internal.m.e(ROOT, "ROOT");
                                String lowerCase = name2.toLowerCase(ROOT);
                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                z8 = false;
                                if (sg.r.P(lowerCase, ".so", false) || sg.r.P(lowerCase, ".dll", false) || sg.r.P(lowerCase, ".dylib", false) || sg.r.P(lowerCase, ".exe", false)) {
                                    z10 = true;
                                }
                                if (z10) {
                                    arrayList4.add(obj4);
                                }
                            }
                            z10 = z8;
                            if (z10) {
                                arrayList4.add(obj4);
                            }
                        }
                        List listI0 = wf.m.I0(arrayList4, 100);
                        ArrayList arrayList5 = new ArrayList(wf.n.T(listI0, 10));
                        Iterator it2 = listI0.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((yh.p0) it2.next()).getName());
                        }
                        wf.r.Y(arrayList5, arrayList2);
                        s0VarX.close();
                        if (!arrayList2.isEmpty()) {
                            arrayListP0.add("Includes native components; Android compatibility is not verified by file presence.");
                        }
                        return new he(str3, set, set2, F("provides", map), str7, num3, arrayList2, wf.m.N0(F("libraries", map)), wf.m.f0(arrayListP0));
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            }
            throw new be("Plugin descriptor has no name.", null);
        } catch (Exception e10) {
            throw new be("Invalid or unsafe plugin descriptor.", e10);
        }
    }

    public static boolean z0(hk hkVar) {
        w3 w3Var = hkVar.f3934s;
        Map map = hkVar.D;
        if (w3Var == null || !hkVar.f3923g || hkVar.f3920d == null || !wf.l.W(new String[]{"*", "server"}).contains(w3Var.f5152c)) {
            return false;
        }
        if (w3Var.f5153d == null && hkVar.E == null) {
            return false;
        }
        return map.isEmpty() || kotlin.jvm.internal.m.a(map.get(w3Var.f5150a), hj.r(w3Var.f5151b));
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0651 A[Catch: JSONException -> 0x0237, TryCatch #1 {JSONException -> 0x0237, blocks: (B:203:0x064b, B:205:0x0651, B:207:0x067d, B:209:0x068d, B:210:0x06a0, B:166:0x0530, B:167:0x053f, B:169:0x0545, B:172:0x0556, B:174:0x055c, B:175:0x0561, B:176:0x0581, B:178:0x058a, B:179:0x0599, B:181:0x05a5, B:183:0x05b6, B:185:0x05bc, B:187:0x05c5, B:190:0x05d2, B:192:0x05d9, B:196:0x05f4, B:160:0x04e6, B:162:0x04ee, B:202:0x0631, B:82:0x0243, B:83:0x0254, B:85:0x025a, B:92:0x0286, B:88:0x027c, B:93:0x028e, B:99:0x02aa, B:72:0x021e, B:74:0x0228, B:96:0x029b, B:98:0x02a7, B:100:0x02b8, B:101:0x02eb, B:103:0x02f4, B:104:0x0303, B:106:0x030f, B:108:0x0322, B:109:0x0326, B:110:0x0340, B:112:0x0349, B:113:0x0358, B:115:0x0364, B:118:0x0382, B:119:0x0386, B:121:0x038c, B:123:0x039e, B:126:0x03a7, B:128:0x03ad, B:131:0x03be, B:133:0x03c8, B:135:0x03ce, B:137:0x03da, B:139:0x03e2, B:141:0x03f6, B:143:0x0402, B:144:0x0406, B:145:0x0416, B:147:0x041c, B:149:0x0428, B:151:0x0436, B:153:0x043c, B:155:0x0444, B:156:0x044b, B:158:0x0471, B:159:0x04ad), top: B:269:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x067d A[Catch: JSONException -> 0x0237, TryCatch #1 {JSONException -> 0x0237, blocks: (B:203:0x064b, B:205:0x0651, B:207:0x067d, B:209:0x068d, B:210:0x06a0, B:166:0x0530, B:167:0x053f, B:169:0x0545, B:172:0x0556, B:174:0x055c, B:175:0x0561, B:176:0x0581, B:178:0x058a, B:179:0x0599, B:181:0x05a5, B:183:0x05b6, B:185:0x05bc, B:187:0x05c5, B:190:0x05d2, B:192:0x05d9, B:196:0x05f4, B:160:0x04e6, B:162:0x04ee, B:202:0x0631, B:82:0x0243, B:83:0x0254, B:85:0x025a, B:92:0x0286, B:88:0x027c, B:93:0x028e, B:99:0x02aa, B:72:0x021e, B:74:0x0228, B:96:0x029b, B:98:0x02a7, B:100:0x02b8, B:101:0x02eb, B:103:0x02f4, B:104:0x0303, B:106:0x030f, B:108:0x0322, B:109:0x0326, B:110:0x0340, B:112:0x0349, B:113:0x0358, B:115:0x0364, B:118:0x0382, B:119:0x0386, B:121:0x038c, B:123:0x039e, B:126:0x03a7, B:128:0x03ad, B:131:0x03be, B:133:0x03c8, B:135:0x03ce, B:137:0x03da, B:139:0x03e2, B:141:0x03f6, B:143:0x0402, B:144:0x0406, B:145:0x0416, B:147:0x041c, B:149:0x0428, B:151:0x0436, B:153:0x043c, B:155:0x0444, B:156:0x044b, B:158:0x0471, B:159:0x04ad), top: B:269:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x068d A[Catch: JSONException -> 0x0237, TryCatch #1 {JSONException -> 0x0237, blocks: (B:203:0x064b, B:205:0x0651, B:207:0x067d, B:209:0x068d, B:210:0x06a0, B:166:0x0530, B:167:0x053f, B:169:0x0545, B:172:0x0556, B:174:0x055c, B:175:0x0561, B:176:0x0581, B:178:0x058a, B:179:0x0599, B:181:0x05a5, B:183:0x05b6, B:185:0x05bc, B:187:0x05c5, B:190:0x05d2, B:192:0x05d9, B:196:0x05f4, B:160:0x04e6, B:162:0x04ee, B:202:0x0631, B:82:0x0243, B:83:0x0254, B:85:0x025a, B:92:0x0286, B:88:0x027c, B:93:0x028e, B:99:0x02aa, B:72:0x021e, B:74:0x0228, B:96:0x029b, B:98:0x02a7, B:100:0x02b8, B:101:0x02eb, B:103:0x02f4, B:104:0x0303, B:106:0x030f, B:108:0x0322, B:109:0x0326, B:110:0x0340, B:112:0x0349, B:113:0x0358, B:115:0x0364, B:118:0x0382, B:119:0x0386, B:121:0x038c, B:123:0x039e, B:126:0x03a7, B:128:0x03ad, B:131:0x03be, B:133:0x03c8, B:135:0x03ce, B:137:0x03da, B:139:0x03e2, B:141:0x03f6, B:143:0x0402, B:144:0x0406, B:145:0x0416, B:147:0x041c, B:149:0x0428, B:151:0x0436, B:153:0x043c, B:155:0x0444, B:156:0x044b, B:158:0x0471, B:159:0x04ad), top: B:269:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x06a0 A[Catch: JSONException -> 0x0237, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0237, blocks: (B:203:0x064b, B:205:0x0651, B:207:0x067d, B:209:0x068d, B:210:0x06a0, B:166:0x0530, B:167:0x053f, B:169:0x0545, B:172:0x0556, B:174:0x055c, B:175:0x0561, B:176:0x0581, B:178:0x058a, B:179:0x0599, B:181:0x05a5, B:183:0x05b6, B:185:0x05bc, B:187:0x05c5, B:190:0x05d2, B:192:0x05d9, B:196:0x05f4, B:160:0x04e6, B:162:0x04ee, B:202:0x0631, B:82:0x0243, B:83:0x0254, B:85:0x025a, B:92:0x0286, B:88:0x027c, B:93:0x028e, B:99:0x02aa, B:72:0x021e, B:74:0x0228, B:96:0x029b, B:98:0x02a7, B:100:0x02b8, B:101:0x02eb, B:103:0x02f4, B:104:0x0303, B:106:0x030f, B:108:0x0322, B:109:0x0326, B:110:0x0340, B:112:0x0349, B:113:0x0358, B:115:0x0364, B:118:0x0382, B:119:0x0386, B:121:0x038c, B:123:0x039e, B:126:0x03a7, B:128:0x03ad, B:131:0x03be, B:133:0x03c8, B:135:0x03ce, B:137:0x03da, B:139:0x03e2, B:141:0x03f6, B:143:0x0402, B:144:0x0406, B:145:0x0416, B:147:0x041c, B:149:0x0428, B:151:0x0436, B:153:0x043c, B:155:0x0444, B:156:0x044b, B:158:0x0471, B:159:0x04ad), top: B:269:0x0243 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x06ad A[Catch: JSONException -> 0x06aa, TryCatch #2 {JSONException -> 0x06aa, blocks: (B:235:0x0799, B:237:0x079d, B:239:0x07a1, B:241:0x07a7, B:242:0x07bb, B:244:0x07c1, B:246:0x07d7, B:227:0x073c, B:229:0x0742, B:231:0x0754, B:251:0x07f6, B:252:0x081e, B:253:0x081f, B:220:0x06e4, B:222:0x06e8, B:212:0x06a6, B:213:0x06a9, B:216:0x06ad, B:226:0x072d, B:224:0x0702, B:225:0x072c, B:255:0x082d, B:256:0x0836, B:257:0x0837, B:258:0x083f, B:259:0x0840, B:260:0x0848), top: B:268:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:219:0x06de  */
    /* JADX WARN: Code duplicated, block: B:222:0x06e8 A[Catch: JSONException -> 0x06aa, TryCatch #2 {JSONException -> 0x06aa, blocks: (B:235:0x0799, B:237:0x079d, B:239:0x07a1, B:241:0x07a7, B:242:0x07bb, B:244:0x07c1, B:246:0x07d7, B:227:0x073c, B:229:0x0742, B:231:0x0754, B:251:0x07f6, B:252:0x081e, B:253:0x081f, B:220:0x06e4, B:222:0x06e8, B:212:0x06a6, B:213:0x06a9, B:216:0x06ad, B:226:0x072d, B:224:0x0702, B:225:0x072c, B:255:0x082d, B:256:0x0836, B:257:0x0837, B:258:0x083f, B:259:0x0840, B:260:0x0848), top: B:268:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0702 A[Catch: JSONException -> 0x06aa, TryCatch #2 {JSONException -> 0x06aa, blocks: (B:235:0x0799, B:237:0x079d, B:239:0x07a1, B:241:0x07a7, B:242:0x07bb, B:244:0x07c1, B:246:0x07d7, B:227:0x073c, B:229:0x0742, B:231:0x0754, B:251:0x07f6, B:252:0x081e, B:253:0x081f, B:220:0x06e4, B:222:0x06e8, B:212:0x06a6, B:213:0x06a9, B:216:0x06ad, B:226:0x072d, B:224:0x0702, B:225:0x072c, B:255:0x082d, B:256:0x0836, B:257:0x0837, B:258:0x083f, B:259:0x0840, B:260:0x0848), top: B:268:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x052a -> B:166:0x0530). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x068d -> B:223:0x06f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x06de -> B:220:0x06e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x078f -> B:235:0x0799). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public java.lang.Object U(java.lang.String r38, kg.e r39, kg.e r40, cg.c r41) throws cf.sc {
        /*
            Method dump skipped, instruction units count: 2143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.U(java.lang.String, kg.e, kg.e, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0213  */
    /* JADX WARN: Code duplicated, block: B:137:0x0275  */
    /* JADX WARN: Code duplicated, block: B:190:0x0397 A[LOOP:5: B:164:0x0318->B:190:0x0397, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ad A[EDGE_INSN: B:198:0x03ad->B:212:0x03dc BREAK  A[LOOP:4: B:200:0x03b4->B:312:?]] */
    /* JADX WARN: Code duplicated, block: B:199:0x03af  */
    /* JADX WARN: Code duplicated, block: B:201:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:209:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:213:0x03de  */
    /* JADX WARN: Code duplicated, block: B:216:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:218:0x0405  */
    /* JADX WARN: Code duplicated, block: B:220:0x040f  */
    /* JADX WARN: Code duplicated, block: B:222:0x0413  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:245:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:247:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:251:0x0530  */
    /* JADX WARN: Code duplicated, block: B:254:0x053c  */
    /* JADX WARN: Code duplicated, block: B:256:0x0540  */
    /* JADX WARN: Code duplicated, block: B:258:0x0550  */
    /* JADX WARN: Code duplicated, block: B:260:0x058b  */
    /* JADX WARN: Code duplicated, block: B:262:0x0591  */
    /* JADX WARN: Code duplicated, block: B:270:0x059f  */
    /* JADX WARN: Code duplicated, block: B:272:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:274:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:276:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:305:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x03db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[LOOP:4: B:200:0x03b4->B:312:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x014b  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x0182  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e A[EDGE_INSN: B:81:0x018e->B:90:0x01b3 BREAK  A[LOOP:8: B:83:0x0195->B:87:0x01ae]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0190 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:79:0x0188, B:90:0x01b3, B:82:0x0190, B:84:0x0197), top: B:288:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0197 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:79:0x0188, B:90:0x01b3, B:82:0x0190, B:84:0x0197), top: B:288:0x0188 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ae A[LOOP:8: B:83:0x0195->B:87:0x01ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c2  */
    /* JADX WARN: Instruction removed from duplicated block: B:245:0x04c7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public Object Y(File root, String minecraft, q7 loader, String version, int i4, z6 z6Var, cg.c cVar) throws IOException {
        mg mgVar;
        boolean zBooleanValue;
        File fileT;
        boolean z2;
        pi piVarC;
        ArrayList arrayListC;
        boolean z8;
        char c10;
        boolean z10;
        int size;
        int i10;
        String str;
        boolean z11;
        boolean z12;
        char c11;
        File fileT2;
        Object obj;
        String str2;
        String str3;
        String str4;
        File file;
        File file2;
        File file3;
        ArrayList arrayList;
        int size2;
        int i11;
        int i12;
        Object obj2;
        int i13;
        String strO;
        Iterator it;
        boolean z13;
        boolean z14;
        boolean z15;
        int i14;
        File[] fileArrListFiles;
        int size3;
        int i15;
        int i16;
        File file4;
        lg lgVar;
        Object objI;
        Object obj3;
        int size4;
        int i17;
        int i18;
        File file5;
        boolean z16;
        ArrayList arrayList2;
        String strM;
        char c12;
        File file6;
        FileOutputStream fileOutputStream;
        pi piVarC2;
        char c13;
        if (cVar instanceof mg) {
            mgVar = (mg) cVar;
            int i19 = mgVar.D;
            if ((i19 & Integer.MIN_VALUE) != 0) {
                mgVar.D = i19 - Integer.MIN_VALUE;
            } else {
                mgVar = new mg(this, cVar);
            }
        } else {
            mgVar = new mg(this, cVar);
        }
        mg mgVar2 = mgVar;
        Object obj4 = mgVar2.f4349f;
        bg.a aVar = bg.a.f2840a;
        int i20 = mgVar2.D;
        vf.r rVar = vf.r.f34459a;
        String str5 = "527e55a9919ce79b1ef14f6b6ad680ac0e1531ec2ec1cad9739e926b3a92a54d4593ba9af4a6c528e3dc9643c6b5e06741e77dc3011d4bf537a4d5b6f81fe873";
        String str6 = "cpw.mods.bootstraplauncher.BootstrapLauncher";
        String str7 = "Failed requirement.";
        if (i20 == 0) {
            n5.y(obj4);
            kotlin.jvm.internal.m.f(root, "root");
            kotlin.jvm.internal.m.f(minecraft, "minecraft");
            kotlin.jvm.internal.m.f(loader, "loader");
            kotlin.jvm.internal.m.f(version, "version");
            if (minecraft.equals("1.20.1") && loader == q7.f4673b && i4 == 17 && x8.b.f("47\\.[0-9]+\\.[0-9]+", "compile(...)", version) && root.isDirectory() && !Files.isSymbolicLink(root.toPath())) {
                File file7 = new File(root, "mods");
                if (!file7.isDirectory() || Files.isSymbolicLink(file7.toPath()) || !kotlin.jvm.internal.m.a(file7.getCanonicalFile().getParentFile(), root.getCanonicalFile()) || (fileArrListFiles = file7.listFiles()) == null) {
                    zBooleanValue = false;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i21 = 0;
                    while (i21 < length) {
                        int i22 = i21;
                        File file8 = fileArrListFiles[i22];
                        File[] fileArr = fileArrListFiles;
                        if (a4.a.w(file8, file8, "jar")) {
                            arrayList3.add(file8);
                        }
                        i21 = i22 + 1;
                        fileArrListFiles = fileArr;
                    }
                    int size5 = arrayList3.size();
                    if (1 > size5 || size5 >= 513) {
                        zBooleanValue = false;
                    } else if (arrayList3.isEmpty()) {
                        if (arrayList3.isEmpty()) {
                            i15 = 0;
                        } else {
                            size3 = arrayList3.size();
                            i15 = 0;
                            i16 = 0;
                            while (i16 < size3) {
                                Object obj5 = arrayList3.get(i16);
                                i16++;
                                int i23 = size3;
                                file4 = (File) obj5;
                                if (file4.length() != 4067761 && a4.a.y(file4, "SHA-512", "527e55a9919ce79b1ef14f6b6ad680ac0e1531ec2ec1cad9739e926b3a92a54d4593ba9af4a6c528e3dc9643c6b5e06741e77dc3011d4bf537a4d5b6f81fe873") && (i15 = i15 + 1) < 0) {
                                    th.M();
                                    throw null;
                                }
                                size3 = i23;
                            }
                        }
                        if (i15 == 1) {
                            zBooleanValue = false;
                        } else {
                            lgVar = new lg(0);
                            try {
                                if (arrayList3.isEmpty()) {
                                    size4 = arrayList3.size();
                                    i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            z16 = true;
                                            break;
                                        }
                                        Object obj6 = arrayList3.get(i17);
                                        i17++;
                                        i18 = size4;
                                        file5 = (File) obj6;
                                        kotlin.jvm.internal.m.c(file5);
                                        if (lgVar.c(file5)) {
                                            z16 = false;
                                            break;
                                        }
                                        size4 = i18;
                                    }
                                } else {
                                    z16 = true;
                                    break;
                                }
                                objI = Boolean.valueOf(z16);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            obj3 = Boolean.FALSE;
                            if (objI instanceof vf.h) {
                                objI = obj3;
                            }
                            zBooleanValue = ((Boolean) objI).booleanValue();
                        }
                    } else {
                        int size6 = arrayList3.size();
                        int i24 = 0;
                        while (true) {
                            if (i24 < size6) {
                                Object obj7 = arrayList3.get(i24);
                                i24++;
                                File file9 = (File) obj7;
                                if (file9.isFile() && !Files.isSymbolicLink(file9.toPath())) {
                                    int i25 = size6;
                                    if (kotlin.jvm.internal.m.a(file9.getCanonicalFile().getParentFile(), file7.getCanonicalFile())) {
                                        size6 = i25;
                                    }
                                }
                            } else {
                                if (arrayList3.isEmpty()) {
                                    i15 = 0;
                                } else {
                                    size3 = arrayList3.size();
                                    i15 = 0;
                                    i16 = 0;
                                    while (i16 < size3) {
                                        Object obj8 = arrayList3.get(i16);
                                        i16++;
                                        int i26 = size3;
                                        file4 = (File) obj8;
                                        if (file4.length() != 4067761) {
                                        }
                                        size3 = i26;
                                    }
                                }
                                if (i15 == 1) {
                                    lgVar = new lg(0);
                                    if (arrayList3.isEmpty()) {
                                        size4 = arrayList3.size();
                                        i17 = 0;
                                        while (true) {
                                            if (i17 < size4) {
                                                z16 = true;
                                                break;
                                            }
                                            Object obj9 = arrayList3.get(i17);
                                            i17++;
                                            i18 = size4;
                                            file5 = (File) obj9;
                                            kotlin.jvm.internal.m.c(file5);
                                            if (lgVar.c(file5)) {
                                                z16 = false;
                                                break;
                                            }
                                            size4 = i18;
                                        }
                                    } else {
                                        z16 = true;
                                        break;
                                    }
                                    objI = Boolean.valueOf(z16);
                                    obj3 = Boolean.FALSE;
                                    if (objI instanceof vf.h) {
                                        objI = obj3;
                                    }
                                    zBooleanValue = ((Boolean) objI).booleanValue();
                                }
                            }
                            zBooleanValue = false;
                        }
                    }
                }
            } else {
                zBooleanValue = false;
            }
            if (!zBooleanValue) {
                return rVar;
            }
            fileT = sj.t(root, "libraries/net/minecraftforge/forge/" + minecraft + '-' + version + "/unix_args.txt");
            if (!fileT.isFile() || Files.isSymbolicLink(fileT.toPath())) {
                z2 = false;
            } else {
                long length2 = fileT.length();
                if (1 <= length2 && length2 < 65537) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (!z2) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            piVarC = b5.f3281a.c(root);
            if (!(kotlin.jvm.internal.m.a(piVarC.f4621a, minecraft) && kotlin.jvm.internal.m.a(piVarC.f4622b, version))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            sg.i iVar = ze.f5435a;
            arrayListC = ze.c(hg.l.A(fileT));
            if (arrayListC.size() > 4096) {
                z8 = false;
            } else {
                if (arrayListC.isEmpty()) {
                    i14 = 0;
                } else {
                    int size7 = arrayListC.size();
                    i14 = 0;
                    int i27 = 0;
                    while (i27 < size7) {
                        Object obj10 = arrayListC.get(i27);
                        i27++;
                        int i28 = size7;
                        if (kotlin.jvm.internal.m.a((String) obj10, "cpw.mods.bootstraplauncher.BootstrapLauncher") && (i14 = i14 + 1) < 0) {
                            th.M();
                            throw null;
                        }
                        size7 = i28;
                    }
                }
                if (i14 == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
            if (!z8) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int iIndexOf = arrayListC.indexOf("cpw.mods.bootstraplauncher.BootstrapLauncher");
            if (!(iIndexOf > 0)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            pg.g gVarA = th.A(arrayListC);
            ArrayList arrayList4 = new ArrayList();
            pg.f it2 = gVarA.iterator();
            while (it2.f29952c) {
                String str8 = str5;
                Object next = it2.next();
                String str9 = str6;
                String str10 = str7;
                if (sg.r.Y((String) arrayListC.get(((Number) next).intValue()), "-DlegacyClassPath=", false)) {
                    arrayList4.add(next);
                }
                str5 = str8;
                str7 = str10;
                str6 = str9;
            }
            String str11 = str5;
            String str12 = str6;
            String str13 = str7;
            if (!(arrayList4.size() == 1 && ((Number) wf.m.E0(arrayList4)).intValue() < iIndexOf)) {
                throw new IllegalArgumentException(str13);
            }
            int iIntValue = ((Number) wf.m.E0(arrayList4)).intValue();
            String str14 = (String) arrayListC.get(iIntValue);
            String strK0 = sg.k.K0('=', str14, str14);
            char c14 = ':';
            if (!sg.k.s0(strK0)) {
                List listG0 = sg.k.G0(strK0, new char[]{':'}, 6);
                if (!listG0.isEmpty()) {
                    Iterator it3 = listG0.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            c10 = c14;
                            z14 = true;
                            break;
                        }
                        String str15 = (String) it3.next();
                        c10 = c14;
                        if (!sg.r.Y(str15, "libraries/", false) || !sg.r.P(str15, ".jar", false) || sg.k.f0(str15, '\\') || sg.k.f0(str15, (char) 0)) {
                            it = it3;
                        } else {
                            List listG1 = sg.k.G0(str15, new char[]{'/'}, 6);
                            if (!listG1.isEmpty()) {
                                Iterator it4 = listG1.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        it = it3;
                                        z15 = true;
                                        break;
                                    }
                                    it = it3;
                                    Iterator it5 = it4;
                                    if (wf.l.W(new String[]{"", ".", ".."}).contains((String) it4.next())) {
                                        z15 = false;
                                        break;
                                    }
                                    it3 = it;
                                    it4 = it5;
                                }
                            } else {
                                it = it3;
                                z15 = true;
                                break;
                            }
                            z13 = z15;
                            if (!z13) {
                                z14 = false;
                                break;
                            }
                            c14 = c10;
                            it3 = it;
                        }
                        if (!z13) {
                            z14 = false;
                            break;
                        }
                        c14 = c10;
                        it3 = it;
                    }
                } else {
                    c10 = c14;
                    z14 = true;
                    break;
                }
                z10 = z14;
                if (z10) {
                    throw new IllegalArgumentException(str13);
                }
                if (arrayListC.isEmpty()) {
                    size = arrayListC.size();
                    i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            z12 = true;
                            break;
                        }
                        Object obj11 = arrayListC.get(i10);
                        i10++;
                        str = (String) obj11;
                        if (!sg.k.f0(str, (char) 0) || sg.k.f0(str, '\r') || sg.k.f0(str, '\n')) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            z12 = false;
                            break;
                        }
                    }
                } else {
                    z12 = true;
                    break;
                }
                if (z12) {
                    throw new IllegalArgumentException(str13);
                }
                c11 = 0;
                if (!sg.k.G0(strK0, new char[]{c10}, 6).contains("libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar")) {
                    arrayList = new ArrayList(wf.n.T(arrayListC, 10));
                    size2 = arrayListC.size();
                    i11 = 0;
                    i12 = 0;
                    while (i12 < size2) {
                        obj2 = arrayListC.get(i12);
                        i12++;
                        i13 = i11 + 1;
                        if (i11 >= 0) {
                            th.N();
                            throw null;
                        }
                        strO = (String) obj2;
                        if (i11 == iIntValue) {
                            strO = s.f0.o("-DlegacyClassPath=", strK0, ":libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar");
                        }
                        arrayList.add(strO);
                        i11 = i13;
                    }
                    arrayListC = arrayList;
                }
                fileT2 = sj.t(root, "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar");
                if (!fileT2.exists() || Files.isSymbolicLink(fileT2.toPath())) {
                    obj = "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar";
                    str2 = str11;
                    str3 = str13;
                    str4 = str12;
                    H0(fileT2);
                    file = root;
                } else {
                    a aVar2 = new a("SHA-512", "e7a9ca0449f1fcde00f242043e6f2890993aed4d98621e77a46858c7c9f4a1e5134cc77c33dd2d3b83b2e7164e99a616e3aaefbe860bb209be23e74f7b32a29f", true);
                    mgVar2.f4344a = root;
                    mgVar2.f4345b = fileT;
                    mgVar2.f4346c = piVarC;
                    mgVar2.f4347d = arrayListC;
                    mgVar2.f4348e = fileT2;
                    mgVar2.D = 1;
                    obj = "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar";
                    str2 = str11;
                    str3 = str13;
                    str4 = str12;
                    if (z6.c(z6Var, "https://libraries.minecraft.net/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar", 12243L, fileT2, aVar2, mgVar2) == aVar) {
                        return aVar;
                    }
                    file = root;
                    file2 = fileT;
                    file3 = fileT2;
                }
                H0(fileT2);
                sg.i iVar2 = ze.f5435a;
                ze.f(file, wf.m.I0(arrayListC, arrayListC.indexOf(str4)));
                arrayList2 = arrayListC;
                strM = l.c.m(new StringBuilder(), wf.m.s0(arrayList2, "\n", null, null, new of(8), 30), '\n');
                if (strM.length() <= 65536 || !ze.c(strM).equals(arrayList2)) {
                    c12 = c11;
                } else {
                    c12 = 1;
                }
                if (c12 == 0) {
                    throw new IllegalArgumentException(str3);
                }
                file6 = new File(fileT.getParentFile(), fileT.getName() + ".mchost-java-library-tmp");
                if (!file6.createNewFile()) {
                    throw new IllegalArgumentException(str3);
                }
                fileOutputStream = new FileOutputStream(file6);
                try {
                    byte[] bytes = strM.getBytes(sg.a.f32172a);
                    kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                    fileOutputStream.write(bytes);
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    Path path = file6.toPath();
                    Path path2 = fileT.toPath();
                    CopyOption[] copyOptionArr = new CopyOption[2];
                    copyOptionArr[c11] = StandardCopyOption.ATOMIC_MOVE;
                    copyOptionArr[1] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(path, path2, copyOptionArr);
                    piVarC2 = b5.f3281a.c(file);
                    if (kotlin.jvm.internal.m.a(piVarC2.f4626f, piVarC.f4626f) || !kotlin.jvm.internal.m.a(piVarC2.f4627g, piVarC.f4627g)) {
                        c13 = c11;
                    } else {
                        c13 = 1;
                    }
                    if (c13 == 0) {
                        throw new IllegalArgumentException(str3);
                    }
                    if (!kotlin.jvm.internal.m.a(piVarC2.f4625e, wf.m.I0(arrayList2, arrayList2.indexOf(str4)))) {
                        throw new IllegalArgumentException(str3);
                    }
                    File file10 = new File(file.getParentFile(), "reviewed-server-java-library.json");
                    boolean z17 = c11;
                    String strK = a4.a.k(s.f0.t("recipe", "official-mojang-logger-provider-1201", "consumerSha512", str2).put("libraryPath", obj).put("librarySha512", "e7a9ca0449f1fcde00f242043e6f2890993aed4d98621e77a46858c7c9f4a1e5134cc77c33dd2d3b83b2e7164e99a616e3aaefbe860bb209be23e74f7b32a29f").put("originalModsUnchanged", true), "speechEnabled", z17, "runtimeCompatibilityCertified", z17);
                    kotlin.jvm.internal.m.e(strK, "toString(...)");
                    hg.l.H(file10, strK);
                    return rVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        v6.a.e(fileOutputStream, th3);
                        throw th4;
                    }
                }
            }
            c10 = ':';
            if (z10) {
                throw new IllegalArgumentException(str13);
            }
            if (arrayListC.isEmpty()) {
                size = arrayListC.size();
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        z12 = true;
                        break;
                    }
                    Object obj12 = arrayListC.get(i10);
                    i10++;
                    str = (String) obj12;
                    if (sg.k.f0(str, (char) 0)) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        z12 = false;
                        break;
                    }
                }
            } else {
                z12 = true;
                break;
            }
            if (z12) {
                throw new IllegalArgumentException(str13);
            }
            c11 = 0;
            if (!sg.k.G0(strK0, new char[]{c10}, 6).contains("libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar")) {
                arrayList = new ArrayList(wf.n.T(arrayListC, 10));
                size2 = arrayListC.size();
                i11 = 0;
                i12 = 0;
                while (i12 < size2) {
                    obj2 = arrayListC.get(i12);
                    i12++;
                    i13 = i11 + 1;
                    if (i11 >= 0) {
                        th.N();
                        throw null;
                    }
                    strO = (String) obj2;
                    if (i11 == iIntValue) {
                        strO = s.f0.o("-DlegacyClassPath=", strK0, ":libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar");
                    }
                    arrayList.add(strO);
                    i11 = i13;
                }
                arrayListC = arrayList;
            }
            fileT2 = sj.t(root, "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar");
            if (fileT2.exists()) {
            }
            obj = "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar";
            str2 = str11;
            str3 = str13;
            str4 = str12;
            H0(fileT2);
            file = root;
            H0(fileT2);
            sg.i iVar3 = ze.f5435a;
            ze.f(file, wf.m.I0(arrayListC, arrayListC.indexOf(str4)));
            arrayList2 = arrayListC;
            strM = l.c.m(new StringBuilder(), wf.m.s0(arrayList2, "\n", null, null, new of(8), 30), '\n');
            if (strM.length() <= 65536) {
                c12 = c11;
            } else {
                c12 = c11;
            }
            if (c12 == 0) {
                throw new IllegalArgumentException(str3);
            }
            file6 = new File(fileT.getParentFile(), fileT.getName() + ".mchost-java-library-tmp");
            if (!file6.createNewFile()) {
                throw new IllegalArgumentException(str3);
            }
            fileOutputStream = new FileOutputStream(file6);
            byte[] bytes2 = strM.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
            fileOutputStream.write(bytes2);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
            Path path3 = file6.toPath();
            Path path4 = fileT.toPath();
            CopyOption[] copyOptionArr2 = new CopyOption[2];
            copyOptionArr2[c11] = StandardCopyOption.ATOMIC_MOVE;
            copyOptionArr2[1] = StandardCopyOption.REPLACE_EXISTING;
            Files.move(path3, path4, copyOptionArr2);
            piVarC2 = b5.f3281a.c(file);
            if (kotlin.jvm.internal.m.a(piVarC2.f4626f, piVarC.f4626f)) {
                c13 = c11;
            } else {
                c13 = c11;
            }
            if (c13 == 0) {
                throw new IllegalArgumentException(str3);
            }
            if (!kotlin.jvm.internal.m.a(piVarC2.f4625e, wf.m.I0(arrayList2, arrayList2.indexOf(str4)))) {
                throw new IllegalArgumentException(str3);
            }
            File file11 = new File(file.getParentFile(), "reviewed-server-java-library.json");
            boolean z18 = c11;
            String strK2 = a4.a.k(s.f0.t("recipe", "official-mojang-logger-provider-1201", "consumerSha512", str2).put("libraryPath", obj).put("librarySha512", "e7a9ca0449f1fcde00f242043e6f2890993aed4d98621e77a46858c7c9f4a1e5134cc77c33dd2d3b83b2e7164e99a616e3aaefbe860bb209be23e74f7b32a29f").put("originalModsUnchanged", true), "speechEnabled", z18, "runtimeCompatibilityCertified", z18);
            kotlin.jvm.internal.m.e(strK2, "toString(...)");
            hg.l.H(file11, strK2);
            return rVar;
        }
        if (i20 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        file3 = mgVar2.f4348e;
        ArrayList arrayList5 = mgVar2.f4347d;
        pi piVar = mgVar2.f4346c;
        File file12 = mgVar2.f4345b;
        file = mgVar2.f4344a;
        n5.y(obj4);
        piVarC = piVar;
        file2 = file12;
        str2 = "527e55a9919ce79b1ef14f6b6ad680ac0e1531ec2ec1cad9739e926b3a92a54d4593ba9af4a6c528e3dc9643c6b5e06741e77dc3011d4bf537a4d5b6f81fe873";
        obj = "libraries/com/mojang/text2speech/1.17.9/text2speech-1.17.9.jar";
        str4 = "cpw.mods.bootstraplauncher.BootstrapLauncher";
        c11 = 0;
        arrayListC = arrayList5;
        str3 = "Failed requirement.";
        fileT2 = file3;
        fileT = file2;
        H0(fileT2);
        sg.i iVar4 = ze.f5435a;
        ze.f(file, wf.m.I0(arrayListC, arrayListC.indexOf(str4)));
        arrayList2 = arrayListC;
        strM = l.c.m(new StringBuilder(), wf.m.s0(arrayList2, "\n", null, null, new of(8), 30), '\n');
        if (strM.length() <= 65536) {
            c12 = c11;
        } else {
            c12 = c11;
        }
        if (c12 == 0) {
            throw new IllegalArgumentException(str3);
        }
        file6 = new File(fileT.getParentFile(), fileT.getName() + ".mchost-java-library-tmp");
        if (!file6.createNewFile()) {
            throw new IllegalArgumentException(str3);
        }
        fileOutputStream = new FileOutputStream(file6);
        byte[] bytes3 = strM.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes3, "getBytes(...)");
        fileOutputStream.write(bytes3);
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
        Path path5 = file6.toPath();
        Path path6 = fileT.toPath();
        CopyOption[] copyOptionArr3 = new CopyOption[2];
        copyOptionArr3[c11] = StandardCopyOption.ATOMIC_MOVE;
        copyOptionArr3[1] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path5, path6, copyOptionArr3);
        piVarC2 = b5.f3281a.c(file);
        if (kotlin.jvm.internal.m.a(piVarC2.f4626f, piVarC.f4626f)) {
            c13 = c11;
        } else {
            c13 = c11;
        }
        if (c13 == 0) {
            throw new IllegalArgumentException(str3);
        }
        if (!kotlin.jvm.internal.m.a(piVarC2.f4625e, wf.m.I0(arrayList2, arrayList2.indexOf(str4)))) {
            throw new IllegalArgumentException(str3);
        }
        File file13 = new File(file.getParentFile(), "reviewed-server-java-library.json");
        boolean z19 = c11;
        String strK3 = a4.a.k(s.f0.t("recipe", "official-mojang-logger-provider-1201", "consumerSha512", str2).put("libraryPath", obj).put("librarySha512", "e7a9ca0449f1fcde00f242043e6f2890993aed4d98621e77a46858c7c9f4a1e5134cc77c33dd2d3b83b2e7164e99a616e3aaefbe860bb209be23e74f7b32a29f").put("originalModsUnchanged", true), "speechEnabled", z19, "runtimeCompatibilityCertified", z19);
        kotlin.jvm.internal.m.e(strK3, "toString(...)");
        hg.l.H(file13, strK3);
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x0301  */
    /* JADX WARN: Code duplicated, block: B:129:0x030b  */
    /* JADX WARN: Code duplicated, block: B:131:0x031a  */
    /* JADX WARN: Code duplicated, block: B:136:0x032b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0347  */
    /* JADX WARN: Code duplicated, block: B:141:0x035a  */
    /* JADX WARN: Code duplicated, block: B:145:0x036b  */
    /* JADX WARN: Code duplicated, block: B:147:0x036e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0376  */
    /* JADX WARN: Code duplicated, block: B:150:0x037a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0389  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:200:0x0532  */
    /* JADX WARN: Code duplicated, block: B:203:0x0551  */
    /* JADX WARN: Code duplicated, block: B:205:0x055b  */
    /* JADX WARN: Code duplicated, block: B:211:0x056f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0577  */
    /* JADX WARN: Code duplicated, block: B:219:0x058a  */
    /* JADX WARN: Code duplicated, block: B:221:0x0592  */
    /* JADX WARN: Code duplicated, block: B:224:0x0599  */
    /* JADX WARN: Code duplicated, block: B:227:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:230:0x05b6 A[LOOP:15: B:225:0x059d->B:230:0x05b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:246:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x03da A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x05d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x05cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x02c2 -> B:115:0x02d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x03e3 -> B:170:0x040c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0498 -> B:182:0x04ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:183:0x04bf -> B:184:0x04d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:200:0x0532 -> B:201:0x0547). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object b0(cf.hk r26, java.util.Set r27, java.util.Set r28, java.util.List r29, java.util.Map r30, cf.eb r31, cg.c r32) {
        /*
            Method dump skipped, instruction units count: 1535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.b0(cf.hk, java.util.Set, java.util.Set, java.util.List, java.util.Map, cf.eb, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k0(File root, String serverId, long j10, df.c2 c2Var, cg.c cVar) {
        c cVar2;
        File file;
        File file2;
        boolean zBooleanValue;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i4 = cVar2.f3337f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cVar2.f3337f = i4 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f3335d;
        Object obj2 = bg.a.f2840a;
        int i10 = cVar2.f3337f;
        try {
            if (i10 == 0) {
                n5.y(obj);
                try {
                    h0(root, serverId);
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                kotlin.jvm.internal.m.f(root, "root");
                kotlin.jvm.internal.m.f(serverId, "serverId");
                File file3 = new File(root, serverId + '_' + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date(j10)));
                try {
                    cVar2.f3332a = root;
                    cVar2.f3333b = serverId;
                    cVar2.f3334c = file3;
                    cVar2.f3337f = 1;
                    Object objInvoke = c2Var.invoke(file3, cVar2);
                    if (objInvoke == obj2) {
                        return obj2;
                    }
                    file = root;
                    file2 = file3;
                    obj = objInvoke;
                } catch (Exception unused) {
                    file = root;
                    file2 = file3;
                    zBooleanValue = false;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file2 = cVar2.f3334c;
                serverId = cVar2.f3333b;
                file = cVar2.f3332a;
                try {
                    n5.y(obj);
                } catch (Exception unused2) {
                    zBooleanValue = false;
                }
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue || !file2.isDirectory()) {
                return null;
            }
            try {
                M(file2, serverId);
                c0(file, serverId);
            } catch (Throwable th3) {
                n5.i(th3);
            }
            return file2;
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x02d1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0192 A[PHI: r0
      0x0192: PHI (r0v10 java.util.LinkedHashSet) = 
      (r0v5 java.util.LinkedHashSet)
      (r0v5 java.util.LinkedHashSet)
      (r0v5 java.util.LinkedHashSet)
      (r0v5 java.util.LinkedHashSet)
      (r0v5 java.util.LinkedHashSet)
      (r0v13 java.util.LinkedHashSet)
      (r0v5 java.util.LinkedHashSet)
     binds: [B:38:0x012d, B:40:0x0136, B:42:0x013f, B:44:0x0147, B:46:0x014e, B:156:0x0192, B:50:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01d7 -> B:68:0x01d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.io.Serializable n0(java.util.List r19, java.util.ArrayList r20, cf.eb r21, cg.c r22) {
        /*
            Method dump skipped, instruction units count: 757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.n0(java.util.List, java.util.ArrayList, cf.eb, cg.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:124:0x0303  */
    /* JADX WARN: Code duplicated, block: B:126:0x030b  */
    /* JADX WARN: Code duplicated, block: B:148:0x034d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0367  */
    /* JADX WARN: Code duplicated, block: B:153:0x0381  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:170:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:175:0x041b  */
    /* JADX WARN: Code duplicated, block: B:178:0x0425  */
    /* JADX WARN: Code duplicated, block: B:181:0x042f  */
    /* JADX WARN: Code duplicated, block: B:188:0x044d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0452  */
    /* JADX WARN: Code duplicated, block: B:192:0x0460  */
    /* JADX WARN: Code duplicated, block: B:194:0x0480  */
    /* JADX WARN: Code duplicated, block: B:196:0x0484  */
    /* JADX WARN: Code duplicated, block: B:198:0x048a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0494  */
    /* JADX WARN: Code duplicated, block: B:201:0x049d  */
    /* JADX WARN: Code duplicated, block: B:203:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:204:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:206:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:209:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:214:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:225:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x04d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:? A[LOOP:2: B:190:0x045a->B:236:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0429 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0410 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x040c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[LOOP:4: B:168:0x03f8->B:245:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x02f2 -> B:120:0x02f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.io.Serializable o0(java.util.List r23, java.util.List r24, java.util.List r25, cf.gb r26, cg.c r27) {
        /*
            Method dump skipped, instruction units count: 1255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.o0(java.util.List, java.util.List, java.util.List, cf.gb, cg.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:209:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:212:0x0827  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r39v1, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r42v1, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r43v0, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r45v0, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v128 */
    /* JADX WARN: Type inference failed for: r6v129 */
    /* JADX WARN: Type inference failed for: r6v130 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:212:0x0827 -> B:213:0x0832). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:338:0x0b1b -> B:339:0x0b22). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object p0(cf.sb r39, cf.ob r40, boolean r41, cf.q7 r42, kg.e r43, kg.e r44, kg.e r45, cg.c r46) throws org.json.JSONException, cf.sc {
        /*
            Method dump skipped, instruction units count: 3764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.p0(cf.sb, cf.ob, boolean, cf.q7, kg.e, kg.e, kg.e, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q0(ArrayList arrayList, String str, q7 q7Var, String str2, eb ebVar, cg.c cVar) {
        og ogVar;
        jb jbVar;
        w4 w4Var;
        s4 s4Var;
        if (cVar instanceof og) {
            ogVar = (og) cVar;
            int i4 = ogVar.f4524d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ogVar.f4524d = i4 - Integer.MIN_VALUE;
            } else {
                ogVar = new og(this, cVar);
            }
        } else {
            ogVar = new og(this, cVar);
        }
        Object objInvoke = ogVar.f4522b;
        Object obj = bg.a.f2840a;
        int i10 = ogVar.f4524d;
        if (i10 == 0) {
            n5.y(objInvoke);
            if (kotlin.jvm.internal.m.a(str, "1.19.2") && q7Var == q7.f4673b && kotlin.jvm.internal.m.a(str2, "43.4.4")) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    jb jbVar2 = (jb) obj2;
                    String str3 = jbVar2.f4061f;
                    String str4 = jbVar2.f4056a;
                    if (str3.equals("required") && sg.r.Y(str4, "mods/", false) && sg.r.P(str4, ".jar", true) && jbVar2.f4057b == 94109 && kotlin.jvm.internal.m.a(jbVar2.f4058c, "ca33ccc0f29718cdf694a6752925d587e53176f909afa2effca00370cb46502004e1141e189a3827a0101c869ff2a128863bd0f78c85c9b8a0e55ef646a54d5c") && kotlin.jvm.internal.m.a(jbVar2.f4059d, "b90b6ad7fbe9b3fd84df23e9b6d51e3c1a591cbe")) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() == 1) {
                    jbVar = (jb) wf.m.E0(arrayList2);
                    ogVar.f4521a = jbVar;
                    ogVar.f4524d = 1;
                    objInvoke = ebVar.invoke(jbVar, ogVar);
                    if (objInvoke == obj) {
                        return obj;
                    }
                }
            }
            return wf.t.f35060a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jbVar = ogVar.f4521a;
        n5.y(objInvoke);
        hk hkVar = (hk) objInvoke;
        if (hkVar != null && hkVar.f3917a == jbVar.f4057b && kotlin.jvm.internal.m.a(hkVar.f3937v, jbVar.f4056a) && kotlin.jvm.internal.m.a(hkVar.f3938w, jbVar.f4058c) && kotlin.jvm.internal.m.a(hkVar.f3939x, jbVar.f4059d) && hkVar.f3926k.isEmpty() && (w4Var = hkVar.j) != null) {
            List list = w4Var.f5158d;
            ArrayList arrayList3 = w4Var.f5156b;
            LinkedHashMap linkedHashMap = w4Var.f5155a;
            if (kotlin.jvm.internal.m.a(linkedHashMap, wf.a0.k0(new vf.g("ptdyeplus", "1.5.9+forge-1.19.2"))) && arrayList3.isEmpty() && list.isEmpty() && ((s4Var = w4Var.f5157c) == null || (s4Var.f4809a.equals(linkedHashMap) && s4Var.f4810b.equals(arrayList3) && s4Var.f4813e.equals(list) && s4Var.f4811c.isEmpty() && s4Var.f4812d.isEmpty()))) {
                return th.E(jbVar);
            }
        }
        return wf.t.f35060a;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[LOOP:3: B:37:0x0150->B:106:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x012c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0142  */
    /* JADX WARN: Code duplicated, block: B:36:0x014c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:96:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x010a -> B:29:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01f4 -> B:72:0x021e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0274 -> B:80:0x027d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x028c -> B:82:0x0292). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object r(java.util.LinkedHashMap r21, java.util.List r22, long r23, cf.hb r25, cg.c r26) {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.r(java.util.LinkedHashMap, java.util.List, long, cf.hb, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0210  */
    /* JADX WARN: Code duplicated, block: B:108:0x0237  */
    /* JADX WARN: Code duplicated, block: B:111:0x0245  */
    /* JADX WARN: Code duplicated, block: B:113:0x024f  */
    /* JADX WARN: Code duplicated, block: B:115:0x025a  */
    /* JADX WARN: Code duplicated, block: B:125:0x027d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0280  */
    /* JADX WARN: Code duplicated, block: B:129:0x0286  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0237 -> B:109:0x0241). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object r0(java.util.ArrayList r21, java.util.List r22, java.lang.String r23, cf.q7 r24, java.lang.String r25, kg.e r26, cg.c r27) {
        /*
            Method dump skipped, instruction units count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.d.r0(java.util.ArrayList, java.util.List, java.lang.String, cf.q7, java.lang.String, kg.e, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ba  */
    public Object s0(List list, List list2, String str, q7 q7Var, String str2, vb vbVar, cg.c cVar) {
        pg pgVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        kg.e eVar;
        jb jbVar;
        jb jbVar2;
        jb jbVar3;
        List list3;
        List list4;
        w4 w4Var;
        List list5;
        List list6;
        w4 w4Var2;
        Object objX0;
        w4 w4Var3;
        w4 w4Var4;
        List list7;
        w4 w4Var5;
        if (cVar instanceof pg) {
            pgVar = (pg) cVar;
            int i4 = pgVar.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pgVar.D = i4 - Integer.MIN_VALUE;
            } else {
                pgVar = new pg(this, cVar);
            }
        } else {
            pgVar = new pg(this, cVar);
        }
        Object objX1 = pgVar.f4618f;
        bg.a aVar = bg.a.f2840a;
        int i10 = pgVar.D;
        if (i10 != 0) {
            if (i10 == 1) {
                List list8 = pgVar.f4615c;
                List list9 = pgVar.f4614b;
                eVar = pgVar.f4613a;
                n5.y(objX1);
                list3 = list8;
                list4 = list9;
            } else {
                if (i10 == 2) {
                    w4Var = pgVar.f4616d;
                    List list10 = pgVar.f4615c;
                    List list11 = pgVar.f4614b;
                    eVar = pgVar.f4613a;
                    n5.y(objX1);
                    list5 = list10;
                    list6 = list11;
                    w4Var2 = (w4) objX1;
                    if (w4Var2 != null) {
                        jb jbVar4 = (jb) wf.m.E0(list5);
                        pgVar.f4613a = null;
                        pgVar.f4614b = list6;
                        pgVar.f4615c = null;
                        pgVar.f4616d = w4Var;
                        pgVar.f4617e = w4Var2;
                        pgVar.D = 3;
                        objX0 = x0(eVar, jbVar4, pgVar);
                        if (objX0 != aVar) {
                            w4Var3 = w4Var;
                            w4Var4 = w4Var2;
                            objX1 = objX0;
                            list7 = list6;
                        }
                        return aVar;
                    }
                    return wf.t.f35060a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w4Var4 = pgVar.f4617e;
                w4Var3 = pgVar.f4616d;
                List list12 = pgVar.f4614b;
                n5.y(objX1);
                list7 = list12;
            }
            w4Var5 = (w4) objX1;
            if (w4Var5 != null && kotlin.jvm.internal.m.a(w4Var3.f5155a, wf.a0.k0(new vf.g("wardrobe", "1.0.3.1"))) && kotlin.jvm.internal.m.a(w4Var3.f5156b, th.E(new x4("radiantgear", "[0,)"))) && w4Var3.f5158d.isEmpty() && kotlin.jvm.internal.m.a(w4Var4.f5155a, wf.a0.k0(new vf.g("radiantgear", "2.2.0+1.20.1"))) && kotlin.jvm.internal.m.a(w4Var4.f5156b, th.E(new x4("curios", "[0,)"))) && w4Var4.f5158d.isEmpty() && kotlin.jvm.internal.m.a(w4Var5.f5155a, wf.a0.k0(new vf.g("curios", "5.10.0+1.20.1"))) && w4Var5.f5156b.isEmpty() && w4Var5.f5158d.isEmpty()) {
                return list7;
            }
            return wf.t.f35060a;
        }
        n5.y(objX1);
        if (kotlin.jvm.internal.m.a(str, "1.20.1") && q7Var == q7.f4673b && kotlin.jvm.internal.m.a(str2, "47.2.21")) {
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.m.a(((jb) it.next()).f4058c, "0929e33369614b98ea477066191c22b4dda58983a5291d45c8f6f339da1429b539b88431cba92e8c81e43cfbbdc0f032047afc899f422ecb01b85451e6ee161c")) {
                    }
                }
                arrayList = new ArrayList();
                for (Object obj : list2) {
                    jbVar3 = (jb) obj;
                    if (!u0(jbVar3) && jbVar3.f4057b == 47170 && kotlin.jvm.internal.m.a(jbVar3.f4058c, "0929e33369614b98ea477066191c22b4dda58983a5291d45c8f6f339da1429b539b88431cba92e8c81e43cfbbdc0f032047afc899f422ecb01b85451e6ee161c") && kotlin.jvm.internal.m.a(jbVar3.f4059d, "525b3ebccece23ed6bf4945a1c054c21599fc083")) {
                        if (list == null || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (!((jb) it2.next()).f4056a.equals(jbVar3.f4056a));
                        }
                        arrayList.add(obj);
                        break;
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    jbVar2 = (jb) obj2;
                    if (!u0(jbVar2) && jbVar2.f4057b == 873200 && kotlin.jvm.internal.m.a(jbVar2.f4058c, "732234c63c2f5b7d266b62b508252430af101488d262f4d6cca4ea231224d2170b04a7729e41fd2a99df37409eec91f979fc0690baf3f0e313f82c2f6f6ac884")) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    jbVar = (jb) obj3;
                    if (!u0(jbVar) && jbVar.f4057b == 384929 && kotlin.jvm.internal.m.a(jbVar.f4058c, "086269b2bbf0c9513c6230ae0cb5923e257bb1cf81d46cb883b800aeafd1b932b426d92f77a00705dce9c15d79220e24cb7f8b5aaee3d77b9106d0800d793ef3")) {
                        arrayList3.add(obj3);
                    }
                }
                if (arrayList.size() == 1 && arrayList2.size() == 1 && arrayList3.size() == 1) {
                    jb jbVar5 = (jb) wf.m.E0(arrayList2);
                    pgVar.f4613a = vbVar;
                    pgVar.f4614b = arrayList;
                    pgVar.f4615c = arrayList3;
                    pgVar.D = 1;
                    objX1 = x0(vbVar, jbVar5, pgVar);
                    if (objX1 != aVar) {
                        eVar = vbVar;
                        list4 = arrayList;
                        list3 = arrayList3;
                    }
                    return aVar;
                }
            } else {
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    jbVar3 = (jb) obj;
                    if (!u0(jbVar3)) {
                    }
                }
                arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                    jbVar2 = (jb) obj2;
                    if (!u0(jbVar2)) {
                    }
                }
                arrayList3 = new ArrayList();
                while (r10.hasNext()) {
                    jbVar = (jb) obj3;
                    if (!u0(jbVar)) {
                    }
                }
                if (arrayList.size() == 1) {
                    jb jbVar6 = (jb) wf.m.E0(arrayList2);
                    pgVar.f4613a = vbVar;
                    pgVar.f4614b = arrayList;
                    pgVar.f4615c = arrayList3;
                    pgVar.D = 1;
                    objX1 = x0(vbVar, jbVar6, pgVar);
                    if (objX1 != aVar) {
                        eVar = vbVar;
                        list4 = arrayList;
                        list3 = arrayList3;
                    }
                    return aVar;
                }
            }
        }
        return wf.t.f35060a;
        w4 w4Var6 = (w4) objX1;
        if (w4Var6 != null) {
            jb jbVar7 = (jb) wf.m.E0(list4);
            pgVar.f4613a = eVar;
            pgVar.f4614b = list4;
            pgVar.f4615c = list3;
            pgVar.f4616d = w4Var6;
            pgVar.D = 2;
            Object objX2 = x0(eVar, jbVar7, pgVar);
            if (objX2 != aVar) {
                objX1 = objX2;
                w4Var = w4Var6;
                list6 = list4;
                list5 = list3;
                w4Var2 = (w4) objX1;
                if (w4Var2 != null) {
                    jb jbVar8 = (jb) wf.m.E0(list5);
                    pgVar.f4613a = null;
                    pgVar.f4614b = list6;
                    pgVar.f4615c = null;
                    pgVar.f4616d = w4Var;
                    pgVar.f4617e = w4Var2;
                    pgVar.D = 3;
                    objX0 = x0(eVar, jbVar8, pgVar);
                    if (objX0 != aVar) {
                        w4Var3 = w4Var;
                        w4Var4 = w4Var2;
                        objX1 = objX0;
                        list7 = list6;
                        w4Var5 = (w4) objX1;
                        if (w4Var5 != null) {
                            return list7;
                        }
                    }
                }
            }
            return aVar;
        }
        return wf.t.f35060a;
    }
}
