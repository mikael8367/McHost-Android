package com.google.android.gms.internal.ads;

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
public abstract class yp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f15356a;

    static {
        char[] cArr = new char[80];
        f15356a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb2, int i4, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb2, i4, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb2, i4, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        c(i4, sb2);
        int i10 = 0;
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof qo1) {
                sb2.append(": \"");
                String[] strArr = nq1.f10972a;
                sb2.append(nq1.a(((qo1) obj).a()));
                sb2.append('\"');
                return;
            }
            if (obj instanceof fp1) {
                sb2.append(" {");
                b((fp1) obj, sb2, i4 + 2);
                sb2.append("\n");
                c(i4, sb2);
                sb2.append("}");
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb2.append(": ");
                sb2.append(obj);
                return;
            }
            int i12 = i4 + 2;
            sb2.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            a(sb2, i12, "key", entry.getKey());
            a(sb2, i12, "value", entry.getValue());
            sb2.append("\n");
            c(i4, sb2);
            sb2.append("}");
            return;
        }
        sb2.append(": \"");
        String string = (String) obj;
        String[] strArr2 = nq1.f10972a;
        int length = string.length();
        StringBuilder sb4 = null;
        int i13 = 0;
        while (i10 < length) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 > 127) {
                string = nq1.a(string.getBytes(StandardCharsets.UTF_8));
                sb2.append(string);
                sb2.append('\"');
            }
            int i14 = i10 + 1;
            String str2 = nq1.f10972a[cCharAt2];
            if (str2 != null) {
                if (sb4 == null) {
                    sb4 = new StringBuilder(length + 16);
                }
                if (i13 < i10) {
                    sb4.append((CharSequence) string, i13, i10);
                }
                sb4.append(str2);
                i13 = i14;
            }
            i10 = i14;
        }
        if (sb4 != null) {
            if (i13 < length) {
                sb4.append((CharSequence) string, i13, length);
            }
            string = sb4.toString();
        }
        sb2.append(string);
        sb2.append('\"');
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    public static void b(fp1 fp1Var, StringBuilder sb2, int i4) {
        int i10;
        int i11;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = fp1Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i10 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i10);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i11 = i10;
            } else {
                i11 = i10;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb2, i4, strSubstring.substring(0, strSubstring.length() - 4), fp1.j(method2, fp1Var, new Object[0]));
                }
                i10 = i11;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb2, i4, strSubstring.substring(0, strSubstring.length() - 3), fp1.j(method, fp1Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objJ = fp1.j(method4, fp1Var, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) fp1.j(method5, fp1Var, new Object[0])).booleanValue();
                    } else if (objJ instanceof Boolean) {
                        if (((Boolean) objJ).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objJ instanceof Integer) {
                        if (((Integer) objJ).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objJ instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objJ).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objJ instanceof Double)) {
                        if (objJ instanceof String) {
                            zEquals = objJ.equals("");
                        } else if (objJ instanceof qo1) {
                            zEquals = objJ.equals(qo1.f12119b);
                        } else if (!(objJ instanceof ho1) ? !((objJ instanceof Enum) && ((Enum) objJ).ordinal() == 0) : objJ != fp1.s(((fp1) ((ho1) objJ)).getClass())) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objJ).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        a(sb2, i4, strSubstring, objJ);
                    }
                }
            }
            i10 = i11;
        }
        qq1 qq1Var = fp1Var.zzt;
        if (qq1Var != null) {
            for (int i13 = 0; i13 < qq1Var.f12149a; i13++) {
                a(sb2, i4, String.valueOf(qq1Var.f12150b[i13] >>> 3), qq1Var.f12151c[i13]);
            }
        }
    }

    public static void c(int i4, StringBuilder sb2) {
        while (i4 > 0) {
            int i10 = 80;
            if (i4 <= 80) {
                i10 = i4;
            }
            sb2.append(f15356a, 0, i10);
            i4 -= i10;
        }
    }
}
