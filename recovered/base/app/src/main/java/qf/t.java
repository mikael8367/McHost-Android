package qf;

import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import cf.jc;
import cf.th;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.Purchase;
import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import com.mcdroid.MainActivity;
import com.mcdroid.util.ReminderWorker;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import lf.k6;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f31012a = new t0.a(-336887414, new p3.b(1), false);

    public static long A(List list) {
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0 && iIntValue < 63) {
                j |= 1 << iIntValue;
            }
        }
        return j;
    }

    public static final j1 B(Purchase purchase) {
        kotlin.jvm.internal.m.f(purchase, "<this>");
        String purchaseToken = purchase.getPurchaseToken();
        kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
        List<String> products = purchase.getProducts();
        kotlin.jvm.internal.m.e(products, "getProducts(...)");
        boolean z2 = false;
        if (purchase.getPurchaseState() == 1) {
            z2 = true;
        }
        boolean z8 = purchase.getPurchaseState() == 2;
        boolean zIsAcknowledged = purchase.isAcknowledged();
        boolean zIsSuspended = purchase.isSuspended();
        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
        return new j1(purchaseToken, products, z2, z8, zIsAcknowledged, zIsSuspended, accountIdentifiers != null ? accountIdentifiers.getObfuscatedAccountId() : null, purchase.getPurchaseTime());
    }

    public static boolean C(Context ctx, File serverDir) {
        kotlin.jvm.internal.m.f(ctx, "ctx");
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        if (!n(v(ctx))) {
            return false;
        }
        serverDir.mkdirs();
        hg.l.H(new File(serverDir, "eula.txt"), "# Accepted by the user in McHost (Minecraft EULA consent saved in the app).\n# Minecraft EULA: https://aka.ms/MinecraftEULA\neula=true\n");
        return true;
    }

    public static final void a(h5 helper, String str, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(helper, "helper");
        oVar.X(-356463329);
        if ((((oVar.i(helper) ? 4 : 2) | i4) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(5004770);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append('-');
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                sb2.append(sg.k.T0(8, string));
                objM = sb2.toString();
                oVar.i0(objM);
            }
            String str2 = (String) objM;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zI = oVar.i(helper) | oVar.g(str2);
            Object objM2 = oVar.M();
            if (zI || objM2 == o0Var) {
                objM2 = new k6(5, helper, str2);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.d(helper, str2, (kg.c) objM2, oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new lf.q4(helper, i4, 3, str);
        }
    }

    public static String b(String googleUserId) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.m.f(googleUserId, "googleUserId");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = "mchost:".concat(googleUserId).getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.m.c(bArrDigest);
        return wf.l.N(bArrDigest, "", new lf.e4(19), 30);
    }

    public static boolean c(Context ctx, File serverDir) {
        kotlin.jvm.internal.m.f(ctx, "ctx");
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        return n(v(ctx)) && f(new File(serverDir, "eula.txt"));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f A[PHI: r8
      0x007f: PHI (r8v17 java.lang.Long) = (r8v10 java.lang.Long), (r8v13 java.lang.Long), (r8v16 java.lang.Long) binds: [B:20:0x007d, B:23:0x0099, B:26:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    public static x d() {
        File[] fileArrListFiles = new File("/sys/devices/system/cpu").listFiles();
        int i4 = 0;
        List listG0 = null;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                kotlin.jvm.internal.m.c(name);
                Integer numA0 = sg.r.Y(name, "cpu", false) ? sg.r.a0(sg.k.B0(name, "cpu")) : null;
                if (numA0 != null) {
                    arrayList.add(numA0);
                }
            }
            listG0 = wf.m.G0(arrayList);
        }
        if (listG0 == null) {
            listG0 = wf.t.f35060a;
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (true) {
            long jLongValue = 1;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            Long lY = y("/sys/devices/system/cpu/cpu" + iIntValue + "/cpu_capacity");
            if (lY != null) {
                jLongValue = lY.longValue();
            } else {
                lY = y("/sys/devices/system/cpu/cpu" + iIntValue + "/cpufreq/cpuinfo_max_freq");
                if (lY != null) {
                    jLongValue = lY.longValue();
                } else {
                    lY = y("/sys/devices/system/cpu/cpu" + iIntValue + "/cpufreq/scaling_max_freq");
                    if (lY != null) {
                        jLongValue = lY.longValue();
                    }
                }
            }
            arrayList2.add(new u(iIntValue, jLongValue));
        }
        if (arrayList2.isEmpty()) {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            if (iAvailableProcessors < 1) {
                iAvailableProcessors = 1;
            }
            List listN0 = wf.m.N0(cf.l3.L(0, iAvailableProcessors));
            return h(listN0, wf.m.I0(listN0, 1), (Integer) wf.m.u0(listN0), "CPU topology unavailable");
        }
        List listH0 = wf.m.H0(arrayList2, new w(new v(0), 0));
        long j = ((u) wf.m.k0(listH0)).f31029b;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listH0) {
            long j10 = ((u) obj).f31029b;
            long j11 = (long) (j * 0.88d);
            if (j11 < 1) {
                j11 = 1;
            }
            if (j10 >= j11) {
                arrayList3.add(obj);
            }
        }
        int i10 = 4;
        if (arrayList2.size() < 8) {
            i10 = arrayList2.size() >= 6 ? 3 : arrayList2.size() >= 4 ? 2 : 1;
        }
        ArrayList arrayListA0 = wf.m.A0(listH0, arrayList3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayListA0.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayListA0.get(i11);
            i11++;
            if (hashSet.add(Integer.valueOf(((u) obj2).f31028a))) {
                arrayList4.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        if (i10 > size2) {
            i10 = size2;
        }
        List listI0 = wf.m.I0(arrayList4, i10);
        ArrayList arrayList5 = new ArrayList(wf.n.T(listI0, 10));
        Iterator it2 = listI0.iterator();
        while (it2.hasNext()) {
            arrayList5.add(Integer.valueOf(((u) it2.next()).f31028a));
        }
        List listG1 = wf.m.G0(arrayList5);
        ArrayList arrayList6 = new ArrayList(wf.n.T(arrayList2, 10));
        int size3 = arrayList2.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList2.get(i12);
            i12++;
            arrayList6.add(Integer.valueOf(((u) obj3).f31028a));
        }
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayList6.size();
        while (i4 < size4) {
            Object obj4 = arrayList6.get(i4);
            i4++;
            if (!listG1.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                arrayList7.add(obj4);
            }
        }
        boolean zIsEmpty = arrayList7.isEmpty();
        List listI1 = arrayList7;
        if (zIsEmpty) {
            listI1 = wf.m.I0(listG1, 1);
        }
        return h(listG1, listI1, Integer.valueOf(((u) wf.m.k0(listH0)).f31028a), wf.m.s0(arrayList2, null, null, null, new lf.e4(15), 31));
    }

    public static Long e(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tasteGranted");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("endsAtMs", 0L);
        Long lValueOf = Long.valueOf(jOptLong);
        if (jOptLong > 0) {
            return lValueOf;
        }
        return null;
    }

    public static boolean f(File file) {
        Object objI;
        try {
            boolean z2 = false;
            if (file.isFile()) {
                ArrayList arrayListZ = hg.l.z(file);
                if (!arrayListZ.isEmpty()) {
                    int size = arrayListZ.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayListZ.get(i4);
                        i4++;
                        if (sg.r.R(sg.k.V0((String) obj).toString(), "eula=true")) {
                            z2 = true;
                            break;
                        }
                    }
                }
            }
            objI = Boolean.valueOf(z2);
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj2;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static String g(boolean z2) {
        Object next;
        Inet4Address inet4Address;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList arrayList = new ArrayList();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (!networkInterfaceNextElement.isLoopback() && networkInterfaceNextElement.isUp()) {
                        String name = networkInterfaceNextElement.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        String lowerCase = name.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        boolean z8 = sg.k.e0(lowerCase, "wlan", false) || sg.r.Y(lowerCase, "eth", false) || sg.k.e0(lowerCase, "ap", false) || sg.r.Y(lowerCase, "rndis", false);
                        if (!z2 || z8) {
                            Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                            while (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if ((inetAddressNextElement instanceof Inet4Address) && !((Inet4Address) inetAddressNextElement).isLoopbackAddress()) {
                                    arrayList.add(new vf.g(lowerCase, inetAddressNextElement));
                                }
                            }
                        }
                    }
                }
                List listH0 = wf.m.H0(arrayList, new w(new v(1), 1));
                Iterator it = listH0.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((Inet4Address) ((vf.g) next).f34446b).isSiteLocalAddress());
                vf.g gVar = (vf.g) next;
                if (gVar == null) {
                    gVar = (vf.g) wf.m.m0(listH0);
                }
                if (gVar != null && (inet4Address = (Inet4Address) gVar.f34446b) != null) {
                    return inet4Address.getHostAddress();
                }
            }
            return null;
        } catch (Exception e10) {
            Log.w("MCDroidNetwork", "Failed to detect local IPv4 address", e10);
            return null;
        }
    }

    public static x h(List list, List list2, Integer num, String str) {
        List listE = list.isEmpty() ? th.E(0) : list;
        long jA = A(listE);
        List listI0 = list2.isEmpty() ? wf.m.I0(listE, 1) : list2;
        long jA2 = A(listI0);
        Integer num2 = num == null ? (Integer) wf.m.u0(listE) : num;
        Long lValueOf = Long.valueOf(jA);
        if (jA == 0) {
            lValueOf = null;
        }
        long jLongValue = 1;
        long jLongValue2 = lValueOf != null ? lValueOf.longValue() : 1L;
        Long lValueOf2 = Long.valueOf(jA2);
        if (jA2 == 0) {
            lValueOf2 = null;
        }
        if (lValueOf2 != null) {
            jLongValue = lValueOf2.longValue();
        } else {
            Long lValueOf3 = jA != 0 ? Long.valueOf(jA) : null;
            if (lValueOf3 != null) {
                jLongValue = lValueOf3.longValue();
            }
        }
        int size = listE.size();
        int i4 = size < 1 ? 1 : size;
        StringBuilder sb2 = new StringBuilder("performance cores=");
        sb2.append(wf.m.s0(listE, ",", null, null, null, 62));
        sb2.append(", efficiency cores=");
        List list3 = listI0;
        sb2.append(wf.m.s0(list3, ",", null, null, null, 62));
        sb2.append(", strongest=");
        sb2.append(num == null ? "unknown" : num);
        sb2.append(", source=[");
        sb2.append(str);
        sb2.append(']');
        return new x(listE, list3, num2, jLongValue2, jLongValue, i4, sb2.toString());
    }

    public static y i(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        Object systemService = context.getSystemService("activity");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        double d10 = memoryInfo.totalMem / 1.073741824E9d;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (d10 >= 11.0d && iAvailableProcessors >= 8) {
            return y.f31136e;
        }
        if (d10 >= 7.0d && iAvailableProcessors >= 8) {
            return y.f31135d;
        }
        if (d10 < 5.0d || iAvailableProcessors < 6) {
            return d10 >= 3.0d ? y.f31133b : y.f31132a;
        }
        return y.f31134c;
    }

    public static String j() {
        return g(true);
    }

    public static k5 k(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        int iOrdinal = i(context).ordinal();
        if (iOrdinal == 0) {
            return new k5(3, 3, 3);
        }
        if (iOrdinal == 1) {
            return new k5(3, 3, 5);
        }
        if (iOrdinal == 2) {
            return new k5(8, 4, 10);
        }
        if (iOrdinal == 3) {
            return new k5(8, 4, 10);
        }
        if (iOrdinal == 4) {
            return new k5(8, 4, 10);
        }
        throw new bb.m(false);
    }

    public static j5 l(Context context, int i4, boolean z2) {
        double d10;
        double d11;
        int i10;
        int iN;
        int i11;
        kotlin.jvm.internal.m.f(context, "context");
        Object systemService = context.getSystemService("activity");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j = 1048576;
        long j10 = memoryInfo.totalMem / j;
        long j11 = memoryInfo.availMem / j;
        if (i4 > 0) {
            iN = i4;
            d10 = 0.6d;
            d11 = 0.9d;
        } else {
            double d12 = j10;
            d10 = 0.6d;
            d11 = 0.9d;
            double d13 = j11;
            int iMin = Math.min((int) (d12 * 0.6d), (int) (d13 * (z2 ? 0.9d : 0.8d)));
            int iOrdinal = i(context).ordinal();
            if (iOrdinal == 0) {
                i10 = 1024;
            } else if (iOrdinal == 1) {
                i10 = 2048;
            } else if (iOrdinal == 2) {
                i10 = 3072;
            } else {
                if (iOrdinal != 3 && iOrdinal != 4) {
                    throw new bb.m(false);
                }
                i10 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
            }
            int i12 = (int) (d12 * 0.55d);
            if (i10 > i12) {
                i10 = i12;
            }
            int i13 = (int) (d13 * 0.9d);
            if (i10 > i13) {
                i10 = i13;
            }
            if (z2 && iMin < i10) {
                iMin = i10;
            }
            iN = cf.l3.n(iMin, 1024, 8192);
        }
        int iMin2 = Math.min((int) (j10 * d10), (int) (j11 * (z2 ? d11 : 0.8d)));
        if (iMin2 < 384) {
            throw new IllegalStateException("Not enough free memory to start a server. Close other applications first.");
        }
        int iN2 = cf.l3.n(iN, 384, iMin2);
        int iOrdinal2 = i(context).ordinal();
        if (iOrdinal2 == 0 || iOrdinal2 == 1) {
            i11 = 512;
        } else if (iOrdinal2 == 2) {
            i11 = 640;
        } else {
            if (iOrdinal2 != 3 && iOrdinal2 != 4) {
                throw new bb.m(false);
            }
            i11 = 768;
        }
        int i14 = iN2 / 4;
        if (i11 < i14) {
            i11 = i14;
        }
        if (iN2 <= i11) {
            i11 = iN2;
        }
        return new j5(iN2, i11 < 384 ? 384 : i11, j11, j10);
    }

    public static String m(Context context) throws NoSuchAlgorithmException {
        Object objI;
        String strC;
        String string;
        kotlin.jvm.internal.m.f(context, "context");
        try {
            objI = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        if (str == null || (string = sg.k.V0(str).toString()) == null) {
            strC = null;
        } else {
            Locale locale = Locale.ROOT;
            strC = x8.b.c(locale, "ROOT", string, locale, "toLowerCase(...)");
        }
        if (strC == null || strC.length() == 0 || strC.equals("9774d56d682e549c")) {
            return null;
        }
        for (int i4 = 0; i4 < strC.length(); i4++) {
            if (strC.charAt(i4) != '0') {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = "mchost-ref:".concat(strC).getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                return wf.l.N(bArrDigest, "", new lf.e4(16), 30);
            }
        }
        return null;
    }

    public static boolean n(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("accepted", false) && kotlin.jvm.internal.m.a(sharedPreferences.getString("version", null), "2026-10");
    }

    public static final long o(String str, JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("stat.".concat(str));
        if (jOptLong < 0) {
            return 0L;
        }
        return jOptLong;
    }

    public static void p(Context ctx) {
        kotlin.jvm.internal.m.f(ctx, "ctx");
        SharedPreferences sharedPreferencesV = v(ctx);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (n(sharedPreferencesV)) {
            return;
        }
        sharedPreferencesV.edit().putBoolean("accepted", true).putLong("acceptedAt", jCurrentTimeMillis).putString("version", "2026-10").putBoolean("migrated", true).apply();
    }

    public static void q(Context context) {
        File[] fileArrListFiles;
        SharedPreferences sharedPreferencesV = v(context);
        File externalFilesDir = context.getExternalFilesDir(null);
        File file = externalFilesDir != null ? new File(externalFilesDir, "servers") : null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferencesV.getBoolean("migrated", false)) {
            return;
        }
        SharedPreferences.Editor editorPutBoolean = sharedPreferencesV.edit().putBoolean("migrated", true);
        if (!sharedPreferencesV.contains("accepted") && file != null && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory() && f(new File(file2, "eula.txt"))) {
                    editorPutBoolean.putBoolean("accepted", true).putLong("acceptedAt", jCurrentTimeMillis).putString("version", "2026-10");
                    break;
                }
            }
        }
        editorPutBoolean.apply();
    }

    public static final long r(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("minecraft:".concat(str));
        }
        return 0L;
    }

    public static void s(MainActivity mainActivity) {
        s5.p pVarD = s5.p.d(mainActivity);
        pVarD.c("reminder_daily");
        r5.x xVar = (r5.x) new r5.x(ReminderWorker.class).f(3L, TimeUnit.DAYS);
        vf.g[] gVarArr = {new vf.g("kind", "comeback"), new vf.g("stage", 0)};
        r.b bVar = new r.b(1);
        for (int i4 = 0; i4 < 2; i4++) {
            vf.g gVar = gVarArr[i4];
            bVar.b(gVar.f34446b, (String) gVar.f34445a);
        }
        pVarD.b("reminder_comeback", 1, (r5.y) ((r5.x) xVar.g(bVar.a())).a());
    }

    public static q4 t(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("code");
        kotlin.jvm.internal.m.e(string, "getString(...)");
        return new q4(string, jSONObject.optInt("invited"), jSONObject.optInt("pending"), jSONObject.optInt("monthRewarded"), jSONObject.optInt("monthlyLimit", 5), jSONObject.optInt("premiumRewards"), jSONObject.optLong("bonusSeconds", 7200L), jSONObject.optLong("playSeconds", 1800L), jSONObject.optInt("premiumDays", 30));
    }

    public static g6 u(String str) {
        Object objI;
        long j;
        Iterator<String> itKeys;
        try {
            objI = new JSONObject(str);
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONObject jSONObject = (JSONObject) objI;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("stats");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("minecraft:custom");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("minecraft:mined");
            if (jSONObjectOptJSONObject2 == null && jSONObjectOptJSONObject3 == null) {
                return null;
            }
            rg.j jVarB = (jSONObjectOptJSONObject2 == null || (itKeys = jSONObjectOptJSONObject2.keys()) == null) ? null : rg.l.B(itKeys);
            if (jVarB == null) {
                jVarB = rg.f.f31604a;
            }
            rg.g gVar = new rg.g(rg.l.C(jVarB, new lf.e4(25)));
            long j10 = 0;
            while (gVar.hasNext()) {
                String str2 = (String) gVar.next();
                kotlin.jvm.internal.m.c(jSONObjectOptJSONObject2);
                long jOptLong = jSONObjectOptJSONObject2.optLong(str2);
                if (jOptLong < 0) {
                    jOptLong = 0;
                }
                j10 += jOptLong;
            }
            long jR = r("deaths", jSONObjectOptJSONObject2);
            long j11 = jR < 0 ? 0L : jR;
            long jR2 = r("mob_kills", jSONObjectOptJSONObject2);
            long j12 = jR2 < 0 ? 0L : jR2;
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                kotlin.jvm.internal.m.e(itKeys2, "keys(...)");
                Iterator it = ((rg.a) rg.l.B(itKeys2)).iterator();
                long j13 = 0;
                while (it.hasNext()) {
                    long jOptLong2 = jSONObjectOptJSONObject3.optLong((String) it.next());
                    if (jOptLong2 < 0) {
                        jOptLong2 = 0;
                    }
                    j13 += jOptLong2;
                }
                j = j13;
            } else {
                j = 0;
            }
            long jR3 = r("play_time", jSONObjectOptJSONObject2);
            Long lValueOf = jR3 > 0 ? Long.valueOf(jR3) : null;
            long jLongValue = lValueOf != null ? lValueOf.longValue() : r("play_one_minute", jSONObjectOptJSONObject2);
            return new g6(j11, j12, j, j10, jLongValue < 0 ? 0L : jLongValue);
        }
        Iterator<String> itKeys3 = jSONObject.keys();
        kotlin.jvm.internal.m.e(itKeys3, "keys(...)");
        for (String str3 : (rg.a) rg.l.B(itKeys3)) {
            kotlin.jvm.internal.m.c(str3);
            int i4 = 0;
            if (sg.r.Y(str3, "stat.", false)) {
                Iterator<String> itKeys4 = jSONObject.keys();
                kotlin.jvm.internal.m.e(itKeys4, "keys(...)");
                List listK = rg.l.K(rg.l.B(itKeys4));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    String str4 = (String) obj;
                    kotlin.jvm.internal.m.c(str4);
                    if (sg.r.Y(str4, "stat.", false) && sg.r.P(str4, "OneCm", false) && !str4.equals("stat.fallOneCm")) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                long j14 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    long jOptLong3 = jSONObject.optLong((String) obj2);
                    if (jOptLong3 < 0) {
                        jOptLong3 = 0;
                    }
                    j14 += jOptLong3;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listK) {
                    String str5 = (String) obj3;
                    kotlin.jvm.internal.m.c(str5);
                    if (sg.r.Y(str5, "stat.mineBlock.", false)) {
                        arrayList2.add(obj3);
                    }
                }
                int size2 = arrayList2.size();
                long j15 = 0;
                while (i4 < size2) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    long jOptLong4 = jSONObject.optLong((String) obj4);
                    if (jOptLong4 < 0) {
                        jOptLong4 = 0;
                    }
                    j15 += jOptLong4;
                }
                return new g6(o("deaths", jSONObject), o("mobKills", jSONObject), j15, j14, o("playOneMinute", jSONObject));
            }
        }
        return null;
    }

    public static SharedPreferences v(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("mchost_eula", 0);
        kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r1.equals("ERROR_WEB_CONTEXT_CANCELED") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r1.equals("ERROR_INVALID_LOGIN_CREDENTIALS") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r1.equals("ERROR_CREDENTIAL_ALREADY_IN_USE") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0070, code lost:
    
        if (r1.equals("ERROR_WEB_CONTEXT_ALREADY_PRESENTED") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
    
        return qf.u5.E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007c, code lost:
    
        if (r1.equals("ERROR_WEB_INTERNAL_ERROR") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        if (r1.equals("ERROR_WRONG_PASSWORD") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a6, code lost:
    
        if (r1.equals("ERROR_OPERATION_NOT_ALLOWED") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ab, code lost:
    
        return qf.u5.F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b2, code lost:
    
        if (r1.equals("ERROR_USER_NOT_FOUND") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bb, code lost:
    
        if (r1.equals("ERROR_INVALID_CREDENTIAL") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c0, code lost:
    
        return qf.u5.f31043a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c7, code lost:
    
        if (r1.equals("ERROR_PROVIDER_ALREADY_LINKED") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00cc, code lost:
    
        return qf.u5.f31048f;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static qf.u5 w(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.t.w(java.lang.String):qf.u5");
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    public static Map x(File file, ArrayList arrayList) {
        Object objI;
        Object obj;
        Object objI2;
        Map map;
        Object objI3;
        vf.g gVar;
        try {
            File file2 = new File(file, "server.properties");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file2), sg.a.f32172a);
                try {
                    Properties properties = new Properties();
                    properties.load(inputStreamReader);
                    objI = properties.getProperty("level-name");
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamReader, th2);
                        throw th3;
                    }
                }
            } else {
                objI = null;
            }
        } catch (Throwable th4) {
            objI = cf.n5.i(th4);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        String string = str != null ? sg.k.V0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() <= 0 || sg.k.e0(string, "..", false) || sg.r.Y(string, "/", false) || sg.k.f0(string, '\\')) {
            string = null;
        }
        ArrayList arrayListH = wf.l.H(new String[]{string, "world"});
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayListH, 10));
        int size = arrayListH.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayListH.get(i4);
            i4++;
            arrayList2.add(new File(new File(file, (String) obj2), "stats"));
        }
        int size2 = arrayList2.size();
        int i10 = 0;
        do {
            if (i10 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i10);
            i10++;
        } while (!((File) obj).isDirectory());
        File file3 = (File) obj;
        wf.u uVar = wf.u.f35061a;
        if (file3 == null) {
            return uVar;
        }
        HashMap map2 = new HashMap();
        int size3 = arrayList.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList.get(i11);
            i11++;
            String name = (String) obj3;
            kotlin.jvm.internal.m.f(name, "name");
            byte[] bytes = "OfflinePlayer:".concat(name).getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            String string2 = UUID.nameUUIDFromBytes(bytes).toString();
            kotlin.jvm.internal.m.e(string2, "toString(...)");
            map2.put(string2, name);
        }
        File file4 = new File(file, "usercache.json");
        try {
            map = uVar;
            if (file4.isFile()) {
                if (file4.length() > 2000000) {
                    map = uVar;
                } else {
                    JSONArray jSONArray = new JSONArray(hg.l.A(file4));
                    pg.g gVarL = cf.l3.L(0, jSONArray.length());
                    ArrayList arrayList3 = new ArrayList();
                    pg.f it = gVarL.iterator();
                    while (it.f29952c) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.nextInt());
                        if (jSONObjectOptJSONObject == null) {
                            gVar = null;
                        } else {
                            String strOptString = jSONObjectOptJSONObject.optString(MediationMetaData.KEY_NAME);
                            String strOptString2 = jSONObjectOptJSONObject.optString("uuid");
                            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                            String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                            kotlin.jvm.internal.m.c(strOptString);
                            if (sg.k.s0(strOptString) || sg.k.s0(lowerCase)) {
                                gVar = null;
                            } else {
                                gVar = new vf.g(lowerCase, strOptString);
                            }
                        }
                        if (gVar != null) {
                            arrayList3.add(gVar);
                        }
                    }
                    objI2 = wf.z.x0(arrayList3);
                    Object obj4 = uVar;
                    if (!(objI2 instanceof vf.h)) {
                        obj4 = objI2;
                    }
                    map = (Map) obj4;
                }
            }
        } catch (Throwable th5) {
            objI2 = cf.n5.i(th5);
        }
        map2.putAll(map);
        HashMap map3 = new HashMap();
        Object[] objArrListFiles = file3.listFiles(new jc(5));
        if (objArrListFiles == null) {
            objArrListFiles = new File[0];
        }
        v vVar = new v(5);
        if (objArrListFiles.length != 0) {
            objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
            kotlin.jvm.internal.m.e(objArrListFiles, "copyOf(...)");
            if (objArrListFiles.length > 1) {
                Arrays.sort(objArrListFiles, vVar);
            }
        }
        for (File file5 : wf.m.I0(wf.l.r(objArrListFiles), CommonGatewayClient.CODE_400)) {
            String name2 = file5.getName();
            kotlin.jvm.internal.m.e(name2, "getName(...)");
            String lowerCase2 = sg.k.C0(name2, ".json").toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
            String str2 = (String) map2.get(lowerCase2);
            if (str2 != null) {
                try {
                    objI3 = u(hg.l.A(file5));
                } catch (Throwable th6) {
                    objI3 = cf.n5.i(th6);
                }
                if (objI3 instanceof vf.h) {
                    objI3 = null;
                }
                g6 g6Var = (g6) objI3;
                if (g6Var != null) {
                    String lowerCase3 = str2.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase3, "toLowerCase(...)");
                    map3.put(lowerCase3, g6Var);
                }
            }
        }
        return map3;
    }

    public static Long y(String str) {
        Object objI;
        try {
            objI = sg.r.c0(sg.k.V0(hg.l.A(new File(str))).toString());
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        return (Long) objI;
    }

    public static void z(Context context, int i4, String str, String str2, PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT < 33 || u2.b.a(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("reminders", context.getString(R.string.reminder_channel), 3));
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            Intent intentAddFlags = launchIntentForPackage != null ? launchIntentForPackage.addFlags(335544320) : null;
            if (pendingIntent == null) {
                pendingIntent = intentAddFlags != null ? PendingIntent.getActivity(context, i4, intentAddFlags, 201326592) : null;
            }
            try {
                t2.t tVar = new t2.t(context);
                t2.n nVar = new t2.n(context, "reminders");
                nVar.f32790s.icon = R.drawable.ic_stat_mchost;
                nVar.f32786o = -8995290;
                nVar.f32777e = t2.n.b(str);
                nVar.f32778f = t2.n.b(str2);
                t2.l lVar = new t2.l();
                lVar.f32772b = t2.n.b(str2);
                nVar.e(lVar);
                nVar.f32779g = pendingIntent;
                nVar.c(16, true);
                tVar.a(null, i4, nVar.a());
            } catch (Throwable th2) {
                cf.n5.i(th2);
            }
        }
    }
}
