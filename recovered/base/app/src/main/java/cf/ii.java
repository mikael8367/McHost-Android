package cf;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3999d;

    public static final ExecutorService a(boolean z2) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new r5.c(z2));
        kotlin.jvm.internal.m.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    public static hi c(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.4.13")) {
            return null;
        }
        Map mapP0 = wf.z.p0(new vf.g(160055L, "bdc500513554df4cf01f84fa7d4adb1d4bb48add48ec21d070cfcc24bcf18c49bb636abe5ad9b3b8a317d5f74d02b4cb84877e398810075fe4c27b772454d81f"), new vf.g(212286L, "07f3890ac55345eb4c7091af03ca7523ee5eb6a7db0a651479096d1a85ebbdfccc6c5e81de6546fcb2e5a9953c89cdacdc98e2ffd6aa020da3d72d8f295f8fa3"));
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
            if (mapP0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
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
        if (mapP0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapP0.entrySet().iterator();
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
        File file7 = new File(file2, "McHostRyoServerSide.jar");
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
        InputStream resourceAsStream = ii.class.getResourceAsStream("/mchost-compat/ryo-server-side-023.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new of(21), 30), "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f")) {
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
                    return new hi(arrayList.size());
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

    public static Integer d(j8 j8Var, int i4) {
        List listF = f(j8Var.f4044b, j8Var.f4043a, j8Var.f4045c, j8Var.f4048f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= i4 && iIntValue != j8Var.f4046d) {
                arrayList.add(obj);
            }
        }
        return (Integer) wf.m.y0(arrayList);
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static List f(String minecraft, q7 loader, String loaderVersion, int i4) {
        Integer num;
        Integer num2;
        Integer num3;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(loaderVersion, "loaderVersion");
        List listG0 = sg.k.G0(minecraft, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 == null) {
                return th.E(Integer.valueOf(i4));
            }
            arrayList.add(numA0);
        }
        Integer num4 = (Integer) wf.m.n0(0, arrayList);
        boolean z2 = num4 != null && num4.intValue() == 1 && (num3 = (Integer) wf.m.n0(1, arrayList)) != null && num3.intValue() == 16;
        if (z2 && i4 == 8 && loader == q7.f4673b && minecraft.equals("1.16.5") && !l8.b("36.2.26", loaderVersion)) {
            return th.F(8, 17);
        }
        if (z2 && i4 == 8 && wf.l.W(new q7[]{q7.f4674c, q7.f4675d}).contains(loader)) {
            return th.F(8, 17);
        }
        if (i4 == 17 && (num2 = (Integer) wf.m.n0(0, arrayList)) != null && num2.intValue() == 1) {
            Integer num5 = (Integer) wf.m.n0(1, arrayList);
            if ((num5 != null ? num5.intValue() : 0) >= 18) {
                return th.F(17, 21);
            }
        }
        if (i4 == 21 && (num = (Integer) wf.m.n0(0, arrayList)) != null && num.intValue() == 1) {
            Integer num6 = (Integer) wf.m.n0(1, arrayList);
            if ((num6 != null ? num6.intValue() : 0) >= 20) {
                return th.F(21, 25);
            }
        }
        return th.E(Integer.valueOf(i4));
    }

    public static final long g(long j, tg.c sourceUnit, tg.c targetUnit) {
        kotlin.jvm.internal.m.f(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.m.f(targetUnit, "targetUnit");
        return targetUnit.f33011a.convert(j, sourceUnit.f33011a);
    }

    public static Status g0(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499, null, null, null);
        }
        String[] strArrSplit = str.split(":", 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        return listAsList.size() > 1 ? h0((String) listAsList.get(0), (String) listAsList.get(1)) : h0((String) listAsList.get(0), null);
    }

    public static final long h(long j, tg.c sourceUnit, tg.c targetUnit) {
        kotlin.jvm.internal.m.f(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.m.f(targetUnit, "targetUnit");
        return targetUnit.f33011a.convert(j, sourceUnit.f33011a);
    }

    public static Status h0(String str, String str2) {
        int i4;
        str.getClass();
        switch (str) {
            case "USER_CANCELLED":
                i4 = 18001;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i4 = 17033;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i4 = 17057;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i4 = 17091;
                break;
            case "INVALID_IDP_RESPONSE":
            case "INVALID_LOGIN_CREDENTIALS":
            case "INVALID_PENDING_TOKEN":
                i4 = 17004;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i4 = 17068;
                break;
            case "QUOTA_EXCEEDED":
                i4 = 17052;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i4 = 17061;
                break;
            case "INVALID_RECAPTCHA_VERSION":
                i4 = 17206;
                break;
            case "RECAPTCHA_NOT_ENABLED":
                i4 = 17200;
                break;
            case "EXPIRED_OOB_CODE":
                i4 = 17029;
                break;
            case "UNAUTHORIZED_DOMAIN":
                i4 = 17038;
                break;
            case "INVALID_OOB_CODE":
                i4 = 17030;
                break;
            case "MISSING_EMAIL":
                i4 = 17034;
                break;
            case "INVALID_CODE":
                i4 = 17044;
                break;
            case "INVALID_HOSTING_LINK_DOMAIN":
                i4 = 17214;
                break;
            case "TOKEN_EXPIRED":
                i4 = 17021;
                break;
            case "INVALID_TENANT_ID":
                i4 = 17079;
                break;
            case "ALTERNATE_CLIENT_IDENTIFIER_REQUIRED":
                i4 = 18002;
                break;
            case "INVALID_SESSION_INFO":
                i4 = 17046;
                break;
            case "SECOND_FACTOR_EXISTS":
                i4 = 17087;
                break;
            case "INVALID_EMAIL":
            case "INVALID_IDENTIFIER":
                i4 = 17008;
                break;
            case "ADMIN_ONLY_OPERATION":
                i4 = 17085;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i4 = 17094;
                break;
            case "INVALID_CERT_HASH":
                i4 = 17064;
                break;
            case "NO_SUCH_PROVIDER":
                i4 = 17016;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i4 = 17084;
                break;
            case "MISSING_PASSWORD":
                i4 = 17035;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i4 = 17014;
                break;
            case "TIMEOUT":
            case "<<Network Error>>":
                i4 = 17020;
                break;
            case "INVALID_REQ_TYPE":
                i4 = 17207;
                break;
            case "INVALID_RECAPTCHA_ACTION":
                i4 = 17203;
                break;
            case "OPERATION_NOT_ALLOWED":
            case "PASSWORD_LOGIN_DISABLED":
                i4 = 17006;
                break;
            case "WEB_INTERNAL_ERROR":
                i4 = 17062;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i4 = 17088;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i4 = 17082;
                break;
            case "USER_NOT_FOUND":
            case "EMAIL_NOT_FOUND":
                i4 = 17011;
                break;
            case "CAPTCHA_CHECK_FAILED":
                i4 = 17056;
                break;
            case "WEAK_PASSWORD":
                i4 = 17026;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i4 = 17089;
                break;
            case "INVALID_SENDER":
                i4 = 17032;
                break;
            case "MISSING_PHONE_NUMBER":
                i4 = 17041;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i4 = 17074;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i4 = 17081;
                break;
            case "UNSUPPORTED_PASSTHROUGH_OPERATION":
                i4 = 17095;
                break;
            case "EMAIL_EXISTS":
                i4 = 17007;
                break;
            case "INVALID_ID_TOKEN":
                i4 = 17017;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i4 = 17065;
                break;
            case "MISSING_CLIENT_TYPE":
                i4 = 17204;
                break;
            case "MISSING_RECAPTCHA_VERSION":
                i4 = 17205;
                break;
            case "UNVERIFIED_EMAIL":
                i4 = 17086;
                break;
            case "REJECTED_CREDENTIAL":
                i4 = 17075;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i4 = 17083;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i4 = 17049;
                break;
            case "INVALID_PROVIDER_ID":
                i4 = 17071;
                break;
            case "CREDENTIAL_MISMATCH":
                i4 = 17002;
                break;
            case "WEB_CONTEXT_CANCELED":
                i4 = 17058;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i4 = 17078;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i4 = 17093;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i4 = 17031;
                break;
            case "RESET_PASSWORD_EXCEED_LIMIT":
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
                i4 = 17010;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i4 = 17000;
                break;
            case "INVALID_PASSWORD":
                i4 = 17009;
                break;
            case "INVALID_RECAPTCHA_TOKEN":
                i4 = 17202;
                break;
            case "SESSION_EXPIRED":
                i4 = 17051;
                break;
            case "MISSING_CODE":
                i4 = 17043;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i4 = 17025;
                break;
            case "MISSING_RECAPTCHA_TOKEN":
                i4 = 17201;
                break;
            case "USER_DISABLED":
                i4 = 17005;
                break;
            case "INVALID_PHONE_NUMBER":
                i4 = 17042;
                break;
            case "INVALID_APP_CREDENTIAL":
                i4 = 17028;
                break;
            case "MISSING_CONTINUE_URI":
                i4 = 17040;
                break;
            case "MISSING_SESSION_INFO":
                i4 = 17045;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i4 = 17090;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i4 = 17073;
                break;
            default:
                i4 = 17499;
                break;
        }
        if (i4 == 17499) {
            return str2 != null ? new Status(i4, l.c.i(str, ":", str2), null, null) : new Status(i4, str, null, null);
        }
        return new Status(i4, str2, null, null);
    }

    public static void i0(Object[] objArr, int i4) {
        for (int i10 = 0; i10 < i4; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(l.c.e(i10, "at index "));
            }
        }
    }

    public static final int j(int i4, Object obj, y.k kVar) {
        int iA;
        return (obj == null || kVar.c() == 0 || (i4 < kVar.c() && obj.equals(kVar.d(i4))) || (iA = kVar.f36294d.a(obj)) == -1) ? i4 : iA;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090 A[EDGE_INSN: B:45:0x0090->B:41:0x0090 BREAK  A[LOOP:0: B:11:0x0018->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0071 A[SYNTHETIC] */
    public static final List k(androidx.room.g0 g0Var, int i4, int i10) {
        TreeMap treeMap;
        vf.g gVar;
        Iterator it;
        boolean z2;
        int iIntValue;
        TreeMap treeMap2;
        kotlin.jvm.internal.m.f(g0Var, "<this>");
        LinkedHashMap linkedHashMap = g0Var.f1618a;
        if (i4 == i10) {
            return wf.t.f35060a;
        }
        boolean z8 = i10 > i4;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z8) {
                if (i4 <= i10) {
                    return arrayList;
                }
                if (z8) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i4));
                    if (treeMap2 == null) {
                        gVar = null;
                    } else {
                        gVar = new vf.g(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i4));
                    if (treeMap == null) {
                        gVar = null;
                    } else {
                        gVar = new vf.g(treeMap, treeMap.keySet());
                    }
                }
                if (gVar == null) {
                    Map map = (Map) gVar.f34445a;
                    it = ((Iterable) gVar.f34446b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z2 = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z8) {
                            if (i4 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i10 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i4 >= i10) {
                    return arrayList;
                }
                if (z8) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i4));
                    if (treeMap2 == null) {
                        gVar = null;
                    } else {
                        gVar = new vf.g(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i4));
                    if (treeMap == null) {
                        gVar = null;
                    } else {
                        gVar = new vf.g(treeMap, treeMap.keySet());
                    }
                }
                if (gVar == null) {
                    Map map2 = (Map) gVar.f34445a;
                    it = ((Iterable) gVar.f34446b).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z8) {
                            if (i10 <= iIntValue && iIntValue < i4) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                kotlin.jvm.internal.m.c(obj);
                                arrayList.add(obj);
                                z2 = true;
                                i4 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i4 + 1 <= iIntValue && iIntValue <= i10) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            kotlin.jvm.internal.m.c(obj2);
                            arrayList.add(obj2);
                            z2 = true;
                            i4 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z2);
        return null;
    }

    public static final h1.f l() {
        h1.f fVar = f3996a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Computer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(20.0f, 18.0f);
        gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.99f, -0.9f, 1.99f, -2.0f);
        gVarG.h(22.0f, 6.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVarG.f(4.0f);
        gVarG.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVarG.o(10.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVarG.f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVarG.o(2.0f);
        gVarG.g(24.0f);
        gVarG.o(-2.0f);
        gVarG.g(-4.0f);
        gVarG.c();
        gVarG.j(4.0f, 6.0f);
        gVarG.g(16.0f);
        gVarG.o(10.0f);
        gVarG.f(4.0f);
        gVarG.n(6.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3996a = fVarB;
        return fVarB;
    }

    public static final h1.f m() {
        h1.f fVar = f3997b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
        gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
        gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
        gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
        gVarG.c();
        gVarG.j(13.0f, 17.0f);
        gVarG.g(-2.0f);
        gVarG.o(-6.0f);
        gVarG.g(2.0f);
        gVarG.o(6.0f);
        gVarG.c();
        gVarG.j(13.0f, 9.0f);
        gVarG.g(-2.0f);
        gVarG.h(11.0f, 7.0f);
        gVarG.g(2.0f);
        gVarG.o(2.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3997b = fVarB;
        return fVarB;
    }

    public static final a2.g n(g2.u uVar) {
        a2.g gVar = uVar.f21872a;
        long j = uVar.f21873b;
        gVar.getClass();
        return gVar.subSequence(a2.a0.e(j), a2.a0.d(j));
    }

    public static final a2.g o(g2.u uVar, int i4) {
        a2.g gVar = uVar.f21872a;
        long j = uVar.f21873b;
        return gVar.subSequence(a2.a0.d(j), Math.min(a2.a0.d(j) + i4, uVar.f21872a.f79a.length()));
    }

    public static final a2.g p(g2.u uVar, int i4) {
        a2.g gVar = uVar.f21872a;
        long j = uVar.f21873b;
        return gVar.subSequence(Math.max(0, a2.a0.e(j) - i4), a2.a0.e(j));
    }

    public static final h1.f q() {
        h1.f fVar = f3999d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(3.0f, 17.0f);
        gVar.o(2.0f);
        gVar.g(6.0f);
        gVar.o(-2.0f);
        gVar.h(3.0f, 17.0f);
        gVar.c();
        gVar.j(3.0f, 5.0f);
        gVar.o(2.0f);
        gVar.g(10.0f);
        gVar.h(13.0f, 5.0f);
        gVar.h(3.0f, 5.0f);
        gVar.c();
        gVar.j(13.0f, 21.0f);
        gVar.o(-2.0f);
        gVar.g(8.0f);
        gVar.o(-2.0f);
        gVar.g(-8.0f);
        gVar.o(-2.0f);
        gVar.g(-2.0f);
        gVar.o(6.0f);
        gVar.g(2.0f);
        gVar.c();
        gVar.j(7.0f, 9.0f);
        gVar.o(2.0f);
        gVar.h(3.0f, 11.0f);
        gVar.o(2.0f);
        gVar.g(4.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.h(9.0f, 9.0f);
        gVar.h(7.0f, 9.0f);
        gVar.c();
        gVar.j(21.0f, 13.0f);
        gVar.o(-2.0f);
        gVar.h(11.0f, 11.0f);
        gVar.o(2.0f);
        gVar.g(10.0f);
        gVar.c();
        gVar.j(15.0f, 9.0f);
        gVar.g(2.0f);
        gVar.h(17.0f, 7.0f);
        gVar.g(4.0f);
        gVar.h(21.0f, 5.0f);
        gVar.g(-4.0f);
        gVar.h(17.0f, 3.0f);
        gVar.g(-2.0f);
        gVar.o(6.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3999d = fVarB;
        return fVarB;
    }

    public static final boolean r(androidx.room.a aVar, int i4, int i10) {
        kotlin.jvm.internal.m.f(aVar, "<this>");
        if (i4 > i10 && aVar.f1547l) {
            return false;
        }
        Set set = aVar.f1548m;
        return aVar.f1546k && (set == null || !set.contains(Integer.valueOf(i4)));
    }

    public static String s(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i4 = 0;
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e10) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb2 = new StringBuilder(s.f0.h(name.length() + 1, hexString));
                    sb2.append(name);
                    sb2.append('@');
                    sb2.append(hexString);
                    String string2 = sb2.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf2 = String.valueOf(string2);
                    logger.log(level, strValueOf2.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf2) : new String("Exception during lenientFormat for "), (Throwable) e10);
                    String name2 = e10.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + s.f0.h(9, string2));
                    sb3.append("<");
                    sb3.append(string2);
                    sb3.append(" threw ");
                    sb3.append(name2);
                    sb3.append(">");
                    string = sb3.toString();
                }
            }
            objArr[i10] = string;
        }
        StringBuilder sb4 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i11 = 0;
        while (i4 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i11)) != -1) {
            sb4.append((CharSequence) strValueOf, i11, iIndexOf);
            sb4.append(objArr[i4]);
            i11 = iIndexOf + 2;
            i4++;
        }
        sb4.append((CharSequence) strValueOf, i11, strValueOf.length());
        if (i4 < objArr.length) {
            sb4.append(" [");
            sb4.append(objArr[i4]);
            for (int i12 = i4 + 1; i12 < objArr.length; i12++) {
                sb4.append(", ");
                sb4.append(objArr[i12]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    public static Integer t(File root, pi profile) {
        Integer numA0;
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        File file = new File(root, ".mchost-java");
        if (!file.isFile() || file.length() > 16 || (numA0 = sg.r.a0(sg.k.V0(hg.l.A(file)).toString())) == null) {
            return null;
        }
        if (f(profile.f4621a, profile.f4631l, profile.f4622b, profile.f4623c).contains(Integer.valueOf(numA0.intValue()))) {
            return numA0;
        }
        return null;
    }

    public Object A(ni.b bVar) {
        return z(bVar);
    }

    public Object B(ni.b bVar) {
        return z(bVar);
    }

    public Object C() {
        return i();
    }

    public Object D(ni.b bVar) {
        return z(bVar);
    }

    public Object E(ni.b bVar) {
        return z(bVar);
    }

    public Object F(ni.b bVar) {
        return z(bVar);
    }

    public Object G(ni.b bVar) {
        return z(bVar);
    }

    public Object H(ni.b bVar) {
        return z(bVar);
    }

    public Object I(ni.b bVar) {
        return z(bVar);
    }

    public Object J(ni.b bVar) {
        return z(bVar);
    }

    public Object K(ni.b bVar) {
        return z(bVar);
    }

    public Object L(ni.b bVar) {
        return z(bVar);
    }

    public Object M(ni.b bVar) {
        return z(bVar);
    }

    public Object N(ni.b bVar) {
        return z(bVar);
    }

    public Object O(ni.b bVar) {
        return z(bVar);
    }

    public Object P(ni.b bVar) {
        return z(bVar);
    }

    public Object Q(ni.g gVar) {
        return z(gVar);
    }

    public Object R(ni.g gVar) {
        return z(gVar);
    }

    public Object S(ni.g gVar) {
        return z(gVar);
    }

    public Object T(ni.g gVar) {
        return z(gVar);
    }

    public Object U(ni.g gVar) {
        return z(gVar);
    }

    public Object V(ni.g gVar) {
        return z(gVar);
    }

    public Object W(ni.g gVar) {
        return z(gVar);
    }

    public Object X(ni.g gVar) {
        return z(gVar);
    }

    public Object Y(ni.g gVar) {
        return z(gVar);
    }

    public Object Z(ni.g gVar) {
        return z(gVar);
    }

    public Object a0(ni.g gVar) {
        return z(gVar);
    }

    public abstract Object b(Object obj, Object obj2);

    public Object b0(ni.g gVar) {
        return z(gVar);
    }

    public Object c0(ni.g gVar) {
        return z(gVar);
    }

    public Object d0(ni.g gVar) {
        return z(gVar);
    }

    public Object e0(ni.g gVar) {
        return z(gVar);
    }

    public Object f0(ni.g gVar) {
        return z(gVar);
    }

    public abstract Object i();

    public Object u(ni.b bVar) {
        return z(bVar);
    }

    public Object v(ni.b bVar) {
        return z(bVar);
    }

    public Object w(ni.b bVar) {
        return z(bVar);
    }

    public Object x(ni.b bVar) {
        return z(bVar);
    }

    public Object y(ni.b bVar) {
        return z(bVar);
    }

    public Object z(rh.q qVar) {
        Object objI = i();
        rh.m mVar = (rh.m) qVar;
        ArrayList arrayList = mVar.f31666c;
        int i4 = 0;
        int size = arrayList != null ? arrayList.size() : 0;
        while (i4 < size) {
            ArrayList arrayList2 = mVar.f31666c;
            objI = b(objI, ((arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) ? null : (vh.b) mVar.f31666c.get(i4)).a(this));
            i4++;
        }
        return objI;
    }
}
