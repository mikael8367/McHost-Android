package we;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import androidx.room.p0;
import cf.jc;
import cf.l3;
import cf.n5;
import cf.n6;
import cf.nj;
import cf.pj;
import cf.q7;
import cf.t5;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.play_billing.a5;
import com.google.android.gms.internal.play_billing.b5;
import com.google.android.gms.internal.play_billing.c5;
import com.google.android.gms.internal.play_billing.d5;
import com.google.android.gms.internal.play_billing.e5;
import com.google.android.gms.internal.play_billing.i2;
import com.google.android.gms.internal.play_billing.z4;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import d0.s;
import d1.u;
import h1.a0;
import h1.i0;
import h1.n;
import j0.b0;
import j0.s4;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import l0.a1;
import l0.e1;
import l0.i1;
import l0.o0;
import l0.p;
import l0.t0;
import org.json.JSONObject;
import q1.v0;
import s.t;
import s1.q;
import t.d1;
import t.y0;
import v0.r;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f34984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f34985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f34986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f34987e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34988a;

    public /* synthetic */ c(int i4) {
        this.f34988a = i4;
    }

    public static final void a(Integer num, o oVar, kg.c cVar, x0.g gVar, String str, kg.c cVar2, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        x0.g gVar2;
        kg.c cVar3;
        oVar2.X(2132720749);
        int i10 = i4 | (oVar2.g(num) ? 4 : 2) | (oVar2.g(oVar) ? 32 : 16) | (oVar2.i(cVar) ? 256 : 128) | 3072 | (oVar2.g(str) ? 16384 : 8192) | 196608;
        if ((2995931 & i10) == 599186 && oVar2.E()) {
            oVar2.Q();
            gVar2 = gVar;
            cVar3 = cVar2;
        } else {
            x0.g gVar3 = x0.b.f35284a;
            s.c cVar4 = s.c.f31689b;
            b(t.c.r(num, str, oVar2, (i10 & 14) | ((i10 >> 9) & 112)), oVar, cVar, gVar3, cVar4, aVar, oVar2, (i10 & 8176) | 221184);
            gVar2 = gVar3;
            cVar3 = cVar4;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s.d(num, oVar, cVar, gVar2, str, cVar3, aVar, i4);
        }
    }

    public static final void b(y0 y0Var, o oVar, kg.c cVar, x0.g gVar, kg.c cVar2, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        boolean z2;
        oVar2.X(-114689412);
        int i10 = (i4 & 14) == 0 ? (oVar2.g(y0Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 112) == 0) {
            i10 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar2.i(cVar) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar2.g(gVar) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i10 |= oVar2.i(cVar2) ? 16384 : 8192;
        }
        t0.a aVar2 = aVar;
        if ((458752 & i4) == 0) {
            i10 |= oVar2.i(aVar2) ? 131072 : 65536;
        }
        if ((i10 & 374491) == 74898 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(1157296644);
            boolean zG = oVar2.g(y0Var);
            Object objM = oVar2.M();
            Object obj = l0.k.f26310a;
            if (zG || objM == obj) {
                objM = new s.l(y0Var, gVar);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            s.l lVar = (s.l) objM;
            oVar2.W(1157296644);
            boolean zG2 = oVar2.g(y0Var);
            Object objM2 = oVar2.M();
            Object obj2 = objM2;
            if (zG2 || objM2 == obj) {
                Object[] objArr = {y0Var.b()};
                r rVar = new r();
                rVar.addAll(wf.l.U(objArr));
                oVar2.i0(rVar);
                obj2 = rVar;
            }
            oVar2.s(false);
            r rVar2 = (r) obj2;
            oVar2.W(1157296644);
            boolean zG3 = oVar2.g(y0Var);
            Object objM3 = oVar2.M();
            if (zG3 || objM3 == obj) {
                objM3 = new LinkedHashMap();
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            Map map = (Map) objM3;
            Object objB = y0Var.b();
            a1 a1Var = y0Var.f32481c;
            if (!rVar2.contains(objB)) {
                rVar2.clear();
                rVar2.add(y0Var.b());
            }
            if (kotlin.jvm.internal.m.a(y0Var.b(), a1Var.getValue())) {
                if (rVar2.size() != 1 || !kotlin.jvm.internal.m.a(rVar2.get(0), y0Var.b())) {
                    rVar2.clear();
                    rVar2.add(y0Var.b());
                }
                if (map.size() != 1 || map.containsKey(y0Var.b())) {
                    map.clear();
                }
                lVar.f31730b = gVar;
            }
            if (!kotlin.jvm.internal.m.a(y0Var.b(), a1Var.getValue()) && !rVar2.contains(a1Var.getValue())) {
                ListIterator listIterator = rVar2.listIterator();
                int i11 = 0;
                while (true) {
                    q qVar = (q) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!qVar.hasNext()) {
                        i11 = -1;
                        break;
                    } else {
                        if (kotlin.jvm.internal.m.a(cVar2.invoke(qVar.next()), cVar2.invoke(a1Var.getValue()))) {
                            break;
                        }
                        i11++;
                        listIterator = listIterator2;
                    }
                }
                if (i11 == -1) {
                    rVar2.add(a1Var.getValue());
                } else {
                    rVar2.set(i11, a1Var.getValue());
                }
            }
            if (!map.containsKey(a1Var.getValue()) || !map.containsKey(y0Var.b())) {
                map.clear();
                int size = rVar2.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj3 = obj;
                    s.l lVar2 = lVar;
                    Object obj4 = rVar2.get(i12);
                    map.put(obj4, t0.f.b(oVar2, 885640742, new b0(y0Var, obj4, cVar, lVar2, rVar2, aVar2)));
                    i12++;
                    aVar2 = aVar;
                    lVar = lVar2;
                    obj = obj3;
                }
            }
            Object obj5 = obj;
            s.l lVar3 = lVar;
            Object objC = y0Var.c();
            oVar2.W(511388516);
            boolean zG4 = oVar2.g(objC) | oVar2.g(lVar3);
            Object objM4 = oVar2.M();
            if (zG4 || objM4 == obj5) {
                objM4 = (t) cVar.invoke(lVar3);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            t tVar = (t) objM4;
            y0 y0Var2 = lVar3.f31729a;
            oVar2.W(93755870);
            oVar2.W(1157296644);
            boolean zG5 = oVar2.g(lVar3);
            Object objM5 = oVar2.M();
            if (zG5 || objM5 == obj5) {
                objM5 = p.M(Boolean.FALSE, o0.f26392e);
                oVar2.i0(objM5);
            }
            oVar2.s(false);
            t0 t0Var = (t0) objM5;
            t0 t0VarR = p.R(tVar.f31763d, oVar2);
            if (kotlin.jvm.internal.m.a(y0Var2.b(), y0Var2.f32481c.getValue())) {
                t0Var.setValue(Boolean.FALSE);
            } else if (t0VarR.getValue() != null) {
                t0Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
            o oVar3 = x0.l.f35300a;
            if (zBooleanValue) {
                t.t0 t0VarI = t.c.i(lVar3.f31729a, d1.f32368h, null, oVar2, 2);
                oVar2.W(1157296644);
                boolean zG6 = oVar2.g(t0VarI);
                Object objM6 = oVar2.M();
                if (zG6 || objM6 == obj5) {
                    objM6 = p0.e(oVar3).j(new s.k(lVar3, t0VarI, t0VarR));
                    oVar2.i0(objM6);
                }
                z2 = false;
                oVar2.s(false);
                oVar3 = (o) objM6;
            } else {
                z2 = false;
            }
            oVar2.s(z2);
            o oVarJ = oVar.j(oVar3);
            oVar2.W(-492369756);
            Object objM7 = oVar2.M();
            if (objM7 == obj5) {
                objM7 = new s.h(lVar3);
                oVar2.i0(objM7);
            }
            oVar2.s(z2);
            s.h hVar = (s.h) objM7;
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            kg.a aVar3 = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarJ);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(aVar3);
            } else {
                oVar2.l0();
            }
            p.V(hVar, s1.j.f31847f, oVar2);
            p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar2 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar2);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            oVar2.W(-441506448);
            int size2 = rVar2.size();
            for (int i14 = 0; i14 < size2; i14++) {
                Object obj6 = rVar2.get(i14);
                oVar2.U(-1739558576, cVar2.invoke(obj6));
                kg.e eVar = (kg.e) map.get(obj6);
                if (eVar != null) {
                    eVar.invoke(oVar2, 0);
                }
                oVar2.s(false);
            }
            l.c.w(oVar2, false, false, true, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s4(y0Var, oVar, cVar, gVar, cVar2, aVar, i4);
        }
    }

    public static final void c(l0.o oVar, o oVar2) throws Throwable {
        oVar.W(-72882467);
        x.m mVar = x.m.f35221c;
        oVar.W(544976794);
        int i4 = oVar.P;
        o oVarC = x0.a.c(oVar, oVar2);
        e1 e1VarO = oVar.o();
        s1.k.f31854y.getClass();
        s1.i iVar = s1.j.f31843b;
        oVar.W(1405779621);
        oVar.Z();
        if (oVar.O) {
            oVar.n(new d0.r(6, iVar));
        } else {
            oVar.l0();
        }
        p.V(mVar, s1.j.f31847f, oVar);
        p.V(e1VarO, s1.j.f31846e, oVar);
        p.V(oVarC, s1.j.f31845d, oVar);
        s1.h hVar = s1.j.f31848g;
        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
            l.c.r(i4, oVar, i4, hVar);
        }
        l.c.w(oVar, true, false, false, false);
    }

    public static String d(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static void f(h5.d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i4 = 0;
        while (i4 < length) {
            Object obj = objArr[i4];
            i4++;
            if (obj == null) {
                dVar.f(i4);
            } else if (obj instanceof byte[]) {
                dVar.H(i4, (byte[]) obj);
            } else if (obj instanceof Float) {
                dVar.b(i4, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dVar.b(i4, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                dVar.e(i4, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                dVar.e(i4, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                dVar.e(i4, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                dVar.e(i4, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                dVar.o(i4, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i4 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                dVar.e(i4, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static Object g(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(c.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final h1.f h() {
        h1.f fVar = f34987e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.RestartAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = i0.f23008a;
        long j = u.f19344b;
        d1.o0 o0Var = new d1.o0(j);
        h1.g gVar = new h1.g(0);
        gVar.j(12.0f, 5.0f);
        gVar.n(2.0f);
        gVar.h(8.0f, 6.0f);
        gVar.i(4.0f, 4.0f);
        gVar.n(7.0f);
        gVar.e(3.31f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.0f, 2.69f, 6.0f, 6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.97f, -2.17f, 5.43f, -5.0f, 5.91f);
        gVar.o(2.02f);
        gVar.e(3.95f, -0.49f, 7.0f, -3.85f, 7.0f, -7.93f);
        gVar.d(20.0f, 8.58f, 16.42f, 5.0f, 12.0f, 5.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        d1.o0 o0Var2 = new d1.o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(6.0f, 13.0f));
        arrayList.add(new h1.t(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.65f, 0.67f, -3.15f, 1.76f, -4.24f));
        arrayList.add(new n(6.34f, 7.34f));
        arrayList.add(new h1.l(4.9f, 8.79f, 4.0f, 10.79f, 4.0f, 13.0f));
        arrayList.add(new h1.t(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.08f, 3.05f, 7.44f, 7.0f, 7.93f));
        arrayList.add(new a0(-2.02f));
        arrayList.add(new h1.l(8.17f, 18.43f, 6.0f, 15.97f, 6.0f, 13.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var2);
        f34987e = fVarF;
        return fVarF;
    }

    public static String j(File file, n6 n6Var, String abi) throws IOException {
        File[] fileArrListFiles;
        int length;
        Object objI;
        String str;
        kotlin.jvm.internal.m.f(abi, "abi");
        if (abi.equals("arm64-v8a") && n6Var.j == q7.f4674c && kotlin.jvm.internal.m.a(n6Var.f4404i, "26.2")) {
            Pattern patternCompile = Pattern.compile("0\\.19\\.[0-9]+");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            String str2 = n6Var.f4405k;
            if (str2 == null) {
                str2 = "";
            }
            if (patternCompile.matcher(str2).matches()) {
                File file2 = new File(file, "mods");
                if (file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles(new jc(0))) != null && 1 <= (length = fileArrListFiles.length) && length < 9) {
                    int i4 = 0;
                    for (File file3 : fileArrListFiles) {
                        if (file3.isFile() && !Files.isSymbolicLink(file3.toPath()) && kotlin.jvm.internal.m.a(file3.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                            long length2 = file3.length();
                            if (1 <= length2 && length2 < 16777217 && a4.a.y(file3, "SHA-512", "6047d2c1ffade4573bcd458b0ef6cbab53c576de5f9e1eb032548725c3d01e1bd24679b78ce7c4ca69e3b57609adbbc05219cf1d8a4cb982c2e3dbfa55b7d94d")) {
                                i4++;
                            }
                        }
                    }
                    if (i4 == 1) {
                        File file4 = new File(file, "config");
                        if (Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (!file4.mkdirs() && !file4.isDirectory()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        File file5 = new File(file4, "entity_collision_optimizer.json");
                        if (Files.isSymbolicLink(file5.toPath()) || !kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file4.getCanonicalFile())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (file5.exists() && (!file5.isFile() || file5.length() > 65536)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        String strA = file5.exists() ? hg.l.A(file5) : "{\"enableEntityCollision\":true,\"gridSize\":1,\"vanillaOrder\":true}";
                        try {
                            byte[] bytes = strA.getBytes(sg.a.f32172a);
                            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            int length3 = bytes.length;
                            if (1 > length3 || length3 >= 65537) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            JSONObject jSONObject = new JSONObject(strA);
                            if (!(jSONObject.get("enableEntityCollision") instanceof Boolean) || !(jSONObject.get("vanillaOrder") instanceof Boolean)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            Object obj = jSONObject.get("gridSize");
                            Number number = obj instanceof Number ? (Number) obj : null;
                            if (number != null) {
                                if (number.doubleValue() == number.longValue()) {
                                    long jLongValue = number.longValue();
                                    if (1 <= jLongValue && jLongValue < 2147483648L) {
                                        if (jSONObject.getBoolean("enableEntityCollision")) {
                                            objI = jSONObject.put("enableEntityCollision", false).toString();
                                            if (objI instanceof vf.h) {
                                                objI = null;
                                            }
                                            str = (String) objI;
                                        } else {
                                            str = strA;
                                        }
                                    }
                                }
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            str = null;
                            if (str != null) {
                                if (str.equals(strA)) {
                                    return "ENTITY_COLLISION_VANILLA: Optional native collision optimization uses standard Minecraft collisions on Android.";
                                }
                                Path pathCreateTempFile = Files.createTempFile(file4.toPath(), ".mchost-collision-", ".tmp", new FileAttribute[0]);
                                try {
                                    File file6 = pathCreateTempFile.toFile();
                                    kotlin.jvm.internal.m.e(file6, "toFile(...)");
                                    hg.l.H(file6, str);
                                    Files.move(pathCreateTempFile, file5.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                    return "ENTITY_COLLISION_VANILLA: Optional native collision optimization uses standard Minecraft collisions on Android.";
                                } finally {
                                    Files.deleteIfExists(pathCreateTempFile);
                                }
                            }
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final Object k(Object[] objArr, u0.m mVar, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        Object[] objArr2;
        Object objB;
        oVar.W(441892779);
        if ((i4 & 2) != 0) {
            mVar = u0.n.f33227a;
        }
        u0.m mVar2 = mVar;
        int i10 = oVar.P;
        l3.i(36);
        String string = Integer.toString(i10, 36);
        kotlin.jvm.internal.m.e(string, "toString(this, checkRadix(radix))");
        kotlin.jvm.internal.m.d(mVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        u0.j jVar = (u0.j) oVar.l(u0.l.f33224a);
        oVar.W(-492369756);
        Object objM = oVar.M();
        if (objM == l0.k.f26310a) {
            Object objD = (jVar == null || (objB = jVar.b(string)) == null) ? null : mVar2.d(objB);
            if (objD == null) {
                objD = aVar.invoke();
            }
            objArr2 = objArr;
            u0.b bVar = new u0.b(mVar2, jVar, string, objD, objArr2);
            oVar.i0(bVar);
            objM = bVar;
        } else {
            objArr2 = objArr;
        }
        oVar.s(false);
        u0.b bVar2 = (u0.b) objM;
        Object objInvoke = Arrays.equals(objArr2, bVar2.f33203e) ? bVar2.f33202d : null;
        if (objInvoke == null) {
            objInvoke = aVar.invoke();
        }
        Object obj = objInvoke;
        p.j(new u0.a(bVar2, mVar2, jVar, string, obj, objArr2), oVar);
        oVar.s(false);
        return obj;
    }

    public static final t0 l(Object[] objArr, u0.m mVar, kg.a aVar, l0.o oVar) throws Throwable {
        oVar.W(-202053668);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        s sVar = new s(mVar, 16);
        u.c cVar = new u.c(mVar, 5);
        u0.m mVar2 = u0.n.f33227a;
        t0 t0Var = (t0) k(objArrCopyOf, new u0.m(sVar, cVar), aVar, oVar, 0);
        oVar.s(false);
        return t0Var;
    }

    public static List m(List list) {
        if (list instanceof la.g) {
            return ((la.g) list).m();
        }
        if (list instanceof la.o) {
            return ((la.o) list).f26580a;
        }
        return list instanceof RandomAccess ? new la.m(list) : new la.o(list);
    }

    public static Intent n(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    public static final Bundle o(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_SERVER_CLIENT_ID", str);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_NONCE", null);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FILTER_BY_AUTHORIZED_ACCOUNTS", false);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_LINKED_SERVICE_ID", null);
        bundle.putStringArrayList("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN_DEPOSITION_SCOPES", null);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_REQUEST_VERIFIED_PHONE_NUMBER", false);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.BUNDLE_KEY_AUTO_SELECT_ENABLED", false);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", null);
        return bundle;
    }

    public static d5 p(b5 b5Var) {
        a5 a5Var = new a5();
        a5Var.f17887c = new e5();
        d5 d5Var = new d5(a5Var);
        a5Var.f17886b = d5Var;
        a5Var.f17885a = b5Var.getClass();
        try {
            a5Var.f17885a = b5Var.zza(a5Var);
            return d5Var;
        } catch (Exception e10) {
            i2 i2Var = new i2(e10);
            pj pjVar = z4.f18171f;
            c5 c5Var = d5Var.f17974b;
            if (pjVar.z(c5Var, null, i2Var)) {
                z4.c(c5Var);
            }
            return d5Var;
        }
    }

    public static Object q(Context context, Callable callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            a8.m.d("Unexpected exception.", th2);
            dv.a(context).b("StrictModeUtil.runWithLaxStrictMode", th2);
            return null;
        }
    }

    public static Intent r(String str, String str2, String str3, HashMap map) {
        Intent intent = new Intent("android.intent.action.VIEW", s(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    public static Uri s(String str, String str2, HashMap map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            if (!str3.equals("id") && !str3.equals("referrer")) {
                builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
            }
        }
        return builderAppendQueryParameter.build();
    }

    public final void e(g5.c cVar, Object obj) {
        switch (this.f34988a) {
            case 0:
                b bVar = (b) obj;
                String str = bVar.f34971a;
                String str2 = bVar.f34972b;
                if (str == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str);
                }
                if (str2 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str2);
                }
                String str3 = bVar.f34973c;
                if (str3 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str3);
                }
                String str4 = bVar.f34974d;
                if (str4 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str4);
                }
                String str5 = bVar.f34975e;
                if (str5 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str5);
                }
                String str6 = bVar.f34976f;
                if (str6 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str6);
                }
                String str7 = bVar.f34977g;
                if (str7 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str7);
                }
                String str8 = bVar.f34978h;
                if (str8 == null) {
                    cVar.f(8);
                } else {
                    cVar.x(8, str8);
                }
                String str9 = bVar.f34979i;
                if (str9 == null) {
                    cVar.f(9);
                } else {
                    cVar.x(9, str9);
                }
                String str10 = bVar.j;
                if (str10 == null) {
                    cVar.f(10);
                } else {
                    cVar.x(10, str10);
                }
                String str11 = bVar.f34980k;
                if (str11 == null) {
                    cVar.f(11);
                } else {
                    cVar.x(11, str11);
                }
                String str12 = bVar.f34981l;
                if (str12 == null) {
                    cVar.f(12);
                } else {
                    cVar.x(12, str12);
                }
                String str13 = bVar.f34982m;
                if (str13 == null) {
                    cVar.f(13);
                } else {
                    cVar.x(13, str13);
                }
                cVar.e(14, bVar.f34983n);
                String str14 = bVar.f34971a;
                if (str14 == null) {
                    cVar.f(15);
                } else {
                    cVar.x(15, str14);
                }
                if (str2 != null) {
                    cVar.x(16, str2);
                } else {
                    cVar.f(16);
                }
                break;
            case 1:
                e eVar = (e) obj;
                String str15 = eVar.f34995a;
                if (str15 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str15);
                }
                cVar.e(2, eVar.f34996b);
                cVar.e(3, eVar.f34997c);
                String str16 = eVar.f34995a;
                if (str16 != null) {
                    cVar.x(4, str16);
                } else {
                    cVar.f(4);
                }
                break;
            case 2:
                f fVar = (f) obj;
                String str17 = fVar.f34998a;
                if (str17 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str17);
                }
                String str18 = fVar.f34999b;
                if (str18 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str18);
                }
                cVar.e(3, fVar.f35000c ? 1L : 0L);
                String str19 = fVar.f34998a;
                if (str19 != null) {
                    cVar.x(4, str19);
                } else {
                    cVar.f(4);
                }
                break;
            case 3:
                String str20 = ((xe.g) obj).f35954a;
                if (str20 != null) {
                    cVar.x(1, str20);
                } else {
                    cVar.f(1);
                }
                break;
            case 4:
                xe.g gVar = (xe.g) obj;
                String str21 = gVar.f35954a;
                if (str21 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str21);
                }
                String str22 = gVar.f35955b;
                if (str22 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str22);
                }
                cVar.e(3, gVar.f35956c);
                cVar.e(4, gVar.f35957d);
                xe.k value = gVar.f35958e;
                kotlin.jvm.internal.m.f(value, "value");
                String strName = value.name();
                if (strName == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, strName);
                }
                cVar.e(6, gVar.f35959f);
                cVar.e(7, gVar.f35960g);
                cVar.e(8, gVar.f35961h);
                cVar.e(9, gVar.f35962i);
                cVar.e(10, gVar.j);
                String str23 = gVar.f35963k;
                if (str23 == null) {
                    cVar.f(11);
                } else {
                    cVar.x(11, str23);
                }
                String str24 = gVar.f35964l;
                if (str24 == null) {
                    cVar.f(12);
                } else {
                    cVar.x(12, str24);
                }
                String str25 = gVar.f35965m;
                if (str25 == null) {
                    cVar.f(13);
                } else {
                    cVar.x(13, str25);
                }
                cVar.e(14, gVar.f35966n ? 1L : 0L);
                cVar.e(15, gVar.f35967o ? 1L : 0L);
                String str26 = gVar.f35968p;
                if (str26 == null) {
                    cVar.f(16);
                } else {
                    cVar.x(16, str26);
                }
                cVar.e(17, gVar.f35969q ? 1L : 0L);
                cVar.e(18, gVar.f35970r);
                cVar.e(19, gVar.f35971s);
                String str27 = gVar.f35972t;
                if (str27 == null) {
                    cVar.f(20);
                } else {
                    cVar.x(20, str27);
                }
                String str28 = gVar.f35973u;
                if (str28 == null) {
                    cVar.f(21);
                } else {
                    cVar.x(21, str28);
                }
                cVar.e(22, gVar.f35974v ? 1L : 0L);
                String str29 = gVar.f35975w;
                if (str29 == null) {
                    cVar.f(23);
                } else {
                    cVar.x(23, str29);
                }
                String str30 = gVar.f35976x;
                if (str30 == null) {
                    cVar.f(24);
                } else {
                    cVar.x(24, str30);
                }
                cVar.e(25, gVar.f35977y ? 1L : 0L);
                String str31 = gVar.f35978z;
                if (str31 == null) {
                    cVar.f(26);
                } else {
                    cVar.x(26, str31);
                }
                Integer num = gVar.A;
                if (num == null) {
                    cVar.f(27);
                } else {
                    cVar.e(27, num.intValue());
                }
                String str32 = gVar.B;
                if (str32 == null) {
                    cVar.f(28);
                } else {
                    cVar.x(28, str32);
                }
                Integer num2 = gVar.C;
                if (num2 == null) {
                    cVar.f(29);
                } else {
                    cVar.e(29, num2.intValue());
                }
                String str33 = gVar.D;
                if (str33 == null) {
                    cVar.f(30);
                } else {
                    cVar.x(30, str33);
                }
                String str34 = gVar.E;
                if (str34 == null) {
                    cVar.f(31);
                } else {
                    cVar.x(31, str34);
                }
                String str35 = gVar.F;
                if (str35 == null) {
                    cVar.f(32);
                } else {
                    cVar.x(32, str35);
                }
                String str36 = gVar.G;
                if (str36 == null) {
                    cVar.f(33);
                } else {
                    cVar.x(33, str36);
                }
                String str37 = gVar.H;
                if (str37 == null) {
                    cVar.f(34);
                } else {
                    cVar.x(34, str37);
                }
                String str38 = gVar.I;
                if (str38 == null) {
                    cVar.f(35);
                } else {
                    cVar.x(35, str38);
                }
                String str39 = gVar.J;
                if (str39 == null) {
                    cVar.f(36);
                } else {
                    cVar.x(36, str39);
                }
                String str40 = gVar.K;
                if (str40 == null) {
                    cVar.f(37);
                } else {
                    cVar.x(37, str40);
                }
                String str41 = gVar.L;
                if (str41 == null) {
                    cVar.f(38);
                } else {
                    cVar.x(38, str41);
                }
                String str42 = gVar.f35954a;
                if (str42 != null) {
                    cVar.x(39, str42);
                } else {
                    cVar.f(39);
                }
                break;
            default:
                ze.l lVar = (ze.l) obj;
                String str43 = lVar.f37347a;
                if (str43 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str43);
                }
                String str44 = lVar.f37348b;
                if (str44 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str44);
                }
                String str45 = lVar.f37349c;
                if (str45 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str45);
                }
                cVar.e(4, lVar.f37350d);
                String str46 = lVar.f37351e;
                if (str46 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str46);
                }
                String str47 = lVar.f37352f;
                if (str47 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str47);
                }
                String str48 = lVar.f37353g;
                if (str48 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str48);
                }
                String str49 = lVar.f37354h;
                if (str49 == null) {
                    cVar.f(8);
                } else {
                    cVar.x(8, str49);
                }
                String str50 = lVar.f37355i;
                if (str50 == null) {
                    cVar.f(9);
                } else {
                    cVar.x(9, str50);
                }
                cVar.e(10, lVar.j);
                String str51 = lVar.f37347a;
                if (str51 != null) {
                    cVar.x(11, str51);
                } else {
                    cVar.f(11);
                }
                break;
        }
    }

    public void i(g5.a connection, Object obj) {
        String str;
        kotlin.jvm.internal.m.f(connection, "connection");
        if (obj == null) {
            return;
        }
        switch (this.f34988a) {
            case 0:
                str = "UPDATE `managed_plugins` SET `serverId` = ?,`projectId` = ?,`versionId` = ?,`name` = ?,`fileName` = ?,`sha512` = ?,`metadata` = ?,`source` = ?,`projectSlug` = ?,`versionNumber` = ?,`installedFilePath` = ?,`minecraftVersion` = ?,`platform` = ?,`installedAt` = ? WHERE `serverId` = ? AND `projectId` = ?";
                break;
            case 1:
                str = "UPDATE `plugin_state` SET `serverId` = ?,`revision` = ?,`appliedRevision` = ? WHERE `serverId` = ?";
                break;
            case 2:
                str = "UPDATE `plugin_transactions` SET `serverId` = ?,`payload` = ?,`committed` = ? WHERE `serverId` = ?";
                break;
            case 3:
                str = "DELETE FROM `servers` WHERE `id` = ?";
                break;
            case 4:
                str = "UPDATE OR ABORT `servers` SET `id` = ?,`name` = ?,`slotOrder` = ?,`displayOrder` = ?,`type` = ?,`port` = ?,`memoryMb` = ?,`viewDistance` = ?,`simulationDistance` = ?,`maxPlayers` = ?,`gamemode` = ?,`difficulty` = ?,`motd` = ?,`onlineMode` = ?,`whitelistEnabled` = ?,`whitelistJson` = ?,`hardcore` = ?,`autoBackupIntervalHours` = ?,`lastBackupTime` = ?,`jarFileName` = ?,`mcVersion` = ?,`useTunnel` = ?,`tunnelSubdomain` = ?,`tunnelPublicAddress` = ?,`allowExternalServerDownloadOnLaunch` = ?,`paperInstallState` = ?,`paperBuild` = ?,`paperSha256` = ?,`paperJavaVersion` = ?,`paperInstallError` = ?,`packSource` = ?,`packInstallPhase` = ?,`packInstallError` = ?,`packProvenance` = ?,`packLaunchProfile` = ?,`worldPreset` = ?,`worldPresetManifest` = ?,`paperFork` = ? WHERE `id` = ?";
                break;
            default:
                str = "UPDATE OR ABORT `diagnostic_incidents` SET `id` = ?,`owner` = ?,`server` = ?,`created` = ?,`fingerprint` = ?,`category` = ?,`payload` = ?,`excerpt` = ?,`state` = ?,`attempts` = ? WHERE `id` = ?";
                break;
        }
        g5.c cVarJ0 = connection.j0(str);
        try {
            e(cVarJ0, obj);
            cVarJ0.c0();
            t5.e(cVarJ0, null);
            nj.l(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public c(m mVar) {
        this.f34988a = 4;
    }
}
