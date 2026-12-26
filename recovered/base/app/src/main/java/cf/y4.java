package cf;

import com.google.android.gms.internal.ads.zu;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f5329a = new sg.i("[a-z][a-z0-9_]{1,63}");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5330b = "${file.jarVersion}";

    /* JADX WARN: Code duplicated, block: B:114:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x018a A[SYNTHETIC] */
    public static Set a(Map proofs, zu zuVar) {
        kotlin.jvm.internal.m.f(proofs, "proofs");
        if (zuVar == null || kotlin.jvm.internal.m.a((String) zuVar.f15778a, f9.f.h(proofs))) {
            Collection collectionValues = proofs.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((w4) it.next()).f5157c != null) {
                        return j5.i(proofs, zuVar);
                    }
                }
            }
            Collection collectionValues2 = proofs.values();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                wf.r.Y(((w4) it2.next()).f5155a.keySet(), arrayList);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                String str = (String) obj;
                Object a0Var = linkedHashMap.get(str);
                if (a0Var == null && !linkedHashMap.containsKey(str)) {
                    a0Var = new kotlin.jvm.internal.a0();
                }
                kotlin.jvm.internal.a0 a0Var2 = (kotlin.jvm.internal.a0) a0Var;
                a0Var2.f26120a++;
                linkedHashMap.put(str, a0Var2);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                kotlin.jvm.internal.m.d(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
                if ((entry instanceof lg.a) && !(entry instanceof lg.c)) {
                    kotlin.jvm.internal.f0.g(entry, "kotlin.collections.MutableMap.MutableEntry");
                    throw null;
                }
                entry.setValue(Integer.valueOf(((kotlin.jvm.internal.a0) entry.getValue()).f26120a));
            }
            Map mapB = kotlin.jvm.internal.f0.b(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : mapB.entrySet()) {
                if (((Number) entry2.getValue()).intValue() > 1) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (linkedHashMap2.keySet().isEmpty()) {
                LinkedHashMap linkedHashMapZ0 = wf.z.z0(proofs);
                int size2 = proofs.size() + 1;
                for (int i10 = 0; i10 < size2; i10++) {
                    Collection collectionValues3 = linkedHashMapZ0.values();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = collectionValues3.iterator();
                    while (it3.hasNext()) {
                        wf.r.Y(((w4) it3.next()).f5155a.entrySet(), arrayList2);
                    }
                    int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
                    if (iJ0 < 16) {
                        iJ0 = 16;
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(iJ0);
                    int size3 = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        Map.Entry entry3 = (Map.Entry) obj2;
                        linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    for (Map.Entry entry4 : linkedHashMapZ0.entrySet()) {
                        w4 w4Var = (w4) entry4.getValue();
                        ArrayList arrayList3 = w4Var.f5156b;
                        if (arrayList3 == null || !arrayList3.isEmpty()) {
                            int size4 = arrayList3.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 < size4) {
                                    Object obj3 = arrayList3.get(i12);
                                    i12++;
                                    x4 x4Var = (x4) obj3;
                                    String str2 = (String) linkedHashMap3.get(x4Var.f5240a);
                                    if (str2 == null || !c(str2, x4Var.f5241b)) {
                                    }
                                } else if (!b(w4Var.f5158d, linkedHashMap3, zuVar)) {
                                }
                                linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                            }
                        } else if (!b(w4Var.f5158d, linkedHashMap3, zuVar)) {
                            linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap4.keySet();
                    if (setKeySet.isEmpty()) {
                        return linkedHashMapZ0.keySet();
                    }
                    Iterator it4 = setKeySet.iterator();
                    while (it4.hasNext()) {
                        linkedHashMapZ0.remove((String) it4.next());
                    }
                }
            }
        }
        return wf.v.f35062a;
    }

    public static boolean b(List conditions, LinkedHashMap linkedHashMap, zu zuVar) {
        String str;
        kotlin.jvm.internal.m.f(conditions, "conditions");
        if (!conditions.isEmpty()) {
            Iterator it = conditions.iterator();
            while (it.hasNext()) {
                u4 u4Var = (u4) it.next();
                v4 v4Var = u4Var.f4979c;
                String str2 = u4Var.f4978b;
                String str3 = u4Var.f4977a;
                int iOrdinal = v4Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        String str4 = (String) linkedHashMap.get(str3);
                        if (str4 == null || !(!c(str4, str2))) {
                            if (zuVar == null || !zuVar.j(str3)) {
                                return false;
                            }
                        }
                    } else if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                } else if (!wf.l.W(new String[]{"", "*"}).contains(str2) && ((str = (String) linkedHashMap.get(str3)) == null || !c(str, str2))) {
                    if (zuVar == null || !zuVar.j(str3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    public static boolean c(String str, String range) {
        Object objI;
        boolean z2;
        String strSubstring;
        int i4;
        String version = str;
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(range, "range");
        try {
            int length = version.length();
            boolean z8 = true;
            if (1 > length || length >= 129 || (range.length() != 0 && !e(range))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (range.length() == 0) {
                return true;
            }
            ki.j jVarA = ki.j.a(range);
            ki.g gVar = new ki.g();
            ki.b bVar = ki.b.f26084b;
            gVar.f26091a = version;
            gVar.f26092b = new ki.d();
            String lowerCase = version.toLowerCase(Locale.ENGLISH);
            ki.d dVar = gVar.f26092b;
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(dVar);
            int i10 = 0;
            boolean z10 = false;
            for (int i11 = 0; i11 < lowerCase.length(); i11++) {
                char cCharAt = lowerCase.charAt(i11);
                if (cCharAt == '.') {
                    if (i11 == i10) {
                        dVar.add(bVar);
                    } else {
                        dVar.add(ki.g.a(lowerCase.substring(i10, i11), z10));
                    }
                    i4 = i11 + 1;
                } else {
                    if (cCharAt == '-') {
                        if (i11 == i10) {
                            dVar.add(bVar);
                        } else {
                            dVar.add(ki.g.a(lowerCase.substring(i10, i11), z10));
                        }
                        i4 = i11 + 1;
                        ki.d dVar2 = new ki.d();
                        dVar.add(dVar2);
                        arrayDeque.push(dVar2);
                        dVar = dVar2;
                    } else if (Character.isDigit(cCharAt)) {
                        if (!z10 && i11 > i10) {
                            dVar.add(new ki.f(lowerCase.substring(i10, i11), true));
                            ki.d dVar3 = new ki.d();
                            dVar.add(dVar3);
                            arrayDeque.push(dVar3);
                            dVar = dVar3;
                            i10 = i11;
                        }
                        z10 = true;
                    } else {
                        if (z10 && i11 > i10) {
                            dVar.add(ki.g.a(lowerCase.substring(i10, i11), true));
                            ki.d dVar4 = new ki.d();
                            dVar.add(dVar4);
                            arrayDeque.push(dVar4);
                            dVar = dVar4;
                            i10 = i11;
                        }
                        z10 = false;
                    }
                }
                i10 = i4;
            }
            if (lowerCase.length() > i10) {
                dVar.add(ki.g.a(lowerCase.substring(i10), z10));
            }
            while (!arrayDeque.isEmpty()) {
                ki.d dVar5 = (ki.d) arrayDeque.pop();
                for (int size = dVar5.size() - 1; size >= 0; size--) {
                    ki.c cVar = (ki.c) dVar5.get(size);
                    if (!cVar.d()) {
                        if (!(cVar instanceof ki.d)) {
                            break;
                        }
                    } else {
                        dVar5.remove(size);
                    }
                }
            }
            int iIndexOf = version.indexOf(45);
            if (iIndexOf < 0) {
                strSubstring = null;
                z2 = false;
            } else {
                z2 = false;
                String strSubstring2 = version.substring(0, iIndexOf);
                strSubstring = version.substring(iIndexOf + 1);
                version = strSubstring2;
            }
            if (strSubstring != null && (strSubstring.length() == 1 || !strSubstring.startsWith("0"))) {
                ki.h.c(strSubstring);
            }
            if (version.contains(".") || version.startsWith("0")) {
                StringTokenizer stringTokenizer = new StringTokenizer(version, ".");
                if (stringTokenizer.hasMoreTokens()) {
                    ki.h.b(stringTokenizer);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    ki.h.b(stringTokenizer);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    ki.h.b(stringTokenizer);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    ?? NextToken = stringTokenizer.nextToken();
                    int i12 = ji.a.f25117a;
                    if (NextToken != 0 && NextToken.length() != 0) {
                        int length2 = NextToken.length();
                        for (?? r10 = z2; r10 < length2 && Character.isDigit(NextToken.charAt(r10)); r10++) {
                        }
                    }
                }
                if (!version.contains("..") && !version.startsWith(".")) {
                    version.endsWith(".");
                }
            } else {
                ki.h.c(version);
            }
            ?? r7 = jVarA.f26101b;
            int size2 = r7.size();
            ?? r11 = z2;
            while (true) {
                if (r11 >= size2) {
                    z8 = z2;
                    break;
                }
                Object obj = r7.get(r11);
                r11++;
                ki.i iVar = (ki.i) obj;
                ki.h hVar = iVar.f26095a;
                if (hVar != null) {
                    int iB = hVar.f26093a.f26092b.b(gVar.f26092b);
                    if (iB != 0 || iVar.f26096b) {
                        if (iB > 0) {
                        }
                    }
                }
                ki.h hVar2 = iVar.f26097c;
                if (hVar2 == null) {
                    break;
                }
                int iB2 = hVar2.f26093a.f26092b.b(gVar.f26092b);
                if (iB2 != 0 || iVar.f26098d) {
                    if (iB2 >= 0) {
                        break;
                    }
                }
            }
            objI = Boolean.valueOf(z8);
            Object obj2 = Boolean.FALSE;
            if (objI instanceof vf.h) {
                objI = obj2;
            }
            return ((Boolean) objI).booleanValue();
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    public static w4 d(String str, String str2) {
        ?? r7;
        Object objI;
        ?? r10;
        String strG;
        int length;
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            int length2 = bytes.length;
            try {
                if (1 > length2 || length2 >= 65537) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                mi.q qVarB = mi.t.b(str);
                if (qVarB.h() || !wf.m.e0(wf.l.W(new String[]{"javafml", "lowcodefml"}), qVarB.g("modLoader"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!e(qVarB.g("loaderVersion"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                mi.u uVarF = qVarB.f(x5.l("mods"));
                if (uVarF != null) {
                    int size = uVarF.size();
                    if (1 > size || size >= 33) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int size2 = uVarF.size();
                    int i4 = 0;
                    while (true) {
                        sg.i iVar = f5329a;
                        if (i4 < size2) {
                            mi.y yVarA = uVarF.a(i4);
                            String strG2 = yVarA.g("modId");
                            if (strG2 != null && (strG = yVarA.g("version")) != null) {
                                if (strG.equals(f5330b)) {
                                    if (str2 != null) {
                                        strG = str2;
                                    }
                                }
                                if (iVar.e(strG2) && 1 <= (length = strG.length()) && length < 129) {
                                    for (int i10 = 0; i10 < strG.length(); i10++) {
                                        char cCharAt = strG.charAt(i10);
                                        if (!l3.F(cCharAt) && !sg.k.f0("${}", cCharAt)) {
                                        }
                                    }
                                    if (linkedHashMap.put(strG2, strG) == null) {
                                        i4++;
                                    }
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                        } else {
                            ArrayList arrayList = new ArrayList();
                            mi.y yVarE = qVarB.e("dependencies");
                            try {
                                if (yVarE != null) {
                                    try {
                                        int i11 = 128;
                                        if (yVarE.keySet().size() > 128) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        Set setKeySet = linkedHashMap.keySet();
                                        kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj : setKeySet) {
                                            if (yVarE.keySet().contains((String) obj)) {
                                                arrayList2.add(obj);
                                            }
                                        }
                                        int size3 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size3) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            kotlin.jvm.internal.m.e(obj2, "next(...)");
                                            mi.u uVarF2 = yVarE.f(th.E((String) obj2));
                                            if (uVarF2 != null) {
                                                if (uVarF2.size() > i11) {
                                                    throw new IllegalArgumentException("Failed requirement.");
                                                }
                                                int size4 = uVarF2.size();
                                                int i13 = 0;
                                                while (i13 < size4) {
                                                    mi.y yVarA2 = uVarF2.a(i13);
                                                    String strG3 = yVarA2.g("modId");
                                                    if (strG3 != null) {
                                                        Boolean boolA = yVarA2.a(x5.l("mandatory"));
                                                        if (boolA == null) {
                                                            return null;
                                                        }
                                                        boolean zBooleanValue = boolA.booleanValue();
                                                        String strG4 = yVarA2.g("side");
                                                        mi.y yVar = yVarE;
                                                        String str3 = strG4 == null ? "BOTH" : strG4;
                                                        int i14 = size3;
                                                        String strG5 = yVarA2.g("versionRange");
                                                        if (strG5 == null) {
                                                            strG5 = "";
                                                        }
                                                        if (!iVar.e(strG3) || !wf.l.W(new String[]{"BOTH", "SERVER", "CLIENT"}).contains(str3) || (strG5.length() != 0 && !e(strG5))) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        if (zBooleanValue && !str3.equals("CLIENT") && !wf.l.W(new String[]{"forge", "minecraft"}).contains(strG3)) {
                                                            arrayList.add(new x4(strG3, strG5));
                                                        }
                                                        i13++;
                                                        size3 = i14;
                                                        yVarE = yVar;
                                                        i11 = 128;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r7 = 0;
                                        objI = n5.i(th);
                                        r10 = r7;
                                    }
                                }
                                r10 = 0;
                                objI = new w4(linkedHashMap, arrayList, (ArrayList) null, 12);
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    }
                    return (w4) (objI instanceof vf.h ? r10 : objI);
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                r7 = length2;
            }
        } catch (Throwable th5) {
            th = th5;
            r7 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r1.matcher(r3).matches() != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean e(java.lang.String r3) {
        /*
            java.lang.String r0 = "Failed requirement."
            if (r3 == 0) goto L4d
            int r1 = r3.length()     // Catch: java.lang.Throwable -> L53
            r2 = 1
            if (r2 > r1) goto L4d
            r2 = 257(0x101, float:3.6E-43)
            if (r1 >= r2) goto L4d
            java.lang.String r1 = "[("
            char r2 = sg.k.k0(r3)     // Catch: java.lang.Throwable -> L53
            boolean r1 = sg.k.f0(r1, r2)     // Catch: java.lang.Throwable -> L53
            if (r1 != 0) goto L38
            java.lang.String r1 = "*"
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L53
            if (r1 != 0) goto L38
            java.lang.String r1 = "[0-9][A-Za-z0-9_.+\\-]*"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "compile(...)"
            kotlin.jvm.internal.m.e(r1, r2)     // Catch: java.lang.Throwable -> L53
            java.util.regex.Matcher r1 = r1.matcher(r3)     // Catch: java.lang.Throwable -> L53
            boolean r1 = r1.matches()     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L4d
        L38:
            ki.j r3 = ki.j.a(r3)     // Catch: java.lang.Throwable -> L53
            java.util.ArrayList r3 = r3.f26101b     // Catch: java.lang.Throwable -> L53
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L47
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L53
            goto L58
        L47:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L53
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L53
            throw r3     // Catch: java.lang.Throwable -> L53
        L4d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L53
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L53
            throw r3     // Catch: java.lang.Throwable -> L53
        L53:
            r3 = move-exception
            vf.h r3 = cf.n5.i(r3)
        L58:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r1 = r3 instanceof vf.h
            if (r1 == 0) goto L5f
            r3 = r0
        L5f:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.y4.e(java.lang.String):boolean");
    }
}
