package cf;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f5063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f5064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f5065c;

    static {
        sg.j jVar = sg.j.IGNORE_CASE;
        f5063a = new sg.i("META-INF/(LICENSE|NOTICE|COPYING)(?:\\.(?:txt|md))?", 0);
        f5064b = new sg.i("META-INF/[^/]+\\.(?:cfg|json|txt|md)", 0);
        f5065c = wf.l.W(new String[]{"META-INF/fml_cache_annotation.json", "META-INF/fml_cache_class_versions.json"});
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:150:0x02fe A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:42:0x00f7, B:43:0x0102, B:46:0x010e, B:48:0x0119, B:50:0x0123, B:54:0x012c, B:55:0x013e, B:57:0x014b, B:59:0x0151, B:61:0x0159, B:73:0x0186, B:75:0x018c, B:77:0x0194, B:78:0x0197, B:80:0x019d, B:82:0x01bb, B:84:0x01c3, B:89:0x01ce, B:90:0x01d3, B:91:0x01d8, B:64:0x0168, B:65:0x016c, B:67:0x0172, B:92:0x01d9, B:93:0x01de, B:96:0x01e5, B:97:0x01ea, B:94:0x01df, B:95:0x01e4, B:98:0x01eb, B:99:0x01f2, B:100:0x01f3, B:102:0x01f9, B:104:0x0205, B:106:0x0218, B:107:0x0220, B:108:0x0226, B:109:0x0233, B:111:0x0239, B:113:0x024b, B:114:0x0257, B:116:0x025d, B:117:0x0268, B:119:0x026e, B:122:0x027e, B:123:0x0289, B:125:0x028f, B:128:0x02ac, B:144:0x02e8, B:147:0x02f5, B:164:0x032a, B:167:0x0334, B:185:0x0365, B:187:0x036d, B:203:0x03a3, B:204:0x03bd, B:190:0x0377, B:193:0x037e, B:194:0x0382, B:196:0x0388, B:198:0x0394, B:205:0x03be, B:206:0x03c4, B:208:0x03ca, B:223:0x0423, B:225:0x042c, B:227:0x0438, B:230:0x0440, B:233:0x0449, B:234:0x0463, B:236:0x046b, B:237:0x0470, B:240:0x0473, B:241:0x0476, B:170:0x033b, B:171:0x033f, B:173:0x0345, B:175:0x0351, B:150:0x02fe, B:151:0x0302, B:153:0x0308, B:155:0x0314, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf, B:136:0x02cf, B:138:0x02d5, B:243:0x0482, B:245:0x048a, B:250:0x04aa, B:251:0x04af, B:252:0x04b0, B:253:0x04b7, B:238:0x0471, B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:269:0x00f7, inners: #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0308 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:42:0x00f7, B:43:0x0102, B:46:0x010e, B:48:0x0119, B:50:0x0123, B:54:0x012c, B:55:0x013e, B:57:0x014b, B:59:0x0151, B:61:0x0159, B:73:0x0186, B:75:0x018c, B:77:0x0194, B:78:0x0197, B:80:0x019d, B:82:0x01bb, B:84:0x01c3, B:89:0x01ce, B:90:0x01d3, B:91:0x01d8, B:64:0x0168, B:65:0x016c, B:67:0x0172, B:92:0x01d9, B:93:0x01de, B:96:0x01e5, B:97:0x01ea, B:94:0x01df, B:95:0x01e4, B:98:0x01eb, B:99:0x01f2, B:100:0x01f3, B:102:0x01f9, B:104:0x0205, B:106:0x0218, B:107:0x0220, B:108:0x0226, B:109:0x0233, B:111:0x0239, B:113:0x024b, B:114:0x0257, B:116:0x025d, B:117:0x0268, B:119:0x026e, B:122:0x027e, B:123:0x0289, B:125:0x028f, B:128:0x02ac, B:144:0x02e8, B:147:0x02f5, B:164:0x032a, B:167:0x0334, B:185:0x0365, B:187:0x036d, B:203:0x03a3, B:204:0x03bd, B:190:0x0377, B:193:0x037e, B:194:0x0382, B:196:0x0388, B:198:0x0394, B:205:0x03be, B:206:0x03c4, B:208:0x03ca, B:223:0x0423, B:225:0x042c, B:227:0x0438, B:230:0x0440, B:233:0x0449, B:234:0x0463, B:236:0x046b, B:237:0x0470, B:240:0x0473, B:241:0x0476, B:170:0x033b, B:171:0x033f, B:173:0x0345, B:175:0x0351, B:150:0x02fe, B:151:0x0302, B:153:0x0308, B:155:0x0314, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf, B:136:0x02cf, B:138:0x02d5, B:243:0x0482, B:245:0x048a, B:250:0x04aa, B:251:0x04af, B:252:0x04b0, B:253:0x04b7, B:238:0x0471, B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:269:0x00f7, inners: #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0314 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:42:0x00f7, B:43:0x0102, B:46:0x010e, B:48:0x0119, B:50:0x0123, B:54:0x012c, B:55:0x013e, B:57:0x014b, B:59:0x0151, B:61:0x0159, B:73:0x0186, B:75:0x018c, B:77:0x0194, B:78:0x0197, B:80:0x019d, B:82:0x01bb, B:84:0x01c3, B:89:0x01ce, B:90:0x01d3, B:91:0x01d8, B:64:0x0168, B:65:0x016c, B:67:0x0172, B:92:0x01d9, B:93:0x01de, B:96:0x01e5, B:97:0x01ea, B:94:0x01df, B:95:0x01e4, B:98:0x01eb, B:99:0x01f2, B:100:0x01f3, B:102:0x01f9, B:104:0x0205, B:106:0x0218, B:107:0x0220, B:108:0x0226, B:109:0x0233, B:111:0x0239, B:113:0x024b, B:114:0x0257, B:116:0x025d, B:117:0x0268, B:119:0x026e, B:122:0x027e, B:123:0x0289, B:125:0x028f, B:128:0x02ac, B:144:0x02e8, B:147:0x02f5, B:164:0x032a, B:167:0x0334, B:185:0x0365, B:187:0x036d, B:203:0x03a3, B:204:0x03bd, B:190:0x0377, B:193:0x037e, B:194:0x0382, B:196:0x0388, B:198:0x0394, B:205:0x03be, B:206:0x03c4, B:208:0x03ca, B:223:0x0423, B:225:0x042c, B:227:0x0438, B:230:0x0440, B:233:0x0449, B:234:0x0463, B:236:0x046b, B:237:0x0470, B:240:0x0473, B:241:0x0476, B:170:0x033b, B:171:0x033f, B:173:0x0345, B:175:0x0351, B:150:0x02fe, B:151:0x0302, B:153:0x0308, B:155:0x0314, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf, B:136:0x02cf, B:138:0x02d5, B:243:0x0482, B:245:0x048a, B:250:0x04aa, B:251:0x04af, B:252:0x04b0, B:253:0x04b7, B:238:0x0471, B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:269:0x00f7, inners: #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x031c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0325 A[PHI: r11
      0x0325: PHI (r11v6 long) = (r11v5 long), (r11v15 long) binds: [B:145:0x02f1, B:334:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x035e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0388 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:42:0x00f7, B:43:0x0102, B:46:0x010e, B:48:0x0119, B:50:0x0123, B:54:0x012c, B:55:0x013e, B:57:0x014b, B:59:0x0151, B:61:0x0159, B:73:0x0186, B:75:0x018c, B:77:0x0194, B:78:0x0197, B:80:0x019d, B:82:0x01bb, B:84:0x01c3, B:89:0x01ce, B:90:0x01d3, B:91:0x01d8, B:64:0x0168, B:65:0x016c, B:67:0x0172, B:92:0x01d9, B:93:0x01de, B:96:0x01e5, B:97:0x01ea, B:94:0x01df, B:95:0x01e4, B:98:0x01eb, B:99:0x01f2, B:100:0x01f3, B:102:0x01f9, B:104:0x0205, B:106:0x0218, B:107:0x0220, B:108:0x0226, B:109:0x0233, B:111:0x0239, B:113:0x024b, B:114:0x0257, B:116:0x025d, B:117:0x0268, B:119:0x026e, B:122:0x027e, B:123:0x0289, B:125:0x028f, B:128:0x02ac, B:144:0x02e8, B:147:0x02f5, B:164:0x032a, B:167:0x0334, B:185:0x0365, B:187:0x036d, B:203:0x03a3, B:204:0x03bd, B:190:0x0377, B:193:0x037e, B:194:0x0382, B:196:0x0388, B:198:0x0394, B:205:0x03be, B:206:0x03c4, B:208:0x03ca, B:223:0x0423, B:225:0x042c, B:227:0x0438, B:230:0x0440, B:233:0x0449, B:234:0x0463, B:236:0x046b, B:237:0x0470, B:240:0x0473, B:241:0x0476, B:170:0x033b, B:171:0x033f, B:173:0x0345, B:175:0x0351, B:150:0x02fe, B:151:0x0302, B:153:0x0308, B:155:0x0314, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf, B:136:0x02cf, B:138:0x02d5, B:243:0x0482, B:245:0x048a, B:250:0x04aa, B:251:0x04af, B:252:0x04b0, B:253:0x04b7, B:238:0x0471, B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:269:0x00f7, inners: #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0394 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:42:0x00f7, B:43:0x0102, B:46:0x010e, B:48:0x0119, B:50:0x0123, B:54:0x012c, B:55:0x013e, B:57:0x014b, B:59:0x0151, B:61:0x0159, B:73:0x0186, B:75:0x018c, B:77:0x0194, B:78:0x0197, B:80:0x019d, B:82:0x01bb, B:84:0x01c3, B:89:0x01ce, B:90:0x01d3, B:91:0x01d8, B:64:0x0168, B:65:0x016c, B:67:0x0172, B:92:0x01d9, B:93:0x01de, B:96:0x01e5, B:97:0x01ea, B:94:0x01df, B:95:0x01e4, B:98:0x01eb, B:99:0x01f2, B:100:0x01f3, B:102:0x01f9, B:104:0x0205, B:106:0x0218, B:107:0x0220, B:108:0x0226, B:109:0x0233, B:111:0x0239, B:113:0x024b, B:114:0x0257, B:116:0x025d, B:117:0x0268, B:119:0x026e, B:122:0x027e, B:123:0x0289, B:125:0x028f, B:128:0x02ac, B:144:0x02e8, B:147:0x02f5, B:164:0x032a, B:167:0x0334, B:185:0x0365, B:187:0x036d, B:203:0x03a3, B:204:0x03bd, B:190:0x0377, B:193:0x037e, B:194:0x0382, B:196:0x0388, B:198:0x0394, B:205:0x03be, B:206:0x03c4, B:208:0x03ca, B:223:0x0423, B:225:0x042c, B:227:0x0438, B:230:0x0440, B:233:0x0449, B:234:0x0463, B:236:0x046b, B:237:0x0470, B:240:0x0473, B:241:0x0476, B:170:0x033b, B:171:0x033f, B:173:0x0345, B:175:0x0351, B:150:0x02fe, B:151:0x0302, B:153:0x0308, B:155:0x0314, B:131:0x02b5, B:132:0x02b9, B:134:0x02bf, B:136:0x02cf, B:138:0x02d5, B:243:0x0482, B:245:0x048a, B:250:0x04aa, B:251:0x04af, B:252:0x04b0, B:253:0x04b7, B:238:0x0471, B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:269:0x00f7, inners: #1, #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x03f3 A[Catch: all -> 0x0415, TryCatch #2 {all -> 0x0415, blocks: (B:210:0x03e4, B:211:0x03e8, B:213:0x03f3, B:217:0x0409, B:220:0x0418, B:221:0x041f), top: B:272:0x03e4, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x0327 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static void a(File file, kg.a aVar, boolean z2, kg.c cVar) {
        Throwable th2;
        boolean z8;
        long j;
        boolean z10;
        boolean z11;
        ?? r7;
        MessageDigest messageDigest;
        CRC32 crc32;
        InputStream inputStreamQ;
        byte[] bArr;
        long j10;
        Iterator it;
        int i4;
        long j11;
        byte[] bArrDigest;
        long j12;
        long j13;
        Iterator it2;
        yh.p0 p0Var;
        long j14;
        kotlin.jvm.internal.m.f(file, "file");
        aVar.invoke();
        long length = file.length();
        Throwable th3 = null;
        if (22 > length || length >= 536870913) {
            d("Duplicate-entry JAR exceeds inspection bounds.");
            throw null;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        try {
            int iMin = (int) Math.min(randomAccessFile.length(), 65557L);
            byte[] bArr2 = new byte[iMin];
            long j15 = iMin;
            randomAccessFile.seek(randomAccessFile.length() - j15);
            randomAccessFile.readFully(bArr2);
            boolean z12 = false;
            pg.g gVar = new pg.g(0, iMin - 22, 1);
            ArrayList arrayList = new ArrayList();
            pg.f it3 = gVar.iterator();
            while (it3.f29952c) {
                Object next = it3.next();
                int iIntValue = ((Number) next).intValue();
                if (bArr2[iIntValue] == 80 && bArr2[iIntValue + 1] == 75 && bArr2[iIntValue + 2] == 5 && bArr2[iIntValue + 3] == 6 && iIntValue + 22 + c(iIntValue + 20, bArr2) == iMin) {
                    arrayList.add(next);
                }
            }
            if (arrayList.size() != 1) {
                d("Ambiguous duplicate-entry JAR directory.");
                throw null;
            }
            int iIntValue2 = ((Number) wf.m.E0(arrayList)).intValue();
            int iC = c(iIntValue2 + 10, bArr2);
            if (c(iIntValue2 + 4, bArr2) == 0 && c(iIntValue2 + 6, bArr2) == 0 && 1 <= iC && iC < 65535 && c(iIntValue2 + 8, bArr2) == iC) {
                int i10 = iIntValue2 + 12;
                if (b(i10, bArr2) != 4294967295L) {
                    int i11 = iIntValue2 + 16;
                    if (b(i11, bArr2) != 4294967295L && b(i10, bArr2) + b(i11, bArr2) <= (randomAccessFile.length() - j15) + ((long) iIntValue2)) {
                        randomAccessFile.close();
                        yh.s0 s0Var = new yh.s0(file);
                        try {
                            ?? arrayList2 = new ArrayList();
                            Enumeration enumeration = Collections.enumeration(s0Var.f36752a);
                            loop1: while (true) {
                                boolean zHasMoreElements = enumeration.hasMoreElements();
                                wf.u uVar = wf.u.f35061a;
                                char c10 = '/';
                                if (zHasMoreElements) {
                                    aVar.invoke();
                                    if (arrayList2.size() >= 65536) {
                                        throw new sc("ARCHIVE_LIMIT", "Too many entries in duplicate-license JAR.", uVar);
                                    }
                                    yh.p0 p0Var2 = (yh.p0) enumeration.nextElement();
                                    byte[] bArr3 = p0Var2.E;
                                    byte[] bArrCopyOf = bArr3 != null ? Arrays.copyOf(bArr3, bArr3.length) : null;
                                    if (bArrCopyOf == null) {
                                        d("Missing raw JAR entry name.");
                                        throw null;
                                    }
                                    try {
                                        String string = sg.a.f32172a.newDecoder().decode(ByteBuffer.wrap(bArrCopyOf)).toString();
                                        kotlin.jvm.internal.m.c(string);
                                        if (!string.equals(p0Var2.getName()) || sg.k.J0(string) || sg.k.f0(string, '\\')) {
                                            break;
                                        }
                                        List listG0 = sg.k.G0(string, new char[]{'/'}, 6);
                                        if (!listG0.isEmpty()) {
                                            Iterator it4 = listG0.iterator();
                                            while (it4.hasNext()) {
                                                if (kotlin.jvm.internal.m.a((String) it4.next(), "..")) {
                                                    break loop1;
                                                }
                                            }
                                        }
                                        for (int i12 = 0; i12 < string.length(); i12++) {
                                            if (string.charAt(i12) < ' ') {
                                                break loop1;
                                            }
                                        }
                                        if (!p0Var2.F.f36708c && wf.l.W(new Integer[]{0, 8}).contains(Integer.valueOf(p0Var2.f36740a))) {
                                            int i13 = yh.x0.f36785b;
                                            if (!p0Var2.F.f36708c && yh.x0.e(p0Var2)) {
                                                arrayList2.add(p0Var2);
                                            }
                                        }
                                        d("Unsupported duplicate-entry JAR encoding.");
                                        throw null;
                                    } catch (CharacterCodingException unused) {
                                        d("Invalid UTF-8 JAR entry name.");
                                        throw null;
                                    }
                                }
                                if (arrayList2.size() != iC) {
                                    d("Duplicate-entry JAR directory count mismatch.");
                                    throw null;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                int size = arrayList2.size();
                                int i14 = 0;
                                while (i14 < size) {
                                    Object obj = arrayList2.get(i14);
                                    i14++;
                                    String name = ((yh.p0) obj).getName();
                                    Object arrayList3 = linkedHashMap.get(name);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        linkedHashMap.put(name, arrayList3);
                                    }
                                    ((List) arrayList3).add(obj);
                                }
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    if (((List) entry.getValue()).size() > 1) {
                                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                if (!linkedHashMap2.isEmpty()) {
                                    Iterator it5 = linkedHashMap2.values().iterator();
                                    int size2 = 0;
                                    while (it5.hasNext()) {
                                        size2 += ((List) it5.next()).size();
                                    }
                                    if (size2 <= 128) {
                                        Iterator it6 = linkedHashMap2.entrySet().iterator();
                                        long j16 = 0;
                                        long j17 = 0;
                                        while (it6.hasNext()) {
                                            Map.Entry entry2 = (Map.Entry) it6.next();
                                            String str = (String) entry2.getKey();
                                            List<yh.p0> list = (List) entry2.getValue();
                                            kotlin.jvm.internal.m.c(str);
                                            if (sg.k.j0(str, c10)) {
                                                if (list == null || !list.isEmpty()) {
                                                    Iterator it7 = list.iterator();
                                                    while (true) {
                                                        if (it7.hasNext()) {
                                                            th2 = th3;
                                                            yh.p0 p0Var3 = (yh.p0) it7.next();
                                                            if (p0Var3.isDirectory() && p0Var3.f36741b == j16 && p0Var3.getCrc() == j16) {
                                                                th3 = th2;
                                                            }
                                                        }
                                                    }
                                                }
                                                th2 = th3;
                                                z8 = true;
                                                if (f5065c.contains(str)) {
                                                    if (list != null || !list.isEmpty()) {
                                                        it2 = list.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                p0Var = (yh.p0) it2.next();
                                                                if (p0Var.isDirectory()) {
                                                                    j = j16;
                                                                } else {
                                                                    j = j16;
                                                                    j14 = p0Var.f36741b;
                                                                    if (j > j14 && j14 < 1048577) {
                                                                        j16 = j;
                                                                    }
                                                                }
                                                                z10 = z12;
                                                            }
                                                        }
                                                    }
                                                    j = j16;
                                                    z10 = true;
                                                } else {
                                                    j = j16;
                                                    z10 = z12;
                                                }
                                                if (z2 || !sg.r.P(str, ".class", z12)) {
                                                    z11 = z12;
                                                } else {
                                                    if (list == null || !list.isEmpty()) {
                                                        Iterator it8 = list.iterator();
                                                        while (true) {
                                                            if (it8.hasNext()) {
                                                                yh.p0 p0Var4 = (yh.p0) it8.next();
                                                                if (!p0Var4.isDirectory()) {
                                                                    long j18 = p0Var4.f36741b;
                                                                    if (j > j18 || j18 >= 1048577) {
                                                                    }
                                                                }
                                                                z11 = z12;
                                                            }
                                                        }
                                                    }
                                                    z11 = true;
                                                }
                                                if (!z8 && !z10 && !z11) {
                                                    if (!f5063a.e(str) || f5064b.e(str)) {
                                                        if (list != null || !list.isEmpty()) {
                                                            for (yh.p0 p0Var5 : list) {
                                                                if (!p0Var5.isDirectory()) {
                                                                    j13 = p0Var5.f36741b;
                                                                    if (j <= j13 || j13 >= 65537) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    d("Ambiguous duplicate JAR entry: " + sg.k.T0(160, str));
                                                    throw th2;
                                                }
                                                r7 = th2;
                                                for (yh.p0 p0Var6 : list) {
                                                    aVar.invoke();
                                                    messageDigest = MessageDigest.getInstance("SHA-256");
                                                    crc32 = new CRC32();
                                                    inputStreamQ = s0Var.Q(p0Var6);
                                                    try {
                                                        bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                                        j10 = j;
                                                        while (true) {
                                                            aVar.invoke();
                                                            it = it6;
                                                            i4 = inputStreamQ.read(bArr);
                                                            if (i4 < 0) {
                                                                long j19 = j17;
                                                                long j20 = i4;
                                                                j10 += j20;
                                                                j12 = j19 + j20;
                                                                if (j10 <= p0Var6.f36741b || j12 > 4194304) {
                                                                    throw new sc("ARCHIVE_LIMIT", "Duplicate JAR documentation exceeds inspection bounds.", uVar);
                                                                }
                                                                messageDigest.update(bArr, 0, i4);
                                                                crc32.update(bArr, 0, i4);
                                                                it6 = it;
                                                                j17 = j12;
                                                            }
                                                        }
                                                        j11 = j17;
                                                        inputStreamQ.close();
                                                        if (j10 == p0Var6.f36741b || crc32.getValue() != p0Var6.getCrc()) {
                                                            d("Duplicate JAR documentation checksum mismatch.");
                                                            throw th2;
                                                        }
                                                        bArrDigest = messageDigest.digest();
                                                        if (!z10 && r7 != 0 && !MessageDigest.isEqual(r7, bArrDigest)) {
                                                            d("Conflicting duplicate JAR documentation: " + sg.k.T0(160, str));
                                                            throw th2;
                                                        }
                                                        r7 = bArrDigest;
                                                        it6 = it;
                                                        j17 = j11;
                                                    } catch (Throwable th4) {
                                                        try {
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            v6.a.e(inputStreamQ, th4);
                                                            throw th5;
                                                        }
                                                    }
                                                }
                                                z12 = false;
                                                th3 = th2;
                                                j16 = j;
                                                c10 = '/';
                                            } else {
                                                th2 = th3;
                                            }
                                            z8 = z12;
                                            if (f5065c.contains(str)) {
                                                j = j16;
                                                z10 = z12;
                                            } else if (list != null) {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        p0Var = (yh.p0) it2.next();
                                                        if (p0Var.isDirectory()) {
                                                            j = j16;
                                                            j14 = p0Var.f36741b;
                                                            if (j > j14) {
                                                            }
                                                        } else {
                                                            j = j16;
                                                        }
                                                        z10 = z12;
                                                    } else {
                                                        j = j16;
                                                        z10 = true;
                                                    }
                                                    j16 = j;
                                                }
                                            } else {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        p0Var = (yh.p0) it2.next();
                                                        if (p0Var.isDirectory()) {
                                                            j = j16;
                                                            j14 = p0Var.f36741b;
                                                            if (j > j14) {
                                                            }
                                                        } else {
                                                            j = j16;
                                                        }
                                                        z10 = z12;
                                                    } else {
                                                        j = j16;
                                                        z10 = true;
                                                    }
                                                    j16 = j;
                                                }
                                            }
                                            if (z2) {
                                                z11 = z12;
                                            } else {
                                                z11 = z12;
                                            }
                                            if (!z8) {
                                                if (!f5063a.e(str)) {
                                                }
                                                if (list != null) {
                                                }
                                                while (r4.hasNext()) {
                                                    if (!p0Var5.isDirectory()) {
                                                        j13 = p0Var5.f36741b;
                                                        if (j <= j13) {
                                                        }
                                                    }
                                                    d("Ambiguous duplicate JAR entry: " + sg.k.T0(160, str));
                                                    throw th2;
                                                }
                                            }
                                            r7 = th2;
                                            while (true) {
                                                aVar.invoke();
                                                messageDigest = MessageDigest.getInstance("SHA-256");
                                                crc32 = new CRC32();
                                                inputStreamQ = s0Var.Q(p0Var6);
                                                bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                                j10 = j;
                                                while (true) {
                                                    aVar.invoke();
                                                    it = it6;
                                                    i4 = inputStreamQ.read(bArr);
                                                    if (i4 < 0) {
                                                        j11 = j17;
                                                        inputStreamQ.close();
                                                        if (j10 == p0Var6.f36741b) {
                                                        }
                                                        d("Duplicate JAR documentation checksum mismatch.");
                                                        throw th2;
                                                    }
                                                    long j110 = j17;
                                                    long j21 = i4;
                                                    j10 += j21;
                                                    j12 = j110 + j21;
                                                    if (j10 <= p0Var6.f36741b) {
                                                    }
                                                    throw new sc("ARCHIVE_LIMIT", "Duplicate JAR documentation exceeds inspection bounds.", uVar);
                                                    messageDigest.update(bArr, 0, i4);
                                                    crc32.update(bArr, 0, i4);
                                                    it6 = it;
                                                    j17 = j12;
                                                }
                                                r7 = bArrDigest;
                                                it6 = it;
                                                j17 = j11;
                                            }
                                        }
                                        int size3 = arrayList2.size();
                                        for (?? r10 = z12; r10 < size3; r10++) {
                                            Object obj2 = arrayList2.get(r10);
                                            aVar.invoke();
                                            String name2 = ((yh.p0) obj2).getName();
                                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                                            cVar.invoke(name2);
                                        }
                                        s0Var.close();
                                        return;
                                    }
                                }
                                d("Unverified duplicate-entry JAR layout.");
                                throw null;
                                try {
                                    throw th;
                                } catch (Throwable th6) {
                                    v6.a.e(s0Var, th);
                                    throw th6;
                                }
                            }
                            d("Unsafe duplicate-entry JAR path.");
                            throw null;
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                }
            }
            d("Unsupported duplicate-entry JAR directory.");
            throw null;
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                v6.a.e(randomAccessFile, th8);
                throw th9;
            }
        }
    }

    public static final long b(int i4, byte[] bArr) {
        pg.f it = new pg.g(0, 3, 1).iterator();
        long j = 0;
        while (it.f29952c) {
            int iNextInt = it.nextInt();
            j |= (((long) bArr[i4 + iNextInt]) & 255) << (iNextInt * 8);
        }
        return j;
    }

    public static final int c(int i4, byte[] bArr) {
        return ((bArr[i4 + 1] & 255) << 8) | (bArr[i4] & 255);
    }

    public static final void d(String str) throws ZipException {
        throw new ZipException(str);
    }
}
