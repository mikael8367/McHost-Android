package af;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import cf.n5;
import cf.t5;
import cf.th;
import com.google.android.gms.internal.ads.cy;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.s80;
import com.google.android.gms.internal.ads.zm;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static dd.f1 f931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static h1.f f935f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f936a;

    public /* synthetic */ x2(int i4) {
        this.f936a = i4;
    }

    public static void a(d.a0 a0Var, androidx.lifecycle.v vVar, kg.c cVar) {
        kotlin.jvm.internal.m.f(a0Var, "<this>");
        a0Var.a(vVar, new d.b0(cVar));
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01ac  */
    public static void b(File serverDir) {
        Object objI;
        String str;
        String strReplaceAll;
        Object objI2;
        Object objI3;
        String string;
        Object objI4;
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        File file = new File(serverDir, "plugins/spark");
        file.mkdirs();
        File file2 = new File(file, "config.json");
        String strSubstring = "";
        if (file2.exists()) {
            try {
                objI = hg.l.A(file2);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = "";
            }
            str = (String) objI;
        } else {
            str = "";
        }
        if (sg.k.s0(str) || !sg.k.e0(str, "\"backgroundProfiler\"", false)) {
            strReplaceAll = "{\n  \"_header\": \"spark configuration file - https://spark.lucko.me/docs/Configuration\",\n  \"backgroundProfiler\": false\n}\n";
        } else {
            Pattern patternCompile = Pattern.compile("\"backgroundProfiler\"\\s*:\\s*(true|false)");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            strReplaceAll = patternCompile.matcher(str).replaceAll("\"backgroundProfiler\": false");
            kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        }
        if (!strReplaceAll.equals(str)) {
            hg.l.H(file2, strReplaceAll);
        }
        File file3 = new File(serverDir, "config/paper-global.yml");
        if (file3.exists()) {
            try {
                objI2 = hg.l.z(file3);
            } catch (Throwable th3) {
                objI2 = n5.i(th3);
            }
            if (objI2 instanceof vf.h) {
                objI2 = null;
            }
            List list = (List) objI2;
            if (list != null) {
                ArrayList arrayListP0 = wf.m.P0(list);
                int i4 = 0;
                boolean z2 = false;
                boolean z8 = false;
                boolean z10 = false;
                while (i4 < arrayListP0.size()) {
                    String str2 = (String) arrayListP0.get(i4);
                    String string2 = sg.k.V0(str2).toString();
                    if (z2 || !kotlin.jvm.internal.m.a(string2, "spark:")) {
                        if (z2) {
                            if (string2.length() > 0) {
                                if (!sg.r.Y(str2, strSubstring + ' ', false)) {
                                    if (!sg.r.Y(str2, strSubstring + '\t', false)) {
                                        if (!z8) {
                                            arrayListP0.add(i4, strSubstring + "  enabled: false");
                                            i4++;
                                            z10 = true;
                                        }
                                        z2 = false;
                                        z8 = false;
                                    }
                                }
                            }
                            if (sg.r.Y(string2, "enabled:", false)) {
                                String strY = l.c.y(strSubstring, "  enabled: false");
                                if (!str2.equals(strY)) {
                                    arrayListP0.set(i4, strY);
                                    z10 = true;
                                }
                                z8 = true;
                            }
                        }
                        i4++;
                    } else {
                        int length = str2.length();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                strSubstring = str2;
                                break;
                            }
                            char cCharAt = str2.charAt(i10);
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                strSubstring = str2.substring(0, i10);
                                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                                break;
                            }
                            i10++;
                        }
                        i4++;
                        z2 = true;
                    }
                }
                if (z2 && !z8) {
                    arrayListP0.add(strSubstring + "  enabled: false");
                    z10 = true;
                }
                if (z10) {
                    hg.l.H(file3, wf.m.s0(arrayListP0, "\n", null, "\n", null, 58));
                }
            }
        }
        File file4 = new File(serverDir, "server.properties");
        String str3 = "world";
        String str4 = str3;
        if (file4.exists()) {
            try {
                Properties properties = new Properties();
                FileInputStream fileInputStream = new FileInputStream(file4);
                try {
                    properties.load(fileInputStream);
                    fileInputStream.close();
                    String property = properties.getProperty("level-name");
                    if (property == null || (string = sg.k.V0(property).toString()) == null) {
                        objI3 = "world";
                    } else {
                        boolean zS0 = sg.k.s0(string);
                        objI3 = string;
                        if (zS0) {
                            objI3 = null;
                        }
                        if (objI3 == null) {
                            objI3 = "world";
                        }
                    }
                    Object obj = str3;
                    if (!(objI3 instanceof vf.h)) {
                        obj = objI3;
                    }
                    str4 = (String) obj;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(fileInputStream, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                objI3 = n5.i(th6);
            }
        }
        hg.l.u(new File(new File(serverDir, str4), "datapacks/mchost_mob_optimizer"));
        for (File file5 : th.F(new File(serverDir, "bukkit.yml"), new File(serverDir, "spigot.yml"), new File(serverDir, "config/paper-world-defaults.yml"))) {
            try {
                File file6 = file5.isFile() ? file5 : null;
                objI4 = file6 != null ? hg.l.A(file6) : null;
            } catch (Throwable th7) {
                objI4 = n5.i(th7);
            }
            if (objI4 instanceof vf.h) {
                objI4 = null;
            }
            String str5 = (String) objI4;
            if (str5 != null && sg.r.Y(str5, "# MChost phone-safe passive mob defaults.", false)) {
                file5.delete();
            }
        }
    }

    public static void d(Object[] objArr, int i4) {
        for (int i10 = 0; i10 < i4; i10++) {
            if (objArr[i10] == null) {
                StringBuilder sb2 = new StringBuilder(20);
                sb2.append("at index ");
                sb2.append(i10);
                throw new NullPointerException(sb2.toString());
            }
        }
    }

    public static ca.b e(Bundle data) throws ca.c {
        kotlin.jvm.internal.m.f(data, "data");
        try {
            String string = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            kotlin.jvm.internal.m.c(string);
            kotlin.jvm.internal.m.c(string2);
            return new ca.b(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e10) {
            throw new ca.c(e10);
        }
    }

    public static void f(Object obj, String str, String str2) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    public static void g(Exception exc, String str, String str2) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    public static final h1.f h() {
        h1.f fVar = f932c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Analytics", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(19.0f, 3.0f);
        gVar.h(5.0f, 3.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(14.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(14.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(21.0f, 5.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(9.0f, 17.0f);
        gVar.h(7.0f, 17.0f);
        gVar.o(-5.0f);
        gVar.g(2.0f);
        gVar.o(5.0f);
        gVar.c();
        gVar.j(13.0f, 17.0f);
        gVar.g(-2.0f);
        gVar.o(-3.0f);
        gVar.g(2.0f);
        gVar.o(3.0f);
        gVar.c();
        gVar.j(13.0f, 12.0f);
        gVar.g(-2.0f);
        gVar.o(-2.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(17.0f, 17.0f);
        gVar.g(-2.0f);
        gVar.h(15.0f, 7.0f);
        gVar.g(2.0f);
        gVar.o(10.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f932c = fVarB;
        return fVarB;
    }

    public static final h1.f i() {
        h1.f fVar = f933d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(11.0f, 15.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.g(-2.0f);
        gVar.c();
        gVar.j(11.0f, 7.0f);
        gVar.g(2.0f);
        gVar.o(6.0f);
        gVar.g(-2.0f);
        gVar.c();
        gVar.j(11.99f, 2.0f);
        gVar.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVar.l(4.47f, 10.0f, 9.99f, 10.0f);
        gVar.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        gVar.k(17.52f, 2.0f, 11.99f, 2.0f);
        gVar.c();
        gVar.j(12.0f, 20.0f);
        gVar.e(-4.42f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, -3.58f, -8.0f, -8.0f);
        gVar.l(3.58f, -8.0f, 8.0f, -8.0f);
        gVar.l(8.0f, 3.58f, 8.0f, 8.0f);
        gVar.l(-3.58f, 8.0f, -8.0f, 8.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f933d = fVarB;
        return fVarB;
    }

    public static final h1.f j() {
        h1.f fVar = f935f;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Restore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(13.0f, 3.0f);
        gVarG.e(-4.97f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -9.0f, 4.03f, -9.0f, 9.0f);
        gVarG.h(1.0f, 12.0f);
        gVarG.i(3.89f, 3.89f);
        gVarG.i(0.07f, 0.14f);
        gVarG.h(9.0f, 12.0f);
        gVarG.h(6.0f, 12.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        gVarG.l(7.0f, 3.13f, 7.0f, 7.0f);
        gVarG.l(-3.13f, 7.0f, -7.0f, 7.0f);
        gVarG.e(-1.93f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.68f, -0.79f, -4.94f, -2.06f);
        gVarG.i(-1.42f, 1.42f);
        gVarG.d(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        gVarG.e(4.97f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 9.0f, -4.03f, 9.0f, -9.0f);
        gVarG.l(-4.03f, -9.0f, -9.0f, -9.0f);
        gVarG.c();
        gVarG.j(12.0f, 8.0f);
        gVarG.o(5.0f);
        gVarG.i(4.28f, 2.54f);
        gVarG.i(0.72f, -1.21f);
        gVarG.i(-3.5f, -2.08f);
        gVarG.h(13.5f, 8.0f);
        gVarG.h(12.0f, 8.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f935f = fVarB;
        return fVarB;
    }

    public static final int k(int i4, int i10) {
        return (i4 >> i10) & 31;
    }

    public static final void m() {
        try {
            if (f931b == null) {
                dd.f1 f1Var = (dd.f1) ((dd.i) ((dd.q) ra.e.d().b(dd.q.class))).f19625o.get();
                kotlin.jvm.internal.m.f(f1Var, "<set-?>");
                f931b = f1Var;
            }
            dd.f1 f1Var2 = f931b;
            if (f1Var2 == null) {
                kotlin.jvm.internal.m.l("sharedSessionRepository");
                throw null;
            }
            if (f1Var2.f19589i) {
                if (f1Var2 != null) {
                    f1Var2.b();
                } else {
                    kotlin.jvm.internal.m.l("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final x.p0 n(x.h1 h1Var, int i4) {
        return new x.p0(h1Var, i4);
    }

    public static final u0.g o(l0.o oVar) {
        oVar.W(15454635);
        u0.g gVar = (u0.g) we.c.k(new Object[0], u0.g.f33214d, u0.h.f33218b, oVar, 4);
        gVar.f33217c = (u0.j) oVar.l(u0.l.f33224a);
        oVar.s(false);
        return gVar;
    }

    public static int p(double d10) {
        if (Double.isNaN(d10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d10 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d10 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d10);
    }

    public static int q(float f10) {
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f10);
    }

    public static void r(Context context) {
        boolean z2;
        Object obj = a8.j.f298b;
        if (((Boolean) zm.f15704a.o()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
                    synchronized (a8.j.f298b) {
                        z2 = a8.j.f299c;
                    }
                    if (z2) {
                        return;
                    }
                    ListenableFuture listenableFutureW = new cy(context).w();
                    int i4 = z7.z.f37050b;
                    a8.m.e("Updating ad debug logging enablement.");
                    s80.p(listenableFutureW, "AdDebugLogUpdater.updateEnablement", ky.f9970h);
                }
            } catch (Exception e10) {
                a8.m.g("Fail to determine debug setting.", e10);
            }
        }
    }

    public final void c(g5.c cVar, Object obj) {
        switch (this.f936a) {
            case 0:
                c3 c3Var = (c3) obj;
                String str = c3Var.f484a;
                if (str == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str);
                }
                String str2 = c3Var.f485b;
                if (str2 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str2);
                }
                String str3 = c3Var.f486c;
                if (str3 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str3);
                }
                String str4 = c3Var.f487d;
                if (str4 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str4);
                }
                String str5 = c3Var.f488e;
                if (str5 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str5);
                }
                cVar.b(6, c3Var.f489f);
                cVar.b(7, c3Var.f490g);
                break;
            case 1:
                r3 r3Var = (r3) obj;
                String str6 = r3Var.f802a;
                if (str6 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str6);
                }
                String str7 = r3Var.f803b;
                if (str7 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str7);
                }
                cVar.e(3, r3Var.f804c);
                cVar.e(4, r3Var.f805d);
                String str8 = r3Var.f806e;
                if (str8 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str8);
                }
                cVar.e(6, r3Var.f807f);
                break;
            case 2:
                p3 p3Var = (p3) obj;
                String str9 = p3Var.f756a;
                if (str9 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str9);
                }
                String str10 = p3Var.f757b;
                if (str10 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str10);
                }
                cVar.e(3, p3Var.f758c ? 1L : 0L);
                String str11 = p3Var.f759d;
                if (str11 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str11);
                }
                String str12 = p3Var.f760e;
                if (str12 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str12);
                }
                String str13 = p3Var.f761f;
                if (str13 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str13);
                }
                cVar.b(7, p3Var.f762g);
                cVar.b(8, p3Var.f763h);
                break;
            case 3:
                bf.r0 r0Var = (bf.r0) obj;
                String str14 = r0Var.f2687a;
                if (str14 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str14);
                }
                String str15 = r0Var.f2688b;
                if (str15 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str15);
                }
                String str16 = r0Var.f2689c;
                if (str16 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str16);
                }
                cVar.e(4, r0Var.f2690d ? 1L : 0L);
                cVar.e(5, r0Var.f2691e);
                cVar.e(6, r0Var.f2692f ? 1L : 0L);
                break;
            case 4:
                bf.a1 a1Var = (bf.a1) obj;
                String str17 = a1Var.f2328a;
                if (str17 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str17);
                }
                String str18 = a1Var.f2329b;
                if (str18 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str18);
                }
                String str19 = a1Var.f2330c;
                if (str19 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str19);
                }
                String str20 = a1Var.f2331d;
                if (str20 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str20);
                }
                cVar.e(5, a1Var.f2332e);
                String str21 = a1Var.f2333f;
                if (str21 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str21);
                }
                String str22 = a1Var.f2334g;
                if (str22 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str22);
                }
                String str23 = a1Var.f2335h;
                if (str23 != null) {
                    cVar.x(8, str23);
                } else {
                    cVar.f(8);
                }
                break;
            case 5:
                we.b bVar = (we.b) obj;
                String str24 = bVar.f34971a;
                if (str24 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str24);
                }
                String str25 = bVar.f34972b;
                if (str25 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str25);
                }
                String str26 = bVar.f34973c;
                if (str26 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str26);
                }
                String str27 = bVar.f34974d;
                if (str27 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str27);
                }
                String str28 = bVar.f34975e;
                if (str28 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str28);
                }
                String str29 = bVar.f34976f;
                if (str29 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str29);
                }
                String str30 = bVar.f34977g;
                if (str30 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str30);
                }
                String str31 = bVar.f34978h;
                if (str31 == null) {
                    cVar.f(8);
                } else {
                    cVar.x(8, str31);
                }
                String str32 = bVar.f34979i;
                if (str32 == null) {
                    cVar.f(9);
                } else {
                    cVar.x(9, str32);
                }
                String str33 = bVar.j;
                if (str33 == null) {
                    cVar.f(10);
                } else {
                    cVar.x(10, str33);
                }
                String str34 = bVar.f34980k;
                if (str34 == null) {
                    cVar.f(11);
                } else {
                    cVar.x(11, str34);
                }
                String str35 = bVar.f34981l;
                if (str35 == null) {
                    cVar.f(12);
                } else {
                    cVar.x(12, str35);
                }
                String str36 = bVar.f34982m;
                if (str36 == null) {
                    cVar.f(13);
                } else {
                    cVar.x(13, str36);
                }
                cVar.e(14, bVar.f34983n);
                break;
            case 6:
                we.b bVar2 = (we.b) obj;
                String str37 = bVar2.f34971a;
                if (str37 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str37);
                }
                String str38 = bVar2.f34972b;
                if (str38 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str38);
                }
                String str39 = bVar2.f34973c;
                if (str39 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str39);
                }
                String str40 = bVar2.f34974d;
                if (str40 == null) {
                    cVar.f(4);
                } else {
                    cVar.x(4, str40);
                }
                String str41 = bVar2.f34975e;
                if (str41 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str41);
                }
                String str42 = bVar2.f34976f;
                if (str42 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str42);
                }
                String str43 = bVar2.f34977g;
                if (str43 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str43);
                }
                String str44 = bVar2.f34978h;
                if (str44 == null) {
                    cVar.f(8);
                } else {
                    cVar.x(8, str44);
                }
                String str45 = bVar2.f34979i;
                if (str45 == null) {
                    cVar.f(9);
                } else {
                    cVar.x(9, str45);
                }
                String str46 = bVar2.j;
                if (str46 == null) {
                    cVar.f(10);
                } else {
                    cVar.x(10, str46);
                }
                String str47 = bVar2.f34980k;
                if (str47 == null) {
                    cVar.f(11);
                } else {
                    cVar.x(11, str47);
                }
                String str48 = bVar2.f34981l;
                if (str48 == null) {
                    cVar.f(12);
                } else {
                    cVar.x(12, str48);
                }
                String str49 = bVar2.f34982m;
                if (str49 == null) {
                    cVar.f(13);
                } else {
                    cVar.x(13, str49);
                }
                cVar.e(14, bVar2.f34983n);
                break;
            case 7:
                we.e eVar = (we.e) obj;
                String str50 = eVar.f34995a;
                if (str50 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str50);
                }
                cVar.e(2, eVar.f34996b);
                cVar.e(3, eVar.f34997c);
                break;
            case 8:
                we.f fVar = (we.f) obj;
                String str51 = fVar.f34998a;
                if (str51 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str51);
                }
                String str52 = fVar.f34999b;
                if (str52 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str52);
                }
                cVar.e(3, fVar.f35000c ? 1L : 0L);
                break;
            case 9:
                xe.g gVar = (xe.g) obj;
                String str53 = gVar.f35954a;
                if (str53 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str53);
                }
                String str54 = gVar.f35955b;
                if (str54 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str54);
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
                String str55 = gVar.f35963k;
                if (str55 == null) {
                    cVar.f(11);
                } else {
                    cVar.x(11, str55);
                }
                String str56 = gVar.f35964l;
                if (str56 == null) {
                    cVar.f(12);
                } else {
                    cVar.x(12, str56);
                }
                String str57 = gVar.f35965m;
                if (str57 == null) {
                    cVar.f(13);
                } else {
                    cVar.x(13, str57);
                }
                cVar.e(14, gVar.f35966n ? 1L : 0L);
                cVar.e(15, gVar.f35967o ? 1L : 0L);
                String str58 = gVar.f35968p;
                if (str58 == null) {
                    cVar.f(16);
                } else {
                    cVar.x(16, str58);
                }
                cVar.e(17, gVar.f35969q ? 1L : 0L);
                cVar.e(18, gVar.f35970r);
                cVar.e(19, gVar.f35971s);
                String str59 = gVar.f35972t;
                if (str59 == null) {
                    cVar.f(20);
                } else {
                    cVar.x(20, str59);
                }
                String str60 = gVar.f35973u;
                if (str60 == null) {
                    cVar.f(21);
                } else {
                    cVar.x(21, str60);
                }
                cVar.e(22, gVar.f35974v ? 1L : 0L);
                String str61 = gVar.f35975w;
                if (str61 == null) {
                    cVar.f(23);
                } else {
                    cVar.x(23, str61);
                }
                String str62 = gVar.f35976x;
                if (str62 == null) {
                    cVar.f(24);
                } else {
                    cVar.x(24, str62);
                }
                cVar.e(25, gVar.f35977y ? 1L : 0L);
                String str63 = gVar.f35978z;
                if (str63 == null) {
                    cVar.f(26);
                } else {
                    cVar.x(26, str63);
                }
                Integer num = gVar.A;
                if (num == null) {
                    cVar.f(27);
                } else {
                    cVar.e(27, num.intValue());
                }
                String str64 = gVar.B;
                if (str64 == null) {
                    cVar.f(28);
                } else {
                    cVar.x(28, str64);
                }
                Integer num2 = gVar.C;
                if (num2 == null) {
                    cVar.f(29);
                } else {
                    cVar.e(29, num2.intValue());
                }
                String str65 = gVar.D;
                if (str65 == null) {
                    cVar.f(30);
                } else {
                    cVar.x(30, str65);
                }
                String str66 = gVar.E;
                if (str66 == null) {
                    cVar.f(31);
                } else {
                    cVar.x(31, str66);
                }
                String str67 = gVar.F;
                if (str67 == null) {
                    cVar.f(32);
                } else {
                    cVar.x(32, str67);
                }
                String str68 = gVar.G;
                if (str68 == null) {
                    cVar.f(33);
                } else {
                    cVar.x(33, str68);
                }
                String str69 = gVar.H;
                if (str69 == null) {
                    cVar.f(34);
                } else {
                    cVar.x(34, str69);
                }
                String str70 = gVar.I;
                if (str70 == null) {
                    cVar.f(35);
                } else {
                    cVar.x(35, str70);
                }
                String str71 = gVar.J;
                if (str71 == null) {
                    cVar.f(36);
                } else {
                    cVar.x(36, str71);
                }
                String str72 = gVar.K;
                if (str72 == null) {
                    cVar.f(37);
                } else {
                    cVar.x(37, str72);
                }
                String str73 = gVar.L;
                if (str73 != null) {
                    cVar.x(38, str73);
                } else {
                    cVar.f(38);
                }
                break;
            default:
                ze.l lVar = (ze.l) obj;
                String str74 = lVar.f37347a;
                if (str74 == null) {
                    cVar.f(1);
                } else {
                    cVar.x(1, str74);
                }
                String str75 = lVar.f37348b;
                if (str75 == null) {
                    cVar.f(2);
                } else {
                    cVar.x(2, str75);
                }
                String str76 = lVar.f37349c;
                if (str76 == null) {
                    cVar.f(3);
                } else {
                    cVar.x(3, str76);
                }
                cVar.e(4, lVar.f37350d);
                String str77 = lVar.f37351e;
                if (str77 == null) {
                    cVar.f(5);
                } else {
                    cVar.x(5, str77);
                }
                String str78 = lVar.f37352f;
                if (str78 == null) {
                    cVar.f(6);
                } else {
                    cVar.x(6, str78);
                }
                String str79 = lVar.f37353g;
                if (str79 == null) {
                    cVar.f(7);
                } else {
                    cVar.x(7, str79);
                }
                String str80 = lVar.f37354h;
                if (str80 == null) {
                    cVar.f(8);
                } else {
                    cVar.x(8, str80);
                }
                String str81 = lVar.f37355i;
                if (str81 == null) {
                    cVar.f(9);
                } else {
                    cVar.x(9, str81);
                }
                cVar.e(10, lVar.j);
                break;
        }
    }

    public void l(g5.a connection, Object obj) {
        String str;
        kotlin.jvm.internal.m.f(connection, "connection");
        if (obj == null) {
            return;
        }
        switch (this.f936a) {
            case 0:
                str = "INSERT OR REPLACE INTO `map_markers` (`id`,`source`,`dimension`,`name`,`icon`,`x`,`z`) VALUES (?,?,?,?,?,?,?)";
                break;
            case 1:
                str = "INSERT OR REPLACE INTO `map_tiles` (`source`,`dimension`,`x`,`z`,`revision`,`updated`) VALUES (?,?,?,?,?,?)";
                break;
            case 2:
                str = "INSERT OR IGNORE INTO `map_sources` (`id`,`name`,`enabled`,`dimension`,`bridgeVersion`,`bridgeState`,`centerX`,`centerZ`) VALUES (?,?,?,?,?,?,?,?)";
                break;
            case 3:
                str = "INSERT OR REPLACE INTO `remote_bindings` (`localId`,`remoteId`,`owner`,`enabled`,`generation`,`deleted`) VALUES (?,?,?,?,?,?)";
                break;
            case 4:
                str = "INSERT OR IGNORE INTO `remote_executions` (`id`,`serverId`,`actor`,`action`,`created`,`status`,`result`,`console`) VALUES (?,?,?,?,?,?,?,?)";
                break;
            case 5:
                str = "INSERT OR ABORT INTO `managed_plugins` (`serverId`,`projectId`,`versionId`,`name`,`fileName`,`sha512`,`metadata`,`source`,`projectSlug`,`versionNumber`,`installedFilePath`,`minecraftVersion`,`platform`,`installedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                break;
            case 6:
                str = "INSERT INTO `managed_plugins` (`serverId`,`projectId`,`versionId`,`name`,`fileName`,`sha512`,`metadata`,`source`,`projectSlug`,`versionNumber`,`installedFilePath`,`minecraftVersion`,`platform`,`installedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                break;
            case 7:
                str = "INSERT INTO `plugin_state` (`serverId`,`revision`,`appliedRevision`) VALUES (?,?,?)";
                break;
            case 8:
                str = "INSERT INTO `plugin_transactions` (`serverId`,`payload`,`committed`) VALUES (?,?,?)";
                break;
            case 9:
                str = "INSERT OR REPLACE INTO `servers` (`id`,`name`,`slotOrder`,`displayOrder`,`type`,`port`,`memoryMb`,`viewDistance`,`simulationDistance`,`maxPlayers`,`gamemode`,`difficulty`,`motd`,`onlineMode`,`whitelistEnabled`,`whitelistJson`,`hardcore`,`autoBackupIntervalHours`,`lastBackupTime`,`jarFileName`,`mcVersion`,`useTunnel`,`tunnelSubdomain`,`tunnelPublicAddress`,`allowExternalServerDownloadOnLaunch`,`paperInstallState`,`paperBuild`,`paperSha256`,`paperJavaVersion`,`paperInstallError`,`packSource`,`packInstallPhase`,`packInstallError`,`packProvenance`,`packLaunchProfile`,`worldPreset`,`worldPresetManifest`,`paperFork`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                break;
            default:
                str = "INSERT OR IGNORE INTO `diagnostic_incidents` (`id`,`owner`,`server`,`created`,`fingerprint`,`category`,`payload`,`excerpt`,`state`,`attempts`) VALUES (?,?,?,?,?,?,?,?,?,?)";
                break;
        }
        g5.c cVarJ0 = connection.j0(str);
        try {
            c(cVarJ0, obj);
            cVarJ0.c0();
            t5.e(cVarJ0, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public x2(we.m mVar) {
        this.f936a = 9;
    }
}
