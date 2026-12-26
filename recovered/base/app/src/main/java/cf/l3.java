package cf;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AtomicFile;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.file.Files;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f4204e;

    public static final h1.f A() {
        h1.f fVar = f4201b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
        gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
        gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
        gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
        gVarG.c();
        gVarG.j(10.0f, 17.0f);
        gVarG.i(-5.0f, -5.0f);
        gVarG.i(1.41f, -1.41f);
        gVarG.h(10.0f, 14.17f);
        gVarG.i(7.59f, -7.59f);
        gVarG.h(19.0f, 8.0f);
        gVarG.i(-9.0f, 9.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4201b = fVarB;
        return fVarB;
    }

    public static final h1.f B() {
        h1.f fVar = f4202c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Gavel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        long j = d1.u.f19344b;
        d1.o0 o0Var = new d1.o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(5.25f, 8.069f));
        arrayList.add(new h1.v(2.83f, -2.827f));
        arrayList.add(new h1.v(14.134f, 14.15f));
        arrayList.add(new h1.v(-2.83f, 2.827f));
        h1.k kVar = h1.k.f23016c;
        arrayList.add(kVar);
        h1.e.a(eVar, arrayList, o0Var);
        d1.o0 o0Var2 = new d1.o0(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new h1.o(9.486f, 3.827f));
        arrayList2.add(new h1.v(2.828f, -2.829f));
        arrayList2.add(new h1.v(5.658f, 5.656f));
        arrayList2.add(new h1.v(-2.828f, 2.829f));
        arrayList2.add(kVar);
        h1.e.a(eVar, arrayList2, o0Var2);
        d1.o0 o0Var3 = new d1.o0(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new h1.o(0.999f, 12.315f));
        arrayList3.add(new h1.v(2.828f, -2.828f));
        arrayList3.add(new h1.v(5.657f, 5.657f));
        arrayList3.add(new h1.v(-2.828f, 2.828f));
        arrayList3.add(kVar);
        h1.e.a(eVar, arrayList3, o0Var3);
        d1.o0 o0Var4 = new d1.o0(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new h1.o(1.0f, 21.0f));
        arrayList4.add(new h1.u(12.0f));
        arrayList4.add(new h1.a0(2.0f));
        arrayList4.add(new h1.u(-12.0f));
        arrayList4.add(kVar);
        h1.e.a(eVar, arrayList4, o0Var4);
        h1.f fVarB = eVar.b();
        f4202c = fVarB;
        return fVarB;
    }

    public static final h1.f C() {
        h1.f fVar = f4203d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(19.0f, 19.0f);
        gVar.f(5.0f);
        gVar.n(5.0f);
        gVar.g(7.0f);
        gVar.n(3.0f);
        gVar.f(5.0f);
        gVar.e(-1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(14.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        gVar.g(14.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.o(-7.0f);
        gVar.g(-2.0f);
        gVar.o(7.0f);
        gVar.c();
        gVar.j(14.0f, 3.0f);
        gVar.o(2.0f);
        gVar.g(3.59f);
        gVar.i(-9.83f, 9.83f);
        gVar.i(1.41f, 1.41f);
        gVar.h(19.0f, 6.41f);
        gVar.n(10.0f);
        gVar.g(2.0f);
        gVar.n(3.0f);
        gVar.g(-7.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4203d = fVarB;
        return fVarB;
    }

    public static final h1.f D() {
        h1.f fVar = f4204e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Speed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.38f, 8.57f);
        gVar.i(-1.23f, 1.85f);
        gVar.a(8.0f, 8.0f, -0.22f, 7.58f, true);
        gVar.h(5.07f, 18.0f);
        h1.j jVar = new h1.j(8.0f, 8.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, true, 15.58f, 6.85f);
        ArrayList arrayList = gVar.f22978a;
        arrayList.add(jVar);
        gVar.i(1.85f, -1.23f);
        arrayList.add(new h1.j(10.0f, 10.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, 3.35f, 19.0f));
        gVar.a(2.0f, 2.0f, 1.72f, 1.0f, false);
        gVar.g(13.85f);
        gVar.a(2.0f, 2.0f, 1.74f, -1.0f, false);
        gVar.a(10.0f, 10.0f, -0.27f, -10.44f, false);
        gVar.c();
        gVar.j(10.59f, 15.41f);
        gVar.a(2.0f, 2.0f, 2.83f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
        gVar.i(5.66f, -8.49f);
        gVar.i(-8.49f, 5.66f);
        gVar.a(2.0f, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.83f, false);
        gVar.c();
        h1.e.a(eVar, arrayList, o0Var);
        h1.f fVarB = eVar.b();
        f4204e = fVarB;
        return fVarB;
    }

    public static final boolean E(b1.o oVar) {
        androidx.compose.ui.node.a aVar;
        s1.w0 w0Var;
        androidx.compose.ui.node.a aVar2;
        s1.w0 w0Var2 = oVar.D;
        return (w0Var2 == null || (aVar = w0Var2.E) == null || !aVar.D() || (w0Var = oVar.D) == null || (aVar2 = w0Var.E) == null || !aVar2.C()) ? false : true;
    }

    public static boolean F(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    public static final boolean G(String str) {
        if (!x8.b.g("(?i)^\\d{2}w\\d{2}[a-z]$", "compile(...)", str, "input", str)) {
            List listG0 = sg.k.G0(sg.k.P0(str, '-'), new char[]{'.'}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                Integer numA0 = sg.r.a0((String) it.next());
                if (numA0 != null) {
                    arrayList.add(numA0);
                }
            }
            if (arrayList.size() >= 2) {
                int iIntValue = ((Number) arrayList.get(0)).intValue();
                int iIntValue2 = ((Number) arrayList.get(1)).intValue();
                if (1 > iIntValue || iIntValue >= 100 || iIntValue2 < 0 || iIntValue2 >= 100) {
                }
            }
            return false;
        }
        return true;
    }

    public static final e.h H(h.a aVar, kg.c cVar, l0.o oVar, int i4) throws Throwable {
        Object j1Var;
        Object obj;
        oVar.W(-1408504823);
        l0.p.R(aVar, oVar);
        Object objR = l0.p.R(cVar, oVar);
        Context context = null;
        Object obj2 = (String) we.c.k(new Object[0], null, e.c.f20347b, oVar, 6);
        l0.e0 e0Var = e.f.f20356a;
        oVar.W(1418020823);
        g.j jVar = (g.j) oVar.l(e.f.f20356a);
        if (jVar == null) {
            for (Context baseContext = (Context) oVar.l(t1.n0.f32617b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if (baseContext instanceof g.j) {
                    context = baseContext;
                    break;
                }
            }
            jVar = (g.j) context;
        }
        oVar.s(false);
        if (jVar == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        Object activityResultRegistry = jVar.getActivityResultRegistry();
        oVar.W(-1672765924);
        Object objM = oVar.M();
        Object obj3 = l0.k.f26310a;
        if (objM == obj3) {
            objM = new e.a();
            oVar.i0(objM);
        }
        e.a aVar2 = (e.a) objM;
        Object objH = com.google.android.recaptcha.internal.a.h(-1672765850, oVar, false);
        if (objH == obj3) {
            objH = new e.h(aVar2);
            oVar.i0(objH);
        }
        e.h hVar = (e.h) objH;
        oVar.s(false);
        oVar.W(-1672765582);
        boolean zG = oVar.g(aVar2) | oVar.g(activityResultRegistry) | oVar.g(obj2) | oVar.g(aVar) | oVar.g(objR);
        Object objM2 = oVar.M();
        if (zG || objM2 == obj3) {
            obj = aVar;
            j1Var = new d0.j1(aVar2, activityResultRegistry, obj2, obj, objR, 1);
            oVar.i0(j1Var);
        } else {
            j1Var = objM2;
            obj = aVar;
        }
        kg.c cVar2 = (kg.c) j1Var;
        oVar.s(false);
        oVar.W(-1239538271);
        oVar.W(1618982084);
        boolean zG2 = oVar.g(activityResultRegistry) | oVar.g(obj2) | oVar.g(obj);
        Object objM3 = oVar.M();
        if (zG2 || objM3 == obj3) {
            oVar.i0(new l0.b0(cVar2));
        }
        com.google.android.recaptcha.internal.a.t(oVar, false, false, false);
        return hVar;
    }

    public static pg.e I(pg.g gVar, int i4) {
        kotlin.jvm.internal.m.f(gVar, "<this>");
        boolean z2 = i4 > 0;
        Integer numValueOf = Integer.valueOf(i4);
        if (!z2) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i10 = gVar.f29947a;
        int i11 = gVar.f29948b;
        if (gVar.f29949c <= 0) {
            i4 = -i4;
        }
        return new pg.e(i10, i11, i4);
    }

    public static byte[] J(com.google.android.gms.internal.ads.qb qbVar) {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i4 = 0;
        while (i4 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i4);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i10 = 0;
            while (i10 < iMin2) {
                int i11 = qbVar.read(bArr, i10, iMin2 - i10);
                if (i11 == -1) {
                    return r(arrayDeque, i4);
                }
                i10 += i11;
                i4 += i11;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (qbVar.read() == -1) {
            return r(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final j3.e K(CharSequence charSequence, String str) {
        switch (str.hashCode()) {
            case -781118336:
                if (str.equals("android.credentials.GetCredentialException.TYPE_UNKNOWN")) {
                    return new j3.c(charSequence, 3);
                }
                break;
            case -408155724:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION")) {
                    return new j3.c(charSequence, 4);
                }
                break;
            case -45448328:
                if (str.equals("android.credentials.GetCredentialException.TYPE_INTERRUPTED")) {
                    return new j3.c(charSequence, 1);
                }
                break;
            case 580557411:
                if (str.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    return new j3.c(charSequence, 0);
                }
                break;
            case 627896683:
                if (str.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    return new j3.f(charSequence);
                }
                break;
            case 1594095913:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION")) {
                    return new j3.c(charSequence, 2);
                }
                break;
        }
        if (!sg.r.Y(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
            return new j3.d(charSequence, str);
        }
        int i4 = l3.b.f26534d;
        String string = charSequence != null ? charSequence.toString() : null;
        try {
            if (!sg.r.Y(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
                throw new m3.a();
            }
            int i10 = l3.b.f26534d;
            return d9.a.g(str, string);
        } catch (m3.a unused) {
            return new j3.d(string, str);
        }
    }

    public static pg.g L(int i4, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new pg.g(i4, i10 - 1, 1);
        }
        pg.g gVar = pg.g.f29954d;
        return pg.g.f29954d;
    }

    public static String M(int i4) {
        Object objI;
        Object obj;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            kotlin.jvm.internal.m.e(networkInterfaces, "getNetworkInterfaces(...)");
            ArrayList list = Collections.list(networkInterfaces);
            kotlin.jvm.internal.m.e(list, "list(...)");
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = list.get(i11);
                i11++;
                NetworkInterface networkInterface = (NetworkInterface) obj2;
                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    arrayList.add(obj2);
                }
            }
            List listH0 = wf.m.H0(arrayList, new a2.f(11));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listH0.iterator();
            while (it.hasNext()) {
                Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
                kotlin.jvm.internal.m.e(inetAddresses, "getInetAddresses(...)");
                ArrayList list2 = Collections.list(inetAddresses);
                kotlin.jvm.internal.m.e(list2, "list(...)");
                wf.r.Y(list2, arrayList2);
            }
            int size2 = arrayList2.size();
            while (true) {
                if (i10 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList2.get(i10);
                i10++;
                InetAddress inetAddress = (InetAddress) obj;
                if ((inetAddress instanceof Inet4Address) && ((Inet4Address) inetAddress).isSiteLocalAddress()) {
                    break;
                }
            }
            InetAddress inetAddress2 = (InetAddress) obj;
            objI = inetAddress2 != null ? inetAddress2.getHostAddress() : null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str = (String) objI;
        if (str == null) {
            return null;
        }
        if (i4 == 25565) {
            return str;
        }
        return str + ':' + i4;
    }

    public static void N(File root, String gamemode, String difficulty) throws Exception {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(gamemode, "gamemode");
        kotlin.jvm.internal.m.f(difficulty, "difficulty");
        if (!wf.l.W(new String[]{"survival", "creative", "adventure", "spectator"}).contains(gamemode)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!wf.l.W(new String[]{"peaceful", "easy", "normal", "hard"}).contains(difficulty)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        File file = new File(root, "server.properties");
        if (!kotlin.jvm.internal.m.a(file.getCanonicalFile(), new File(root.getCanonicalFile(), "server.properties")) || file.length() > 1048576) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AtomicFile atomicFile = new AtomicFile(file);
        Properties properties = new Properties();
        if (file.exists() || new File(root, "server.properties.bak").exists()) {
            FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
            try {
                properties.load(fileInputStreamOpenRead);
                v6.a.e(fileInputStreamOpenRead, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStreamOpenRead, th2);
                    throw th3;
                }
            }
        }
        properties.setProperty("gamemode", gamemode);
        properties.setProperty("difficulty", difficulty);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            properties.store(fileOutputStreamStartWrite, "McHost world settings");
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e10) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e10;
        }
    }

    public static final String a(String input, lj ljVar) {
        Object objInvoke;
        String str;
        String str2;
        String str3;
        Pattern patternCompile = Pattern.compile("(?i)\\b\\d{2}w\\d{2}[a-z]\\b");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        Matcher matcher = patternCompile.matcher(input);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, input);
        if (gVarB != null) {
            String strC = gVarB.c();
            if (ljVar == lj.SNAPSHOT || sg.k.e0(input, "snapshot", true)) {
                return strC;
            }
        }
        Object obj = null;
        if (ljVar == lj.MOHIST) {
            Iterator it = th.F(new sg.i("(?im)^Implementation-Version\\s*[:=]\\s*((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))-\\d+\\s*$"), new sg.i("(?im)^Git-Branch\\s*[:=]\\s*((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))\\s*$"), new sg.i("(?i)data/(?:forge|mohistplugins)-((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))(?:[-.]|\\.jar)"), new sg.i("(?i)libraries/net/minecraft/server/((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))-")).iterator();
            while (it.hasNext()) {
                sg.g gVarB2 = ((sg.i) it.next()).b(input);
                if (gVarB2 != null && (str3 = (String) wf.m.n0(1, gVarB2.a())) != null) {
                    if (!G(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        return str3;
                    }
                }
            }
        }
        if (ljVar == lj.FABRIC) {
            Iterator it2 = th.F(new sg.i("(?i)libraries/net/fabricmc/intermediary/((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))/"), new sg.i("(?i)minecraft[_-]server[.-]((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))\\.jar"), new sg.i("(?i)server-((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))\\.jar")).iterator();
            while (it2.hasNext()) {
                sg.g gVarB3 = ((sg.i) it2.next()).b(input);
                if (gVarB3 != null && (str2 = (String) wf.m.n0(1, gVarB3.a())) != null) {
                    if (!G(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        return str2;
                    }
                }
            }
        }
        if (ljVar == lj.MINESTOM) {
            Pattern patternCompile2 = Pattern.compile("(?im)^Implementation-Version\\s*[:=]\\s*((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))\\s*$");
            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
            Matcher matcher2 = patternCompile2.matcher(input);
            kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
            sg.g gVarB4 = a5.b(matcher2, 0, input);
            if (gVarB4 != null && (str = (String) wf.m.n0(1, gVarB4.a())) != null) {
                if (!G(str)) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
        }
        Iterator it3 = th.F(new sg.i("(?i)[\"'](?:id|name|minecraftVersion|mcVersion)[\"']\\s*:\\s*[\"']((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))[\"']"), new sg.i("(?i)(?:minecraft|mc)[^=0-9\\r\\n]{0,32}[:=]\\s*[\"']?((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))"), new sg.i("(?i)(?:paper|paperclip|purpur|forge|fabric|neoforge|mohist|arclight|velocity|minestom)[^0-9\\r\\n]{0,32}((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))")).iterator();
        while (it3.hasNext()) {
            rg.r rVarG = rg.l.G(sg.i.c((sg.i) it3.next(), input), new r(25));
            Iterator it4 = rVarG.f31631a.iterator();
            do {
                if (!it4.hasNext()) {
                    objInvoke = null;
                    break;
                }
                objInvoke = rVarG.f31632b.invoke(it4.next());
            } while (!G((String) objInvoke));
            String str4 = (String) objInvoke;
            if (str4 != null) {
                return str4;
            }
        }
        rg.r rVarG2 = rg.l.G(sg.i.c(new sg.i("\\b((?:\\d{2}w\\d{2}[a-z]|\\d+(?:\\.\\d+){1,3}(?:-(?:pre|rc)-?\\d+)?))\\b"), rg.l.F(rg.l.C(sg.k.w0(input), new r(26)), "\n")), new r(27));
        Iterator it5 = rVarG2.f31631a.iterator();
        while (it5.hasNext()) {
            Object objInvoke2 = rVarG2.f31632b.invoke(it5.next());
            String str5 = (String) objInvoke2;
            if (G(str5) && !str5.equals("1.0")) {
                obj = objInvoke2;
                break;
            }
        }
        return (String) obj;
    }

    public static final String b(File file) {
        String name = file.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        String strS0 = sg.k.S0(name, ".");
        Pattern patternCompile = Pattern.compile("-[0-9a-fA-F]{12}$");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strS0).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        String input = sg.k.V0(sg.r.U(sg.r.U(strReplaceAll, '-', ' '), '_', ' ')).toString();
        Pattern patternCompile2 = Pattern.compile("\\s*\\(\\d+\\)$");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll2 = patternCompile2.matcher(input).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("[-_\\s]+[0-9a-fA-F]{12,}$");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
        Pattern patternCompile4 = Pattern.compile("[-_\\s]+\\d{7,}$");
        kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll4, "replaceAll(...)");
        String strW0 = sg.k.W0(strReplaceAll4, ' ', '.', '-', '_');
        return sg.k.s0(strW0) ? "Server pack" : strW0;
    }

    public static final String c(String str) {
        String strM0 = sg.k.M0('/', str, str);
        String strM1 = sg.k.M0('\\', strM0, strM0);
        String input = sg.k.V0(sg.k.R0('.', strM1, strM1)).toString();
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9._-]+");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("-");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        String strT0 = sg.k.T0(72, sg.k.W0(strReplaceAll, '.', '-', '_'));
        return sg.k.s0(strT0) ? "server-pack" : strT0;
    }

    public static final String d(String str) {
        String strM0 = sg.k.M0('.', str, "jar");
        Locale locale = Locale.US;
        String strC = x8.b.c(locale, "US", strM0, locale, "toLowerCase(...)");
        return (strC.equals("zip") || strC.equals("mrpack")) ? strC : "jar";
    }

    public static final String e(String str, String str2, String str3) {
        String strConcat = null;
        if (str2 != null) {
            if (sg.k.s0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                strConcat = " ".concat(str2);
            }
        }
        if (strConcat == null) {
            strConcat = "";
        }
        return str + strConcat + " ServerPackCreator pack is not ready to run offline. McHost cannot download or install server code during launch. Prepare the server folder on a PC until it contains " + str3 + ", then upload the complete runnable folder or ZIP.";
    }

    public static final boolean f(String str) {
        return str.equals("version.json") || str.equals("meta-inf/download-context") || str.equals("meta-inf/versions.list") || str.equals("meta-inf/libraries.list") || str.equals("meta-inf/patches.list") || str.equals("meta-inf/main-class") || sg.r.P(str, "pom.properties", false) || sg.r.P(str, "paperclip.properties", false) || sg.r.P(str, "patch.properties", false) || sg.r.P(str, "version.txt", false);
    }

    public static final xj g(String str) {
        return (str.equalsIgnoreCase("zip") || str.equalsIgnoreCase("mrpack")) ? xj.f5309b : xj.f5308a;
    }

    public static k3 h(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.3.39")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(16521385L, "a5059a249283f686bc49bc4c2606fce7b665102983f396996f47c11245fee21059554db5f9bdf63fa41ec954282a9ee3646ea42997f37bedb0af8b14944704f4"));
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
        File file7 = new File(file2, "McHostDhForgeHeadless.jar");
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
        InputStream resourceAsStream = l3.class.getResourceAsStream("/mchost-compat/dh-forge-headless-221.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(13), 30), "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd")) {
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
                    return new k3(arrayList.size());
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

    public static void i(int i4) {
        if (2 > i4 || i4 >= 37) {
            StringBuilder sbD = x8.b.d("radix ", i4, " was not in valid range ");
            sbD.append(new pg.g(2, 36, 1));
            throw new IllegalArgumentException(sbD.toString());
        }
    }

    public static int j(int i4, int i10) {
        return i4 < i10 ? i10 : i4;
    }

    public static float k(float f10) {
        if (f10 > 16.0f) {
            return 16.0f;
        }
        return f10;
    }

    public static double l(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    public static float m(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    public static int n(int i4, int i10, int i11) {
        if (i10 <= i11) {
            if (i4 < i10) {
                return i10;
            }
            return i4 > i11 ? i11 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i11 + " is less than minimum " + i10 + '.');
    }

    public static long o(long j, long j10, long j11) {
        if (j10 <= j11) {
            if (j < j10) {
                return j10;
            }
            return j > j11 ? j11 : j;
        }
        StringBuilder sb2 = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb2.append(j11);
        sb2.append(" is less than minimum ");
        throw new IllegalArgumentException(s.f0.p(sb2, j10, '.'));
    }

    public static long p(long j, pg.i iVar) {
        long j10 = iVar.f29960b;
        long j11 = iVar.f29959a;
        if (!iVar.isEmpty()) {
            if (j < Long.valueOf(j11).longValue()) {
                return Long.valueOf(j11).longValue();
            }
            return j > Long.valueOf(j10).longValue() ? Long.valueOf(j10).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + iVar + '.');
    }

    public static Comparable q(Comparable comparable, pg.d dVar) {
        float f10 = dVar.f29946b;
        float f11 = dVar.f29945a;
        if (dVar.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + dVar + '.');
        }
        if (!pg.d.b(comparable, Float.valueOf(f11)) || pg.d.b(Float.valueOf(f11), comparable)) {
            return (!pg.d.b(Float.valueOf(f10), comparable) || pg.d.b(comparable, Float.valueOf(f10))) ? comparable : Float.valueOf(f10);
        }
        return Float.valueOf(f11);
    }

    public static byte[] r(ArrayDeque arrayDeque, int i4) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i4) {
            return bArr;
        }
        int length = i4 - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i4 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static bb.b s(String str, String str2) {
        xc.a aVar = new xc.a(str, str2);
        bb.a aVarB = bb.b.b(xc.a.class);
        aVarB.f2229c = 1;
        aVarB.C = new b7.b(aVar, 1);
        return aVarB.b();
    }

    public static Handler t(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a3.e.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e10) {
            e = e10;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e11) {
            e = e11;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e12) {
            e = e12;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e13) {
            Throwable cause = e13.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final boolean u(char c10, char c11, boolean z2) {
        if (c10 == c11) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final b1.o v(b1.o oVar) {
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                x0.n nVar = oVar.f35301a;
                if (!nVar.I) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                n0.f fVar = new n0.f(new x0.n[16]);
                x0.n nVar2 = nVar.f35306f;
                if (nVar2 == null) {
                    s1.f.b(fVar, nVar);
                } else {
                    fVar.b(nVar2);
                }
                while (fVar.k()) {
                    x0.n nVarF = (x0.n) fVar.m(fVar.f28283c - 1);
                    if ((nVarF.f35304d & 1024) == 0) {
                        s1.f.b(fVar, nVarF);
                    } else {
                        while (nVarF != null) {
                            if ((nVarF.f35303c & 1024) != 0) {
                                n0.f fVar2 = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof b1.o) {
                                        b1.o oVarV = v((b1.o) nVarF);
                                        if (oVarV != null) {
                                            return oVarV;
                                        }
                                    } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                        int i4 = 0;
                                        for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                            if ((nVar3.f35303c & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    nVarF = nVar3;
                                                } else {
                                                    if (fVar2 == null) {
                                                        fVar2 = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        fVar2.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    fVar2.b(nVar3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    nVarF = s1.f.f(fVar2);
                                }
                                break;
                            }
                            nVarF = nVarF.f35306f;
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
            }
            return null;
        }
        return oVar;
    }

    public static final c1.d w(b1.o oVar) {
        s1.w0 w0Var = oVar.D;
        return w0Var != null ? q1.v0.f(w0Var).y(w0Var, false) : c1.d.f2941e;
    }

    public static bb.b x(String str, lb.a aVar) {
        bb.a aVarB = bb.b.b(xc.a.class);
        aVarB.f2229c = 1;
        aVarB.a(bb.k.c(Context.class));
        aVarB.C = new bb.r(10, str, aVar);
        return aVarB.b();
    }

    public static final b1.o y(b1.o oVar) {
        int iOrdinal;
        x0.n nVar = oVar.f35301a;
        boolean z2 = nVar.I;
        if (z2) {
            if (!z2) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            n0.f fVar = new n0.f(new x0.n[16]);
            x0.n nVar2 = nVar.f35306f;
            if (nVar2 == null) {
                s1.f.b(fVar, nVar);
            } else {
                fVar.b(nVar2);
            }
            while (fVar.k()) {
                x0.n nVarF = (x0.n) fVar.m(fVar.f28283c - 1);
                if ((nVarF.f35304d & 1024) == 0) {
                    s1.f.b(fVar, nVarF);
                } else {
                    while (nVarF != null) {
                        if ((nVarF.f35303c & 1024) != 0) {
                            n0.f fVar2 = null;
                            while (nVarF != null) {
                                if (nVarF instanceof b1.o) {
                                    b1.o oVar2 = (b1.o) nVarF;
                                    if (oVar2.f35301a.I && ((iOrdinal = oVar2.A0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                        return oVar2;
                                    }
                                } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                    int i4 = 0;
                                    for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                        if ((nVar3.f35303c & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarF = nVar3;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF != null) {
                                                    fVar2.b(nVarF);
                                                    nVarF = null;
                                                }
                                                fVar2.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarF = s1.f.f(fVar2);
                            }
                            break;
                        }
                        nVarF = nVarF.f35306f;
                    }
                }
            }
        }
        return null;
    }

    public static final h1.f z() {
        h1.f fVar = f4200a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 11.0f);
        gVar.f(7.83f);
        gVar.i(5.59f, -5.59f);
        gVar.h(12.0f, 4.0f);
        gVar.i(-8.0f, 8.0f);
        gVar.i(8.0f, 8.0f);
        gVar.i(1.41f, -1.41f);
        gVar.h(7.83f, 13.0f);
        gVar.f(20.0f);
        gVar.o(-2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4200a = fVarB;
        return fVarB;
    }
}
