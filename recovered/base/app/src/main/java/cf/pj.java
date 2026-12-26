package cf;

import android.os.CancellationSignal;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4636d;

    public static final u.n b(float f10, long j) {
        return new u.n(f10, new d1.o0(j));
    }

    public static wg.h c(int i4, int i10, wg.a aVar) {
        if ((i10 & 2) != 0) {
            aVar = wg.a.f35065a;
        }
        if (i4 == -2) {
            if (aVar != wg.a.f35065a) {
                return new wg.r(1, aVar);
            }
            wg.l.B.getClass();
            return new wg.h(wg.k.f35106b);
        }
        if (i4 == -1) {
            if (aVar == wg.a.f35065a) {
                return new wg.r(1, wg.a.f35066b);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i4 == 0) {
            return aVar == wg.a.f35065a ? new wg.h(0) : new wg.r(1, aVar);
        }
        if (i4 != Integer.MAX_VALUE) {
            return aVar == wg.a.f35065a ? new wg.h(i4) : new wg.r(i4, aVar);
        }
        return new wg.h(Integer.MAX_VALUE);
    }

    public static final long d(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = c1.a.f2931b;
        return jFloatToRawIntBits;
    }

    public static final long e(int i4) {
        long j = (((long) i4) << 32) | (((long) 0) & 4294967295L);
        int i10 = l1.a.f26496n;
        return j;
    }

    public static final void f(oj.a aVar, z.r rVar, q1.y0 y0Var, l0.o oVar, int i4) throws Throwable {
        oVar.X(1113453182);
        View view = (View) oVar.l(t1.n0.f32621f);
        oVar.W(1618982084);
        boolean zG = oVar.g(y0Var) | oVar.g(aVar) | oVar.g(view);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            oVar.i0(new z.z(aVar, y0Var, rVar, view));
        }
        oVar.s(false);
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.m0(aVar, rVar, y0Var, i4, 9);
        }
    }

    public static boolean g(File file, String minecraft, q7 q7Var) throws IOException {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var == q7.f4674c && minecraft.equals("1.20.1") && file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
            File file2 = new File(file, "mods");
            File file3 = new File(file, "config");
            for (File file4 : th.F(file2, file3)) {
                if (!file4.isDirectory() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                }
            }
            File file5 = new File(file2, "smallships-fabric-1.20.1-2.0.0-b1.4.jar");
            File file6 = new File(file3, "smallships-common.toml");
            if (file5.isFile() && !Files.isSymbolicLink(file5.toPath()) && kotlin.jvm.internal.m.a(file5.getCanonicalFile().getParentFile(), file2.getCanonicalFile()) && file5.length() == 2160482 && file6.isFile() && !Files.isSymbolicLink(file6.toPath()) && kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file3.getCanonicalFile()) && file6.length() == 393) {
                byte[] bArrY = hg.l.y(file6);
                if (kotlin.jvm.internal.m.a(l(bArrY), "5816131e4b0105c306bd59e50e6c523ce629de3418870d067c3a1f2576313a7f") && a4.a.y(file5, "SHA-512", "a08da465ff2fdd69fea612e33fb209d349925e8b8b268aede484e624949677c1b1a39e281f7aaeb21687d5068bbe0e5319d41b867149a789b4421b5b96136b73")) {
                    InputStream resourceAsStream = pj.class.getResourceAsStream("/mchost-compat/smallships-schema5.toml");
                    if (resourceAsStream == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    try {
                        byte[] bArrN = s5.r.n(resourceAsStream);
                        if (bArrN.length != 6178 || !kotlin.jvm.internal.m.a(l(bArrN), "0133e8804e2913fd80e5e832f068fcf7476d172ddb65ab7c3dbfa60e37e63ec6")) {
                            throw new IllegalStateException("Check failed.");
                        }
                        resourceAsStream.close();
                        Charset charset = sg.a.f32172a;
                        mi.q qVarB = mi.t.b(new String(bArrY, charset));
                        mi.y yVar = qVarB.f28227a;
                        mi.q qVarB2 = mi.t.b(new String(bArrN, charset));
                        if (!qVarB.h() && !qVarB2.h()) {
                            Set set = (Set) yVar.c().stream().map(new hb.j(6)).collect(Collectors.toCollection(new ci.e(4)));
                            kotlin.jvm.internal.m.e(set, "dottedKeySet(...)");
                            Set<String> set2 = set;
                            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                for (String str : set2) {
                                    Objects.requireNonNull(str);
                                    Object objD = yVar.d(x5.l(str));
                                    if (objD instanceof mi.u) {
                                        objD = ((mi.u) objD).toList();
                                    }
                                    Object objD2 = qVarB2.f28227a.d(x5.l(str));
                                    if (objD2 instanceof mi.u) {
                                        objD2 = ((mi.u) objD2).toList();
                                    }
                                    if (kotlin.jvm.internal.m.a(objD, objD2)) {
                                    }
                                }
                            }
                            File file7 = new File(file3, "smallships-common.mchost-original.toml");
                            File file8 = new File(file3, "smallships-common.mchost-stage.toml");
                            if (file7.exists() || file8.exists() || Files.isSymbolicLink(file7.toPath()) || Files.isSymbolicLink(file8.toPath())) {
                                return false;
                            }
                            h(file7, bArrY);
                            if (!kotlin.jvm.internal.m.a(l(hg.l.y(file7)), "5816131e4b0105c306bd59e50e6c523ce629de3418870d067c3a1f2576313a7f")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            try {
                                h(file8, bArrN);
                                if (!kotlin.jvm.internal.m.a(l(hg.l.y(file8)), "0133e8804e2913fd80e5e832f068fcf7476d172ddb65ab7c3dbfa60e37e63ec6") || !kotlin.jvm.internal.m.a(l(hg.l.y(file6)), "5816131e4b0105c306bd59e50e6c523ce629de3418870d067c3a1f2576313a7f")) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Files.move(file8.toPath(), file6.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                if (file8.exists() && !file8.delete()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (kotlin.jvm.internal.m.a(l(hg.l.y(file6)), "0133e8804e2913fd80e5e832f068fcf7476d172ddb65ab7c3dbfa60e37e63ec6") && a4.a.y(file5, "SHA-512", "a08da465ff2fdd69fea612e33fb209d349925e8b8b268aede484e624949677c1b1a39e281f7aaeb21687d5068bbe0e5319d41b867149a789b4421b5b96136b73")) {
                                    return true;
                                }
                                throw new IllegalStateException("Check failed.");
                            } catch (Throwable th2) {
                                if (!file8.exists() || file8.delete()) {
                                    throw th2;
                                }
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                        throw new IllegalStateException("Check failed.");
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(resourceAsStream, th3);
                            throw th4;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final void h(File file, byte[] bArr) throws IOException {
        if (!file.createNewFile()) {
            throw new IllegalStateException("Check failed.");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static void i(CancellationSignal cancellationSignal, kg.a onResultOrException) {
        kotlin.jvm.internal.m.f(onResultOrException, "onResultOrException");
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        onResultOrException.invoke();
    }

    public static final int j(g5.c cVar, String str) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        int iK = k(cVar, str);
        if (iK >= 0) {
            return iK;
        }
        int iK2 = k(cVar, "`" + str + '`');
        if (iK2 >= 0) {
            return iK2;
        }
        return -1;
    }

    public static final int k(g5.c cVar, String name) {
        kotlin.jvm.internal.m.f(cVar, "<this>");
        kotlin.jvm.internal.m.f(name, "name");
        int columnCount = cVar.getColumnCount();
        for (int i4 = 0; i4 < columnCount; i4++) {
            if (name.equals(cVar.getColumnName(i4))) {
                return i4;
            }
        }
        return -1;
    }

    public static String l(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new oj(0), 30);
    }

    public static final int m(g5.c stmt, String str) {
        kotlin.jvm.internal.m.f(stmt, "stmt");
        int iJ = j(stmt, str);
        if (iJ >= 0) {
            return iJ;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i4 = 0; i4 < columnCount; i4++) {
            arrayList.add(stmt.getColumnName(i4));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + wf.m.s0(arrayList, null, null, null, null, 63) + ']');
    }

    public static final h1.f n() {
        h1.f fVar = f4633a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Dangerous", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(15.73f, 3.0f);
        gVar.f(8.27f);
        gVar.h(3.0f, 8.27f);
        gVar.o(7.46f);
        gVar.h(8.27f, 21.0f);
        gVar.g(7.46f);
        gVar.h(21.0f, 15.73f);
        gVar.n(8.27f);
        gVar.h(15.73f, 3.0f);
        gVar.c();
        gVar.j(17.0f, 15.74f);
        gVar.h(15.74f, 17.0f);
        gVar.h(12.0f, 13.26f);
        gVar.h(8.26f, 17.0f);
        gVar.h(7.0f, 15.74f);
        gVar.h(10.74f, 12.0f);
        gVar.h(7.0f, 8.26f);
        gVar.h(8.26f, 7.0f);
        gVar.h(12.0f, 10.74f);
        gVar.h(15.74f, 7.0f);
        gVar.h(17.0f, 8.26f);
        gVar.h(13.26f, 12.0f);
        gVar.h(17.0f, 15.74f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4633a = fVarB;
        return fVarB;
    }

    public static final h1.f o() {
        h1.f fVar = f4635c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.QrCodeScanner", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(9.5f, 6.5f);
        gVar.o(3.0f);
        gVar.g(-3.0f);
        gVar.o(-3.0f);
        gVar.f(9.5f);
        gVar.j(11.0f, 5.0f);
        gVar.f(5.0f);
        gVar.o(6.0f);
        gVar.g(6.0f);
        gVar.n(5.0f);
        gVar.h(11.0f, 5.0f);
        gVar.c();
        gVar.j(9.5f, 14.5f);
        gVar.o(3.0f);
        gVar.g(-3.0f);
        gVar.o(-3.0f);
        gVar.f(9.5f);
        gVar.j(11.0f, 13.0f);
        gVar.f(5.0f);
        gVar.o(6.0f);
        gVar.g(6.0f);
        gVar.n(13.0f);
        gVar.h(11.0f, 13.0f);
        gVar.c();
        gVar.j(17.5f, 6.5f);
        gVar.o(3.0f);
        gVar.g(-3.0f);
        gVar.o(-3.0f);
        gVar.f(17.5f);
        gVar.j(19.0f, 5.0f);
        gVar.g(-6.0f);
        gVar.o(6.0f);
        gVar.g(6.0f);
        gVar.n(5.0f);
        gVar.h(19.0f, 5.0f);
        gVar.c();
        gVar.j(13.0f, 13.0f);
        gVar.g(1.5f);
        gVar.o(1.5f);
        gVar.f(13.0f);
        gVar.n(13.0f);
        gVar.c();
        gVar.j(14.5f, 14.5f);
        gVar.f(16.0f);
        gVar.n(16.0f);
        gVar.g(-1.5f);
        gVar.n(14.5f);
        gVar.c();
        gVar.j(16.0f, 13.0f);
        gVar.g(1.5f);
        gVar.o(1.5f);
        gVar.f(16.0f);
        gVar.n(13.0f);
        gVar.c();
        gVar.j(13.0f, 16.0f);
        gVar.g(1.5f);
        gVar.o(1.5f);
        gVar.f(13.0f);
        gVar.n(16.0f);
        gVar.c();
        gVar.j(14.5f, 17.5f);
        gVar.f(16.0f);
        gVar.n(19.0f);
        gVar.g(-1.5f);
        gVar.n(17.5f);
        gVar.c();
        gVar.j(16.0f, 16.0f);
        gVar.g(1.5f);
        gVar.o(1.5f);
        gVar.f(16.0f);
        gVar.n(16.0f);
        gVar.c();
        gVar.j(17.5f, 14.5f);
        gVar.f(19.0f);
        gVar.n(16.0f);
        gVar.g(-1.5f);
        gVar.n(14.5f);
        gVar.c();
        gVar.j(17.5f, 17.5f);
        gVar.f(19.0f);
        gVar.n(19.0f);
        gVar.g(-1.5f);
        gVar.n(17.5f);
        gVar.c();
        gVar.j(22.0f, 7.0f);
        gVar.g(-2.0f);
        gVar.n(4.0f);
        gVar.g(-3.0f);
        gVar.n(2.0f);
        gVar.g(5.0f);
        gVar.n(7.0f);
        gVar.c();
        gVar.j(22.0f, 22.0f);
        gVar.o(-5.0f);
        gVar.g(-2.0f);
        gVar.o(3.0f);
        gVar.g(-3.0f);
        gVar.o(2.0f);
        gVar.f(22.0f);
        gVar.c();
        gVar.j(2.0f, 22.0f);
        gVar.g(5.0f);
        gVar.o(-2.0f);
        gVar.f(4.0f);
        gVar.o(-3.0f);
        gVar.f(2.0f);
        gVar.n(22.0f);
        gVar.c();
        gVar.j(2.0f, 2.0f);
        gVar.o(5.0f);
        gVar.g(2.0f);
        gVar.n(4.0f);
        gVar.g(3.0f);
        gVar.n(2.0f);
        gVar.f(2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4635c = fVarB;
        return fVarB;
    }

    public static final h1.f p() {
        h1.f fVar = f4636d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 4.5f);
        gVarG.d(7.0f, 4.5f, 2.73f, 7.61f, 1.0f, 12.0f);
        gVarG.e(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
        gVarG.l(9.27f, -3.11f, 11.0f, -7.5f);
        gVarG.e(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
        gVarG.c();
        gVarG.j(12.0f, 17.0f);
        gVarG.e(-2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f, -2.24f, -5.0f, -5.0f);
        gVarG.l(2.24f, -5.0f, 5.0f, -5.0f);
        gVarG.l(5.0f, 2.24f, 5.0f, 5.0f);
        gVarG.l(-2.24f, 5.0f, -5.0f, 5.0f);
        gVarG.c();
        gVarG.j(12.0f, 9.0f);
        gVarG.e(-1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.0f, 1.34f, -3.0f, 3.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.l(3.0f, -1.34f, 3.0f, -3.0f);
        gVarG.l(-1.34f, -3.0f, -3.0f, -3.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4636d = fVarB;
        return fVarB;
    }

    public static boolean q(int i4, kg.e eVar, kg.c cVar, CancellationSignal cancellationSignal) {
        if (i4 == -1) {
            return false;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f26126a = new j3.c(s.f0.n("activity with result code: ", i4, " indicating not RESULT_OK"), 3);
        if (i4 == 0) {
            c0Var.f26126a = new j3.c("activity is cancelled by the user.", 0);
        }
        eVar.invoke(cancellationSignal, new af.c0(27, cVar, c0Var));
        return true;
    }

    public static bb t(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f26126a = "";
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
        kotlin.jvm.internal.c0 c0Var3 = new kotlin.jvm.internal.c0();
        c0Var3.f26126a = "BOTH";
        rg.g gVar = new rg.g(rg.l.C(rg.l.G(sg.k.w0(text), new ab(0)), new ab(1)));
        boolean zA = false;
        while (gVar.hasNext()) {
            String str = (String) gVar.next();
            if (sg.r.Y(str, "[", false)) {
                u(c0Var2, c0Var, xVar, c0Var3, linkedHashSet2);
                c0Var.f26126a = sg.k.P0(sg.k.W0(str, '[', ']', ' '), '.');
            } else {
                String string = sg.k.V0(sg.k.P0(str, '=')).toString();
                String strW0 = sg.k.W0(sg.k.V0(sg.k.K0('=', str, "")).toString(), '\"', '\'');
                if (((CharSequence) c0Var.f26126a).length() == 0 && kotlin.jvm.internal.m.a(string, "clientSideOnly")) {
                    zA = kotlin.jvm.internal.m.a(strW0, AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                } else if (kotlin.jvm.internal.m.a(c0Var.f26126a, "mods") && kotlin.jvm.internal.m.a(string, "modId")) {
                    String lowerCase = strW0.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    linkedHashSet.add(lowerCase);
                } else if (kotlin.jvm.internal.m.a(c0Var.f26126a, "dependencies") && kotlin.jvm.internal.m.a(string, "modId")) {
                    c0Var2.f26126a = strW0;
                } else if (kotlin.jvm.internal.m.a(c0Var.f26126a, "dependencies") && kotlin.jvm.internal.m.a(string, "mandatory")) {
                    xVar.f26132a = kotlin.jvm.internal.m.a(strW0, AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                } else if (kotlin.jvm.internal.m.a(c0Var.f26126a, "dependencies") && kotlin.jvm.internal.m.a(string, HandleInvocationsFromAdViewer.KEY_AD_TYPE)) {
                    xVar.f26132a = sg.r.R(strW0, "required");
                } else if (kotlin.jvm.internal.m.a(c0Var.f26126a, "dependencies") && kotlin.jvm.internal.m.a(string, "side")) {
                    c0Var3.f26126a = strW0;
                }
            }
        }
        u(c0Var2, c0Var, xVar, c0Var3, linkedHashSet2);
        return new bb(linkedHashSet, wf.d0.G(linkedHashSet2, wf.l.W(new String[]{"minecraft", "forge", "neoforge", "java"})), zA);
    }

    public static final void u(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, kotlin.jvm.internal.x xVar, kotlin.jvm.internal.c0 c0Var3, LinkedHashSet linkedHashSet) {
        String str = (String) c0Var.f26126a;
        if (sg.r.Y((String) c0Var2.f26126a, "dependencies", false) && str != null && xVar.f26132a) {
            String str2 = (String) c0Var3.f26126a;
            Locale locale = Locale.ROOT;
            String upperCase = str2.toUpperCase(locale);
            kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
            if (!upperCase.equals("CLIENT")) {
                String lowerCase = str.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                linkedHashSet.add(lowerCase);
            }
        }
        c0Var.f26126a = null;
        xVar.f26132a = false;
        c0Var3.f26126a = "BOTH";
    }

    public static com.google.android.gms.internal.p000firebaseauthapi.y0 v(g9.f fVar, String str) {
        w8.z.h(fVar);
        if (fVar instanceof za.m) {
            za.m mVar = (za.m) fVar;
            return new com.google.android.gms.internal.p000firebaseauthapi.y0(mVar.f37083a, mVar.f37084b, "google.com", null, null, str, null, null);
        }
        if (fVar instanceof za.d) {
            return new com.google.android.gms.internal.p000firebaseauthapi.y0(null, ((za.d) fVar).f37073a, "facebook.com", null, null, str, null, null);
        }
        if (fVar instanceof za.s) {
            za.s sVar = (za.s) fVar;
            return new com.google.android.gms.internal.p000firebaseauthapi.y0(null, sVar.f37099a, "twitter.com", sVar.f37100b, null, str, null, null);
        }
        if (fVar instanceof za.l) {
            return new com.google.android.gms.internal.p000firebaseauthapi.y0(null, ((za.l) fVar).f37082a, "github.com", null, null, str, null, null);
        }
        if (fVar instanceof za.q) {
            return new com.google.android.gms.internal.p000firebaseauthapi.y0(null, null, "playgames.google.com", null, ((za.q) fVar).f37094a, str, null, null);
        }
        if (!(fVar instanceof za.z)) {
            throw new IllegalArgumentException("Unsupported credential type.");
        }
        za.z zVar = (za.z) fVar;
        com.google.android.gms.internal.p000firebaseauthapi.y0 y0Var = zVar.f37130d;
        return y0Var != null ? y0Var : new com.google.android.gms.internal.p000firebaseauthapi.y0(zVar.f37128b, zVar.f37129c, zVar.f37127a, zVar.f37132f, null, str, zVar.f37131e, zVar.C);
    }

    public abstract boolean A(com.google.android.gms.internal.play_billing.z4 z4Var, com.google.android.gms.internal.play_billing.y4 y4Var, com.google.android.gms.internal.play_billing.y4 y4Var2);

    public abstract View r(int i4);

    public abstract boolean s();

    public abstract void w(com.google.android.gms.internal.play_billing.y4 y4Var, com.google.android.gms.internal.play_billing.y4 y4Var2);

    public abstract void x(com.google.android.gms.internal.play_billing.y4 y4Var, Thread thread);

    public abstract boolean y(com.google.android.gms.internal.play_billing.z4 z4Var, com.google.android.gms.internal.play_billing.u2 u2Var, com.google.android.gms.internal.play_billing.u2 u2Var2);

    public abstract boolean z(com.google.android.gms.internal.play_billing.z4 z4Var, Object obj, Object obj2);
}
