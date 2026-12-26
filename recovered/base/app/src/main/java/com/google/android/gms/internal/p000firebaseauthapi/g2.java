package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f16443a;

    static {
        char[] cArr = new char[80];
        f16443a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i4, StringBuilder sb2) {
        while (i4 > 0) {
            int i10 = 80;
            if (i4 <= 80) {
                i10 = i4;
            }
            sb2.append(f16443a, 0, i10);
            i4 -= i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:102:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x020e  */
    /* JADX WARN: Code duplicated, block: B:125:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0172  */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b  */
    /* JADX WARN: Code duplicated, block: B:68:0x018e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0192  */
    /* JADX WARN: Code duplicated, block: B:73:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01da  */
    public static void b(u1 u1Var, StringBuilder sb2, int i4) {
        int i10;
        int i11;
        Method method;
        Method method2;
        Object objI;
        boolean zBooleanValue;
        boolean zEquals;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = u1Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i10 = 3;
            if (i12 >= length) {
                break;
            }
            Method method5 = declaredMethods[i12];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i10);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i11 = i10;
            } else {
                i11 = i10;
                if (method4.getReturnType().equals(List.class)) {
                    c(sb2, i4, strSubstring.substring(0, strSubstring.length() - 4), u1.i(method4, u1Var, new Object[0]));
                }
                i10 = i11;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method3 = (Method) entry.getValue()) != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                c(sb2, i4, strSubstring.substring(0, strSubstring.length() - 3), u1.i(method3, u1Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring))) {
                if (strSubstring.endsWith("Bytes")) {
                    if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has".concat(strSubstring));
                        if (method != null) {
                            objI = u1.i(method, u1Var, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = true;
                                if (objI instanceof Boolean) {
                                    if (((Boolean) objI).booleanValue()) {
                                        zEquals = false;
                                    } else {
                                        zEquals = true;
                                    }
                                } else if (objI instanceof Integer) {
                                    if (((Integer) objI).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof Float) {
                                    if (Float.floatToRawIntBits(((Float) objI).floatValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof Double) {
                                    if (Double.doubleToRawLongBits(((Double) objI).doubleValue()) == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objI instanceof String) {
                                    zEquals = objI.equals("");
                                } else if (objI instanceof f1) {
                                    zEquals = objI.equals(f1.f16410b);
                                } else if ((objI instanceof c1) ? !((objI instanceof Enum) && ((Enum) objI).ordinal() == 0) : objI != ((u1) ((u1) ((c1) objI)).h(6))) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) u1.i(method2, u1Var, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                c(sb2, i4, strSubstring, objI);
                            }
                        }
                    }
                } else {
                    method = (Method) entry.getValue();
                    method2 = (Method) map.get("has".concat(strSubstring));
                    if (method != null) {
                        objI = u1.i(method, u1Var, new Object[0]);
                        if (method2 == null) {
                            zBooleanValue = true;
                            if (objI instanceof Boolean) {
                                if (((Boolean) objI).booleanValue()) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof Integer) {
                                if (((Integer) objI).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objI).floatValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof Double) {
                                if (Double.doubleToRawLongBits(((Double) objI).doubleValue()) == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objI instanceof String) {
                                zEquals = objI.equals("");
                            } else if (objI instanceof f1) {
                                zEquals = objI.equals(f1.f16410b);
                            } else if (objI instanceof c1) {
                                zEquals = false;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) u1.i(method2, u1Var, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            c(sb2, i4, strSubstring, objI);
                        }
                    }
                }
            }
            i10 = i11;
        }
        r2 r2Var = u1Var.zzb;
        if (r2Var != null) {
            for (int i13 = 0; i13 < r2Var.f16764a; i13++) {
                c(sb2, i4, String.valueOf(r2Var.f16765b[i13] >>> 3), r2Var.f16766c[i13]);
            }
        }
    }

    public static void c(StringBuilder sb2, int i4, String str, Object obj) {
        String strReplace;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c(sb2, i4, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                c(sb2, i4, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        a(i4, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i10 = 1; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof f1) {
                sb2.append(": \"");
                sb2.append(b8.V(((f1) obj).n()));
                sb2.append('\"');
                return;
            }
            if (obj instanceof u1) {
                sb2.append(" {");
                b((u1) obj, sb2, i4 + 2);
                sb2.append("\n");
                a(i4, sb2);
                sb2.append("}");
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb2.append(": ");
                sb2.append(obj);
                return;
            }
            sb2.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i11 = i4 + 2;
            c(sb2, i11, "key", entry.getKey());
            c(sb2, i11, "value", entry.getValue());
            sb2.append("\n");
            a(i4, sb2);
            sb2.append("}");
            return;
        }
        sb2.append(": \"");
        String strReplace2 = (String) obj;
        boolean z2 = false;
        boolean z8 = false;
        boolean z10 = false;
        for (int i12 = 0; i12 < strReplace2.length(); i12++) {
            char cCharAt2 = strReplace2.charAt(i12);
            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                strReplace = b8.V(strReplace2.getBytes(StandardCharsets.UTF_8));
                sb2.append(strReplace);
                sb2.append('\"');
            } else {
                if (cCharAt2 == '\"') {
                    z10 = true;
                } else if (cCharAt2 == '\'') {
                    z8 = true;
                } else if (cCharAt2 == '\\') {
                    z2 = true;
                }
            }
        }
        if (z2) {
            strReplace2 = strReplace2.replace("\\", "\\\\");
        }
        if (z8) {
            strReplace2 = strReplace2.replace("'", "\\'");
        }
        strReplace = z10 ? strReplace2.replace("\"", "\\\"") : strReplace2;
        sb2.append(strReplace);
        sb2.append('\"');
    }
}
