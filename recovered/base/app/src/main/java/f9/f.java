package f9;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.p0;
import cf.ab;
import cf.pc;
import cf.w4;
import com.google.android.gms.internal.ads.u41;
import com.google.android.gms.internal.ads.uy0;
import com.google.android.gms.internal.ads.vy0;
import com.google.android.gms.internal.ads.wy0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.play_billing.s1;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import d0.r;
import d1.m;
import d1.u;
import f6.w;
import h1.i0;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import l0.e1;
import l0.i1;
import l0.k;
import l0.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa.t0;
import u.o0;
import x0.l;
import x0.o;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static h1.f C;
    public static UiModeManager D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ClassLoader f21686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Thread f21687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f21688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f21689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static h1.f f21690f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21691a;

    public /* synthetic */ f(int i4) {
        this.f21691a = i4;
    }

    public static final void b(g1.b bVar, String str, o oVar, x0.g gVar, q1.j jVar, float f10, m mVar, l0.o oVar2, int i4, int i10) throws Throwable {
        oVar2.X(1142754848);
        x0.g gVar2 = (i10 & 8) != 0 ? x0.b.f35287d : gVar;
        q1.j jVar2 = (i10 & 16) != 0 ? q1.i.f30187b : jVar;
        float f11 = (i10 & 32) != 0 ? 1.0f : f10;
        m mVar2 = (i10 & 64) != 0 ? null : mVar;
        o oVarA = l.f35300a;
        if (str != null) {
            oVar2.W(-175855396);
            boolean zG = oVar2.g(str);
            Object objM = oVar2.M();
            if (zG || objM == k.f26310a) {
                objM = new w(str, 8);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            oVarA = y1.l.a(oVarA, false, (kg.c) objM);
        }
        x0.g gVar3 = gVar2;
        float f12 = f11;
        q1.j jVar3 = jVar2;
        o oVarD = androidx.compose.ui.draw.a.d(p0.e(oVar.j(oVarA)), bVar, gVar3, jVar3, f12, mVar2, 2);
        oVar2.W(544976794);
        int i11 = oVar2.P;
        o oVarC = x0.a.c(oVar2, oVarD);
        e1 e1VarO = oVar2.o();
        s1.k.f31854y.getClass();
        s1.i iVar = s1.j.f31843b;
        oVar2.W(1405779621);
        oVar2.Z();
        if (oVar2.O) {
            oVar2.n(new r(4, iVar));
        } else {
            oVar2.l0();
        }
        p.V(o0.f33146a, s1.j.f31847f, oVar2);
        p.V(e1VarO, s1.j.f31846e, oVar2);
        p.V(oVarC, s1.j.f31845d, oVar2);
        s1.h hVar = s1.j.f31848g;
        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
            l.c.r(i11, oVar2, i11, hVar);
        }
        oVar2.s(true);
        oVar2.s(false);
        oVar2.s(false);
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u.p0(bVar, str, oVar, gVar3, jVar3, f12, mVar2, i4, i10);
        }
    }

    public static final void c(d1.f fVar, String str, o oVar, l0.o oVar2, int i4, int i10) throws Throwable {
        oVar2.W(-1396260732);
        x0.g gVar = x0.b.f35287d;
        int i11 = (i10 & 128) != 0 ? 1 : 3;
        oVar2.W(1157296644);
        boolean zG = oVar2.g(fVar);
        Object objM = oVar2.M();
        if (zG || objM == k.f26310a) {
            objM = pc.a(fVar, i11);
            oVar2.i0(objM);
        }
        oVar2.s(false);
        b((g1.a) objM, str, oVar, gVar, q1.i.f30187b, 1.0f, null, oVar2, (i4 & 112) | 8 | (i4 & 896) | (i4 & 57344), 0);
        oVar2.s(false);
    }

    public static final boolean f(String current, String str) {
        kotlin.jvm.internal.m.f(current, "current");
        if (current.equals(str)) {
            return true;
        }
        if (current.length() != 0) {
            int i4 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i4 < current.length()) {
                char cCharAt = current.charAt(i4);
                int i12 = i11 + 1;
                if (i11 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i10++;
                    } else if (cCharAt == ')' && (i10 = i10 - 1) == 0 && i11 != current.length() - 1) {
                    }
                    i4++;
                    i11 = i12;
                }
            }
            if (i10 == 0) {
                String strSubstring = current.substring(1, current.length() - 1);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                return kotlin.jvm.internal.m.a(sg.k.V0(strSubstring).toString(), str);
            }
        }
        return false;
    }

    public static String g(androidx.datastore.preferences.protobuf.g gVar) {
        StringBuilder sb2 = new StringBuilder(gVar.size());
        for (int i4 = 0; i4 < gVar.size(); i4++) {
            byte bA = gVar.a(i4);
            if (bA == 34) {
                sb2.append("\\\"");
            } else if (bA == 39) {
                sb2.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bA >>> 6) & 3) + 48));
                            sb2.append((char) (((bA >>> 3) & 7) + 48));
                            sb2.append((char) ((bA & 7) + 48));
                        } else {
                            sb2.append((char) bA);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static String h(Map map) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        kotlin.jvm.internal.m.f(map, "<this>");
        byte[] bytes = new TreeMap(map).toString().getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        return wf.l.N(bArrDigest, "", new ab(11), 30);
    }

    public static final String i(Collection collection) {
        kotlin.jvm.internal.m.f(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return sg.l.H(wf.m.s0(collection, ",\n", "\n", "\n", null, 56)) + "},";
    }

    public static zu j(LinkedHashMap linkedHashMap) throws NoSuchAlgorithmException {
        String strH = h(linkedHashMap);
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            wf.r.Y(((w4) it.next()).f5155a.keySet(), arrayList);
        }
        return new zu(strH, wf.m.S0(arrayList));
    }

    public static final fh.a k(fh.a aVar) {
        kotlin.jvm.internal.m.f(aVar, "<this>");
        return aVar.i().c() ? aVar : new jh.j(aVar);
    }

    public static final h1.f l() {
        h1.f fVar = C;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.WorkspacePremium", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        d1.o0 o0Var = new d1.o0(u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(9.68f, 13.69f);
        gVar.h(12.0f, 11.93f);
        gVar.i(2.31f, 1.76f);
        gVar.i(-0.88f, -2.85f);
        gVar.h(15.75f, 9.0f);
        gVar.g(-2.84f);
        gVar.h(12.0f, 6.19f);
        gVar.h(11.09f, 9.0f);
        gVar.f(8.25f);
        gVar.i(2.31f, 1.84f);
        gVar.h(9.68f, 13.69f);
        gVar.c();
        gVar.j(20.0f, 10.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        gVar.l(-8.0f, 3.58f, -8.0f, 8.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.03f, 0.76f, 3.87f, 2.0f, 5.28f);
        gVar.n(23.0f);
        gVar.i(6.0f, -2.0f);
        gVar.i(6.0f, 2.0f);
        gVar.o(-7.72f);
        gVar.d(19.24f, 13.87f, 20.0f, 12.03f, 20.0f, 10.0f);
        gVar.c();
        gVar.j(12.0f, 4.0f);
        gVar.e(3.31f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.0f, 2.69f, 6.0f, 6.0f);
        gVar.l(-2.69f, 6.0f, -6.0f, 6.0f);
        gVar.l(-6.0f, -2.69f, -6.0f, -6.0f);
        gVar.k(8.69f, 4.0f, 12.0f, 4.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        C = fVarB;
        return fVarB;
    }

    public static final boolean m(c1.e eVar) {
        long j = eVar.f2950e;
        long j10 = eVar.f2953h;
        long j11 = eVar.f2952g;
        long j12 = eVar.f2951f;
        float fB = c1.a.b(j);
        long j13 = eVar.f2950e;
        return fB == c1.a.c(j13) && c1.a.b(j13) == c1.a.b(j12) && c1.a.b(j13) == c1.a.c(j12) && c1.a.b(j13) == c1.a.b(j11) && c1.a.b(j13) == c1.a.c(j11) && c1.a.b(j13) == c1.a.b(j10) && c1.a.b(j13) == c1.a.c(j10);
    }

    public static final String n(Collection collection) {
        return sg.l.H(wf.m.s0(collection, ",", null, null, null, 62)) + sg.l.H(" }");
    }

    public static final String o(Collection collection) {
        return sg.l.H(wf.m.s0(collection, ",", null, null, null, 62)) + sg.l.H("},");
    }

    public static rf.b p(InputStream inputStream) throws IOException {
        Object next;
        Object next2;
        String string;
        Integer numA0;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (sg.k.i0(sb2, "\r\n\r\n")) {
                String string2 = sb2.toString();
                kotlin.jvm.internal.m.e(string2, "toString(...)");
                List listH0 = sg.k.H0(string2, new String[]{"\r\n"});
                List listG0 = sg.k.G0((CharSequence) wf.m.k0(listH0), new char[]{' '}, 6);
                if (listG0.size() < 3 || !wf.l.W(new String[]{"GET", "POST"}).contains(listG0.get(0))) {
                    break;
                    break;
                }
                Iterator it = wf.m.g0(1, listH0).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!sg.r.Y((String) next, "content-length:", true));
                String str = (String) next;
                int iIntValue = (str == null || (string = sg.k.V0(sg.k.K0(':', str, str)).toString()) == null || (numA0 = sg.r.a0(string)) == null) ? 0 : numA0.intValue();
                if (iIntValue < 0 || iIntValue >= 4097) {
                    break;
                    break;
                }
                byte[] bArr = new byte[iIntValue];
                int i4 = 0;
                while (i4 < iIntValue) {
                    int i10 = inputStream.read(bArr, i4, iIntValue - i4);
                    if (i10 < 0) {
                        break;
                    }
                    i4 += i10;
                }
                Iterator it2 = wf.m.g0(1, listH0).iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!sg.r.Y((String) next2, "host:", true));
                String str2 = (String) next2;
                String string3 = str2 != null ? sg.k.V0(sg.k.K0(':', str2, str2)).toString() : null;
                if (string3 == null) {
                    string3 = "";
                }
                return new rf.b((String) listG0.get(0), sg.k.P0((String) listG0.get(1), '?'), new String(bArr, sg.a.f32172a), string3);
            }
            int i11 = inputStream.read();
            if (i11 < 0 || sb2.length() >= 8192) {
                break;
            }
            sb2.append((char) i11);
        }
        return null;
    }

    public static byte[] q(int i4, String str, byte[] bArr) {
        String str2;
        if (i4 == 200) {
            str2 = "OK";
        } else if (i4 != 403) {
            str2 = i4 != 404 ? "Error" : "Not Found";
        } else {
            str2 = "Forbidden";
        }
        StringBuilder sb2 = new StringBuilder("HTTP/1.1 ");
        sb2.append(i4);
        sb2.append(' ');
        sb2.append(str2);
        sb2.append("\r\nContent-Type: ");
        sb2.append(str);
        sb2.append("\r\nContent-Length: ");
        byte[] bytes = l.c.f(bArr.length, "\r\nCache-Control: no-store\r\nX-Content-Type-Options: nosniff\r\nX-Frame-Options: DENY\r\nConnection: close\r\n\r\n", sb2).getBytes(sg.a.f32173b);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        return wf.l.P(bytes, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
      0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader r() {
        SecurityException e10;
        Thread thread;
        ThreadGroup threadGroup;
        if (f21686b == null) {
            Thread thread2 = f21687c;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f21687c.getContextClassLoader();
                    } catch (SecurityException e11) {
                        String message = e11.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 41);
                        sb2.append("Failed to get thread context classloader ");
                        sb2.append(message);
                        Log.w("DynamiteLoaderV2CL", sb2.toString());
                    }
                }
                f21686b = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i4 = 0;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i10];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i4 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i4];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i4++;
                                }
                                if (thread == null) {
                                    try {
                                        e eVar = new e(threadGroup, "GmsDynamite");
                                        try {
                                            eVar.setContextClassLoader(null);
                                            eVar.start();
                                            thread = eVar;
                                        } catch (SecurityException e12) {
                                            e10 = e12;
                                            thread = eVar;
                                            String message2 = e10.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb3.append("Failed to enumerate thread/threadgroup ");
                                            sb3.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb3.toString());
                                        }
                                    } catch (SecurityException e13) {
                                        e10 = e13;
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } catch (SecurityException e14) {
                            e10 = e14;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                f21687c = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f21687c.getContextClassLoader();
                    }
                }
                f21686b = contextClassLoader;
            }
        }
        return f21686b;
    }

    public static String s(s1 s1Var) {
        StringBuilder sb2 = new StringBuilder(s1Var.e());
        for (int i4 = 0; i4 < s1Var.e(); i4++) {
            byte bA = s1Var.a(i4);
            if (bA == 34) {
                sb2.append("\\\"");
            } else if (bA == 39) {
                sb2.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bA >>> 6) & 3) + 48));
                            sb2.append((char) (((bA >>> 3) & 7) + 48));
                            sb2.append((char) ((bA & 7) + 48));
                        } else {
                            sb2.append((char) bA);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static void t(Context context) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15231u7)).booleanValue() && context != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
        try {
            uy0 uy0VarF = uy0.f(context);
            vy0 vy0VarF = vy0.f(context);
            wy0 wy0VarD = wy0.d(context);
            uy0VarF.getClass();
            synchronized (uy0.class) {
                uy0VarF.c(false);
            }
            synchronized (uy0.class) {
                uy0VarF.c(true);
            }
            vy0VarF.g();
            wy0VarD.l();
        } catch (IOException e10) {
            u7.k.C.f33314h.d("clearStorageOnIdlessMode", e10);
        }
    }

    public static Bundle u(Context context, String str) {
        JSONArray jSONArray;
        int i4;
        Object obj;
        SharedPreferences sharedPreferences;
        String str2;
        if (TextUtils.isEmpty(str)) {
            jSONArray = null;
        } else {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e10) {
                int i10 = z.f37050b;
                a8.m.b("JSON parsing error", e10);
                jSONArray = null;
            }
        }
        if (jSONArray == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
            String strOptString = jSONObjectOptJSONObject.optString("bk");
            String strOptString2 = jSONObjectOptJSONObject.optString("sk");
            int iOptInt = jSONObjectOptJSONObject.optInt(HandleInvocationsFromAdViewer.KEY_AD_TYPE, -1);
            if (iOptInt == 0) {
                i4 = 1;
            } else if (iOptInt != 1) {
                i4 = iOptInt != 2 ? 0 : 3;
            } else {
                i4 = 2;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && i4 != 0) {
                List listO = b1.p.d(new u41('/')).o(strOptString2);
                if (listO.size() > 2 || listO.isEmpty()) {
                    obj = null;
                } else {
                    if (listO.size() == 1) {
                        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        str2 = (String) listO.get(0);
                    } else {
                        sharedPreferences = context.getSharedPreferences((String) listO.get(0), 0);
                        str2 = (String) listO.get(1);
                    }
                    obj = sharedPreferences.getAll().get(str2);
                }
                if (obj != null) {
                    int i12 = i4 - 1;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (obj instanceof Boolean) {
                                bundle.putBoolean(strOptString, ((Boolean) obj).booleanValue());
                            }
                        } else if (obj instanceof Integer) {
                            bundle.putInt(strOptString, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(strOptString, ((Long) obj).longValue());
                        } else if (obj instanceof Float) {
                            bundle.putFloat(strOptString, ((Float) obj).floatValue());
                        }
                    } else if (obj instanceof String) {
                        bundle.putString(strOptString, (String) obj);
                    }
                }
            }
        }
        return bundle;
    }

    public abstract int d(int i4, m2.l lVar);

    public String toString() {
        switch (this.f21691a) {
            case 11:
                return ((t0) this).E.toString();
            default:
                return super.toString();
        }
    }
}
