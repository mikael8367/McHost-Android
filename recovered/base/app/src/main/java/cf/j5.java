package cf;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import cf.n5;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f4034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f4035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Method f4036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f4037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f4038i;

    public static void A(File serverDir, xe.g config) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(config, "config");
        if (config.f35967o) {
            p4 p4Var = new p4();
            String str = config.f35972t;
            if (str == null) {
                str = "server.jar";
            }
            lj ljVar = p4Var.e(serverDir, str).f4456d;
            if (ljVar == lj.VELOCITY || ljVar == lj.BUNGEECORD) {
                throw new IllegalArgumentException("This proxy does not support the Minecraft whitelist. Configure access on its backend server.");
            }
        }
    }

    public static final void B(Object[] objArr, int i4, int i10) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        while (i4 < i10) {
            objArr[i4] = null;
            i4++;
        }
    }

    public static final boolean C(b1.o oVar, b1.o oVar2, int i4, b1.e eVar) {
        b1.o oVarM;
        n0.f fVar = new n0.f(new b1.o[16]);
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar2 = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            s1.f.b(fVar2, nVar);
        } else {
            fVar2.b(nVar2);
        }
        while (fVar2.k()) {
            x0.n nVarF = (x0.n) fVar2.m(fVar2.f28283c - 1);
            if ((nVarF.f35304d & 1024) == 0) {
                s1.f.b(fVar2, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f35303c & 1024) != 0) {
                        n0.f fVar3 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                fVar.b((b1.o) nVarF);
                            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i10 = 0;
                                for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (fVar3 == null) {
                                                fVar3 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar3.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar3.b(nVar3);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar3);
                        }
                        break;
                    }
                    nVarF = nVarF.f35306f;
                }
            }
        }
        while (fVar.k() && (oVarM = m(fVar, l3.w(oVar2), i4)) != null) {
            if (oVarM.z0().f1829a) {
                return ((Boolean) eVar.invoke(oVarM)).booleanValue();
            }
            if (p(oVarM, oVar2, i4, eVar)) {
                return true;
            }
            fVar.l(oVarM);
        }
        return false;
    }

    public static String D(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static final Boolean E(b1.o oVar, int i4, b1.e eVar) {
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = oVarY.A0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolE = E(oVarY, i4, eVar);
                        if (!kotlin.jvm.internal.m.a(boolE, Boolean.FALSE)) {
                            return boolE;
                        }
                        if (oVarY.A0() != b1.n.f1843b) {
                            throw new IllegalStateException("Searching for active node in inactive hierarchy");
                        }
                        b1.o oVarV = l3.v(oVarY);
                        if (oVarV != null) {
                            return Boolean.valueOf(p(oVar, oVarV, i4, eVar));
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new bb.m(false);
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                return Boolean.valueOf(p(oVar, oVarY, i4, eVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return oVar.z0().f1829a ? (Boolean) eVar.invoke(oVar) : Boolean.FALSE;
                }
                throw new bb.m(false);
            }
        }
        return Boolean.valueOf(n(oVar, i4, eVar));
    }

    public static ArrayList F(List names) {
        kotlin.jvm.internal.m.f(names, "names");
        ArrayList arrayList = new ArrayList(wf.n.T(names, 10));
        Iterator it = names.iterator();
        while (it.hasNext()) {
            arrayList.add(sg.k.V0((String) it.next()).toString());
        }
        int i4 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (!x8.b.g("[A-Za-z0-9_]{3,16}", "compile(...)", str, "input", str)) {
                    throw new IllegalArgumentException("Use Minecraft names with 3–16 letters, numbers or underscores.");
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Locale locale = Locale.ROOT;
            arrayList2.add(x8.b.c(locale, "ROOT", (String) obj2, locale, "toLowerCase(...)"));
        }
        if (wf.m.f0(arrayList2).size() == arrayList.size()) {
            return arrayList;
        }
        throw new IllegalArgumentException("This player is already on the whitelist.");
    }

    public static void G(File serverDir, xe.g config) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(config, "config");
        String str = config.f35968p;
        if (sg.k.s0(str)) {
            throw new IllegalStateException("Import the existing whitelist before applying settings.");
        }
        k(str);
        serverDir.mkdirs();
        f(new File(serverDir, "whitelist.json"), str);
        File file = new File(serverDir, "server.properties");
        Properties properties = new Properties();
        if (file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        properties.put("white-list", String.valueOf(config.f35967o));
        properties.put("enforce-whitelist", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        StringWriter stringWriter = new StringWriter();
        properties.store(stringWriter, "Minecraft server properties");
        String string = stringWriter.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        f(file, string);
    }

    public static final void a(kg.a aVar, q2.p pVar, t0.a aVar2, l0.o oVar, int i4) {
        int i10;
        t0.a aVar3;
        oVar.X(-2032877254);
        if ((i4 & 14) == 0) {
            i10 = (oVar.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar.g(pVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            aVar3 = aVar2;
            i10 |= oVar.i(aVar3) ? 256 : 128;
        } else {
            aVar3 = aVar2;
        }
        if ((i10 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            View view = (View) oVar.l(t1.n0.f32621f);
            m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
            m2.l lVar = (m2.l) oVar.l(t1.c1.f32539k);
            l0.m mVarQ = l0.p.Q(oVar);
            l0.t0 t0VarR = l0.p.R(aVar2, oVar);
            UUID uuid = (UUID) we.c.k(new Object[0], null, q2.d.f30265b, oVar, 6);
            oVar.W(511388516);
            boolean zG = oVar.g(view) | oVar.g(bVar);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                q2.s sVar = new q2.s(aVar, pVar, view, lVar, bVar, uuid);
                t0.a aVar4 = new t0.a(488261145, new j0.z(t0VarR, 2), true);
                q2.o oVar2 = sVar.C;
                oVar2.setParentCompositionContext(mVarQ);
                oVar2.F.setValue(aVar4);
                oVar2.H = true;
                if (oVar2.f32508d == null && !oVar2.isAttachedToWindow()) {
                    throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                }
                oVar2.d();
                oVar.i0(sVar);
                objM = sVar;
            }
            oVar.s(false);
            q2.s sVar2 = (q2.s) objM;
            l0.p.e(sVar2, new q2.a(sVar2, 0), oVar);
            l0.p.j(new q2.b(sVar2, aVar, pVar, lVar, 0), oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a(aVar, pVar, aVar3, i4, 2);
        }
    }

    public static final void b(x0.o oVar, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        int i10;
        oVar2.X(-1177876616);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.i(aVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            q2.e eVar = q2.e.f30269b;
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVar);
            int i12 = (((((i10 << 3) & 112) | (((i10 >> 3) & 14) | 384)) << 9) & 7168) | 6;
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(eVar, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            aVar.invoke(oVar2, Integer.valueOf((i12 >> 9) & 14));
            oVar2.s(false);
            oVar2.s(true);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.i(oVar, i4, 4, aVar);
        }
    }

    public static final String c(Object[] objArr, int i4, int i10, wf.g gVar) {
        StringBuilder sb2 = new StringBuilder((i10 * 3) + 2);
        sb2.append("[");
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i4 + i11];
            if (obj == gVar) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public static void d(StringBuilder sb2, Object obj, kg.c cVar) {
        if (cVar != null) {
            sb2.append((CharSequence) cVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    public static i5 e(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.20.4") || i4 != 17 || !str.equals("0.15.7")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(165543L, "a5117160b8931706c41043e47e4f0f48f78f08233c59fc740cfe444100b826274fa06f80adeaa143cab01aa6a2118e1e6779412489744d2bb0978393cbea3afe"));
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
        File file7 = new File(file2, "McHostJamlibServerMenu.jar");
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
        InputStream resourceAsStream = j5.class.getResourceAsStream("/mchost-compat/jamlib-server-menu-107.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new c5(4), 30), "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594")) {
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
                    return new i5(arrayList.size());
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

    public static void f(File file, String str) {
        File file2 = new File(file.getParentFile(), file.getName() + ".mchost-tmp");
        hg.l.H(file2, str);
        if (file2.renameTo(file)) {
            return;
        }
        throw new IllegalStateException(("Could not save " + file.getName() + '.').toString());
    }

    public static final boolean g(c1.d dVar, c1.d dVar2, c1.d dVar3, int i4) {
        float f10;
        float f11;
        boolean zH = h(i4, dVar3, dVar);
        float f12 = dVar3.f2943b;
        float f13 = dVar3.f2945d;
        float f14 = dVar3.f2942a;
        float f15 = dVar3.f2944c;
        float f16 = dVar.f2945d;
        float f17 = dVar.f2943b;
        float f18 = dVar.f2944c;
        float f19 = dVar.f2942a;
        if (zH || !h(i4, dVar2, dVar)) {
            return false;
        }
        if (i4 == 3) {
            if (f19 < f15) {
                return true;
            }
        } else if (i4 == 4) {
            if (f18 > f14) {
                return true;
            }
        } else if (i4 == 5) {
            if (f17 < f13) {
                return true;
            }
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f16 > f12) {
                return true;
            }
        }
        if (i4 == 3 || i4 == 4) {
            return true;
        }
        if (i4 == 3) {
            f10 = f19 - dVar2.f2944c;
        } else if (i4 == 4) {
            f10 = dVar2.f2942a - f18;
        } else if (i4 == 5) {
            f10 = f17 - dVar2.f2945d;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = dVar2.f2943b - f16;
        }
        float fMax = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10);
        if (i4 == 3) {
            f11 = f19 - f14;
        } else if (i4 == 4) {
            f11 = f15 - f18;
        } else if (i4 == 5) {
            f11 = f17 - f12;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f11 = f13 - f16;
        }
        return fMax < Math.max(1.0f, f11);
    }

    public static final boolean h(int i4, c1.d dVar, c1.d dVar2) {
        if (i4 == 3 || i4 == 4) {
            return dVar.f2945d > dVar2.f2943b && dVar.f2943b < dVar2.f2945d;
        }
        if (i4 == 5 || i4 == 6) {
            return dVar.f2944c > dVar2.f2942a && dVar.f2942a < dVar2.f2944c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Code duplicated, block: B:228:0x065a  */
    /* JADX WARN: Code duplicated, block: B:229:0x065d  */
    /* JADX WARN: Code duplicated, block: B:315:0x060f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x05bf A[SYNTHETIC] */
    public static Set i(Map proofs, zu zuVar) {
        wf.v vVar;
        Object objI;
        Object obj;
        wf.v vVar2;
        Iterator it;
        Iterator it2;
        t4 t4Var;
        e5 e5Var;
        kotlin.jvm.internal.m.f(proofs, "proofs");
        wf.v vVar3 = wf.v.f35062a;
        if (zuVar != null) {
            try {
                if (!kotlin.jvm.internal.m.a((String) zuVar.f15778a, f9.f.h(proofs))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } catch (Throwable th2) {
                th = th2;
                vVar = vVar3;
                objI = n5.i(th);
                if (vf.i.c(objI)) {
                    obj = vVar;
                } else {
                    obj = objI;
                }
                return (Set) obj;
            }
        }
        Collection collectionValues = proofs.values();
        ArrayList arrayList = new ArrayList();
        Iterator it3 = collectionValues.iterator();
        while (it3.hasNext()) {
            s4 s4Var = ((w4) it3.next()).f5157c;
            if (s4Var != null) {
                arrayList.add(s4Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            wf.r.Y(((s4) obj2).f4812d, arrayList2);
        }
        try {
            if (!d.j(arrayList2)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                if (((e5) obj3).f3577d) {
                    arrayList3.add(obj3);
                }
            }
            int i11 = 10;
            ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                arrayList4.add(((e5) obj4).b());
            }
            Set setS0 = wf.m.S0(arrayList4);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size4 = arrayList2.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj5 = arrayList2.get(i13);
                i13++;
                String strB = ((e5) obj5).b();
                Object arrayList5 = linkedHashMap2.get(strB);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(strB, arrayList5);
                }
                ((List) arrayList5).add(obj5);
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (setS0.contains(str)) {
                    ArrayList arrayList6 = new ArrayList(wf.n.T(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList6.add(((e5) it4.next()).c());
                    }
                    List listF0 = wf.m.f0(arrayList6);
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : listF0) {
                        String str2 = (String) obj6;
                        if (!list.isEmpty()) {
                            Iterator it5 = list.iterator();
                            do {
                                if (it5.hasNext()) {
                                    e5Var = (e5) it5.next();
                                    sg.i iVar = y4.f5329a;
                                }
                            } while (y4.c(str2, e5Var.f3576c));
                        }
                        arrayList7.add(obj6);
                    }
                    if (arrayList7.size() != 1) {
                        throw new IllegalArgumentException("Ambiguous or unsatisfied mod-bearing JarJar candidate");
                    }
                    linkedHashMap.put(str, wf.m.E0(arrayList7));
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(wf.a0.j0(proofs.size()));
            Iterator it6 = proofs.entrySet().iterator();
            while (it6.hasNext()) {
                Object next = it6.next();
                Object key = ((Map.Entry) next).getKey();
                Map.Entry entry2 = (Map.Entry) next;
                String str3 = (String) entry2.getKey();
                w4 w4Var = (w4) entry2.getValue();
                s4 s4Var2 = w4Var.f5157c;
                if (s4Var2 != null) {
                    List list2 = s4Var2.f4813e;
                    List list3 = s4Var2.f4810b;
                    Map map = s4Var2.f4809a;
                    List<r4> list4 = s4Var2.f4811c;
                    LinkedHashMap linkedHashMapZ0 = wf.z.z0(map);
                    Iterator it7 = list4.iterator();
                    while (it7.hasNext()) {
                        wf.v vVar4 = vVar3;
                        Iterator it8 = ((r4) it7.next()).f4742b.entrySet().iterator();
                        while (it8.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it8.next();
                            Iterator it9 = it8;
                            Iterator it10 = it6;
                            if (linkedHashMapZ0.put((String) entry3.getKey(), (String) entry3.getValue()) != null) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            it6 = it10;
                            it8 = it9;
                        }
                        vVar3 = vVar4;
                    }
                    vVar2 = vVar3;
                    it = it6;
                    if (kotlin.jvm.internal.m.a(linkedHashMapZ0, w4Var.b())) {
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it11 = list4.iterator();
                        while (it11.hasNext()) {
                            wf.r.Y(((r4) it11.next()).f4743c, arrayList8);
                        }
                        if (kotlin.jvm.internal.m.a(wf.m.A0(arrayList8, list3), w4Var.c())) {
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it12 = list4.iterator();
                            while (it12.hasNext()) {
                                wf.r.Y(((r4) it12.next()).f4744d, arrayList9);
                            }
                            if (kotlin.jvm.internal.m.a(wf.m.A0(arrayList9, list2), w4Var.a())) {
                                if (!list4.isEmpty()) {
                                    Iterator it13 = list4.iterator();
                                    while (it13.hasNext()) {
                                        r4 r4Var = (r4) it13.next();
                                        List list5 = s4Var2.f4812d;
                                        if (!list5.isEmpty()) {
                                            Iterator it14 = list5.iterator();
                                            while (true) {
                                                if (it14.hasNext()) {
                                                    e5 e5Var2 = (e5) it14.next();
                                                    it2 = it13;
                                                    String strB2 = e5Var2.b();
                                                    Iterator it15 = it14;
                                                    e5 e5Var3 = r4Var.f4741a;
                                                    e5 e5Var4 = r4Var.f4741a;
                                                    r4 r4Var2 = r4Var;
                                                    if (!kotlin.jvm.internal.m.a(strB2, e5Var3.b()) || !kotlin.jvm.internal.m.a(e5Var2.c(), e5Var4.c()) || !kotlin.jvm.internal.m.a(e5Var2.f3576c, e5Var4.f3576c) || !kotlin.jvm.internal.m.a(e5Var2.f3578e, e5Var4.f3578e)) {
                                                        it13 = it2;
                                                        it14 = it15;
                                                        r4Var = r4Var2;
                                                    }
                                                }
                                            }
                                            it13 = it2;
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                }
                                LinkedHashMap linkedHashMapZ1 = wf.z.z0(map);
                                Set setKeySet = linkedHashMapZ1.keySet();
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap(l3.j(wf.a0.j0(wf.n.T(setKeySet, 10)), 16));
                                for (Object obj7 : setKeySet) {
                                    linkedHashMap4.put(obj7, "root:" + str3);
                                }
                                LinkedHashMap linkedHashMapZ2 = wf.z.z0(linkedHashMap4);
                                ArrayList arrayListP0 = wf.m.P0(list3);
                                ArrayList arrayListP1 = wf.m.P0(list2);
                                for (r4 r4Var3 : list4) {
                                    e5 e5Var5 = r4Var3.f4741a;
                                    String str4 = e5Var5.f3578e;
                                    Map map2 = r4Var3.f4742b;
                                    if (!map2.isEmpty()) {
                                        if (e5Var5.f3577d && str4 != null) {
                                            Pattern patternCompile = Pattern.compile("[0-9a-f]{128}");
                                            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                            if (patternCompile.matcher(str4).matches()) {
                                                if (kotlin.jvm.internal.m.a(linkedHashMap.get(e5Var5.b()), e5Var5.c())) {
                                                    String str5 = "embedded:" + e5Var5.b() + ':' + e5Var5.c() + ':' + str4;
                                                    for (Map.Entry entry4 : map2.entrySet()) {
                                                        String str6 = (String) entry4.getKey();
                                                        if (linkedHashMapZ1.put(str6, (String) entry4.getValue()) != null) {
                                                            throw new IllegalArgumentException("Duplicate root/embedded mod ID");
                                                        }
                                                        linkedHashMapZ2.put(str6, str5);
                                                    }
                                                    wf.r.Y(r4Var3.f4743c, arrayListP0);
                                                    wf.r.Y(r4Var3.f4744d, arrayListP1);
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                }
                                t4Var = new t4(linkedHashMapZ1, arrayListP0, linkedHashMapZ2, arrayListP1);
                            }
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Map mapB = w4Var.b();
                List listC = w4Var.c();
                Set setKeySet2 = ((LinkedHashMap) w4Var.b()).keySet();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(l3.j(wf.a0.j0(wf.n.T(setKeySet2, i11)), 16));
                for (Object obj8 : setKeySet2) {
                    linkedHashMap5.put(obj8, "root:" + str3);
                }
                t4Var = new t4(mapB, listC, linkedHashMap5, w4Var.a());
                vVar2 = vVar3;
                it = it6;
                linkedHashMap3.put(key, t4Var);
                vVar3 = vVar2;
                it6 = it;
                i11 = 10;
            }
            vVar = vVar3;
            Collection collectionValues2 = linkedHashMap3.values();
            ArrayList arrayList10 = new ArrayList();
            Iterator it16 = collectionValues2.iterator();
            while (it16.hasNext()) {
                wf.r.Y(((t4) it16.next()).f4890a.keySet(), arrayList10);
            }
            for (String str7 : wf.m.S0(arrayList10)) {
                Collection collectionValues3 = linkedHashMap3.values();
                ArrayList arrayList11 = new ArrayList();
                for (Object obj9 : collectionValues3) {
                    if (((t4) obj9).f4890a.containsKey(str7)) {
                        arrayList11.add(obj9);
                    }
                }
                ArrayList arrayList12 = new ArrayList(wf.n.T(arrayList11, 10));
                int size5 = arrayList11.size();
                int i14 = 0;
                while (i14 < size5) {
                    Object obj10 = arrayList11.get(i14);
                    i14++;
                    arrayList12.add((String) wf.z.m0(str7, ((t4) obj10).f4892c));
                }
                if (wf.m.f0(arrayList12).size() == 1) {
                    ArrayList arrayList13 = new ArrayList(wf.n.T(arrayList11, 10));
                    int size6 = arrayList11.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        Object obj11 = arrayList11.get(i15);
                        i15++;
                        arrayList13.add((String) wf.z.m0(str7, ((t4) obj11).f4890a));
                    }
                    if (wf.m.f0(arrayList13).size() == 1) {
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            LinkedHashMap linkedHashMapZ3 = wf.z.z0(linkedHashMap3);
            int size7 = linkedHashMap3.size() + 1;
            for (int i16 = 0; i16 < size7; i16++) {
                Collection collectionValues4 = linkedHashMapZ3.values();
                ArrayList arrayList14 = new ArrayList();
                Iterator it17 = collectionValues4.iterator();
                while (it17.hasNext()) {
                    wf.r.Y(((t4) it17.next()).f4890a.entrySet(), arrayList14);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(l3.j(wf.a0.j0(wf.n.T(arrayList14, 10)), 16));
                int size8 = arrayList14.size();
                int i17 = 0;
                while (i17 < size8) {
                    Object obj12 = arrayList14.get(i17);
                    i17++;
                    Map.Entry entry5 = (Map.Entry) obj12;
                    vf.g gVarQ = t5.q(entry5.getKey(), entry5.getValue());
                    linkedHashMap6.put(gVarQ.a(), gVarQ.b());
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Map.Entry entry6 : linkedHashMapZ3.entrySet()) {
                    t4 t4Var2 = (t4) entry6.getValue();
                    List list6 = t4Var2.f4891b;
                    if (list6 == null || !list6.isEmpty()) {
                        Iterator it18 = list6.iterator();
                        while (true) {
                            if (it18.hasNext()) {
                                x4 x4Var = (x4) it18.next();
                                String str8 = (String) linkedHashMap6.get(x4Var.f5240a);
                                if (str8 != null) {
                                    sg.i iVar2 = y4.f5329a;
                                    if (y4.c(str8, x4Var.f5241b)) {
                                    }
                                }
                            } else {
                                sg.i iVar3 = y4.f5329a;
                                if (!y4.b(t4Var2.f4893d, linkedHashMap6, zuVar)) {
                                }
                            }
                            linkedHashMap7.put(entry6.getKey(), entry6.getValue());
                        }
                    } else {
                        sg.i iVar4 = y4.f5329a;
                        if (!y4.b(t4Var2.f4893d, linkedHashMap6, zuVar)) {
                            linkedHashMap7.put(entry6.getKey(), entry6.getValue());
                        }
                    }
                }
                Set setKeySet3 = linkedHashMap7.keySet();
                if (setKeySet3.isEmpty()) {
                    return linkedHashMapZ3.keySet();
                }
                Iterator it19 = setKeySet3.iterator();
                while (it19.hasNext()) {
                    linkedHashMapZ3.remove((String) it19.next());
                }
            }
            objI = vVar;
            if (vf.i.c(objI)) {
                obj = vVar;
            } else {
                obj = objI;
            }
            return (Set) obj;
        } catch (Throwable th3) {
            th = th3;
            objI = n5.i(th);
        }
    }

    public static final void j(b1.o oVar, n0.f fVar) {
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar2 = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            s1.f.b(fVar2, nVar);
        } else {
            fVar2.b(nVar2);
        }
        while (fVar2.k()) {
            x0.n nVarF = (x0.n) fVar2.m(fVar2.f28283c - 1);
            if ((nVarF.f35304d & 1024) == 0) {
                s1.f.b(fVar2, nVarF);
            } else {
                while (nVarF != null) {
                    if ((nVarF.f35303c & 1024) != 0) {
                        n0.f fVar3 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                b1.o oVar2 = (b1.o) nVarF;
                                if (oVar2.I) {
                                    if (oVar2.z0().f1829a) {
                                        fVar.b(oVar2);
                                    } else {
                                        j(oVar2, fVar);
                                    }
                                }
                            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i4 = 0;
                                for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (fVar3 == null) {
                                                fVar3 = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar3.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar3.b(nVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar3);
                        }
                        break;
                    }
                    nVarF = nVarF.f35306f;
                }
            }
        }
    }

    public static List k(String json) throws JSONException {
        kotlin.jvm.internal.m.f(json, "json");
        if (sg.k.s0(json)) {
            return wf.t.f35060a;
        }
        JSONArray jSONArray = new JSONArray(json);
        int i4 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject = jSONArray.getJSONObject(it.nextInt());
            String string = jSONObject.getString(MediationMetaData.KEY_NAME);
            kotlin.jvm.internal.m.e(string, "getString(...)");
            String string2 = UUID.fromString(jSONObject.getString("uuid")).toString();
            kotlin.jvm.internal.m.e(string2, "toString(...)");
            arrayList.add(new jk(string, string2));
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            arrayList2.add(((jk) obj).f4087a);
        }
        F(arrayList2);
        return arrayList;
    }

    public static final long l(long j, boolean z2, int i4, float f10) {
        int iH = ((z2 || i4 == 2) && m2.a.d(j)) ? m2.a.h(j) : Integer.MAX_VALUE;
        if (m2.a.j(j) != iH) {
            iH = l3.n(d0.z0.m(f10), m2.a.j(j), iH);
        }
        return v.b(iH, m2.a.g(j), 5);
    }

    public static final b1.o m(n0.f fVar, c1.d dVar, int i4) {
        c1.d dVarF;
        if (i4 == 3) {
            dVarF = dVar.f(dVar.d() + 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else if (i4 == 4) {
            dVarF = dVar.f(-(dVar.d() + 1), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else if (i4 == 5) {
            dVarF = dVar.f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, dVar.c() + 1);
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            dVarF = dVar.f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -(dVar.c() + 1));
        }
        int i10 = fVar.f28283c;
        b1.o oVar = null;
        if (i10 > 0) {
            Object[] objArr = fVar.f28281a;
            int i11 = 0;
            do {
                b1.o oVar2 = (b1.o) objArr[i11];
                if (l3.E(oVar2)) {
                    c1.d dVarW = l3.w(oVar2);
                    if (u(i4, dVarW, dVar) && (!u(i4, dVarF, dVar) || g(dVar, dVarW, dVarF, i4) || (!g(dVar, dVarF, dVarW, i4) && v(i4, dVar, dVarW) < v(i4, dVar, dVarF)))) {
                        oVar = oVar2;
                        dVarF = dVarW;
                    }
                }
                i11++;
            } while (i11 < i10);
        }
        return oVar;
    }

    public static final boolean n(b1.o oVar, int i4, kg.c cVar) {
        c1.d dVar;
        n0.f fVar = new n0.f(new b1.o[16]);
        j(oVar, fVar);
        if (fVar.f28283c <= 1) {
            b1.o oVar2 = (b1.o) (fVar.j() ? null : fVar.f28281a[0]);
            if (oVar2 != null) {
                return ((Boolean) cVar.invoke(oVar2)).booleanValue();
            }
        } else {
            if (i4 == 7) {
                i4 = 4;
            }
            if (i4 == 4 || i4 == 6) {
                c1.d dVarW = l3.w(oVar);
                float f10 = dVarW.f2942a;
                float f11 = dVarW.f2943b;
                dVar = new c1.d(f10, f11, f10, f11);
            } else {
                if (i4 != 3 && i4 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                c1.d dVarW2 = l3.w(oVar);
                float f12 = dVarW2.f2944c;
                float f13 = dVarW2.f2945d;
                dVar = new c1.d(f12, f13, f12, f13);
            }
            b1.o oVarM = m(fVar, dVar, i4);
            if (oVarM != null) {
                return ((Boolean) cVar.invoke(oVarM)).booleanValue();
            }
        }
        return false;
    }

    public static final long o(int i4, int i10) {
        int iMin;
        int iMin2 = Math.min(i4, 262142);
        if (iMin2 < 8191) {
            iMin = Math.min(i10, 262142);
        } else if (iMin2 < 32767) {
            iMin = Math.min(i10, 65534);
        } else {
            iMin = iMin2 < 65535 ? Math.min(i10, 32766) : Math.min(i10, 8190);
        }
        return kj.d.j(iMin2, iMin);
    }

    public static final boolean p(b1.o oVar, b1.o oVar2, int i4, b1.e eVar) {
        if (C(oVar, oVar2, i4, eVar)) {
            return true;
        }
        Boolean bool = (Boolean) c1.p(oVar, i4, new b1.r(oVar, oVar2, i4, eVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final h1.f q() {
        h1.f fVar = f4032c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(16.0f, 11.0f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.99f, -1.34f, 2.99f, -3.0f);
        gVarG.k(17.66f, 5.0f, 16.0f, 5.0f);
        gVarG.e(-1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.0f, 1.34f, -3.0f, 3.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.c();
        gVarG.j(8.0f, 11.0f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.99f, -1.34f, 2.99f, -3.0f);
        gVarG.k(9.66f, 5.0f, 8.0f, 5.0f);
        gVarG.d(6.34f, 5.0f, 5.0f, 6.34f, 5.0f, 8.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.c();
        gVarG.j(8.0f, 13.0f);
        gVarG.e(-2.33f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -7.0f, 1.17f, -7.0f, 3.5f);
        gVarG.h(1.0f, 19.0f);
        gVarG.g(14.0f);
        gVarG.o(-2.5f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        gVarG.c();
        gVarG.j(16.0f, 13.0f);
        gVarG.e(-0.29f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.62f, 0.02f, -0.97f, 0.05f);
        gVarG.e(1.16f, 0.84f, 1.97f, 1.97f, 1.97f, 3.45f);
        gVarG.h(17.0f, 19.0f);
        gVarG.g(6.0f);
        gVarG.o(-2.5f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4032c = fVarB;
        return fVarB;
    }

    public static final h1.f r() {
        h1.f fVar = f4034e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(12.0f, 17.27f);
        gVar.h(18.18f, 21.0f);
        gVar.i(-1.64f, -7.03f);
        gVar.h(22.0f, 9.24f);
        gVar.i(-7.19f, -0.61f);
        gVar.h(12.0f, 2.0f);
        gVar.h(9.19f, 8.63f);
        gVar.h(2.0f, 9.24f);
        gVar.i(5.46f, 4.73f);
        gVar.h(5.82f, 21.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4034e = fVarB;
        return fVarB;
    }

    public static void s(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static void t(final Context context) {
        final boolean z2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (n5.r(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            z2 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT < 29) {
            Tasks.forResult(null);
            return;
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        new Runnable() { // from class: ic.s
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                try {
                    if (!(Binder.getCallingUid() == context2.getApplicationInfo().uid)) {
                        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context2.getPackageName());
                        return;
                    }
                    SharedPreferences.Editor editorEdit = n5.r(context2).edit();
                    editorEdit.putBoolean("proxy_notification_initialized", true);
                    editorEdit.apply();
                    NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                    if (z2) {
                        notificationManager.setNotificationDelegate("com.google.android.gms");
                    } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                        notificationManager.setNotificationDelegate(null);
                    }
                } finally {
                    taskCompletionSource2.trySetResult(null);
                }
            }
        }.run();
        taskCompletionSource.getTask();
    }

    public static final boolean u(int i4, c1.d dVar, c1.d dVar2) {
        float f10 = dVar.f2943b;
        float f11 = dVar.f2945d;
        float f12 = dVar.f2942a;
        float f13 = dVar.f2944c;
        float f14 = dVar2.f2943b;
        float f15 = dVar2.f2945d;
        float f16 = dVar2.f2942a;
        float f17 = dVar2.f2944c;
        if (i4 == 3) {
            return (f17 > f13 || f16 >= f13) && f16 > f12;
        }
        if (i4 == 4) {
            return (f16 < f12 || f17 <= f12) && f17 < f13;
        }
        if (i4 == 5) {
            return (f15 > f11 || f14 >= f11) && f14 > f10;
        }
        if (i4 == 6) {
            return (f14 < f10 || f15 <= f10) && f15 < f11;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final long v(int i4, c1.d dVar, c1.d dVar2) {
        float f10;
        float f11;
        float fC;
        float f12 = dVar.f2943b;
        float f13 = dVar.f2942a;
        float f14 = dVar2.f2943b;
        float f15 = dVar2.f2942a;
        if (i4 == 3) {
            f10 = f13 - dVar2.f2944c;
        } else if (i4 == 4) {
            f10 = f15 - dVar.f2944c;
        } else if (i4 == 5) {
            f10 = f12 - dVar2.f2945d;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = f14 - dVar.f2945d;
        }
        long jAbs = (long) Math.abs(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10));
        if (i4 == 3 || i4 == 4) {
            float fC2 = dVar.c();
            float f16 = 2;
            f11 = (fC2 / f16) + f12;
            fC = (dVar2.c() / f16) + f14;
        } else {
            if (i4 != 5 && i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fD = dVar.d();
            float f17 = 2;
            f11 = (fD / f17) + f13;
            fC = (dVar2.d() / f17) + f15;
        }
        long jAbs2 = (long) Math.abs(f11 - fC);
        return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
    }

    public static boolean w() {
        if (Build.VERSION.SDK_INT >= 29) {
            return m5.a.c();
        }
        try {
            if (f4036g == null) {
                f4035f = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4036g = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f4036g.invoke(null, Long.valueOf(f4035f))).booleanValue();
        } catch (Exception e10) {
            s("isTagEnabled", e10);
            return false;
        }
    }

    public static boolean x(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static vf.d y(vf.e eVar, kg.a aVar) {
        vf.p pVar = vf.p.f34458a;
        int iOrdinal = eVar.ordinal();
        if (iOrdinal == 0) {
            return new vf.k(aVar);
        }
        if (iOrdinal == 1) {
            vf.j jVar = new vf.j();
            jVar.f34450a = aVar;
            jVar.f34451b = pVar;
            return jVar;
        }
        if (iOrdinal != 2) {
            throw new bb.m(false);
        }
        vf.s sVar = new vf.s();
        sVar.f34460a = aVar;
        sVar.f34461b = pVar;
        return sVar;
    }

    public static vf.k z(kg.a initializer) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        return new vf.k(initializer);
    }
}
