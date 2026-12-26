package cf;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f5042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f5043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f5044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f5045d;

    public v() {
        new ConcurrentHashMap();
    }

    public static final h1.f B() {
        h1.f fVar = f5042a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        long j = d1.u.f19344b;
        d1.o0 o0Var = new d1.o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(4.0f, 9.0f));
        arrayList.add(new h1.u(4.0f));
        arrayList.add(new h1.a0(11.0f));
        arrayList.add(new h1.u(-4.0f));
        h1.k kVar = h1.k.f23016c;
        arrayList.add(kVar);
        h1.e.a(eVar, arrayList, o0Var);
        d1.o0 o0Var2 = new d1.o0(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new h1.o(16.0f, 13.0f));
        arrayList2.add(new h1.u(4.0f));
        arrayList2.add(new h1.a0(7.0f));
        arrayList2.add(new h1.u(-4.0f));
        arrayList2.add(kVar);
        h1.e.a(eVar, arrayList2, o0Var2);
        d1.o0 o0Var3 = new d1.o0(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new h1.o(10.0f, 4.0f));
        arrayList3.add(new h1.u(4.0f));
        arrayList3.add(new h1.a0(16.0f));
        arrayList3.add(new h1.u(-4.0f));
        arrayList3.add(kVar);
        h1.e.a(eVar, arrayList3, o0Var3);
        h1.f fVarB = eVar.b();
        f5042a = fVarB;
        return fVarB;
    }

    public static final qg.c C(hh.d dVar) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        if (dVar instanceof jh.o) {
            return C(((jh.o) dVar).f25112a);
        }
        return null;
    }

    public static final h1.f D() {
        h1.f fVar = f5044c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Memory", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(15.0f, 9.0f);
        gVar.h(9.0f, 9.0f);
        gVar.o(6.0f);
        gVar.g(6.0f);
        gVar.h(15.0f, 9.0f);
        gVar.c();
        gVar.j(13.0f, 13.0f);
        gVar.g(-2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(21.0f, 11.0f);
        gVar.h(21.0f, 9.0f);
        gVar.g(-2.0f);
        gVar.h(19.0f, 7.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.g(-2.0f);
        gVar.h(15.0f, 3.0f);
        gVar.g(-2.0f);
        gVar.o(2.0f);
        gVar.g(-2.0f);
        gVar.h(11.0f, 3.0f);
        gVar.h(9.0f, 3.0f);
        gVar.o(2.0f);
        gVar.h(7.0f, 5.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(2.0f);
        gVar.h(3.0f, 9.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.h(3.0f, 13.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.o(-2.0f);
        gVar.g(-2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.c();
        gVar.j(17.0f, 17.0f);
        gVar.h(7.0f, 17.0f);
        gVar.h(7.0f, 7.0f);
        gVar.g(10.0f);
        gVar.o(10.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f5044c = fVarB;
        return fVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fe E(int i4, Enumeration enumeration) {
        int i10 = 0;
        M("Archive entry budget exceeded", i4 >= 0 && i4 <= 262144);
        long[] jArr = new long[i4 * 4];
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            int i11 = 0;
            int i12 = 0;
            long length = 0;
            while (enumeration.hasMoreElements()) {
                ZipEntry zipEntry = (ZipEntry) enumeration.nextElement();
                String name = zipEntry.getName();
                M("Invalid archive name", (name.length() > 4096 || name.indexOf(i10) >= 0) ? i10 : 1);
                byte[] bytes = name.getBytes(StandardCharsets.UTF_8);
                length += (long) bytes.length;
                M("Archive name budget exceeded", (bytes.length > 4096 || length > 67108864 || i11 >= i4) ? i10 : 1);
                byte[] bArrDigest = messageDigest.digest(bytes);
                int i13 = i10;
                while (i13 < 4) {
                    int i14 = i10;
                    long j = 0;
                    while (i14 < 8) {
                        j = (j << 8) | (((long) bArrDigest[(i13 * 8) + i14]) & 255);
                        i14++;
                        bArrDigest = bArrDigest;
                    }
                    jArr[(i11 * 4) + i13] = j;
                    i13++;
                    i10 = 0;
                }
                i11++;
                if (name.endsWith(".class")) {
                    i12++;
                    M("Archive class entry budget exceeded", i12 <= 65536);
                }
                if (name.regionMatches(true, Math.max(0, name.length() - 4), ".jar", 0, 4)) {
                    M("Nested archive count exceeded", !zipEntry.isDirectory() && linkedHashSet.size() < 128);
                    linkedHashSet.add(name);
                }
                i10 = 0;
            }
            M("Archive directory changed", i11 == i4);
            for (int i15 = (i11 / 2) - 1; i15 >= 0; i15--) {
                O(jArr, i15, i11);
            }
            for (int i16 = i11 - 1; i16 > 0; i16--) {
                for (int i17 = 0; i17 < 4; i17++) {
                    long j10 = jArr[i17];
                    int i18 = (i16 * 4) + i17;
                    jArr[i17] = jArr[i18];
                    jArr[i18] = j10;
                }
                O(jArr, 0, i16);
            }
            for (int i19 = 1; i19 < i11; i19++) {
                M("Duplicate archive name", j(jArr, i19 + (-1), i19) != 0);
            }
            return new fe(linkedHashSet);
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static final boolean F(long j, long j10) {
        int iJ = m2.a.j(j);
        int iH = m2.a.h(j);
        int i4 = (int) (j10 >> 32);
        if (iJ > i4 || i4 > iH) {
            return false;
        }
        int i10 = (int) (j10 & 4294967295L);
        return m2.a.i(j) <= i10 && i10 <= m2.a.g(j);
    }

    public static final long G(int i4, long j, int i10) {
        int iJ = m2.a.j(j) + i4;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = m2.a.h(j);
        if (iH != Integer.MAX_VALUE && (iH = iH + i4) < 0) {
            iH = 0;
        }
        int i11 = m2.a.i(j) + i10;
        if (i11 < 0) {
            i11 = 0;
        }
        int iG = m2.a.g(j);
        return a(iJ, iH, i11, (iG == Integer.MAX_VALUE || (iG = iG + i10) >= 0) ? iG : 0);
    }

    public static /* synthetic */ long H(int i4, int i10, int i11, long j) {
        if ((i11 & 1) != 0) {
            i4 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return G(i4, j, i10);
    }

    public static w3 I(String str) {
        Object objI;
        a6 a6VarC;
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            int length = bytes.length;
            if (1 <= length && length < 65537 && (a6VarC = x5.c(str)) != null && a6VarC.f3209d == 1) {
                JSONObject jSONObjectA = y3.a(str);
                Object objOpt = jSONObjectA.opt("id");
                String str2 = objOpt instanceof String ? (String) objOpt : null;
                if (str2 != null) {
                    Object objOpt2 = jSONObjectA.opt("version");
                    String str3 = objOpt2 instanceof String ? (String) objOpt2 : null;
                    if (str3 != null && !sg.k.s0(str3) && str3.length() <= 256) {
                        if (jSONObjectA.has("provides")) {
                            JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("provides");
                            if (jSONArrayOptJSONArray != null) {
                                pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
                                ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                                pg.f it = gVarL.iterator();
                                while (it.f29952c) {
                                    arrayList.add(jSONArrayOptJSONArray.getString(it.nextInt()));
                                }
                                if (!arrayList.contains(str2)) {
                                    if (wf.m.f0(arrayList).size() != arrayList.size()) {
                                    }
                                }
                            }
                        }
                        String str4 = a6VarC.f3208c;
                        Map mapJ = J(jSONObjectA);
                        Set set = a6VarC.f3207b;
                        int iJ0 = wf.a0.j0(wf.n.T(set, 10));
                        if (iJ0 < 16) {
                            iJ0 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                        for (Object obj : set) {
                            linkedHashMap.put(obj, str3);
                        }
                        objI = new w3(str2, str3, str4, mapJ, linkedHashMap);
                        return (w3) (objI instanceof vf.h ? null : objI);
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static final Map J(JSONObject jSONObject) {
        if (!jSONObject.has("depends")) {
            return wf.u.f35061a;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("depends");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() <= 128) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            kotlin.jvm.internal.m.e(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOptJSONObject.opt(next);
                String str = objOpt instanceof String ? (String) objOpt : null;
                if (str != null && !sg.k.s0(str) && str.length() <= 1024) {
                    linkedHashMap.put(next, str);
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public static void M(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final x0.o N(x0.o oVar, boolean z2, w.k kVar, u.q0 q0Var, boolean z8, y1.g gVar, kg.a aVar) {
        return t1.f0.r(oVar, y1.l.a(androidx.compose.foundation.a.e(x0.l.f35300a, kVar, q0Var, z8, gVar, aVar, 8), false, new b0.b(z2)));
    }

    public static void O(long[] jArr, int i4, int i10) {
        while (true) {
            int i11 = i4 * 2;
            int i12 = i11 + 1;
            if (i12 >= i10) {
                return;
            }
            int i13 = i11 + 2;
            if (i13 >= i10 || j(jArr, i12, i13) >= 0) {
                i13 = i12;
            }
            if (j(jArr, i4, i13) >= 0) {
                return;
            }
            for (int i14 = 0; i14 < 4; i14++) {
                int i15 = (i4 * 4) + i14;
                long j = jArr[i15];
                int i16 = (i13 * 4) + i14;
                jArr[i15] = jArr[i16];
                jArr[i16] = j;
            }
            i4 = i13;
        }
    }

    public static int P(int i4, int i10) {
        int i11 = i10 * (-862048943);
        int i12 = i4 ^ (((i11 >>> 17) | (i11 << 15)) * 461845907);
        return (((i12 >>> 19) | (i12 << 13)) * 5) - 430675100;
    }

    public static int Q(int i4, Object obj) {
        return P(i4, obj != null ? obj.hashCode() : 0);
    }

    public static final long a(int i4, int i10, int i11, int i12) {
        if (i10 < i4) {
            throw new IllegalArgumentException(("maxWidth(" + i10 + ") must be >= than minWidth(" + i4 + ')').toString());
        }
        if (i12 >= i11) {
            if (i4 < 0 || i11 < 0) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i11, "minWidth(", ") and minHeight(", ") must be >= 0").toString());
            }
            return kj.d.f(i4, i10, i11, i12);
        }
        throw new IllegalArgumentException(("maxHeight(" + i12 + ") must be >= than minHeight(" + i11 + ')').toString());
    }

    public static /* synthetic */ long b(int i4, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return a(0, i4, 0, i10);
    }

    public static final void c(r4.a0 a0Var, String str, kg.c cVar, kg.c cVar2, kg.c cVar3, l0.o oVar, int i4) throws Throwable {
        r4.a0 a0Var2;
        Object obj;
        oVar.X(410432995);
        oVar.W(1618982084);
        boolean zG = oVar.g(null) | oVar.g(str) | oVar.g(cVar3);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            a0Var2 = a0Var;
            r4.y yVar = new r4.y(a0Var2.f31292v, str);
            cVar3.invoke(yVar);
            r4.v vVarA = yVar.f31397a.a();
            vVarA.getClass();
            for (Map.Entry entry : yVar.f31399c.entrySet()) {
                String argumentName = (String) entry.getKey();
                r4.f argument = (r4.f) entry.getValue();
                kotlin.jvm.internal.m.f(argumentName, "argumentName");
                kotlin.jvm.internal.m.f(argument, "argument");
                vVarA.f31392e.put(argumentName, argument);
            }
            ArrayList arrayList = yVar.f31400d;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                vVarA.a((r4.t) obj2);
            }
            Iterator it = yVar.f31401e.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                ((Number) entry2.getKey()).intValue();
                if (entry2.getValue() != null) {
                    throw new ClassCastException();
                }
                kotlin.jvm.internal.m.f(null, HandleInvocationsFromAdViewer.KEY_ACTION);
                throw null;
            }
            int i11 = yVar.f31398b;
            if (i11 != -1) {
                vVarA.f31393f = i11;
            }
            r4.x xVar = (r4.x) vVarA;
            ArrayList nodes = yVar.f31404h;
            kotlin.jvm.internal.m.f(nodes, "nodes");
            int size2 = nodes.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj3 = nodes.get(i12);
                i12++;
                r4.v vVar = (r4.v) obj3;
                if (vVar != null) {
                    q.v vVar2 = xVar.E;
                    int i13 = vVar.f31393f;
                    String str2 = vVar.C;
                    if (i13 == 0 && str2 == null) {
                        throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    }
                    String str3 = xVar.C;
                    if (str3 != null && kotlin.jvm.internal.m.a(str2, str3)) {
                        throw new IllegalArgumentException(("Destination " + vVar + " cannot have the same route as graph " + xVar).toString());
                    }
                    if (i13 == xVar.f31393f) {
                        throw new IllegalArgumentException(("Destination " + vVar + " cannot have the same id as graph " + xVar).toString());
                    }
                    r4.v vVar3 = (r4.v) vVar2.d(i13);
                    if (vVar3 == vVar) {
                        continue;
                    } else {
                        if (vVar.f31389b != null) {
                            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        }
                        if (vVar3 != null) {
                            vVar3.f31389b = null;
                        }
                        vVar.f31389b = xVar;
                        vVar2.f(vVar.f31393f, vVar);
                    }
                }
            }
            String str4 = yVar.f31403g;
            if (str4 == null) {
                throw new IllegalStateException("You must set a start destination id");
            }
            if (str4.equals(xVar.C)) {
                throw new IllegalArgumentException(("Start destination " + str4 + " cannot use the same route as the graph " + xVar).toString());
            }
            if (sg.k.s0(str4)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            xVar.F = "android-app://androidx.navigation/".concat(str4).hashCode();
            xVar.H = str4;
            oVar.i0(xVar);
            obj = xVar;
        } else {
            a0Var2 = a0Var;
            obj = objM;
        }
        oVar.s(false);
        d(a0Var2, (r4.x) obj, cVar, cVar2, cVar, cVar2, oVar, 72);
        l0.i1 i1VarW = oVar.w();
        if (i1VarW == null) {
            return;
        }
        i1VarW.f26296d = new j0.e0(a0Var, str, cVar, cVar2, cVar, cVar2, cVar3, i4);
    }

    public static final void d(r4.a0 a0Var, r4.x graph, kg.c cVar, kg.c cVar2, kg.c cVar3, kg.c cVar4, l0.o oVar, int i4) throws Throwable {
        x0.g gVar;
        androidx.lifecycle.v vVar;
        s4.i iVar;
        boolean z2;
        boolean z8;
        Intent intent;
        int[] intArray;
        int[] iArr;
        ArrayList arrayList;
        wf.k kVar;
        String strB;
        boolean z10;
        r4.v vVarG;
        Bundle bundle;
        boolean z11;
        r4.v vVarG2;
        wf.k kVar2;
        ArrayList<String> stringArrayList;
        boolean z12;
        x0.g gVar2 = x0.b.f35287d;
        oVar.X(-1818191915);
        androidx.lifecycle.v vVar2 = (androidx.lifecycle.v) oVar.l(t1.n0.f32619d);
        androidx.lifecycle.h1 h1VarA = m4.b.a(oVar);
        if (h1VarA == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
        }
        androidx.lifecycle.g1 viewModelStore = h1VarA.getViewModelStore();
        a0Var.getClass();
        wf.k<r4.k> kVar3 = a0Var.f31278g;
        r4.k0 k0Var = a0Var.f31292v;
        kotlin.jvm.internal.m.f(viewModelStore, "viewModelStore");
        if (!kotlin.jvm.internal.m.a(a0Var.f31286p, r4.g.d(viewModelStore))) {
            if (!kVar3.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call");
            }
            a0Var.f31286p = r4.g.d(viewModelStore);
        }
        kotlin.jvm.internal.m.f(graph, "graph");
        LinkedHashMap linkedHashMap = a0Var.f31293w;
        q.v vVar3 = graph.E;
        boolean z13 = true;
        if (kotlin.jvm.internal.m.a(a0Var.f31274c, graph)) {
            gVar = gVar2;
            vVar = vVar2;
            iVar = null;
            int iG = vVar3.g();
            for (int i10 = 0; i10 < iG; i10++) {
                r4.v vVar4 = (r4.v) vVar3.h(i10);
                r4.x xVar = a0Var.f31274c;
                kotlin.jvm.internal.m.c(xVar);
                int iE = xVar.E.e(i10);
                r4.x xVar2 = a0Var.f31274c;
                kotlin.jvm.internal.m.c(xVar2);
                q.v vVar5 = xVar2.E;
                if (vVar5.f30120a) {
                    q.k.a(vVar5);
                }
                int iA = r.a.a(vVar5.f30123d, iE, vVar5.f30121b);
                if (iA >= 0) {
                    Object[] objArr = vVar5.f30122c;
                    Object obj = objArr[iA];
                    objArr[iA] = vVar4;
                }
            }
            for (r4.k kVar4 : kVar3) {
                int i11 = r4.v.D;
                sg.f fVar = new sg.f(rg.l.K(r4.g.c(kVar4.f31339b)));
                r4.v vVarG3 = a0Var.f31274c;
                kotlin.jvm.internal.m.c(vVarG3);
                Iterator it = fVar.iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((v0.c0) it).f33910b;
                    if (listIterator.hasPrevious()) {
                        r4.v vVar6 = (r4.v) listIterator.previous();
                        if (!kotlin.jvm.internal.m.a(vVar6, a0Var.f31274c) || !kotlin.jvm.internal.m.a(vVarG3, graph)) {
                            if (vVarG3 instanceof r4.x) {
                                vVarG3 = ((r4.x) vVarG3).g(vVar6.f31393f, true);
                                kotlin.jvm.internal.m.c(vVarG3);
                            }
                        }
                    }
                }
                kotlin.jvm.internal.m.f(vVarG3, "<set-?>");
                kVar4.f31339b = vVarG3;
            }
        } else {
            r4.x xVar3 = a0Var.f31274c;
            if (xVar3 != null) {
                ArrayList arrayList2 = new ArrayList(a0Var.f31283m.keySet());
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList2.get(i12);
                    i12++;
                    Integer id2 = (Integer) obj2;
                    kotlin.jvm.internal.m.e(id2, "id");
                    int iIntValue = id2.intValue();
                    Iterator it2 = linkedHashMap.values().iterator();
                    while (it2.hasNext()) {
                        ((r4.m) it2.next()).f31353d = z13;
                    }
                    boolean zQ = a0Var.q(iIntValue, null, r4.g.g(r4.b.f31299d));
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((r4.m) it3.next()).f31353d = false;
                        gVar2 = gVar2;
                    }
                    x0.g gVar3 = gVar2;
                    if (zQ) {
                        z12 = true;
                        a0Var.m(iIntValue, true, false);
                    } else {
                        z12 = true;
                    }
                    z13 = z12;
                    gVar2 = gVar3;
                }
                gVar = gVar2;
                a0Var.m(xVar3.f31393f, z13, false);
            } else {
                gVar = gVar2;
            }
            a0Var.f31274c = graph;
            Activity activity = a0Var.f31273b;
            Context context = a0Var.f31272a;
            Bundle bundle2 = a0Var.f31275d;
            if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                int size2 = stringArrayList.size();
                int i13 = 0;
                while (i13 < size2) {
                    String str = stringArrayList.get(i13);
                    i13++;
                    String name = str;
                    kotlin.jvm.internal.m.e(name, "name");
                    k0Var.b(name);
                    bundle2.getBundle(name);
                }
            }
            Parcelable[] parcelableArr = a0Var.f31276e;
            if (parcelableArr != null) {
                int length = parcelableArr.length;
                int i14 = 0;
                while (i14 < length) {
                    Parcelable parcelable = parcelableArr[i14];
                    kotlin.jvm.internal.m.d(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                    r4.l lVar = (r4.l) parcelable;
                    int i15 = lVar.f31347b;
                    r4.v vVarD = a0Var.d(i15);
                    if (vVarD == null) {
                        int i16 = r4.v.D;
                        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Restoring the Navigation back stack failed: destination ", r4.g.b(context, i15), " cannot be found from the current destination ");
                        sbO.append(a0Var.f());
                        throw new IllegalStateException(sbO.toString());
                    }
                    Parcelable[] parcelableArr2 = parcelableArr;
                    r4.k kVarA = lVar.a(context, vVarD, a0Var.g(), a0Var.f31286p);
                    r4.j0 j0VarB = k0Var.b(vVarD.f31388a);
                    Object obj3 = linkedHashMap.get(j0VarB);
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        r4.m mVar = new r4.m(a0Var, j0VarB);
                        linkedHashMap.put(j0VarB, mVar);
                        obj4 = mVar;
                    }
                    kVar3.addLast(kVarA);
                    ((r4.m) obj4).a(kVarA);
                    r4.x xVar4 = kVarA.f31339b.f31389b;
                    if (xVar4 != null) {
                        a0Var.h(kVarA, a0Var.e(xVar4.f31393f));
                    }
                    i14++;
                    parcelableArr = parcelableArr2;
                }
                a0Var.t();
                a0Var.f31276e = null;
            }
            Collection collectionValues = wf.z.y0(k0Var.f31345a).values();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj5 : collectionValues) {
                if (!((r4.j0) obj5).f31337b) {
                    arrayList3.add(obj5);
                }
            }
            int size3 = arrayList3.size();
            int i17 = 0;
            while (i17 < size3) {
                Object obj6 = arrayList3.get(i17);
                i17++;
                r4.j0 j0Var = (r4.j0) obj6;
                Object mVar2 = linkedHashMap.get(j0Var);
                if (mVar2 == null) {
                    mVar2 = new r4.m(a0Var, j0Var);
                    linkedHashMap.put(j0Var, mVar2);
                }
                j0Var.getClass();
                j0Var.f31336a = (r4.m) mVar2;
                j0Var.f31337b = true;
            }
            if (a0Var.f31274c == null || !kVar3.isEmpty()) {
                vVar = vVar2;
                iVar = null;
                a0Var.b();
            } else {
                if (a0Var.f31277f || activity == null || (intent = activity.getIntent()) == null) {
                    vVar = vVar2;
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        try {
                            intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                        } catch (Exception e10) {
                            Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e10);
                            intArray = null;
                        }
                    } else {
                        intArray = null;
                    }
                    ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                    Bundle bundle3 = new Bundle();
                    Bundle bundle4 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                    if (bundle4 != null) {
                        bundle3.putAll(bundle4);
                    }
                    if (intArray == null || intArray.length == 0) {
                        r4.x xVar5 = a0Var.f31274c;
                        kotlin.jvm.internal.m.c(xVar5);
                        wf.k kVar5 = kVar3;
                        vVar = vVar2;
                        r4.u uVarF = xVar5.f(new ze.f(13, intent.getData(), intent.getAction(), intent.getType()));
                        kVar2 = kVar5;
                        if (uVarF != null) {
                            r4.v vVar7 = uVarF.f31383a;
                            wf.k kVar6 = new wf.k();
                            r4.v vVar8 = vVar7;
                            while (true) {
                                r4.x xVar6 = vVar8.f31389b;
                                if (xVar6 == null || xVar6.F != vVar8.f31393f) {
                                    kVar6.addFirst(vVar8);
                                }
                                if (kotlin.jvm.internal.m.a(xVar6, null) || xVar6 == null) {
                                    break;
                                } else {
                                    vVar8 = xVar6;
                                }
                            }
                            List listN0 = wf.m.N0(kVar6);
                            ArrayList arrayList4 = new ArrayList(wf.n.T(listN0, 10));
                            Iterator it4 = listN0.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(Integer.valueOf(((r4.v) it4.next()).f31393f));
                            }
                            int[] iArrM0 = wf.m.M0(arrayList4);
                            Bundle bundleD = vVar7.d(uVarF.f31384b);
                            if (bundleD != null) {
                                bundle3.putAll(bundleD);
                            }
                            iArr = iArrM0;
                            arrayList = null;
                            kVar = kVar5;
                        }
                        if (iArr == null && iArr.length != 0) {
                            r4.x xVar7 = a0Var.f31274c;
                            int length2 = iArr.length;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= length2) {
                                    strB = null;
                                    break;
                                }
                                int i19 = iArr[i18];
                                if (i18 == 0) {
                                    r4.x xVar8 = a0Var.f31274c;
                                    kotlin.jvm.internal.m.c(xVar8);
                                    vVarG2 = xVar8.f31393f == i19 ? a0Var.f31274c : null;
                                    z11 = true;
                                } else {
                                    kotlin.jvm.internal.m.c(xVar7);
                                    z11 = true;
                                    vVarG2 = xVar7.g(i19, true);
                                }
                                if (vVarG2 == null) {
                                    int i20 = r4.v.D;
                                    strB = r4.g.b(context, i19);
                                    break;
                                }
                                if (i18 != iArr.length - 1 && (vVarG2 instanceof r4.x)) {
                                    r4.x xVar9 = (r4.x) vVarG2;
                                    while (true) {
                                        kotlin.jvm.internal.m.c(xVar9);
                                        boolean z14 = z11;
                                        if (!(xVar9.g(xVar9.F, z14) instanceof r4.x)) {
                                            break;
                                        }
                                        xVar9 = (r4.x) xVar9.g(xVar9.F, z14);
                                        z11 = true;
                                    }
                                    xVar7 = xVar9;
                                }
                                i18++;
                            }
                            if (strB != null) {
                                Log.i("NavController", "Could not find destination " + strB + " in the navigation graph, ignoring the deep link from " + intent);
                            } else {
                                bundle3.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                int length3 = iArr.length;
                                Bundle[] bundleArr = new Bundle[length3];
                                for (int i21 = 0; i21 < length3; i21++) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putAll(bundle3);
                                    if (arrayList != null && (bundle = (Bundle) arrayList.get(i21)) != null) {
                                        bundle5.putAll(bundle);
                                    }
                                    bundleArr[i21] = bundle5;
                                }
                                int flags = intent.getFlags();
                                int i22 = 268435456 & flags;
                                if (i22 != 0 && (flags & 32768) == 0) {
                                    intent.addFlags(32768);
                                    ArrayList arrayList5 = new ArrayList();
                                    ComponentName component = intent.getComponent();
                                    if (component == null) {
                                        component = intent.resolveActivity(context.getPackageManager());
                                    }
                                    if (component != null) {
                                        int size4 = arrayList5.size();
                                        try {
                                            for (Intent intentO = n5.o(context, component); intentO != null; intentO = n5.o(context, intentO.getComponent())) {
                                                arrayList5.add(size4, intentO);
                                            }
                                        } catch (PackageManager.NameNotFoundException e11) {
                                            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                                            throw new IllegalArgumentException(e11);
                                        }
                                    }
                                    arrayList5.add(intent);
                                    if (arrayList5.isEmpty()) {
                                        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                                    }
                                    Intent[] intentArr = (Intent[]) arrayList5.toArray(new Intent[0]);
                                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                                    context.startActivities(intentArr, null);
                                    activity.finish();
                                    activity.overridePendingTransition(0, 0);
                                } else if (i22 != 0) {
                                    if (!kVar.isEmpty()) {
                                        r4.x xVar10 = a0Var.f31274c;
                                        kotlin.jvm.internal.m.c(xVar10);
                                        a0Var.m(xVar10.f31393f, true, false);
                                    }
                                    int i23 = 0;
                                    while (i23 < iArr.length) {
                                        int i24 = iArr[i23];
                                        int i25 = i23 + 1;
                                        Bundle bundle6 = bundleArr[i23];
                                        r4.v vVarD2 = a0Var.d(i24);
                                        if (vVarD2 == null) {
                                            int i26 = r4.v.D;
                                            StringBuilder sbO2 = com.google.android.recaptcha.internal.a.o("Deep Linking failed: destination ", r4.g.b(context, i24), " cannot be found from the current destination ");
                                            sbO2.append(a0Var.f());
                                            throw new IllegalStateException(sbO2.toString());
                                        }
                                        a0Var.j(vVarD2, bundle6, r4.g.g(new lf.p3(11, vVarD2, a0Var)));
                                        i23 = i25;
                                    }
                                    a0Var.f31277f = true;
                                } else {
                                    r4.x xVar11 = a0Var.f31274c;
                                    int length4 = iArr.length;
                                    for (int i27 = 0; i27 < length4; i27++) {
                                        int i28 = iArr[i27];
                                        Bundle bundle7 = bundleArr[i27];
                                        if (i27 == 0) {
                                            vVarG = a0Var.f31274c;
                                            z10 = true;
                                        } else {
                                            kotlin.jvm.internal.m.c(xVar11);
                                            z10 = true;
                                            vVarG = xVar11.g(i28, true);
                                        }
                                        if (vVarG == null) {
                                            int i29 = r4.v.D;
                                            throw new IllegalStateException("Deep Linking failed: destination " + r4.g.b(context, i28) + " cannot be found in graph " + xVar11);
                                        }
                                        if (i27 == iArr.length - (z10 ? 1 : 0)) {
                                            r4.x xVar12 = a0Var.f31274c;
                                            kotlin.jvm.internal.m.c(xVar12);
                                            a0Var.j(vVarG, bundle7, new r4.d0(false, false, xVar12.f31393f, true, false, 0, 0));
                                        } else if (vVarG instanceof r4.x) {
                                            r4.x xVar13 = (r4.x) vVarG;
                                            while (true) {
                                                kotlin.jvm.internal.m.c(xVar13);
                                                if (!(xVar13.g(xVar13.F, z10) instanceof r4.x)) {
                                                    break;
                                                }
                                                xVar13 = (r4.x) xVar13.g(xVar13.F, z10);
                                                z10 = true;
                                            }
                                            xVar11 = xVar13;
                                        }
                                    }
                                    a0Var.f31277f = true;
                                }
                                iVar = null;
                            }
                        }
                    } else {
                        vVar = vVar2;
                        kVar2 = kVar3;
                    }
                    iArr = intArray;
                    arrayList = parcelableArrayList;
                    kVar = kVar2;
                    if (iArr == null) {
                    }
                }
                r4.v vVar9 = a0Var.f31274c;
                kotlin.jvm.internal.m.c(vVar9);
                iVar = null;
                a0Var.j(vVar9, null, null);
            }
        }
        r4.j0 j0VarB2 = k0Var.b("composable");
        s4.i iVar2 = j0VarB2 instanceof s4.i ? (s4.i) j0VarB2 : iVar;
        if (iVar2 == null) {
            l0.i1 i1VarW = oVar.w();
            if (i1VarW == null) {
                return;
            }
            i1VarW.f26296d = new s4.q(a0Var, graph, cVar, cVar2, cVar3, cVar4, i4, 1);
            return;
        }
        l0.o oVar2 = oVar;
        a5.a(0, 0, new r4.o(a0Var, 1), oVar2, ((List) l0.p.y(iVar2.b().f31354e, oVar2).getValue()).size() > 1);
        androidx.lifecycle.v vVar10 = vVar;
        l0.p.e(vVar10, new lf.p3(14, a0Var, vVar10), oVar2);
        u0.g gVarO = af.x2.o(oVar2);
        l0.t0 t0VarY = l0.p.y(a0Var.j, oVar2);
        oVar2.W(-492369756);
        Object objM = oVar2.M();
        l0.o0 o0Var = l0.k.f26310a;
        if (objM == o0Var) {
            objM = l0.p.D(new f0.q0(t0VarY, 2));
            oVar2.i0(objM);
        }
        oVar2.s(false);
        l0.h2 h2Var = (l0.h2) objM;
        r4.k kVar7 = (r4.k) wf.m.u0((List) h2Var.getValue());
        oVar2.W(-492369756);
        Object objM2 = oVar2.M();
        if (objM2 == o0Var) {
            objM2 = new LinkedHashMap();
            oVar2.i0(objM2);
        }
        oVar2.s(false);
        Map map = (Map) objM2;
        oVar2.W(1822177954);
        if (kVar7 != null) {
            oVar2.W(1618982084);
            boolean zG = oVar2.g(iVar2) | oVar2.g(cVar3) | oVar2.g(cVar);
            Object objM3 = oVar2.M();
            if (zG || objM3 == o0Var) {
                z8 = false;
                objM3 = new s4.r(iVar2, cVar3, cVar, false ? 1 : 0);
                oVar2.i0(objM3);
            } else {
                z8 = false;
            }
            oVar2.s(z8);
            kg.c cVar5 = (kg.c) objM3;
            oVar2.W(1618982084);
            boolean zG2 = oVar2.g(iVar2) | oVar2.g(cVar4) | oVar2.g(cVar2);
            Object objM4 = oVar2.M();
            if (zG2 || objM4 == o0Var) {
                objM4 = new s4.r(iVar2, cVar4, cVar2, 1);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            t.y0 y0VarR = t.c.r(kVar7, "entry", oVar2, 56);
            s4.i iVar3 = iVar2;
            we.c.b(y0VarR, x0.l.f35300a, new d0.j1(map, iVar2, cVar5, (kg.c) objM4, h2Var, 4), gVar, s4.p.f31950a, t0.f.b(oVar2, -1440061047, new lf.f4(1, gVarO, h2Var)), oVar2, 221184);
            oVar2 = oVar;
            l0.p.g(y0VarR.b(), y0VarR.f32481c.getValue(), new bf.g0(y0VarR, map, h2Var, iVar3, (ag.c) null, 12), oVar2);
            Boolean bool = Boolean.TRUE;
            oVar2.W(511388516);
            boolean zG3 = oVar2.g(h2Var) | oVar2.g(iVar3);
            Object objM5 = oVar2.M();
            if (zG3 || objM5 == o0Var) {
                objM5 = new lf.p3(15, h2Var, iVar3);
                oVar2.i0(objM5);
            }
            z2 = false;
            oVar2.s(false);
            l0.p.e(bool, (kg.c) objM5, oVar2);
        } else {
            z2 = false;
        }
        oVar2.s(z2);
        r4.j0 j0VarB3 = k0Var.b("dialog");
        s4.l lVar2 = j0VarB3 instanceof s4.l ? (s4.l) j0VarB3 : null;
        if (lVar2 == null) {
            l0.i1 i1VarW2 = oVar2.w();
            if (i1VarW2 == null) {
                return;
            }
            i1VarW2.f26296d = new s4.q(a0Var, graph, cVar, cVar2, cVar3, cVar4, i4, 2);
            return;
        }
        s5.r.a(lVar2, oVar2, 0);
        l0.i1 i1VarW3 = oVar2.w();
        if (i1VarW3 == null) {
            return;
        }
        i1VarW3.f26296d = new s4.q(a0Var, graph, cVar, cVar2, cVar3, cVar4, i4, 0);
    }

    public static u e(File file, String minecraft, q7 q7Var, String str, int i4) throws IOException {
        File[] fileArrListFiles;
        long j;
        int i10;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (!minecraft.equals("1.20.1") || q7Var != q7.f4674c || !str.equals("0.15.6") || i4 != 17 || !file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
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
        boolean z2 = true;
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj = arrayList.get(i11);
                i11++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i12 = 0;
        while (true) {
            j = 779507;
            if (i12 >= size3) {
                break;
            }
            Object obj2 = arrayList.get(i12);
            i12++;
            File file5 = (File) obj2;
            if (file5.length() == 779507 && a4.a.y(file5, "SHA-256", "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83")) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() != 1) {
            return null;
        }
        File file6 = (File) wf.m.E0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size4 = arrayList.size();
        int i13 = 0;
        while (i13 < size4) {
            Object obj3 = arrayList.get(i13);
            i13++;
            boolean z8 = z2;
            if (!kotlin.jvm.internal.m.a((File) obj3, file6)) {
                arrayList3.add(obj3);
            }
            z2 = z8;
        }
        boolean z10 = z2;
        int iJ0 = wf.a0.j0(wf.n.T(arrayList3, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size5 = arrayList3.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj4 = arrayList3.get(i14);
            i14++;
            long j10 = j;
            File file7 = (File) obj4;
            a4.a.p(file7, file7, "SHA-256", linkedHashMap, obj4);
            j = j10;
        }
        long j11 = j;
        InputStream resourceAsStream = v.class.getResourceAsStream("/mchost-compat/besmirchment-1201-2-author-annotations.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[768549];
            int i15 = 0;
            while (i15 < 768549 && (i10 = resourceAsStream.read(bArr, i15, 768549 - i15)) >= 0) {
                if (i10 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i15 += i10;
            }
            if (i15 != 768548) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i15);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            resourceAsStream.close();
            File file8 = new File(file, ".mchost-compat-backups");
            if (Files.isSymbolicLink(file8.toPath()) || !kotlin.jvm.internal.m.a(file8.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file8.isDirectory() && !file8.mkdir()) {
                throw new IllegalStateException("Check failed.");
            }
            File file9 = new File(file8, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83.jar.original");
            if (Files.isSymbolicLink(file9.toPath())) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file9.exists()) {
                if (!file9.createNewFile()) {
                    throw new IllegalStateException("Check failed.");
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file9);
                try {
                    kotlin.jvm.internal.m.c(file6);
                    FileInputStream fileInputStream = new FileInputStream(file6);
                    try {
                        s5.r.g(fileInputStream, fileOutputStream, 8192);
                        fileInputStream.close();
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(fileOutputStream, th4);
                        throw th5;
                    }
                }
            } else if (!file9.isFile() || !a4.a.y(file9, "SHA-256", "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83")) {
                throw new IllegalStateException("Check failed.");
            }
            if (file9.length() != j11 || !a4.a.y(file9, "SHA-256", "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83")) {
                throw new IllegalStateException("Check failed.");
            }
            File file10 = Files.createTempFile(file2.toPath(), "mchost-besmirchment-", ".tmp", new FileAttribute[0]).toFile();
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file10);
                try {
                    fileOutputStream2.write(bArrCopyOf);
                    fileOutputStream2.getFD().sync();
                    fileOutputStream2.close();
                    if (file10.length() == 768548) {
                        int i16 = 8;
                        if (kotlin.jvm.internal.m.a(d.m(file10, "SHA-256", new af.w0(i16)), "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3")) {
                            if (file6.length() != j11 || !kotlin.jvm.internal.m.a(d.m(file6, "SHA-256", new af.w0(i16)), "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!linkedHashMap.isEmpty()) {
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    File file11 = (File) entry.getKey();
                                    String str2 = (String) entry.getValue();
                                    kotlin.jvm.internal.m.c(file11);
                                    if (!kotlin.jvm.internal.m.a(d.m(file11, "SHA-256", new af.w0(i16)), str2)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                }
                            }
                            Path path = file10.toPath();
                            Path path2 = file6.toPath();
                            CopyOption[] copyOptionArr = new CopyOption[2];
                            copyOptionArr[0] = StandardCopyOption.ATOMIC_MOVE;
                            copyOptionArr[z10 ? 1 : 0] = StandardCopyOption.REPLACE_EXISTING;
                            Files.move(path, path2, copyOptionArr);
                            if (file10.exists() && !file10.delete()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!a4.a.y(file6, "SHA-256", "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (!linkedHashMap.isEmpty()) {
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    File file12 = (File) entry2.getKey();
                                    if (!a4.a.x(file12, file12, "SHA-256", (String) entry2.getValue())) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                }
                            }
                            File[] fileArrListFiles2 = file2.listFiles();
                            kotlin.jvm.internal.m.c(fileArrListFiles2);
                            int i17 = 0;
                            for (File file13 : fileArrListFiles2) {
                                if (a4.a.w(file13, file13, "jar")) {
                                    i17++;
                                }
                            }
                            if (i17 == arrayList.size()) {
                                return new u(hg.l.w(hg.l.B(file9, file)), arrayList.size());
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(fileOutputStream2, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                if (!file10.exists() || file10.delete()) {
                    throw th8;
                }
                throw new IllegalStateException("Check failed.");
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                v6.a.e(resourceAsStream, th9);
                throw th10;
            }
        }
    }

    public static df.k1 i(Integer num, xe.i state, boolean z2, boolean z8) {
        String str;
        kotlin.jvm.internal.m.f(state, "state");
        boolean z10 = false;
        boolean z11 = (num == null || num.intValue() == 0) && state == xe.i.f35981b && !z2;
        boolean z12 = (state == xe.i.f35983d || z8) && !z2;
        if (num == null) {
            str = "Server process exited; exit status is unavailable. Check the server log.";
        } else if (z11) {
            str = "Server exited before becoming ready (code 0). Check the startup log.";
        } else if (z12 && num.intValue() == 0) {
            str = "Server exited after a fatal error (code 0). Check the server log.";
        } else if (num.intValue() == 0) {
            str = "Server stopped cleanly.";
        } else if (num.intValue() > 128) {
            str = "Process killed by signal " + (num.intValue() - 128);
        } else {
            str = "Process exited with code " + num.intValue();
        }
        if (!z2 && (num == null || num.intValue() != 0 || z11 || z12)) {
            z10 = true;
        }
        return new df.k1(str, z11, z10);
    }

    public static int j(long[] jArr, int i4, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            int iCompare = Long.compare(jArr[(i4 * 4) + i11] ^ Long.MIN_VALUE, Long.MIN_VALUE ^ jArr[(4 * i10) + i11]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    public static final long k(long j, long j10) {
        return e1.a(l3.n((int) (j10 >> 32), m2.a.j(j), m2.a.h(j)), l3.n((int) (j10 & 4294967295L), m2.a.i(j), m2.a.g(j)));
    }

    public static final long l(long j, long j10) {
        return a(l3.n(m2.a.j(j10), m2.a.j(j), m2.a.h(j)), l3.n(m2.a.h(j10), m2.a.j(j), m2.a.h(j)), l3.n(m2.a.i(j10), m2.a.i(j), m2.a.g(j)), l3.n(m2.a.g(j10), m2.a.i(j), m2.a.g(j)));
    }

    public static final int m(int i4, long j) {
        return l3.n(i4, m2.a.i(j), m2.a.g(j));
    }

    public static final int n(int i4, long j) {
        return l3.n(i4, m2.a.j(j), m2.a.h(j));
    }

    public static final f2.j o(Context context) {
        return new f2.j(new d7.j(context, 2), new f2.a(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0));
    }

    public static final int u(int i4, List list) {
        byte b10;
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            a2.n nVar = (a2.n) list.get(i11);
            if (nVar.f101b > i4) {
                b10 = 1;
            } else {
                b10 = nVar.f102c <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int v(int i4, List list) {
        byte b10;
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            a2.n nVar = (a2.n) list.get(i11);
            if (nVar.f103d > i4) {
                b10 = 1;
            } else {
                b10 = nVar.f104e <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int w(ArrayList arrayList, float f10) {
        byte b10;
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i10 = (i4 + size) >>> 1;
            a2.n nVar = (a2.n) arrayList.get(i10);
            if (nVar.f105f > f10) {
                b10 = 1;
            } else {
                b10 = nVar.f106g <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i4 = i10 + 1;
            } else {
                if (b10 <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void x(ArrayList arrayList, long j, kg.c cVar) {
        int size = arrayList.size();
        for (int iU = u(a2.a0.e(j), arrayList); iU < size; iU++) {
            a2.n nVar = (a2.n) arrayList.get(iU);
            if (nVar.f101b >= a2.a0.d(j)) {
                return;
            }
            if (nVar.f101b != nVar.f102c) {
                cVar.invoke(nVar);
            }
        }
    }

    public static int y(int i4, int i10) {
        int i11 = i4 ^ (i10 * 4);
        int i12 = (i11 ^ (i11 >>> 16)) * (-2048144789);
        int i13 = (i12 ^ (i12 >>> 13)) * (-1028477387);
        return i13 ^ (i13 >>> 16);
    }

    public abstract pa.q A(pa.r rVar);

    public abstract void K(pa.q qVar, pa.q qVar2);

    public abstract void L(pa.q qVar, Thread thread);

    public abstract boolean f(pa.r rVar, pa.f fVar, pa.f fVar2);

    public abstract boolean g(pa.r rVar, Object obj, Object obj2);

    public abstract boolean h(pa.r rVar, pa.q qVar, pa.q qVar2);

    public abstract Typeface p(Context context, w2.e eVar, Resources resources, int i4);

    public abstract Typeface q(Context context, b3.i[] iVarArr, int i4);

    public Typeface r(Context context, List list, int i4) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface s(Context context, Resources resources, int i4, String str, int i10) {
        File fileO = f0.o(context);
        if (fileO == null) {
            return null;
        }
        try {
            if (f0.j(fileO, resources, i4)) {
                return Typeface.createFromFile(fileO.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileO.delete();
        }
    }

    public b3.i t(b3.i[] iVarArr, int i4) {
        new kj.d(21);
        int i10 = (i4 & 1) == 0 ? CommonGatewayClient.CODE_400 : 700;
        boolean z2 = (i4 & 2) != 0;
        b3.i iVar = null;
        int i11 = Integer.MAX_VALUE;
        for (b3.i iVar2 : iVarArr) {
            int iAbs = (Math.abs(iVar2.f1939c - i10) * 2) + (iVar2.f1940d == z2 ? 0 : 1);
            if (iVar == null || i11 > iAbs) {
                iVar = iVar2;
                i11 = iAbs;
            }
        }
        return iVar;
    }

    public abstract pa.f z(pa.r rVar);
}
