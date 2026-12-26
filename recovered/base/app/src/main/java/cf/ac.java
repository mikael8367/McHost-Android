package cf;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f3229a = new sg.i("[a-z][a-z0-9_]{1,63}");

    /* JADX WARN: Code duplicated, block: B:169:0x0317  */
    /* JADX WARN: Code duplicated, block: B:170:0x031a  */
    public static w4 a(String str, String str2) {
        Object obj;
        Object objI;
        Object obj2;
        String str3;
        int length;
        String str4 = "mandatory";
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            int length2 = bytes.length;
            int i4 = 1;
            String str5 = "Failed requirement.";
            try {
                if (1 > length2 || length2 >= 65537) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                mi.q qVarB = mi.t.b(str);
                if (qVarB.h() || !wf.m.e0(wf.l.W(new String[]{"javafml", "lowcodefml"}), qVarB.g("modLoader"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                sg.i iVar = y4.f5329a;
                if (!y4.e(qVarB.g("loaderVersion"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (qVarB.e("features") != null) {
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
                    int i10 = 0;
                    while (true) {
                        sg.i iVar2 = f3229a;
                        String str6 = "modId";
                        if (i10 >= size2) {
                            obj = null;
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            mi.y yVarE = qVarB.e("dependencies");
                            if (yVarE != null) {
                                if (yVarE.keySet().size() > 128) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                Set setKeySet = linkedHashMap.keySet();
                                kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : setKeySet) {
                                    if (yVarE.keySet().contains((String) obj3)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                int size3 = arrayList3.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj4 = arrayList3.get(i11);
                                    i11++;
                                    kotlin.jvm.internal.m.e(obj4, "next(...)");
                                    mi.u uVarF2 = yVarE.f(th.E((String) obj4));
                                    if (uVarF2 == null) {
                                        return null;
                                    }
                                    String str7 = str4;
                                    if (uVarF2.size() > 128) {
                                        throw new IllegalArgumentException(str5);
                                    }
                                    int size4 = uVarF2.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        mi.y yVar = yVarE;
                                        mi.y yVarA = uVarF2.a(i12);
                                        int i13 = i12;
                                        String strG = yVarA.g(str6);
                                        if (strG == null) {
                                            return null;
                                        }
                                        int i14 = size3;
                                        try {
                                            if (yVarA.d(x5.l(str7)) != null && !(yVarA.d(x5.l(str7)) instanceof Boolean)) {
                                                throw new IllegalArgumentException(str5);
                                            }
                                        } catch (mi.v unused) {
                                        }
                                        String strG2 = yVarA.g(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                                        int i15 = i11;
                                        String str8 = strG2 == null ? "required" : strG2;
                                        mi.u uVar = uVarF2;
                                        Locale locale = Locale.ROOT;
                                        String lowerCase = str8.toLowerCase(locale);
                                        ArrayList arrayList4 = arrayList3;
                                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                        String strG3 = yVarA.g("side");
                                        String str9 = str6;
                                        String str10 = strG3 == null ? "BOTH" : strG3;
                                        int i16 = size4;
                                        String strG4 = yVarA.g("versionRange");
                                        String str11 = strG4 == null ? "" : strG4;
                                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                                        String str12 = str5;
                                        Set setW = wf.l.W(new String[]{"NONE", "BEFORE", "AFTER"});
                                        String strG5 = yVarA.g("ordering");
                                        if (strG5 == null) {
                                            strG5 = "NONE";
                                        }
                                        if (!setW.contains(strG5)) {
                                            throw new IllegalArgumentException(str12);
                                        }
                                        if (!iVar2.e(strG) || !wf.l.W(new String[]{"BOTH", "CLIENT", "SERVER"}).contains(str10) || !wf.l.W(new String[]{"required", "optional", "incompatible", "discouraged"}).contains(lowerCase) || (str11.length() != 0 && !y4.e(str11))) {
                                            throw new IllegalArgumentException(str12);
                                        }
                                        if (str10.equals("CLIENT") || !lowerCase.equals("required") || wf.l.W(new String[]{"minecraft", "neoforge"}).contains(strG)) {
                                            str3 = str11;
                                        } else {
                                            str3 = str11;
                                            arrayList.add(new x4(strG, str3));
                                        }
                                        if (!str10.equals("CLIENT") && !lowerCase.equals("required") && (!lowerCase.equals("optional") || !wf.l.W(new String[]{"", "*"}).contains(str3))) {
                                            String upperCase = lowerCase.toUpperCase(locale);
                                            kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                                            arrayList2.add(new u4(strG, str3, v4.valueOf(upperCase)));
                                        }
                                        i12 = i13 + 1;
                                        yVarE = yVar;
                                        size3 = i14;
                                        uVarF2 = uVar;
                                        i11 = i15;
                                        arrayList3 = arrayList4;
                                        size4 = i16;
                                        str6 = str9;
                                        linkedHashMap = linkedHashMap2;
                                        str5 = str12;
                                    }
                                    str4 = str7;
                                }
                            }
                            objI = new w4(linkedHashMap, arrayList, arrayList2, 4);
                            break;
                        }
                        mi.y yVarA2 = uVarF.a(i10);
                        String strG6 = yVarA2.g("modId");
                        if (strG6 != null) {
                            String strG7 = yVarA2.g("version");
                            if (strG7 == null) {
                                return null;
                            }
                            if (strG7.equals("${file.jarVersion}")) {
                                if (str2 == null) {
                                    return null;
                                }
                                strG7 = str2;
                            }
                            if (iVar2.e(strG6) && i4 <= (length = strG7.length()) && length < 129) {
                                for (int i17 = 0; i17 < strG7.length(); i17++) {
                                    char cCharAt = strG7.charAt(i17);
                                    if (!l3.F(cCharAt) && !sg.k.f0("${}", cCharAt)) {
                                    }
                                }
                                if (linkedHashMap.put(strG6, strG7) == null) {
                                    i10++;
                                    i4 = 1;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    if (objI instanceof vf.h) {
                        obj2 = obj;
                    } else {
                        obj2 = objI;
                    }
                    return (w4) obj2;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                objI = n5.i(th);
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        objI = n5.i(th);
        if (objI instanceof vf.h) {
            obj2 = obj;
        } else {
            obj2 = objI;
        }
        return (w4) obj2;
    }
}
