package lf;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.cc;
import cf.dc;
import cf.hj;
import cf.ii;
import cf.jg;
import cf.nj;
import cf.pc;
import cf.pf;
import cf.pj;
import cf.qj;
import cf.rc;
import cf.sj;
import cf.tc;
import cf.th;
import cf.u8;
import cf.uc;
import cf.wd;
import cf.x8;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public static final /* synthetic */ int P = 0;
    public static final /* synthetic */ int Q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f27714a = new t0.a(-1730250620, new w(8), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f27715b = new t0.a(830123641, new w(9), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f27716c = new t0.a(-181597973, new v(12), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f27717d = new t0.a(1208623950, new w(10), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f27718e = new t0.a(-1456830240, new w(11), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f27719f = new t0.a(-1772239743, new w(12), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f27720g = new t0.a(-1600760808, new w(13), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f27721h = new t0.a(999881971, new v(13), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f27722i = new t0.a(2028567425, new w(14), false);
    public static final t0.a j = new t0.a(-249487260, new w(15), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f27723k = new t0.a(192905756, new w(16), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f27724l = new t0.a(-1064191563, new v(14), false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t0.a f27725m = new t0.a(655423087, new w(17), false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t0.a f27726n = new t0.a(-1202592299, new w(18), false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t0.a f27727o = new t0.a(-924161521, new v(15), false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0.a f27728p = new t0.a(1560902190, new v(20), false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0.a f27729q = new t0.a(-633424539, new w(25), false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t0.a f27730r = new t0.a(825817544, new w(26), false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t0.a f27731s = new t0.a(1982032601, new w(27), false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t0.a f27732t = new t0.a(-169498174, new w(28), false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t0.a f27733u = new t0.a(659018659, new w(29), false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t0.a f27734v = new t0.a(1816550949, new y(0), false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t0.a f27735w = new t0.a(2142487786, new v(21), false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t0.a f27736x = new t0.a(-1573713365, new v(19), false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t0.a f27737y = new t0.a(2056371718, new y(1), false);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final t0.a f27738z = new t0.a(866713612, new v(22), false);
    public static final t0.a A = new t0.a(43032141, new v(23), false);
    public static final t0.a B = new t0.a(381078818, new y(2), false);
    public static final t0.a C = new t0.a(-1230513983, new y(3), false);
    public static final t0.a D = new t0.a(1516463357, new y(4), false);
    public static final t0.a E = new t0.a(-667723276, new y(5), false);
    public static final t0.a F = new t0.a(506693123, new y(6), false);
    public static final t0.a G = new t0.a(2003255482, new w(19), false);
    public static final t0.a H = new t0.a(1469142976, new w(20), false);
    public static final t0.a I = new t0.a(-1911742651, new v(16), false);
    public static final t0.a J = new t0.a(763136462, new w(21), false);
    public static final t0.a K = new t0.a(1728627208, new v(17), false);
    public static final t0.a L = new t0.a(582086695, new v(18), false);
    public static final t0.a M = new t0.a(1005677431, new w(22), false);
    public static final t0.a N = new t0.a(-43168338, new w(23), false);
    public static final t0.a O = new t0.a(1238740494, new w(24), false);

    /* JADX WARN: Code duplicated, block: B:52:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0193 A[PHI: r1 r5
      0x0193: PHI (r1v4 boolean) = (r1v2 boolean), (r1v5 boolean) binds: [B:77:0x0247, B:69:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r5v11 java.lang.String) = (r5v4 java.lang.String), (r5v12 java.lang.String) binds: [B:77:0x0247, B:69:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x02a5 A[PHI: r1
      0x02a5: PHI (r1v9 boolean) = (r1v1 boolean), (r1v3 boolean), (r1v4 boolean), (r1v6 boolean), (r1v7 boolean), (r1v10 boolean) binds: [B:81:0x02a3, B:75:0x023a, B:70:0x0193, B:36:0x0118, B:32:0x00bd, B:26:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void A(String str, boolean z2, kg.a aVar, kg.a aVar2, l0.o oVar, int i4) throws Throwable {
        boolean z8;
        String str2;
        String str3;
        String str4;
        Object objI;
        Object objI2;
        oVar.X(1709136302);
        int i10 = (oVar.i(aVar2) ? 2048 : 1024) | i4 | (oVar.g(str) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.i(aVar) ? 256 : 128);
        if ((i10 & 1171) != 1170 || !oVar.E()) {
            switch (str.hashCode()) {
                case -1923613472:
                    z8 = false;
                    if (!str.equals("PURPUR")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802547137);
                        int i11 = i10 << 21;
                        n0.a(qf.c.f(R.string.pur_title, "Purpur server"), qf.c.f(R.string.pur_desc, "Paper with extra settings and gameplay options."), ii.q(), false, qf.c.f(R.string.rd_advanced, "Advanced"), "start_purpur", Integer.valueOf(R.drawable.engine_purpur), null, z2, aVar, aVar2, oVar, 199680 | (234881024 & i11) | (1879048192 & i11), (i10 >> 9) & 14, 128);
                        oVar.s(false);
                    }
                    break;
                case 72432886:
                    z8 = false;
                    str2 = str;
                    if (!str2.equals("LIGHT")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802563171);
                        int i12 = i10 << 21;
                        n0.a(qf.c.f(R.string.uh_light_title, "Light server"), qf.c.f(R.string.uh_light_desc, "For weaker phones: starts at once and needs a fraction of the memory. Most monsters and animals are still missing; no plugins."), cf.l3.D(), false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "start_light", Integer.valueOf(R.drawable.engine_pumpkin), "Pumpkin MC", z2, aVar, aVar2, oVar, (234881024 & i12) | 12782592 | (1879048192 & i12), (i10 >> 9) & 14, 0);
                        oVar.s(false);
                    }
                    break;
                case 75897196:
                    z8 = false;
                    if (!str.equals("PAPER")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802484363);
                        int i13 = i10 << 21;
                        n0.a(qf.c.f(R.string.t_c70f2bb9b3, "Paper server"), qf.c.f(R.string.uh_paper_desc, "The best choice for playing with friends. Supports plugins, and Java and Bedrock players can play together."), cf.c1.i(), true, qf.c.f(R.string.uh_tag_recommended, "Recommended"), "start_paper", Integer.valueOf(R.drawable.engine_paper), null, z2, aVar, aVar2, oVar, 199680 | (234881024 & i13) | (1879048192 & i13), (i10 >> 9) & 14, 128);
                        oVar.s(false);
                    }
                    break;
                case 486432582:
                    z8 = false;
                    str2 = str;
                    if (!str2.equals("BEDROCK")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802502885);
                        int i14 = i10 << 21;
                        n0.a(qf.c.f(R.string.uh_bedrock_title, "Bedrock server"), qf.c.f(R.string.bed109_server_desc, "Only for Minecraft Bedrock (phone, tablet, Windows). Java players cannot join and Paper plugins do not work. Friends must be on the same Wi-Fi."), rc.q(), false, qf.c.f(R.string.uh_tag_experimental, "Experimental"), "start_bedrock", Integer.valueOf(R.drawable.engine_bedrock), null, z2, aVar, aVar2, oVar, 199680 | (234881024 & i14) | (i14 & 1879048192), (i10 >> 9) & 14, 128);
                        oVar.s(false);
                    }
                    break;
                case 1815502446:
                    z8 = false;
                    if (!str.equals("RESTORE")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802583081);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.uh_restore_title);
                            } catch (Throwable th2) {
                                objI2 = cf.n5.i(th2);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str3 = (String) objI2;
                            if (str3 == null) {
                                str3 = "Restore from a backup";
                            }
                        } else {
                            str3 = "Restore from a backup";
                        }
                        String str5 = str3;
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.uh_restore_desc);
                            } catch (Throwable th3) {
                                objI = cf.n5.i(th3);
                            }
                            str4 = (String) (objI instanceof vf.h ? null : objI);
                            if (str4 == null) {
                                str4 = "A new Paper server from a world backup McHost saved on this phone.";
                            }
                        } else {
                            str4 = "A new Paper server from a world backup McHost saved on this phone.";
                        }
                        int i15 = i10 << 21;
                        n0.a(str5, str4, af.x2.j(), false, null, "start_restore", null, null, z2, aVar, aVar2, oVar, 199680 | (234881024 & i15) | (i15 & 1879048192), (i10 >> 9) & 14, 208);
                        oVar.s(false);
                    }
                    break;
                case 1945256955:
                    z8 = false;
                    if (!str.equals("MODPACK")) {
                        oVar.W(46333108);
                        oVar.s(z8);
                    } else {
                        oVar.W(1802526943);
                        int i16 = i10 << 21;
                        n0.a(qf.c.f(R.string.t_a13f267a53, "Modpack"), qf.c.f(R.string.uh_modpack_desc, "A ready-made set of mods. Players need the same modpack in their game."), a.a.e(), false, qf.c.f(R.string.uh_tag_mods, "Mods"), "start_modpack", Integer.valueOf(R.drawable.engine_modpack), null, z2, aVar, aVar2, oVar, 199680 | (234881024 & i16) | (1879048192 & i16), (i10 >> 9) & 14, 128);
                        oVar.s(false);
                    }
                    break;
                case 1999208305:
                    if (str.equals("CUSTOM")) {
                        oVar.W(1802596257);
                        int i17 = i10 << 21;
                        n0.a(qf.c.f(R.string.t_e84361dbc2, "Custom server JAR"), qf.c.f(R.string.uh_custom_desc, "For advanced users: your own server file."), ea.z.f(), false, qf.c.f(R.string.rd_advanced, "Advanced"), "start_custom", null, null, z2, aVar, aVar2, oVar, (i17 & 1879048192) | 199680 | (234881024 & i17), (i10 >> 9) & 14, 192);
                        oVar.s(false);
                        break;
                    }
                default:
                    z8 = false;
                    oVar.W(46333108);
                    oVar.s(z8);
                    break;
            }
        } else {
            oVar.Q();
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.o2(str, z2, aVar, aVar2, i4, 8);
        }
    }

    public static final void A0(String serverName, h6 h6Var, kg.a onBack, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(serverName, "serverName");
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar.X(618309703);
        if (((i4 | (oVar.g(serverName) ? 4 : 2) | (oVar.i(h6Var) ? 32 : 16) | (oVar.i(onBack) ? 256 : 128)) & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.d(1.0f), null, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, 692116258, new m6(onBack, serverName, h6Var)), oVar, 12583302, 122);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new m6(serverName, h6Var, onBack, i4);
        }
    }

    public static final void B(kg.c onStart, t0.a aVar, l0.o oVar, int i4) {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(onStart, "onStart");
        oVar.X(1164195079);
        if ((((oVar.i(onStart) ? 4 : 2) | i4) & 19) == 18 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            ea.z.a(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.d(1.0f), 12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), x0.b.f35285b, t0.f.b(oVar, 2074450653, new af.t0(11, onStart, aVar)), oVar2, 3126, 4);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q4(onStart, i4, 0, aVar);
        }
    }

    public static final void B0(xe.g gVar, kg.a onBack, l0.o oVar, int i4) {
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar.X(124457103);
        int i10 = (oVar.g(gVar) ? 4 : 2) | i4;
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            String str = gVar.f35954a;
            oVar.W(-1633490746);
            boolean zI = ((i10 & 14) == 4) | oVar.i(context);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            ag.c cVar = null;
            if (zI || objM == o0Var) {
                objM = new gf.h2(context, gVar, cVar, 6);
                oVar.i0(objM);
            }
            kg.e eVar = (kg.e) objM;
            oVar.s(false);
            oVar.W(-1928268701);
            oVar.W(-492369756);
            Object objM2 = oVar.M();
            if (objM2 == o0Var) {
                objM2 = l0.p.M(null, l0.o0.f26392e);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.t0 t0Var = (l0.t0) objM2;
            l0.p.h(str, new l0.d2(eVar, t0Var, cVar, 1), oVar);
            oVar.s(false);
            qf.a1.b(onBack, t0.f.b(oVar, 1606997111, new af.x0(23, gVar, onBack, t0Var)), oVar, 54);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q4(gVar, i4, 1, onBack);
        }
    }

    public static final void C(h1.f fVar, long j10, String str, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2 = oVar;
        oVar2.X(-132614025);
        int i10 = i4 | (oVar2.g(fVar) ? 4 : 2) | (oVar2.g(str) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            d1.m0 m0VarA = of.h0.a(6);
            x0.l lVar = x0.l.f35300a;
            float f10 = 5;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(androidx.room.p0.d(lVar, m0VarA), of.k.f28726c, d1.h0.f19312a), 8, f10);
            x0.f fVar2 = x0.b.F;
            x.d dVar = x.i.f35174a;
            x.f fVar3 = new x.f(f10);
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(fVar3, fVar2, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 14), j10, oVar2, (i10 & 14) | 3504, 0);
            j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24019n, oVar, ((i10 >> 6) & 14) | 384, 3072, 57338);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.x(fVar, j10, str, i4);
        }
    }

    public static final void C0(h1.f fVar, String str, String str2, String str3, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        boolean z2;
        l0.o oVar3 = oVar2;
        oVar3.X(-824671265);
        int i10 = i4 | (oVar3.g(fVar) ? 4 : 2) | (oVar3.g(str) ? 32 : 16) | (oVar3.g(str2) ? 256 : 128) | (oVar3.g(str3) ? 2048 : 1024) | (oVar3.g(oVar) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && oVar3.E()) {
            oVar3.Q();
        } else {
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.room.p0.d(oVar, of.h0.a(14)), of.k.f28725b, d1.h0.f19312a), 12);
            oVar3.W(-1746271574);
            boolean z8 = ((i10 & 112) == 32) | ((i10 & 896) == 256) | ((i10 & 7168) == 2048);
            Object objM = oVar3.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new af.u2(str, str2, 2, str3);
                oVar3.i0(objM);
            }
            oVar3.s(false);
            x0.o oVarA = y1.l.a(oVarJ, true, (kg.c) objM);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.a1.a(x8.b.e(10, oVar3, 693286680), x0.b.E, oVar3);
            oVar3.W(-1323940314);
            int i11 = oVar3.P;
            l0.e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar);
            } else {
                oVar3.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar3);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar3);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar3, i11, hVar3);
            }
            l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
            of.l.e(fVar, of.k.f28729f, of.k.f28732i, null, 36, oVar3, (i10 & 14) | 25008, 8);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar3.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar3);
            oVar3.W(-1323940314);
            int i12 = oVar3.P;
            l0.e1 e1VarO2 = oVar3.o();
            t0.a aVarH2 = q1.v0.h(layoutWeightElement);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar);
            } else {
                oVar3.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar3);
            l0.p.V(e1VarO2, hVar2, oVar3);
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar3, i12, hVar3);
            }
            l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
            l0.i2 i2Var = j0.d7.f24060a;
            a2.b0 b0Var = ((j0.c7) oVar3.l(i2Var)).f24019n;
            long j10 = of.k.f28743u;
            j0.a7.b(str, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, ((i10 >> 3) & 14) | 384, 0, 65530);
            j0.a7.b(str2, null, of.k.f28742t, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24013g, oVar2, ((i10 >> 6) & 14) | 196992, 0, 65498);
            oVar3 = oVar2;
            if (str3 == null) {
                oVar3.W(1727856173);
                oVar3.s(false);
                z2 = false;
            } else {
                oVar3.W(1727856174);
                j0.a7.b(str3, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(i2Var)).f24020o, oVar2, 384, 0, 65530);
                oVar3 = oVar2;
                z2 = false;
                oVar3.s(false);
            }
            l.c.w(oVar3, z2, true, z2, z2);
            l.c.w(oVar3, z2, true, z2, z2);
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u3(fVar, str, str2, str3, oVar, i4);
        }
    }

    public static final void D(xe.g gVar, l0.o oVar, int i4) throws Throwable {
        l0.t0 t0Var;
        l0.o oVar2 = oVar;
        oVar2.X(322333273);
        int i10 = i4 | (oVar2.g(gVar) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            Object objC = t.f.c(773894976, -492369756, oVar2);
            Object obj = l0.k.f26310a;
            if (objC == obj) {
                objC = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar = ((l0.w) objC).f26446a;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == obj) {
                objH = l0.p.M(null, l0.o0.f26392e);
                oVar2.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            oVar2.s(false);
            g4.x xVar = new g4.x(1, false);
            oVar2.W(-1224400529);
            boolean zI = ((i10 & 14) == 4) | oVar2.i(dVar) | oVar2.i(context);
            Object objM = oVar2.M();
            if (zI || objM == obj) {
                pf pfVar = new pf(dVar, context, gVar, t0Var2, 5);
                t0Var = t0Var2;
                oVar2.i0(pfVar);
                objM = pfVar;
            } else {
                t0Var = t0Var2;
            }
            oVar2.s(false);
            e.h hVarH = cf.l3.H(xVar, (kg.c) objM, oVar2, 0);
            oVar2.W(5004770);
            boolean zI2 = oVar2.i(hVarH);
            Object objM2 = oVar2.M();
            if (zI2 || objM2 == obj) {
                objM2 = new bf.a0(hVarH, 7);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            of.f0.j((kg.a) objM2, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, q.f27350b1, oVar2, 805306416, 508);
            String str = (String) t0Var.getValue();
            if (str == null) {
                oVar2.W(-915508166);
                oVar2.s(false);
            } else {
                oVar2.W(-915508165);
                j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(false);
            }
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.c1(gVar, i4, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    public static final void D0(xe.g gVar, l0.o oVar, int i4) throws Throwable {
        String strB;
        l0.t0 t0Var;
        boolean z2;
        xe.g gVar2;
        Object objI;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.k.f26310a;
        oVar2.X(368557592);
        int i10 = i4 | (oVar2.g(gVar) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
            gVar2 = gVar;
        } else {
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            String str = gVar.f35954a;
            oVar2.W(5004770);
            boolean zG = oVar2.g(str);
            Object objM = oVar2.M();
            if (zG || objM == o0Var) {
                qf.n3 n3Var = qf.n3.f30844a;
                objM = qf.n3.e(context, gVar.f35954a, System.currentTimeMillis());
                oVar2.i0(objM);
            }
            qf.q5 q5Var = (qf.q5) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var) {
                objH = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar2.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            oVar2.s(false);
            if (q5Var.f30976f.isEmpty()) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.pst_stats_empty);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    strB = (String) objI;
                    if (strB == null) {
                        strB = "No games yet. Statistics appear after friends play.";
                    }
                } else {
                    strB = "No games yet. Statistics appear after friends play.";
                }
            } else {
                Integer numValueOf = Integer.valueOf(q5Var.f30973c);
                Iterator it = q5Var.f30976f.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    i11 += ((qf.p5) it.next()).f30939c;
                }
                strB = qf.c.b(new Object[]{numValueOf, Integer.valueOf(i11)}, R.string.pst_stats_summary, "Most players at once: %1$s · Games: %2$s");
            }
            j0.a7.b(strB, null, q5Var.f30976f.isEmpty() ? of.k.f28743u : d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65530);
            oVar2 = oVar;
            oVar2.W(5004770);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var) {
                t0Var = t0Var2;
                objM2 = new x3(t0Var, 2);
                oVar2.i0(objM2);
            } else {
                t0Var = t0Var2;
            }
            oVar2.s(false);
            of.f0.j((kg.a) objM2, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "stats_open"), false, null, null, null, null, null, q.f27376i1, oVar2, 805306422, 508);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                Object objC = t.f.c(1996556448, 5004770, oVar2);
                if (objC == o0Var) {
                    objC = new x3(t0Var, 3);
                    oVar2.i0(objC);
                }
                z2 = false;
                oVar2.s(false);
                gVar2 = gVar;
                B0(gVar2, (kg.a) objC, oVar2, (i10 & 14) | 48);
            } else {
                z2 = false;
                gVar2 = gVar;
                oVar2.W(1763746186);
            }
            oVar2.s(z2);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.c1(gVar2, i4, 6);
        }
    }

    public static final void E(int i4, kg.a onClose, kg.c onStart, l0.o oVar) throws Throwable {
        kotlin.jvm.internal.m.f(onClose, "onClose");
        kotlin.jvm.internal.m.f(onStart, "onStart");
        oVar.X(-1160728589);
        if ((((oVar.i(onStart) ? 32 : 16) | i4) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.d(1.0f), null, ((j0.i1) oVar.l(j0.k1.f24278a)).f24213n, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, -850973170, new ff.l(onClose, onStart)), oVar, 12582918, 122);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ff.l(i4, onClose, onStart);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    public static final void E0(xe.i state, l0.o oVar, int i4) throws Throwable {
        vf.l lVar;
        String str;
        Object objI;
        l0.o oVar2;
        String str2;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        kotlin.jvm.internal.m.f(state, "state");
        oVar.X(555483012);
        if ((((oVar.e(state.ordinal()) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            int iOrdinal = state.ordinal();
            if (iOrdinal == 0) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_c689932b7d);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "OFFLINE";
                    }
                } else {
                    str = "OFFLINE";
                }
                lVar = new vf.l(str, new d1.u(of.k.f28726c), new d1.u(of.k.f28743u));
            } else if (iOrdinal == 1) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_f4f23bfd1b);
                    } catch (Throwable th3) {
                        objI2 = cf.n5.i(th3);
                    }
                    str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 == null) {
                        str2 = "STARTING";
                    }
                } else {
                    str2 = "STARTING";
                }
                long j10 = of.k.f28746x;
                lVar = new vf.l(str2, new d1.u(d1.u.c(0.15f, j10)), new d1.u(j10));
            } else if (iOrdinal == 2) {
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.t_d508ce0293);
                    } catch (Throwable th4) {
                        objI3 = cf.n5.i(th4);
                    }
                    str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                    if (str3 == null) {
                        str3 = "ONLINE";
                    }
                } else {
                    str3 = "ONLINE";
                }
                lVar = new vf.l(str3, new d1.u(of.k.f28732i), new d1.u(of.k.f28729f));
            } else {
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.t_7e359e47c9);
                    } catch (Throwable th5) {
                        objI4 = cf.n5.i(th5);
                    }
                    str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                    if (str4 == null) {
                        str4 = "CRASHED";
                    }
                } else {
                    str4 = "CRASHED";
                }
                lVar = new vf.l(str4, new d1.u(of.k.f28741s), new d1.u(of.k.f28748z));
            }
            oVar2 = oVar;
            of.l.k((String) lVar.f34455a, ((d1.u) lVar.f34457c).f19351a, ((d1.u) lVar.f34456b).f19351a, null, false, oVar2, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i4(state, i4, 0);
        }
    }

    public static final void F(int i4, int i10, kg.a aVar, l0.o oVar, boolean z2) throws Throwable {
        oVar.X(59959258);
        if ((((oVar.e(i4) ? 4 : 2) | i10 | (oVar.h(z2) ? 32 : 16)) & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            long j10 = of.k.f28748z;
            j0.k6.a(fillElement, of.h0.a(14), d1.u.c(0.055f, j10), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b((float) 1.5d, d1.u.c(0.45f, j10)), t0.f.b(oVar, 1061754911, new a5(i4, aVar, z2)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a5(i4, i10, aVar, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static final void F0(h6 h6Var, l0.o oVar, int i4) throws Throwable {
        String strU0;
        l0.o oVar2;
        oVar.X(201434462);
        if ((((oVar.i(h6Var) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            qf.q5 q5Var = h6Var.f27008a;
            int i10 = q5Var.f30973c;
            if (i10 > 0) {
                long j10 = q5Var.f30974d;
                if (j10 > 0) {
                    strU0 = U0(j10, h6Var.f27010c);
                } else {
                    strU0 = null;
                }
            } else {
                strU0 = null;
            }
            oVar2 = oVar;
            ea.z.a(androidx.compose.foundation.layout.c.f1153a, null, t0.f.b(oVar, 1091900232, new af.d1(2, th.F(new vf.l(v6.a.k(), qf.c.f(R.string.sst_uptime, "Total running time"), new vf.g(M0(q5Var.f30971a), null)), new vf.l(jg.o(), qf.c.f(R.string.sst_starts, "Server starts"), new vf.g(P0(q5Var.f30972b), null)), new vf.l(cf.n5.m(), qf.c.f(R.string.sst_peak, "Most players at once"), new vf.g(P0(i10), strU0)), new vf.l(cf.x5.j(), qf.c.f(R.string.sst_players, "Players"), new vf.g(P0(q5Var.f30976f.size()), null))))), oVar2, 3078, 6);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i6(h6Var, i4, 0);
        }
    }

    public static final void G(String text, l0.o oVar, int i4) throws Throwable {
        oVar.X(341503435);
        int i10 = (oVar.g(text) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            a2.b0 b0Var = new a2.b0(of.k.f28743u, cf.g1.j(11), null, f2.i.f21543c, 0L, cf.g1.j(15), 16646108);
            oVar.W(5004770);
            boolean z2 = (i10 & 14) == 4;
            Object objM = oVar.M();
            if (z2 || objM == l0.k.f26310a) {
                sg.i iVar = v2.f27641a;
                long j10 = of.k.f28729f;
                kotlin.jvm.internal.m.f(text, "text");
                a2.d dVar = new a2.d();
                dVar.f68a.append(text);
                for (vf.g gVar : rg.l.K(rg.l.H(sg.i.c(v2.f27641a, text), new kf.e0(18)))) {
                    pg.g gVar2 = (pg.g) gVar.f34445a;
                    String str = (String) gVar.f34446b;
                    a2.v vVar = new a2.v(j10, 0L, (f2.s) null, (f2.o) null, (f2.p) null, (f2.i) null, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, l2.j.f26517c, (d1.l0) null, 61438);
                    int i11 = gVar2.f29947a;
                    int i12 = gVar2.f29948b + 1;
                    dVar.a(vVar, i11, i12);
                    dVar.f71d.add(new a2.c(str, gVar2.f29947a, i12, "URL"));
                }
                objM = dVar.c();
                oVar.i0(objM);
            }
            oVar.s(false);
            f0.y0.c(androidx.compose.foundation.layout.a.n(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10, 7), t0.f.b(oVar, 785557640, new af.z0((a2.g) objM, text, b0Var, context, 9)), oVar, 54, 0);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(text, i4, 21);
        }
    }

    public static final void G0(boolean z2, kg.c onChange, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        x0.o oVar3;
        kotlin.jvm.internal.m.f(onChange, "onChange");
        oVar2.X(-722883543);
        int i10 = i4 | (oVar2.h(z2) ? 4 : 2) | (oVar2.i(onChange) ? 32 : 16) | 384;
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "modpack_tested_choice");
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(8);
            x.f fVar2 = new x.f(4);
            oVar2.W(1098475987);
            x.e0 e0VarC = x.c0.c(fVar, fVar2, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(e0VarC, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            oVar2.W(5004770);
            int i12 = i10 & 112;
            boolean z8 = i12 == 32;
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (z8 || objM == o0Var) {
                objM = new bf.b0(onChange, 10);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            of.f0.f(z2, (kg.a) objM, q.f27361e0, null, false, q.f27365f0, null, null, null, null, oVar2, (i10 & 14) | 196992, 4056);
            boolean z10 = !z2;
            oVar2.W(5004770);
            boolean z11 = i12 == 32;
            Object objM2 = oVar2.M();
            if (z11 || objM2 == o0Var) {
                objM2 = new bf.b0(onChange, 11);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            of.f0.f(z10, (kg.a) objM2, q.g0, null, false, null, null, null, null, null, oVar2, 384, 4088);
            l.c.w(oVar2, false, true, false, false);
            oVar3 = x0.l.f35300a;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(z2, onChange, oVar3, i4, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x037f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212  */
    public static final void H(gf.z zVar, String name, l0.o oVar, int i4) throws Throwable {
        boolean z2;
        String str;
        String str2;
        char c10;
        boolean z8;
        l0.o0 o0Var;
        gf.z zVar2;
        String strU;
        boolean z10;
        long j10;
        l0.t0 t0Var;
        int i10;
        l0.o0 o0Var2;
        int i11;
        boolean z11;
        Object objI;
        Object objI2;
        Object objI3;
        l0.o oVar2 = oVar;
        l0.o0 o0Var3 = l0.o0.f26392e;
        l0.o0 o0Var4 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(name, "name");
        oVar2.X(1539670378);
        int i12 = 2;
        int i13 = i4 | (oVar2.i(zVar) ? 4 : 2) | (oVar2.g(name) ? 32 : 16);
        int i14 = 18;
        if ((i13 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            zVar2 = zVar;
        } else {
            l0.t0 t0VarY = l0.p.y(zVar.F, oVar2);
            l0.t0 t0VarY2 = l0.p.y(zVar.H, oVar2);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            if (objM == o0Var4) {
                objM = l0.p.M(null, o0Var3);
                oVar2.i0(objM);
            }
            l0.t0 t0Var2 = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var4) {
                objH = l0.p.M(null, o0Var3);
                oVar2.i0(objH);
            }
            l0.t0 t0Var3 = (l0.t0) objH;
            oVar2.s(false);
            h.b bVar = new h.b("application/json");
            oVar2.W(-1633490746);
            boolean zI = oVar2.i(zVar);
            Object objM2 = oVar2.M();
            int i15 = 20;
            if (zI || objM2 == o0Var4) {
                objM2 = new af.t2(i15, t0Var3, zVar);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            e.h hVarH = cf.l3.H(bVar, (kg.c) objM2, oVar2, 0);
            g4.x xVar = new g4.x(i12);
            oVar2.W(5004770);
            Object objM3 = oVar2.M();
            if (objM3 == o0Var4) {
                objM3 = new af.z(t0Var2, i14);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            e.h hVarH2 = cf.l3.H(xVar, (kg.c) objM3, oVar2, 48);
            Collection collectionValues = ((Map) t0VarY.getValue()).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!wf.l.W(new tc[]{tc.H, tc.I, tc.L, tc.J, tc.K}).contains(((uc) it.next()).f5014b)) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(8, oVar2, -483455358);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.s.a(fVarE, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i16 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                l.c.r(i16, oVar2, i16, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI3 = context.getString(R.string.t_7eb65d7265);
                } catch (Throwable th2) {
                    objI3 = cf.n5.i(th2);
                }
                if (objI3 instanceof vf.h) {
                    objI3 = null;
                }
                str = (String) objI3;
                if (str == null) {
                    str = "Local server pack · Developer test";
                }
            } else {
                str = "Local server pack · Developer test";
            }
            e.h hVar2 = hVarH;
            l0.t0 t0Var4 = t0Var3;
            j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i, oVar, 0, 0, 65534);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.t_79ffcedd6a);
                } catch (Throwable th3) {
                    objI2 = cf.n5.i(th3);
                }
                Object obj = objI2;
                if (obj instanceof vf.h) {
                    obj = null;
                }
                str2 = (String) obj;
                if (str2 == null) {
                    str2 = "Import a complete prepared NeoForge 1.21.1, Forge 26.1 or Fabric server layout. Installer-only and client exports are not supported. Mods must come from a trusted author. Native compatibility is checked with limitations.";
                }
            } else {
                str2 = "Import a complete prepared NeoForge 1.21.1, Forge 26.1 or Fabric server layout. Installer-only and client exports are not supported. Mods must come from a trusted author. Native compatibility is checked with limitations.";
            }
            j0.a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65534);
            oVar.W(5004770);
            boolean zI2 = oVar.i(hVarH2);
            Object objM4 = oVar.M();
            if (zI2 || objM4 == o0Var4) {
                objM4 = new bf.a0(hVarH2, 2);
                oVar.i0(objM4);
            }
            oVar.s(false);
            boolean z12 = !z2;
            of.f0.j((kg.a) objM4, null, z12, null, null, null, null, null, q.A, oVar, 805306368, 506);
            oVar2 = oVar;
            if (((Uri) t0Var2.getValue()) != null) {
                oVar2.W(715745704);
                oVar2.W(-1746271574);
                boolean zI3 = oVar2.i(zVar) | ((i13 & 112) == 32);
                Object objM5 = oVar2.M();
                if (zI3 || objM5 == o0Var4) {
                    objM5 = new af.u0(zVar, name, t0Var2);
                    oVar2.i0(objM5);
                }
                oVar2.s(false);
                z8 = false;
                c10 = ' ';
                of.f0.a((kg.a) objM5, null, z12, null, null, null, null, q.B, oVar2, 805306368, 506);
            } else {
                c10 = ' ';
                z8 = false;
                oVar2.W(713484078);
            }
            oVar2.s(z8);
            String str3 = (String) t0VarY2.getValue();
            if (str3 == null) {
                oVar2.W(713501716);
                oVar2.s(z8);
                o0Var = o0Var4;
            } else {
                oVar2.W(713501717);
                o0Var = o0Var4;
                j0.a7.b(str3, null, ((j0.i1) oVar2.l(j0.k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131066);
                oVar2 = oVar;
                oVar2.s(false);
            }
            oVar2.W(715756532);
            for (uc ucVar : ((Map) t0VarY.getValue()).values()) {
                tc tcVar = ucVar.f5014b;
                tc tcVar2 = tc.H;
                if (tcVar == tcVar2) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI = context3.getString(R.string.t_62eaf56970);
                        } catch (Throwable th4) {
                            objI = cf.n5.i(th4);
                        }
                        Object obj2 = objI;
                        if (obj2 instanceof vf.h) {
                            obj2 = null;
                        }
                        strU = (String) obj2;
                        if (strU == null) {
                            strU = "Installation verified · first startup not yet tested";
                        }
                    } else {
                        strU = "Installation verified · first startup not yet tested";
                    }
                } else {
                    strU = sg.r.U(tcVar.name(), '_', c10);
                }
                j0.a7.b(strU, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                oVar2 = oVar;
                String str4 = ucVar.f5017e;
                if (str4 == null) {
                    oVar2.W(-328364090);
                } else {
                    oVar2.W(-328364089);
                    if (ucVar.f5014b == tcVar2) {
                        oVar2.W(-182649599);
                        j10 = ((j0.i1) oVar2.l(j0.k1.f24278a)).f24218s;
                        z10 = false;
                    } else {
                        z10 = false;
                        oVar2.W(-182648074);
                        j10 = ((j0.i1) oVar2.l(j0.k1.f24278a)).f24222w;
                    }
                    oVar2.s(z10);
                    j0.a7.b(str4, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131066);
                    oVar2 = oVar;
                }
                oVar2.s(false);
                oVar2.W(-1746271574);
                e.h hVar3 = hVar2;
                boolean zI4 = oVar2.i(ucVar) | oVar2.i(hVar3);
                Object objM6 = oVar2.M();
                l0.o0 o0Var5 = o0Var;
                if (zI4 || objM6 == o0Var5) {
                    t0Var = t0Var4;
                    i10 = 20;
                    objM6 = new af.r0(i10, ucVar, hVar3, t0Var);
                    oVar2.i0(objM6);
                } else {
                    t0Var = t0Var4;
                    i10 = 20;
                }
                oVar2.s(false);
                l0.t0 t0Var5 = t0Var;
                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.C, oVar2, 805306368, 510);
                if (wf.l.W(new tc[]{tcVar2, tc.I, tc.L, tc.J, tc.K}).contains(ucVar.f5014b)) {
                    o0Var2 = o0Var5;
                    hVar3 = hVar3;
                    oVar2.W(-327514317);
                    oVar2.s(false);
                } else {
                    oVar2.W(-327921781);
                    if (ucVar.f5016d > 0) {
                        oVar2.W(-327892331);
                        oVar2.W(5004770);
                        boolean zI5 = oVar2.i(ucVar);
                        Object objM7 = oVar2.M();
                        if (zI5 || objM7 == o0Var5) {
                            z11 = false;
                            objM7 = new o0(ucVar, 0);
                            oVar2.i0(objM7);
                        } else {
                            z11 = false;
                        }
                        oVar2.s(z11);
                        of.f0.i((kg.a) objM7, null, 0L, 0L, 0, oVar, 0, 30);
                        StringBuilder sb2 = new StringBuilder();
                        long j11 = 1048576;
                        sb2.append(ucVar.f5015c / j11);
                        sb2.append(" / ");
                        o0Var2 = o0Var5;
                        j0.a7.b(a4.a.g(ucVar.f5016d / j11, " MB", sb2), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                        oVar2 = oVar;
                        oVar2.s(false);
                    } else {
                        o0Var2 = o0Var5;
                        oVar2.W(1097807112);
                        of.f0.h(null, 0L, 0L, 0, oVar, 0, 15);
                        oVar2 = oVar;
                        oVar2.s(false);
                    }
                    oVar2.W(-1633490746);
                    boolean zI6 = oVar2.i(zVar) | oVar2.i(ucVar);
                    Object objM8 = oVar2.M();
                    if (zI6 || objM8 == o0Var2) {
                        i11 = 16;
                        objM8 = new af.c0(i11, zVar, ucVar);
                        oVar2.i0(objM8);
                    } else {
                        i11 = 16;
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.D, oVar2, 805306368, 510);
                    oVar2.s(false);
                }
                o0Var = o0Var2;
                hVar2 = hVar3;
                t0Var4 = t0Var5;
                c10 = ' ';
            }
            zVar2 = zVar;
            l.c.w(oVar2, false, false, true, false);
            oVar2.s(false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(zVar2, i4, 19, name);
        }
    }

    public static final void H0(x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        x0.o oVar3;
        oVar2.X(94204921);
        if (((i4 | 6) & 3) == 2 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            long j10 = of.k.f28732i;
            d1.m0 m0VarA = of.h0.a(10);
            oVar3 = x0.l.f35300a;
            j0.k6.a(t1.f0.A(oVar3, "modpack_tested_release"), m0VarA, j10, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, q.f27345a0, oVar2, 12583296, 120);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new gf.z2(i4, 1, oVar3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    public static final void I(int i4, h1.f fVar, String str, String str2, kg.a aVar, l0.o oVar) throws Throwable {
        int i10;
        String str3;
        String str4;
        Object objI;
        oVar.X(-1591340767);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.g(fVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            str3 = str2;
            i10 |= oVar.g(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.i(aVar) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.pst_locked);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str4 = (String) objI;
                if (str4 == null) {
                    str4 = "Available with Premium.";
                }
            } else {
                str4 = "Available with Premium.";
            }
            j0.k6.a(t1.f0.A(androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, new y1.g(0), aVar, 3), "premium_locked"), of.h0.a(16), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 1470185148, new u3(str3, aVar, fVar, str, sg.k.Y0(str4, '.', 12290, 2404, ' '))), oVar, 14156160, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.b0(fVar, str, str2, aVar, i4);
        }
    }

    public static final void I0(cf.m7 label, int i4, kg.a onTry, kg.a onDismiss, l0.o oVar, int i10) throws Throwable {
        kotlin.jvm.internal.m.f(label, "label");
        kotlin.jvm.internal.m.f(onTry, "onTry");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-691280892);
        if (((i10 | (oVar.g(label) ? 4 : 2) | (oVar.i(onTry) ? 256 : 128)) & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            j0.w.a(onDismiss, t0.f.b(oVar, 373221452, new af.y0(20, onTry)), t1.f0.A(x0.l.f35300a, "modpack_try_dialog"), t0.f.b(oVar, 1235055054, new af.y0(21, onDismiss)), null, q.f27357d0, t0.f.b(oVar, -1767161839, new bf.v(label, i4, 2)), of.h0.a(22), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102436278, 0, 15888);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.i(label, i4, onTry, onDismiss, i10);
        }
    }

    public static final void J(File file, kg.a onDismiss, l0.o oVar, int i4) throws Throwable {
        Object h2Var;
        l0.t0 t0Var;
        kg.a aVar;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(1702250378);
        if (((i4 | (oVar.i(file) ? 4 : 2)) & 19) == 18 && oVar.E()) {
            oVar.Q();
            aVar = onDismiss;
        } else {
            oVar.W(5004770);
            boolean zG = oVar.g(file);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            ag.c cVar = null;
            if (zG || objM == obj) {
                objM = l0.p.M(null, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var2 = (l0.t0) objM;
            oVar.s(false);
            oVar.W(5004770);
            boolean zG2 = oVar.g(file);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == obj) {
                objM2 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM2);
            }
            l0.t0 t0Var3 = (l0.t0) objM2;
            oVar.s(false);
            oVar.W(-1746271574);
            boolean zG3 = oVar.g(t0Var2) | oVar.i(file) | oVar.g(t0Var3);
            Object objM3 = oVar.M();
            if (zG3 || objM3 == obj) {
                t0Var = t0Var2;
                h2Var = new gf.h2(file, t0Var, t0Var3, cVar, 2);
                oVar.i0(h2Var);
            } else {
                h2Var = objM3;
                t0Var = t0Var2;
            }
            oVar.s(false);
            l0.p.h(file, (kg.e) h2Var, oVar);
            aVar = onDismiss;
            j0.w.a(aVar, t0.f.b(oVar, -411819566, new af.y0(17, onDismiss)), null, null, null, q.F, t0.f.b(oVar, 1725624663, new p0(t0Var, t0Var3, 0)), of.h0.a(22.0f), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432822, 0, 15900);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(file, aVar, i4, 20);
        }
    }

    public static final void J0(String str, l0.o oVar, int i4) throws Throwable {
        int i10;
        oVar.X(1837019443);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            long j10 = of.k.f28748z;
            j0.k6.a(fillElement, of.h0.a(12), d1.u.c(0.1f, j10), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.3f, j10)), t0.f.b(oVar, 680950350, new af.g0(str, 26)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l1(str, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:455:0x073c  */
    /* JADX WARN: Code duplicated, block: B:466:0x076d  */
    /* JADX WARN: Code duplicated, block: B:469:0x078a  */
    /* JADX WARN: Code duplicated, block: B:475:0x0797 A[PHI: r21
      0x0797: PHI (r21v8 boolean) = (r21v12 boolean), (r21v12 boolean), (r21v12 boolean), (r21v12 boolean), (r21v13 boolean) binds: [B:470:0x078c, B:471:0x078e, B:472:0x0790, B:473:0x0792, B:467:0x0787] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:477:0x079b  */
    /* JADX WARN: Code duplicated, block: B:481:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:483:0x07a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:490:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:493:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:495:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:497:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:498:0x07cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:501:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:502:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:503:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:504:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:507:0x0825 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:510:0x082b  */
    /* JADX WARN: Code duplicated, block: B:513:0x088e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:514:0x0890  */
    /* JADX WARN: Code duplicated, block: B:516:0x0894  */
    /* JADX WARN: Code duplicated, block: B:524:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:528:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:531:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:533:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:536:0x090d  */
    public static final void K(final xe.g config, final xe.i state, final kg.a onStartStop, final kg.a onOpenSettings, final kg.a onOpenFiles, final kg.a onDelete, final Float f10, final String str, final boolean z2, final boolean z8, final String str2, final String str3, final xe.j jVar, final kg.a onCopyAddress, final Context context, Boolean bool, boolean z10, kg.a aVar, final kg.a aVar2, final kg.a aVar3, kg.a aVar4, uc ucVar, boolean z11, kg.a aVar5, kg.a aVar6, boolean z12, boolean z13, df.b bVar, kg.c cVar, boolean z14, kg.a aVar7, kg.a aVar8, qf.a aVar9, kg.a aVar10, kg.a aVar11, Integer num, kg.a aVar12, ze.k0 k0Var, kg.a aVar13, boolean z15, l0.o oVar, final int i4, final int i10, final int i11, final int i12) throws Throwable {
        int i13;
        int i14;
        int i15;
        int i16;
        char c10;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        final kg.a aVar14;
        final kg.a aVar15;
        final kg.a aVar16;
        kg.a aVar17;
        kg.c cVar2;
        final kg.a aVar18;
        kg.a aVar19;
        kg.a aVar20;
        kg.a aVar21;
        l0.o0 o0Var;
        final xe.g gVar;
        String str4;
        final boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        final boolean z20;
        boolean z21;
        final boolean z22;
        int iOrdinal;
        long jC;
        long jC2;
        final File fileE;
        boolean zG;
        Object objM;
        boolean z23;
        Object objM2;
        final l0.t0 t0Var;
        boolean z24;
        final ze.k0 k0Var2;
        final kg.a aVar22;
        final boolean z25;
        final boolean z26;
        final boolean z27;
        final kg.c cVar3;
        final kg.a aVar23;
        final uc ucVar2;
        final kg.a aVar24;
        final kg.a aVar25;
        final kg.a aVar26;
        final kg.a aVar27;
        final kg.a aVar28;
        final boolean z28;
        final kg.a aVar29;
        final df.b bVar2;
        final kg.a aVar30;
        final boolean z29;
        final kg.a aVar31;
        final qf.a aVar32;
        final Boolean bool2;
        final boolean z30;
        final Integer num2;
        Object objC;
        l0.o0 o0Var2 = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(config, "config");
        String str5 = config.f35978z;
        xe.k kVar = config.f35958e;
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(onStartStop, "onStartStop");
        kotlin.jvm.internal.m.f(onOpenSettings, "onOpenSettings");
        kotlin.jvm.internal.m.f(onOpenFiles, "onOpenFiles");
        kotlin.jvm.internal.m.f(onDelete, "onDelete");
        kotlin.jvm.internal.m.f(onCopyAddress, "onCopyAddress");
        kotlin.jvm.internal.m.f(context, "context");
        oVar.X(5907826);
        char c11 = 4;
        int i35 = (oVar.g(config) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i35 |= oVar.e(state.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i35 |= oVar.i(onStartStop) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i35 |= oVar.i(onOpenSettings) ? 2048 : 1024;
        }
        int i36 = (oVar.i(onOpenFiles) ? 16384 : 8192) | i35 | (oVar.i(onDelete) ? 131072 : 65536) | (oVar.g(f10) ? 1048576 : 524288) | (oVar.g(str) ? 8388608 : 4194304);
        if ((i4 & 100663296) == 0) {
            i36 |= oVar.h(z2) ? 67108864 : 33554432;
        }
        int i37 = i36 | (oVar.h(z8) ? 536870912 : 268435456);
        if ((i10 & 6) == 0) {
            i13 = i10 | (oVar.g(str2) ? 4 : 2);
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= oVar.g(str3) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i13 |= oVar.i(jVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= oVar.i(onCopyAddress) ? 2048 : 1024;
        }
        int i38 = i13 | (oVar.i(context) ? 16384 : 8192);
        int i39 = i11 & 32768;
        if (i39 != 0) {
            i14 = i38 | 196608;
        } else {
            i14 = i38 | (oVar.g(bool) ? 131072 : 65536);
        }
        int i40 = i11 & 65536;
        if (i40 != 0) {
            i15 = i14 | 1572864;
        } else {
            i15 = i14 | (oVar.h(z10) ? 1048576 : 524288);
        }
        int i41 = i11 & 131072;
        if (i41 != 0) {
            i16 = i15 | 12582912;
        } else {
            i16 = i15 | (oVar.i(aVar) ? 8388608 : 4194304);
        }
        int i42 = i16 | (oVar.i(aVar2) ? 67108864 : 33554432) | (oVar.i(aVar3) ? 536870912 : 268435456);
        int i43 = i11 & 1048576;
        if (i43 != 0) {
            c10 = 6;
        } else {
            c10 = oVar.i(aVar4) ? (char) 4 : (char) 2;
        }
        int i44 = i11 & 2097152;
        if (i44 != 0) {
            i17 = c10 | '0';
        } else {
            i17 = c10 | (oVar.i(ucVar) ? ' ' : (char) 16);
        }
        int i45 = i17;
        int i46 = i11 & 4194304;
        if (i46 != 0) {
            i18 = i45 | 384;
        } else {
            i18 = i45 | (oVar.h(z11) ? 256 : 128);
        }
        int i47 = i11 & 8388608;
        if (i47 != 0) {
            i19 = i18 | 3072;
        } else {
            i19 = i18 | (oVar.i(aVar5) ? 2048 : 1024);
        }
        int i48 = i11 & 16777216;
        if (i48 != 0) {
            i20 = i19 | 24576;
        } else {
            i20 = i19 | (oVar.i(aVar6) ? 16384 : 8192);
        }
        int i49 = i11 & 33554432;
        if (i49 != 0) {
            i21 = i20 | 196608;
        } else {
            i21 = i20 | (oVar.h(z12) ? 131072 : 65536);
        }
        int i50 = i11 & 67108864;
        if (i50 != 0) {
            i22 = i21 | 1572864;
        } else {
            i22 = i21 | (oVar.h(z13) ? 1048576 : 524288);
        }
        int i51 = i11 & 134217728;
        if (i51 != 0) {
            i23 = i22 | 12582912;
        } else {
            i23 = i22 | (oVar.g(bVar) ? 8388608 : 4194304);
        }
        int i52 = i11 & 268435456;
        if (i52 != 0) {
            i24 = i23 | 100663296;
        } else {
            i24 = i23 | (oVar.i(cVar) ? 67108864 : 33554432);
        }
        int i53 = i11 & 536870912;
        if (i53 != 0) {
            i25 = i24 | 805306368;
        } else {
            i25 = i24 | (oVar.h(z14) ? 536870912 : 268435456);
        }
        int i54 = i11 & 1073741824;
        if (i54 != 0) {
            c11 = 6;
        } else if (!oVar.i(aVar7)) {
            c11 = 2;
        }
        int i55 = i12 & 1;
        if (i55 != 0) {
            i26 = c11 | '0';
        } else {
            i26 = c11 | (oVar.i(aVar8) ? ' ' : (char) 16);
        }
        int i56 = i26;
        int i57 = i12 & 2;
        if (i57 != 0) {
            i27 = i56 | 384;
        } else {
            i27 = i56 | (oVar.e(aVar9 == null ? -1 : aVar9.ordinal()) ? (char) 256 : (char) 128);
        }
        int i58 = i12 & 4;
        if (i58 != 0) {
            i28 = i27 | 3072;
        } else {
            i28 = i27 | (oVar.i(aVar10) ? (char) 2048 : (char) 1024);
        }
        int i59 = i12 & 8;
        if (i59 != 0) {
            i29 = i28 | 24576;
        } else {
            i29 = i28 | (oVar.i(aVar11) ? (char) 16384 : (char) 8192);
        }
        int i60 = i12 & 16;
        if (i60 != 0) {
            i30 = i29 | 196608;
        } else {
            i30 = i29 | (oVar.g(num) ? (char) 0 : (char) 0);
        }
        int i61 = i12 & 32;
        if (i61 != 0) {
            i31 = i30 | 1572864;
        } else {
            i31 = i30 | (oVar.i(aVar12) ? (char) 0 : (char) 0);
        }
        int i62 = i12 & 64;
        if (i62 != 0) {
            i32 = i31 | 12582912;
        } else {
            i32 = i31 | (oVar.g(k0Var) ? (char) 0 : (char) 0);
        }
        int i63 = i12 & 128;
        if (i63 != 0) {
            i33 = i32 | 100663296;
        } else {
            i33 = i32 | (oVar.i(aVar13) ? (char) 0 : (char) 0);
        }
        int i64 = i12 & 256;
        if (i64 != 0) {
            i34 = i33 | 805306368;
        } else {
            i34 = i33 | (oVar.h(z15) ? (char) 0 : (char) 0);
        }
        if ((i37 & 306783379) == 306783378 && (i42 & 306783379) == 306783378 && (i25 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && oVar.E()) {
            oVar.Q();
            bool2 = bool;
            z27 = z10;
            aVar25 = aVar;
            aVar24 = aVar4;
            ucVar2 = ucVar;
            z29 = z11;
            aVar28 = aVar5;
            aVar29 = aVar6;
            z28 = z12;
            z30 = z13;
            bVar2 = bVar;
            cVar3 = cVar;
            z25 = z14;
            aVar26 = aVar7;
            aVar27 = aVar8;
            aVar32 = aVar9;
            aVar23 = aVar10;
            aVar31 = aVar11;
            num2 = num;
            aVar30 = aVar12;
            k0Var2 = k0Var;
            aVar22 = aVar13;
            z26 = z15;
        } else {
            final Boolean bool3 = i39 != 0 ? null : bool;
            boolean z31 = i40 != 0 ? false : z10;
            l0.o0 o0Var3 = l0.k.f26310a;
            if (i41 != 0) {
                oVar.W(1849434622);
                Object objM3 = oVar.M();
                if (objM3 == o0Var3) {
                    objM3 = new af.w0(8);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                aVar14 = (kg.a) objM3;
            } else {
                aVar14 = aVar;
            }
            if (i43 != 0) {
                oVar.W(1849434622);
                Object objM4 = oVar.M();
                if (objM4 == o0Var3) {
                    objM4 = new af.w0(8);
                    oVar.i0(objM4);
                }
                oVar.s(false);
                aVar15 = (kg.a) objM4;
            } else {
                aVar15 = aVar4;
            }
            final uc ucVar3 = i44 != 0 ? null : ucVar;
            final boolean z32 = i46 != 0 ? false : z11;
            if (i47 != 0) {
                oVar.W(1849434622);
                Object objM5 = oVar.M();
                if (objM5 == o0Var3) {
                    objM5 = new af.w0(8);
                    oVar.i0(objM5);
                }
                oVar.s(false);
                aVar16 = (kg.a) objM5;
            } else {
                aVar16 = aVar5;
            }
            if (i48 != 0) {
                oVar.W(1849434622);
                Object objM6 = oVar.M();
                if (objM6 == o0Var3) {
                    objM6 = new af.w0(8);
                    oVar.i0(objM6);
                }
                aVar17 = (kg.a) objM6;
                oVar.s(false);
            } else {
                aVar17 = aVar6;
            }
            final boolean z33 = i49 != 0 ? false : z12;
            final boolean z34 = i50 != 0 ? false : z13;
            df.b bVar3 = i51 != 0 ? null : bVar;
            final kg.a aVar33 = aVar17;
            if (i52 != 0) {
                oVar.W(1849434622);
                Object objM7 = oVar.M();
                if (objM7 == o0Var3) {
                    objM7 = new e4(3);
                    oVar.i0(objM7);
                }
                cVar2 = (kg.c) objM7;
                oVar.s(false);
            } else {
                bVar3 = bVar3;
                cVar2 = cVar;
            }
            boolean z35 = i53 != 0 ? false : z14;
            final kg.c cVar4 = cVar2;
            if (i54 != 0) {
                oVar.W(1849434622);
                Object objM8 = oVar.M();
                if (objM8 == o0Var3) {
                    objM8 = new af.w0(8);
                    oVar.i0(objM8);
                }
                oVar.s(false);
                aVar18 = (kg.a) objM8;
            } else {
                z35 = z35;
                aVar18 = aVar7;
            }
            final kg.a aVar34 = i55 != 0 ? null : aVar8;
            qf.a aVar35 = i57 != 0 ? qf.a.f30489a : aVar9;
            if (i58 != 0) {
                oVar.W(1849434622);
                Object objM9 = oVar.M();
                if (objM9 == o0Var3) {
                    objM9 = new af.w0(8);
                    oVar.i0(objM9);
                }
                aVar19 = (kg.a) objM9;
                oVar.s(false);
            } else {
                aVar35 = aVar35;
                aVar19 = aVar10;
            }
            if (i59 != 0) {
                oVar.W(1849434622);
                Object objM10 = oVar.M();
                if (objM10 == o0Var3) {
                    objM10 = new af.w0(8);
                    oVar.i0(objM10);
                }
                aVar20 = (kg.a) objM10;
                oVar.s(false);
            } else {
                aVar19 = aVar19;
                aVar20 = aVar11;
            }
            Integer num3 = i60 != 0 ? null : num;
            final kg.a aVar36 = i61 != 0 ? null : aVar12;
            ze.k0 k0Var3 = i62 != 0 ? null : k0Var;
            final kg.a aVar37 = aVar20;
            if (i63 != 0) {
                oVar.W(1849434622);
                Object objM11 = oVar.M();
                if (objM11 == o0Var3) {
                    objM11 = new af.w0(8);
                    oVar.i0(objM11);
                }
                aVar21 = (kg.a) objM11;
                oVar.s(false);
            } else {
                num3 = num3;
                aVar21 = aVar13;
            }
            boolean z36 = i64 != 0 ? false : z15;
            final kg.a aVarF = jf.a.f(oVar);
            final kg.a aVar38 = aVar21;
            oVar.W(1849434622);
            Object objM12 = oVar.M();
            if (objM12 == o0Var3) {
                o0Var = o0Var2;
                objM12 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM12);
            } else {
                o0Var = o0Var2;
            }
            final l0.t0 t0Var2 = (l0.t0) objM12;
            oVar.s(false);
            if (((Boolean) t0Var2.getValue()).booleanValue()) {
                Object objC2 = t.f.c(1382503332, 5004770, oVar);
                if (objC2 == o0Var3) {
                    objC2 = new x3(t0Var2, 23);
                    oVar.i0(objC2);
                }
                oVar.s(false);
                x6.s(config, (kg.a) objC2, false, null, oVar, (i37 & 14) | 48, 12);
                gVar = config;
                oVar.s(false);
            } else {
                gVar = config;
                oVar.W(-92021616);
                oVar.s(false);
            }
            final boolean z37 = state == xe.i.f35982c || state == xe.i.f35981b;
            boolean z38 = (str == null || (str != null && sg.k.e0(str, "failed", true))) ? false : true;
            oVar.W(1849434622);
            Object objM13 = oVar.M();
            final boolean z39 = z38;
            if (objM13 == o0Var3) {
                String[] SUPPORTED_64_BIT_ABIS = Build.SUPPORTED_64_BIT_ABIS;
                kotlin.jvm.internal.m.e(SUPPORTED_64_BIT_ABIS, "SUPPORTED_64_BIT_ABIS");
                String str6 = (String) wf.l.J(SUPPORTED_64_BIT_ABIS);
                String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
                kotlin.jvm.internal.m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                objM13 = Boolean.valueOf(kotlin.jvm.internal.m.a(str6, "arm64-v8a") || kotlin.jvm.internal.m.a((String) wf.l.J(SUPPORTED_ABIS), "arm64-v8a"));
                oVar.i0(objM13);
            }
            final boolean zBooleanValue = ((Boolean) objM13).booleanValue();
            oVar.s(false);
            oVar.W(1849434622);
            Object objM14 = oVar.M();
            if (objM14 == o0Var3) {
                String[] SUPPORTED_ABIS2 = Build.SUPPORTED_ABIS;
                kotlin.jvm.internal.m.e(SUPPORTED_ABIS2, "SUPPORTED_ABIS");
                String strO = wf.l.O(SUPPORTED_ABIS2, 63);
                if (sg.k.s0(strO)) {
                    strO = "unknown";
                }
                objM14 = qf.c.b(new Object[]{strO}, R.string.abi_required, "Server hosting needs a native arm64-v8a Android device. This device reports: %1$s.");
                oVar.i0(objM14);
            }
            String str7 = (String) objM14;
            oVar.s(false);
            xe.k kVar2 = xe.k.f35999e;
            final boolean z40 = kVar == kVar2;
            if (z40) {
                str4 = str7;
                z16 = false;
            } else {
                String str8 = gVar.f35955b;
                if (kVar == kVar2) {
                    str4 = str7;
                } else {
                    str4 = str7;
                    if (wf.l.W(new xe.k[]{xe.k.f35997c, xe.k.f35998d}).contains(kVar) || sg.r.R(str8, "Server needs JAR") || sg.r.R(str8, "Paper server needs JAR")) {
                        z16 = true;
                    }
                }
                z16 = false;
            }
            boolean zE0 = wf.m.e0(wf.l.W(new String[]{"RESOLVING", "DOWNLOADING", "VERIFYING"}), str5);
            if (gVar.E != null) {
                z17 = zE0;
                if (!kotlin.jvm.internal.m.a(gVar.F, "READY")) {
                    z18 = false;
                }
                if (z18) {
                    z19 = z18;
                } else {
                    z19 = z18;
                    z20 = wf.m.e0(wf.l.W(new String[]{"FAILED", "CANCELLED", "INTERRUPTED", "UNSUPPORTED"}), gVar.F);
                    if (str5 != null || kotlin.jvm.internal.m.a(str5, "READY")) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    if (z20 || !z19 || !z21 || z40 || z16 || !(zBooleanValue || z37)) {
                        z22 = false;
                    } else {
                        z22 = true;
                    }
                    iOrdinal = state.ordinal();
                    if (iOrdinal != 1) {
                        jC = d1.u.c(0.5f, of.k.f28746x);
                    } else if (iOrdinal != 2) {
                        jC = of.k.f28730g;
                    } else if (iOrdinal != 3) {
                        jC = d1.u.c(0.6f, of.k.f28748z);
                    } else if (!z16 || z40) {
                        jC = d1.u.c(0.45f, of.k.f28748z);
                    } else {
                        jC = of.k.f28725b;
                    }
                    l0.i2 i2Var = jf.o.f25047a;
                    final boolean z41 = z17;
                    l0.h2 h2VarA = s.j0.a(jC, t.c.p(((jf.i) oVar.l(i2Var)).a(420), 0, null, 6), "managed_server_border", oVar, 384, 8);
                    if (!z16 || z40) {
                        jC2 = d1.u.c(0.055f, of.k.f28748z);
                    } else {
                        jC2 = of.k.f28725b;
                    }
                    l0.h2 h2VarA2 = s.j0.a(jC2, t.c.p(((jf.i) oVar.l(i2Var)).a(420), 0, null, 6), "managed_server_color", oVar, 384, 8);
                    new cf.p4();
                    fileE = cf.p4.E(context, gVar);
                    final File file = new File(fileE, "server-icon.png");
                    String path = fileE.getPath();
                    String str9 = gVar.f35972t;
                    oVar.W(-1633490746);
                    zG = oVar.g(path) | oVar.g(str9);
                    objM = oVar.M();
                    if (zG || objM == o0Var3) {
                        if (kVar == xe.k.f35996b || gVar.E != null) {
                            z23 = false;
                        } else {
                            String str10 = gVar.f35972t;
                            if (str10 == null) {
                                str10 = "server.jar";
                            }
                            if (new File(fileE, str10).length() == 93876523) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                        }
                        objM = Boolean.valueOf(z23);
                        oVar.i0(objM);
                    }
                    final boolean zBooleanValue2 = ((Boolean) objM).booleanValue();
                    oVar.s(false);
                    oVar.W(1849434622);
                    objM2 = oVar.M();
                    if (objM2 == o0Var3) {
                        objM2 = l0.p.M(Boolean.FALSE, o0Var);
                        oVar.i0(objM2);
                    }
                    t0Var = (l0.t0) objM2;
                    oVar.s(false);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        objC = t.f.c(1382587397, 5004770, oVar);
                        if (objC == o0Var3) {
                            objC = new x3(t0Var, 24);
                            oVar.i0(objC);
                        }
                        z24 = false;
                        oVar.s(false);
                        J(fileE, (kg.a) objC, oVar, 48);
                    } else {
                        z24 = false;
                        oVar.W(-89414640);
                    }
                    oVar.s(z24);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    long j10 = ((d1.u) h2VarA2.getValue()).f19351a;
                    d1.m0 m0VarA = of.h0.a(20);
                    u.n nVarB = pj.b(2, ((d1.u) h2VarA.getValue()).f19351a);
                    final qf.a aVar39 = aVar35;
                    final kg.a aVar40 = aVar19;
                    final Integer num4 = num3;
                    final String str11 = str4;
                    final ze.k0 k0Var4 = k0Var3;
                    final boolean z42 = z19;
                    final boolean z43 = z31;
                    final df.b bVar4 = bVar3;
                    final boolean z44 = z35;
                    final boolean z45 = z36;
                    j0.k6.a(fillElement, m0VarA, j10, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB, t0.f.b(oVar, 1755353463, new kg.e() { // from class: lf.u4
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            int iIntValue = ((Integer) obj2).intValue();
                            x.L(z37, num4, z2, state, z41, gVar, z39, f10, str, zBooleanValue, str11, z40, z16, k0Var4, aVar38, aVar37, z22, z44, z45, z43, zBooleanValue2, str2, bVar4, onCopyAddress, cVar4, str3, aVar39, aVar40, z42, onStartStop, ucVar3, aVar15, aVar36, z20, z32, bool3, aVar14, aVar3, jVar, z8, aVarF, aVar18, file, fileE, aVar34, aVar16, z33, aVar33, z34, onDelete, context, t0Var, t0Var2, onOpenFiles, onOpenSettings, aVar2, (l0.o) obj, iIntValue);
                            return vf.r.f34459a;
                        }
                    }), oVar, 12582918, 56);
                    k0Var2 = k0Var4;
                    aVar22 = aVar38;
                    z25 = z44;
                    z26 = z45;
                    z27 = z43;
                    cVar3 = cVar4;
                    aVar23 = aVar40;
                    ucVar2 = ucVar3;
                    aVar24 = aVar15;
                    aVar25 = aVar14;
                    aVar26 = aVar18;
                    aVar27 = aVar34;
                    aVar28 = aVar16;
                    z28 = z33;
                    aVar29 = aVar33;
                    bVar2 = bVar4;
                    aVar30 = aVar36;
                    z29 = z32;
                    aVar31 = aVar37;
                    aVar32 = aVar39;
                    bool2 = bool3;
                    z30 = z34;
                    num2 = num4;
                }
                if (!z39 || z2 || z8 || z17) {
                }
                if (str5 != null) {
                    z21 = true;
                } else {
                    z21 = true;
                }
                if (z20) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                iOrdinal = state.ordinal();
                if (iOrdinal != 1) {
                    jC = d1.u.c(0.5f, of.k.f28746x);
                } else if (iOrdinal != 2) {
                    jC = of.k.f28730g;
                } else if (iOrdinal != 3) {
                    jC = d1.u.c(0.6f, of.k.f28748z);
                } else if (z16) {
                    jC = d1.u.c(0.45f, of.k.f28748z);
                } else {
                    jC = d1.u.c(0.45f, of.k.f28748z);
                }
                l0.i2 i2Var2 = jf.o.f25047a;
                final boolean z46 = z17;
                l0.h2 h2VarA3 = s.j0.a(jC, t.c.p(((jf.i) oVar.l(i2Var2)).a(420), 0, null, 6), "managed_server_border", oVar, 384, 8);
                if (z16) {
                    jC2 = d1.u.c(0.055f, of.k.f28748z);
                } else {
                    jC2 = d1.u.c(0.055f, of.k.f28748z);
                }
                l0.h2 h2VarA4 = s.j0.a(jC2, t.c.p(((jf.i) oVar.l(i2Var2)).a(420), 0, null, 6), "managed_server_color", oVar, 384, 8);
                new cf.p4();
                fileE = cf.p4.E(context, gVar);
                final File file2 = new File(fileE, "server-icon.png");
                String path2 = fileE.getPath();
                String str12 = gVar.f35972t;
                oVar.W(-1633490746);
                zG = oVar.g(path2) | oVar.g(str12);
                objM = oVar.M();
                if (zG) {
                    if (kVar == xe.k.f35996b) {
                        z23 = false;
                    } else {
                        z23 = false;
                    }
                    objM = Boolean.valueOf(z23);
                    oVar.i0(objM);
                } else {
                    if (kVar == xe.k.f35996b) {
                        z23 = false;
                    } else {
                        z23 = false;
                    }
                    objM = Boolean.valueOf(z23);
                    oVar.i0(objM);
                }
                final boolean zBooleanValue3 = ((Boolean) objM).booleanValue();
                oVar.s(false);
                oVar.W(1849434622);
                objM2 = oVar.M();
                if (objM2 == o0Var3) {
                    objM2 = l0.p.M(Boolean.FALSE, o0Var);
                    oVar.i0(objM2);
                }
                t0Var = (l0.t0) objM2;
                oVar.s(false);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    objC = t.f.c(1382587397, 5004770, oVar);
                    if (objC == o0Var3) {
                        objC = new x3(t0Var, 24);
                        oVar.i0(objC);
                    }
                    z24 = false;
                    oVar.s(false);
                    J(fileE, (kg.a) objC, oVar, 48);
                } else {
                    z24 = false;
                    oVar.W(-89414640);
                }
                oVar.s(z24);
                FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                long j11 = ((d1.u) h2VarA4.getValue()).f19351a;
                d1.m0 m0VarA2 = of.h0.a(20);
                u.n nVarB2 = pj.b(2, ((d1.u) h2VarA3.getValue()).f19351a);
                final qf.a aVar310 = aVar35;
                final kg.a aVar41 = aVar19;
                final Integer num5 = num3;
                final String str13 = str4;
                final ze.k0 k0Var5 = k0Var3;
                final boolean z47 = z19;
                final boolean z48 = z31;
                final df.b bVar5 = bVar3;
                final boolean z49 = z35;
                final boolean z410 = z36;
                j0.k6.a(fillElement2, m0VarA2, j11, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB2, t0.f.b(oVar, 1755353463, new kg.e() { // from class: lf.u4
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        int iIntValue = ((Integer) obj2).intValue();
                        x.L(z37, num5, z2, state, z46, gVar, z39, f10, str, zBooleanValue, str13, z40, z16, k0Var5, aVar38, aVar37, z22, z49, z410, z48, zBooleanValue3, str2, bVar5, onCopyAddress, cVar4, str3, aVar310, aVar41, z47, onStartStop, ucVar3, aVar15, aVar36, z20, z32, bool3, aVar14, aVar3, jVar, z8, aVarF, aVar18, file2, fileE, aVar34, aVar16, z33, aVar33, z34, onDelete, context, t0Var, t0Var2, onOpenFiles, onOpenSettings, aVar2, (l0.o) obj, iIntValue);
                        return vf.r.f34459a;
                    }
                }), oVar, 12582918, 56);
                k0Var2 = k0Var5;
                aVar22 = aVar38;
                z25 = z49;
                z26 = z410;
                z27 = z48;
                cVar3 = cVar4;
                aVar23 = aVar41;
                ucVar2 = ucVar3;
                aVar24 = aVar15;
                aVar25 = aVar14;
                aVar26 = aVar18;
                aVar27 = aVar34;
                aVar28 = aVar16;
                z28 = z33;
                aVar29 = aVar33;
                bVar2 = bVar5;
                aVar30 = aVar36;
                z29 = z32;
                aVar31 = aVar37;
                aVar32 = aVar310;
                bool2 = bool3;
                z30 = z34;
                num2 = num5;
            } else {
                z17 = zE0;
            }
            z18 = true;
            if (z18) {
                z19 = z18;
                if (wf.m.e0(wf.l.W(new String[]{"FAILED", "CANCELLED", "INTERRUPTED", "UNSUPPORTED"}), gVar.F)) {
                }
                if (str5 != null) {
                    z21 = true;
                } else {
                    z21 = true;
                }
                if (z20) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                iOrdinal = state.ordinal();
                if (iOrdinal != 1) {
                    jC = d1.u.c(0.5f, of.k.f28746x);
                } else if (iOrdinal != 2) {
                    jC = of.k.f28730g;
                } else if (iOrdinal != 3) {
                    jC = d1.u.c(0.6f, of.k.f28748z);
                } else if (z16) {
                    jC = d1.u.c(0.45f, of.k.f28748z);
                } else {
                    jC = d1.u.c(0.45f, of.k.f28748z);
                }
                l0.i2 i2Var3 = jf.o.f25047a;
                final boolean z411 = z17;
                l0.h2 h2VarA5 = s.j0.a(jC, t.c.p(((jf.i) oVar.l(i2Var3)).a(420), 0, null, 6), "managed_server_border", oVar, 384, 8);
                if (z16) {
                    jC2 = d1.u.c(0.055f, of.k.f28748z);
                } else {
                    jC2 = d1.u.c(0.055f, of.k.f28748z);
                }
                l0.h2 h2VarA6 = s.j0.a(jC2, t.c.p(((jf.i) oVar.l(i2Var3)).a(420), 0, null, 6), "managed_server_color", oVar, 384, 8);
                new cf.p4();
                fileE = cf.p4.E(context, gVar);
                final File file3 = new File(fileE, "server-icon.png");
                String path3 = fileE.getPath();
                String str14 = gVar.f35972t;
                oVar.W(-1633490746);
                zG = oVar.g(path3) | oVar.g(str14);
                objM = oVar.M();
                if (zG) {
                    if (kVar == xe.k.f35996b) {
                        z23 = false;
                    } else {
                        z23 = false;
                    }
                    objM = Boolean.valueOf(z23);
                    oVar.i0(objM);
                } else {
                    if (kVar == xe.k.f35996b) {
                        z23 = false;
                    } else {
                        z23 = false;
                    }
                    objM = Boolean.valueOf(z23);
                    oVar.i0(objM);
                }
                final boolean zBooleanValue4 = ((Boolean) objM).booleanValue();
                oVar.s(false);
                oVar.W(1849434622);
                objM2 = oVar.M();
                if (objM2 == o0Var3) {
                    objM2 = l0.p.M(Boolean.FALSE, o0Var);
                    oVar.i0(objM2);
                }
                t0Var = (l0.t0) objM2;
                oVar.s(false);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    objC = t.f.c(1382587397, 5004770, oVar);
                    if (objC == o0Var3) {
                        objC = new x3(t0Var, 24);
                        oVar.i0(objC);
                    }
                    z24 = false;
                    oVar.s(false);
                    J(fileE, (kg.a) objC, oVar, 48);
                } else {
                    z24 = false;
                    oVar.W(-89414640);
                }
                oVar.s(z24);
                FillElement fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                long j12 = ((d1.u) h2VarA6.getValue()).f19351a;
                d1.m0 m0VarA3 = of.h0.a(20);
                u.n nVarB3 = pj.b(2, ((d1.u) h2VarA5.getValue()).f19351a);
                final qf.a aVar311 = aVar35;
                final kg.a aVar42 = aVar19;
                final Integer num6 = num3;
                final String str15 = str4;
                final ze.k0 k0Var6 = k0Var3;
                final boolean z412 = z19;
                final boolean z413 = z31;
                final df.b bVar6 = bVar3;
                final boolean z414 = z35;
                final boolean z415 = z36;
                j0.k6.a(fillElement3, m0VarA3, j12, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB3, t0.f.b(oVar, 1755353463, new kg.e() { // from class: lf.u4
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        int iIntValue = ((Integer) obj2).intValue();
                        x.L(z37, num6, z2, state, z411, gVar, z39, f10, str, zBooleanValue, str15, z40, z16, k0Var6, aVar38, aVar37, z22, z414, z415, z413, zBooleanValue4, str2, bVar6, onCopyAddress, cVar4, str3, aVar311, aVar42, z412, onStartStop, ucVar3, aVar15, aVar36, z20, z32, bool3, aVar14, aVar3, jVar, z8, aVarF, aVar18, file3, fileE, aVar34, aVar16, z33, aVar33, z34, onDelete, context, t0Var, t0Var2, onOpenFiles, onOpenSettings, aVar2, (l0.o) obj, iIntValue);
                        return vf.r.f34459a;
                    }
                }), oVar, 12582918, 56);
                k0Var2 = k0Var6;
                aVar22 = aVar38;
                z25 = z414;
                z26 = z415;
                z27 = z413;
                cVar3 = cVar4;
                aVar23 = aVar42;
                ucVar2 = ucVar3;
                aVar24 = aVar15;
                aVar25 = aVar14;
                aVar26 = aVar18;
                aVar27 = aVar34;
                aVar28 = aVar16;
                z28 = z33;
                aVar29 = aVar33;
                bVar2 = bVar6;
                aVar30 = aVar36;
                z29 = z32;
                aVar31 = aVar37;
                aVar32 = aVar311;
                bool2 = bool3;
                z30 = z34;
                num2 = num6;
            } else {
                z19 = z18;
            }
            if (!z39) {
            }
            if (str5 != null) {
                z21 = true;
            } else {
                z21 = true;
            }
            if (z20) {
                z22 = false;
            } else {
                z22 = false;
            }
            iOrdinal = state.ordinal();
            if (iOrdinal != 1) {
                jC = d1.u.c(0.5f, of.k.f28746x);
            } else if (iOrdinal != 2) {
                jC = of.k.f28730g;
            } else if (iOrdinal != 3) {
                jC = d1.u.c(0.6f, of.k.f28748z);
            } else if (z16) {
                jC = d1.u.c(0.45f, of.k.f28748z);
            } else {
                jC = d1.u.c(0.45f, of.k.f28748z);
            }
            l0.i2 i2Var4 = jf.o.f25047a;
            final boolean z416 = z17;
            l0.h2 h2VarA7 = s.j0.a(jC, t.c.p(((jf.i) oVar.l(i2Var4)).a(420), 0, null, 6), "managed_server_border", oVar, 384, 8);
            if (z16) {
                jC2 = d1.u.c(0.055f, of.k.f28748z);
            } else {
                jC2 = d1.u.c(0.055f, of.k.f28748z);
            }
            l0.h2 h2VarA8 = s.j0.a(jC2, t.c.p(((jf.i) oVar.l(i2Var4)).a(420), 0, null, 6), "managed_server_color", oVar, 384, 8);
            new cf.p4();
            fileE = cf.p4.E(context, gVar);
            final File file4 = new File(fileE, "server-icon.png");
            String path4 = fileE.getPath();
            String str16 = gVar.f35972t;
            oVar.W(-1633490746);
            zG = oVar.g(path4) | oVar.g(str16);
            objM = oVar.M();
            if (zG) {
                if (kVar == xe.k.f35996b) {
                    z23 = false;
                } else {
                    z23 = false;
                }
                objM = Boolean.valueOf(z23);
                oVar.i0(objM);
            } else {
                if (kVar == xe.k.f35996b) {
                    z23 = false;
                } else {
                    z23 = false;
                }
                objM = Boolean.valueOf(z23);
                oVar.i0(objM);
            }
            final boolean zBooleanValue5 = ((Boolean) objM).booleanValue();
            oVar.s(false);
            oVar.W(1849434622);
            objM2 = oVar.M();
            if (objM2 == o0Var3) {
                objM2 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM2);
            }
            t0Var = (l0.t0) objM2;
            oVar.s(false);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                objC = t.f.c(1382587397, 5004770, oVar);
                if (objC == o0Var3) {
                    objC = new x3(t0Var, 24);
                    oVar.i0(objC);
                }
                z24 = false;
                oVar.s(false);
                J(fileE, (kg.a) objC, oVar, 48);
            } else {
                z24 = false;
                oVar.W(-89414640);
            }
            oVar.s(z24);
            FillElement fillElement4 = androidx.compose.foundation.layout.c.f1153a;
            long j13 = ((d1.u) h2VarA8.getValue()).f19351a;
            d1.m0 m0VarA4 = of.h0.a(20);
            u.n nVarB4 = pj.b(2, ((d1.u) h2VarA7.getValue()).f19351a);
            final qf.a aVar312 = aVar35;
            final kg.a aVar43 = aVar19;
            final Integer num7 = num3;
            final String str17 = str4;
            final ze.k0 k0Var7 = k0Var3;
            final boolean z417 = z19;
            final boolean z418 = z31;
            final df.b bVar7 = bVar3;
            final boolean z419 = z35;
            final boolean z4110 = z36;
            j0.k6.a(fillElement4, m0VarA4, j13, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB4, t0.f.b(oVar, 1755353463, new kg.e() { // from class: lf.u4
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    int iIntValue = ((Integer) obj2).intValue();
                    x.L(z37, num7, z2, state, z416, gVar, z39, f10, str, zBooleanValue, str17, z40, z16, k0Var7, aVar38, aVar37, z22, z419, z4110, z418, zBooleanValue5, str2, bVar7, onCopyAddress, cVar4, str3, aVar312, aVar43, z417, onStartStop, ucVar3, aVar15, aVar36, z20, z32, bool3, aVar14, aVar3, jVar, z8, aVarF, aVar18, file4, fileE, aVar34, aVar16, z33, aVar33, z34, onDelete, context, t0Var, t0Var2, onOpenFiles, onOpenSettings, aVar2, (l0.o) obj, iIntValue);
                    return vf.r.f34459a;
                }
            }), oVar, 12582918, 56);
            k0Var2 = k0Var7;
            aVar22 = aVar38;
            z25 = z419;
            z26 = z4110;
            z27 = z418;
            cVar3 = cVar4;
            aVar23 = aVar43;
            ucVar2 = ucVar3;
            aVar24 = aVar15;
            aVar25 = aVar14;
            aVar26 = aVar18;
            aVar27 = aVar34;
            aVar28 = aVar16;
            z28 = z33;
            aVar29 = aVar33;
            bVar2 = bVar7;
            aVar30 = aVar36;
            z29 = z32;
            aVar31 = aVar37;
            aVar32 = aVar312;
            bool2 = bool3;
            z30 = z34;
            num2 = num7;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.v4
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(i4 | 1);
                    int iX2 = l0.p.X(i10);
                    x.K(config, state, onStartStop, onOpenSettings, onOpenFiles, onDelete, f10, str, z2, z8, str2, str3, jVar, onCopyAddress, context, bool2, z27, aVar25, aVar2, aVar3, aVar24, ucVar2, z29, aVar28, aVar29, z28, z30, bVar2, cVar3, z25, aVar26, aVar27, aVar32, aVar23, aVar31, num2, aVar30, k0Var2, aVar22, z26, (l0.o) obj, iX, iX2, i11, i12);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void K0(final ArrayList arrayList, l0.o oVar, int i4) {
        Integer num;
        l0.o oVar2;
        int iIntValue;
        oVar.X(1841143453);
        if ((((oVar.i(arrayList) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((qf.o5) it.next()).f30889b);
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((qf.o5) it.next()).f30889b);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            final int i10 = 1;
            if (num != null && (iIntValue = num.intValue()) >= 1) {
                i10 = iIntValue;
            }
            final Locale locale = Locale.getDefault();
            float f10 = 16;
            oVar2 = oVar;
            of.l.c(null, null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, 1456962590, new kg.f() { // from class: lf.n6
                /* JADX WARN: Code duplicated, block: B:100:0x031f  */
                /* JADX WARN: Code duplicated, block: B:101:0x0322  */
                /* JADX WARN: Code duplicated, block: B:104:0x034e  */
                /* JADX WARN: Code duplicated, block: B:105:0x0352  */
                /* JADX WARN: Code duplicated, block: B:110:0x036d  */
                /* JADX WARN: Code duplicated, block: B:115:0x0381  */
                /* JADX WARN: Code duplicated, block: B:117:0x0390  */
                /* JADX WARN: Code duplicated, block: B:118:0x0393  */
                /* JADX WARN: Code duplicated, block: B:121:0x03a1  */
                /* JADX WARN: Code duplicated, block: B:124:0x03de  */
                /* JADX WARN: Code duplicated, block: B:125:0x03e1  */
                /* JADX WARN: Code duplicated, block: B:143:0x0424 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:20:0x0053  */
                /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
                /* JADX WARN: Code duplicated, block: B:79:0x0247  */
                /* JADX WARN: Code duplicated, block: B:81:0x0256  */
                /* JADX WARN: Code duplicated, block: B:84:0x0263  */
                /* JADX WARN: Code duplicated, block: B:87:0x0289  */
                /* JADX WARN: Code duplicated, block: B:88:0x028c  */
                /* JADX WARN: Code duplicated, block: B:92:0x02fd  */
                /* JADX WARN: Code duplicated, block: B:95:0x0304  */
                /* JADX WARN: Code duplicated, block: B:97:0x030a  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r13v21 */
                /* JADX WARN: Type inference failed for: r13v22, types: [boolean] */
                /* JADX WARN: Type inference failed for: r13v25 */
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    String str;
                    String str2;
                    boolean z2;
                    ArrayList arrayList2;
                    float f11;
                    boolean z8;
                    Integer num2;
                    l0.g1 g1Var;
                    long j10;
                    Locale locale2;
                    int i11;
                    l0.o oVar3;
                    float f12;
                    FillElement fillElement;
                    float f13;
                    long j11;
                    zb.d dVar;
                    int i12;
                    ?? r13;
                    long j12;
                    long j13;
                    float f14;
                    Object objI;
                    Object objI2;
                    x0.l lVar = x0.l.f35300a;
                    ArrayList arrayList3 = arrayList;
                    Locale locale3 = locale;
                    int i13 = i10;
                    x.t BlockCard = (x.t) obj;
                    l0.o oVar4 = (l0.o) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                    if ((iIntValue2 & 17) == 16 && oVar4.E()) {
                        oVar4.Q();
                    } else {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.sst_week);
                            } catch (Throwable th2) {
                                objI2 = cf.n5.i(th2);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str = (String) objI2;
                            if (str == null) {
                                str = "Players in the last 7 days";
                            }
                        } else {
                            str = "Players in the last 7 days";
                        }
                        Integer num3 = 0;
                        j0.a7.b(str, null, of.k.f28742t, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24014h, oVar4, 196992, 0, 65498);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.sst_week_note);
                            } catch (Throwable th3) {
                                objI = cf.n5.i(th3);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str2 = (String) objI;
                            if (str2 == null) {
                                str2 = "How many different players joined each day.";
                            }
                        } else {
                            str2 = "How many different players joined each day.";
                        }
                        j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                        l0.o oVar5 = oVar4;
                        we.c.c(oVar5, androidx.compose.foundation.layout.c.g(lVar, 12));
                        x0.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 140);
                        x.d dVar2 = x.i.f35174a;
                        float f15 = 6;
                        x.f fVar = new x.f(f15);
                        x0.f fVar2 = x0.b.G;
                        oVar5.W(693286680);
                        q1.h0 h0VarA = x.a1.a(fVar, fVar2, oVar5);
                        int i14 = -1323940314;
                        oVar5.W(-1323940314);
                        int i15 = oVar5.P;
                        l0.e1 e1VarO = oVar5.o();
                        s1.k.f31854y.getClass();
                        kg.a aVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarG);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(aVar);
                        } else {
                            oVar5.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar5);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar5);
                        s1.h hVar = s1.j.f31848g;
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i15))) {
                            l.c.r(i15, oVar5, i15, hVar);
                        }
                        l.c.v(oVar5, aVarH, oVar5, null, 2058660585);
                        oVar5.W(1187528989);
                        int size = arrayList3.size();
                        int i16 = 0;
                        int i17 = 0;
                        l0.o oVar6 = oVar5;
                        while (i17 < size) {
                            Object obj4 = arrayList3.get(i17);
                            int i18 = i17 + 1;
                            int i19 = i16 + 1;
                            if (i16 < 0) {
                                th.N();
                                throw null;
                            }
                            qf.o5 o5Var = (qf.o5) obj4;
                            boolean z10 = i16 == th.B(arrayList3);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            x0.o oVarC = androidx.compose.foundation.layout.c.c(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f);
                            oVar6.W(-1633490746);
                            boolean zI = oVar6.i(o5Var) | oVar6.g(locale3);
                            Object objM = oVar6.M();
                            if (zI || objM == l0.k.f26310a) {
                                z2 = false;
                                objM = new k6(0, o5Var, locale3);
                                oVar6.i0(objM);
                            } else {
                                z2 = false;
                            }
                            oVar6.s(z2);
                            x0.o oVarA = y1.l.a(oVarC, true, (kg.c) objM);
                            x0.e eVar = x0.b.I;
                            x.b bVar = x.i.f35177d;
                            oVar6.W(-483455358);
                            q1.h0 h0VarA2 = x.s.a(bVar, eVar, oVar6);
                            oVar6.W(i14);
                            int i20 = oVar6.P;
                            l0.e1 e1VarO2 = oVar6.o();
                            s1.k.f31854y.getClass();
                            float f16 = f15;
                            kg.a aVar2 = s1.j.f31843b;
                            t0.a aVarH2 = q1.v0.h(oVarA);
                            oVar6.Z();
                            if (oVar6.O) {
                                oVar6.n(aVar2);
                            } else {
                                oVar6.l0();
                            }
                            s1.h hVar2 = s1.j.f31847f;
                            l0.p.V(h0VarA2, hVar2, oVar6);
                            s1.h hVar3 = s1.j.f31846e;
                            l0.p.V(e1VarO2, hVar3, oVar6);
                            s1.h hVar4 = s1.j.f31848g;
                            int i21 = size;
                            if (oVar6.O) {
                                arrayList2 = arrayList3;
                            } else {
                                arrayList2 = arrayList3;
                                if (!kotlin.jvm.internal.m.a(oVar6.M(), Integer.valueOf(i20))) {
                                }
                                l.c.v(oVar6, aVarH2, oVar6, num3, 2058660585);
                                f11 = o5Var.f30889b / i13;
                                if (f11 < 1.0f) {
                                    oVar6.W(1537264562);
                                    f14 = 1.0f - f11;
                                    if (f14 < 0.001f) {
                                        f14 = 0.001f;
                                    }
                                    we.c.c(oVar6, x.t.a(lVar, f14));
                                    z8 = false;
                                } else {
                                    z8 = false;
                                    oVar6.W(410617867);
                                }
                                oVar6.s(z8);
                                num2 = num3;
                                String strP0 = x.P0(o5Var.f30889b);
                                g1Var = j0.d7.f24060a;
                                a2.b0 b0Var = ((j0.c7) oVar6.l(g1Var)).f24019n;
                                f2.s sVar = f2.s.D;
                                if (o5Var.f30889b > 0) {
                                    j10 = of.k.f28742t;
                                } else {
                                    j10 = of.k.f28744v;
                                }
                                locale2 = locale3;
                                i11 = i13;
                                oVar3 = oVar6;
                                j0.a7.b(strP0, null, j10, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar3, 196608, 0, 65498);
                                f12 = 4;
                                we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f12));
                                fillElement = androidx.compose.foundation.layout.c.f1153a;
                                f13 = f11 >= 0.03f ? f11 : 0.03f;
                                if (f13 > 0.0d) {
                                    throw new IllegalArgumentException(l.c.g("invalid weight ", f13, "; must be greater than zero").toString());
                                }
                                if (f13 > Float.MAX_VALUE) {
                                    f13 = Float.MAX_VALUE;
                                }
                                x0.o oVarD = androidx.room.p0.d(fillElement.j(new LayoutWeightElement(f13, true)), of.h0.a(f12));
                                if (o5Var.f30889b == 0) {
                                    j11 = of.k.f28727d;
                                } else {
                                    j11 = of.k.f28734l;
                                }
                                dVar = d1.h0.f19312a;
                                x0.o oVarB = androidx.compose.foundation.a.b(oVarD, j11, dVar);
                                oVar3.W(733328855);
                                q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar3);
                                oVar3.W(-1323940314);
                                i12 = oVar3.P;
                                l0.e1 e1VarO3 = oVar3.o();
                                t0.a aVarH3 = q1.v0.h(oVarB);
                                oVar3.Z();
                                if (oVar3.O) {
                                    oVar3.n(aVar2);
                                } else {
                                    oVar3.l0();
                                }
                                l0.p.V(h0VarC, hVar2, oVar3);
                                l0.p.V(e1VarO3, hVar3, oVar3);
                                if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                                    l.c.r(i12, oVar3, i12, hVar4);
                                }
                                num3 = num2;
                                l.c.v(oVar3, aVarH3, oVar3, num3, 2058660585);
                                if (o5Var.f30889b > 0) {
                                    oVar3.W(1522755696);
                                    x0.o oVarG2 = androidx.compose.foundation.layout.c.g(fillElement, 8);
                                    if (z10) {
                                        j13 = of.k.j;
                                    } else {
                                        j13 = of.k.f28729f;
                                    }
                                    r13 = 0;
                                    x.n.a(androidx.compose.foundation.a.b(oVarG2, j13, dVar), oVar3, 0);
                                } else {
                                    r13 = 0;
                                    oVar3.W(-39122383);
                                }
                                oVar3.s(r13);
                                l.c.w(oVar3, r13, true, r13, r13);
                                we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f16));
                                String displayName = o5Var.f30888a.getDayOfWeek().getDisplayName(TextStyle.SHORT, locale2);
                                kotlin.jvm.internal.m.e(displayName, "getDisplayName(...)");
                                char[] cArr = new char[1];
                                cArr[r13] = '.';
                                String strY0 = sg.k.Y0(displayName, cArr);
                                a2.b0 b0Var2 = ((j0.c7) oVar3.l(g1Var)).f24020o;
                                if (z10) {
                                    j12 = of.k.f28729f;
                                } else {
                                    j12 = of.k.f28743u;
                                }
                                j0.a7.b(strY0, null, j12, 0L, null, null, 0L, null, 0L, 1, false, 1, 0, b0Var2, oVar3, 0, 3120, 55290);
                                l0.o oVar7 = oVar3;
                                l.c.w(oVar7, false, true, false, false);
                                f15 = f16;
                                i17 = i18;
                                i16 = i19;
                                size = i21;
                                arrayList3 = arrayList2;
                                i13 = i11;
                                locale3 = locale2;
                                i14 = -1323940314;
                                oVar6 = oVar7;
                            }
                            l.c.r(i20, oVar6, i20, hVar4);
                            l.c.v(oVar6, aVarH2, oVar6, num3, 2058660585);
                            f11 = o5Var.f30889b / i13;
                            if (f11 < 1.0f) {
                                oVar6.W(1537264562);
                                f14 = 1.0f - f11;
                                if (f14 < 0.001f) {
                                    f14 = 0.001f;
                                }
                                we.c.c(oVar6, x.t.a(lVar, f14));
                                z8 = false;
                            } else {
                                z8 = false;
                                oVar6.W(410617867);
                            }
                            oVar6.s(z8);
                            num2 = num3;
                            String strP1 = x.P0(o5Var.f30889b);
                            g1Var = j0.d7.f24060a;
                            a2.b0 b0Var3 = ((j0.c7) oVar6.l(g1Var)).f24019n;
                            f2.s sVar2 = f2.s.D;
                            if (o5Var.f30889b > 0) {
                                j10 = of.k.f28742t;
                            } else {
                                j10 = of.k.f28744v;
                            }
                            locale2 = locale3;
                            i11 = i13;
                            oVar3 = oVar6;
                            j0.a7.b(strP1, null, j10, 0L, sVar2, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar3, 196608, 0, 65498);
                            f12 = 4;
                            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f12));
                            fillElement = androidx.compose.foundation.layout.c.f1153a;
                            if (f11 >= 0.03f) {
                            }
                            if (f13 > 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", f13, "; must be greater than zero").toString());
                            }
                            if (f13 > Float.MAX_VALUE) {
                                f13 = Float.MAX_VALUE;
                            }
                            x0.o oVarD2 = androidx.room.p0.d(fillElement.j(new LayoutWeightElement(f13, true)), of.h0.a(f12));
                            if (o5Var.f30889b == 0) {
                                j11 = of.k.f28727d;
                            } else {
                                j11 = of.k.f28734l;
                            }
                            dVar = d1.h0.f19312a;
                            x0.o oVarB2 = androidx.compose.foundation.a.b(oVarD2, j11, dVar);
                            oVar3.W(733328855);
                            q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar3);
                            oVar3.W(-1323940314);
                            i12 = oVar3.P;
                            l0.e1 e1VarO4 = oVar3.o();
                            t0.a aVarH4 = q1.v0.h(oVarB2);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(aVar2);
                            } else {
                                oVar3.l0();
                            }
                            l0.p.V(h0VarC2, hVar2, oVar3);
                            l0.p.V(e1VarO4, hVar3, oVar3);
                            if (oVar3.O) {
                                l.c.r(i12, oVar3, i12, hVar4);
                            } else {
                                l.c.r(i12, oVar3, i12, hVar4);
                            }
                            num3 = num2;
                            l.c.v(oVar3, aVarH4, oVar3, num3, 2058660585);
                            if (o5Var.f30889b > 0) {
                                oVar3.W(1522755696);
                                x0.o oVarG3 = androidx.compose.foundation.layout.c.g(fillElement, 8);
                                if (z10) {
                                    j13 = of.k.j;
                                } else {
                                    j13 = of.k.f28729f;
                                }
                                r13 = 0;
                                x.n.a(androidx.compose.foundation.a.b(oVarG3, j13, dVar), oVar3, 0);
                            } else {
                                r13 = 0;
                                oVar3.W(-39122383);
                            }
                            oVar3.s(r13);
                            l.c.w(oVar3, r13, true, r13, r13);
                            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f16));
                            String displayName2 = o5Var.f30888a.getDayOfWeek().getDisplayName(TextStyle.SHORT, locale2);
                            kotlin.jvm.internal.m.e(displayName2, "getDisplayName(...)");
                            char[] cArr2 = new char[1];
                            cArr2[r13] = '.';
                            String strY1 = sg.k.Y0(displayName2, cArr2);
                            a2.b0 b0Var4 = ((j0.c7) oVar3.l(g1Var)).f24020o;
                            if (z10) {
                                j12 = of.k.f28729f;
                            } else {
                                j12 = of.k.f28743u;
                            }
                            j0.a7.b(strY1, null, j12, 0L, null, null, 0L, null, 0L, 1, false, 1, 0, b0Var4, oVar3, 0, 3120, 55290);
                            l0.o oVar8 = oVar3;
                            l.c.w(oVar8, false, true, false, false);
                            f15 = f16;
                            i17 = i18;
                            i16 = i19;
                            size = i21;
                            arrayList3 = arrayList2;
                            i13 = i11;
                            locale3 = locale2;
                            i14 = -1323940314;
                            oVar6 = oVar8;
                        }
                        l.c.w(oVar6, false, false, true, false);
                        oVar6.s(false);
                    }
                    return vf.r.f34459a;
                }
            }), oVar2, 3456, 3);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.d0(arrayList, i4, 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0352  */
    /* JADX WARN: Code duplicated, block: B:112:0x0358  */
    /* JADX WARN: Code duplicated, block: B:113:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0372  */
    /* JADX WARN: Code duplicated, block: B:115:0x0376  */
    /* JADX WARN: Code duplicated, block: B:117:0x037e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0381 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0383  */
    /* JADX WARN: Code duplicated, block: B:121:0x0387  */
    /* JADX WARN: Code duplicated, block: B:128:0x0398  */
    /* JADX WARN: Code duplicated, block: B:131:0x039d  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:145:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:146:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:297:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:306:0x0951  */
    /* JADX WARN: Code duplicated, block: B:309:0x095e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0966  */
    /* JADX WARN: Code duplicated, block: B:313:0x096c  */
    /* JADX WARN: Code duplicated, block: B:315:0x0976  */
    /* JADX WARN: Code duplicated, block: B:317:0x0981  */
    /* JADX WARN: Code duplicated, block: B:318:0x0991  */
    /* JADX WARN: Code duplicated, block: B:320:0x099d  */
    /* JADX WARN: Code duplicated, block: B:321:0x09af  */
    /* JADX WARN: Code duplicated, block: B:323:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:325:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:332:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:337:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:339:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:344:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:350:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:356:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:391:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:393:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:409:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:415:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:418:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:420:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:422:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:424:0x0bf0  */
    /* JADX WARN: Code duplicated, block: B:426:0x0c00 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:428:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:430:0x0c2d  */
    /* JADX WARN: Code duplicated, block: B:433:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:435:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:445:0x0c78  */
    /* JADX WARN: Code duplicated, block: B:447:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:449:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:455:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:460:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:462:0x0cb9  */
    /* JADX WARN: Code duplicated, block: B:469:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:472:0x0cd2  */
    /* JADX WARN: Code duplicated, block: B:474:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:476:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:486:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:488:0x0cf9  */
    /* JADX WARN: Code duplicated, block: B:489:0x0cfe  */
    /* JADX WARN: Code duplicated, block: B:492:0x0d38  */
    /* JADX WARN: Code duplicated, block: B:494:0x0d3c  */
    /* JADX WARN: Code duplicated, block: B:499:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:511:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:513:0x0dbf  */
    /* JADX WARN: Code duplicated, block: B:515:0x0dc7  */
    /* JADX WARN: Code duplicated, block: B:524:0x0e20  */
    /* JADX WARN: Code duplicated, block: B:526:0x0e66  */
    /* JADX WARN: Code duplicated, block: B:528:0x0e6f  */
    /* JADX WARN: Code duplicated, block: B:529:0x0e8d  */
    /* JADX WARN: Code duplicated, block: B:531:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:534:0x0eb1  */
    /* JADX WARN: Code duplicated, block: B:536:0x0ec6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:539:0x0ece  */
    /* JADX WARN: Code duplicated, block: B:547:0x0ee3  */
    /* JADX WARN: Code duplicated, block: B:551:0x0ef2  */
    /* JADX WARN: Code duplicated, block: B:552:0x0ef9  */
    /* JADX WARN: Code duplicated, block: B:554:0x0efd  */
    /* JADX WARN: Code duplicated, block: B:555:0x0f04  */
    /* JADX WARN: Code duplicated, block: B:558:0x0f1a  */
    /* JADX WARN: Code duplicated, block: B:563:0x0f7b  */
    /* JADX WARN: Code duplicated, block: B:565:0x0f97 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:568:0x0f9e  */
    /* JADX WARN: Code duplicated, block: B:571:0x0fb7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:573:0x0fbc  */
    /* JADX WARN: Code duplicated, block: B:575:0x0fd3  */
    /* JADX WARN: Code duplicated, block: B:577:0x0feb  */
    /* JADX WARN: Code duplicated, block: B:579:0x0ffb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:582:0x1011  */
    /* JADX WARN: Code duplicated, block: B:585:0x1021  */
    /* JADX WARN: Code duplicated, block: B:591:0x103d  */
    /* JADX WARN: Code duplicated, block: B:593:0x107a  */
    /* JADX WARN: Code duplicated, block: B:594:0x107e  */
    /* JADX WARN: Code duplicated, block: B:597:0x1099  */
    /* JADX WARN: Code duplicated, block: B:601:0x10ae  */
    /* JADX WARN: Code duplicated, block: B:604:0x10bb  */
    /* JADX WARN: Code duplicated, block: B:606:0x10c4  */
    /* JADX WARN: Code duplicated, block: B:608:0x10ff  */
    /* JADX WARN: Code duplicated, block: B:611:0x110c  */
    /* JADX WARN: Code duplicated, block: B:617:0x1156  */
    /* JADX WARN: Code duplicated, block: B:620:0x1172  */
    /* JADX WARN: Code duplicated, block: B:621:0x11a6  */
    /* JADX WARN: Code duplicated, block: B:623:0x11ae  */
    /* JADX WARN: Code duplicated, block: B:625:0x11b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:627:0x11bb  */
    /* JADX WARN: Code duplicated, block: B:630:0x11da  */
    /* JADX WARN: Code duplicated, block: B:631:0x11e0  */
    /* JADX WARN: Code duplicated, block: B:633:0x11ed  */
    /* JADX WARN: Code duplicated, block: B:635:0x11f7  */
    /* JADX WARN: Code duplicated, block: B:639:0x11fe  */
    /* JADX WARN: Code duplicated, block: B:642:0x1207  */
    /* JADX WARN: Code duplicated, block: B:644:0x120b  */
    /* JADX WARN: Code duplicated, block: B:651:0x121c  */
    /* JADX WARN: Code duplicated, block: B:654:0x1222  */
    /* JADX WARN: Code duplicated, block: B:656:0x1229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:657:0x122b  */
    /* JADX WARN: Code duplicated, block: B:659:0x122f  */
    /* JADX WARN: Code duplicated, block: B:666:0x1240  */
    /* JADX WARN: Code duplicated, block: B:669:0x1246  */
    /* JADX WARN: Code duplicated, block: B:670:0x1249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:671:0x124b  */
    /* JADX WARN: Code duplicated, block: B:673:0x124f  */
    /* JADX WARN: Code duplicated, block: B:680:0x1260  */
    /* JADX WARN: Code duplicated, block: B:683:0x1266  */
    /* JADX WARN: Code duplicated, block: B:684:0x1269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:685:0x126b  */
    /* JADX WARN: Code duplicated, block: B:693:0x127d  */
    /* JADX WARN: Code duplicated, block: B:696:0x1283  */
    /* JADX WARN: Code duplicated, block: B:697:0x1285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:698:0x1287  */
    /* JADX WARN: Code duplicated, block: B:700:0x128b  */
    /* JADX WARN: Code duplicated, block: B:707:0x129c  */
    /* JADX WARN: Code duplicated, block: B:710:0x12a2  */
    /* JADX WARN: Code duplicated, block: B:711:0x12a6  */
    /* JADX WARN: Code duplicated, block: B:713:0x12aa  */
    /* JADX WARN: Code duplicated, block: B:720:0x12bb  */
    /* JADX WARN: Code duplicated, block: B:723:0x12c1  */
    /* JADX WARN: Code duplicated, block: B:726:0x12da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:727:0x12dc  */
    /* JADX WARN: Code duplicated, block: B:730:0x12f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:732:0x12f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:733:0x12f7  */
    /* JADX WARN: Code duplicated, block: B:734:0x12fa  */
    /* JADX WARN: Code duplicated, block: B:736:0x12fe  */
    /* JADX WARN: Code duplicated, block: B:737:0x1303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:738:0x1305  */
    /* JADX WARN: Code duplicated, block: B:739:0x130a  */
    /* JADX WARN: Code duplicated, block: B:741:0x1310 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:743:0x1315  */
    /* JADX WARN: Code duplicated, block: B:745:0x1319 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:750:0x1341 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:769:0x13be  */
    /* JADX WARN: Code duplicated, block: B:771:0x13c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:789:0x14d6  */
    /* JADX WARN: Code duplicated, block: B:791:0x14e1  */
    /* JADX WARN: Code duplicated, block: B:793:0x14f3  */
    /* JADX WARN: Code duplicated, block: B:795:0x14fa  */
    /* JADX WARN: Code duplicated, block: B:798:0x1507  */
    /* JADX WARN: Code duplicated, block: B:818:0x0ec8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:828:0x126f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:835:0x0f29 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:837:0x0f18 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x0358, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v225 */
    /* JADX WARN: Type inference failed for: r0v226, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v398 */
    /* JADX WARN: Type inference failed for: r0v399 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86, types: [df.b] */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v76 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r58v1, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r63v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r66v5, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r68v1, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r68v2, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r68v3, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [df.b] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r70v1, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r73v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r75v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r76v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r78v7, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r81v1, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r81v2, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r81v3, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v12, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v13, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v14, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52 */
    public static final void L(final boolean z2, Integer num, boolean z8, xe.i iVar, boolean z10, xe.g gVar, boolean z11, Float f10, String str, boolean z12, String str2, boolean z13, boolean z14, ze.k0 k0Var, kg.a aVar, kg.a aVar2, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, String str3, df.b bVar, kg.a aVar3, kg.c cVar, String str4, qf.a aVar4, kg.a aVar5, boolean z20, kg.a aVar6, uc ucVar, kg.a aVar7, kg.a aVar8, boolean z21, boolean z22, Boolean bool, kg.a aVar9, kg.a aVar10, xe.j jVar, final boolean z23, kg.a aVar11, kg.a aVar12, File file, File file2, final kg.a aVar13, final kg.a aVar14, final boolean z24, final kg.a aVar15, final boolean z25, final kg.a aVar16, Context context, l0.t0 t0Var, l0.t0 t0Var2, final kg.a aVar17, kg.a aVar18, kg.a aVar19, l0.o oVar, int i4) throws Throwable {
        Object objI;
        String str5;
        Object objI2;
        String strB;
        x0.l lVar;
        boolean z26;
        x.f0 f0Var;
        int i10;
        xe.i iVar2;
        xe.i iVar3;
        ze.k0 k0Var2;
        int i11;
        ze.k0 k0Var3;
        int i12;
        xe.i iVar4;
        ?? r7;
        int i13;
        String str6;
        String str7;
        int i14;
        String strG;
        ?? r10;
        String str8;
        df.b bVar2;
        ?? ValueOf;
        ?? r11;
        l0.o oVar2;
        ?? r12;
        xe.g gVar2;
        xe.g gVar3;
        int i15;
        int i16;
        x0.l lVar2;
        boolean z27;
        ?? r13;
        xe.i iVar5;
        final boolean z28;
        xe.g gVar4;
        ?? r14;
        ?? r15;
        int i17;
        int iF;
        s1.i iVarA;
        s1.h hVarB;
        Integer num2;
        Object objC;
        ?? r16;
        Context context2;
        String str9;
        Object objI3;
        Context context3;
        Object objI4;
        Context context4;
        Object objI5;
        Context context5;
        Object objI6;
        Context context6;
        Object objI7;
        boolean zG;
        Object objM;
        of.a aVar20;
        h1.f fVarO;
        boolean z29;
        xe.j jVar2;
        Object objI8;
        Context context7;
        Object objI9;
        ?? r17;
        xe.j jVar3;
        boolean zG2;
        Object objM2;
        Object objI10;
        Object obj;
        String str10;
        JSONObject jSONObject;
        ?? OptString;
        ?? OptString2;
        ArrayList arrayListH;
        ArrayList arrayList;
        int size;
        int i18;
        Object obj2;
        l0.o oVar3;
        boolean zG3;
        Object objW;
        boolean z30;
        Object obj3;
        String strName;
        boolean zContains;
        Context context8;
        String str11;
        Object objI11;
        Object obj4;
        long jA;
        String str12;
        String strU;
        l0.o oVar4;
        uc ucVar2;
        l0.o oVar5;
        boolean z31;
        String str13;
        Context context9;
        Object objI12;
        Object obj5;
        tc tcVarA;
        ?? r18;
        ?? r19;
        byte b10;
        int i19;
        boolean z32;
        Context context10;
        String str14;
        Object objI13;
        String str15;
        l0.o oVar6;
        a aVar21;
        a aVar22;
        String strD;
        Context context11;
        Object objI14;
        Context context12;
        Object objI15;
        Context context13;
        Object objI16;
        l0.o oVar7 = oVar;
        x0.l lVar3 = x0.l.f35300a;
        x.f0 f0Var2 = x.f0.f35158c;
        x0.f fVar = x0.b.F;
        Object obj6 = l0.k.f26310a;
        if ((i4 & 3) == 2 && oVar7.E()) {
            oVar7.Q();
            return;
        }
        float f11 = z2 ? 44 : 56;
        x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar3, z2 ? 12 : 16);
        x.d dVar = x.i.f35174a;
        x.f fVarG = x.i.g(z2 ? 8 : 12);
        oVar7.W(-483455358);
        x0.e eVar = x0.b.H;
        q1.h0 h0VarA = x.s.a(fVarG, eVar, oVar7);
        oVar7.W(-1323940314);
        int iF2 = l0.p.F(oVar7);
        l0.e1 e1VarA = oVar7.A();
        s1.k.f31854y.getClass();
        s1.i iVarA2 = s1.j.a();
        t0.a aVarH = q1.v0.h(oVarJ);
        oVar7.Z();
        if (oVar7.D()) {
            oVar7.n(iVarA2);
        } else {
            oVar7.l0();
        }
        s1.h hVarN = a4.a.n(oVar7, h0VarA, oVar7, e1VarA);
        if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF2))) {
            l.c.r(iF2, oVar7, iF2, hVarN);
        }
        a4.a.v(oVar7, aVarH, oVar7, 0, 2058660585);
        oVar7.W(693286680);
        q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar7);
        oVar7.W(-1323940314);
        int iF3 = l0.p.F(oVar7);
        l0.e1 e1VarA2 = oVar7.A();
        s1.i iVarA3 = s1.j.a();
        t0.a aVarH2 = q1.v0.h(lVar3);
        oVar7.Z();
        if (oVar7.D()) {
            oVar7.n(iVarA3);
        } else {
            oVar7.l0();
        }
        s1.h hVarN2 = a4.a.n(oVar7, h0VarA2, oVar7, e1VarA2);
        if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF3))) {
            l.c.r(iF3, oVar7, iF3, hVarN2);
        }
        a4.a.v(oVar7, aVarH2, oVar7, 0, 2058660585);
        x0.o oVarB = androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar3, f11), of.h0.a(12)), of.k.c(), d1.h0.f19312a);
        x0.g gVar5 = x0.b.f35287d;
        oVar7.W(733328855);
        q1.h0 h0VarC = x.n.c(gVar5, false, oVar7);
        oVar7.W(-1323940314);
        int iF4 = l0.p.F(oVar7);
        l0.e1 e1VarA3 = oVar7.A();
        s1.i iVarA4 = s1.j.a();
        t0.a aVarH3 = q1.v0.h(oVarB);
        oVar7.Z();
        if (oVar7.D()) {
            oVar7.n(iVarA4);
        } else {
            oVar7.l0();
        }
        s1.h hVarN3 = a4.a.n(oVar7, h0VarC, oVar7, e1VarA3);
        if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF4))) {
            l.c.r(iF4, oVar7, iF4, hVarN3);
        }
        a4.a.v(oVar7, aVarH3, oVar7, 0, 2058660585);
        String path = file.getPath();
        long jLastModified = file.lastModified();
        oVar7.W(-1633490746);
        boolean zG4 = oVar7.g(path) | oVar7.f(jLastModified);
        Object objM3 = oVar7.M();
        if (zG4 || objM3 == obj6) {
            objM3 = Boolean.valueOf(file.exists() && !new File(file2, ".mchost-default-icon-v2").exists());
            oVar7.i0(objM3);
        }
        boolean zBooleanValue = ((Boolean) objM3).booleanValue();
        oVar7.v();
        if (zBooleanValue || (file.exists() && R0(gVar, z19) == null)) {
            oVar7.W(1635185301);
            f6.n.b(file, null, androidx.compose.foundation.layout.c.d(1.0f), oVar7, 1573296, 4024);
            oVar7.v();
        } else {
            oVar7.W(1635501687);
            Integer numR0 = R0(gVar, z19);
            if (numR0 != null) {
                oVar7.W(1635645062);
                f9.f.b(a.a.j(numR0.intValue(), oVar7), null, androidx.compose.foundation.layout.c.l(lVar3, f11 * 0.78f), null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar7, 24624, 104);
                oVar7.v();
            } else {
                oVar7.W(191316186);
                of.l.g(null, f11 * 0.72f, oVar7, 0);
                oVar7.v();
            }
            oVar7.v();
        }
        oVar7.v();
        oVar7.u();
        oVar7.v();
        oVar7.v();
        we.c.c(oVar7, androidx.compose.foundation.layout.c.o(lVar3, z2 ? 10 : 14));
        x0.o oVarB2 = f0Var2.b(1.0f, true);
        oVar7.W(-483455358);
        q1.h0 h0VarA3 = x.s.a(x.i.f35176c, eVar, oVar7);
        oVar7.W(-1323940314);
        int iF5 = l0.p.F(oVar7);
        l0.e1 e1VarA4 = oVar7.A();
        s1.i iVarA5 = s1.j.a();
        t0.a aVarH4 = q1.v0.h(oVarB2);
        oVar7.Z();
        if (oVar7.D()) {
            oVar7.n(iVarA5);
        } else {
            oVar7.l0();
        }
        s1.h hVarN4 = a4.a.n(oVar7, h0VarA3, oVar7, e1VarA4);
        if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF5))) {
            l.c.r(iF5, oVar7, iF5, hVarN4);
        }
        a4.a.v(oVar7, aVarH4, oVar7, 0, 2058660585);
        j0.a7.b(gVar.e(), null, of.k.h(), 0L, f2.s.D, null, 0L, null, 0L, 2, false, z2 ? 1 : 2, 0, a2.b0.a(((j0.c7) oVar7.l(j0.d7.f24060a)).f24014h, 0L, cf.g1.j(18), null, null, 0L, 0L, null, 16777213), oVar7, 196992, 48, 55258);
        if (z2) {
            oVar7.W(390647515);
        } else {
            oVar7.W(-1788515025);
            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, 2));
        }
        oVar7.v();
        String str16 = gVar.H;
        if (str16 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str16);
                objI = jSONObject2.optString("loader") + ' ' + jSONObject2.optString("minecraft");
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (vf.i.c(objI)) {
                objI = null;
            }
            str5 = (String) objI;
            if (str5 == null) {
                strD = gVar.d();
                if (strD != null) {
                    str5 = xe.d.d(gVar) + ' ' + strD;
                } else if (z19) {
                    str5 = "Bedrock 1.26.60";
                } else if (gVar.k() == xe.k.f36000f) {
                    str5 = "Pumpkin 26.3";
                } else if (z13) {
                    context13 = qf.c.f30553c;
                    if (context13 != null) {
                        try {
                            objI16 = context13.getString(R.string.t_4081e99664);
                        } catch (Throwable th3) {
                            objI16 = cf.n5.i(th3);
                        }
                        if (objI16 instanceof vf.h) {
                            objI16 = null;
                        }
                        str5 = (String) objI16;
                        if (str5 == null) {
                            str5 = "Bedrock Dedicated Server";
                        }
                    } else {
                        str5 = "Bedrock Dedicated Server";
                    }
                } else if (z14) {
                    context12 = qf.c.f30553c;
                    if (context12 != null) {
                        try {
                            objI15 = context12.getString(R.string.t_beba8579c0);
                        } catch (Throwable th4) {
                            objI15 = cf.n5.i(th4);
                        }
                        if (objI15 instanceof vf.h) {
                            objI15 = null;
                        }
                        str5 = (String) objI15;
                        if (str5 == null) {
                            str5 = "Missing server JAR";
                        }
                    } else {
                        str5 = "Missing server JAR";
                    }
                } else {
                    context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI14 = context11.getString(R.string.t_899fef90ae);
                        } catch (Throwable th5) {
                            objI14 = cf.n5.i(th5);
                        }
                        if (objI14 instanceof vf.h) {
                            objI14 = null;
                        }
                        str5 = (String) objI14;
                        if (str5 == null) {
                            str5 = "Version not detected";
                        }
                    } else {
                        str5 = "Version not detected";
                    }
                }
            }
        } else {
            strD = gVar.d();
            if (strD != null) {
                str5 = xe.d.d(gVar) + ' ' + strD;
            } else if (z19) {
                str5 = "Bedrock 1.26.60";
            } else if (gVar.k() == xe.k.f36000f) {
                str5 = "Pumpkin 26.3";
            } else if (z13) {
                context13 = qf.c.f30553c;
                if (context13 != null) {
                    objI16 = context13.getString(R.string.t_4081e99664);
                    if (objI16 instanceof vf.h) {
                        objI16 = null;
                    }
                    str5 = (String) objI16;
                    if (str5 == null) {
                        str5 = "Bedrock Dedicated Server";
                    }
                } else {
                    str5 = "Bedrock Dedicated Server";
                }
            } else if (z14) {
                context12 = qf.c.f30553c;
                if (context12 != null) {
                    objI15 = context12.getString(R.string.t_beba8579c0);
                    if (objI15 instanceof vf.h) {
                        objI15 = null;
                    }
                    str5 = (String) objI15;
                    if (str5 == null) {
                        str5 = "Missing server JAR";
                    }
                } else {
                    str5 = "Missing server JAR";
                }
            } else {
                context11 = qf.c.f30553c;
                if (context11 != null) {
                    objI14 = context11.getString(R.string.t_899fef90ae);
                    if (objI14 instanceof vf.h) {
                        objI14 = null;
                    }
                    str5 = (String) objI14;
                    if (str5 == null) {
                        str5 = "Version not detected";
                    }
                } else {
                    str5 = "Version not detected";
                }
            }
        }
        StringBuilder sbR = s.f0.r(str5, " · ");
        xe.i iVar6 = xe.i.f35982c;
        if (iVar != iVar6 || jVar == null) {
            int i20 = gVar.j;
            Object[] objArr = {Integer.valueOf(i20)};
            try {
                Context context14 = qf.c.f30553c;
                kotlin.jvm.internal.m.c(context14);
                objI2 = context14.getResources().getQuantityString(R.plurals.n_max_players, i20, Arrays.copyOf(objArr, 1));
            } catch (Throwable th6) {
                objI2 = cf.n5.i(th6);
            }
            if (vf.i.b(objI2) != null) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                objI2 = String.format("Max %1$d players", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            strB = (String) objI2;
        } else {
            strB = qf.c.b(new Object[]{Integer.valueOf(jVar.b()), Integer.valueOf(gVar.j)}, R.string.t_5e4fa9e0d1, "%1$s / %2$s online");
        }
        sbR.append(strB);
        String string = sbR.toString();
        t0.a aVarB = t0.f.b(oVar7, 1847781875, new jf.b(2, iVar, z8));
        if (z2) {
            oVar7.W(392400038);
            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, 3));
            oVar7.W(693286680);
            q1.h0 h0VarA4 = x.a1.a(x.i.f35174a, fVar, oVar7);
            oVar7.W(-1323940314);
            int iF6 = l0.p.F(oVar7);
            l0.e1 e1VarA5 = oVar7.A();
            s1.k.f31854y.getClass();
            s1.i iVarA6 = s1.j.a();
            t0.a aVarH5 = q1.v0.h(lVar3);
            oVar7.Z();
            if (oVar7.D()) {
                oVar7.n(iVarA6);
            } else {
                oVar7.l0();
            }
            s1.h hVarN5 = a4.a.n(oVar7, h0VarA4, oVar7, e1VarA5);
            if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF6))) {
                l.c.r(iF6, oVar7, iF6, hVarN5);
            }
            a4.a.v(oVar7, aVarH5, oVar7, 0, 2058660585);
            aVarB.invoke(oVar7, 6);
            we.c.c(oVar7, androidx.compose.foundation.layout.c.o(lVar3, 8));
            j0.a7.b(string, null, of.k.g(), 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((j0.c7) oVar7.l(j0.d7.f24060a)).a(), oVar7, 384, 3120, 55290);
            oVar7.v();
            oVar7.u();
            oVar7.v();
            oVar7.v();
            oVar7.v();
        } else {
            oVar7.W(393018829);
            j0.a7.b(string, null, of.k.g(), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar7.l(j0.d7.f24060a)).a(), oVar7, 384, 3120, 55290);
            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, 6));
            aVarB.invoke(oVar7, 6);
            oVar7.v();
        }
        oVar7.v();
        oVar7.u();
        oVar7.v();
        oVar7.v();
        oVar7.W(733328855);
        q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar7);
        oVar7.W(-1323940314);
        int iF7 = l0.p.F(oVar7);
        l0.e1 e1VarA6 = oVar7.A();
        s1.k.f31854y.getClass();
        s1.i iVarA7 = s1.j.a();
        t0.a aVarH6 = q1.v0.h(lVar3);
        oVar7.Z();
        if (oVar7.D()) {
            oVar7.n(iVarA7);
        } else {
            oVar7.l0();
        }
        s1.h hVarN6 = a4.a.n(oVar7, h0VarC2, oVar7, e1VarA6);
        if (oVar7.D() || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(iF7))) {
            l.c.r(iF7, oVar7, iF7, hVarN6);
        }
        a4.a.v(oVar7, aVarH6, oVar7, 0, 2058660585);
        oVar7.W(1849434622);
        Object objM4 = oVar7.M();
        if (objM4 == obj6) {
            objM4 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            oVar7.i0(objM4);
        }
        final l0.t0 t0Var3 = (l0.t0) objM4;
        Object objE = a4.a.e(1849434622, oVar7);
        if (objE == obj6) {
            objE = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            oVar7.i0(objE);
        }
        final l0.t0 t0Var4 = (l0.t0) objE;
        oVar7.v();
        if (O(t0Var4)) {
            oVar7.W(-251252480);
            t1.y0 y0Var = (t1.y0) oVar7.l(t1.c1.f32533d);
            boolean z33 = z18 && iVar == iVar6;
            String strM = z33 ? cf.l3.M(gVar.f35959f) : str3;
            if (gVar.k() == xe.k.f35995a) {
                oVar7.W(-250722597);
                String str17 = "bedrock-card-" + gVar.c();
                oVar7.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar7);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar7);
                oVar7.W(1729797275);
                androidx.lifecycle.z0 z0VarA = cf.a5.A(j.class, h1VarA, str17, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar7);
                oVar6 = oVar7;
                oVar6.v();
                oVar6.v();
                j jVar4 = (j) z0VarA;
                String strC = gVar.c();
                oVar6.W(-1633490746);
                boolean zI = oVar6.i(jVar4) | oVar6.g(gVar);
                Object objM5 = oVar6.M();
                if (zI || objM5 == obj6) {
                    objM5 = new f(jVar4, gVar, null, 2);
                    oVar6.i0(objM5);
                }
                oVar6.v();
                l0.p.h(strC, (kg.e) objM5, oVar6);
                l0.t0 t0VarY = l0.p.y(jVar4.f27059e, oVar6);
                l0.t0 t0VarY2 = l0.p.y(jVar4.f27057c, oVar6);
                if (!kotlin.jvm.internal.m.a(((h) t0VarY.getValue()).c(), gVar.c()) || ((h) t0VarY.getValue()).f26982c || ((h) t0VarY.getValue()).f26985f) {
                    aVar22 = null;
                } else {
                    aVar22 = new a(bVar != null ? bVar.f19757c : 19132, bVar != null ? bVar.f19756b : null, ((h) t0VarY.getValue()).b(), kotlin.jvm.internal.m.a(P(t0VarY2), gVar.c()));
                }
                oVar6.v();
                aVar21 = aVar22;
            } else {
                lVar3 = lVar3;
                f0Var2 = f0Var2;
                oVar6 = oVar7;
                oVar6.W(-249862193);
                oVar6.v();
                aVar21 = null;
            }
            oVar6.W(-1633490746);
            boolean zG5 = oVar6.g(strM) | oVar6.i(y0Var);
            Object objM6 = oVar6.M();
            if (zG5 || objM6 == obj6) {
                objM6 = new x4(strM, y0Var);
                oVar6.i0(objM6);
            }
            kg.a aVar23 = (kg.a) objM6;
            Object objE2 = a4.a.e(5004770, oVar6);
            if (objE2 == obj6) {
                objE2 = new x3(t0Var4, 27);
                oVar6.i0(objE2);
            }
            kg.a aVar24 = (kg.a) objE2;
            oVar6.v();
            String strS = z33 ? cf.g1.s(strM) : null;
            lVar = lVar3;
            f0Var = f0Var2;
            i10 = 5004770;
            i(gVar, iVar, strM, z8, aVar23, aVar24, z33, aVar21, z19, strS, oVar, 196608);
            z26 = z8;
            oVar7 = oVar;
            iVar2 = iVar;
            oVar7.v();
        } else {
            lVar = lVar3;
            z26 = z8;
            f0Var = f0Var2;
            i10 = 5004770;
            iVar2 = iVar;
            oVar7.W(-249449644);
            oVar7.v();
        }
        oVar7.W(i10);
        Object objM7 = oVar7.M();
        if (objM7 == obj6) {
            objM7 = new x3(t0Var3, 28);
            oVar7.i0(objM7);
        }
        oVar7.v();
        x0.l lVar4 = lVar;
        j0.t1.i((kg.a) objM7, androidx.compose.foundation.layout.c.l(lVar4, 40), false, null, null, q.E1, oVar, 196662, 28);
        boolean zM = M(t0Var3);
        oVar.W(i10);
        Object objM8 = oVar.M();
        if (objM8 == obj6) {
            objM8 = new x3(t0Var3, 29);
            oVar.i0(objM8);
        }
        oVar.v();
        ?? r20 = oVar;
        j0.t1.d(zM, (kg.a) objM8, null, 0L, null, null, t0.f.b(oVar, -1851087487, new kg.f() { // from class: lf.y4
            @Override // kg.f
            public final Object invoke(Object obj7, Object obj8, Object obj9) throws Throwable {
                boolean z34;
                boolean z35;
                x.t DropdownMenu = (x.t) obj7;
                l0.o oVar8 = (l0.o) obj8;
                int iIntValue = ((Integer) obj9).intValue();
                kotlin.jvm.internal.m.f(DropdownMenu, "$this$DropdownMenu");
                if ((iIntValue & 17) == 16 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    kg.a aVar25 = aVar13;
                    l0.t0 t0Var5 = t0Var3;
                    l0.o0 o0Var = l0.k.f26310a;
                    if (aVar25 != null) {
                        oVar8.W(-778610165);
                        t0.a aVar26 = q.F1;
                        oVar8.W(-1633490746);
                        boolean zG6 = oVar8.g(aVar25);
                        Object objM9 = oVar8.M();
                        if (zG6 || objM9 == o0Var) {
                            objM9 = new af.j3(aVar25, t0Var5, 2);
                            oVar8.i0(objM9);
                        }
                        oVar8.s(false);
                        z34 = false;
                        j0.t1.e(aVar26, (kg.a) objM9, null, q.G1, null, false, null, null, null, oVar8, 3078, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                        oVar8.s(false);
                    } else {
                        z34 = false;
                        oVar8.W(1633144289);
                        oVar8.s(false);
                    }
                    boolean z36 = z2;
                    if (z36) {
                        oVar8.W(-778599521);
                        t0.a aVar27 = q.H1;
                        oVar8.W(-1633490746);
                        Object objM10 = oVar8.M();
                        if (objM10 == o0Var) {
                            objM10 = new bf.t2(t0Var5, t0Var4, 2);
                            oVar8.i0(objM10);
                        }
                        oVar8.s(z34);
                        z35 = z36;
                        j0.t1.e(aVar27, (kg.a) objM10, null, q.I1, null, false, null, null, null, oVar8, 3126, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
                        oVar8.s(z34);
                    } else {
                        z35 = z36;
                        oVar8.W(1633462721);
                        oVar8.s(z34);
                    }
                    t0.a aVar28 = q.J1;
                    oVar8.W(-1633490746);
                    kg.a aVar29 = aVar14;
                    boolean zG7 = oVar8.g(aVar29);
                    Object objM11 = oVar8.M();
                    if (zG7 || objM11 == o0Var) {
                        objM11 = new af.j3(aVar29, t0Var5, 3);
                        oVar8.i0(objM11);
                    }
                    oVar8.s(z34);
                    j0.t1.e(aVar28, (kg.a) objM11, null, q.K1, null, z24, null, null, null, oVar8, 3078, 468);
                    t0.a aVar30 = q.L1;
                    oVar8.W(-1633490746);
                    kg.a aVar31 = aVar15;
                    boolean zG8 = oVar8.g(aVar31);
                    Object objM12 = oVar8.M();
                    if (zG8 || objM12 == o0Var) {
                        objM12 = new af.j3(aVar31, t0Var5, 4);
                        oVar8.i0(objM12);
                    }
                    oVar8.s(z34);
                    j0.t1.e(aVar30, (kg.a) objM12, null, q.M1, null, z25, null, null, null, oVar8, 3078, 468);
                    if (z35) {
                        oVar8.W(1634429921);
                        oVar8.s(z34);
                    } else {
                        oVar8.W(1634152192);
                        boolean z37 = !z23;
                        t0.a aVar32 = q.N1;
                        oVar8.W(-1633490746);
                        kg.a aVar33 = aVar16;
                        boolean zG9 = oVar8.g(aVar33);
                        Object objM13 = oVar8.M();
                        if (zG9 || objM13 == o0Var) {
                            objM13 = new af.j3(aVar33, t0Var5, 5);
                            oVar8.i0(objM13);
                        }
                        oVar8.s(z34);
                        j0.t1.e(aVar32, (kg.a) objM13, null, q.O1, null, z37, null, null, null, oVar8, 3078, 468);
                        oVar8.s(z34);
                    }
                }
                return vf.r.f34459a;
            }
        }), r20, 1572912, 60);
        r20.v();
        r20.u();
        r20.v();
        r20.v();
        r20.v();
        r20.u();
        r20.v();
        r20.v();
        if (num != null && !z26) {
            iVar3 = iVar6;
            if (iVar2 != iVar3) {
                r20.W(235137227);
                gf.c3.m(num.intValue(), null, r20, 0);
                r20.v();
            }
            if (iVar2 == xe.i.f35981b || z26) {
                k0Var2 = null;
                r20.W(-1300299563);
                r20.v();
            } else {
                r20.W(-1300485997);
                if (gVar.g() != null) {
                    r20.W(235145379);
                    k0Var2 = null;
                    gf.c3.j(null, r20, 0);
                    r20.v();
                } else {
                    k0Var2 = null;
                    if (gVar.k() == xe.k.f35995a) {
                        r20.W(235148449);
                        gf.c3.k(null, null, r20, 0);
                    } else {
                        r20.W(-1300313451);
                    }
                    r20.v();
                }
                r20.v();
            }
            if (gVar.j() != null || kotlin.jvm.internal.m.a(gVar.j(), "READY")) {
                r20.W(-1299953355);
                r20.v();
            } else {
                r20.W(-1300201293);
                String strI = gVar.i();
                if (strI == null) {
                    String lowerCase = gVar.j().toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    strI = qf.c.b(new Object[]{lowerCase}, R.string.t_a9f264c08c, "Paper: %1$s");
                }
                j0.a7.b(strI, null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) r20.l(j0.d7.f24060a)).a(), r20, 384, 0, 65530);
                r20.v();
            }
            if (z11) {
                r20.W(-1299915256);
                if (str == null) {
                    str15 = "";
                } else {
                    str15 = str;
                }
                o(f10, str15, r20, 0);
                r20.v();
            } else {
                r20.W(-1299749003);
                r20.v();
            }
            if (z12) {
                i11 = 6;
                r20.W(-1299640875);
                r20.v();
            } else {
                r20.W(-1299707184);
                i11 = 6;
                J0(str2, r20, 6);
                r20.v();
            }
            if (z13) {
                r20.W(-1299602900);
                J0(cf.t.b(cf.g.UNKNOWN), r20, 0);
                r20.v();
            } else {
                r20.W(-1299501995);
                r20.v();
            }
            if (z14) {
                r20.W(-1299458471);
                context10 = qf.c.f30553c;
                if (context10 != null) {
                    try {
                        objI13 = context10.getString(R.string.t_efe822fb79);
                    } catch (Throwable th7) {
                        objI13 = cf.n5.i(th7);
                    }
                    if (objI13 instanceof vf.h) {
                        objI13 = k0Var2;
                    }
                    str14 = (String) objI13;
                    if (str14 == null) {
                        str14 = "This legacy server has no valid server JAR. Create a new server with a valid JAR, then delete this entry.";
                    }
                } else {
                    str14 = "This legacy server has no valid server JAR. Create a new server with a valid JAR, then delete this entry.";
                }
                J0(str14, r20, 0);
                r20.v();
            } else {
                r20.W(-1299247051);
                r20.v();
            }
            if (k0Var == null && ze.c.r(k0Var, gVar.c(), z26, iVar2)) {
                k0Var3 = k0Var;
            } else {
                k0Var3 = k0Var2;
            }
            if (k0Var3 != null) {
                r20.W(235204835);
                if (z15 || z16) {
                    z32 = false;
                } else {
                    z32 = true;
                }
                iVar4 = iVar2;
                i12 = i11;
                x6.q(k0Var3, iVar4, aVar, aVar2, null, z32, z17, false, r20, 0);
                r20.v();
            } else {
                i12 = i11;
                iVar4 = iVar2;
                if (iVar4 == iVar3) {
                    r20.W(235212154);
                    a(0, r20);
                } else {
                    r20.W(-1298345323);
                }
                r20.v();
            }
            if (z18 || iVar4 != iVar3) {
                r20.W(-1298191440);
                r20.v();
                r7 = k0Var2;
            } else {
                r20.W(-1298263824);
                r20.W(5004770);
                boolean zE = r20.e(iVar4.ordinal());
                Object objM9 = r20.M();
                if (zE || objM9 == obj6) {
                    objM9 = cf.l3.M(gVar.f35959f);
                    r20.i0(objM9);
                }
                r20.v();
                r20.v();
                r7 = (String) objM9;
            }
            if (z18 || !z2) {
                i13 = 5004770;
                if (str3 != null || sg.k.s0(str3)) {
                    iVar4 = iVar4;
                    i13 = 5004770;
                    if (z2) {
                        str6 = str4;
                        if (kotlin.jvm.internal.m.a(str6, "Time Expired")) {
                            r20.W(-1296561707);
                            J0(androidx.room.p0.p(R.string.win_time_required, r20), r20, 0);
                            str7 = "toLowerCase(...)";
                            of.f0.o(aVar2, null, false, null, null, null, null, q.P1, oVar, 805306368, 510);
                            l0.o oVar8 = oVar;
                            oVar8.v();
                            r18 = oVar8;
                            i14 = 0;
                            r12 = r18;
                        }
                    } else {
                        str6 = str4;
                    }
                    str7 = r2;
                    if (z2) {
                        r20.W(-1296153096);
                        strG = qf.c.g(aVar4);
                        if (aVar4 == qf.a.f30491c || strG == null) {
                            r20.W(235299287);
                            if (strG == null) {
                                strG = O0(str6);
                            }
                            i14 = 0;
                            a0(strG, r20, 0);
                            r20.v();
                            r10 = r20;
                        } else {
                            r20.W(-1295866749);
                            J0(strG, r20, 0);
                            of.f0.o(aVar5, null, false, null, null, null, null, q.Q1, oVar, 805306368, 510);
                            l0.o oVar9 = oVar;
                            oVar9.v();
                            i14 = 0;
                            r10 = oVar9;
                        }
                        r10.v();
                        r12 = r10;
                    } else {
                        i14 = 0;
                        r20.W(-1295571691);
                        r20.v();
                        r12 = r20;
                    }
                } else {
                    r20.W(-1297295911);
                    if (bVar != null) {
                        bVar2 = bVar;
                        str8 = str3;
                        ?? r21 = cf.g1.c(str8, bVar2.f19756b) ? bVar2 : k0Var2;
                        if (r21 != 0) {
                            ValueOf = Integer.valueOf(r21.f19757c);
                        }
                        if (bVar2 == null && ValueOf == 0) {
                            r11 = bVar2;
                        } else {
                            r11 = k0Var2;
                        }
                        q0(str8, aVar3, false, ValueOf, cVar, r11, oVar, 0, 4);
                        oVar2 = oVar;
                        if (bVar2 == null && ValueOf == 0) {
                            oVar2.W(235265181);
                            b(bVar2, cVar, oVar2, 0);
                        } else {
                            oVar2.W(-1296667851);
                        }
                        oVar2.v();
                        oVar2.v();
                        r19 = oVar2;
                    } else {
                        str8 = str3;
                        bVar2 = bVar;
                    }
                    ValueOf = k0Var2;
                    if (bVar2 == null) {
                        r11 = k0Var2;
                    } else {
                        r11 = k0Var2;
                    }
                    q0(str8, aVar3, false, ValueOf, cVar, r11, oVar, 0, 4);
                    oVar2 = oVar;
                    if (bVar2 == null) {
                        oVar2.W(-1296667851);
                    } else {
                        oVar2.W(-1296667851);
                    }
                    oVar2.v();
                    oVar2.v();
                    r19 = oVar2;
                }
                if (z20 || gVar.g() != null || z14) {
                    gVar2 = gVar;
                    r12.W(-1295306827);
                } else {
                    r12.W(235307752);
                    c(gVar, z2, (iVar4 != xe.i.f35980a || z26) ? i14 : 1, aVar6, null, r12, 0);
                    gVar2 = gVar;
                }
                r12.v();
                if (z20) {
                    gVar3 = gVar2;
                    i15 = i14;
                    i16 = i13;
                    lVar2 = lVar4;
                    z27 = true;
                    r12.W(-1293783115);
                    r12.v();
                    r13 = r12;
                } else {
                    r12.W(-1295230381);
                    String str18 = ((ucVar != null || (tcVarA = ucVar.a()) == null || (strName = tcVarA.name()) == null) && (strName = gVar2.F) == null) ? "" : strName;
                    zContains = wf.d0.J("FAILED", "CANCELLED", "INTERRUPTED", "UNSUPPORTED").contains(str18);
                    if (zContains) {
                        context9 = qf.c.f30553c;
                        if (context9 != null) {
                            try {
                                objI12 = context9.getString(R.string.t_237a0bf1f8);
                            } catch (Throwable th8) {
                                objI12 = cf.n5.i(th8);
                            }
                            obj5 = objI12;
                            if (obj5 instanceof vf.h) {
                                obj5 = k0Var2;
                            }
                            str11 = (String) obj5;
                            if (str11 == null) {
                                str11 = "Modpack installation needs attention";
                            }
                        } else {
                            str11 = "Modpack installation needs attention";
                        }
                    } else {
                        context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI11 = context8.getString(R.string.t_3b6a412fbf);
                            } catch (Throwable th9) {
                                objI11 = cf.n5.i(th9);
                            }
                            obj4 = objI11;
                            if (obj4 instanceof vf.h) {
                                obj4 = k0Var2;
                            }
                            str11 = (String) obj4;
                            if (str11 == null) {
                                str11 = "Downloading modpack files…";
                            }
                        } else {
                            str11 = "Downloading modpack files…";
                        }
                    }
                    String str19 = str11;
                    if (zContains) {
                        jA = of.k.d();
                    } else {
                        jA = of.k.a();
                    }
                    str12 = str18;
                    lVar2 = lVar4;
                    j0.a7.b(str19, null, jA, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131066);
                    if ((ucVar != null || (strU = ucVar.f5017e) == null) && (strU = gVar.G) == null) {
                        String lowerCase2 = str12.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase2, str7);
                        strU = sg.r.U(lowerCase2, '_', ' ');
                    }
                    j0.a7.b(strU, null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
                    oVar4 = oVar;
                    if (zContains || !kotlin.jvm.internal.m.a(gVar.g(), "CURSEFORGE")) {
                        gVar3 = gVar;
                        ucVar2 = ucVar;
                        i15 = 0;
                        oVar4.W(-1294523147);
                    } else {
                        oVar4.W(235333838);
                        ucVar2 = ucVar;
                        if (ucVar2 == null || (str13 = ucVar2.f5017e) == null) {
                            gVar3 = gVar;
                            str13 = gVar3.G;
                        } else {
                            gVar3 = gVar;
                        }
                        i15 = 0;
                        Q(str13, oVar4, 0);
                    }
                    oVar4.v();
                    if (zContains) {
                        obj6 = obj6;
                        i16 = 5004770;
                        z27 = true;
                        if (aVar8 != null) {
                            oVar4.W(-1293967100);
                            of.f0.o(aVar8, null, false, null, null, null, null, q.S1, oVar, 805306368, 510);
                            l0.o oVar10 = oVar;
                            oVar10.v();
                            oVar5 = oVar10;
                        } else {
                            oVar4.W(-1293797003);
                            oVar4.v();
                            oVar5 = oVar4;
                        }
                    } else {
                        oVar4.W(-1294478073);
                        if (ucVar2 != null || ucVar2.b() <= 0) {
                            obj6 = obj6;
                            z31 = true;
                            i16 = 5004770;
                            oVar4.W(235345704);
                            of.f0.h(androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 6, 14);
                            oVar.v();
                        } else {
                            oVar4.W(235340597);
                            i16 = 5004770;
                            oVar4.W(5004770);
                            boolean zI2 = oVar4.i(ucVar2);
                            Object objM10 = oVar4.M();
                            obj6 = obj6;
                            if (zI2 || objM10 == obj6) {
                                z31 = true;
                                objM10 = new o0(ucVar2, 1);
                                oVar4.i0(objM10);
                            } else {
                                z31 = true;
                            }
                            oVar4.v();
                            of.f0.i((kg.a) objM10, androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 48, 28);
                            oVar4.v();
                        }
                        z27 = z31;
                        of.f0.o(aVar7, null, false, null, null, null, null, q.R1, oVar, 805306368, 510);
                        l0.o oVar11 = oVar;
                        oVar11.v();
                        oVar5 = oVar11;
                    }
                    oVar5.v();
                    r13 = oVar5;
                }
                if (gVar3.g() != null) {
                    r13.W(-1293718883);
                    String str20 = gVar3.H;
                    r13.W(i16);
                    zG2 = r13.g(str20);
                    objM2 = r13.M();
                    if (zG2 || objM2 == obj6) {
                        try {
                            str10 = gVar3.H;
                            if (str10 == null) {
                                str10 = "{}";
                            }
                            objI10 = new JSONObject(str10);
                        } catch (Throwable th10) {
                            objI10 = cf.n5.i(th10);
                        }
                        obj = objI10;
                        if (vf.i.c(obj)) {
                            obj = k0Var2;
                        }
                        objM2 = (JSONObject) obj;
                        r13.i0(objM2);
                    }
                    jSONObject = (JSONObject) objM2;
                    r13.v();
                    if (jSONObject != null) {
                        OptString = jSONObject.optString("displayName");
                    } else {
                        OptString = k0Var2;
                    }
                    if (jSONObject != null) {
                        OptString2 = jSONObject.optString("releaseName");
                    } else {
                        OptString2 = k0Var2;
                    }
                    arrayListH = wf.l.H(new String[]{OptString, OptString2});
                    arrayList = new ArrayList();
                    size = arrayListH.size();
                    i18 = i15;
                    while (i18 < size) {
                        obj3 = arrayListH.get(i18);
                        i18++;
                        if (!sg.k.s0((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    obj2 = obj6;
                    j0.a7.b(wf.m.s0(arrayList, " · ", null, null, null, 62), null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) r13.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
                    oVar3 = oVar;
                    if (z20) {
                        oVar3.W(-1293333956);
                        String strC2 = gVar.c();
                        i16 = 5004770;
                        oVar3.W(5004770);
                        zG3 = oVar3.g(strC2);
                        Object objM11 = oVar3.M();
                        obj6 = obj2;
                        if (!zG3 || objM11 == obj6) {
                            new cf.p4();
                            gVar4 = gVar;
                            objW = cf.p4.w(context, gVar4);
                            oVar3.i0(objW);
                        } else {
                            objW = objM11;
                            gVar4 = gVar;
                        }
                        File file3 = (File) objW;
                        oVar3.v();
                        z28 = z21;
                        if (z28 || z22) {
                            z30 = false;
                        } else {
                            z30 = z27;
                        }
                        Y(file3, iVar, z30, aVar6, oVar3, 0);
                        iVar5 = iVar;
                        oVar3.v();
                    } else {
                        iVar5 = iVar;
                        gVar4 = gVar;
                        z28 = z21;
                        obj6 = obj2;
                        i16 = 5004770;
                        oVar3.W(-1293094667);
                        oVar3.v();
                    }
                    oVar3.v();
                    r14 = oVar3;
                } else {
                    iVar5 = iVar;
                    z28 = z21;
                    gVar4 = gVar3;
                    r13.W(-1293080779);
                    r13.v();
                    r14 = r13;
                }
                if (!z2 || z14 || z13) {
                    r15 = 0;
                    r14.W(-1292923051);
                    r14.v();
                } else {
                    r14.W(-1293007619);
                    r15 = 0;
                    i0(bool, z28, aVar9, r14, 0);
                    r14.v();
                }
                if (gVar4.g() == null || (gVar4.f35967o && iVar5 == xe.i.f35982c)) {
                    r14.W(235391605);
                    x.f fVarG2 = x.i.g(8);
                    r14.W(1098475987);
                    x.e0 e0VarC = x.c0.c(fVarG2, x.i.f35176c, r14);
                    i17 = -1323940314;
                    r14.W(-1323940314);
                    iF = l0.p.F(r14);
                    l0.e1 e1VarA7 = r14.A();
                    s1.k.f31854y.getClass();
                    iVarA = s1.j.a();
                    t0.a aVarH7 = q1.v0.h(lVar2);
                    r14.Z();
                    if (r14.D()) {
                        r14.n(iVarA);
                    } else {
                        r14.l0();
                    }
                    l0.p.V(e0VarC, s1.j.c(), r14);
                    l0.p.V(e1VarA7, s1.j.d(), r14);
                    hVarB = s1.j.b();
                    if (r14.D() || !kotlin.jvm.internal.m.a(r14.M(), Integer.valueOf(iF))) {
                        l.c.r(iF, r14, iF, hVarB);
                    }
                    num2 = r10;
                    a4.a.v(r14, aVarH7, r14, num2, 2058660585);
                    if (gVar4.g() != null) {
                        objC = t.f.c(-1878034766, i16, r14);
                        if (objC == obj6) {
                            objC = new z4(t0Var, r15);
                            r14.i0(objC);
                        }
                        r14.v();
                        of.f0.o((kg.a) objC, null, z28, null, null, null, null, q.T1, r14, 805306374, 506);
                        r14.v();
                    } else {
                        r14.W(-1877782023);
                        r14.v();
                    }
                    if (gVar4.f35967o || iVar5 != xe.i.f35982c) {
                        z28 = z21;
                        r14.W(-1877396135);
                        r14.v();
                    } else {
                        Object objC2 = t.f.c(-1877695006, i16, r14);
                        if (objC2 == obj6) {
                            objC2 = new x3(t0Var2, 25);
                            r14.i0(objC2);
                        }
                        r14.v();
                        of.f0.o((kg.a) objC2, null, z21, null, null, null, null, q.U1, r14, 805306374, 506);
                        z28 = z21;
                        r14.v();
                    }
                    r14.v();
                    r14.u();
                    r14.v();
                    r14.v();
                    r14.v();
                } else {
                    r14.W(-1292049099);
                    r14.v();
                    num2 = 0;
                    i17 = -1323940314;
                }
                if (z14) {
                    r14.W(-1291952534);
                    ea.z.a(androidx.compose.foundation.layout.c.f(lVar2), null, t0.f.b(r14, -796178885, new kg.f() { // from class: lf.w4
                        @Override // kg.f
                        public final Object invoke(Object obj7, Object obj8, Object obj9) throws Throwable {
                            Object objI17;
                            Object objI18;
                            boolean z34 = z23;
                            kg.a aVar25 = aVar16;
                            boolean z35 = z28;
                            kg.a aVar26 = aVar17;
                            x.r BoxWithConstraints = (x.r) obj7;
                            l0.o oVar12 = (l0.o) obj8;
                            int iIntValue = ((Integer) obj9).intValue();
                            kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= oVar12.g(BoxWithConstraints) ? 4 : 2;
                            }
                            if ((iIntValue & 19) == 18 && oVar12.E()) {
                                oVar12.Q();
                            } else {
                                String str21 = "Files";
                                if (Float.compare(BoxWithConstraints.a(), 330) < 0) {
                                    oVar12.W(2139283765);
                                    x.d dVar2 = x.i.f35174a;
                                    x.f fVarE = x8.b.e(8, oVar12, -483455358);
                                    x0.l lVar5 = x0.l.f35300a;
                                    q1.h0 h0VarA5 = x.s.a(fVarE, x0.b.H, oVar12);
                                    oVar12.W(-1323940314);
                                    int i21 = oVar12.P;
                                    l0.e1 e1VarO = oVar12.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar7 = s1.j.f31843b;
                                    t0.a aVarH8 = q1.v0.h(lVar5);
                                    oVar12.Z();
                                    if (oVar12.O) {
                                        oVar12.n(iVar7);
                                    } else {
                                        oVar12.l0();
                                    }
                                    l0.p.V(h0VarA5, s1.j.f31847f, oVar12);
                                    l0.p.V(e1VarO, s1.j.f31846e, oVar12);
                                    s1.h hVar = s1.j.f31848g;
                                    if (oVar12.O || !kotlin.jvm.internal.m.a(oVar12.M(), Integer.valueOf(i21))) {
                                        l.c.r(i21, oVar12, i21, hVar);
                                    }
                                    l.c.v(oVar12, aVarH8, oVar12, 0, 2058660585);
                                    x.b0(z34, aVar25, androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 46), oVar12, 384);
                                    h1.f fVarM = cf.j3.m();
                                    Context context15 = qf.c.f30553c;
                                    if (context15 != null) {
                                        try {
                                            objI18 = context15.getString(R.string.t_6ce6c512ea);
                                        } catch (Throwable th11) {
                                            objI18 = cf.n5.i(th11);
                                        }
                                        String str22 = (String) (objI18 instanceof vf.h ? null : objI18);
                                        if (str22 != null) {
                                            str21 = str22;
                                        }
                                    }
                                    x.v0(fVarM, str21, 0L, z35, aVar26, androidx.compose.foundation.layout.c.f1153a, oVar12, 196608, 4);
                                    l.c.w(oVar12, false, true, false, false);
                                    oVar12.s(false);
                                } else {
                                    oVar12.W(2140136234);
                                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                                    x.d dVar3 = x.i.f35174a;
                                    x.f fVar2 = new x.f(8);
                                    x0.f fVar3 = x0.b.F;
                                    oVar12.W(693286680);
                                    q1.h0 h0VarA6 = x.a1.a(fVar2, fVar3, oVar12);
                                    oVar12.W(-1323940314);
                                    int i22 = oVar12.P;
                                    l0.e1 e1VarO2 = oVar12.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar8 = s1.j.f31843b;
                                    t0.a aVarH9 = q1.v0.h(fillElement);
                                    oVar12.Z();
                                    if (oVar12.O) {
                                        oVar12.n(iVar8);
                                    } else {
                                        oVar12.l0();
                                    }
                                    l0.p.V(h0VarA6, s1.j.f31847f, oVar12);
                                    l0.p.V(e1VarO2, s1.j.f31846e, oVar12);
                                    s1.h hVar2 = s1.j.f31848g;
                                    if (oVar12.O || !kotlin.jvm.internal.m.a(oVar12.M(), Integer.valueOf(i22))) {
                                        l.c.r(i22, oVar12, i22, hVar2);
                                    }
                                    l.c.v(oVar12, aVarH9, oVar12, 0, 2058660585);
                                    if (1.0f <= 0.0d) {
                                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                    }
                                    x.b0(z34, aVar25, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), oVar12, 0);
                                    h1.f fVarM2 = cf.j3.m();
                                    Context context16 = qf.c.f30553c;
                                    if (context16 != null) {
                                        try {
                                            objI17 = context16.getString(R.string.t_6ce6c512ea);
                                        } catch (Throwable th12) {
                                            objI17 = cf.n5.i(th12);
                                        }
                                        String str23 = (String) (objI17 instanceof vf.h ? null : objI17);
                                        if (str23 != null) {
                                            str21 = str23;
                                        }
                                    }
                                    x.v0(fVarM2, str21, 0L, z35, aVar26, null, oVar12, 0, 36);
                                    l.c.w(oVar12, false, true, false, false);
                                    oVar12.s(false);
                                }
                            }
                            return vf.r.f34459a;
                        }
                    }), r14, 3078, 6);
                    r14.v();
                } else if (iVar5 == xe.i.f35982c) {
                    r14.W(-1290014259);
                    if (z28 || z8) {
                        r17 = r15;
                    } else {
                        r17 = z27;
                    }
                    s0(z8, z15, r17, aVar6, aVar10, r14, 0);
                    r14.U(235490928, gVar4.c());
                    if (jVar == null) {
                        jVar3 = new xe.j();
                    } else {
                        jVar3 = jVar;
                    }
                    t0(jVar3, r14, r15);
                    r14.s(r15);
                    r14.v();
                } else {
                    r14.W(-1289544175);
                    if (!z16 || iVar5 == xe.i.f35981b) {
                        r16 = z27;
                    } else {
                        r16 = r15;
                    }
                    String str21 = "Stop";
                    if (z23) {
                        context7 = qf.c.f30553c;
                        if (context7 != null) {
                            try {
                                objI9 = context7.getString(R.string.t_2cda36c95c);
                            } catch (Throwable th11) {
                                objI9 = cf.n5.i(th11);
                            }
                            if (objI9 instanceof vf.h) {
                                objI9 = k0Var2;
                            }
                            str9 = (String) objI9;
                            if (str9 == null) {
                                str9 = "Deleting";
                            }
                        } else {
                            str9 = "Deleting";
                        }
                    } else if (z8) {
                        context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI7 = context6.getString(R.string.t_930576e83c);
                            } catch (Throwable th12) {
                                objI7 = cf.n5.i(th12);
                            }
                            if (objI7 instanceof vf.h) {
                                objI7 = k0Var2;
                            }
                            str9 = (String) objI7;
                            if (str9 == null) {
                                str9 = "Stopping";
                            }
                        } else {
                            str9 = "Stopping";
                        }
                    } else if (r16 != 0) {
                        context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.t_7725e05476);
                            } catch (Throwable th13) {
                                objI6 = cf.n5.i(th13);
                            }
                            if (objI6 instanceof vf.h) {
                                objI6 = k0Var2;
                            }
                            str9 = (String) objI6;
                            if (str9 == null) {
                                str9 = "Starting";
                            }
                        } else {
                            str9 = "Starting";
                        }
                    } else if (z2) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            try {
                                objI5 = context4.getString(R.string.t_9e253470c8);
                            } catch (Throwable th14) {
                                objI5 = cf.n5.i(th14);
                            }
                            if (objI5 instanceof vf.h) {
                                objI5 = k0Var2;
                            }
                            str9 = (String) objI5;
                            if (str9 == null) {
                                str9 = "Stop";
                            }
                        } else {
                            str9 = "Stop";
                        }
                    } else if (z22) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_1526a17ee7);
                            } catch (Throwable th15) {
                                objI4 = cf.n5.i(th15);
                            }
                            if (objI4 instanceof vf.h) {
                                objI4 = k0Var2;
                            }
                            str9 = (String) objI4;
                            if (str9 == null) {
                                str9 = "Unlock";
                            }
                        } else {
                            str9 = "Unlock";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.t_952f375412);
                            } catch (Throwable th16) {
                                objI3 = cf.n5.i(th16);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = k0Var2;
                            }
                            str9 = (String) objI3;
                            if (str9 == null) {
                                str9 = "Start";
                            }
                        } else {
                            str9 = "Start";
                        }
                    }
                    r14.W(-1633490746);
                    zG = r14.g(aVar11) | r14.g(aVar6);
                    objM = r14.M();
                    if (zG || objM == obj6) {
                        objM = new b4(aVar11, aVar6, 2);
                        r14.i0(objM);
                    }
                    kg.a aVar25 = (kg.a) objM;
                    r14.v();
                    x0.o oVarF = androidx.compose.foundation.layout.c.f(lVar2);
                    if (!z2 && r16 == 0) {
                        aVar20 = of.a.Redstone;
                    } else if (z22) {
                        aVar20 = of.a.Gold;
                    } else {
                        aVar20 = of.a.Grass;
                    }
                    if (z2) {
                        fVarO = cf.n5.s();
                    } else if (z22) {
                        fVarO = z7.e0.h();
                    } else {
                        fVarO = jg.o();
                    }
                    if (!z2 || z22) {
                        z29 = false;
                    } else {
                        z29 = z27;
                    }
                    if (r16 == 0 && !z8) {
                        z27 = false;
                    }
                    of.l.b(str9, aVar25, oVarF, aVar20, fVarO, z15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z29, z27, r14, 384, 64);
                    if (r16 != 0 || z8) {
                        r14.W(-1287833099);
                        r14.v();
                    } else {
                        r14.W(235544903);
                        Context context15 = qf.c.f30553c;
                        if (context15 != null) {
                            try {
                                objI8 = context15.getString(R.string.t_9e253470c8);
                            } catch (Throwable th17) {
                                objI8 = cf.n5.i(th17);
                            }
                            Object obj7 = objI8;
                            if (obj7 instanceof vf.h) {
                                obj7 = k0Var2;
                            }
                            String str22 = (String) obj7;
                            if (str22 != null) {
                                str21 = str22;
                            }
                        }
                        r14.W(-1633490746);
                        boolean zG6 = r14.g(aVar11) | r14.g(aVar12);
                        Object objM12 = r14.M();
                        if (zG6 || objM12 == obj6) {
                            objM12 = new b4(aVar11, aVar12, 3);
                            r14.i0(objM12);
                        }
                        r14.v();
                        of.l.b(str21, (kg.a) objM12, androidx.compose.foundation.layout.c.f(lVar2), of.a.Redstone, cf.n5.s(), false, 44, false, false, r14, 1576320, 416);
                        r14.v();
                    }
                    if (!z2 || z8) {
                        r14.W(-1286971051);
                        r14.v();
                    } else {
                        r14.W(235557180);
                        x0.o oVarF2 = androidx.compose.foundation.layout.c.f(lVar2);
                        x.f fVarG3 = x.i.g(10);
                        r14.W(693286680);
                        q1.h0 h0VarA5 = x.a1.a(fVarG3, x0.b.E, r14);
                        r14.W(i17);
                        int iF8 = l0.p.F(r14);
                        l0.e1 e1VarA8 = r14.A();
                        s1.k.f31854y.getClass();
                        s1.i iVarA8 = s1.j.a();
                        t0.a aVarH8 = q1.v0.h(oVarF2);
                        r14.Z();
                        if (r14.D()) {
                            r14.n(iVarA8);
                        } else {
                            r14.l0();
                        }
                        s1.h hVarN7 = a4.a.n(r14, h0VarA5, r14, e1VarA8);
                        if (r14.D() || !kotlin.jvm.internal.m.a(r14.M(), Integer.valueOf(iF8))) {
                            l.c.r(iF8, r14, iF8, hVarN7);
                        }
                        a4.a.v(r14, aVarH8, r14, num2, 2058660585);
                        x.f0 f0Var3 = f0Var;
                        of.l.a(qf.c.f(R.string.t_c7f73bb54d, "Settings"), ii.q(), aVar18, f0Var3.b(1.0f, true), z28, 0L, r14, 0);
                        if (gVar4.k() == xe.k.f35995a) {
                            r14.W(565308573);
                            of.l.a(qf.c.f(R.string.t_ab2e26dd8b, "Plugins"), a.a.e(), aVar19, f0Var3.b(1.0f, true), z21, 0L, r14, 0);
                        } else {
                            r14.W(344860912);
                        }
                        r14.v();
                        of.l.a(qf.c.f(R.string.t_6ce6c512ea, "Files"), cf.j3.m(), aVar17, f0Var3.b(1.0f, true), z21, 0L, r14, 0);
                        r14.v();
                        r14.u();
                        r14.v();
                        r14.v();
                        r14.v();
                    }
                    if (z2) {
                        r14.W(-1349410507);
                        r14.U(235581360, gVar4.c());
                        if (jVar == null) {
                            jVar2 = new xe.j();
                        } else {
                            jVar2 = jVar;
                        }
                        t0(jVar2, r14, 0);
                        r14.s(false);
                    } else {
                        r14.W(-1286848043);
                    }
                    r14.v();
                    r14.v();
                }
                r14.v();
                r14.u();
                r14.v();
                r14.v();
            }
            r20.W(-1298120356);
            if (r7 != 0) {
                r20.W(-1298086256);
                t1.y0 y0Var2 = (t1.y0) r20.l(t1.c1.f32533d);
                b10 = -1633490746;
                r20.W(-1633490746);
                boolean zI3 = r20.i(y0Var2) | r20.g(r7);
                Object objM13 = r20.M();
                if (zI3 || objM13 == obj6) {
                    objM13 = new x4(y0Var2, (String) r7);
                    r20.i0(objM13);
                }
                kg.a aVar26 = (kg.a) objM13;
                r20.v();
                Object obj8 = z19 ? 19132 : k0Var2;
                i19 = 5004770;
                r20.W(5004770);
                boolean zI4 = r20.i(y0Var2);
                Object objM14 = r20.M();
                if (zI4 || objM14 == obj6) {
                    objM14 = new kf.y(y0Var2, i12);
                    r20.i0(objM14);
                }
                r20.v();
                q0(r7, aVar26, true, obj8, (kg.c) objM14, null, r20, 384, 32);
                r20.v();
            } else {
                b10 = -1633490746;
                i19 = 5004770;
                r20.W(-1297576864);
                a0(androidx.room.p0.p(iVar4 == iVar3 ? R.string.home_no_wifi : R.string.home_starting, r20), r20, 0);
                r20.v();
            }
            r20.v();
            i13 = i19;
            r19 = r20;
            str7 = r2;
            r18 = r19;
            i14 = 0;
            r12 = r18;
            if (z20) {
                gVar2 = gVar;
                r12.W(-1295306827);
            } else {
                gVar2 = gVar;
                r12.W(-1295306827);
            }
            r12.v();
            if (z20) {
                r12.W(-1295230381);
                if (ucVar != null) {
                }
                zContains = wf.d0.J("FAILED", "CANCELLED", "INTERRUPTED", "UNSUPPORTED").contains(str18);
                if (zContains) {
                    context9 = qf.c.f30553c;
                    if (context9 != null) {
                        objI12 = context9.getString(R.string.t_237a0bf1f8);
                        obj5 = objI12;
                        if (obj5 instanceof vf.h) {
                            obj5 = k0Var2;
                        }
                        str11 = (String) obj5;
                        if (str11 == null) {
                            str11 = "Modpack installation needs attention";
                        }
                    } else {
                        str11 = "Modpack installation needs attention";
                    }
                } else {
                    context8 = qf.c.f30553c;
                    if (context8 != null) {
                        objI11 = context8.getString(R.string.t_3b6a412fbf);
                        obj4 = objI11;
                        if (obj4 instanceof vf.h) {
                            obj4 = k0Var2;
                        }
                        str11 = (String) obj4;
                        if (str11 == null) {
                            str11 = "Downloading modpack files…";
                        }
                    } else {
                        str11 = "Downloading modpack files…";
                    }
                }
                String str110 = str11;
                if (zContains) {
                    jA = of.k.d();
                } else {
                    jA = of.k.a();
                }
                str12 = str18;
                lVar2 = lVar4;
                j0.a7.b(str110, null, jA, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131066);
                if (ucVar != null) {
                    String lowerCase3 = str12.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase3, str7);
                    strU = sg.r.U(lowerCase3, '_', ' ');
                } else {
                    String lowerCase4 = str12.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase4, str7);
                    strU = sg.r.U(lowerCase4, '_', ' ');
                }
                j0.a7.b(strU, null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
                oVar4 = oVar;
                if (zContains) {
                    gVar3 = gVar;
                    ucVar2 = ucVar;
                    i15 = 0;
                    oVar4.W(-1294523147);
                } else {
                    gVar3 = gVar;
                    ucVar2 = ucVar;
                    i15 = 0;
                    oVar4.W(-1294523147);
                }
                oVar4.v();
                if (zContains) {
                    oVar4.W(-1294478073);
                    if (ucVar2 != null) {
                        obj6 = obj6;
                        z31 = true;
                        i16 = 5004770;
                        oVar4.W(235345704);
                        of.f0.h(androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 6, 14);
                        oVar.v();
                    } else {
                        obj6 = obj6;
                        z31 = true;
                        i16 = 5004770;
                        oVar4.W(235345704);
                        of.f0.h(androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 6, 14);
                        oVar.v();
                    }
                    z27 = z31;
                    of.f0.o(aVar7, null, false, null, null, null, null, q.R1, oVar, 805306368, 510);
                    l0.o oVar12 = oVar;
                    oVar12.v();
                    oVar5 = oVar12;
                } else {
                    obj6 = obj6;
                    i16 = 5004770;
                    z27 = true;
                    if (aVar8 != null) {
                        oVar4.W(-1293967100);
                        of.f0.o(aVar8, null, false, null, null, null, null, q.S1, oVar, 805306368, 510);
                        l0.o oVar13 = oVar;
                        oVar13.v();
                        oVar5 = oVar13;
                    } else {
                        oVar4.W(-1293797003);
                        oVar4.v();
                        oVar5 = oVar4;
                    }
                }
                oVar5.v();
                r13 = oVar5;
            } else {
                gVar3 = gVar2;
                i15 = i14;
                i16 = i13;
                lVar2 = lVar4;
                z27 = true;
                r12.W(-1293783115);
                r12.v();
                r13 = r12;
            }
            if (gVar3.g() != null) {
                r13.W(-1293718883);
                String str23 = gVar3.H;
                r13.W(i16);
                zG2 = r13.g(str23);
                objM2 = r13.M();
                if (zG2) {
                    str10 = gVar3.H;
                    if (str10 == null) {
                        str10 = "{}";
                    }
                    objI10 = new JSONObject(str10);
                    obj = objI10;
                    if (vf.i.c(obj)) {
                        obj = k0Var2;
                    }
                    objM2 = (JSONObject) obj;
                    r13.i0(objM2);
                } else {
                    str10 = gVar3.H;
                    if (str10 == null) {
                        str10 = "{}";
                    }
                    objI10 = new JSONObject(str10);
                    obj = objI10;
                    if (vf.i.c(obj)) {
                        obj = k0Var2;
                    }
                    objM2 = (JSONObject) obj;
                    r13.i0(objM2);
                }
                jSONObject = (JSONObject) objM2;
                r13.v();
                if (jSONObject != null) {
                    OptString = jSONObject.optString("displayName");
                } else {
                    OptString = k0Var2;
                }
                if (jSONObject != null) {
                    OptString2 = jSONObject.optString("releaseName");
                } else {
                    OptString2 = k0Var2;
                }
                arrayListH = wf.l.H(new String[]{OptString, OptString2});
                arrayList = new ArrayList();
                size = arrayListH.size();
                i18 = i15;
                while (i18 < size) {
                    obj3 = arrayListH.get(i18);
                    i18++;
                    if (!sg.k.s0((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                obj2 = obj6;
                j0.a7.b(wf.m.s0(arrayList, " · ", null, null, null, 62), null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) r13.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
                oVar3 = oVar;
                if (z20) {
                    oVar3.W(-1293333956);
                    String strC3 = gVar.c();
                    i16 = 5004770;
                    oVar3.W(5004770);
                    zG3 = oVar3.g(strC3);
                    Object objM15 = oVar3.M();
                    obj6 = obj2;
                    if (zG3) {
                        new cf.p4();
                        gVar4 = gVar;
                        objW = cf.p4.w(context, gVar4);
                        oVar3.i0(objW);
                    } else {
                        new cf.p4();
                        gVar4 = gVar;
                        objW = cf.p4.w(context, gVar4);
                        oVar3.i0(objW);
                    }
                    File file4 = (File) objW;
                    oVar3.v();
                    z28 = z21;
                    if (z28) {
                        z30 = false;
                    } else {
                        z30 = false;
                    }
                    Y(file4, iVar, z30, aVar6, oVar3, 0);
                    iVar5 = iVar;
                    oVar3.v();
                } else {
                    iVar5 = iVar;
                    gVar4 = gVar;
                    z28 = z21;
                    obj6 = obj2;
                    i16 = 5004770;
                    oVar3.W(-1293094667);
                    oVar3.v();
                }
                oVar3.v();
                r14 = oVar3;
            } else {
                iVar5 = iVar;
                z28 = z21;
                gVar4 = gVar3;
                r13.W(-1293080779);
                r13.v();
                r14 = r13;
            }
            if (z2) {
                r15 = 0;
                r14.W(-1292923051);
                r14.v();
            } else {
                r15 = 0;
                r14.W(-1292923051);
                r14.v();
            }
            if (gVar4.g() == null) {
                r14.W(235391605);
                x.f fVarG4 = x.i.g(8);
                r14.W(1098475987);
                x.e0 e0VarC2 = x.c0.c(fVarG4, x.i.f35176c, r14);
                i17 = -1323940314;
                r14.W(-1323940314);
                iF = l0.p.F(r14);
                l0.e1 e1VarA9 = r14.A();
                s1.k.f31854y.getClass();
                iVarA = s1.j.a();
                t0.a aVarH9 = q1.v0.h(lVar2);
                r14.Z();
                if (r14.D()) {
                    r14.n(iVarA);
                } else {
                    r14.l0();
                }
                l0.p.V(e0VarC2, s1.j.c(), r14);
                l0.p.V(e1VarA9, s1.j.d(), r14);
                hVarB = s1.j.b();
                if (r14.D()) {
                    l.c.r(iF, r14, iF, hVarB);
                } else {
                    l.c.r(iF, r14, iF, hVarB);
                }
                num2 = r10;
                a4.a.v(r14, aVarH9, r14, num2, 2058660585);
                if (gVar4.g() != null) {
                    objC = t.f.c(-1878034766, i16, r14);
                    if (objC == obj6) {
                        objC = new z4(t0Var, r15);
                        r14.i0(objC);
                    }
                    r14.v();
                    of.f0.o((kg.a) objC, null, z28, null, null, null, null, q.T1, r14, 805306374, 506);
                    r14.v();
                } else {
                    r14.W(-1877782023);
                    r14.v();
                }
                if (gVar4.f35967o) {
                    z28 = z21;
                    r14.W(-1877396135);
                    r14.v();
                } else {
                    z28 = z21;
                    r14.W(-1877396135);
                    r14.v();
                }
                r14.v();
                r14.u();
                r14.v();
                r14.v();
                r14.v();
            } else {
                r14.W(235391605);
                x.f fVarG5 = x.i.g(8);
                r14.W(1098475987);
                x.e0 e0VarC3 = x.c0.c(fVarG5, x.i.f35176c, r14);
                i17 = -1323940314;
                r14.W(-1323940314);
                iF = l0.p.F(r14);
                l0.e1 e1VarA10 = r14.A();
                s1.k.f31854y.getClass();
                iVarA = s1.j.a();
                t0.a aVarH10 = q1.v0.h(lVar2);
                r14.Z();
                if (r14.D()) {
                    r14.n(iVarA);
                } else {
                    r14.l0();
                }
                l0.p.V(e0VarC3, s1.j.c(), r14);
                l0.p.V(e1VarA10, s1.j.d(), r14);
                hVarB = s1.j.b();
                if (r14.D()) {
                    l.c.r(iF, r14, iF, hVarB);
                } else {
                    l.c.r(iF, r14, iF, hVarB);
                }
                num2 = r10;
                a4.a.v(r14, aVarH10, r14, num2, 2058660585);
                if (gVar4.g() != null) {
                    objC = t.f.c(-1878034766, i16, r14);
                    if (objC == obj6) {
                        objC = new z4(t0Var, r15);
                        r14.i0(objC);
                    }
                    r14.v();
                    of.f0.o((kg.a) objC, null, z28, null, null, null, null, q.T1, r14, 805306374, 506);
                    r14.v();
                } else {
                    r14.W(-1877782023);
                    r14.v();
                }
                if (gVar4.f35967o) {
                    z28 = z21;
                    r14.W(-1877396135);
                    r14.v();
                } else {
                    z28 = z21;
                    r14.W(-1877396135);
                    r14.v();
                }
                r14.v();
                r14.u();
                r14.v();
                r14.v();
                r14.v();
            }
            if (z14) {
                r14.W(-1291952534);
                ea.z.a(androidx.compose.foundation.layout.c.f(lVar2), null, t0.f.b(r14, -796178885, new kg.f() { // from class: lf.w4
                    @Override // kg.f
                    public final Object invoke(Object obj9, Object obj10, Object obj11) throws Throwable {
                        Object objI17;
                        Object objI18;
                        boolean z34 = z23;
                        kg.a aVar27 = aVar16;
                        boolean z35 = z28;
                        kg.a aVar28 = aVar17;
                        x.r BoxWithConstraints = (x.r) obj9;
                        l0.o oVar14 = (l0.o) obj10;
                        int iIntValue = ((Integer) obj11).intValue();
                        kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= oVar14.g(BoxWithConstraints) ? 4 : 2;
                        }
                        if ((iIntValue & 19) == 18 && oVar14.E()) {
                            oVar14.Q();
                        } else {
                            String str24 = "Files";
                            if (Float.compare(BoxWithConstraints.a(), 330) < 0) {
                                oVar14.W(2139283765);
                                x.d dVar2 = x.i.f35174a;
                                x.f fVarE = x8.b.e(8, oVar14, -483455358);
                                x0.l lVar5 = x0.l.f35300a;
                                q1.h0 h0VarA6 = x.s.a(fVarE, x0.b.H, oVar14);
                                oVar14.W(-1323940314);
                                int i21 = oVar14.P;
                                l0.e1 e1VarO = oVar14.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar7 = s1.j.f31843b;
                                t0.a aVarH11 = q1.v0.h(lVar5);
                                oVar14.Z();
                                if (oVar14.O) {
                                    oVar14.n(iVar7);
                                } else {
                                    oVar14.l0();
                                }
                                l0.p.V(h0VarA6, s1.j.f31847f, oVar14);
                                l0.p.V(e1VarO, s1.j.f31846e, oVar14);
                                s1.h hVar = s1.j.f31848g;
                                if (oVar14.O || !kotlin.jvm.internal.m.a(oVar14.M(), Integer.valueOf(i21))) {
                                    l.c.r(i21, oVar14, i21, hVar);
                                }
                                l.c.v(oVar14, aVarH11, oVar14, 0, 2058660585);
                                x.b0(z34, aVar27, androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 46), oVar14, 384);
                                h1.f fVarM = cf.j3.m();
                                Context context16 = qf.c.f30553c;
                                if (context16 != null) {
                                    try {
                                        objI18 = context16.getString(R.string.t_6ce6c512ea);
                                    } catch (Throwable th18) {
                                        objI18 = cf.n5.i(th18);
                                    }
                                    String str25 = (String) (objI18 instanceof vf.h ? null : objI18);
                                    if (str25 != null) {
                                        str24 = str25;
                                    }
                                }
                                x.v0(fVarM, str24, 0L, z35, aVar28, androidx.compose.foundation.layout.c.f1153a, oVar14, 196608, 4);
                                l.c.w(oVar14, false, true, false, false);
                                oVar14.s(false);
                            } else {
                                oVar14.W(2140136234);
                                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                                x.d dVar3 = x.i.f35174a;
                                x.f fVar2 = new x.f(8);
                                x0.f fVar3 = x0.b.F;
                                oVar14.W(693286680);
                                q1.h0 h0VarA7 = x.a1.a(fVar2, fVar3, oVar14);
                                oVar14.W(-1323940314);
                                int i22 = oVar14.P;
                                l0.e1 e1VarO2 = oVar14.o();
                                s1.k.f31854y.getClass();
                                s1.i iVar8 = s1.j.f31843b;
                                t0.a aVarH12 = q1.v0.h(fillElement);
                                oVar14.Z();
                                if (oVar14.O) {
                                    oVar14.n(iVar8);
                                } else {
                                    oVar14.l0();
                                }
                                l0.p.V(h0VarA7, s1.j.f31847f, oVar14);
                                l0.p.V(e1VarO2, s1.j.f31846e, oVar14);
                                s1.h hVar2 = s1.j.f31848g;
                                if (oVar14.O || !kotlin.jvm.internal.m.a(oVar14.M(), Integer.valueOf(i22))) {
                                    l.c.r(i22, oVar14, i22, hVar2);
                                }
                                l.c.v(oVar14, aVarH12, oVar14, 0, 2058660585);
                                if (1.0f <= 0.0d) {
                                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                }
                                x.b0(z34, aVar27, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), oVar14, 0);
                                h1.f fVarM2 = cf.j3.m();
                                Context context17 = qf.c.f30553c;
                                if (context17 != null) {
                                    try {
                                        objI17 = context17.getString(R.string.t_6ce6c512ea);
                                    } catch (Throwable th19) {
                                        objI17 = cf.n5.i(th19);
                                    }
                                    String str26 = (String) (objI17 instanceof vf.h ? null : objI17);
                                    if (str26 != null) {
                                        str24 = str26;
                                    }
                                }
                                x.v0(fVarM2, str24, 0L, z35, aVar28, null, oVar14, 0, 36);
                                l.c.w(oVar14, false, true, false, false);
                                oVar14.s(false);
                            }
                        }
                        return vf.r.f34459a;
                    }
                }), r14, 3078, 6);
                r14.v();
            } else if (iVar5 == xe.i.f35982c) {
                r14.W(-1290014259);
                if (z28) {
                    r17 = r15;
                } else {
                    r17 = r15;
                }
                s0(z8, z15, r17, aVar6, aVar10, r14, 0);
                r14.U(235490928, gVar4.c());
                if (jVar == null) {
                    jVar3 = new xe.j();
                } else {
                    jVar3 = jVar;
                }
                t0(jVar3, r14, r15);
                r14.s(r15);
                r14.v();
            } else {
                r14.W(-1289544175);
                if (z16) {
                    r16 = z27;
                } else {
                    r16 = z27;
                }
                String str24 = "Stop";
                if (z23) {
                    context7 = qf.c.f30553c;
                    if (context7 != null) {
                        objI9 = context7.getString(R.string.t_2cda36c95c);
                        if (objI9 instanceof vf.h) {
                            objI9 = k0Var2;
                        }
                        str9 = (String) objI9;
                        if (str9 == null) {
                            str9 = "Deleting";
                        }
                    } else {
                        str9 = "Deleting";
                    }
                } else if (z8) {
                    context6 = qf.c.f30553c;
                    if (context6 != null) {
                        objI7 = context6.getString(R.string.t_930576e83c);
                        if (objI7 instanceof vf.h) {
                            objI7 = k0Var2;
                        }
                        str9 = (String) objI7;
                        if (str9 == null) {
                            str9 = "Stopping";
                        }
                    } else {
                        str9 = "Stopping";
                    }
                } else if (r16 != 0) {
                    context5 = qf.c.f30553c;
                    if (context5 != null) {
                        objI6 = context5.getString(R.string.t_7725e05476);
                        if (objI6 instanceof vf.h) {
                            objI6 = k0Var2;
                        }
                        str9 = (String) objI6;
                        if (str9 == null) {
                            str9 = "Starting";
                        }
                    } else {
                        str9 = "Starting";
                    }
                } else if (z2) {
                    context4 = qf.c.f30553c;
                    if (context4 != null) {
                        objI5 = context4.getString(R.string.t_9e253470c8);
                        if (objI5 instanceof vf.h) {
                            objI5 = k0Var2;
                        }
                        str9 = (String) objI5;
                        if (str9 == null) {
                            str9 = "Stop";
                        }
                    } else {
                        str9 = "Stop";
                    }
                } else if (z22) {
                    context3 = qf.c.f30553c;
                    if (context3 != null) {
                        objI4 = context3.getString(R.string.t_1526a17ee7);
                        if (objI4 instanceof vf.h) {
                            objI4 = k0Var2;
                        }
                        str9 = (String) objI4;
                        if (str9 == null) {
                            str9 = "Unlock";
                        }
                    } else {
                        str9 = "Unlock";
                    }
                } else {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        objI3 = context2.getString(R.string.t_952f375412);
                        if (objI3 instanceof vf.h) {
                            objI3 = k0Var2;
                        }
                        str9 = (String) objI3;
                        if (str9 == null) {
                            str9 = "Start";
                        }
                    } else {
                        str9 = "Start";
                    }
                }
                r14.W(-1633490746);
                zG = r14.g(aVar11) | r14.g(aVar6);
                objM = r14.M();
                if (zG) {
                    objM = new b4(aVar11, aVar6, 2);
                    r14.i0(objM);
                } else {
                    objM = new b4(aVar11, aVar6, 2);
                    r14.i0(objM);
                }
                kg.a aVar27 = (kg.a) objM;
                r14.v();
                x0.o oVarF3 = androidx.compose.foundation.layout.c.f(lVar2);
                if (!z2) {
                    if (z22) {
                        aVar20 = of.a.Gold;
                    } else {
                        aVar20 = of.a.Grass;
                    }
                } else if (z22) {
                    aVar20 = of.a.Gold;
                } else {
                    aVar20 = of.a.Grass;
                }
                if (z2) {
                    fVarO = cf.n5.s();
                } else if (z22) {
                    fVarO = z7.e0.h();
                } else {
                    fVarO = jg.o();
                }
                if (z2) {
                    z29 = false;
                } else {
                    z29 = false;
                }
                if (r16 == 0) {
                    z27 = false;
                }
                of.l.b(str9, aVar27, oVarF3, aVar20, fVarO, z15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z29, z27, r14, 384, 64);
                if (r16 != 0) {
                    r14.W(-1287833099);
                    r14.v();
                } else {
                    r14.W(-1287833099);
                    r14.v();
                }
                if (z2) {
                    r14.W(-1286971051);
                    r14.v();
                } else {
                    r14.W(-1286971051);
                    r14.v();
                }
                if (z2) {
                    r14.W(-1349410507);
                    r14.U(235581360, gVar4.c());
                    if (jVar == null) {
                        jVar2 = new xe.j();
                    } else {
                        jVar2 = jVar;
                    }
                    t0(jVar2, r14, 0);
                    r14.s(false);
                } else {
                    r14.W(-1286848043);
                }
                r14.v();
                r14.v();
            }
            r14.v();
            r14.u();
            r14.v();
            r14.v();
        }
        iVar3 = iVar6;
        if (iVar2 == xe.i.f35981b || z26 || z10) {
            r20.W(235140921);
            jf.a.b(null, null, r20, 0, 3);
            r20.v();
        } else {
            r20.W(-1300554507);
            r20.v();
        }
        if (iVar2 == xe.i.f35981b) {
            k0Var2 = null;
            r20.W(-1300299563);
            r20.v();
        } else {
            k0Var2 = null;
            r20.W(-1300299563);
            r20.v();
        }
        if (gVar.j() != null) {
            r20.W(-1299953355);
            r20.v();
        } else {
            r20.W(-1299953355);
            r20.v();
        }
        if (z11) {
            r20.W(-1299915256);
            if (str == null) {
                str15 = "";
            } else {
                str15 = str;
            }
            o(f10, str15, r20, 0);
            r20.v();
        } else {
            r20.W(-1299749003);
            r20.v();
        }
        if (z12) {
            r20.W(-1299707184);
            i11 = 6;
            J0(str2, r20, 6);
            r20.v();
        } else {
            i11 = 6;
            r20.W(-1299640875);
            r20.v();
        }
        if (z13) {
            r20.W(-1299602900);
            J0(cf.t.b(cf.g.UNKNOWN), r20, 0);
            r20.v();
        } else {
            r20.W(-1299501995);
            r20.v();
        }
        if (z14) {
            r20.W(-1299458471);
            context10 = qf.c.f30553c;
            if (context10 != null) {
                objI13 = context10.getString(R.string.t_efe822fb79);
                if (objI13 instanceof vf.h) {
                    objI13 = k0Var2;
                }
                str14 = (String) objI13;
                if (str14 == null) {
                    str14 = "This legacy server has no valid server JAR. Create a new server with a valid JAR, then delete this entry.";
                }
            } else {
                str14 = "This legacy server has no valid server JAR. Create a new server with a valid JAR, then delete this entry.";
            }
            J0(str14, r20, 0);
            r20.v();
        } else {
            r20.W(-1299247051);
            r20.v();
        }
        if (k0Var == null) {
            k0Var3 = k0Var2;
        } else {
            k0Var3 = k0Var2;
        }
        if (k0Var3 != null) {
            r20.W(235204835);
            if (z15) {
                z32 = false;
            } else {
                z32 = false;
            }
            iVar4 = iVar2;
            i12 = i11;
            x6.q(k0Var3, iVar4, aVar, aVar2, null, z32, z17, false, r20, 0);
            r20.v();
        } else {
            i12 = i11;
            iVar4 = iVar2;
            if (iVar4 == iVar3) {
                r20.W(235212154);
                a(0, r20);
            } else {
                r20.W(-1298345323);
            }
            r20.v();
        }
        if (z18) {
            r20.W(-1298191440);
            r20.v();
            r7 = k0Var2;
        } else {
            r20.W(-1298191440);
            r20.v();
            r7 = k0Var2;
        }
        if (z18) {
            i13 = 5004770;
            if (str3 != null) {
            }
            iVar4 = iVar4;
            i13 = 5004770;
            if (z2) {
                str6 = str4;
                if (kotlin.jvm.internal.m.a(str6, "Time Expired")) {
                    r20.W(-1296561707);
                    J0(androidx.room.p0.p(R.string.win_time_required, r20), r20, 0);
                    str7 = "toLowerCase(...)";
                    of.f0.o(aVar2, null, false, null, null, null, null, q.P1, oVar, 805306368, 510);
                    l0.o oVar14 = oVar;
                    oVar14.v();
                    r18 = oVar14;
                    i14 = 0;
                    r12 = r18;
                }
            } else {
                str6 = str4;
            }
            str7 = r2;
            if (z2) {
                r20.W(-1296153096);
                strG = qf.c.g(aVar4);
                if (aVar4 == qf.a.f30491c) {
                    r20.W(235299287);
                    if (strG == null) {
                        strG = O0(str6);
                    }
                    i14 = 0;
                    a0(strG, r20, 0);
                    r20.v();
                    r10 = r20;
                } else {
                    r20.W(235299287);
                    if (strG == null) {
                        strG = O0(str6);
                    }
                    i14 = 0;
                    a0(strG, r20, 0);
                    r20.v();
                    r10 = r20;
                }
                r10.v();
                r12 = r10;
            } else {
                i14 = 0;
                r20.W(-1295571691);
                r20.v();
                r12 = r20;
            }
        } else {
            i13 = 5004770;
            if (str3 != null) {
            }
            iVar4 = iVar4;
            i13 = 5004770;
            if (z2) {
                str6 = str4;
                if (kotlin.jvm.internal.m.a(str6, "Time Expired")) {
                    r20.W(-1296561707);
                    J0(androidx.room.p0.p(R.string.win_time_required, r20), r20, 0);
                    str7 = "toLowerCase(...)";
                    of.f0.o(aVar2, null, false, null, null, null, null, q.P1, oVar, 805306368, 510);
                    l0.o oVar15 = oVar;
                    oVar15.v();
                    r18 = oVar15;
                    i14 = 0;
                    r12 = r18;
                }
            } else {
                str6 = str4;
            }
            str7 = r2;
            if (z2) {
                r20.W(-1296153096);
                strG = qf.c.g(aVar4);
                if (aVar4 == qf.a.f30491c) {
                    r20.W(235299287);
                    if (strG == null) {
                        strG = O0(str6);
                    }
                    i14 = 0;
                    a0(strG, r20, 0);
                    r20.v();
                    r10 = r20;
                } else {
                    r20.W(235299287);
                    if (strG == null) {
                        strG = O0(str6);
                    }
                    i14 = 0;
                    a0(strG, r20, 0);
                    r20.v();
                    r10 = r20;
                }
                r10.v();
                r12 = r10;
            } else {
                i14 = 0;
                r20.W(-1295571691);
                r20.v();
                r12 = r20;
            }
        }
        if (z20) {
            gVar2 = gVar;
            r12.W(-1295306827);
        } else {
            gVar2 = gVar;
            r12.W(-1295306827);
        }
        r12.v();
        if (z20) {
            r12.W(-1295230381);
            if (ucVar != null) {
            }
            zContains = wf.d0.J("FAILED", "CANCELLED", "INTERRUPTED", "UNSUPPORTED").contains(str18);
            if (zContains) {
                context9 = qf.c.f30553c;
                if (context9 != null) {
                    objI12 = context9.getString(R.string.t_237a0bf1f8);
                    obj5 = objI12;
                    if (obj5 instanceof vf.h) {
                        obj5 = k0Var2;
                    }
                    str11 = (String) obj5;
                    if (str11 == null) {
                        str11 = "Modpack installation needs attention";
                    }
                } else {
                    str11 = "Modpack installation needs attention";
                }
            } else {
                context8 = qf.c.f30553c;
                if (context8 != null) {
                    objI11 = context8.getString(R.string.t_3b6a412fbf);
                    obj4 = objI11;
                    if (obj4 instanceof vf.h) {
                        obj4 = k0Var2;
                    }
                    str11 = (String) obj4;
                    if (str11 == null) {
                        str11 = "Downloading modpack files…";
                    }
                } else {
                    str11 = "Downloading modpack files…";
                }
            }
            String str111 = str11;
            if (zContains) {
                jA = of.k.d();
            } else {
                jA = of.k.a();
            }
            str12 = str18;
            lVar2 = lVar4;
            j0.a7.b(str111, null, jA, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131066);
            if (ucVar != null) {
                String lowerCase5 = str12.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase5, str7);
                strU = sg.r.U(lowerCase5, '_', ' ');
            } else {
                String lowerCase6 = str12.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase6, str7);
                strU = sg.r.U(lowerCase6, '_', ' ');
            }
            j0.a7.b(strU, null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
            oVar4 = oVar;
            if (zContains) {
                gVar3 = gVar;
                ucVar2 = ucVar;
                i15 = 0;
                oVar4.W(-1294523147);
            } else {
                gVar3 = gVar;
                ucVar2 = ucVar;
                i15 = 0;
                oVar4.W(-1294523147);
            }
            oVar4.v();
            if (zContains) {
                oVar4.W(-1294478073);
                if (ucVar2 != null) {
                    obj6 = obj6;
                    z31 = true;
                    i16 = 5004770;
                    oVar4.W(235345704);
                    of.f0.h(androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 6, 14);
                    oVar.v();
                } else {
                    obj6 = obj6;
                    z31 = true;
                    i16 = 5004770;
                    oVar4.W(235345704);
                    of.f0.h(androidx.compose.foundation.layout.c.f(lVar2), 0L, 0L, 0, oVar4, 6, 14);
                    oVar.v();
                }
                z27 = z31;
                of.f0.o(aVar7, null, false, null, null, null, null, q.R1, oVar, 805306368, 510);
                l0.o oVar16 = oVar;
                oVar16.v();
                oVar5 = oVar16;
            } else {
                obj6 = obj6;
                i16 = 5004770;
                z27 = true;
                if (aVar8 != null) {
                    oVar4.W(-1293967100);
                    of.f0.o(aVar8, null, false, null, null, null, null, q.S1, oVar, 805306368, 510);
                    l0.o oVar17 = oVar;
                    oVar17.v();
                    oVar5 = oVar17;
                } else {
                    oVar4.W(-1293797003);
                    oVar4.v();
                    oVar5 = oVar4;
                }
            }
            oVar5.v();
            r13 = oVar5;
        } else {
            gVar3 = gVar2;
            i15 = i14;
            i16 = i13;
            lVar2 = lVar4;
            z27 = true;
            r12.W(-1293783115);
            r12.v();
            r13 = r12;
        }
        if (gVar3.g() != null) {
            r13.W(-1293718883);
            String str25 = gVar3.H;
            r13.W(i16);
            zG2 = r13.g(str25);
            objM2 = r13.M();
            if (zG2) {
                str10 = gVar3.H;
                if (str10 == null) {
                    str10 = "{}";
                }
                objI10 = new JSONObject(str10);
                obj = objI10;
                if (vf.i.c(obj)) {
                    obj = k0Var2;
                }
                objM2 = (JSONObject) obj;
                r13.i0(objM2);
            } else {
                str10 = gVar3.H;
                if (str10 == null) {
                    str10 = "{}";
                }
                objI10 = new JSONObject(str10);
                obj = objI10;
                if (vf.i.c(obj)) {
                    obj = k0Var2;
                }
                objM2 = (JSONObject) obj;
                r13.i0(objM2);
            }
            jSONObject = (JSONObject) objM2;
            r13.v();
            if (jSONObject != null) {
                OptString = jSONObject.optString("displayName");
            } else {
                OptString = k0Var2;
            }
            if (jSONObject != null) {
                OptString2 = jSONObject.optString("releaseName");
            } else {
                OptString2 = k0Var2;
            }
            arrayListH = wf.l.H(new String[]{OptString, OptString2});
            arrayList = new ArrayList();
            size = arrayListH.size();
            i18 = i15;
            while (i18 < size) {
                obj3 = arrayListH.get(i18);
                i18++;
                if (!sg.k.s0((String) obj3)) {
                    arrayList.add(obj3);
                }
            }
            obj2 = obj6;
            j0.a7.b(wf.m.s0(arrayList, " · ", null, null, null, 62), null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) r13.l(j0.d7.f24060a)).a(), oVar, 384, 0, 65530);
            oVar3 = oVar;
            if (z20) {
                oVar3.W(-1293333956);
                String strC4 = gVar.c();
                i16 = 5004770;
                oVar3.W(5004770);
                zG3 = oVar3.g(strC4);
                Object objM16 = oVar3.M();
                obj6 = obj2;
                if (zG3) {
                    new cf.p4();
                    gVar4 = gVar;
                    objW = cf.p4.w(context, gVar4);
                    oVar3.i0(objW);
                } else {
                    new cf.p4();
                    gVar4 = gVar;
                    objW = cf.p4.w(context, gVar4);
                    oVar3.i0(objW);
                }
                File file5 = (File) objW;
                oVar3.v();
                z28 = z21;
                if (z28) {
                    z30 = false;
                } else {
                    z30 = false;
                }
                Y(file5, iVar, z30, aVar6, oVar3, 0);
                iVar5 = iVar;
                oVar3.v();
            } else {
                iVar5 = iVar;
                gVar4 = gVar;
                z28 = z21;
                obj6 = obj2;
                i16 = 5004770;
                oVar3.W(-1293094667);
                oVar3.v();
            }
            oVar3.v();
            r14 = oVar3;
        } else {
            iVar5 = iVar;
            z28 = z21;
            gVar4 = gVar3;
            r13.W(-1293080779);
            r13.v();
            r14 = r13;
        }
        if (z2) {
            r15 = 0;
            r14.W(-1292923051);
            r14.v();
        } else {
            r15 = 0;
            r14.W(-1292923051);
            r14.v();
        }
        if (gVar4.g() == null) {
            r14.W(235391605);
            x.f fVarG6 = x.i.g(8);
            r14.W(1098475987);
            x.e0 e0VarC4 = x.c0.c(fVarG6, x.i.f35176c, r14);
            i17 = -1323940314;
            r14.W(-1323940314);
            iF = l0.p.F(r14);
            l0.e1 e1VarA11 = r14.A();
            s1.k.f31854y.getClass();
            iVarA = s1.j.a();
            t0.a aVarH11 = q1.v0.h(lVar2);
            r14.Z();
            if (r14.D()) {
                r14.n(iVarA);
            } else {
                r14.l0();
            }
            l0.p.V(e0VarC4, s1.j.c(), r14);
            l0.p.V(e1VarA11, s1.j.d(), r14);
            hVarB = s1.j.b();
            if (r14.D()) {
                l.c.r(iF, r14, iF, hVarB);
            } else {
                l.c.r(iF, r14, iF, hVarB);
            }
            num2 = r10;
            a4.a.v(r14, aVarH11, r14, num2, 2058660585);
            if (gVar4.g() != null) {
                objC = t.f.c(-1878034766, i16, r14);
                if (objC == obj6) {
                    objC = new z4(t0Var, r15);
                    r14.i0(objC);
                }
                r14.v();
                of.f0.o((kg.a) objC, null, z28, null, null, null, null, q.T1, r14, 805306374, 506);
                r14.v();
            } else {
                r14.W(-1877782023);
                r14.v();
            }
            if (gVar4.f35967o) {
                z28 = z21;
                r14.W(-1877396135);
                r14.v();
            } else {
                z28 = z21;
                r14.W(-1877396135);
                r14.v();
            }
            r14.v();
            r14.u();
            r14.v();
            r14.v();
            r14.v();
        } else {
            r14.W(235391605);
            x.f fVarG7 = x.i.g(8);
            r14.W(1098475987);
            x.e0 e0VarC5 = x.c0.c(fVarG7, x.i.f35176c, r14);
            i17 = -1323940314;
            r14.W(-1323940314);
            iF = l0.p.F(r14);
            l0.e1 e1VarA12 = r14.A();
            s1.k.f31854y.getClass();
            iVarA = s1.j.a();
            t0.a aVarH12 = q1.v0.h(lVar2);
            r14.Z();
            if (r14.D()) {
                r14.n(iVarA);
            } else {
                r14.l0();
            }
            l0.p.V(e0VarC5, s1.j.c(), r14);
            l0.p.V(e1VarA12, s1.j.d(), r14);
            hVarB = s1.j.b();
            if (r14.D()) {
                l.c.r(iF, r14, iF, hVarB);
            } else {
                l.c.r(iF, r14, iF, hVarB);
            }
            num2 = r10;
            a4.a.v(r14, aVarH12, r14, num2, 2058660585);
            if (gVar4.g() != null) {
                objC = t.f.c(-1878034766, i16, r14);
                if (objC == obj6) {
                    objC = new z4(t0Var, r15);
                    r14.i0(objC);
                }
                r14.v();
                of.f0.o((kg.a) objC, null, z28, null, null, null, null, q.T1, r14, 805306374, 506);
                r14.v();
            } else {
                r14.W(-1877782023);
                r14.v();
            }
            if (gVar4.f35967o) {
                z28 = z21;
                r14.W(-1877396135);
                r14.v();
            } else {
                z28 = z21;
                r14.W(-1877396135);
                r14.v();
            }
            r14.v();
            r14.u();
            r14.v();
            r14.v();
            r14.v();
        }
        if (z14) {
            r14.W(-1291952534);
            ea.z.a(androidx.compose.foundation.layout.c.f(lVar2), null, t0.f.b(r14, -796178885, new kg.f() { // from class: lf.w4
                @Override // kg.f
                public final Object invoke(Object obj9, Object obj10, Object obj11) throws Throwable {
                    Object objI17;
                    Object objI18;
                    boolean z34 = z23;
                    kg.a aVar28 = aVar16;
                    boolean z35 = z28;
                    kg.a aVar29 = aVar17;
                    x.r BoxWithConstraints = (x.r) obj9;
                    l0.o oVar18 = (l0.o) obj10;
                    int iIntValue = ((Integer) obj11).intValue();
                    kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= oVar18.g(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && oVar18.E()) {
                        oVar18.Q();
                    } else {
                        String str26 = "Files";
                        if (Float.compare(BoxWithConstraints.a(), 330) < 0) {
                            oVar18.W(2139283765);
                            x.d dVar2 = x.i.f35174a;
                            x.f fVarE = x8.b.e(8, oVar18, -483455358);
                            x0.l lVar5 = x0.l.f35300a;
                            q1.h0 h0VarA6 = x.s.a(fVarE, x0.b.H, oVar18);
                            oVar18.W(-1323940314);
                            int i21 = oVar18.P;
                            l0.e1 e1VarO = oVar18.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar7 = s1.j.f31843b;
                            t0.a aVarH13 = q1.v0.h(lVar5);
                            oVar18.Z();
                            if (oVar18.O) {
                                oVar18.n(iVar7);
                            } else {
                                oVar18.l0();
                            }
                            l0.p.V(h0VarA6, s1.j.f31847f, oVar18);
                            l0.p.V(e1VarO, s1.j.f31846e, oVar18);
                            s1.h hVar = s1.j.f31848g;
                            if (oVar18.O || !kotlin.jvm.internal.m.a(oVar18.M(), Integer.valueOf(i21))) {
                                l.c.r(i21, oVar18, i21, hVar);
                            }
                            l.c.v(oVar18, aVarH13, oVar18, 0, 2058660585);
                            x.b0(z34, aVar28, androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 46), oVar18, 384);
                            h1.f fVarM = cf.j3.m();
                            Context context16 = qf.c.f30553c;
                            if (context16 != null) {
                                try {
                                    objI18 = context16.getString(R.string.t_6ce6c512ea);
                                } catch (Throwable th18) {
                                    objI18 = cf.n5.i(th18);
                                }
                                String str27 = (String) (objI18 instanceof vf.h ? null : objI18);
                                if (str27 != null) {
                                    str26 = str27;
                                }
                            }
                            x.v0(fVarM, str26, 0L, z35, aVar29, androidx.compose.foundation.layout.c.f1153a, oVar18, 196608, 4);
                            l.c.w(oVar18, false, true, false, false);
                            oVar18.s(false);
                        } else {
                            oVar18.W(2140136234);
                            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                            x.d dVar3 = x.i.f35174a;
                            x.f fVar2 = new x.f(8);
                            x0.f fVar3 = x0.b.F;
                            oVar18.W(693286680);
                            q1.h0 h0VarA7 = x.a1.a(fVar2, fVar3, oVar18);
                            oVar18.W(-1323940314);
                            int i22 = oVar18.P;
                            l0.e1 e1VarO2 = oVar18.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar8 = s1.j.f31843b;
                            t0.a aVarH14 = q1.v0.h(fillElement);
                            oVar18.Z();
                            if (oVar18.O) {
                                oVar18.n(iVar8);
                            } else {
                                oVar18.l0();
                            }
                            l0.p.V(h0VarA7, s1.j.f31847f, oVar18);
                            l0.p.V(e1VarO2, s1.j.f31846e, oVar18);
                            s1.h hVar2 = s1.j.f31848g;
                            if (oVar18.O || !kotlin.jvm.internal.m.a(oVar18.M(), Integer.valueOf(i22))) {
                                l.c.r(i22, oVar18, i22, hVar2);
                            }
                            l.c.v(oVar18, aVarH14, oVar18, 0, 2058660585);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            x.b0(z34, aVar28, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), oVar18, 0);
                            h1.f fVarM2 = cf.j3.m();
                            Context context17 = qf.c.f30553c;
                            if (context17 != null) {
                                try {
                                    objI17 = context17.getString(R.string.t_6ce6c512ea);
                                } catch (Throwable th19) {
                                    objI17 = cf.n5.i(th19);
                                }
                                String str28 = (String) (objI17 instanceof vf.h ? null : objI17);
                                if (str28 != null) {
                                    str26 = str28;
                                }
                            }
                            x.v0(fVarM2, str26, 0L, z35, aVar29, null, oVar18, 0, 36);
                            l.c.w(oVar18, false, true, false, false);
                            oVar18.s(false);
                        }
                    }
                    return vf.r.f34459a;
                }
            }), r14, 3078, 6);
            r14.v();
        } else if (iVar5 == xe.i.f35982c) {
            r14.W(-1290014259);
            if (z28) {
                r17 = r15;
            } else {
                r17 = r15;
            }
            s0(z8, z15, r17, aVar6, aVar10, r14, 0);
            r14.U(235490928, gVar4.c());
            if (jVar == null) {
                jVar3 = new xe.j();
            } else {
                jVar3 = jVar;
            }
            t0(jVar3, r14, r15);
            r14.s(r15);
            r14.v();
        } else {
            r14.W(-1289544175);
            if (z16) {
                r16 = z27;
            } else {
                r16 = z27;
            }
            String str26 = "Stop";
            if (z23) {
                context7 = qf.c.f30553c;
                if (context7 != null) {
                    objI9 = context7.getString(R.string.t_2cda36c95c);
                    if (objI9 instanceof vf.h) {
                        objI9 = k0Var2;
                    }
                    str9 = (String) objI9;
                    if (str9 == null) {
                        str9 = "Deleting";
                    }
                } else {
                    str9 = "Deleting";
                }
            } else if (z8) {
                context6 = qf.c.f30553c;
                if (context6 != null) {
                    objI7 = context6.getString(R.string.t_930576e83c);
                    if (objI7 instanceof vf.h) {
                        objI7 = k0Var2;
                    }
                    str9 = (String) objI7;
                    if (str9 == null) {
                        str9 = "Stopping";
                    }
                } else {
                    str9 = "Stopping";
                }
            } else if (r16 != 0) {
                context5 = qf.c.f30553c;
                if (context5 != null) {
                    objI6 = context5.getString(R.string.t_7725e05476);
                    if (objI6 instanceof vf.h) {
                        objI6 = k0Var2;
                    }
                    str9 = (String) objI6;
                    if (str9 == null) {
                        str9 = "Starting";
                    }
                } else {
                    str9 = "Starting";
                }
            } else if (z2) {
                context4 = qf.c.f30553c;
                if (context4 != null) {
                    objI5 = context4.getString(R.string.t_9e253470c8);
                    if (objI5 instanceof vf.h) {
                        objI5 = k0Var2;
                    }
                    str9 = (String) objI5;
                    if (str9 == null) {
                        str9 = "Stop";
                    }
                } else {
                    str9 = "Stop";
                }
            } else if (z22) {
                context3 = qf.c.f30553c;
                if (context3 != null) {
                    objI4 = context3.getString(R.string.t_1526a17ee7);
                    if (objI4 instanceof vf.h) {
                        objI4 = k0Var2;
                    }
                    str9 = (String) objI4;
                    if (str9 == null) {
                        str9 = "Unlock";
                    }
                } else {
                    str9 = "Unlock";
                }
            } else {
                context2 = qf.c.f30553c;
                if (context2 != null) {
                    objI3 = context2.getString(R.string.t_952f375412);
                    if (objI3 instanceof vf.h) {
                        objI3 = k0Var2;
                    }
                    str9 = (String) objI3;
                    if (str9 == null) {
                        str9 = "Start";
                    }
                } else {
                    str9 = "Start";
                }
            }
            r14.W(-1633490746);
            zG = r14.g(aVar11) | r14.g(aVar6);
            objM = r14.M();
            if (zG) {
                objM = new b4(aVar11, aVar6, 2);
                r14.i0(objM);
            } else {
                objM = new b4(aVar11, aVar6, 2);
                r14.i0(objM);
            }
            kg.a aVar28 = (kg.a) objM;
            r14.v();
            x0.o oVarF4 = androidx.compose.foundation.layout.c.f(lVar2);
            if (!z2) {
                if (z22) {
                    aVar20 = of.a.Gold;
                } else {
                    aVar20 = of.a.Grass;
                }
            } else if (z22) {
                aVar20 = of.a.Gold;
            } else {
                aVar20 = of.a.Grass;
            }
            if (z2) {
                fVarO = cf.n5.s();
            } else if (z22) {
                fVarO = z7.e0.h();
            } else {
                fVarO = jg.o();
            }
            if (z2) {
                z29 = false;
            } else {
                z29 = false;
            }
            if (r16 == 0) {
                z27 = false;
            }
            of.l.b(str9, aVar28, oVarF4, aVar20, fVarO, z15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z29, z27, r14, 384, 64);
            if (r16 != 0) {
                r14.W(-1287833099);
                r14.v();
            } else {
                r14.W(-1287833099);
                r14.v();
            }
            if (z2) {
                r14.W(-1286971051);
                r14.v();
            } else {
                r14.W(-1286971051);
                r14.v();
            }
            if (z2) {
                r14.W(-1349410507);
                r14.U(235581360, gVar4.c());
                if (jVar == null) {
                    jVar2 = new xe.j();
                } else {
                    jVar2 = jVar;
                }
                t0(jVar2, r14, 0);
                r14.s(false);
            } else {
                r14.W(-1286848043);
            }
            r14.v();
            r14.v();
        }
        r14.v();
        r14.u();
        r14.v();
        r14.v();
    }

    public static String L0() {
        Object objI;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.bed109_consoles);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Xbox, PlayStation and Switch cannot add their own servers. They need an extra workaround that McHost does not provide.";
    }

    public static final boolean M(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final String M0(long j10) {
        long j11 = j10 / ((long) 60000);
        long j12 = 60;
        long j13 = j11 / j12;
        if (j13 < 48) {
            return j13 > 0 ? qf.c.b(new Object[]{Long.valueOf(j13), Long.valueOf(j11 % j12)}, R.string.t_e8c54e68ab, "%1$s h %2$s min") : qf.c.b(new Object[]{Long.valueOf(j11)}, R.string.card_minutes, "%1$d min");
        }
        long j14 = 24;
        return qf.c.b(new Object[]{P0(j13 / j14), Long.valueOf(j13 % j14)}, R.string.sst_days_hours, "%1$s d %2$s h");
    }

    public static final void N(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String N0(String value) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        Object objI9;
        kotlin.jvm.internal.m.f(value, "value");
        switch (value) {
            case "Normal":
                Context context = qf.c.f30553c;
                if (context == null) {
                    return "Normal";
                }
                try {
                    objI = context.getString(R.string.t_45e118d056);
                    break;
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                String str = (String) (objI instanceof vf.h ? null : objI);
                return str == null ? "Normal" : str;
            case "Survival":
                Context context2 = qf.c.f30553c;
                if (context2 == null) {
                    return "Survival";
                }
                try {
                    objI2 = context2.getString(R.string.t_fe88ea8d5f);
                    break;
                } catch (Throwable th3) {
                    objI2 = cf.n5.i(th3);
                }
                String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                return str2 == null ? "Survival" : str2;
            case "Easy":
                Context context3 = qf.c.f30553c;
                if (context3 == null) {
                    return "Easy";
                }
                try {
                    objI3 = context3.getString(R.string.t_00f03137e1);
                    break;
                } catch (Throwable th4) {
                    objI3 = cf.n5.i(th4);
                }
                String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                return str3 == null ? "Easy" : str3;
            case "Flat":
                Context context4 = qf.c.f30553c;
                if (context4 == null) {
                    return "Flat";
                }
                try {
                    objI4 = context4.getString(R.string.t_79c9e13ab7);
                    break;
                } catch (Throwable th5) {
                    objI4 = cf.n5.i(th5);
                }
                String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                return str4 == null ? "Flat" : str4;
            case "Hard":
                Context context5 = qf.c.f30553c;
                if (context5 == null) {
                    return "Hard";
                }
                try {
                    objI5 = context5.getString(R.string.t_20a89915f1);
                    break;
                } catch (Throwable th6) {
                    objI5 = cf.n5.i(th6);
                }
                String str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                return str5 == null ? "Hard" : str5;
            case "Peaceful":
                Context context6 = qf.c.f30553c;
                if (context6 == null) {
                    return "Peaceful";
                }
                try {
                    objI6 = context6.getString(R.string.t_049d15a482);
                    break;
                } catch (Throwable th7) {
                    objI6 = cf.n5.i(th7);
                }
                String str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                return str6 == null ? "Peaceful" : str6;
            case "Spectator":
                Context context7 = qf.c.f30553c;
                if (context7 == null) {
                    return "Spectator";
                }
                try {
                    objI7 = context7.getString(R.string.t_4e920fa897);
                    break;
                } catch (Throwable th8) {
                    objI7 = cf.n5.i(th8);
                }
                String str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                return str7 == null ? "Spectator" : str7;
            case "Adventure":
                Context context8 = qf.c.f30553c;
                if (context8 == null) {
                    return "Adventure";
                }
                try {
                    objI8 = context8.getString(R.string.t_db56e2e1db);
                    break;
                } catch (Throwable th9) {
                    objI8 = cf.n5.i(th9);
                }
                String str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                return str8 == null ? "Adventure" : str8;
            case "Creative":
                Context context9 = qf.c.f30553c;
                if (context9 == null) {
                    return "Creative";
                }
                try {
                    objI9 = context9.getString(R.string.t_20ccbc66c1);
                    break;
                } catch (Throwable th10) {
                    objI9 = cf.n5.i(th10);
                }
                String str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                return str9 == null ? "Creative" : str9;
            default:
                if (value.equals("Normal")) {
                    Context context10 = qf.c.f30553c;
                    if (context10 == null) {
                        return "Normal";
                    }
                    try {
                        objI = context10.getString(R.string.t_45e118d056);
                        break;
                    } catch (Throwable th11) {
                        objI = cf.n5.i(th11);
                    }
                    String str10 = (String) (objI instanceof vf.h ? null : objI);
                    return str10 == null ? "Normal" : str10;
                }
                return value;
        }
    }

    public static final boolean O(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x011b, code lost:
    
        if (r5.equals("") == false) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x011f, code lost:
    
        r5 = qf.c.f30553c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0121, code lost:
    
        if (r5 == null) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0123, code lost:
    
        r5 = r5.getString(com.fatfrog.mchost.R.string.t_95faa93f6b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0128, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0129, code lost:
    
        r5 = cf.n5.i(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:?, code lost:
    
        return "Preparing network address...";
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00c6, code lost:
    
        if (r5.equals("Offline") == false) goto L233;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String O0(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x.O0(java.lang.String):java.lang.String");
    }

    public static final String P(l0.t0 t0Var) {
        return (String) t0Var.getValue();
    }

    public static final String P0(long j10) {
        String str = NumberFormat.getIntegerInstance(Locale.getDefault()).format(j10);
        kotlin.jvm.internal.m.e(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x04d1  */
    public static final void Q(String str, l0.o oVar, int i4) throws Throwable {
        List list;
        boolean z2;
        List list2;
        l0.x0 x0Var;
        String str2;
        boolean z8;
        Object objI;
        l0.o0 o0Var;
        boolean z10;
        l0.o oVar2 = oVar;
        l0.o0 o0Var2 = l0.k.f26310a;
        oVar2.X(782742699);
        int i10 = (oVar2.g(str) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            if (objM == o0Var2) {
                sg.i iVar = cf.f2.f3650a;
                kotlin.jvm.internal.m.f(context, "context");
                objM = new File(context.getFilesDir(), "cf-manual");
                oVar2.i0(objM);
            }
            File dir = (File) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var2) {
                objH = l0.p.K(0);
                oVar2.i0(objH);
            }
            l0.x0 x0Var2 = (l0.x0) objH;
            oVar2.s(false);
            int iH = x0Var2.h();
            oVar2.W(-1633490746);
            boolean zE = ((i10 & 14) == 4) | oVar2.e(iH);
            Object objM2 = oVar2.M();
            if (zE || objM2 == o0Var2) {
                sg.i iVar2 = cf.f2.f3650a;
                kotlin.jvm.internal.m.f(dir, "dir");
                objM2 = (str == null || sg.k.s0(str)) ? wf.t.f35060a : cf.f2.e(cf.f2.c(dir, str));
                oVar2.i0(objM2);
            }
            List list3 = (List) objM2;
            oVar2.s(false);
            int i11 = 17;
            if (list3.isEmpty()) {
                l0.i1 i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new af.g0(str, i4, i11);
                    return;
                }
                return;
            }
            int iH2 = x0Var2.h();
            oVar2.W(-1633490746);
            boolean zE2 = oVar2.e(iH2) | oVar2.g(list3);
            Object objM3 = oVar2.M();
            if (zE2 || objM3 == o0Var2) {
                sg.i iVar3 = cf.f2.f3650a;
                kotlin.jvm.internal.m.f(dir, "dir");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list3) {
                    cf.e2 e2Var = (cf.e2) obj;
                    sg.i iVar4 = cf.f2.f3650a;
                    List list4 = list3;
                    if (cf.f2.b(dir, e2Var.f3562a, e2Var.f3565d) == null) {
                        arrayList.add(obj);
                    }
                    list3 = list4;
                }
                list = list3;
                ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    arrayList2.add(((cf.e2) obj2).f3562a);
                }
                objM3 = wf.m.S0(arrayList2);
                oVar2.i0(objM3);
            } else {
                list = list3;
            }
            Set set = (Set) objM3;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var2) {
                objH2 = l0.p.K(0);
                oVar2.i0(objH2);
            }
            l0.x0 x0Var3 = (l0.x0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH3 == o0Var2) {
                objH3 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar2.i0(objH3);
            }
            l0.t0 t0Var = (l0.t0) objH3;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            Object objM4 = oVar2.M();
            if (objM4 == o0Var2) {
                objM4 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar = ((l0.w) objM4).f26446a;
            oVar2.s(false);
            c0 c0Var = c0.f26755b;
            oVar2.W(-1224400529);
            List list5 = list;
            boolean zI = oVar2.i(dVar) | oVar2.i(context) | oVar2.i(dir) | oVar2.i(list5);
            Object objM5 = oVar2.M();
            if (zI || objM5 == o0Var2) {
                z2 = true;
                objM5 = new af.v0(dVar, t0Var, context, dir, list5, x0Var3, x0Var2);
                list2 = list5;
                x0Var = x0Var3;
                oVar2.i0(objM5);
            } else {
                x0Var = x0Var3;
                list2 = list5;
                z2 = true;
            }
            oVar2.s(false);
            e.h hVarH = cf.l3.H(c0Var, (kg.c) objM5, oVar2, 0);
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "manual_mods");
            x.d dVar2 = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(4, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar5 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar5);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            String strB = qf.c.b(new Object[]{Integer.valueOf(list2.size())}, R.string.mm_title, "Mods to download by hand: %1$d");
            long j10 = of.k.A;
            l0.i2 i2Var = j0.d7.f24060a;
            Context context2 = context;
            Integer num = 0;
            l0.o0 o0Var3 = o0Var2;
            Set set2 = set;
            j0.a7.b(strB, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24015i, oVar, 384, 0, 65530);
            j0.a7.b(qf.c.f(R.string.mm_why, "Their authors allow downloads only on the CurseForge website. Download each file there, then add it here. McHost checks that it is the right file."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
            oVar2 = oVar;
            oVar2.W(1780568792);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                cf.e2 e2Var2 = (cf.e2) it.next();
                boolean zContains = set2.contains(e2Var2.f3562a);
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                x0.f fVar = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar2);
                oVar2.W(-1323940314);
                int i14 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar6 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(fillElement);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar6);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar2, i14, hVar2);
                }
                Integer num2 = num;
                aVarH2.invoke(new l0.r1(oVar2), oVar2, num2);
                oVar2.W(2058660585);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(!zContains ? "✓ " : "");
                sb2.append(e2Var2.f3563b);
                sb2.append(" · ");
                sb2.append(e2Var2.f3564c);
                String string = sb2.toString();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                Iterator it2 = it;
                Set set3 = set2;
                num = num2;
                j0.a7.b(string, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), !zContains ? of.k.f28729f : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65528);
                oVar2 = oVar;
                if (zContains) {
                    oVar2.W(437919437);
                    oVar2.W(-1746271574);
                    Context context3 = context2;
                    boolean zI2 = oVar2.i(context3) | oVar2.g(e2Var2);
                    Object objM6 = oVar2.M();
                    o0Var = o0Var3;
                    if (zI2 || objM6 == o0Var) {
                        objM6 = new af.c0(17, context3, e2Var2);
                        oVar2.i0(objM6);
                    }
                    oVar2.s(false);
                    context2 = context3;
                    z10 = false;
                    j0.t1.q((kg.a) objM6, null, false, null, null, null, null, q.G, oVar2, 805306368, 510);
                    oVar2.s(false);
                } else {
                    o0Var = o0Var3;
                    z10 = false;
                    oVar2.W(690848599);
                    oVar2.s(false);
                }
                l.c.w(oVar2, z10, true, z10, z10);
                o0Var3 = o0Var;
                it = it2;
                set2 = set3;
            }
            l0.o0 o0Var4 = o0Var3;
            oVar2.s(false);
            if (set2.isEmpty()) {
                oVar2.W(1780595160);
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI = context4.getString(R.string.mm_ready);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str2 = (String) objI;
                    if (str2 == null) {
                        str2 = "All files are here. Tap Try again.";
                    }
                } else {
                    str2 = "All files are here. Tap Try again.";
                }
                z8 = false;
                j0.a7.b(str2, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(false);
            } else {
                oVar2.W(1780589993);
                oVar2.W(5004770);
                boolean zI3 = oVar2.i(hVarH);
                Object objM7 = oVar2.M();
                if (zI3 || objM7 == o0Var4) {
                    objM7 = new bf.a0(hVarH, 3);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                j0.t1.q((kg.a) objM7, null, !((Boolean) t0Var.getValue()).booleanValue(), null, null, null, null, q.H, oVar2, 805306368, 506);
                oVar2.s(false);
                z8 = false;
            }
            if (x0Var.h() > 0) {
                oVar2.W(1780600205);
                j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(x0Var.h())}, R.string.mm_wrong, "Files that were not on the list: %1$d. Download exactly the files named above."), null, ((j0.i1) oVar2.l(j0.k1.f24278a)).f24222w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 0, 0, 65530);
                oVar2 = oVar;
                oVar2.s(z8);
            } else {
                oVar2.W(-635760915);
                oVar2.s(z8);
            }
            l.c.w(oVar2, z8, true, z8, z8);
        }
        l0.i1 i1VarW2 = oVar2.w();
        if (i1VarW2 != null) {
            i1VarW2.f26296d = new af.g0(str, i4, 18);
        }
    }

    public static String Q0() {
        Object objI;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.rd_br_lan);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Same Wi-Fi: in Minecraft open Play → Friends, the server shows under LAN Games.";
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0177  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:109:0x020c  */
    /* JADX WARN: Code duplicated, block: B:111:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0270  */
    /* JADX WARN: Code duplicated, block: B:118:0x0276  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0151  */
    /* JADX WARN: Code duplicated, block: B:98:0x0166  */
    public static final void R(final String str, final kg.a onBack, x0.o oVar, String str2, boolean z2, long j10, kg.f fVar, l0.o oVar2, final int i4, final int i10) throws Throwable {
        int i11;
        x0.o oVar3;
        int i12;
        String str3;
        int i13;
        int i14;
        boolean z8;
        int i15;
        int i16;
        int i17;
        Integer num;
        long j11;
        int i18;
        int i19;
        kg.f fVar2;
        int i20;
        kg.f fVar3;
        int i21;
        kg.f fVar4;
        x0.l lVar;
        x0.o oVar4;
        String str4;
        int i22;
        s1.i iVar;
        s1.h hVar;
        s1.i iVar2;
        s1.i iVar3;
        int i23;
        l0.o oVar5;
        String str5;
        boolean z10;
        l0.o oVar6;
        final String str6;
        final x0.o oVar7;
        final boolean z11;
        final long j12;
        kg.f fVar5;
        final kg.f fVar6;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar2.X(406993868);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(str) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(onBack) ? 32 : 16;
        }
        int i24 = i10 & 4;
        if (i24 == 0) {
            if ((i4 & 384) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i4 & 3072) == 0) {
                    str3 = str2;
                    if (oVar2.g(str3)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((i4 & 24576) == 0) {
                        z8 = z2;
                        if (oVar2.h(z8)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 32;
                    i17 = 196608;
                    if (i16 != 0) {
                        i11 |= 196608;
                        num = 0;
                        j11 = j10;
                    } else {
                        num = 0;
                        j11 = j10;
                        if ((i4 & 196608) == 0) {
                            if (oVar2.f(j11)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                            i11 |= i18;
                        }
                    }
                    i19 = i10 & 64;
                    if (i19 != 0) {
                        i20 = i11 | 1572864;
                        i17 = 196608;
                        fVar4 = fVar;
                    } else {
                        if ((i4 & 1572864) == 0) {
                            fVar3 = fVar;
                            if (oVar2.i(fVar3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i11 |= i21;
                            fVar2 = fVar3;
                        } else {
                            fVar2 = fVar;
                        }
                        i20 = i11;
                        fVar4 = fVar2;
                    }
                    if ((i20 & 599187) == 599186 || !oVar2.E()) {
                        lVar = x0.l.f35300a;
                        if (i24 != 0) {
                            oVar4 = lVar;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i14 != 0) {
                            z8 = true;
                        }
                        if (i16 != 0) {
                            j11 = of.k.f28725b;
                        }
                        if (i19 != 0) {
                            fVar4 = q.I;
                        }
                        float f10 = 16;
                        float f11 = 12;
                        x0.o oVarK = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f10, f11);
                        x0.f fVar7 = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar7, oVar2);
                        oVar2.W(-1323940314);
                        i22 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarK);
                        oVar2.Z();
                        x0.o oVar8 = oVar4;
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        s1.h hVar2 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar2, oVar2);
                        s1.h hVar3 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar3, oVar2);
                        hVar = s1.j.f31848g;
                        if (oVar2.O) {
                            iVar2 = iVar;
                        } else {
                            iVar2 = iVar;
                            if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                            }
                            Integer num2 = num;
                            l.c.v(oVar2, aVarH, oVar2, num2, 2058660585);
                            x.f0 f0Var = x.f0.f35158c;
                            iVar3 = iVar2;
                            kg.f fVar8 = fVar4;
                            long j13 = j11;
                            boolean z12 = z8;
                            j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f11)), "page_back"), z12, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
                            x0.o oVarB = f0Var.b(1.0f, true);
                            oVar2.W(-483455358);
                            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                            oVar2.W(-1323940314);
                            i23 = oVar2.P;
                            l0.e1 e1VarO2 = oVar2.o();
                            t0.a aVarH2 = q1.v0.h(oVarB);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(iVar3);
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(h0VarA2, hVar2, oVar2);
                            l0.p.V(e1VarO2, hVar3, oVar2);
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i23))) {
                                l.c.r(i23, oVar2, i23, hVar);
                            }
                            l.c.v(oVar2, aVarH2, oVar2, num2, 2058660585);
                            l0.i2 i2Var = j0.d7.f24060a;
                            j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                            oVar5 = oVar2;
                            if (str4 != null || sg.k.s0(str4)) {
                                str5 = str4;
                                z10 = false;
                                oVar5.W(1745182576);
                                oVar5.s(false);
                                oVar6 = oVar5;
                            } else {
                                oVar5.W(1745048036);
                                a2.b0 b0Var = ((j0.c7) oVar5.l(i2Var)).f24017l;
                                str5 = str4;
                                j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar2, ((i20 >> 9) & 14) | 384, 3120, 55290);
                                l0.o oVar9 = oVar2;
                                z10 = false;
                                oVar9.s(false);
                                oVar6 = oVar9;
                            }
                            l.c.w(oVar6, z10, true, z10, z10);
                            kg.f fVar9 = fVar8;
                            fVar9.invoke(f0Var, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                            oVar6.s(z10);
                            com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                            str6 = str5;
                            oVar7 = oVar8;
                            z11 = z12;
                            j12 = j13;
                            fVar5 = fVar9;
                        }
                        l.c.r(i22, oVar2, i22, hVar);
                        Integer num3 = num;
                        l.c.v(oVar2, aVarH, oVar2, num3, 2058660585);
                        x.f0 f0Var2 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar10 = fVar4;
                        long j14 = j11;
                        boolean z13 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f11)), "page_back"), z13, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
                        x0.o oVarB2 = f0Var2.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO3 = oVar2.o();
                        t0.a aVarH3 = q1.v0.h(oVarB2);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA3, hVar2, oVar2);
                        l0.p.V(e1VarO3, hVar3, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH3, oVar2, num3, 2058660585);
                        l0.i2 i2Var2 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var2)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar11 = fVar10;
                        fVar11.invoke(f0Var2, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar8;
                        z11 = z13;
                        j12 = j14;
                        fVar5 = fVar11;
                    } else {
                        oVar2.Q();
                        oVar7 = oVar3;
                        str6 = str3;
                        j12 = j11;
                        z11 = z8;
                        fVar5 = fVar4;
                    }
                    fVar6 = fVar5;
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new kg.e() { // from class: lf.q0
                            @Override // kg.e
                            public final Object invoke(Object obj, Object obj2) throws Throwable {
                                ((Integer) obj2).getClass();
                                x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                                return vf.r.f34459a;
                            }
                        };
                    }
                }
                i11 |= 24576;
                z8 = z2;
                i16 = i10 & 32;
                i17 = 196608;
                if (i16 != 0) {
                    i11 |= 196608;
                    num = 0;
                    j11 = j10;
                } else {
                    num = 0;
                    j11 = j10;
                    if ((i4 & 196608) == 0) {
                        if (oVar2.f(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i11 |= i18;
                    }
                }
                i19 = i10 & 64;
                if (i19 != 0) {
                    i20 = i11 | 1572864;
                    i17 = 196608;
                    fVar4 = fVar;
                } else {
                    if ((i4 & 1572864) == 0) {
                        fVar3 = fVar;
                        if (oVar2.i(fVar3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                        fVar2 = fVar3;
                    } else {
                        fVar2 = fVar;
                    }
                    i20 = i11;
                    fVar4 = fVar2;
                }
                if ((i20 & 599187) == 599186) {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f12 = 16;
                    float f13 = 12;
                    x0.o oVarK2 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f12, f13);
                    x0.f fVar12 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(x.i.f35174a, fVar12, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO4 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarK2);
                    oVar2.Z();
                    x0.o oVar10 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    l0.p.V(h0VarA4, hVar4, oVar2);
                    s1.h hVar5 = s1.j.f31846e;
                    l0.p.V(e1VarO4, hVar5, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num4 = num;
                        l.c.v(oVar2, aVarH4, oVar2, num4, 2058660585);
                        x.f0 f0Var3 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar13 = fVar4;
                        long j15 = j11;
                        boolean z14 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f13)), "page_back"), z14, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        x0.o oVarB3 = f0Var3.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA5 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO5 = oVar2.o();
                        t0.a aVarH5 = q1.v0.h(oVarB3);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA5, hVar4, oVar2);
                        l0.p.V(e1VarO5, hVar5, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH5, oVar2, num4, 2058660585);
                        l0.i2 i2Var3 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var3)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar14 = fVar13;
                        fVar14.invoke(f0Var3, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar10;
                        z11 = z14;
                        j12 = j15;
                        fVar5 = fVar14;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num5 = num;
                    l.c.v(oVar2, aVarH4, oVar2, num5, 2058660585);
                    x.f0 f0Var4 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar15 = fVar4;
                    long j16 = j11;
                    boolean z15 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f13)), "page_back"), z15, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                    x0.o oVarB4 = f0Var4.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA6 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO6 = oVar2.o();
                    t0.a aVarH6 = q1.v0.h(oVarB4);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA6, hVar4, oVar2);
                    l0.p.V(e1VarO6, hVar5, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH6, oVar2, num5, 2058660585);
                    l0.i2 i2Var4 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var4)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar16 = fVar15;
                    fVar16.invoke(f0Var4, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar10;
                    z11 = z15;
                    j12 = j16;
                    fVar5 = fVar16;
                } else {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f14 = 16;
                    float f15 = 12;
                    x0.o oVarK3 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f14, f15);
                    x0.f fVar17 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA7 = x.a1.a(x.i.f35174a, fVar17, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO7 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH7 = q1.v0.h(oVarK3);
                    oVar2.Z();
                    x0.o oVar11 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar6 = s1.j.f31847f;
                    l0.p.V(h0VarA7, hVar6, oVar2);
                    s1.h hVar7 = s1.j.f31846e;
                    l0.p.V(e1VarO7, hVar7, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num6 = num;
                        l.c.v(oVar2, aVarH7, oVar2, num6, 2058660585);
                        x.f0 f0Var5 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar18 = fVar4;
                        long j17 = j11;
                        boolean z16 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f15)), "page_back"), z16, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f14));
                        x0.o oVarB5 = f0Var5.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA8 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO8 = oVar2.o();
                        t0.a aVarH8 = q1.v0.h(oVarB5);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA8, hVar6, oVar2);
                        l0.p.V(e1VarO8, hVar7, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH8, oVar2, num6, 2058660585);
                        l0.i2 i2Var5 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var5)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar19 = fVar18;
                        fVar19.invoke(f0Var5, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar11;
                        z11 = z16;
                        j12 = j17;
                        fVar5 = fVar19;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num7 = num;
                    l.c.v(oVar2, aVarH7, oVar2, num7, 2058660585);
                    x.f0 f0Var6 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar110 = fVar4;
                    long j18 = j11;
                    boolean z17 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f15)), "page_back"), z17, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f14));
                    x0.o oVarB6 = f0Var6.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA9 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO9 = oVar2.o();
                    t0.a aVarH9 = q1.v0.h(oVarB6);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA9, hVar6, oVar2);
                    l0.p.V(e1VarO9, hVar7, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH9, oVar2, num7, 2058660585);
                    l0.i2 i2Var6 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var6)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar111 = fVar110;
                    fVar111.invoke(f0Var6, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar11;
                    z11 = z17;
                    j12 = j18;
                    fVar5 = fVar111;
                }
                fVar6 = fVar5;
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: lf.q0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 3072;
            str3 = str2;
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i4 & 24576) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                i17 = 196608;
                if (i16 != 0) {
                    i11 |= 196608;
                    num = 0;
                    j11 = j10;
                } else {
                    num = 0;
                    j11 = j10;
                    if ((i4 & 196608) == 0) {
                        if (oVar2.f(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i11 |= i18;
                    }
                }
                i19 = i10 & 64;
                if (i19 != 0) {
                    i20 = i11 | 1572864;
                    i17 = 196608;
                    fVar4 = fVar;
                } else {
                    if ((i4 & 1572864) == 0) {
                        fVar3 = fVar;
                        if (oVar2.i(fVar3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                        fVar2 = fVar3;
                    } else {
                        fVar2 = fVar;
                    }
                    i20 = i11;
                    fVar4 = fVar2;
                }
                if ((i20 & 599187) == 599186) {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f16 = 16;
                    float f17 = 12;
                    x0.o oVarK4 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f16, f17);
                    x0.f fVar112 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA10 = x.a1.a(x.i.f35174a, fVar112, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO10 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH10 = q1.v0.h(oVarK4);
                    oVar2.Z();
                    x0.o oVar12 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar8 = s1.j.f31847f;
                    l0.p.V(h0VarA10, hVar8, oVar2);
                    s1.h hVar9 = s1.j.f31846e;
                    l0.p.V(e1VarO10, hVar9, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num8 = num;
                        l.c.v(oVar2, aVarH10, oVar2, num8, 2058660585);
                        x.f0 f0Var7 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar113 = fVar4;
                        long j19 = j11;
                        boolean z18 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f17)), "page_back"), z18, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f16));
                        x0.o oVarB7 = f0Var7.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA11 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO11 = oVar2.o();
                        t0.a aVarH11 = q1.v0.h(oVarB7);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA11, hVar8, oVar2);
                        l0.p.V(e1VarO11, hVar9, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH11, oVar2, num8, 2058660585);
                        l0.i2 i2Var7 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var7)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar114 = fVar113;
                        fVar114.invoke(f0Var7, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar12;
                        z11 = z18;
                        j12 = j19;
                        fVar5 = fVar114;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num9 = num;
                    l.c.v(oVar2, aVarH10, oVar2, num9, 2058660585);
                    x.f0 f0Var8 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar115 = fVar4;
                    long j110 = j11;
                    boolean z19 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f17)), "page_back"), z19, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f16));
                    x0.o oVarB8 = f0Var8.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA12 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO12 = oVar2.o();
                    t0.a aVarH12 = q1.v0.h(oVarB8);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA12, hVar8, oVar2);
                    l0.p.V(e1VarO12, hVar9, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH12, oVar2, num9, 2058660585);
                    l0.i2 i2Var8 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var8)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar116 = fVar115;
                    fVar116.invoke(f0Var8, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar12;
                    z11 = z19;
                    j12 = j110;
                    fVar5 = fVar116;
                } else {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f18 = 16;
                    float f19 = 12;
                    x0.o oVarK5 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f18, f19);
                    x0.f fVar117 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA13 = x.a1.a(x.i.f35174a, fVar117, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO13 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH13 = q1.v0.h(oVarK5);
                    oVar2.Z();
                    x0.o oVar13 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar10 = s1.j.f31847f;
                    l0.p.V(h0VarA13, hVar10, oVar2);
                    s1.h hVar11 = s1.j.f31846e;
                    l0.p.V(e1VarO13, hVar11, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num10 = num;
                        l.c.v(oVar2, aVarH13, oVar2, num10, 2058660585);
                        x.f0 f0Var9 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar118 = fVar4;
                        long j111 = j11;
                        boolean z110 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f19)), "page_back"), z110, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f18));
                        x0.o oVarB9 = f0Var9.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA14 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO14 = oVar2.o();
                        t0.a aVarH14 = q1.v0.h(oVarB9);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA14, hVar10, oVar2);
                        l0.p.V(e1VarO14, hVar11, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH14, oVar2, num10, 2058660585);
                        l0.i2 i2Var9 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var9)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar119 = fVar118;
                        fVar119.invoke(f0Var9, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar13;
                        z11 = z110;
                        j12 = j111;
                        fVar5 = fVar119;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num11 = num;
                    l.c.v(oVar2, aVarH13, oVar2, num11, 2058660585);
                    x.f0 f0Var10 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar1110 = fVar4;
                    long j112 = j11;
                    boolean z111 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f19)), "page_back"), z111, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f18));
                    x0.o oVarB10 = f0Var10.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA15 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO15 = oVar2.o();
                    t0.a aVarH15 = q1.v0.h(oVarB10);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA15, hVar10, oVar2);
                    l0.p.V(e1VarO15, hVar11, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH15, oVar2, num11, 2058660585);
                    l0.i2 i2Var10 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var10)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar1111 = fVar1110;
                    fVar1111.invoke(f0Var10, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar13;
                    z11 = z111;
                    j12 = j112;
                    fVar5 = fVar1111;
                }
                fVar6 = fVar5;
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: lf.q0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 24576;
            z8 = z2;
            i16 = i10 & 32;
            i17 = 196608;
            if (i16 != 0) {
                i11 |= 196608;
                num = 0;
                j11 = j10;
            } else {
                num = 0;
                j11 = j10;
                if ((i4 & 196608) == 0) {
                    if (oVar2.f(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i11 |= i18;
                }
            }
            i19 = i10 & 64;
            if (i19 != 0) {
                i20 = i11 | 1572864;
                i17 = 196608;
                fVar4 = fVar;
            } else {
                if ((i4 & 1572864) == 0) {
                    fVar3 = fVar;
                    if (oVar2.i(fVar3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                    fVar2 = fVar3;
                } else {
                    fVar2 = fVar;
                }
                i20 = i11;
                fVar4 = fVar2;
            }
            if ((i20 & 599187) == 599186) {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f110 = 16;
                float f111 = 12;
                x0.o oVarK6 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f110, f111);
                x0.f fVar1112 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA16 = x.a1.a(x.i.f35174a, fVar1112, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO16 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH16 = q1.v0.h(oVarK6);
                oVar2.Z();
                x0.o oVar14 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar12 = s1.j.f31847f;
                l0.p.V(h0VarA16, hVar12, oVar2);
                s1.h hVar13 = s1.j.f31846e;
                l0.p.V(e1VarO16, hVar13, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num12 = num;
                    l.c.v(oVar2, aVarH16, oVar2, num12, 2058660585);
                    x.f0 f0Var11 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar1113 = fVar4;
                    long j113 = j11;
                    boolean z112 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f111)), "page_back"), z112, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f110));
                    x0.o oVarB11 = f0Var11.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA17 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO17 = oVar2.o();
                    t0.a aVarH17 = q1.v0.h(oVarB11);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA17, hVar12, oVar2);
                    l0.p.V(e1VarO17, hVar13, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH17, oVar2, num12, 2058660585);
                    l0.i2 i2Var11 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var11)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar1114 = fVar1113;
                    fVar1114.invoke(f0Var11, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar14;
                    z11 = z112;
                    j12 = j113;
                    fVar5 = fVar1114;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num13 = num;
                l.c.v(oVar2, aVarH16, oVar2, num13, 2058660585);
                x.f0 f0Var12 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar1115 = fVar4;
                long j114 = j11;
                boolean z113 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f111)), "page_back"), z113, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f110));
                x0.o oVarB12 = f0Var12.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA18 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO18 = oVar2.o();
                t0.a aVarH18 = q1.v0.h(oVarB12);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA18, hVar12, oVar2);
                l0.p.V(e1VarO18, hVar13, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH18, oVar2, num13, 2058660585);
                l0.i2 i2Var12 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var12)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar1116 = fVar1115;
                fVar1116.invoke(f0Var12, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar14;
                z11 = z113;
                j12 = j114;
                fVar5 = fVar1116;
            } else {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f112 = 16;
                float f113 = 12;
                x0.o oVarK7 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f112, f113);
                x0.f fVar1117 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA19 = x.a1.a(x.i.f35174a, fVar1117, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO19 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH19 = q1.v0.h(oVarK7);
                oVar2.Z();
                x0.o oVar15 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar14 = s1.j.f31847f;
                l0.p.V(h0VarA19, hVar14, oVar2);
                s1.h hVar15 = s1.j.f31846e;
                l0.p.V(e1VarO19, hVar15, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num14 = num;
                    l.c.v(oVar2, aVarH19, oVar2, num14, 2058660585);
                    x.f0 f0Var13 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar1118 = fVar4;
                    long j115 = j11;
                    boolean z114 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f113)), "page_back"), z114, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f112));
                    x0.o oVarB13 = f0Var13.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA110 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO110 = oVar2.o();
                    t0.a aVarH110 = q1.v0.h(oVarB13);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA110, hVar14, oVar2);
                    l0.p.V(e1VarO110, hVar15, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH110, oVar2, num14, 2058660585);
                    l0.i2 i2Var13 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var13)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar1119 = fVar1118;
                    fVar1119.invoke(f0Var13, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar15;
                    z11 = z114;
                    j12 = j115;
                    fVar5 = fVar1119;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num15 = num;
                l.c.v(oVar2, aVarH19, oVar2, num15, 2058660585);
                x.f0 f0Var14 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar11110 = fVar4;
                long j116 = j11;
                boolean z115 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f113)), "page_back"), z115, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f112));
                x0.o oVarB14 = f0Var14.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA111 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO111 = oVar2.o();
                t0.a aVarH111 = q1.v0.h(oVarB14);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA111, hVar14, oVar2);
                l0.p.V(e1VarO111, hVar15, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH111, oVar2, num15, 2058660585);
                l0.i2 i2Var14 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var14)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar11111 = fVar11110;
                fVar11111.invoke(f0Var14, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar15;
                z11 = z115;
                j12 = j116;
                fVar5 = fVar11111;
            }
            fVar6 = fVar5;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.q0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        oVar3 = oVar;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i4 & 3072) == 0) {
                str3 = str2;
                if (oVar2.g(str3)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i4 & 24576) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                i17 = 196608;
                if (i16 != 0) {
                    i11 |= 196608;
                    num = 0;
                    j11 = j10;
                } else {
                    num = 0;
                    j11 = j10;
                    if ((i4 & 196608) == 0) {
                        if (oVar2.f(j11)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i11 |= i18;
                    }
                }
                i19 = i10 & 64;
                if (i19 != 0) {
                    i20 = i11 | 1572864;
                    i17 = 196608;
                    fVar4 = fVar;
                } else {
                    if ((i4 & 1572864) == 0) {
                        fVar3 = fVar;
                        if (oVar2.i(fVar3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i11 |= i21;
                        fVar2 = fVar3;
                    } else {
                        fVar2 = fVar;
                    }
                    i20 = i11;
                    fVar4 = fVar2;
                }
                if ((i20 & 599187) == 599186) {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f114 = 16;
                    float f115 = 12;
                    x0.o oVarK8 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f114, f115);
                    x0.f fVar11112 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA112 = x.a1.a(x.i.f35174a, fVar11112, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO112 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH112 = q1.v0.h(oVarK8);
                    oVar2.Z();
                    x0.o oVar16 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar16 = s1.j.f31847f;
                    l0.p.V(h0VarA112, hVar16, oVar2);
                    s1.h hVar17 = s1.j.f31846e;
                    l0.p.V(e1VarO112, hVar17, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num16 = num;
                        l.c.v(oVar2, aVarH112, oVar2, num16, 2058660585);
                        x.f0 f0Var15 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar11113 = fVar4;
                        long j117 = j11;
                        boolean z116 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f115)), "page_back"), z116, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f114));
                        x0.o oVarB15 = f0Var15.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA113 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO113 = oVar2.o();
                        t0.a aVarH113 = q1.v0.h(oVarB15);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA113, hVar16, oVar2);
                        l0.p.V(e1VarO113, hVar17, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH113, oVar2, num16, 2058660585);
                        l0.i2 i2Var15 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var15)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar11114 = fVar11113;
                        fVar11114.invoke(f0Var15, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar16;
                        z11 = z116;
                        j12 = j117;
                        fVar5 = fVar11114;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num17 = num;
                    l.c.v(oVar2, aVarH112, oVar2, num17, 2058660585);
                    x.f0 f0Var16 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar11115 = fVar4;
                    long j118 = j11;
                    boolean z117 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f115)), "page_back"), z117, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f114));
                    x0.o oVarB16 = f0Var16.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA114 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO114 = oVar2.o();
                    t0.a aVarH114 = q1.v0.h(oVarB16);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA114, hVar16, oVar2);
                    l0.p.V(e1VarO114, hVar17, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH114, oVar2, num17, 2058660585);
                    l0.i2 i2Var16 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var16)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar11116 = fVar11115;
                    fVar11116.invoke(f0Var16, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar16;
                    z11 = z117;
                    j12 = j118;
                    fVar5 = fVar11116;
                } else {
                    lVar = x0.l.f35300a;
                    if (i24 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i14 != 0) {
                        z8 = true;
                    }
                    if (i16 != 0) {
                        j11 = of.k.f28725b;
                    }
                    if (i19 != 0) {
                        fVar4 = q.I;
                    }
                    float f116 = 16;
                    float f117 = 12;
                    x0.o oVarK9 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f116, f117);
                    x0.f fVar11117 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA115 = x.a1.a(x.i.f35174a, fVar11117, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    l0.e1 e1VarO115 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH115 = q1.v0.h(oVarK9);
                    oVar2.Z();
                    x0.o oVar17 = oVar4;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar18 = s1.j.f31847f;
                    l0.p.V(h0VarA115, hVar18, oVar2);
                    s1.h hVar19 = s1.j.f31846e;
                    l0.p.V(e1VarO115, hVar19, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        iVar2 = iVar;
                        if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        }
                        Integer num18 = num;
                        l.c.v(oVar2, aVarH115, oVar2, num18, 2058660585);
                        x.f0 f0Var17 = x.f0.f35158c;
                        iVar3 = iVar2;
                        kg.f fVar11118 = fVar4;
                        long j119 = j11;
                        boolean z118 = z8;
                        j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f117)), "page_back"), z118, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f116));
                        x0.o oVarB17 = f0Var17.b(1.0f, true);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA116 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        i23 = oVar2.P;
                        l0.e1 e1VarO116 = oVar2.o();
                        t0.a aVarH116 = q1.v0.h(oVarB17);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA116, hVar18, oVar2);
                        l0.p.V(e1VarO116, hVar19, oVar2);
                        if (oVar2.O) {
                            l.c.r(i23, oVar2, i23, hVar);
                        } else {
                            l.c.r(i23, oVar2, i23, hVar);
                        }
                        l.c.v(oVar2, aVarH116, oVar2, num18, 2058660585);
                        l0.i2 i2Var17 = j0.d7.f24060a;
                        j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var17)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                        oVar5 = oVar2;
                        if (str4 != null) {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        } else {
                            str5 = str4;
                            z10 = false;
                            oVar5.W(1745182576);
                            oVar5.s(false);
                            oVar6 = oVar5;
                        }
                        l.c.w(oVar6, z10, true, z10, z10);
                        kg.f fVar11119 = fVar11118;
                        fVar11119.invoke(f0Var17, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                        oVar6.s(z10);
                        com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                        str6 = str5;
                        oVar7 = oVar17;
                        z11 = z118;
                        j12 = j119;
                        fVar5 = fVar11119;
                    } else {
                        iVar2 = iVar;
                    }
                    l.c.r(i22, oVar2, i22, hVar);
                    Integer num19 = num;
                    l.c.v(oVar2, aVarH115, oVar2, num19, 2058660585);
                    x.f0 f0Var18 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar111110 = fVar4;
                    long j1110 = j11;
                    boolean z119 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f117)), "page_back"), z119, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f116));
                    x0.o oVarB18 = f0Var18.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA117 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO117 = oVar2.o();
                    t0.a aVarH117 = q1.v0.h(oVarB18);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA117, hVar18, oVar2);
                    l0.p.V(e1VarO117, hVar19, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH117, oVar2, num19, 2058660585);
                    l0.i2 i2Var18 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var18)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar111111 = fVar111110;
                    fVar111111.invoke(f0Var18, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar17;
                    z11 = z119;
                    j12 = j1110;
                    fVar5 = fVar111111;
                }
                fVar6 = fVar5;
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: lf.q0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            ((Integer) obj2).getClass();
                            x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 24576;
            z8 = z2;
            i16 = i10 & 32;
            i17 = 196608;
            if (i16 != 0) {
                i11 |= 196608;
                num = 0;
                j11 = j10;
            } else {
                num = 0;
                j11 = j10;
                if ((i4 & 196608) == 0) {
                    if (oVar2.f(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i11 |= i18;
                }
            }
            i19 = i10 & 64;
            if (i19 != 0) {
                i20 = i11 | 1572864;
                i17 = 196608;
                fVar4 = fVar;
            } else {
                if ((i4 & 1572864) == 0) {
                    fVar3 = fVar;
                    if (oVar2.i(fVar3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                    fVar2 = fVar3;
                } else {
                    fVar2 = fVar;
                }
                i20 = i11;
                fVar4 = fVar2;
            }
            if ((i20 & 599187) == 599186) {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f118 = 16;
                float f119 = 12;
                x0.o oVarK10 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f118, f119);
                x0.f fVar111112 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA118 = x.a1.a(x.i.f35174a, fVar111112, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO118 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH118 = q1.v0.h(oVarK10);
                oVar2.Z();
                x0.o oVar18 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar110 = s1.j.f31847f;
                l0.p.V(h0VarA118, hVar110, oVar2);
                s1.h hVar111 = s1.j.f31846e;
                l0.p.V(e1VarO118, hVar111, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num110 = num;
                    l.c.v(oVar2, aVarH118, oVar2, num110, 2058660585);
                    x.f0 f0Var19 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar111113 = fVar4;
                    long j1111 = j11;
                    boolean z1110 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f119)), "page_back"), z1110, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f118));
                    x0.o oVarB19 = f0Var19.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA119 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO119 = oVar2.o();
                    t0.a aVarH119 = q1.v0.h(oVarB19);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA119, hVar110, oVar2);
                    l0.p.V(e1VarO119, hVar111, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH119, oVar2, num110, 2058660585);
                    l0.i2 i2Var19 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var19)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar111114 = fVar111113;
                    fVar111114.invoke(f0Var19, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar18;
                    z11 = z1110;
                    j12 = j1111;
                    fVar5 = fVar111114;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num111 = num;
                l.c.v(oVar2, aVarH118, oVar2, num111, 2058660585);
                x.f0 f0Var110 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar111115 = fVar4;
                long j1112 = j11;
                boolean z1111 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f119)), "page_back"), z1111, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f118));
                x0.o oVarB110 = f0Var110.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA1110 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO1110 = oVar2.o();
                t0.a aVarH1110 = q1.v0.h(oVarB110);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA1110, hVar110, oVar2);
                l0.p.V(e1VarO1110, hVar111, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH1110, oVar2, num111, 2058660585);
                l0.i2 i2Var110 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var110)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar111116 = fVar111115;
                fVar111116.invoke(f0Var110, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar18;
                z11 = z1111;
                j12 = j1112;
                fVar5 = fVar111116;
            } else {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f1110 = 16;
                float f1111 = 12;
                x0.o oVarK11 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f1110, f1111);
                x0.f fVar111117 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA1111 = x.a1.a(x.i.f35174a, fVar111117, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO1111 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH1111 = q1.v0.h(oVarK11);
                oVar2.Z();
                x0.o oVar19 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar112 = s1.j.f31847f;
                l0.p.V(h0VarA1111, hVar112, oVar2);
                s1.h hVar113 = s1.j.f31846e;
                l0.p.V(e1VarO1111, hVar113, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num112 = num;
                    l.c.v(oVar2, aVarH1111, oVar2, num112, 2058660585);
                    x.f0 f0Var111 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar111118 = fVar4;
                    long j1113 = j11;
                    boolean z1112 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1111)), "page_back"), z1112, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1110));
                    x0.o oVarB111 = f0Var111.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA1112 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO1112 = oVar2.o();
                    t0.a aVarH1112 = q1.v0.h(oVarB111);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA1112, hVar112, oVar2);
                    l0.p.V(e1VarO1112, hVar113, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH1112, oVar2, num112, 2058660585);
                    l0.i2 i2Var111 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var111)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar111119 = fVar111118;
                    fVar111119.invoke(f0Var111, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar19;
                    z11 = z1112;
                    j12 = j1113;
                    fVar5 = fVar111119;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num113 = num;
                l.c.v(oVar2, aVarH1111, oVar2, num113, 2058660585);
                x.f0 f0Var112 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar1111110 = fVar4;
                long j1114 = j11;
                boolean z1113 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1111)), "page_back"), z1113, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1110));
                x0.o oVarB112 = f0Var112.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA1113 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO1113 = oVar2.o();
                t0.a aVarH1113 = q1.v0.h(oVarB112);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA1113, hVar112, oVar2);
                l0.p.V(e1VarO1113, hVar113, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH1113, oVar2, num113, 2058660585);
                l0.i2 i2Var112 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var112)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar1111111 = fVar1111110;
                fVar1111111.invoke(f0Var112, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar19;
                z11 = z1113;
                j12 = j1114;
                fVar5 = fVar1111111;
            }
            fVar6 = fVar5;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.q0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 3072;
        str3 = str2;
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i4 & 24576) == 0) {
                z8 = z2;
                if (oVar2.h(z8)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i10 & 32;
            i17 = 196608;
            if (i16 != 0) {
                i11 |= 196608;
                num = 0;
                j11 = j10;
            } else {
                num = 0;
                j11 = j10;
                if ((i4 & 196608) == 0) {
                    if (oVar2.f(j11)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i11 |= i18;
                }
            }
            i19 = i10 & 64;
            if (i19 != 0) {
                i20 = i11 | 1572864;
                i17 = 196608;
                fVar4 = fVar;
            } else {
                if ((i4 & 1572864) == 0) {
                    fVar3 = fVar;
                    if (oVar2.i(fVar3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i11 |= i21;
                    fVar2 = fVar3;
                } else {
                    fVar2 = fVar;
                }
                i20 = i11;
                fVar4 = fVar2;
            }
            if ((i20 & 599187) == 599186) {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f1112 = 16;
                float f1113 = 12;
                x0.o oVarK12 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f1112, f1113);
                x0.f fVar1111112 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA1114 = x.a1.a(x.i.f35174a, fVar1111112, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO1114 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH1114 = q1.v0.h(oVarK12);
                oVar2.Z();
                x0.o oVar110 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar114 = s1.j.f31847f;
                l0.p.V(h0VarA1114, hVar114, oVar2);
                s1.h hVar115 = s1.j.f31846e;
                l0.p.V(e1VarO1114, hVar115, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num114 = num;
                    l.c.v(oVar2, aVarH1114, oVar2, num114, 2058660585);
                    x.f0 f0Var113 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar1111113 = fVar4;
                    long j1115 = j11;
                    boolean z1114 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1113)), "page_back"), z1114, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1112));
                    x0.o oVarB113 = f0Var113.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA1115 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO1115 = oVar2.o();
                    t0.a aVarH1115 = q1.v0.h(oVarB113);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA1115, hVar114, oVar2);
                    l0.p.V(e1VarO1115, hVar115, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH1115, oVar2, num114, 2058660585);
                    l0.i2 i2Var113 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var113)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar1111114 = fVar1111113;
                    fVar1111114.invoke(f0Var113, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar110;
                    z11 = z1114;
                    j12 = j1115;
                    fVar5 = fVar1111114;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num115 = num;
                l.c.v(oVar2, aVarH1114, oVar2, num115, 2058660585);
                x.f0 f0Var114 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar1111115 = fVar4;
                long j1116 = j11;
                boolean z1115 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1113)), "page_back"), z1115, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1112));
                x0.o oVarB114 = f0Var114.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA1116 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO1116 = oVar2.o();
                t0.a aVarH1116 = q1.v0.h(oVarB114);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA1116, hVar114, oVar2);
                l0.p.V(e1VarO1116, hVar115, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH1116, oVar2, num115, 2058660585);
                l0.i2 i2Var114 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var114)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar1111116 = fVar1111115;
                fVar1111116.invoke(f0Var114, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar110;
                z11 = z1115;
                j12 = j1116;
                fVar5 = fVar1111116;
            } else {
                lVar = x0.l.f35300a;
                if (i24 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i14 != 0) {
                    z8 = true;
                }
                if (i16 != 0) {
                    j11 = of.k.f28725b;
                }
                if (i19 != 0) {
                    fVar4 = q.I;
                }
                float f1114 = 16;
                float f1115 = 12;
                x0.o oVarK13 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f1114, f1115);
                x0.f fVar1111117 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA1117 = x.a1.a(x.i.f35174a, fVar1111117, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                l0.e1 e1VarO1117 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH1117 = q1.v0.h(oVarK13);
                oVar2.Z();
                x0.o oVar111 = oVar4;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar116 = s1.j.f31847f;
                l0.p.V(h0VarA1117, hVar116, oVar2);
                s1.h hVar117 = s1.j.f31846e;
                l0.p.V(e1VarO1117, hVar117, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    iVar2 = iVar;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                    }
                    Integer num116 = num;
                    l.c.v(oVar2, aVarH1117, oVar2, num116, 2058660585);
                    x.f0 f0Var115 = x.f0.f35158c;
                    iVar3 = iVar2;
                    kg.f fVar1111118 = fVar4;
                    long j1117 = j11;
                    boolean z1116 = z8;
                    j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1115)), "page_back"), z1116, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1114));
                    x0.o oVarB115 = f0Var115.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA1118 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    l0.e1 e1VarO1118 = oVar2.o();
                    t0.a aVarH1118 = q1.v0.h(oVarB115);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA1118, hVar116, oVar2);
                    l0.p.V(e1VarO1118, hVar117, oVar2);
                    if (oVar2.O) {
                        l.c.r(i23, oVar2, i23, hVar);
                    } else {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH1118, oVar2, num116, 2058660585);
                    l0.i2 i2Var115 = j0.d7.f24060a;
                    j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var115)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                    oVar5 = oVar2;
                    if (str4 != null) {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    } else {
                        str5 = str4;
                        z10 = false;
                        oVar5.W(1745182576);
                        oVar5.s(false);
                        oVar6 = oVar5;
                    }
                    l.c.w(oVar6, z10, true, z10, z10);
                    kg.f fVar1111119 = fVar1111118;
                    fVar1111119.invoke(f0Var115, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                    oVar6.s(z10);
                    com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                    str6 = str5;
                    oVar7 = oVar111;
                    z11 = z1116;
                    j12 = j1117;
                    fVar5 = fVar1111119;
                } else {
                    iVar2 = iVar;
                }
                l.c.r(i22, oVar2, i22, hVar);
                Integer num117 = num;
                l.c.v(oVar2, aVarH1117, oVar2, num117, 2058660585);
                x.f0 f0Var116 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar11111110 = fVar4;
                long j1118 = j11;
                boolean z1117 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1115)), "page_back"), z1117, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1114));
                x0.o oVarB116 = f0Var116.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA1119 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO1119 = oVar2.o();
                t0.a aVarH1119 = q1.v0.h(oVarB116);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA1119, hVar116, oVar2);
                l0.p.V(e1VarO1119, hVar117, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH1119, oVar2, num117, 2058660585);
                l0.i2 i2Var116 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var116)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar11111111 = fVar11111110;
                fVar11111111.invoke(f0Var116, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar111;
                z11 = z1117;
                j12 = j1118;
                fVar5 = fVar11111111;
            }
            fVar6 = fVar5;
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.q0
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 24576;
        z8 = z2;
        i16 = i10 & 32;
        i17 = 196608;
        if (i16 != 0) {
            i11 |= 196608;
            num = 0;
            j11 = j10;
        } else {
            num = 0;
            j11 = j10;
            if ((i4 & 196608) == 0) {
                if (oVar2.f(j11)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i11 |= i18;
            }
        }
        i19 = i10 & 64;
        if (i19 != 0) {
            i20 = i11 | 1572864;
            i17 = 196608;
            fVar4 = fVar;
        } else {
            if ((i4 & 1572864) == 0) {
                fVar3 = fVar;
                if (oVar2.i(fVar3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i11 |= i21;
                fVar2 = fVar3;
            } else {
                fVar2 = fVar;
            }
            i20 = i11;
            fVar4 = fVar2;
        }
        if ((i20 & 599187) == 599186) {
            lVar = x0.l.f35300a;
            if (i24 != 0) {
                oVar4 = lVar;
            } else {
                oVar4 = oVar3;
            }
            if (i12 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i14 != 0) {
                z8 = true;
            }
            if (i16 != 0) {
                j11 = of.k.f28725b;
            }
            if (i19 != 0) {
                fVar4 = q.I;
            }
            float f1116 = 16;
            float f1117 = 12;
            x0.o oVarK14 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f1116, f1117);
            x0.f fVar11111112 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA11110 = x.a1.a(x.i.f35174a, fVar11111112, oVar2);
            oVar2.W(-1323940314);
            i22 = oVar2.P;
            l0.e1 e1VarO11110 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH11110 = q1.v0.h(oVarK14);
            oVar2.Z();
            x0.o oVar112 = oVar4;
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar118 = s1.j.f31847f;
            l0.p.V(h0VarA11110, hVar118, oVar2);
            s1.h hVar119 = s1.j.f31846e;
            l0.p.V(e1VarO11110, hVar119, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                iVar2 = iVar;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                }
                Integer num118 = num;
                l.c.v(oVar2, aVarH11110, oVar2, num118, 2058660585);
                x.f0 f0Var117 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar11111113 = fVar4;
                long j1119 = j11;
                boolean z1118 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1117)), "page_back"), z1118, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1116));
                x0.o oVarB117 = f0Var117.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA11111 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO11111 = oVar2.o();
                t0.a aVarH11111 = q1.v0.h(oVarB117);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA11111, hVar118, oVar2);
                l0.p.V(e1VarO11111, hVar119, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH11111, oVar2, num118, 2058660585);
                l0.i2 i2Var117 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var117)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar11111114 = fVar11111113;
                fVar11111114.invoke(f0Var117, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar112;
                z11 = z1118;
                j12 = j1119;
                fVar5 = fVar11111114;
            } else {
                iVar2 = iVar;
            }
            l.c.r(i22, oVar2, i22, hVar);
            Integer num119 = num;
            l.c.v(oVar2, aVarH11110, oVar2, num119, 2058660585);
            x.f0 f0Var118 = x.f0.f35158c;
            iVar3 = iVar2;
            kg.f fVar11111115 = fVar4;
            long j11110 = j11;
            boolean z1119 = z8;
            j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1117)), "page_back"), z1119, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1116));
            x0.o oVarB118 = f0Var118.b(1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA11112 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i23 = oVar2.P;
            l0.e1 e1VarO11112 = oVar2.o();
            t0.a aVarH11112 = q1.v0.h(oVarB118);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA11112, hVar118, oVar2);
            l0.p.V(e1VarO11112, hVar119, oVar2);
            if (oVar2.O) {
                l.c.r(i23, oVar2, i23, hVar);
            } else {
                l.c.r(i23, oVar2, i23, hVar);
            }
            l.c.v(oVar2, aVarH11112, oVar2, num119, 2058660585);
            l0.i2 i2Var118 = j0.d7.f24060a;
            j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var118)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
            oVar5 = oVar2;
            if (str4 != null) {
                str5 = str4;
                z10 = false;
                oVar5.W(1745182576);
                oVar5.s(false);
                oVar6 = oVar5;
            } else {
                str5 = str4;
                z10 = false;
                oVar5.W(1745182576);
                oVar5.s(false);
                oVar6 = oVar5;
            }
            l.c.w(oVar6, z10, true, z10, z10);
            kg.f fVar11111116 = fVar11111115;
            fVar11111116.invoke(f0Var118, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
            oVar6.s(z10);
            com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
            str6 = str5;
            oVar7 = oVar112;
            z11 = z1119;
            j12 = j11110;
            fVar5 = fVar11111116;
        } else {
            lVar = x0.l.f35300a;
            if (i24 != 0) {
                oVar4 = lVar;
            } else {
                oVar4 = oVar3;
            }
            if (i12 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i14 != 0) {
                z8 = true;
            }
            if (i16 != 0) {
                j11 = of.k.f28725b;
            }
            if (i19 != 0) {
                fVar4 = q.I;
            }
            float f1118 = 16;
            float f1119 = 12;
            x0.o oVarK15 = androidx.compose.foundation.layout.a.k(oVar4.j(androidx.compose.foundation.layout.c.f1153a), f1118, f1119);
            x0.f fVar11111117 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA11113 = x.a1.a(x.i.f35174a, fVar11111117, oVar2);
            oVar2.W(-1323940314);
            i22 = oVar2.P;
            l0.e1 e1VarO11113 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH11113 = q1.v0.h(oVarK15);
            oVar2.Z();
            x0.o oVar113 = oVar4;
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar1110 = s1.j.f31847f;
            l0.p.V(h0VarA11113, hVar1110, oVar2);
            s1.h hVar1111 = s1.j.f31846e;
            l0.p.V(e1VarO11113, hVar1111, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                iVar2 = iVar;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                }
                Integer num1110 = num;
                l.c.v(oVar2, aVarH11113, oVar2, num1110, 2058660585);
                x.f0 f0Var119 = x.f0.f35158c;
                iVar3 = iVar2;
                kg.f fVar11111118 = fVar4;
                long j11111 = j11;
                boolean z11110 = z8;
                j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1119)), "page_back"), z11110, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1118));
                x0.o oVarB119 = f0Var119.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA11114 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                l0.e1 e1VarO11114 = oVar2.o();
                t0.a aVarH11114 = q1.v0.h(oVarB119);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA11114, hVar1110, oVar2);
                l0.p.V(e1VarO11114, hVar1111, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH11114, oVar2, num1110, 2058660585);
                l0.i2 i2Var119 = j0.d7.f24060a;
                j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var119)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
                oVar5 = oVar2;
                if (str4 != null) {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                } else {
                    str5 = str4;
                    z10 = false;
                    oVar5.W(1745182576);
                    oVar5.s(false);
                    oVar6 = oVar5;
                }
                l.c.w(oVar6, z10, true, z10, z10);
                kg.f fVar11111119 = fVar11111118;
                fVar11111119.invoke(f0Var119, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
                oVar6.s(z10);
                com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
                str6 = str5;
                oVar7 = oVar113;
                z11 = z11110;
                j12 = j11111;
                fVar5 = fVar11111119;
            } else {
                iVar2 = iVar;
            }
            l.c.r(i22, oVar2, i22, hVar);
            Integer num1111 = num;
            l.c.v(oVar2, aVarH11113, oVar2, num1111, 2058660585);
            x.f0 f0Var1110 = x.f0.f35158c;
            iVar3 = iVar2;
            kg.f fVar111111110 = fVar4;
            long j11112 = j11;
            boolean z11111 = z8;
            j0.t1.i(onBack, t1.f0.A(androidx.compose.foundation.a.b(lVar, j11, of.h0.a(f1119)), "page_back"), z11111, null, null, q.J, oVar2, ((i20 >> 3) & 14) | i17 | ((i20 >> 6) & 896), 24);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1118));
            x0.o oVarB1110 = f0Var1110.b(1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA11115 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i23 = oVar2.P;
            l0.e1 e1VarO11115 = oVar2.o();
            t0.a aVarH11115 = q1.v0.h(oVarB1110);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA11115, hVar1110, oVar2);
            l0.p.V(e1VarO11115, hVar1111, oVar2);
            if (oVar2.O) {
                l.c.r(i23, oVar2, i23, hVar);
            } else {
                l.c.r(i23, oVar2, i23, hVar);
            }
            l.c.v(oVar2, aVarH11115, oVar2, num1111, 2058660585);
            l0.i2 i2Var1110 = j0.d7.f24060a;
            j0.a7.b(str, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var1110)).f24013g, oVar2, (i20 & 14) | 196992, 3120, 55258);
            oVar5 = oVar2;
            if (str4 != null) {
                str5 = str4;
                z10 = false;
                oVar5.W(1745182576);
                oVar5.s(false);
                oVar6 = oVar5;
            } else {
                str5 = str4;
                z10 = false;
                oVar5.W(1745182576);
                oVar5.s(false);
                oVar6 = oVar5;
            }
            l.c.w(oVar6, z10, true, z10, z10);
            kg.f fVar111111111 = fVar111111110;
            fVar111111111.invoke(f0Var1110, oVar6, Integer.valueOf(((i20 >> 15) & 112) | 6));
            oVar6.s(z10);
            com.google.android.recaptcha.internal.a.t(oVar6, true, z10, z10);
            str6 = str5;
            oVar7 = oVar113;
            z11 = z11111;
            j12 = j11112;
            fVar5 = fVar111111111;
        }
        fVar6 = fVar5;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.q0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x.R(str, onBack, oVar7, str6, z11, j12, fVar6, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    public static final Integer R0(xe.g config, boolean z2) {
        boolean z8;
        Integer numValueOf = Integer.valueOf(R.drawable.engine_bedrock);
        kotlin.jvm.internal.m.f(config, "config");
        String str = config.E;
        xe.k kVar = config.f35958e;
        if (z2) {
            return numValueOf;
        }
        if (config.H != null || str != null) {
            return Integer.valueOf(R.drawable.engine_modpack);
        }
        if (kVar == xe.k.f36000f) {
            return Integer.valueOf(R.drawable.engine_pumpkin);
        }
        if (kVar != xe.k.f35999e) {
            String str2 = config.f35972t;
            if (str2 == null || !sg.k.e0(str2, "powernukkitx", true)) {
                numValueOf = null;
                if (kVar == xe.k.f35995a && str == null) {
                    String str3 = config.L;
                    if (str3 == null || !str3.equals("purpur")) {
                        str3 = null;
                    }
                    z8 = kotlin.jvm.internal.m.a(str3, "purpur");
                }
                if (z8) {
                    return Integer.valueOf(R.drawable.engine_purpur);
                }
                if (kVar == xe.k.f35995a) {
                    return Integer.valueOf(R.drawable.engine_paper);
                }
            }
        }
        return numValueOf;
    }

    public static final void S(String serverName, kg.a onAccept, kg.a onDismiss, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(serverName, "serverName");
        kotlin.jvm.internal.m.f(onAccept, "onAccept");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(1535505705);
        int i10 = (oVar.g(serverName) ? 4 : 2) | i4 | (oVar.i(onAccept) ? 32 : 16);
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(onDismiss) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.w.a(onDismiss, t0.f.b(oVar, 1919329137, new af.y0(18, onAccept)), null, t0.f.b(oVar, 971277171, new af.y0(19, onDismiss)), q.M, q.N, t0.f.b(oVar, -450800778, new af.a1(21, serverName, (t1.r0) oVar.l(t1.c1.f32543o))), of.h0.a(20), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 6) & 14) | 102460464, 0, 15876);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new r0(serverName, onAccept, onDismiss, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    public static final String S0(String address, boolean z2, Integer num, String str, Integer num2) {
        String str2;
        Object objI;
        kotlin.jvm.internal.m.f(address, "address");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(qf.c.b(new Object[]{address}, R.string.t_ded1b744a8, "Join my Minecraft server!\n\nAddress: %1$s\n\n"));
        sb2.append(num != null ? qf.c.b(new Object[]{Integer.valueOf(num.intValue())}, R.string.card_invite_bedrock, "Minecraft Bedrock: same address, port %1$d\n\n") : "");
        sb2.append((num != null || str == null || num2 == null) ? "" : qf.c.b(new Object[]{str, num2}, R.string.bed109_invite, "Minecraft Bedrock (phone, tablet, Windows): address %1$s, port %2$d\n\n"));
        sb2.append(z2 ? qf.c.f(R.string.t_e61a18522c, "Connect to the same Wi-Fi as me first. ") : "");
        sb2.append(qf.c.f(R.string.t_e8a04bdde4, "In Minecraft Java Edition open Multiplayer, tap Add Server and paste the address.\n\n"));
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_bdd37c9371);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str2 = (String) objI;
            if (str2 == null) {
                str2 = "Want to see farther? On PC, install the Bobby or Distant Horizons mod. Land you have already explored stays visible in the distance.";
            }
        } else {
            str2 = "Want to see farther? On PC, install the Bobby or Distant Horizons mod. Land you have already explored stays visible in the distance.";
        }
        sb2.append(str2);
        sb2.append("\n\n");
        sb2.append(qf.c.b(new Object[]{"https://play.google.com/store/apps/details?id=com.fatfrog.mchost"}, R.string.card_invite_footer, "I host it free on my phone with McHost: %1$s"));
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void T(final gf.z zVar, final String initialName, kg.a onClose, final kg.a onServers, final gf.l lVar, final kg.e eVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        int i11;
        l0.t0 t0Var;
        Map map;
        int i12;
        l0.t0 t0Var2;
        final cf.n7 n7Var;
        int i13;
        final kg.a aVar;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(initialName, "initialName");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        kotlin.jvm.internal.m.f(onServers, "onServers");
        oVar2.X(-736668356);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.i(zVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(initialName) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.i(onClose) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.i(onServers) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(lVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.i(eVar) ? 131072 : 65536;
        }
        int i14 = i10;
        if ((i14 & 74899) == 74898 && oVar2.E()) {
            oVar2.Q();
            aVar = onClose;
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            final l0.t0 t0VarY = l0.p.y(lVar.f22541h, oVar2);
            final t1.r0 r0Var = (t1.r0) oVar2.l(t1.c1.f32543o);
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                kotlin.jvm.internal.m.f(context, "context");
                int[] iArr = cf.o7.f4494a;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                Object systemService = context.getSystemService("activity");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                long j10 = memoryInfo.totalMem / ((long) 1048576);
                int[] iArr2 = cf.o7.f4494a;
                objM = new cf.n7(cf.o7.a(j10), (int) ((j10 * ((long) 60)) / ((long) 100)));
                oVar2.i0(objM);
            }
            cf.n7 n7Var2 = (cf.n7) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var) {
                objH = nj.f(context);
                oVar2.i0(objH);
            }
            Map map2 = (Map) objH;
            oVar2.s(false);
            g4.x xVar = new g4.x(2);
            oVar2.W(-1633490746);
            boolean zI = oVar2.i(lVar) | oVar2.i(context);
            Object objM2 = oVar2.M();
            if (zI || objM2 == o0Var) {
                objM2 = new af.t2(21, lVar, context);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            final e.h hVarH = cf.l3.H(xVar, (kg.c) objM2, oVar2, 0);
            final y.v vVarA = y.y.a(oVar2);
            Integer numValueOf = Integer.valueOf(((gf.j) t0VarY.getValue()).f22489a.f3339b);
            String str = ((gf.j) t0VarY.getValue()).f22489a.f3338a;
            cf.d0 d0Var = ((gf.j) t0VarY.getValue()).f22489a.f3341d;
            String str2 = ((gf.j) t0VarY.getValue()).f22489a.f3342e;
            String str3 = ((gf.j) t0VarY.getValue()).f22489a.f3343f;
            Boolean boolValueOf = Boolean.valueOf(((gf.j) t0VarY.getValue()).f22489a.f3344g);
            u8 u8Var = ((gf.j) t0VarY.getValue()).f22490b;
            cc ccVar = ((gf.j) t0VarY.getValue()).f22496h;
            ag.c cVar = null;
            Object[] objArr = {numValueOf, str, d0Var, str2, str3, boolValueOf, u8Var, ccVar != null ? ccVar.f3397a : null};
            oVar2.W(5004770);
            boolean zG = oVar2.g(vVarA);
            Object objM3 = oVar2.M();
            if (zG || objM3 == o0Var) {
                i11 = 0;
                objM3 = new k1(vVarA, cVar, (int) (0 == true ? 1 : 0));
                oVar2.i0(objM3);
            } else {
                i11 = 0;
            }
            oVar2.s(i11);
            l0.p.i(objArr, (kg.e) objM3, oVar2);
            final l0.t0 t0VarY2 = l0.p.y(zVar.F, oVar2);
            Object[] objArr2 = new Object[i11];
            oVar2.W(1849434622);
            Object objM4 = oVar2.M();
            if (objM4 == o0Var) {
                objM4 = new com.unity3d.services.core.di.k(29);
                oVar2.i0(objM4);
            }
            oVar2.s(i11);
            final l0.t0 t0Var3 = (l0.t0) we.c.k(objArr2, null, (kg.a) objM4, oVar2, 6);
            int i15 = 0;
            Object[] objArr3 = new Object[0];
            oVar2.W(1849434622);
            Object objM5 = oVar2.M();
            if (objM5 == o0Var) {
                objM5 = new b1(i15);
                oVar2.i0(objM5);
            }
            oVar2.s(false);
            l0.t0 t0Var4 = (l0.t0) we.c.k(objArr3, null, (kg.a) objM5, oVar2, 6);
            oVar2.W(1849434622);
            Object objM6 = oVar2.M();
            if (objM6 == o0Var) {
                objM6 = l0.p.M(null, l0.o0.f26392e);
                oVar2.i0(objM6);
            }
            l0.t0 t0Var5 = (l0.t0) objM6;
            oVar2.s(false);
            cc ccVar2 = ((gf.j) t0VarY.getValue()).f22496h;
            String str4 = ccVar2 != null ? ccVar2.f3397a : null;
            oVar2.W(-1633490746);
            boolean zG2 = oVar2.g(t0Var4);
            Object objM7 = oVar2.M();
            if (zG2 || objM7 == o0Var) {
                objM7 = new kf.g0(t0Var4, t0Var5, null, 2);
                oVar2.i0(objM7);
            }
            oVar2.s(false);
            l0.p.h(str4, (kg.e) objM7, oVar2);
            oVar2.W(-1224400529);
            boolean zG3 = oVar2.g(t0VarY) | oVar2.i(map2) | oVar2.g(t0Var4) | oVar2.i(lVar) | oVar2.g(t0Var3) | ((i14 & 458752) == 131072) | oVar2.i(zVar) | ((i14 & 112) == 32);
            Object objM8 = oVar2.M();
            if (zG3 || objM8 == o0Var) {
                t0Var = t0Var5;
                map = map2;
                i12 = 0;
                t0Var2 = t0Var4;
                d1 d1Var = new d1(n7Var2, lVar, t0VarY, map, t0Var2, t0Var, t0Var3, eVar, zVar, initialName);
                n7Var = n7Var2;
                oVar2.i0(d1Var);
                objM8 = d1Var;
            } else {
                t0Var = t0Var5;
                map = map2;
                n7Var = n7Var2;
                i12 = 0;
                t0Var2 = t0Var4;
            }
            final kg.e eVar2 = (kg.e) objM8;
            oVar2.s(i12);
            Object[] objArr4 = new Object[i12];
            oVar2.W(1849434622);
            Object objM9 = oVar2.M();
            if (objM9 == o0Var) {
                i13 = 1;
                objM9 = new b1(i13);
                oVar2.i0(objM9);
            } else {
                i13 = 1;
            }
            oVar2.s(i12);
            final l0.t0 t0Var6 = (l0.t0) we.c.k(objArr4, null, (kg.a) objM9, oVar2, 6);
            final boolean z2 = (((gf.j) t0VarY.getValue()).f22490b == null && ((gf.j) t0VarY.getValue()).f22489a.f3341d == cf.d0.f3465a && ((gf.j) t0VarY.getValue()).f22489a.f3342e == null && ((gf.j) t0VarY.getValue()).f22489a.f3343f == null) ? i12 : i13;
            final Map map3 = map;
            aVar = onClose;
            final l0.t0 t0Var7 = t0Var;
            final l0.t0 t0Var8 = t0Var2;
            oVar2 = oVar;
            qf.a1.b(aVar, t0.f.b(oVar2, 539862308, new kg.e() { // from class: lf.i1
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    l0.o oVar3 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                        oVar3.Q();
                    } else {
                        x.a0 a0Var = new x.a0();
                        l0.t0 t0Var9 = t0VarY;
                        gf.l lVar2 = lVar;
                        j0.v4.b(null, t0.f.b(oVar3, -1466510624, new af.x0(15, t0Var9, lVar2, aVar)), null, null, null, 0, 0L, 0L, a0Var, t0.f.b(oVar3, 485656821, new j1(t0Var6, lVar2, t0Var9, vVarA, t0VarY2, r0Var, zVar, onServers, z2, map3, t0Var8, eVar2, t0Var3, hVarH, eVar, initialName, n7Var, t0Var7)), oVar3, 805306416, 253);
                    }
                    return vf.r.f34459a;
                }
            }), oVar2, ((i14 >> 6) & 14) | 48);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.p(zVar, initialName, aVar, onServers, lVar, eVar, i4);
        }
    }

    public static String T0(String str, List servers) {
        String str2;
        kotlin.jvm.internal.m.f(servers, "servers");
        String strM0 = sg.k.M0('/', str, str);
        String string = sg.k.V0(sg.k.M0('\\', strM0, strM0)).toString();
        if (string == null) {
            string = "";
        }
        if (sg.r.P(string, ".jar", true)) {
            string = sg.k.h0(4, string);
        }
        if (sg.r.P(string, ".zip", true)) {
            string = sg.k.h0(4, string);
        }
        if (sg.r.P(string, ".mrpack", true)) {
            string = sg.k.h0(7, string);
        }
        String input = sg.k.W0(string, ' ', '.', '-', '_');
        Pattern patternCompile = Pattern.compile("\\s*\\(\\d+\\)$");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("[-_\\s]+[0-9a-fA-F]{12,}$");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("[-_\\s]+\\d{7,}$");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
        String strW0 = sg.k.W0(strReplaceAll3, ' ', '.', '-', '_');
        String input2 = sg.k.V0(strW0).toString();
        Pattern patternCompile4 = Pattern.compile("(?i)^paper[-_\\s]+([0-9]+(?:\\.[0-9]+)*)(?:[-_\\s]+\\d+)$");
        kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
        kotlin.jvm.internal.m.f(input2, "input");
        Matcher matcher = patternCompile4.matcher(input2);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        String strB = null;
        sg.g gVar = !matcher.matches() ? null : new sg.g(matcher, input2);
        String str3 = gVar != null ? (String) wf.m.n0(1, gVar.a()) : null;
        if (str3 == null || sg.k.s0(str3)) {
            Pattern patternCompile5 = Pattern.compile("(?i)^purpur[-_\\s]+([0-9]+(?:\\.[0-9]+)*)(?:[-_\\s]+\\d+)$");
            kotlin.jvm.internal.m.e(patternCompile5, "compile(...)");
            Matcher matcher2 = patternCompile5.matcher(input2);
            kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
            sg.g gVar2 = !matcher2.matches() ? null : new sg.g(matcher2, input2);
            String str4 = gVar2 != null ? (String) wf.m.n0(1, gVar2.a()) : null;
            if (str4 == null || sg.k.s0(str4)) {
                Pattern patternCompile6 = Pattern.compile("(?i)^vanilla[-_\\s]+([0-9]+(?:\\.[0-9]+)*(?:[-_\\s]pre\\d+|[-_\\s]rc\\d+)?)$");
                kotlin.jvm.internal.m.e(patternCompile6, "compile(...)");
                Matcher matcher3 = patternCompile6.matcher(input2);
                kotlin.jvm.internal.m.e(matcher3, "matcher(...)");
                sg.g gVar3 = !matcher3.matches() ? null : new sg.g(matcher3, input2);
                String strU = (gVar3 == null || (str2 = (String) wf.m.n0(1, gVar3.a())) == null) ? null : sg.r.U(sg.r.U(str2, '_', '-'), ' ', '-');
                if (strU != null && !sg.k.s0(strU)) {
                    strB = qf.c.b(new Object[]{strU}, R.string.t_d643db2583, "Vanilla %1$s");
                }
            } else {
                strB = qf.c.b(new Object[]{str4}, R.string.t_744a8500e2, "Purpur %1$s");
            }
        } else {
            strB = qf.c.b(new Object[]{str3}, R.string.t_ee40aaae52, "Paper %1$s");
        }
        if (strB != null) {
            strW0 = strB;
        } else if (sg.k.s0(strW0)) {
            strW0 = qf.c.f(R.string.t_3de01f995d, "Minecraft Server");
        }
        String strT0 = sg.k.T0(48, strW0);
        return sg.k.s0(strT0) ? qf.c.f(R.string.t_3de01f995d, "Minecraft Server") : strT0;
    }

    public static final boolean U(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static String U0(long j10, long j11) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        kotlin.jvm.internal.m.e(zoneIdSystemDefault, "systemDefault(...)");
        if (j10 <= 0) {
            return "--";
        }
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j10).atZone(zoneIdSystemDefault);
        LocalDate localDate = Instant.ofEpochMilli(j11).atZone(zoneIdSystemDefault).toLocalDate();
        String str = zonedDateTimeAtZone.toLocalTime().format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT).withLocale(Locale.getDefault()));
        LocalDate localDate2 = zonedDateTimeAtZone.toLocalDate();
        if (kotlin.jvm.internal.m.a(localDate2, localDate)) {
            return qf.c.b(new Object[]{str}, R.string.sst_today, "today %1$s");
        }
        if (kotlin.jvm.internal.m.a(localDate2, localDate.minusDays(1L))) {
            return qf.c.b(new Object[]{str}, R.string.sst_yesterday, "yesterday %1$s");
        }
        return zonedDateTimeAtZone.toLocalDate().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault())) + ' ' + str;
    }

    public static final x8 V(Map map, cc ccVar) {
        List list;
        Object next;
        String str;
        Long lC0;
        if (ccVar != null && (list = ccVar.f3402f) != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((qj) next).f4717a != u8.f4991a);
            qj qjVar = (qj) next;
            if (qjVar != null && (str = qjVar.f4718b) != null && (lC0 = sg.r.c0(str)) != null) {
                return (x8) map.get(Long.valueOf(lC0.longValue()));
            }
        }
        return null;
    }

    public static final void W(cc ccVar, cf.m7 m7Var, kg.a onClick, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar.X(1659182513);
        int i10 = i4 | (oVar.i(ccVar) ? 4 : 2) | (oVar.g(m7Var) ? 32 : 16) | (oVar.i(onClick) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.t1.b(onClick, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, t0.f.b(oVar, 440122268, new af.t0(5, ccVar, m7Var)), oVar, ((i10 >> 6) & 14) | 100663344, 252);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(ccVar, m7Var, onClick, i4, 14);
        }
    }

    public static final void X(final dc dcVar, final boolean z2, final boolean z8, final boolean z10, final boolean z11, final kg.a onPick, l0.o oVar, final int i4) throws Throwable {
        kotlin.jvm.internal.m.f(onPick, "onPick");
        oVar.X(-1809669121);
        int i10 = i4 | (oVar.i(dcVar) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.h(z10) ? 2048 : 1024) | (oVar.h(z11) ? 16384 : 8192) | (oVar.i(onPick) ? 131072 : 65536);
        if ((74899 & i10) == 74898 && oVar.E()) {
            oVar.Q();
        } else {
            j0.t1.n(onPick, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, t0.f.b(oVar, -1972672906, new kg.f() { // from class: lf.e1
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    x.t OutlinedCard = (x.t) obj;
                    l0.o oVar2 = (l0.o) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(OutlinedCard, "$this$OutlinedCard");
                    if ((iIntValue & 17) == 16 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                        x0.f fVar = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
                        oVar2.W(-1323940314);
                        int i11 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarJ);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        s1.h hVar = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar, oVar2);
                        s1.h hVar2 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar2, oVar2);
                        s1.h hVar3 = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                            l.c.r(i11, oVar2, i11, hVar3);
                        }
                        l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                        boolean z12 = z2;
                        kg.a aVar = onPick;
                        boolean z13 = z8;
                        of.f0.k(z12, aVar, null, z13, null, null, oVar2, 0, 52);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        q1.h0 h0VarA2 = x.s.a(x8.b.e(4, oVar2, -483455358), x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        int i12 = oVar2.P;
                        l0.e1 e1VarO2 = oVar2.o();
                        t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar2);
                        l0.p.V(e1VarO2, hVar2, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                            l.c.r(i12, oVar2, i12, hVar3);
                        }
                        l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                        dc dcVar2 = dcVar;
                        j0.a7.b(dcVar2.f3522c, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                        j0.a7.b(wf.m.s0(dcVar2.f3524e, null, null, null, null, 63) + " · " + wf.m.s0(dcVar2.f3525f, null, null, null, null, 63), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, 0, 0, 65534);
                        l0.o oVar3 = oVar2;
                        if (dcVar2.f3520a.f4717a != u8.f4991a) {
                            oVar3.W(1719111395);
                            t3.b(dcVar2.f3529k ? wd.f5199b : wd.f5201d, null, null, null, oVar3, 0, 14);
                        } else {
                            oVar3.W(1752986962);
                        }
                        oVar3.s(false);
                        if (z10) {
                            oVar3.W(1719116899);
                            x.H0(null, oVar3, 0);
                        } else {
                            oVar3.W(1753034578);
                        }
                        oVar3.s(false);
                        l.c.w(oVar3, false, true, false, false);
                        if (z11) {
                            oVar3.W(-2129895427);
                            of.f0.o(aVar, null, z13, null, null, null, null, q.Z, oVar3, 805306368, 506);
                            oVar3 = oVar3;
                        } else {
                            oVar3.W(-1602092152);
                        }
                        oVar3.s(false);
                        l.c.w(oVar3, false, true, false, false);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, ((i10 >> 15) & 14) | 100663344);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, z8, z10, z11, onPick, i4) { // from class: lf.f1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f26907b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f26908c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f26909d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f26910e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ kg.a f26911f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    x.X(this.f26906a, this.f26907b, this.f26908c, this.f26909d, this.f26910e, this.f26911f, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void Y(final File file, final xe.i iVar, final boolean z2, final kg.a onStart, l0.o oVar, final int i4) throws Throwable {
        l0.t0 t0Var;
        l0.t0 t0Var2;
        int i10;
        zg.d dVar;
        l0.o0 o0Var;
        byte b10;
        boolean z8;
        final File serverDir = file;
        final xe.i state = iVar;
        l0.o oVar2 = oVar;
        l0.o0 o0Var2 = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(onStart, "onStart");
        oVar2.X(1422358928);
        int i11 = i4 | (oVar2.i(serverDir) ? 4 : 2) | (oVar2.e(state.ordinal()) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128) | (oVar2.i(onStart) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var3 = l0.k.f26310a;
            boolean z10 = false;
            if (objM == o0Var3) {
                objM = l0.p.K(0);
                oVar2.i0(objM);
            }
            l0.x0 x0Var = (l0.x0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var3) {
                objH = l0.p.M(wf.t.f35060a, o0Var2);
                oVar2.i0(objH);
            }
            l0.t0 t0Var3 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH2 == o0Var3) {
                objH2 = l0.p.M(null, o0Var2);
                oVar2.i0(objH2);
            }
            l0.t0 t0Var4 = (l0.t0) objH2;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var3) {
                objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar2 = ((l0.w) objM2).f26446a;
            oVar2.s(false);
            Integer numValueOf = Integer.valueOf(x0Var.h());
            byte b11 = -1224400529;
            oVar2.W(-1224400529);
            boolean z11 = true;
            boolean zI = oVar2.i(serverDir) | ((i11 & 112) == 32);
            Object objM3 = oVar2.M();
            if (zI || objM3 == o0Var3) {
                t0Var = t0Var3;
                gf.h2 h2Var = new gf.h2(state, serverDir, t0Var, t0Var4, (ag.c) null);
                state = state;
                serverDir = serverDir;
                t0Var2 = t0Var4;
                oVar2.i0(h2Var);
                objM3 = h2Var;
            } else {
                t0Var2 = t0Var4;
                t0Var = t0Var3;
            }
            oVar2.s(false);
            l0.p.f(serverDir, state, numValueOf, (kg.e) objM3, oVar2);
            if (((List) t0Var.getValue()).isEmpty() && ((vf.g) t0Var2.getValue()) == null) {
                l0.i1 i1VarW = oVar2.w();
                if (i1VarW != null) {
                    final int i12 = 0;
                    i1VarW.f26296d = new kg.e(serverDir, state, z2, onStart, i4, i12) { // from class: lf.m1

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f27183a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ File f27184b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ xe.i f27185c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ boolean f27186d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ kg.a f27187e;

                        {
                            this.f27183a = i12;
                        }

                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            switch (this.f27183a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iX = l0.p.X(1);
                                    x.Y(this.f27184b, this.f27185c, this.f27186d, this.f27187e, (l0.o) obj, iX);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iX2 = l0.p.X(1);
                                    x.Y(this.f27184b, this.f27185c, this.f27186d, this.f27187e, (l0.o) obj, iX2);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    return;
                }
                return;
            }
            oVar2.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar2 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar2);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            oVar2.W(-701873865);
            for (cf.f6 f6Var : (List) t0Var.getValue()) {
                int i14 = i11;
                l0.o0 o0Var4 = o0Var3;
                zg.d dVar3 = dVar2;
                j0.a7.b(qf.c.b(new Object[]{hj.e(f6Var)}, R.string.rp_title, "McHost repaired: %1$s"), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                if (!f6Var.a() || iVar == xe.i.f35982c || iVar == xe.i.f35981b) {
                    i10 = i14;
                    dVar = dVar3;
                    o0Var = o0Var4;
                    b10 = -1224400529;
                    z8 = false;
                    oVar2.W(153119075);
                    oVar2.s(false);
                } else {
                    oVar2.W(-2073278717);
                    b10 = -1224400529;
                    oVar2.W(-1224400529);
                    dVar = dVar3;
                    boolean zI2 = oVar2.i(dVar) | oVar2.i(file) | oVar2.g(f6Var);
                    Object objM4 = oVar2.M();
                    o0Var = o0Var4;
                    if (zI2 || objM4 == o0Var) {
                        af.j0 j0Var = new af.j0(dVar, file, f6Var, x0Var, 9);
                        oVar2.i0(j0Var);
                        objM4 = j0Var;
                    }
                    z8 = false;
                    oVar2.s(false);
                    i10 = i14;
                    j0.t1.q((kg.a) objM4, null, z2, null, null, null, null, q.h0, oVar2, (i10 & 896) | 805306368, 506);
                    oVar2.s(false);
                }
                o0Var3 = o0Var;
                i11 = i10;
                dVar2 = dVar;
                z11 = true;
                b11 = b10;
                z10 = z8;
            }
            boolean z12 = z10;
            zg.d dVar4 = dVar2;
            int i15 = i11;
            l0.o0 o0Var5 = o0Var3;
            oVar2.s(z12);
            vf.g gVar = (vf.g) t0Var2.getValue();
            if (gVar == null) {
                oVar2.W(-282693164);
                oVar2.s(z12);
            } else {
                oVar2.W(-282693163);
                String str = (String) gVar.f34446b;
                j0.a7.b(qf.c.b(new Object[]{str}, R.string.rp_hint_suspect, "The server crashed because of the mod %1$s."), null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.W(-1224400529);
                boolean zI3 = oVar2.i(dVar4) | oVar2.i(file) | ((i15 & 7168) == 2048);
                Object objM5 = oVar2.M();
                if (zI3 || objM5 == o0Var5) {
                    af.j0 j0Var2 = new af.j0(dVar4, onStart, file, x0Var, 10);
                    oVar2.i0(j0Var2);
                    objM5 = j0Var2;
                }
                z12 = false;
                oVar2.s(false);
                j0.t1.q((kg.a) objM5, null, z2, null, null, null, null, t0.f.b(oVar2, -366656788, new ef.k0(str, 8)), oVar2, (i15 & 896) | 805306368, 506);
                oVar2.s(false);
            }
            l.c.w(oVar2, z12, true, z12, z12);
        }
        l0.i1 i1VarW2 = oVar2.w();
        if (i1VarW2 != null) {
            final int i16 = 1;
            i1VarW2.f26296d = new kg.e(file, iVar, z2, onStart, i4, i16) { // from class: lf.m1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f27183a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ File f27184b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ xe.i f27185c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f27186d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.a f27187e;

                {
                    this.f27183a = i16;
                }

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    switch (this.f27183a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iX = l0.p.X(1);
                            x.Y(this.f27184b, this.f27185c, this.f27186d, this.f27187e, (l0.o) obj, iX);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iX2 = l0.p.X(1);
                            x.Y(this.f27184b, this.f27185c, this.f27186d, this.f27187e, (l0.o) obj, iX2);
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:136:0x0170  */
    /* JADX WARN: Code duplicated, block: B:145:0x0183  */
    /* JADX WARN: Code duplicated, block: B:219:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x016a, code lost:
    
        if (r7 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01bc, code lost:
    
        if (r7 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01db, code lost:
    
        if (r7 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x01fa, code lost:
    
        if (r7 == null) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008a, code lost:
    
        if (r7 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b4, code lost:
    
        if (r7 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00dc, code lost:
    
        if (r7 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0104, code lost:
    
        if (r7 == null) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Z(cf.m7 r19, x0.o r20, l0.o r21, int r22) {
        /*
            Method dump skipped, instruction units count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x.Z(cf.m7, x0.o, l0.o, int):void");
    }

    public static final void a(int i4, l0.o oVar) {
        l0.i1 i1VarW;
        v vVar;
        oVar.X(881865857);
        if (i4 != 0 || !oVar.E()) {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = context.getSharedPreferences("mchost_hints", 0);
                oVar.i0(objM);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj) {
                objH = l0.p.M(Boolean.valueOf(sharedPreferences.getBoolean("battery_hint_closed", false)), l0.o0.f26392e);
                oVar.i0(objH);
            }
            l0.t0 t0Var = (l0.t0) objH;
            oVar.s(false);
            boolean zF = x6.F(oVar);
            if (((Boolean) t0Var.getValue()).booleanValue() || !zF) {
                i1VarW = oVar.w();
                if (i1VarW == null) {
                    return;
                } else {
                    vVar = new v(i4, 26);
                }
            } else {
                oVar.W(5004770);
                boolean zI = oVar.i(context);
                Object objM2 = oVar.M();
                if (zI || objM2 == obj) {
                    objM2 = new com.unity3d.services.core.di.l(context, 11);
                    oVar.i0(objM2);
                }
                kg.a aVar = (kg.a) objM2;
                oVar.s(false);
                oVar.W(-1633490746);
                boolean zI2 = oVar.i(sharedPreferences);
                Object objM3 = oVar.M();
                if (zI2 || objM3 == obj) {
                    objM3 = new hf.h(sharedPreferences, t0Var, 1);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                x6.b(aVar, (kg.a) objM3, null, oVar, 0);
            }
            i1VarW.f26296d = vVar;
        }
        oVar.Q();
        i1VarW = oVar.w();
        if (i1VarW != null) {
            vVar = new v(i4, 27);
            i1VarW.f26296d = vVar;
        }
    }

    public static final void a0(String str, l0.o oVar, int i4) throws Throwable {
        oVar.X(-1954011394);
        if ((((oVar.g(str) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, -539880103, new af.g0(str, 24)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(str, i4, 25);
        }
    }

    public static final void b(df.b bVar, kg.c cVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(1187386343);
        if ((((oVar.g(bVar) ? 4 : 2) | i4 | (oVar.i(cVar) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, -46055038, new h4(cVar, bVar)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new h4(i4, bVar, cVar);
        }
    }

    public static final void b0(boolean z2, kg.a aVar, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        oVar2.X(-637609787);
        int i10 = (oVar2.h(z2) ? 4 : 2) | i4 | (oVar2.i(aVar) ? 32 : 16);
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(oVar) ? 256 : 128;
        }
        int i11 = i10;
        if ((i11 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            long j10 = of.k.f28748z;
            of.f0.j(aVar, androidx.compose.foundation.layout.c.g(oVar, 46), !z2, of.h0.a(12), j0.n0.e(0L, j10, oVar2, 13), pj.b((float) 1.5d, d1.u.c(0.65f, j10)), null, null, t0.f.b(oVar2, -1559084233, new bf.u2(5, z2)), oVar2, ((i11 >> 3) & 14) | 806879232, 416);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d5(z2, aVar, oVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:147:0x0307  */
    /* JADX WARN: Code duplicated, block: B:162:0x032e  */
    /* JADX WARN: Code duplicated, block: B:177:0x034f  */
    /* JADX WARN: Code duplicated, block: B:206:0x040f  */
    /* JADX WARN: Code duplicated, block: B:299:0x0725  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public static final void c(final xe.g config, final boolean z2, final boolean z8, final kg.a aVar, j jVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        int i11;
        final j jVar2;
        Object objM;
        Object gVar;
        l0.x0 x0Var;
        int i12;
        ?? r14;
        xe.g gVar2;
        l0.t0 t0Var;
        l0.t0 t0Var2;
        String strB;
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        String str;
        l0.t0 t0Var3;
        Object objI6;
        float f10;
        l0.o0 o0Var;
        boolean z10;
        final j jVar3;
        l0.t0 t0Var4;
        j jVar4;
        boolean z11;
        l0.i1 i1VarW;
        kg.e eVar;
        String str2;
        Object objI7;
        Object objI8;
        l0.o oVar2 = oVar;
        x0.f fVar = x0.b.F;
        x0.l lVar = x0.l.f35300a;
        l0.o0 o0Var2 = l0.o0.f26392e;
        l0.o0 o0Var3 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(config, "config");
        oVar2.X(-2005137408);
        int i13 = i4 | (oVar2.g(config) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.h(z8) ? 256 : 128) | (oVar2.i(aVar) ? 2048 : 1024) | 8192;
        if ((i13 & 9363) != 9362 || !oVar2.E()) {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                String str3 = "bedrock-card-" + config.f35954a;
                oVar2.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar2);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar2);
                oVar2.W(1729797275);
                i10 = 4;
                androidx.lifecycle.z0 z0VarA = cf.a5.A(j.class, h1VarA, str3, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar2);
                oVar2.s(false);
                oVar2.s(false);
                i11 = i13 & (-57345);
                jVar2 = (j) z0VarA;
            } else {
                oVar2.Q();
                i11 = i13 & (-57345);
                jVar2 = jVar;
                i10 = 4;
            }
            int i14 = i11;
            oVar2.t();
            if (config.f35958e != xe.k.f35995a) {
                i1VarW = oVar2.w();
                if (i1VarW == null) {
                    return;
                }
                final int i15 = 1;
                eVar = new kg.e(config, z2, z8, aVar, jVar2, i4, i15) { // from class: lf.d

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f26811a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ xe.g f26812b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ boolean f26813c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f26814d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ kg.a f26815e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ j f26816f;

                    {
                        this.f26811a = i15;
                    }

                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        switch (this.f26811a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iX = l0.p.X(1);
                                x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iX2 = l0.p.X(1);
                                x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iX3 = l0.p.X(1);
                                x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX3);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                final j jVar5 = jVar2;
                String str4 = config.f35954a;
                oVar2.W(-1633490746);
                int i16 = i14 & 14;
                boolean zI = oVar2.i(jVar5) | (i16 == i10);
                Object objM2 = oVar2.M();
                ag.c cVar = null;
                if (zI || objM2 == o0Var3) {
                    objM2 = new f(jVar5, config, cVar, 0);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                l0.p.h(str4, (kg.e) objM2, oVar2);
                l0.t0 t0VarY = l0.p.y(jVar5.f27059e, oVar2);
                String str5 = config.f35954a;
                oVar2.W(5004770);
                boolean zG = oVar2.g(str5);
                Object objM3 = oVar2.M();
                if (zG || objM3 == o0Var3) {
                    objM3 = l0.p.M(null, o0Var2);
                    oVar2.i0(objM3);
                }
                l0.t0 t0Var5 = (l0.t0) objM3;
                oVar2.s(false);
                String str6 = config.f35954a;
                oVar2.W(5004770);
                boolean zG2 = oVar2.g(str6);
                Object objM4 = oVar2.M();
                if (zG2 || objM4 == o0Var3) {
                    objM4 = l0.p.K(0);
                    oVar2.i0(objM4);
                }
                l0.x0 x0Var2 = (l0.x0) objM4;
                oVar2.s(false);
                String str7 = config.f35954a;
                oVar2.W(5004770);
                boolean zG3 = oVar2.g(str7);
                Object objM5 = oVar2.M();
                if (zG3 || objM5 == o0Var3) {
                    objM = l0.p.M(null, o0Var2);
                    oVar2.i0(objM);
                } else {
                    objM = objM5;
                }
                final l0.t0 t0Var6 = (l0.t0) objM;
                oVar2.s(false);
                boolean z12 = x0Var2.h() != 0;
                Object[] objArr = {Integer.valueOf(x0Var2.h()), Boolean.valueOf(z8), Boolean.valueOf(((h) t0VarY.getValue()).f26982c), Boolean.valueOf(((h) t0VarY.getValue()).f26981b), ((h) t0VarY.getValue()).f26984e};
                oVar2.W(-1224400529);
                int i17 = (i14 & 896) ^ 384;
                boolean zG4 = oVar2.g(t0Var5) | oVar2.g(x0Var2) | ((i17 > 256 && oVar2.h(z8)) || (i14 & 384) == 256) | oVar2.i(jVar5) | (i16 == 4) | oVar2.g(t0VarY) | ((i14 & 7168) == 2048);
                Object objM6 = oVar2.M();
                if (zG4 || objM6 == o0Var3) {
                    x0Var = x0Var2;
                    i12 = i16;
                    r14 = 1;
                    gVar = new g(z8, jVar5, config, aVar, t0Var5, x0Var, t0VarY, (ag.c) null);
                    gVar2 = config;
                    t0Var = t0Var5;
                    t0Var2 = t0VarY;
                    oVar2.i0(gVar);
                } else {
                    gVar = objM6;
                    t0Var2 = t0VarY;
                    i12 = i16;
                    t0Var = t0Var5;
                    x0Var = x0Var2;
                    r14 = 1;
                    gVar2 = config;
                }
                oVar2.s(false);
                l0.p.i(objArr, (kg.e) gVar, oVar2);
                df.b bVar = (df.b) l0.p.y(jVar5.f27056b, oVar2).getValue();
                df.b bVar2 = (bVar == null || !kotlin.jvm.internal.m.a(bVar.f19755a, gVar2.f35954a)) ? null : bVar;
                boolean zA = kotlin.jvm.internal.m.a((String) l0.p.y(jVar5.f27057c, oVar2).getValue(), gVar2.f35954a);
                if (((h) t0Var2.getValue()).f26982c) {
                    strB = ((h) t0Var2.getValue()).f26983d;
                    if (strB == null) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI8 = context.getString(R.string.rd_br_working);
                            } catch (Throwable th2) {
                                objI8 = cf.n5.i(th2);
                            }
                            if (objI8 instanceof vf.h) {
                                objI8 = null;
                            }
                            strB = (String) objI8;
                            if (strB == null) {
                                strB = "Working…";
                            }
                        } else {
                            strB = "Working…";
                        }
                    }
                } else if (((h) t0Var2.getValue()).f26986g) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI4 = context2.getString(R.string.rd_br_downloaded);
                        } catch (Throwable th3) {
                            objI4 = cf.n5.i(th3);
                        }
                        if (objI4 instanceof vf.h) {
                            objI4 = null;
                        }
                        strB = (String) objI4;
                        if (strB == null) {
                            strB = "Bedrock is downloaded. It turns on at the next server start.";
                        }
                    } else {
                        strB = "Bedrock is downloaded. It turns on at the next server start.";
                    }
                } else if (((h) t0Var2.getValue()).f26985f) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.rd_br_downloading);
                        } catch (Throwable th4) {
                            objI3 = cf.n5.i(th4);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        strB = (String) objI3;
                        if (strB == null) {
                            strB = "Bedrock is downloading. It turns on at the first server start after the download finishes.";
                        }
                    } else {
                        strB = "Bedrock is downloading. It turns on at the first server start after the download finishes.";
                    }
                } else if (!((h) t0Var2.getValue()).f26981b) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI2 = context4.getString(R.string.bed109_card_off);
                        } catch (Throwable th5) {
                            objI2 = cf.n5.i(th5);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        strB = (String) objI2;
                        if (strB == null) {
                            strB = "Tap to let friends on Minecraft Bedrock (phone, tablet, Windows) join.";
                        }
                    } else {
                        strB = "Tap to let friends on Minecraft Bedrock (phone, tablet, Windows) join.";
                    }
                } else if (z12 && z2) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI = context5.getString(R.string.bc_restart);
                        } catch (Throwable th6) {
                            objI = cf.n5.i(th6);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        strB = (String) objI;
                        if (strB == null) {
                            strB = "Restart the server to turn Bedrock on.";
                        }
                    } else {
                        strB = "Restart the server to turn Bedrock on.";
                    }
                } else if (bVar2 != null) {
                    strB = qf.c.b(new Object[]{bVar2.f19756b, Integer.valueOf(bVar2.f19757c)}, R.string.rd_br_internet, "Over the internet: address %1$s, port %2$d.");
                } else {
                    strB = qf.c.b(new Object[]{19132}, R.string.bed109_on_port, "On. On the same Wi-Fi, the Bedrock port is %1$d.") + ' ' + qf.c.f(R.string.rd_br_internet_later, "Over the internet: while the server runs with its public address, the Bedrock address and port show on the server card.");
                }
                String str8 = strB;
                oVar2.W(1849434622);
                Object objM7 = oVar2.M();
                if (objM7 == o0Var3) {
                    objM7 = l0.p.M(Boolean.FALSE, o0Var2);
                    oVar2.i0(objM7);
                }
                l0.t0 t0Var7 = (l0.t0) objM7;
                oVar2.s(false);
                if (z2 && x0Var.h() == 0) {
                    oVar2.W(-640137673);
                    if (((h) t0Var2.getValue()).f26981b && !((h) t0Var2.getValue()).f26985f && bVar2 == null && zA) {
                        oVar2.W(1503380190);
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI7 = context6.getString(R.string.bed109_ad_wait);
                            } catch (Throwable th7) {
                                objI7 = cf.n5.i(th7);
                            }
                            if (objI7 instanceof vf.h) {
                                objI7 = null;
                            }
                            str2 = (String) objI7;
                            if (str2 == null) {
                                str2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                            }
                        } else {
                            str2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                        }
                        jVar4 = jVar5;
                        of.l.f(str2, rc.q(), 0L, 0L, androidx.compose.foundation.layout.a.l(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, r14), null, oVar, 24576, 44);
                        oVar2 = oVar;
                        oVar2.s(false);
                        z11 = false;
                    } else {
                        jVar4 = jVar5;
                        if (((h) t0Var2.getValue()).f26981b && !((h) t0Var2.getValue()).f26985f && bVar2 == null) {
                            oVar2.W(1503388917);
                            x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, r14);
                            oVar2.W(693286680);
                            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
                            oVar2.W(-1323940314);
                            int i18 = oVar2.P;
                            l0.e1 e1VarO = oVar2.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar = s1.j.f31843b;
                            t0.a aVarH = q1.v0.h(oVarL);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(iVar);
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                            s1.h hVar = s1.j.f31848g;
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i18))) {
                                l.c.r(i18, oVar2, i18, hVar);
                            }
                            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                            l0.i2 i2Var = j0.d7.f24060a;
                            a2.b0 b0Var = ((j0.c7) oVar2.l(i2Var)).f24015i;
                            long j10 = of.k.f28742t;
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            j0.a7.b("Bedrock", new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, r14), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 390, 0, 65528);
                            j0.a7.b(qf.c.b(new Object[]{19132}, R.string.card_port_value, "Port: %1$d"), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24015i, oVar, 384, 0, 65530);
                            oVar2 = oVar;
                            z11 = false;
                            l.c.w(oVar2, false, true, false, false);
                            oVar2.s(false);
                        } else {
                            z11 = false;
                            oVar2.W(-639133118);
                            oVar2.s(false);
                        }
                    }
                    oVar2.s(z11);
                    i1VarW = oVar2.w();
                    if (i1VarW == null) {
                        return;
                    }
                    final int i19 = 2;
                    final j jVar6 = jVar4;
                    eVar = new kg.e(config, z2, z8, aVar, jVar6, i4, i19) { // from class: lf.d

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f26811a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ xe.g f26812b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f26813c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ boolean f26814d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ kg.a f26815e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ j f26816f;

                        {
                            this.f26811a = i19;
                        }

                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            switch (this.f26811a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iX = l0.p.X(1);
                                    x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iX2 = l0.p.X(1);
                                    x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iX3 = l0.p.X(1);
                                    x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj, iX3);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                } else {
                    oVar2.W(-639112286);
                    oVar2.s(false);
                    x0.o oVarL2 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, r14 == true ? 1 : 0);
                    oVar2.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar2);
                    oVar2.W(-1323940314);
                    int i20 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarL2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i20))) {
                        l.c.r(i20, oVar2, i20, hVar2);
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    a2.b0 b0Var2 = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                    long j11 = of.k.f28742t;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    final l0.x0 x0Var3 = x0Var;
                    j0.a7.b("Bedrock", new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar, 390, 0, 65528);
                    oVar2 = oVar;
                    Boolean bool = (Boolean) t0Var.getValue();
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : ((h) t0Var2.getValue()).f26981b;
                    oVar2.W(-1224400529);
                    boolean zI2 = oVar2.i(jVar5) | ((i17 > 256 && oVar2.h(z8)) || (i14 & 384) == 256) | (i12 == 4) | oVar2.g(x0Var3) | oVar2.g(t0Var6);
                    Object objM8 = oVar2.M();
                    if (zI2 || objM8 == o0Var3) {
                        kg.c cVar2 = new kg.c() { // from class: lf.e
                            @Override // kg.c
                            public final Object invoke(Object obj) {
                                Boolean bool2 = (Boolean) obj;
                                boolean zBooleanValue2 = bool2.booleanValue();
                                if (z8) {
                                    jVar5.b(config.f35954a, zBooleanValue2);
                                } else if (x0Var3.h() == 0) {
                                    t0Var6.setValue(bool2);
                                }
                                return vf.r.f34459a;
                            }
                        };
                        oVar2.i0(cVar2);
                        objM8 = cVar2;
                    }
                    kg.c cVar3 = (kg.c) objM8;
                    oVar2.s(false);
                    g6.c(zBooleanValue, cVar3, !((h) t0Var2.getValue()).f26982c && x0Var3.h() == 0, null, oVar2, 0, 8);
                    x0.o oVarL3 = androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.n(lVar, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), 48);
                    Context context7 = qf.c.f30553c;
                    String str9 = "Players on Bedrock (phone, tablet, Windows)";
                    if (context7 != null) {
                        try {
                            objI5 = context7.getString(R.string.bed109_title);
                        } catch (Throwable th8) {
                            objI5 = cf.n5.i(th8);
                        }
                        boolean z13 = objI5 instanceof vf.h;
                        Object obj = objI5;
                        if (z13) {
                            obj = null;
                        }
                        String str10 = (String) obj;
                        if (str10 == null) {
                            str = "Players on Bedrock (phone, tablet, Windows)";
                        } else {
                            str = str10;
                        }
                    } else {
                        str = "Players on Bedrock (phone, tablet, Windows)";
                    }
                    oVar2.W(5004770);
                    Object objM9 = oVar2.M();
                    if (objM9 == o0Var3) {
                        t0Var3 = t0Var7;
                        objM9 = new c(t0Var3, 2);
                        oVar2.i0(objM9);
                    } else {
                        t0Var3 = t0Var7;
                    }
                    oVar2.s(false);
                    l0.t0 t0Var8 = t0Var3;
                    x0.o oVarF = androidx.compose.foundation.a.f(oVarL3, false, str, null, (kg.a) objM9, 5);
                    x0.g gVar3 = x0.b.f35287d;
                    oVar2.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar3, false, oVar2);
                    oVar2.W(-1323940314);
                    int i21 = oVar2.P;
                    l0.e1 e1VarO3 = oVar2.o();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarF);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i21))) {
                        l.c.r(i21, oVar2, i21, hVar3);
                    }
                    aVarH3.invoke(new l0.r1(oVar2), oVar2, 0);
                    oVar2.W(2058660585);
                    h1.f fVarM = ii.m();
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI6 = context8.getString(R.string.bed109_title);
                        } catch (Throwable th9) {
                            objI6 = cf.n5.i(th9);
                        }
                        Object obj2 = objI6;
                        boolean z14 = obj2 instanceof vf.h;
                        Object obj3 = obj2;
                        if (z14) {
                            obj3 = null;
                        }
                        String str11 = (String) obj3;
                        if (str11 != null) {
                            str9 = str11;
                        }
                    }
                    float f11 = 22;
                    of.f0.g(fVarM, str9, androidx.compose.foundation.layout.c.l(lVar, f11), of.k.f28743u, oVar2, 3456, 0);
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                    Boolean bool2 = (Boolean) r5.getValue();
                    if (bool2 == null) {
                        oVar2.W(-637720480);
                        oVar2.s(false);
                        f10 = f11;
                        o0Var = o0Var3;
                        z10 = false;
                    } else {
                        oVar2.W(-637720479);
                        boolean zBooleanValue2 = bool2.booleanValue();
                        long j12 = of.k.f28725b;
                        d1.m0 m0VarA = of.h0.a(f11);
                        oVar2.W(5004770);
                        boolean zG5 = oVar2.g(r5);
                        Object objM10 = oVar2.M();
                        if (zG5 || objM10 == o0Var3) {
                            objM10 = new c(r5, 3);
                            oVar2.i0(objM10);
                        }
                        oVar2.s(false);
                        f10 = f11;
                        o0Var = o0Var3;
                        j0.w.a((kg.a) objM10, t0.f.b(oVar2, 29108517, new af.g3(aVar, t0Var6, t0Var, x0Var3, zBooleanValue2)), null, t0.f.b(oVar2, -1245815129, new af.j2(t0Var6, 13)), null, q.f27352c, q.f27356d, m0VarA, j12, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
                        oVar2 = oVar;
                        z10 = false;
                        oVar2.s(false);
                    }
                    if (((Boolean) t0Var8.getValue()).booleanValue()) {
                        oVar2.W(-636969256);
                        long j13 = of.k.f28725b;
                        d1.m0 m0VarA2 = of.h0.a(f10);
                        oVar2.W(5004770);
                        Object objM11 = oVar2.M();
                        if (objM11 == o0Var) {
                            t0Var4 = t0Var8;
                            objM11 = new gf.v2(t0Var4, 29);
                            oVar2.i0(objM11);
                        } else {
                            t0Var4 = t0Var8;
                        }
                        oVar2.s(z10);
                        j0.w.a((kg.a) objM11, t0.f.b(oVar2, 925680149, new af.j2(t0Var4, 14)), null, null, null, q.f27364f, t0.f.b(oVar2, 140385818, new af.g0(str8, 14)), m0VarA2, j13, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432822, 0, 15900);
                        oVar2 = oVar;
                        z10 = false;
                        oVar2.s(false);
                    } else {
                        oVar2.W(-635975582);
                        oVar2.s(z10);
                    }
                    String str12 = ((h) t0Var2.getValue()).f26984e;
                    if (str12 == null) {
                        oVar2.W(-635955340);
                    } else {
                        oVar2.W(-635955339);
                        j0.a7.b(str12, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z10 = false;
                    }
                    oVar2.s(z10);
                    jVar3 = jVar5;
                }
            }
            i1VarW.f26296d = eVar;
        }
        oVar2.Q();
        jVar3 = jVar;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            final int i22 = 0;
            eVar = new kg.e(config, z2, z8, aVar, jVar3, i4, i22) { // from class: lf.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f26811a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xe.g f26812b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f26813c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f26814d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.a f26815e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ j f26816f;

                {
                    this.f26811a = i22;
                }

                @Override // kg.e
                public final Object invoke(Object obj4, Object obj5) throws Throwable {
                    switch (this.f26811a) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iX = l0.p.X(1);
                            x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj4, iX);
                            break;
                        case 1:
                            ((Integer) obj5).getClass();
                            int iX2 = l0.p.X(1);
                            x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj4, iX2);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iX3 = l0.p.X(1);
                            x.c(this.f26812b, this.f26813c, this.f26814d, this.f26815e, this.f26816f, (l0.o) obj4, iX3);
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final void c0(kg.a onDismiss, l0.o oVar, int i4) throws Throwable {
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-510747524);
        if ((i4 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Object obj = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            ag.c cVar = null;
            Object obj2 = l0.k.f26310a;
            if (objM == obj2) {
                objM = l0.p.M(null, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj2) {
                objH = l0.p.M(null, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == obj2) {
                objH2 = l0.p.M(null, o0Var);
                oVar.i0(objH2);
            }
            l0.t0 t0Var3 = (l0.t0) objH2;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zI = oVar.i(obj);
            Object objM2 = oVar.M();
            if (zI || objM2 == obj2) {
                objM2 = new gf.m1(obj, t0Var, cVar, 19);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.h(vf.r.f34459a, (kg.e) objM2, oVar);
            String str = (String) t0Var2.getValue();
            oVar.W(-1746271574);
            boolean zI2 = oVar.i(obj);
            Object objM3 = oVar.M();
            if (zI2 || objM3 == obj2) {
                Object h2Var = new gf.h2(t0Var2, t0Var3, obj, cVar, 4);
                oVar.i0(h2Var);
                objM3 = h2Var;
            }
            oVar.s(false);
            l0.p.h(str, (kg.e) objM3, oVar);
            String str2 = (String) t0Var2.getValue();
            long j10 = of.k.f28725b;
            d1.m0 m0VarA = of.h0.a(20);
            oVar.W(-1746271574);
            boolean zG = oVar.g(str2);
            Object objM4 = oVar.M();
            if (zG || objM4 == obj2) {
                objM4 = new w2(str2, onDismiss, t0Var2, 0);
                oVar.i0(objM4);
            }
            oVar.s(false);
            j0.w.a((kg.a) objM4, t0.f.b(oVar, 113793332, new af.x0(17, str2, onDismiss, t0Var2)), null, null, null, t0.f.b(oVar, -551492944, new af.g0(str2, 22)), t0.f.b(oVar, 1429669135, new af.z0((Object) str2, t0Var3, t0Var, t0Var2, 8)), m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432816, 0, 15900);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(onDismiss, i4, 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x027a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0291  */
    /* JADX WARN: Code duplicated, block: B:89:0x029f  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b6  */
    public static final void d(final xe.g gVar, final j jVar, l0.o oVar, final int i4) throws Throwable {
        String strF;
        df.b bVar;
        boolean z2;
        String strConcat;
        xe.g gVar2;
        String strF2;
        Context context;
        Object objI;
        Object obj;
        String str;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.k.f26310a;
        oVar2.X(-1986331923);
        int i10 = (oVar2.g(gVar) ? 4 : 2) | i4 | (oVar2.i(jVar) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            if (gVar.f35958e != xe.k.f35995a) {
                l0.i1 i1VarW = oVar2.w();
                if (i1VarW != null) {
                    final int i11 = 0;
                    i1VarW.f26296d = new kg.e(gVar, jVar, i4, i11) { // from class: lf.b

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f26691a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ xe.g f26692b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ j f26693c;

                        {
                            this.f26691a = i11;
                        }

                        @Override // kg.e
                        public final Object invoke(Object obj2, Object obj3) throws Throwable {
                            int i12 = this.f26691a;
                            l0.o oVar3 = (l0.o) obj2;
                            ((Integer) obj3).getClass();
                            switch (i12) {
                                case 0:
                                    x.d(this.f26692b, this.f26693c, oVar3, l0.p.X(1));
                                    break;
                                default:
                                    x.d(this.f26692b, this.f26693c, oVar3, l0.p.X(1));
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    return;
                }
                return;
            }
            String str2 = gVar.f35954a;
            oVar2.W(-1633490746);
            int i12 = i10 & 14;
            boolean zI = oVar2.i(jVar) | (i12 == 4);
            Object objM = oVar2.M();
            ag.c cVar = null;
            if (zI || objM == o0Var) {
                objM = new f(jVar, gVar, cVar, 1);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            l0.p.h(str2, (kg.e) objM, oVar2);
            l0.t0 t0VarY = l0.p.y(jVar.f27059e, oVar2);
            String strF3 = qf.c.f(R.string.bed109_title, "Players on Bedrock (phone, tablet, Windows)");
            if (((h) t0VarY.getValue()).f26982c) {
                strF = ((h) t0VarY.getValue()).f26983d;
                if (strF == null) {
                    strF = qf.c.f(R.string.rd_br_working, "Working…");
                }
            } else if (((h) t0VarY.getValue()).f26986g) {
                strF = qf.c.f(R.string.rd_br_downloaded, "Bedrock is downloaded. It turns on at the next server start.");
            } else {
                strF = ((h) t0VarY.getValue()).f26985f ? qf.c.f(R.string.rd_br_downloading, "Bedrock is downloading. It turns on at the first server start after the download finishes.") : qf.c.f(R.string.rd_br_hint, "Friends on phone or tablet (Bedrock) can join");
            }
            boolean z8 = ((h) t0VarY.getValue()).f26981b;
            oVar2.W(-1633490746);
            boolean zI2 = (i12 == 4) | oVar2.i(jVar);
            Object objM2 = oVar2.M();
            if (zI2 || objM2 == o0Var) {
                objM2 = new af.t2(19, jVar, gVar);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            u2.V(strF3, strF, z8, (kg.c) objM2, rc.q(), !((h) t0VarY.getValue()).f26982c, oVar2, 0, 0);
            String str3 = ((h) t0VarY.getValue()).f26984e;
            if (str3 == null) {
                oVar2.W(1246069671);
                oVar2.s(false);
                z2 = false;
                bVar = null;
            } else {
                oVar2.W(1246069672);
                bVar = null;
                z2 = false;
                j0.a7.b(str3, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(false);
            }
            if (!((h) t0VarY.getValue()).f26981b || ((h) t0VarY.getValue()).f26982c || ((h) t0VarY.getValue()).f26985f) {
                oVar2.W(1247501717);
                oVar2.s(z2);
            } else {
                Object objC = t.f.c(1246240885, 1849434622, oVar2);
                if (objC == o0Var) {
                    String strG = qf.t.g(true);
                    if (strG == null) {
                        strG = qf.t.g(z2);
                    }
                    objC = strG;
                    oVar2.i0(objC);
                }
                String str4 = (String) objC;
                oVar2.s(z2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(qf.c.f(R.string.rd_br_lan, "Same Wi-Fi: in Minecraft open Play → Friends, the server shows under LAN Games."));
                if (str4 == null || (strConcat = " ".concat(qf.c.b(new Object[]{str4, 19132}, R.string.rd_br_lan_address, "Or add a server with address %1$s and port %2$d."))) == null) {
                    strConcat = "";
                }
                sb2.append(strConcat);
                sb2.append(' ');
                sb2.append(qf.c.f(R.string.rd_br_dot, "Bedrock players get a dot before their name."));
                j0.a7.b(sb2.toString(), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                l0.t0 t0VarY2 = l0.p.y(jVar.f27056b, oVar);
                l0.t0 t0VarY3 = l0.p.y(jVar.f27057c, oVar);
                df.b bVar2 = (df.b) t0VarY2.getValue();
                if (bVar2 != null) {
                    gVar2 = gVar;
                    if (!kotlin.jvm.internal.m.a(bVar2.f19755a, gVar2.f35954a)) {
                    }
                    if (bVar2 != null) {
                        strF2 = qf.c.b(new Object[]{bVar2.f19756b, Integer.valueOf(bVar2.f19757c)}, R.string.rd_br_internet, "Over the internet: address %1$s, port %2$d.");
                    } else if (kotlin.jvm.internal.m.a((String) t0VarY3.getValue(), gVar2.f35954a)) {
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.bed109_ad_wait);
                            } catch (Throwable th2) {
                                objI = cf.n5.i(th2);
                            }
                            obj = objI;
                            if (obj instanceof vf.h) {
                                obj = bVar;
                            }
                            str = (String) obj;
                            if (str == null) {
                                strF2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                            } else {
                                strF2 = str;
                            }
                        } else {
                            strF2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                        }
                    } else {
                        strF2 = qf.c.f(R.string.rd_br_internet_later, "Over the internet: while the server runs with its public address, the Bedrock address and port show on the server card.");
                    }
                    j0.a7.b(strF2, null, of.k.f28737o, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    oVar2.s(z2);
                } else {
                    gVar2 = gVar;
                }
                bVar2 = bVar;
                if (bVar2 != null) {
                    strF2 = qf.c.b(new Object[]{bVar2.f19756b, Integer.valueOf(bVar2.f19757c)}, R.string.rd_br_internet, "Over the internet: address %1$s, port %2$d.");
                } else if (kotlin.jvm.internal.m.a((String) t0VarY3.getValue(), gVar2.f35954a)) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.bed109_ad_wait);
                        obj = objI;
                        if (obj instanceof vf.h) {
                            obj = bVar;
                        }
                        str = (String) obj;
                        if (str == null) {
                            strF2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                        } else {
                            strF2 = str;
                        }
                    } else {
                        strF2 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                    }
                } else {
                    strF2 = qf.c.f(R.string.rd_br_internet_later, "Over the internet: while the server runs with its public address, the Bedrock address and port show on the server card.");
                }
                j0.a7.b(strF2, null, of.k.f28737o, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(z2);
            }
        }
        l0.i1 i1VarW2 = oVar2.w();
        if (i1VarW2 != null) {
            final int i13 = 1;
            i1VarW2.f26296d = new kg.e(gVar, jVar, i4, i13) { // from class: lf.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f26691a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ xe.g f26692b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ j f26693c;

                {
                    this.f26691a = i13;
                }

                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    int i14 = this.f26691a;
                    l0.o oVar3 = (l0.o) obj2;
                    ((Integer) obj3).getClass();
                    switch (i14) {
                        case 0:
                            x.d(this.f26692b, this.f26693c, oVar3, l0.p.X(1));
                            break;
                        default:
                            x.d(this.f26692b, this.f26693c, oVar3, l0.p.X(1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void d0(int i4, l0.o oVar) {
        oVar.X(91300257);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new kf.e0(28);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA = y1.l.a(fillElement, true, (kg.c) objM);
            long j10 = of.k.f28748z;
            j0.k6.a(oVarA, of.h0.a(14), d1.u.c(0.14f, j10), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.5f, j10)), q.f27391m1, oVar, 14156160, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v(i4, 25);
        }
    }

    public static final void e(String serverName, File file, File file2, kg.c onNavigate, l0.o oVar, int i4) throws Throwable {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(serverName, "serverName");
        kotlin.jvm.internal.m.f(onNavigate, "onNavigate");
        oVar.X(-1122476347);
        int i10 = (oVar.i(onNavigate) ? 2048 : 1024) | i4 | (oVar.g(serverName) ? 4 : 2) | (oVar.i(file) ? 32 : 16) | (oVar.i(file2) ? 256 : 128);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(-1633490746);
            boolean zG = oVar.g(file) | oVar.g(file2);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            Object obj2 = objM;
            if (zG || objM == obj) {
                ArrayList arrayList = new ArrayList();
                if (file2 != null) {
                    try {
                        objI = file2.getCanonicalFile();
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                } else {
                    objI = null;
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                File file3 = (File) objI;
                for (File parentFile = file; parentFile != null; parentFile = parentFile.getParentFile()) {
                    arrayList.add(0, parentFile);
                    try {
                        objI2 = parentFile.getCanonicalFile();
                    } catch (Throwable th3) {
                        objI2 = cf.n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    File file4 = (File) objI2;
                    if (file3 != null && kotlin.jvm.internal.m.a(file4, file3)) {
                        break;
                    }
                }
                oVar.i0(arrayList);
                obj2 = arrayList;
            }
            Object obj3 = (List) obj2;
            oVar.s(false);
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.f1153a, 16, 4);
            x0.f fVar = x0.b.F;
            oVar.W(-1746271574);
            boolean zI = ((i10 & 14) == 4) | oVar.i(obj3) | ((i10 & 7168) == 2048);
            Object objM2 = oVar.M();
            if (zI || objM2 == obj) {
                objM2 = new af.h0(6, obj3, serverName, onNavigate);
                oVar.i0(objM2);
            }
            oVar.s(false);
            cf.n5.b(oVarK, null, null, null, fVar, null, false, (kg.c) objM2, oVar, 196614);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.z0(serverName, file, file2, onNavigate, i4, 6);
        }
    }

    public static final void e0(int i4, int i10, String str, l0.o oVar) throws Throwable {
        oVar.X(-1743499897);
        if ((((oVar.e(i4) ? 4 : 2) | i10 | (oVar.g(str) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            of.l.f(qf.c.b(new Object[]{Integer.valueOf(i4), str == null ? "" : str}, R.string.mp_label_steps, "Start needs more steps. Mods to download by hand on CurseForge (%1$d): %2$s"), ii.m(), 0L, 0L, t1.f0.A(x0.l.f35300a, "pack_manual_steps"), null, oVar, 24576, 44);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l1(i4, i10, str);
        }
    }

    public static final void f(kg.a onClose, kg.a aVar, t0.a aVar2, l0.o oVar, int i4) throws Throwable {
        int i10;
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar.X(1613973029);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(onClose) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(aVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(aVar2) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.t1.k(onClose, null, j0.t1.B(6, 2, oVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, null, null, null, t0.f.b(oVar, -650122328, new bf.r2(6, aVar2, aVar, onClose)), oVar, (i10 & 14) | 196608, 4058);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.i(onClose, aVar, aVar2, i4, 1);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 27801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void f0(xe.g r50, boolean r51, kg.a r52, gf.u r53, l0.o r54, int r55) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x.f0(xe.g, boolean, kg.a, gf.u, l0.o, int):void");
    }

    public static final void g(final int i4, final int i10, int i11, final boolean z2, final String str, final kg.c onPage, l0.o oVar, final int i12, final int i13) throws Throwable {
        int i14;
        int i15;
        l0.i1 i1VarW;
        kg.e eVar;
        kg.c cVar;
        kg.c cVar2;
        final int i16;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onPage, "onPage");
        oVar2.X(1704090503);
        int i17 = i12 | (oVar2.e(i4) ? 4 : 2) | (oVar2.e(i10) ? 32 : 16);
        int i18 = i13 & 4;
        if (i18 != 0) {
            i15 = i17 | 384;
            i14 = i11;
        } else {
            i14 = i11;
            i15 = i17 | (oVar2.e(i14) ? 256 : 128);
        }
        int i19 = i15 | (oVar2.h(z2) ? 2048 : 1024) | (oVar2.g(str) ? 16384 : 8192) | (oVar2.i(onPage) ? 131072 : 65536);
        if ((i19 & 74899) != 74898 || !oVar2.E()) {
            int i20 = i18 != 0 ? 20 : i14;
            if (i4 <= 0 || i20 <= 0) {
                i1VarW = oVar2.w();
                if (i1VarW == null) {
                    return;
                }
                final int i21 = 0;
                final int i22 = i20;
                eVar = new kg.e(i4, i10, i22, z2, str, onPage, i12, i13, i21) { // from class: lf.m
                    public final /* synthetic */ kg.c C;
                    public final /* synthetic */ int D;

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f27171a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ int f27172b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ int f27173c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ int f27174d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ boolean f27175e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ String f27176f;

                    {
                        this.f27171a = i21;
                        this.D = i13;
                    }

                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        switch (this.f27171a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iX = l0.p.X(1);
                                x.g(this.f27172b, this.f27173c, this.f27174d, this.f27175e, this.f27176f, this.C, (l0.o) obj, iX, this.D);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iX2 = l0.p.X(1);
                                x.g(this.f27172b, this.f27173c, this.f27174d, this.f27175e, this.f27176f, this.C, (l0.o) obj, iX2, this.D);
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            } else {
                int i23 = ((i4 + i20) - 1) / i20;
                final int iN = cf.l3.n(i10 / i20, 0, i23 - 1);
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                x0.e eVar2 = x0.b.I;
                oVar2.W(-483455358);
                q1.h0 h0VarA = x.s.a(x.i.f35176c, eVar2, oVar2);
                oVar2.W(-1323940314);
                int i24 = oVar2.P;
                l0.e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(fillElement);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar = s1.j.f31847f;
                l0.p.V(h0VarA, hVar, oVar2);
                s1.h hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO, hVar2, oVar2);
                s1.h hVar3 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i24))) {
                    l.c.r(i24, oVar2, i24, hVar3);
                }
                aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
                oVar2.W(2058660585);
                int i25 = iN + 1;
                j0.a7.b(qf.c.b(new Object[]{Integer.valueOf(i25), Integer.valueOf(i23), Integer.valueOf(i4), str}, R.string.t_c2bc45cc24, "Page %1$s of %2$s · %3$s %4$s"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                x0.f fVar = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar, oVar2);
                oVar2.W(-1323940314);
                int i26 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = q1.v0.h(x0.l.f35300a);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i26))) {
                    l.c.r(i26, oVar2, i26, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                oVar2.W(-1633490746);
                int i27 = i19 & 458752;
                boolean zE = oVar2.e(iN) | (i27 == 131072);
                Object objM = oVar2.M();
                l0.o0 o0Var = l0.k.f26310a;
                if (zE || objM == o0Var) {
                    cVar = onPage;
                    objM = new n(cVar, iN, 0);
                    oVar2.i0(objM);
                } else {
                    cVar = onPage;
                }
                kg.a aVar = (kg.a) objM;
                oVar2.s(false);
                cVar2 = cVar;
                j0.t1.i(aVar, null, !z2 && iN > 0, null, null, q.f27374i, oVar2, 196608, 26);
                final int i28 = iN - 1;
                if (i28 < 0) {
                    i28 = 0;
                }
                int i29 = i23 - 3;
                if (i29 < 0) {
                    i29 = 0;
                }
                if (i28 > i29) {
                    i28 = i29;
                }
                oVar2.W(-695180692);
                int i30 = i23;
                int iMin = Math.min(i28 + 3, i30);
                while (i28 < iMin) {
                    oVar2.W(-1633490746);
                    boolean zE2 = (i27 == 131072) | oVar2.e(i28);
                    Object objM2 = oVar2.M();
                    if (zE2 || objM2 == o0Var) {
                        objM2 = new n(cVar2, i28, 1);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM2, null, !z2, null, null, null, null, t0.f.b(oVar2, 1662232302, new kg.f() { // from class: lf.o
                        @Override // kg.f
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            x.b1 TextButton = (x.b1) obj;
                            l0.o oVar3 = (l0.o) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                            if ((iIntValue & 17) == 16 && oVar3.E()) {
                                oVar3.Q();
                            } else {
                                int i31 = i28;
                                j0.a7.b(String.valueOf(i31 + 1), null, i31 == iN ? of.k.f28729f : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131066);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, 805306368, 506);
                    oVar2 = oVar;
                    i28++;
                    iMin = iMin;
                    i30 = i30;
                }
                int i31 = i30;
                oVar2.s(false);
                oVar2.W(-1633490746);
                boolean zE3 = oVar2.e(iN) | (i27 == 131072);
                Object objM3 = oVar2.M();
                if (zE3 || objM3 == o0Var) {
                    objM3 = new n(cVar2, iN, 2);
                    oVar2.i0(objM3);
                }
                kg.a aVar2 = (kg.a) objM3;
                oVar2.s(false);
                j0.t1.i(aVar2, null, !z2 && i25 < i31, null, null, q.j, oVar2, 196608, 26);
                l.c.w(oVar2, false, true, false, false);
                l.c.w(oVar2, false, true, false, false);
                i16 = i20;
            }
            i1VarW.f26296d = eVar;
        }
        oVar2.Q();
        cVar2 = onPage;
        i16 = i14;
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            final int i32 = 1;
            final kg.c cVar3 = cVar2;
            eVar = new kg.e(i4, i10, i16, z2, str, cVar3, i12, i13, i32) { // from class: lf.m
                public final /* synthetic */ kg.c C;
                public final /* synthetic */ int D;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f27171a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f27172b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f27173c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f27174d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f27175e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f27176f;

                {
                    this.f27171a = i32;
                    this.D = i13;
                }

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    switch (this.f27171a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iX = l0.p.X(1);
                            x.g(this.f27172b, this.f27173c, this.f27174d, this.f27175e, this.f27176f, this.C, (l0.o) obj, iX, this.D);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iX2 = l0.p.X(1);
                            x.g(this.f27172b, this.f27173c, this.f27174d, this.f27175e, this.f27176f, this.C, (l0.o) obj, iX2, this.D);
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final void g0(int i4, kg.a onDismiss, kg.c onChoose, l0.o oVar) throws Throwable {
        kotlin.jvm.internal.m.f(onChoose, "onChoose");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-128479961);
        int i10 = (oVar.i(onChoose) ? 4 : 2) | i4 | (oVar.i(onDismiss) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            j0.w.a(onDismiss, q.W0, null, t0.f.b(oVar, -1917535843, new af.y0(24, onDismiss)), null, q.Y0, t0.f.b(oVar, -1210501318, new ff.k(onChoose, 2)), of.h0.a(22), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 3) & 14) | 102435888, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ff.l(onChoose, onDismiss, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01dc  */
    public static final void h(final String query, final kg.c onQuery, final String str, final String summary, final boolean z2, final kg.a onFilter, x0.o oVar, l0.o oVar2, final int i4) throws Throwable {
        String str2;
        boolean z8;
        x0.l lVar;
        final x0.o oVar3;
        Object objI;
        l0.o oVar4 = oVar2;
        kotlin.jvm.internal.m.f(query, "query");
        kotlin.jvm.internal.m.f(onQuery, "onQuery");
        kotlin.jvm.internal.m.f(summary, "summary");
        kotlin.jvm.internal.m.f(onFilter, "onFilter");
        oVar4.X(2006348418);
        int i10 = i4 | (oVar4.g(query) ? 4 : 2) | (oVar4.i(onQuery) ? 32 : 16) | (oVar4.g(str) ? 256 : 128) | (oVar4.g(summary) ? 2048 : 1024) | (oVar4.h(z2) ? 16384 : 8192);
        if ((i4 & 196608) == 0) {
            i10 |= oVar4.i(onFilter) ? 131072 : 65536;
        }
        int i11 = i10 | 1572864;
        if ((i11 & 599187) == 599186 && oVar4.E()) {
            oVar4.Q();
            oVar3 = oVar;
        } else {
            x0.l lVar2 = x0.l.f35300a;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            x.d dVar = x.i.f35174a;
            float f10 = 2;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar4, -483455358), x0.b.H, oVar4);
            oVar4.W(-1323940314);
            int i12 = oVar4.P;
            l0.e1 e1VarO = oVar4.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(fillElement);
            oVar4.Z();
            if (oVar4.O) {
                oVar4.n(iVar);
            } else {
                oVar4.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar4);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar4);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar4, i12, hVar3);
            }
            l.c.v(oVar4, aVarH, oVar4, 0, 2058660585);
            x0.f fVar = x0.b.F;
            x.f fVar2 = new x.f(8);
            oVar4.W(693286680);
            q1.h0 h0VarA2 = x.a1.a(fVar2, fVar, oVar4);
            oVar4.W(-1323940314);
            int i13 = oVar4.P;
            l0.e1 e1VarO2 = oVar4.o();
            t0.a aVarH2 = q1.v0.h(lVar2);
            oVar4.Z();
            if (oVar4.O) {
                oVar4.n(iVar);
            } else {
                oVar4.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar4);
            l0.p.V(e1VarO2, hVar2, oVar4);
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar4, i13, hVar3);
            }
            l.c.v(oVar4, aVarH2, oVar4, 0, 2058660585);
            d1.m0 m0VarA = of.h0.a(14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            j0.i4.a(query, onQuery, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), false, null, t0.f.b(oVar4, 1924990606, new af.g0(str, 15)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, m0VarA, null, oVar2, (i11 & 14) | 1572864 | (i11 & 112), 12582912, 6160312);
            l0.o oVar5 = oVar2;
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.fl_filter);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str2 = (String) objI;
                if (str2 == null) {
                    str2 = "Filter";
                }
            } else {
                str2 = "Filter";
            }
            t0.a aVarB = t0.f.b(oVar5, 188548575, new ef.k0(str2, 4));
            if (z2) {
                oVar5.W(1721581576);
                of.f0.a(onFilter, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, androidx.compose.foundation.layout.a.a(2, 12), null, aVarB, oVar5, ((i11 >> 15) & 14) | 817889328, 380);
                z8 = false;
                oVar5.s(false);
                lVar = lVar2;
            } else {
                z8 = false;
                oVar5.W(1721587280);
                lVar = lVar2;
                of.f0.j(onFilter, androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, null, androidx.compose.foundation.layout.a.a(2, 12), null, aVarB, oVar2, ((i11 >> 15) & 14) | 817889328, 380);
                oVar5 = oVar2;
                oVar5.s(false);
            }
            l.c.w(oVar5, z8, true, z8, z8);
            j0.a7.b(summary, androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, null, onFilter, 7), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar2, ((i11 >> 9) & 14) | 384, 3120, 55288);
            oVar4 = oVar2;
            l.c.w(oVar4, false, true, false, false);
            oVar3 = lVar;
        }
        l0.i1 i1VarW = oVar4.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.k
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x.h(query, onQuery, str, summary, z2, onFilter, oVar3, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void h0(h1.f fVar, String str, boolean z2, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(1554355100);
        if (((i4 | (oVar.g(fVar) ? 4 : 2) | (oVar.g(str) ? 32 : 16) | (oVar.i(aVar) ? 2048 : 1024)) & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, null, aVar, 7), of.h0.a(14), z2 ? of.k.f28726c : of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(z2 ? 2 : 1, z2 ? of.k.f28729f : of.k.f28727d), t0.f.b(oVar, 1972377953, new bf.z0(z2, fVar, str)), oVar, 12582912, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new q3(fVar, str, z2, aVar, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:97:0x0148  */
    public static final void i(final xe.g config, final xe.i state, final String str, final boolean z2, final kg.a onCopy, kg.a onClose, final boolean z8, a aVar, final boolean z10, String str2, l0.o oVar, int i4) throws Throwable {
        String str3;
        Object objI;
        String strConcat;
        String str4;
        Object objI2;
        List listF = wf.t.f35060a;
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(state, "state");
        kotlin.jvm.internal.m.f(onCopy, "onCopy");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar.X(-1030693649);
        if (((i4 | (oVar.g(config) ? 4 : 2) | (oVar.e(state.ordinal()) ? 32 : 16) | (oVar.g(str) ? 256 : 128) | (oVar.h(z2) ? 2048 : 1024) | (oVar.i(onCopy) ? 16384 : 8192) | (oVar.h(z8) ? 1048576 : 524288) | (oVar.g(aVar) ? 8388608 : 4194304) | (oVar.h(z10) ? 67108864 : 33554432) | (oVar.g(str2) ? 536870912 : 268435456)) & 306783379) == 306783378 && oVar.E()) {
            oVar.Q();
        } else {
            xe.k kVar = config.f35958e;
            final boolean z11 = kVar == xe.k.f35999e || z10;
            if (!z11 && aVar != null && kVar == xe.k.f35995a) {
                if (!aVar.f26647a) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.bed109_guide_off);
                        } catch (Throwable th2) {
                            objI2 = cf.n5.i(th2);
                        }
                        str4 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str4 == null) {
                            str4 = "Bedrock is off, so friends on Minecraft Bedrock (phone, tablet, Windows) cannot join. To let them in, stop the server and turn on Bedrock on its card.";
                        }
                    } else {
                        str4 = "Bedrock is off, so friends on Minecraft Bedrock (phone, tablet, Windows) cannot join. To let them in, stop the server and turn on Bedrock on its card.";
                    }
                    listF = th.E(str4);
                } else if (z8) {
                    String strQ0 = Q0();
                    if (str2 == null || (strConcat = " ".concat(qf.c.b(new Object[]{str2, Integer.valueOf(aVar.f26649c)}, R.string.rd_br_lan_address, "Or add a server with address %1$s and port %2$d."))) == null) {
                        strConcat = "";
                    }
                    listF = th.E(strQ0.concat(strConcat));
                } else if (aVar.f26648b == null && aVar.f26650d) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.bed109_ad_wait);
                        } catch (Throwable th3) {
                            objI = cf.n5.i(th3);
                        }
                        str3 = (String) (objI instanceof vf.h ? null : objI);
                        if (str3 == null) {
                            str3 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                        }
                    } else {
                        str3 = "Bedrock over the internet is off for this run because the ad was not confirmed in time. Restart the server to turn it on. On the same Wi-Fi, Bedrock works now.";
                    }
                    listF = th.F(str3, Q0(), L0());
                } else {
                    String strF = qf.c.f(R.string.t_cc70713417, "In Minecraft: Play → Servers → Add Server.");
                    String str5 = aVar.f26648b;
                    listF = th.F(strF, str5 != null ? qf.c.b(new Object[]{str5, Integer.valueOf(aVar.f26649c)}, R.string.rd_br_internet, "Over the internet: address %1$s, port %2$d.") : qf.c.b(new Object[]{Integer.valueOf(aVar.f26649c)}, R.string.card_port_value, "Port: %1$d"), L0());
                }
            }
            final List list = listF;
            j0.w.a(onClose, t0.f.b(oVar, -1382174921, new af.y0(15, onClose)), null, null, q.f27385l, q.f27389m, t0.f.b(oVar, 1073512892, new kg.e() { // from class: lf.z
                /* JADX WARN: Code duplicated, block: B:107:0x0177  */
                /* JADX WARN: Code duplicated, block: B:124:0x01cd  */
                /* JADX WARN: Code duplicated, block: B:157:0x02c9  */
                /* JADX WARN: Code duplicated, block: B:174:0x0324  */
                /* JADX WARN: Code duplicated, block: B:188:0x0342  */
                /* JADX WARN: Code duplicated, block: B:205:0x0395  */
                /* JADX WARN: Code duplicated, block: B:268:0x04a9  */
                /* JADX WARN: Code duplicated, block: B:285:0x04fa  */
                /* JADX WARN: Code duplicated, block: B:305:0x0554  */
                /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
                /* JADX WARN: Code duplicated, block: B:62:0x0112  */
                /* JADX WARN: Code duplicated, block: B:77:0x0133  */
                /* JADX WARN: Code duplicated, block: B:94:0x0159  */
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    String str6;
                    Object objI3;
                    Object objI4;
                    Object objI5;
                    Object objI6;
                    Object objI7;
                    List list2;
                    boolean z12;
                    boolean z13;
                    xe.g gVar;
                    String str7;
                    Object objI8;
                    xe.g config2;
                    String strB;
                    Object objI9;
                    Object objI10;
                    String str8;
                    Object objI11;
                    String str9;
                    Object objI12;
                    Object objI13;
                    String str10;
                    Object objI14;
                    Object objI15;
                    String str11;
                    Object objI16;
                    String str12;
                    Object objI17;
                    Object objI18;
                    xe.i state2 = state;
                    String str13 = str;
                    boolean z14 = z2;
                    boolean z15 = z8;
                    kg.a aVar2 = onCopy;
                    List list3 = list;
                    boolean z16 = z11;
                    boolean z17 = z10;
                    xe.g gVar2 = config;
                    l0.o oVar2 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                        oVar2.Q();
                    } else {
                        x0.o oVarO = kb.a2.o(androidx.compose.foundation.layout.c.i(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 460, 1), kb.a2.l(oVar2));
                        x.d dVar = x.i.f35174a;
                        x.f fVar = new x.f(14);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        int i10 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarO);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                        s1.h hVar = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar2, i10, hVar);
                        }
                        l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                        kotlin.jvm.internal.m.f(state2, "state");
                        if (z14) {
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI18 = context3.getString(R.string.t_57daf3dbed);
                                } catch (Throwable th4) {
                                    objI18 = cf.n5.i(th4);
                                }
                                if (objI18 instanceof vf.h) {
                                    objI18 = null;
                                }
                                str6 = (String) objI18;
                                if (str6 == null) {
                                    str6 = "The server is saving and stopping.";
                                }
                            } else {
                                str6 = "The server is saving and stopping.";
                            }
                        } else if (state2 == xe.i.f35981b) {
                            Context context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI7 = context4.getString(R.string.t_0b56116f1d);
                                } catch (Throwable th5) {
                                    objI7 = cf.n5.i(th5);
                                }
                                if (objI7 instanceof vf.h) {
                                    objI7 = null;
                                }
                                str6 = (String) objI7;
                                if (str6 == null) {
                                    str6 = "Minecraft is still starting. Wait until it is online.";
                                }
                            } else {
                                str6 = "Minecraft is still starting. Wait until it is online.";
                            }
                        } else if (state2 == xe.i.f35983d) {
                            Context context5 = qf.c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI6 = context5.getString(R.string.t_71b70b9232);
                                } catch (Throwable th6) {
                                    objI6 = cf.n5.i(th6);
                                }
                                if (objI6 instanceof vf.h) {
                                    objI6 = null;
                                }
                                str6 = (String) objI6;
                                if (str6 == null) {
                                    str6 = "The server stopped after an error. Open its diagnostic report.";
                                }
                            } else {
                                str6 = "The server stopped after an error. Open its diagnostic report.";
                            }
                        } else if (state2 != xe.i.f35982c) {
                            Context context6 = qf.c.f30553c;
                            if (context6 != null) {
                                try {
                                    objI5 = context6.getString(R.string.t_117f77afdf);
                                } catch (Throwable th7) {
                                    objI5 = cf.n5.i(th7);
                                }
                                if (objI5 instanceof vf.h) {
                                    objI5 = null;
                                }
                                str6 = (String) objI5;
                                if (str6 == null) {
                                    str6 = "Start the server before connecting.";
                                }
                            } else {
                                str6 = "Start the server before connecting.";
                            }
                        } else if (str13 == null || sg.k.s0(str13)) {
                            Context context7 = qf.c.f30553c;
                            if (context7 != null) {
                                try {
                                    objI3 = context7.getString(R.string.t_52bc779d9e);
                                } catch (Throwable th8) {
                                    objI3 = cf.n5.i(th8);
                                }
                                if (objI3 instanceof vf.h) {
                                    objI3 = null;
                                }
                                str6 = (String) objI3;
                                if (str6 == null) {
                                    str6 = "Minecraft is running; its public address is not ready yet.";
                                }
                            } else {
                                str6 = "Minecraft is running; its public address is not ready yet.";
                            }
                        } else {
                            Context context8 = qf.c.f30553c;
                            if (context8 != null) {
                                try {
                                    objI4 = context8.getString(R.string.t_fbb5ee9bbe);
                                } catch (Throwable th9) {
                                    objI4 = cf.n5.i(th9);
                                }
                                if (objI4 instanceof vf.h) {
                                    objI4 = null;
                                }
                                str6 = (String) objI4;
                                if (str6 == null) {
                                    str6 = "Minecraft is running and a public address is available.";
                                }
                            } else {
                                str6 = "Minecraft is running and a public address is available.";
                            }
                        }
                        String str14 = str6;
                        long j10 = of.k.f28729f;
                        j0.a7.b(str14, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                        l0.o oVar3 = oVar2;
                        if (z15) {
                            oVar3.W(-767342913);
                            Context context9 = qf.c.f30553c;
                            if (context9 != null) {
                                try {
                                    objI17 = context9.getString(R.string.first_online_home);
                                } catch (Throwable th10) {
                                    objI17 = cf.n5.i(th10);
                                }
                                if (objI17 instanceof vf.h) {
                                    objI17 = null;
                                }
                                str12 = (String) objI17;
                                if (str12 == null) {
                                    str12 = "At home on Wi-Fi: friends must be on the same Wi-Fi.";
                                }
                            } else {
                                str12 = "At home on Wi-Fi: friends must be on the same Wi-Fi.";
                            }
                            j0.a7.b(str12, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                            oVar3 = oVar3;
                        } else {
                            oVar3.W(1982308976);
                        }
                        oVar3.s(false);
                        if (str13 == null || sg.k.s0(str13)) {
                            list2 = list3;
                            z12 = z16;
                            z13 = z17;
                            gVar = gVar2;
                            oVar3.W(1982423056);
                        } else {
                            oVar3.W(-767337125);
                            l0.o oVar4 = oVar3;
                            z13 = z17;
                            gVar = gVar2;
                            z12 = z16;
                            list2 = list3;
                            j0.a7.b(str13, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24014h, oVar4, 384, 0, 65530);
                            oVar3 = oVar4;
                        }
                        oVar3.s(false);
                        if (str13 == null || sg.k.s0(str13)) {
                            oVar3.W(1982709744);
                            oVar3.s(false);
                        } else {
                            oVar3.W(-767333271);
                            of.f0.j(aVar2, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, null, q.f27393n, oVar3, 805306416, 508);
                            oVar3.s(false);
                        }
                        if (list2.isEmpty()) {
                            oVar3.W(1983004368);
                        } else {
                            oVar3.W(-767320264);
                            Context context10 = qf.c.f30553c;
                            if (context10 != null) {
                                try {
                                    objI16 = context10.getString(R.string.jg_java_title);
                                } catch (Throwable th11) {
                                    objI16 = cf.n5.i(th11);
                                }
                                if (objI16 instanceof vf.h) {
                                    objI16 = null;
                                }
                                str11 = (String) objI16;
                                if (str11 == null) {
                                    str11 = "Computer (Minecraft Java)";
                                }
                            } else {
                                str11 = "Computer (Minecraft Java)";
                            }
                            l0.o oVar5 = oVar3;
                            j0.a7.b(str11, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24015i, oVar5, 0, 0, 65534);
                            oVar3 = oVar5;
                        }
                        oVar3.s(false);
                        if (z12) {
                            Context context11 = qf.c.f30553c;
                            if (context11 != null) {
                                try {
                                    objI15 = context11.getString(R.string.t_cc70713417);
                                } catch (Throwable th12) {
                                    objI15 = cf.n5.i(th12);
                                }
                                if (objI15 instanceof vf.h) {
                                    objI15 = null;
                                }
                                str7 = (String) objI15;
                                if (str7 == null) {
                                    str7 = "In Minecraft: Play → Servers → Add Server.";
                                }
                            } else {
                                str7 = "In Minecraft: Play → Servers → Add Server.";
                            }
                        } else {
                            Context context12 = qf.c.f30553c;
                            if (context12 != null) {
                                try {
                                    objI8 = context12.getString(R.string.t_96a7c2cf9c);
                                } catch (Throwable th13) {
                                    objI8 = cf.n5.i(th13);
                                }
                                if (objI8 instanceof vf.h) {
                                    objI8 = null;
                                }
                                str7 = (String) objI8;
                                if (str7 == null) {
                                    str7 = "In Minecraft: Multiplayer → Add Server → paste the address.";
                                }
                            } else {
                                str7 = "In Minecraft: Multiplayer → Add Server → paste the address.";
                            }
                        }
                        l0.o oVar6 = oVar3;
                        j0.a7.b(str7, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131070);
                        l0.o oVar7 = oVar6;
                        if (list2.isEmpty()) {
                            oVar7.W(1983559888);
                            oVar7.s(false);
                        } else {
                            oVar7.W(1983316755);
                            Context context13 = qf.c.f30553c;
                            if (context13 != null) {
                                try {
                                    objI14 = context13.getString(R.string.jg_bedrock_title);
                                } catch (Throwable th14) {
                                    objI14 = cf.n5.i(th14);
                                }
                                if (objI14 instanceof vf.h) {
                                    objI14 = null;
                                }
                                str10 = (String) objI14;
                                if (str10 == null) {
                                    str10 = "Phone, tablet or Windows (Minecraft Bedrock)";
                                }
                            } else {
                                str10 = "Phone, tablet or Windows (Minecraft Bedrock)";
                            }
                            j0.a7.b(str10, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar7.l(j0.d7.f24060a)).f24015i, oVar7, 0, 0, 65534);
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                j0.a7.b((String) it.next(), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 384, 0, 131066);
                            }
                            oVar7 = oVar7;
                            oVar7.s(false);
                        }
                        String str15 = "Use Minecraft Bedrock Edition with a version supported by this server. Java Edition cannot connect directly.";
                        if (z13) {
                            Context context14 = qf.c.f30553c;
                            if (context14 != null) {
                                try {
                                    objI13 = context14.getString(R.string.t_3b0a4f2ce4);
                                } catch (Throwable th15) {
                                    objI13 = cf.n5.i(th15);
                                }
                                if (objI13 instanceof vf.h) {
                                    objI13 = null;
                                }
                                String str16 = (String) objI13;
                                if (str16 != null) {
                                    str15 = str16;
                                }
                            }
                            config2 = gVar;
                        } else {
                            config2 = gVar;
                            kotlin.jvm.internal.m.f(config2, "config");
                            xe.k kVar2 = config2.f35958e;
                            if (kVar2 == xe.k.f35999e) {
                                Context context15 = qf.c.f30553c;
                                if (context15 != null) {
                                    try {
                                        objI10 = context15.getString(R.string.t_3b0a4f2ce4);
                                    } catch (Throwable th16) {
                                        objI10 = cf.n5.i(th16);
                                    }
                                    if (objI10 instanceof vf.h) {
                                        objI10 = null;
                                    }
                                    strB = (String) objI10;
                                    if (strB != null) {
                                    }
                                }
                            } else if (config2.E != null) {
                                String strF2 = config2.f35973u;
                                if (strF2 == null) {
                                    strF2 = qf.c.f(R.string.t_2e7c4010ed, "matching the server");
                                }
                                strB = qf.c.b(new Object[]{strF2}, R.string.t_3a6f5c36b5, "Use Minecraft Java %1$s with the same modpack release. Some server-only packs need no client mods; follow the pack's instructions.");
                            } else if (kVar2 == xe.k.f35995a) {
                                String strF3 = config2.f35973u;
                                if (strF3 == null) {
                                    strF3 = qf.c.f(R.string.t_2e7c4010ed, "matching the server");
                                }
                                strB = qf.c.b(new Object[]{strF3}, R.string.t_5fc3ebe8e4, "Use Minecraft Java %1$s. Paper plugins usually run on the server; voice and minimap features may also require a client mod. Check the plugin's client requirement.");
                            } else {
                                Context context16 = qf.c.f30553c;
                                if (context16 != null) {
                                    try {
                                        objI9 = context16.getString(R.string.t_141738110f);
                                    } catch (Throwable th17) {
                                        objI9 = cf.n5.i(th17);
                                    }
                                    if (objI9 instanceof vf.h) {
                                        objI9 = null;
                                    }
                                    strB = (String) objI9;
                                    if (strB == null) {
                                        strB = "Use the Minecraft edition and version required by your server JAR. Check its documentation for any client mods.";
                                    }
                                } else {
                                    strB = "Use the Minecraft edition and version required by your server JAR. Check its documentation for any client mods.";
                                }
                            }
                            str15 = strB;
                        }
                        String str17 = str15;
                        long j11 = of.k.f28743u;
                        l0.o oVar8 = oVar7;
                        j0.a7.b(str17, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 384, 0, 131066);
                        l0.o oVar9 = oVar8;
                        if (config2.f35967o) {
                            oVar9.W(-767288435);
                            Context context17 = qf.c.f30553c;
                            if (context17 != null) {
                                try {
                                    objI12 = context17.getString(R.string.t_c756aeab2a);
                                } catch (Throwable th18) {
                                    objI12 = cf.n5.i(th18);
                                }
                                if (objI12 instanceof vf.h) {
                                    objI12 = null;
                                }
                                str9 = (String) objI12;
                                if (str9 == null) {
                                    str9 = "Whitelist is on. Add the player's exact Minecraft name in server settings.";
                                }
                            } else {
                                str9 = "Whitelist is on. Add the player's exact Minecraft name in server settings.";
                            }
                            j0.a7.b(str9, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 384, 0, 131066);
                            oVar9 = oVar9;
                        } else {
                            oVar9.W(1984011248);
                        }
                        oVar9.s(false);
                        if (config2.f35966n) {
                            oVar9.W(-767282411);
                            Context context18 = qf.c.f30553c;
                            if (context18 != null) {
                                try {
                                    objI11 = context18.getString(R.string.t_70a2569ad1);
                                } catch (Throwable th19) {
                                    objI11 = cf.n5.i(th19);
                                }
                                if (objI11 instanceof vf.h) {
                                    objI11 = null;
                                }
                                str8 = (String) objI11;
                                if (str8 == null) {
                                    str8 = "Online mode requires a verified Minecraft account.";
                                }
                            } else {
                                str8 = "Online mode requires a verified Minecraft account.";
                            }
                            l0.o oVar10 = oVar9;
                            j0.a7.b(str8, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 384, 0, 131066);
                            oVar9 = oVar10;
                        } else {
                            oVar9.W(1984174928);
                        }
                        oVar9.s(false);
                        j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, of.k.f28727d, oVar9, 384, 3);
                        l0.o oVar11 = oVar9;
                        j0.a7.b(qf.c.f(R.string.t_fd22fcff88, "Connection trouble?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar9.l(j0.d7.f24060a)).f24015i, oVar11, 0, 0, 65534);
                        j0.a7.b(qf.c.f(R.string.t_3062521092, "No ping is not proof that the game is unreachable. Confirm the edition and version, then try joining. Check the tunnel status if the connection times out."), null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 384, 0, 131066);
                        j0.a7.b(qf.c.f(R.string.t_d0db786768, "Voice uses a separate UDP connection. Joining the game over TCP does not prove that voice is connected."), null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar11, 384, 0, 131066);
                        l.c.w(oVar11, false, true, false, false);
                    }
                    return vf.r.f34459a;
                }
            }), of.h0.a(22), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457398, 0, 15884);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.t0(config, state, str, z2, onCopy, onClose, z8, aVar, z10, str2, i4);
        }
    }

    public static final void i0(Boolean bool, boolean z2, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        l0.o oVar2 = oVar;
        oVar2.X(-367894394);
        if (((i4 | (oVar2.g(bool) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.i(aVar) ? 256 : 128)) & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            float f10 = 12;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(14)), of.k.f28726c, d1.h0.f19312a), z2, null, null, aVar, 6), f10, f10);
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            Boolean bool2 = Boolean.TRUE;
            h1.f fVarJ = kotlin.jvm.internal.m.a(bool, bool2) ? ea.z.j() : ea.z.h();
            long j10 = of.k.f28737o;
            x0.l lVar = x0.l.f35300a;
            of.f0.g(fVarJ, null, androidx.compose.foundation.layout.c.l(lVar, 22), j10, oVar2, 3504, 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
            if (kotlin.jvm.internal.m.a(bool, bool2)) {
                i10 = R.string.play_mode_chip_home;
            } else if (kotlin.jvm.internal.m.a(bool, Boolean.FALSE)) {
                i10 = R.string.play_mode_chip_internet;
            } else {
                if (bool != null) {
                    throw new bb.m(false);
                }
                i10 = R.string.play_mode_chip_choose;
            }
            String strP = androidx.room.p0.p(i10, oVar2);
            long j11 = of.k.f28742t;
            a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24019n;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            float f11 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            }
            j0.a7.b(strP, new LayoutWeightElement(f11, true), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65528);
            oVar2 = oVar;
            of.f0.g(cf.n5.l(), null, null, of.k.f28744v, oVar2, 3120, 4);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(bool, z2, aVar, i4, 7);
        }
    }

    public static final void j(kg.a aVar, x0.o oVar, l0.o oVar2, int i4) throws Throwable {
        x0.o oVar3;
        oVar2.X(1162906643);
        int i10 = (oVar2.i(aVar) ? 4 : 2) | i4 | 48;
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            oVar2.s(false);
            Boolean bool = (Boolean) t0Var.getValue();
            bool.booleanValue();
            oVar2.W(5004770);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var) {
                objM2 = new f5(t0Var, null, 0);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            l0.p.h(bool, (kg.e) objM2, oVar2);
            oVar2.W(-1633490746);
            boolean z2 = (i10 & 14) == 4;
            Object objM3 = oVar2.M();
            if (z2 || objM3 == o0Var) {
                objM3 = new af.j3(aVar, t0Var, 7);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            oVar3 = x0.l.f35300a;
            j0.t1.i((kg.a) objM3, androidx.compose.foundation.layout.c.l(oVar3, 48), false, null, null, t0.f.b(oVar2, 1013557360, new af.j2(t0Var, 23)), oVar2, 196608, 28);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(aVar, i4, 28, oVar3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x026a  */
    /* JADX WARN: Code duplicated, block: B:69:0x026f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0299  */
    /* JADX WARN: Code duplicated, block: B:74:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x034e  */
    public static final void j0(final int i4, final int i10, final String str, l0.o oVar) throws Throwable {
        int i11;
        String strValueOf;
        d1.u uVar;
        d1.u uVar2;
        androidx.compose.foundation.layout.b bVar;
        long j10;
        int i12;
        d1.u uVar3;
        long j11;
        l0.o oVar2 = oVar;
        oVar2.X(1629583163);
        if ((i10 & 6) == 0) {
            i11 = i10 | (oVar2.g(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVar2.e(i4) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            List listF = th.F(new d1.u(of.k.f28730g), new d1.u(of.k.f28734l), new d1.u(of.k.f28740r), new d1.u(d1.h0.d(4281036650L)), new d1.u(d1.h0.d(4284172938L)), new d1.u(d1.h0.d(4285426274L)));
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            long j12 = ((d1.u) listF.get((lowerCase.hashCode() & Integer.MAX_VALUE) % listF.size())).f19351a;
            Character chL0 = sg.k.l0(str);
            boolean z2 = chL0 != null && sg.k.f0(".*!~+-", chL0.charValue());
            Character chL1 = sg.k.l0(sg.k.a1(str, '.', '*', '!', '~', '+', '-'));
            if (chL1 == null || (strValueOf = String.valueOf(Character.toUpperCase(chL1.charValue()))) == null) {
                strValueOf = "?";
            }
            float f10 = 40;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, f10);
            oVar2.W(733328855);
            x0.g gVar = x0.b.f35284a;
            q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            String str2 = strValueOf;
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarL);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.o oVarD = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar, f10), of.h0.a(6));
            zb.d dVar = d1.h0.f19312a;
            x0.o oVarB = androidx.compose.foundation.a.b(oVarD, j12, dVar);
            x0.g gVar2 = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
            oVar2.W(-1323940314);
            int i14 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(oVarB);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC2, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar2, i14, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            l0.i2 i2Var = j0.d7.f24060a;
            a2.b0 b0Var = ((j0.c7) oVar2.l(i2Var)).f24014h;
            f2.s sVar = f2.s.D;
            j0.a7.b(str2, null, of.k.f28742t, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 196992, 0, 65498);
            l.c.w(oVar, false, true, false, false);
            if (i4 == 1) {
                uVar = new d1.u(of.k.A);
            } else if (i4 != 2) {
                if (i4 != 3) {
                    uVar2 = null;
                } else {
                    uVar = new d1.u(d1.h0.d(4291660366L));
                }
                x0.g gVar3 = x0.b.D;
                bVar = androidx.compose.foundation.layout.b.f1152a;
                float f11 = 4;
                x0.o oVarD2 = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.h(bVar.a(lVar, gVar3), f11, f11), 18), of.h0.a(f11));
                if (uVar2 != null) {
                    j10 = uVar2.f19351a;
                } else {
                    j10 = of.k.f28726c;
                }
                x0.o oVarB2 = androidx.compose.foundation.a.b(oVarD2, j10, dVar);
                oVar.W(733328855);
                q1.h0 h0VarC3 = x.n.c(gVar2, false, oVar);
                oVar.W(-1323940314);
                i12 = oVar.P;
                l0.e1 e1VarO3 = oVar.o();
                t0.a aVarH3 = q1.v0.h(oVarB2);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC3, hVar, oVar);
                l0.p.V(e1VarO3, hVar2, oVar);
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar, i12, hVar3);
                }
                l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                uVar3 = uVar2;
                String strValueOf2 = String.valueOf(i4);
                a2.b0 b0Var2 = ((j0.c7) oVar.l(i2Var)).f24020o;
                if (uVar3 != null) {
                    j11 = of.k.f28731h;
                } else {
                    j11 = of.k.f28743u;
                }
                j0.a7.b(strValueOf2, null, j11, 0L, sVar, null, 0L, null, 0L, 0, false, 1, 0, b0Var2, oVar, 196608, 3072, 57306);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
                if (z2) {
                    oVar2.W(-100690973);
                    float f12 = -4;
                    of.f0.g(rc.q(), null, androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.h(bVar.a(lVar, gVar), f12, f12), 14), of.k.f28737o, oVar2, 3120, 0);
                } else {
                    oVar2.W(-100558355);
                }
                oVar2.s(false);
                l.c.w(oVar2, false, true, false, false);
            } else {
                uVar = new d1.u(d1.h0.d(4291415506L));
            }
            uVar2 = uVar;
            x0.g gVar4 = x0.b.D;
            bVar = androidx.compose.foundation.layout.b.f1152a;
            float f13 = 4;
            x0.o oVarD3 = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.h(bVar.a(lVar, gVar4), f13, f13), 18), of.h0.a(f13));
            if (uVar2 != null) {
                j10 = uVar2.f19351a;
            } else {
                j10 = of.k.f28726c;
            }
            x0.o oVarB3 = androidx.compose.foundation.a.b(oVarD3, j10, dVar);
            oVar.W(733328855);
            q1.h0 h0VarC4 = x.n.c(gVar2, false, oVar);
            oVar.W(-1323940314);
            i12 = oVar.P;
            l0.e1 e1VarO4 = oVar.o();
            t0.a aVarH4 = q1.v0.h(oVarB3);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC4, hVar, oVar);
            l0.p.V(e1VarO4, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i12, oVar, i12, hVar3);
            } else {
                l.c.r(i12, oVar, i12, hVar3);
            }
            l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
            uVar3 = uVar2;
            String strValueOf3 = String.valueOf(i4);
            a2.b0 b0Var3 = ((j0.c7) oVar.l(i2Var)).f24020o;
            if (uVar3 != null) {
                j11 = of.k.f28731h;
            } else {
                j11 = of.k.f28743u;
            }
            j0.a7.b(strValueOf3, null, j11, 0L, sVar, null, 0L, null, 0L, 0, false, 1, 0, b0Var3, oVar, 196608, 3072, 57306);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            if (z2) {
                oVar2.W(-100690973);
                float f14 = -4;
                of.f0.g(rc.q(), null, androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.h(bVar.a(lVar, gVar), f14, f14), 14), of.k.f28737o, oVar2, 3120, 0);
            } else {
                oVar2.W(-100558355);
            }
            oVar2.s(false);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.l6
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    int iX = l0.p.X(i10 | 1);
                    x.j0(i4, iX, str, (l0.o) obj);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void k(String str, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2 = oVar;
        oVar2.X(2005865389);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.i(aVar) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            oVar2.s(false);
            Boolean bool = (Boolean) t0Var.getValue();
            bool.booleanValue();
            oVar2.W(5004770);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var) {
                objM2 = new f5(t0Var, null, 1);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            l0.p.h(bool, (kg.e) objM2, oVar2);
            x0.l lVar = x0.l.f35300a;
            x0.o oVarD = androidx.room.p0.d(androidx.compose.foundation.layout.c.m(lVar, 56, 48), of.h0.a(8));
            oVar2.W(-1633490746);
            boolean z2 = (i10 & 112) == 32;
            Object objM3 = oVar2.M();
            if (z2 || objM3 == o0Var) {
                objM3 = new af.j3(aVar, t0Var, 6);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            x0.o oVarF = androidx.compose.foundation.a.f(oVarD, false, null, null, (kg.a) objM3, 7);
            oVar2.W(-1633490746);
            int i11 = i10 & 14;
            boolean z8 = i11 == 4;
            Object objM4 = oVar2.M();
            if (z8 || objM4 == o0Var) {
                objM4 = new af.t2(29, str, t0Var);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            x0.o oVarA = y1.l.a(oVarF, true, (kg.c) objM4);
            x0.e eVar = x0.b.I;
            x.c cVar = x.i.f35178e;
            oVar2.W(-483455358);
            q1.h0 h0VarA = x.s.a(cVar, eVar, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            of.f0.g(((Boolean) t0Var.getValue()).booleanValue() ? cf.a5.m() : nj.i(), null, androidx.compose.foundation.layout.c.l(lVar, 16), of.k.f28729f, oVar2, 3504, 0);
            j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, i11 | 384, 3072, 57338);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.y0(str, aVar, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0627  */
    /* JADX WARN: Code duplicated, block: B:103:0x0790  */
    /* JADX WARN: Code duplicated, block: B:104:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:112:0x0809  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:48:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0162  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code duplicated, block: B:64:0x0248  */
    /* JADX WARN: Code duplicated, block: B:66:0x0250  */
    /* JADX WARN: Code duplicated, block: B:71:0x0270  */
    /* JADX WARN: Code duplicated, block: B:77:0x0305  */
    /* JADX WARN: Code duplicated, block: B:79:0x034b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0353  */
    /* JADX WARN: Code duplicated, block: B:86:0x036f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0388  */
    /* JADX WARN: Code duplicated, block: B:96:0x0482  */
    public static final void k0(final int i4, final qf.p5 p5Var, final qf.g6 g6Var, final long j10, l0.o oVar, final int i10) {
        float f10;
        int i11;
        x0.l lVar;
        int i12;
        float f11;
        boolean z2;
        int i13;
        s1.i iVar;
        s1.h hVar;
        s1.h hVar2;
        s1.i iVar2;
        boolean z8;
        int i14;
        h1.f fVarB;
        h1.f fVarB2;
        h1.f fVarB3;
        long j11;
        String strB;
        l0.o oVar2 = oVar;
        oVar2.X(576588952);
        int i15 = i10 | (oVar2.e(i4) ? 4 : 2) | (oVar2.g(p5Var) ? 32 : 16) | (oVar2.g(g6Var) ? 256 : 128) | (oVar2.f(j10) ? 2048 : 1024);
        if ((i15 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "stats_player");
            x.d dVar = x.i.f35174a;
            float f12 = 6;
            x.f fVarE = x8.b.e(f12, oVar2, -483455358);
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(fVarE, eVar, oVar2);
            oVar2.W(-1323940314);
            int i16 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar3 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            s1.h hVar3 = s1.j.f31847f;
            l0.p.V(h0VarA, hVar3, oVar2);
            s1.h hVar4 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar4, oVar2);
            s1.h hVar5 = s1.j.f31848g;
            if (oVar2.O) {
                f10 = f12;
            } else {
                f10 = f12;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                }
                l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                x0.f fVar = x0.b.F;
                x.f fVar2 = new x.f(10);
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(fVar2, fVar, oVar2);
                oVar2.W(-1323940314);
                i11 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                lVar = x0.l.f35300a;
                t0.a aVarH2 = q1.v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar3, oVar2);
                l0.p.V(e1VarO2, hVar4, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar2, i11, hVar5);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                j0(i4, (i15 << 3) & 112, p5Var.f30937a, oVar2);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                oVar2.W(-483455358);
                x.b bVar = x.i.f35176c;
                q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar2);
                oVar2.W(-1323940314);
                i12 = oVar2.P;
                l0.e1 e1VarO3 = oVar2.o();
                t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA3, hVar3, oVar2);
                l0.p.V(e1VarO3, hVar4, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar2, i12, hVar5);
                }
                l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                String str = p5Var.f30937a;
                l0.i2 i2Var = j0.d7.f24060a;
                a2.b0 b0Var = ((j0.c7) oVar2.l(i2Var)).f24015i;
                f2.s sVar = f2.s.D;
                f11 = f10;
                z2 = true;
                j0.a7.b(str, null, of.k.f28742t, 0L, sVar, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, 196992, 3120, 55258);
                String strB2 = qf.c.b(new Object[]{U0(p5Var.f30940d, j10)}, R.string.sst_last_online, "Last online: %1$s");
                a2.b0 b0Var2 = ((j0.c7) oVar.l(i2Var)).f24017l;
                long j12 = of.k.f28743u;
                j0.a7.b(strB2, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 2, 0, b0Var2, oVar, 384, 3072, 57338);
                l.c.w(oVar, false, true, false, false);
                x0.e eVar2 = x0.b.J;
                oVar.W(-483455358);
                q1.h0 h0VarA4 = x.s.a(bVar, eVar2, oVar);
                oVar.W(-1323940314);
                i13 = oVar.P;
                l0.e1 e1VarO4 = oVar.o();
                t0.a aVarH4 = q1.v0.h(lVar);
                oVar.Z();
                if (oVar.O) {
                    iVar = iVar3;
                    oVar.n(iVar);
                } else {
                    iVar = iVar3;
                    oVar.l0();
                }
                l0.p.V(h0VarA4, hVar3, oVar);
                l0.p.V(e1VarO4, hVar4, oVar);
                if (oVar.O && kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                    hVar = hVar5;
                } else {
                    hVar = hVar5;
                    l.c.r(i13, oVar, i13, hVar);
                }
                l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
                hVar2 = hVar;
                iVar2 = iVar;
                j0.a7.b(M0(p5Var.f30938b), null, of.k.f28729f, 0L, sVar, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar.l(i2Var)).f24015i, oVar, 196992, 3072, 57306);
                j0.a7.b(qf.c.b(new Object[]{P0(p5Var.f30939c)}, R.string.sst_joins, "Joins: %1$s"), null, j12, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, 384, 3072, 57338);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
                l.c.w(oVar2, false, true, false, false);
                if (g6Var != null) {
                    oVar2.W(-142786697);
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, 50, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                    x.f fVar3 = new x.f(f11);
                    x.f fVar4 = new x.f(f11);
                    oVar2.W(1098475987);
                    x.e0 e0VarC = x.c0.c(fVar3, fVar4, oVar2);
                    oVar2.W(-1323940314);
                    i14 = oVar2.P;
                    l0.e1 e1VarO5 = oVar2.o();
                    t0.a aVarH5 = q1.v0.h(oVarN);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(e0VarC, hVar3, oVar2);
                    l0.p.V(e1VarO5, hVar4, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar2, i14, hVar2);
                    }
                    l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                    fVarB = androidx.room.p0.f1723b;
                    if (fVarB == null) {
                        h1.e eVar3 = new h1.e("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i17 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(12.0f, 21.35f);
                        gVar.i(-1.45f, -1.32f);
                        gVar.d(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
                        gVar.d(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
                        gVar.e(1.74f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.41f, 0.81f, 4.5f, 2.09f);
                        gVar.d(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
                        gVar.d(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
                        gVar.h(12.0f, 21.35f);
                        gVar.c();
                        h1.e.a(eVar3, gVar.f22978a, o0Var);
                        fVarB = eVar3.b();
                        androidx.room.p0.f1723b = fVarB;
                    }
                    C(fVarB, of.k.f28739q, qf.c.b(new Object[]{P0(g6Var.f30668a)}, R.string.sst_deaths, "Deaths: %1$s"), oVar2, 48);
                    C(cf.e1.v(), of.k.f28737o, qf.c.b(new Object[]{P0(g6Var.f30669b)}, R.string.sst_kills, "Mobs killed: %1$s"), oVar, 48);
                    fVarB2 = hj.f3913a;
                    if (fVarB2 == null) {
                        h1.e eVar4 = new h1.e("Filled.Construction", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i18 = h1.i0.f23008a;
                        long j13 = d1.u.f19344b;
                        d1.o0 o0Var2 = new d1.o0(j13);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new h1.o(13.783f, 15.172f));
                        arrayList.add(new h1.v(2.121f, -2.121f));
                        arrayList.add(new h1.v(5.996f, 5.996f));
                        arrayList.add(new h1.v(-2.121f, 2.121f));
                        arrayList.add(h1.k.f23016c);
                        h1.e.a(eVar4, arrayList, o0Var2);
                        d1.o0 o0Var3 = new d1.o0(j13);
                        h1.g gVarG = com.google.android.recaptcha.internal.a.g(17.5f, 10.0f);
                        gVarG.e(1.93f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.5f, -1.57f, 3.5f, -3.5f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.58f, -0.16f, -1.12f, -0.41f, -1.6f);
                        gVarG.i(-2.7f, 2.7f);
                        gVarG.h(16.4f, 6.11f);
                        gVarG.i(2.7f, -2.7f);
                        gVarG.d(18.62f, 3.16f, 18.08f, 3.0f, 17.5f, 3.0f);
                        gVarG.d(15.57f, 3.0f, 14.0f, 4.57f, 14.0f, 6.5f);
                        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.41f, 0.08f, 0.8f, 0.21f, 1.16f);
                        gVarG.i(-1.85f, 1.85f);
                        gVarG.i(-1.78f, -1.78f);
                        gVarG.i(0.71f, -0.71f);
                        gVarG.h(9.88f, 5.61f);
                        gVarG.h(12.0f, 3.49f);
                        gVarG.e(-1.17f, -1.17f, -3.07f, -1.17f, -4.24f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        gVarG.h(4.22f, 7.03f);
                        gVarG.i(1.41f, 1.41f);
                        gVarG.f(2.81f);
                        gVarG.h(2.1f, 9.15f);
                        gVarG.i(3.54f, 3.54f);
                        gVarG.i(0.71f, -0.71f);
                        gVarG.n(9.15f);
                        gVarG.i(1.41f, 1.41f);
                        gVarG.i(0.71f, -0.71f);
                        gVarG.i(1.78f, 1.78f);
                        gVarG.i(-7.41f, 7.41f);
                        gVarG.i(2.12f, 2.12f);
                        gVarG.h(16.34f, 9.79f);
                        gVarG.d(16.7f, 9.92f, 17.09f, 10.0f, 17.5f, 10.0f);
                        gVarG.c();
                        h1.e.a(eVar4, gVarG.f22978a, o0Var3);
                        fVarB2 = eVar4.b();
                        hj.f3913a = fVarB2;
                    }
                    C(fVarB2, of.k.f28735m, qf.c.b(new Object[]{P0(g6Var.f30670c)}, R.string.sst_mined, "Blocks mined: %1$s"), oVar, 48);
                    fVarB3 = pc.f4598b;
                    if (fVarB3 == null) {
                        h1.e eVar5 = new h1.e("Filled.Hiking", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i19 = h1.i0.f23008a;
                        d1.o0 o0Var4 = new d1.o0(d1.u.f19344b);
                        h1.g gVarG2 = com.google.android.recaptcha.internal.a.g(13.5f, 5.5f);
                        gVarG2.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVarG2.l(-0.9f, -2.0f, -2.0f, -2.0f);
                        gVarG2.l(-2.0f, 0.9f, -2.0f, 2.0f);
                        gVarG2.k(12.4f, 5.5f, 13.5f, 5.5f);
                        gVarG2.c();
                        gVarG2.j(17.5f, 10.78f);
                        gVarG2.e(-1.23f, -0.37f, -2.22f, -1.17f, -2.8f, -2.18f);
                        gVarG2.i(-1.0f, -1.6f);
                        gVarG2.e(-0.41f, -0.65f, -1.11f, -1.0f, -1.84f, -1.0f);
                        gVarG2.e(-0.78f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.59f, 0.5f, -1.78f, 1.44f);
                        gVarG2.k(7.0f, 23.0f, 7.0f, 23.0f);
                        gVarG2.g(2.1f);
                        gVarG2.i(1.8f, -8.0f);
                        gVarG2.i(2.1f, 2.0f);
                        gVarG2.o(6.0f);
                        gVarG2.g(2.0f);
                        gVarG2.o(-7.5f);
                        gVarG2.i(-2.1f, -2.0f);
                        gVarG2.i(0.6f, -3.0f);
                        gVarG2.e(1.0f, 1.15f, 2.41f, 2.01f, 4.0f, 2.34f);
                        gVarG2.n(23.0f);
                        gVarG2.f(19.0f);
                        gVarG2.n(9.0f);
                        gVarG2.g(-1.5f);
                        gVarG2.h(17.5f, 10.78f);
                        gVarG2.c();
                        gVarG2.j(7.43f, 13.13f);
                        gVarG2.i(-2.12f, -0.41f);
                        gVarG2.e(-0.54f, -0.11f, -0.9f, -0.63f, -0.79f, -1.17f);
                        gVarG2.i(0.76f, -3.93f);
                        gVarG2.e(0.21f, -1.08f, 1.26f, -1.79f, 2.34f, -1.58f);
                        gVarG2.i(1.16f, 0.23f);
                        gVarG2.h(7.43f, 13.13f);
                        gVarG2.c();
                        h1.e.a(eVar5, gVarG2.f22978a, o0Var4);
                        fVarB3 = eVar5.b();
                        pc.f4598b = fVarB3;
                    }
                    h1.f fVar5 = fVarB3;
                    long j14 = of.k.B;
                    j11 = g6Var.f30671d / ((long) 100);
                    if (j11 < 1000) {
                        strB = qf.c.b(new Object[]{P0(j11)}, R.string.sst_m, "%1$s m");
                    } else {
                        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.getDefault());
                        numberInstance.setMinimumFractionDigits(1);
                        numberInstance.setMaximumFractionDigits(1);
                        strB = qf.c.b(new Object[]{numberInstance.format(j11 / 1000.0d)}, R.string.sst_km, "%1$s km");
                    }
                    oVar2 = oVar;
                    C(fVar5, j14, qf.c.b(new Object[]{strB}, R.string.sst_distance, "Distance: %1$s"), oVar2, 48);
                    z2 = true;
                    z8 = false;
                    l.c.w(oVar2, false, true, false, false);
                    oVar2.s(false);
                } else {
                    z8 = false;
                    oVar2.W(-130785088);
                    oVar2.s(false);
                }
                l.c.w(oVar2, z8, z2, z8, z8);
            }
            l.c.r(i16, oVar2, i16, hVar5);
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.f fVar6 = x0.b.F;
            x.f fVar7 = new x.f(10);
            oVar2.W(693286680);
            q1.h0 h0VarA5 = x.a1.a(fVar7, fVar6, oVar2);
            oVar2.W(-1323940314);
            i11 = oVar2.P;
            l0.e1 e1VarO6 = oVar2.o();
            lVar = x0.l.f35300a;
            t0.a aVarH6 = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA5, hVar3, oVar2);
            l0.p.V(e1VarO6, hVar4, oVar2);
            if (oVar2.O) {
                l.c.r(i11, oVar2, i11, hVar5);
            } else {
                l.c.r(i11, oVar2, i11, hVar5);
            }
            l.c.v(oVar2, aVarH6, oVar2, 0, 2058660585);
            j0(i4, (i15 << 3) & 112, p5Var.f30937a, oVar2);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar2.W(-483455358);
            x.b bVar2 = x.i.f35176c;
            q1.h0 h0VarA6 = x.s.a(bVar2, eVar, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            l0.e1 e1VarO7 = oVar2.o();
            t0.a aVarH7 = q1.v0.h(layoutWeightElement2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA6, hVar3, oVar2);
            l0.p.V(e1VarO7, hVar4, oVar2);
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar5);
            } else {
                l.c.r(i12, oVar2, i12, hVar5);
            }
            l.c.v(oVar2, aVarH7, oVar2, 0, 2058660585);
            String str2 = p5Var.f30937a;
            l0.i2 i2Var2 = j0.d7.f24060a;
            a2.b0 b0Var3 = ((j0.c7) oVar2.l(i2Var2)).f24015i;
            f2.s sVar2 = f2.s.D;
            f11 = f10;
            z2 = true;
            j0.a7.b(str2, null, of.k.f28742t, 0L, sVar2, null, 0L, null, 0L, 2, false, 1, 0, b0Var3, oVar, 196992, 3120, 55258);
            String strB3 = qf.c.b(new Object[]{U0(p5Var.f30940d, j10)}, R.string.sst_last_online, "Last online: %1$s");
            a2.b0 b0Var4 = ((j0.c7) oVar.l(i2Var2)).f24017l;
            long j15 = of.k.f28743u;
            j0.a7.b(strB3, null, j15, 0L, null, null, 0L, null, 0L, 0, false, 2, 0, b0Var4, oVar, 384, 3072, 57338);
            l.c.w(oVar, false, true, false, false);
            x0.e eVar6 = x0.b.J;
            oVar.W(-483455358);
            q1.h0 h0VarA7 = x.s.a(bVar2, eVar6, oVar);
            oVar.W(-1323940314);
            i13 = oVar.P;
            l0.e1 e1VarO8 = oVar.o();
            t0.a aVarH8 = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                iVar = iVar3;
                oVar.n(iVar);
            } else {
                iVar = iVar3;
                oVar.l0();
            }
            l0.p.V(h0VarA7, hVar3, oVar);
            l0.p.V(e1VarO8, hVar4, oVar);
            if (oVar.O) {
                hVar = hVar5;
                l.c.r(i13, oVar, i13, hVar);
            } else {
                hVar = hVar5;
                l.c.r(i13, oVar, i13, hVar);
            }
            l.c.v(oVar, aVarH8, oVar, 0, 2058660585);
            hVar2 = hVar;
            iVar2 = iVar;
            j0.a7.b(M0(p5Var.f30938b), null, of.k.f28729f, 0L, sVar2, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar.l(i2Var2)).f24015i, oVar, 196992, 3072, 57306);
            j0.a7.b(qf.c.b(new Object[]{P0(p5Var.f30939c)}, R.string.sst_joins, "Joins: %1$s"), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar.l(i2Var2)).f24017l, oVar, 384, 3072, 57338);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            l.c.w(oVar2, false, true, false, false);
            if (g6Var != null) {
                oVar2.W(-142786697);
                x0.o oVarN2 = androidx.compose.foundation.layout.a.n(lVar, 50, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                x.f fVar8 = new x.f(f11);
                x.f fVar9 = new x.f(f11);
                oVar2.W(1098475987);
                x.e0 e0VarC2 = x.c0.c(fVar8, fVar9, oVar2);
                oVar2.W(-1323940314);
                i14 = oVar2.P;
                l0.e1 e1VarO9 = oVar2.o();
                t0.a aVarH9 = q1.v0.h(oVarN2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(e0VarC2, hVar3, oVar2);
                l0.p.V(e1VarO9, hVar4, oVar2);
                if (oVar2.O) {
                    l.c.r(i14, oVar2, i14, hVar2);
                } else {
                    l.c.r(i14, oVar2, i14, hVar2);
                }
                l.c.v(oVar2, aVarH9, oVar2, 0, 2058660585);
                fVarB = androidx.room.p0.f1723b;
                if (fVarB == null) {
                    h1.e eVar7 = new h1.e("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i110 = h1.i0.f23008a;
                    d1.o0 o0Var5 = new d1.o0(d1.u.f19344b);
                    h1.g gVar2 = new h1.g(0);
                    gVar2.j(12.0f, 21.35f);
                    gVar2.i(-1.45f, -1.32f);
                    gVar2.d(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
                    gVar2.d(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
                    gVar2.e(1.74f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.41f, 0.81f, 4.5f, 2.09f);
                    gVar2.d(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
                    gVar2.d(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
                    gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
                    gVar2.h(12.0f, 21.35f);
                    gVar2.c();
                    h1.e.a(eVar7, gVar2.f22978a, o0Var5);
                    fVarB = eVar7.b();
                    androidx.room.p0.f1723b = fVarB;
                }
                C(fVarB, of.k.f28739q, qf.c.b(new Object[]{P0(g6Var.f30668a)}, R.string.sst_deaths, "Deaths: %1$s"), oVar2, 48);
                C(cf.e1.v(), of.k.f28737o, qf.c.b(new Object[]{P0(g6Var.f30669b)}, R.string.sst_kills, "Mobs killed: %1$s"), oVar, 48);
                fVarB2 = hj.f3913a;
                if (fVarB2 == null) {
                    h1.e eVar8 = new h1.e("Filled.Construction", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i111 = h1.i0.f23008a;
                    long j16 = d1.u.f19344b;
                    d1.o0 o0Var6 = new d1.o0(j16);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new h1.o(13.783f, 15.172f));
                    arrayList2.add(new h1.v(2.121f, -2.121f));
                    arrayList2.add(new h1.v(5.996f, 5.996f));
                    arrayList2.add(new h1.v(-2.121f, 2.121f));
                    arrayList2.add(h1.k.f23016c);
                    h1.e.a(eVar8, arrayList2, o0Var6);
                    d1.o0 o0Var7 = new d1.o0(j16);
                    h1.g gVarG3 = com.google.android.recaptcha.internal.a.g(17.5f, 10.0f);
                    gVarG3.e(1.93f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.5f, -1.57f, 3.5f, -3.5f);
                    gVarG3.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.58f, -0.16f, -1.12f, -0.41f, -1.6f);
                    gVarG3.i(-2.7f, 2.7f);
                    gVarG3.h(16.4f, 6.11f);
                    gVarG3.i(2.7f, -2.7f);
                    gVarG3.d(18.62f, 3.16f, 18.08f, 3.0f, 17.5f, 3.0f);
                    gVarG3.d(15.57f, 3.0f, 14.0f, 4.57f, 14.0f, 6.5f);
                    gVarG3.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.41f, 0.08f, 0.8f, 0.21f, 1.16f);
                    gVarG3.i(-1.85f, 1.85f);
                    gVarG3.i(-1.78f, -1.78f);
                    gVarG3.i(0.71f, -0.71f);
                    gVarG3.h(9.88f, 5.61f);
                    gVarG3.h(12.0f, 3.49f);
                    gVarG3.e(-1.17f, -1.17f, -3.07f, -1.17f, -4.24f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    gVarG3.h(4.22f, 7.03f);
                    gVarG3.i(1.41f, 1.41f);
                    gVarG3.f(2.81f);
                    gVarG3.h(2.1f, 9.15f);
                    gVarG3.i(3.54f, 3.54f);
                    gVarG3.i(0.71f, -0.71f);
                    gVarG3.n(9.15f);
                    gVarG3.i(1.41f, 1.41f);
                    gVarG3.i(0.71f, -0.71f);
                    gVarG3.i(1.78f, 1.78f);
                    gVarG3.i(-7.41f, 7.41f);
                    gVarG3.i(2.12f, 2.12f);
                    gVarG3.h(16.34f, 9.79f);
                    gVarG3.d(16.7f, 9.92f, 17.09f, 10.0f, 17.5f, 10.0f);
                    gVarG3.c();
                    h1.e.a(eVar8, gVarG3.f22978a, o0Var7);
                    fVarB2 = eVar8.b();
                    hj.f3913a = fVarB2;
                }
                C(fVarB2, of.k.f28735m, qf.c.b(new Object[]{P0(g6Var.f30670c)}, R.string.sst_mined, "Blocks mined: %1$s"), oVar, 48);
                fVarB3 = pc.f4598b;
                if (fVarB3 == null) {
                    h1.e eVar9 = new h1.e("Filled.Hiking", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i112 = h1.i0.f23008a;
                    d1.o0 o0Var8 = new d1.o0(d1.u.f19344b);
                    h1.g gVarG4 = com.google.android.recaptcha.internal.a.g(13.5f, 5.5f);
                    gVarG4.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                    gVarG4.l(-0.9f, -2.0f, -2.0f, -2.0f);
                    gVarG4.l(-2.0f, 0.9f, -2.0f, 2.0f);
                    gVarG4.k(12.4f, 5.5f, 13.5f, 5.5f);
                    gVarG4.c();
                    gVarG4.j(17.5f, 10.78f);
                    gVarG4.e(-1.23f, -0.37f, -2.22f, -1.17f, -2.8f, -2.18f);
                    gVarG4.i(-1.0f, -1.6f);
                    gVarG4.e(-0.41f, -0.65f, -1.11f, -1.0f, -1.84f, -1.0f);
                    gVarG4.e(-0.78f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.59f, 0.5f, -1.78f, 1.44f);
                    gVarG4.k(7.0f, 23.0f, 7.0f, 23.0f);
                    gVarG4.g(2.1f);
                    gVarG4.i(1.8f, -8.0f);
                    gVarG4.i(2.1f, 2.0f);
                    gVarG4.o(6.0f);
                    gVarG4.g(2.0f);
                    gVarG4.o(-7.5f);
                    gVarG4.i(-2.1f, -2.0f);
                    gVarG4.i(0.6f, -3.0f);
                    gVarG4.e(1.0f, 1.15f, 2.41f, 2.01f, 4.0f, 2.34f);
                    gVarG4.n(23.0f);
                    gVarG4.f(19.0f);
                    gVarG4.n(9.0f);
                    gVarG4.g(-1.5f);
                    gVarG4.h(17.5f, 10.78f);
                    gVarG4.c();
                    gVarG4.j(7.43f, 13.13f);
                    gVarG4.i(-2.12f, -0.41f);
                    gVarG4.e(-0.54f, -0.11f, -0.9f, -0.63f, -0.79f, -1.17f);
                    gVarG4.i(0.76f, -3.93f);
                    gVarG4.e(0.21f, -1.08f, 1.26f, -1.79f, 2.34f, -1.58f);
                    gVarG4.i(1.16f, 0.23f);
                    gVarG4.h(7.43f, 13.13f);
                    gVarG4.c();
                    h1.e.a(eVar9, gVarG4.f22978a, o0Var8);
                    fVarB3 = eVar9.b();
                    pc.f4598b = fVarB3;
                }
                h1.f fVar10 = fVarB3;
                long j17 = of.k.B;
                j11 = g6Var.f30671d / ((long) 100);
                if (j11 < 1000) {
                    strB = qf.c.b(new Object[]{P0(j11)}, R.string.sst_m, "%1$s m");
                } else {
                    NumberFormat numberInstance2 = NumberFormat.getNumberInstance(Locale.getDefault());
                    numberInstance2.setMinimumFractionDigits(1);
                    numberInstance2.setMaximumFractionDigits(1);
                    strB = qf.c.b(new Object[]{numberInstance2.format(j11 / 1000.0d)}, R.string.sst_km, "%1$s km");
                }
                oVar2 = oVar;
                C(fVar10, j17, qf.c.b(new Object[]{strB}, R.string.sst_distance, "Distance: %1$s"), oVar2, 48);
                z2 = true;
                z8 = false;
                l.c.w(oVar2, false, true, false, false);
                oVar2.s(false);
            } else {
                z8 = false;
                oVar2.W(-130785088);
                oVar2.s(false);
            }
            l.c.w(oVar2, z8, z2, z8, z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(i4, p5Var, g6Var, j10, i10) { // from class: lf.j6

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f27085a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ qf.p5 f27086b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ qf.g6 f27087c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f27088d;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    x.k0(this.f27085a, this.f27086b, this.f27087c, this.f27088d, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0289  */
    /* JADX WARN: Code duplicated, block: B:105:0x028e  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x02db  */
    /* JADX WARN: Code duplicated, block: B:118:0x0303  */
    /* JADX WARN: Code duplicated, block: B:122:0x031c  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x011e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0229  */
    /* JADX WARN: Code duplicated, block: B:89:0x022d  */
    /* JADX WARN: Code duplicated, block: B:92:0x023a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0248  */
    /* JADX WARN: Code duplicated, block: B:99:0x025d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static final void l(String project, String author, String str, String str2, boolean z2, boolean z8, l0.o oVar, int i4, int i10) throws Throwable {
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        boolean z13;
        t1.r0 r0Var;
        x0.l lVar;
        int i13;
        kg.a aVar;
        s1.h hVar;
        s1.h hVar2;
        s1.h hVar3;
        kg.a aVar2;
        s1.h hVar4;
        Integer num;
        s1.h hVar5;
        s1.h hVar6;
        t1.r0 r0Var2;
        Object obj;
        ?? r7;
        l0.o oVar2;
        l0.o oVar3;
        String str3;
        boolean z14;
        boolean z15;
        boolean z16;
        int i14;
        t1.r0 r0Var3;
        boolean zI;
        Object objM;
        Object obj2;
        boolean zI2;
        Object objM2;
        Context context;
        String str4;
        Object objI;
        l0.o oVar4;
        l0.i1 i1VarW;
        l0.o oVar5 = oVar;
        Object obj3 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(project, "project");
        kotlin.jvm.internal.m.f(author, "author");
        oVar5.X(-1783608308);
        int i15 = (oVar5.g(project) ? 4 : 2) | i4 | (oVar5.g(author) ? 32 : 16);
        if ((i4 & 384) == 0) {
            i15 |= oVar5.g(str) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i15 |= oVar5.g(str2) ? 2048 : 1024;
        }
        int i16 = i10 & 16;
        if (i16 == 0) {
            if ((i4 & 24576) == 0) {
                z10 = z2;
                i15 |= oVar5.h(z10) ? 16384 : 8192;
            }
            i11 = i10 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z11 = z8;
                    if (oVar5.h(z11)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i15 |= i12;
                }
                if ((i15 & 74899) == 74898 || !oVar5.E()) {
                    if (i16 != 0) {
                        z12 = true;
                    } else {
                        z12 = z10;
                    }
                    if (i11 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
                    lVar = x0.l.f35300a;
                    x0.o oVarA = t1.f0.A(lVar, "cf_notice");
                    x.d dVar = x.i.f35174a;
                    q1.h0 h0VarA = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
                    oVar5.W(-1323940314);
                    i13 = oVar5.P;
                    l0.e1 e1VarO = oVar5.o();
                    s1.k.f31854y.getClass();
                    aVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarA);
                    oVar5.Z();
                    if (oVar5.O) {
                        oVar5.n(aVar);
                    } else {
                        oVar5.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar5);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar5);
                    hVar3 = s1.j.f31848g;
                    if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar5, i13, hVar3);
                    }
                    l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                    if (z13) {
                        oVar5.W(52688952);
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.cf_third_party);
                            } catch (Throwable th2) {
                                objI = cf.n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str4 = (String) objI;
                            if (str4 == null) {
                                str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                            }
                        } else {
                            str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                        }
                        num = 0;
                        hVar4 = hVar3;
                        hVar5 = hVar2;
                        hVar6 = hVar;
                        r7 = 0;
                        obj = obj3;
                        aVar2 = aVar;
                        r0Var2 = r0Var;
                        j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                        l0.o oVar6 = oVar;
                        oVar6.s(false);
                        oVar2 = oVar6;
                    } else {
                        aVar2 = aVar;
                        hVar4 = hVar3;
                        num = 0;
                        hVar5 = hVar2;
                        hVar6 = hVar;
                        r0Var2 = r0Var;
                        obj = obj3;
                        r7 = 0;
                        oVar5.W(52881152);
                        oVar5.s(false);
                        oVar2 = oVar5;
                    }
                    j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                    oVar3 = oVar;
                    if (z12) {
                        oVar3.W(-1660854483);
                        x.e0 e0VarC = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                        oVar3.W(-1323940314);
                        i14 = oVar3.P;
                        l0.e1 e1VarO2 = oVar3.o();
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(aVar2);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(e0VarC, hVar6, oVar3);
                        l0.p.V(e1VarO2, hVar5, oVar3);
                        if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar3, i14, hVar4);
                        }
                        l.c.v(oVar3, aVarH2, oVar3, num, 2058660585);
                        if (str == null) {
                            oVar3.W(689620849);
                            oVar3.s(r7);
                            str3 = str;
                            obj2 = obj;
                            r0Var3 = r0Var2;
                        } else {
                            oVar3.W(689620850);
                            oVar3.W(-1746271574);
                            r0Var3 = r0Var2;
                            str3 = str;
                            zI = oVar3.i(r0Var3) | oVar3.g(str3);
                            objM = oVar3.M();
                            if (zI) {
                                obj2 = obj;
                            } else {
                                obj2 = obj;
                                if (objM == obj2) {
                                }
                                oVar3.s(r7);
                                of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                                oVar3.s(r7);
                            }
                            objM = new b0(r0Var3, str3, r7);
                            oVar3.i0(objM);
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        }
                        if (str2 == null) {
                            oVar3.W(689792744);
                            oVar3.s(r7);
                            z14 = true;
                        } else {
                            oVar3.W(689792745);
                            oVar3.W(-1746271574);
                            zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                            objM2 = oVar3.M();
                            if (!zI2 || objM2 == obj2) {
                                z14 = true;
                                objM2 = new b0(r0Var3, str2, 1);
                                oVar3.i0(objM2);
                            } else {
                                z14 = true;
                            }
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        }
                        l.c.w(oVar3, r7, z14, r7, r7);
                        oVar3.s(r7);
                    } else {
                        str3 = str;
                        z14 = true;
                        oVar3.W(53528928);
                        oVar3.s(r7);
                    }
                    l.c.w(oVar3, r7, z14, r7, r7);
                    z15 = z12;
                    z16 = z13;
                    oVar4 = oVar3;
                } else {
                    oVar5.Q();
                    str3 = str;
                    z15 = z10;
                    z16 = z11;
                    oVar4 = oVar5;
                }
                i1VarW = oVar4.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new ef.o0(project, author, str3, str2, z15, z16, i4, i10);
                }
            }
            i15 |= 196608;
            z11 = z8;
            if ((i15 & 74899) == 74898) {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if (i11 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
                lVar = x0.l.f35300a;
                x0.o oVarA2 = t1.f0.A(lVar, "cf_notice");
                x.d dVar2 = x.i.f35174a;
                q1.h0 h0VarA2 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
                oVar5.W(-1323940314);
                i13 = oVar5.P;
                l0.e1 e1VarO3 = oVar5.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH3 = q1.v0.h(oVarA2);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(aVar);
                } else {
                    oVar5.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarA2, hVar, oVar5);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO3, hVar2, oVar5);
                hVar3 = s1.j.f31848g;
                if (oVar5.O) {
                    l.c.r(i13, oVar5, i13, hVar3);
                } else {
                    l.c.r(i13, oVar5, i13, hVar3);
                }
                l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                if (z13) {
                    oVar5.W(52688952);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_third_party);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str4 = (String) objI;
                        if (str4 == null) {
                            str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                        }
                    } else {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                    num = 0;
                    hVar4 = hVar3;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r7 = 0;
                    obj = obj3;
                    aVar2 = aVar;
                    r0Var2 = r0Var;
                    j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l0.o oVar7 = oVar;
                    oVar7.s(false);
                    oVar2 = oVar7;
                } else {
                    aVar2 = aVar;
                    hVar4 = hVar3;
                    num = 0;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r0Var2 = r0Var;
                    obj = obj3;
                    r7 = 0;
                    oVar5.W(52881152);
                    oVar5.s(false);
                    oVar2 = oVar5;
                }
                j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                oVar3 = oVar;
                if (z12) {
                    oVar3.W(-1660854483);
                    x.e0 e0VarC2 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                    oVar3.W(-1323940314);
                    i14 = oVar3.P;
                    l0.e1 e1VarO4 = oVar3.o();
                    t0.a aVarH4 = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(aVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(e0VarC2, hVar6, oVar3);
                    l0.p.V(e1VarO4, hVar5, oVar3);
                    if (oVar3.O) {
                        l.c.r(i14, oVar3, i14, hVar4);
                    } else {
                        l.c.r(i14, oVar3, i14, hVar4);
                    }
                    l.c.v(oVar3, aVarH4, oVar3, num, 2058660585);
                    if (str == null) {
                        oVar3.W(689620849);
                        oVar3.s(r7);
                        str3 = str;
                        obj2 = obj;
                        r0Var3 = r0Var2;
                    } else {
                        oVar3.W(689620850);
                        oVar3.W(-1746271574);
                        r0Var3 = r0Var2;
                        str3 = str;
                        zI = oVar3.i(r0Var3) | oVar3.g(str3);
                        objM = oVar3.M();
                        if (zI) {
                            obj2 = obj;
                            if (objM == obj2) {
                            }
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        } else {
                            obj2 = obj;
                        }
                        objM = new b0(r0Var3, str3, r7);
                        oVar3.i0(objM);
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    if (str2 == null) {
                        oVar3.W(689792744);
                        oVar3.s(r7);
                        z14 = true;
                    } else {
                        oVar3.W(689792745);
                        oVar3.W(-1746271574);
                        zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                        objM2 = oVar3.M();
                        if (zI2) {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        } else {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    l.c.w(oVar3, r7, z14, r7, r7);
                    oVar3.s(r7);
                } else {
                    str3 = str;
                    z14 = true;
                    oVar3.W(53528928);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                z15 = z12;
                z16 = z13;
                oVar4 = oVar3;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if (i11 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
                lVar = x0.l.f35300a;
                x0.o oVarA3 = t1.f0.A(lVar, "cf_notice");
                x.d dVar3 = x.i.f35174a;
                q1.h0 h0VarA3 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
                oVar5.W(-1323940314);
                i13 = oVar5.P;
                l0.e1 e1VarO5 = oVar5.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH5 = q1.v0.h(oVarA3);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(aVar);
                } else {
                    oVar5.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarA3, hVar, oVar5);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO5, hVar2, oVar5);
                hVar3 = s1.j.f31848g;
                if (oVar5.O) {
                    l.c.r(i13, oVar5, i13, hVar3);
                } else {
                    l.c.r(i13, oVar5, i13, hVar3);
                }
                l.c.v(oVar5, aVarH5, oVar5, 0, 2058660585);
                if (z13) {
                    oVar5.W(52688952);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_third_party);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str4 = (String) objI;
                        if (str4 == null) {
                            str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                        }
                    } else {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                    num = 0;
                    hVar4 = hVar3;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r7 = 0;
                    obj = obj3;
                    aVar2 = aVar;
                    r0Var2 = r0Var;
                    j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l0.o oVar8 = oVar;
                    oVar8.s(false);
                    oVar2 = oVar8;
                } else {
                    aVar2 = aVar;
                    hVar4 = hVar3;
                    num = 0;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r0Var2 = r0Var;
                    obj = obj3;
                    r7 = 0;
                    oVar5.W(52881152);
                    oVar5.s(false);
                    oVar2 = oVar5;
                }
                j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                oVar3 = oVar;
                if (z12) {
                    oVar3.W(-1660854483);
                    x.e0 e0VarC3 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                    oVar3.W(-1323940314);
                    i14 = oVar3.P;
                    l0.e1 e1VarO6 = oVar3.o();
                    t0.a aVarH6 = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(aVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(e0VarC3, hVar6, oVar3);
                    l0.p.V(e1VarO6, hVar5, oVar3);
                    if (oVar3.O) {
                        l.c.r(i14, oVar3, i14, hVar4);
                    } else {
                        l.c.r(i14, oVar3, i14, hVar4);
                    }
                    l.c.v(oVar3, aVarH6, oVar3, num, 2058660585);
                    if (str == null) {
                        oVar3.W(689620849);
                        oVar3.s(r7);
                        str3 = str;
                        obj2 = obj;
                        r0Var3 = r0Var2;
                    } else {
                        oVar3.W(689620850);
                        oVar3.W(-1746271574);
                        r0Var3 = r0Var2;
                        str3 = str;
                        zI = oVar3.i(r0Var3) | oVar3.g(str3);
                        objM = oVar3.M();
                        if (zI) {
                            obj2 = obj;
                            if (objM == obj2) {
                            }
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        } else {
                            obj2 = obj;
                        }
                        objM = new b0(r0Var3, str3, r7);
                        oVar3.i0(objM);
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    if (str2 == null) {
                        oVar3.W(689792744);
                        oVar3.s(r7);
                        z14 = true;
                    } else {
                        oVar3.W(689792745);
                        oVar3.W(-1746271574);
                        zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                        objM2 = oVar3.M();
                        if (zI2) {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        } else {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    l.c.w(oVar3, r7, z14, r7, r7);
                    oVar3.s(r7);
                } else {
                    str3 = str;
                    z14 = true;
                    oVar3.W(53528928);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                z15 = z12;
                z16 = z13;
                oVar4 = oVar3;
            }
            i1VarW = oVar4.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(project, author, str3, str2, z15, z16, i4, i10);
            }
        }
        i15 |= 24576;
        z10 = z2;
        i11 = i10 & 32;
        if (i11 != 0) {
            if ((196608 & i4) == 0) {
                z11 = z8;
                if (oVar5.h(z11)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i15 |= i12;
            }
            if ((i15 & 74899) == 74898) {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if (i11 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
                lVar = x0.l.f35300a;
                x0.o oVarA4 = t1.f0.A(lVar, "cf_notice");
                x.d dVar4 = x.i.f35174a;
                q1.h0 h0VarA4 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
                oVar5.W(-1323940314);
                i13 = oVar5.P;
                l0.e1 e1VarO7 = oVar5.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH7 = q1.v0.h(oVarA4);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(aVar);
                } else {
                    oVar5.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarA4, hVar, oVar5);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO7, hVar2, oVar5);
                hVar3 = s1.j.f31848g;
                if (oVar5.O) {
                    l.c.r(i13, oVar5, i13, hVar3);
                } else {
                    l.c.r(i13, oVar5, i13, hVar3);
                }
                l.c.v(oVar5, aVarH7, oVar5, 0, 2058660585);
                if (z13) {
                    oVar5.W(52688952);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_third_party);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str4 = (String) objI;
                        if (str4 == null) {
                            str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                        }
                    } else {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                    num = 0;
                    hVar4 = hVar3;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r7 = 0;
                    obj = obj3;
                    aVar2 = aVar;
                    r0Var2 = r0Var;
                    j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l0.o oVar9 = oVar;
                    oVar9.s(false);
                    oVar2 = oVar9;
                } else {
                    aVar2 = aVar;
                    hVar4 = hVar3;
                    num = 0;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r0Var2 = r0Var;
                    obj = obj3;
                    r7 = 0;
                    oVar5.W(52881152);
                    oVar5.s(false);
                    oVar2 = oVar5;
                }
                j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                oVar3 = oVar;
                if (z12) {
                    oVar3.W(-1660854483);
                    x.e0 e0VarC4 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                    oVar3.W(-1323940314);
                    i14 = oVar3.P;
                    l0.e1 e1VarO8 = oVar3.o();
                    t0.a aVarH8 = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(aVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(e0VarC4, hVar6, oVar3);
                    l0.p.V(e1VarO8, hVar5, oVar3);
                    if (oVar3.O) {
                        l.c.r(i14, oVar3, i14, hVar4);
                    } else {
                        l.c.r(i14, oVar3, i14, hVar4);
                    }
                    l.c.v(oVar3, aVarH8, oVar3, num, 2058660585);
                    if (str == null) {
                        oVar3.W(689620849);
                        oVar3.s(r7);
                        str3 = str;
                        obj2 = obj;
                        r0Var3 = r0Var2;
                    } else {
                        oVar3.W(689620850);
                        oVar3.W(-1746271574);
                        r0Var3 = r0Var2;
                        str3 = str;
                        zI = oVar3.i(r0Var3) | oVar3.g(str3);
                        objM = oVar3.M();
                        if (zI) {
                            obj2 = obj;
                            if (objM == obj2) {
                            }
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        } else {
                            obj2 = obj;
                        }
                        objM = new b0(r0Var3, str3, r7);
                        oVar3.i0(objM);
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    if (str2 == null) {
                        oVar3.W(689792744);
                        oVar3.s(r7);
                        z14 = true;
                    } else {
                        oVar3.W(689792745);
                        oVar3.W(-1746271574);
                        zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                        objM2 = oVar3.M();
                        if (zI2) {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        } else {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    l.c.w(oVar3, r7, z14, r7, r7);
                    oVar3.s(r7);
                } else {
                    str3 = str;
                    z14 = true;
                    oVar3.W(53528928);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                z15 = z12;
                z16 = z13;
                oVar4 = oVar3;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z10;
                }
                if (i11 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
                lVar = x0.l.f35300a;
                x0.o oVarA5 = t1.f0.A(lVar, "cf_notice");
                x.d dVar5 = x.i.f35174a;
                q1.h0 h0VarA5 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
                oVar5.W(-1323940314);
                i13 = oVar5.P;
                l0.e1 e1VarO9 = oVar5.o();
                s1.k.f31854y.getClass();
                aVar = s1.j.f31843b;
                t0.a aVarH9 = q1.v0.h(oVarA5);
                oVar5.Z();
                if (oVar5.O) {
                    oVar5.n(aVar);
                } else {
                    oVar5.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarA5, hVar, oVar5);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO9, hVar2, oVar5);
                hVar3 = s1.j.f31848g;
                if (oVar5.O) {
                    l.c.r(i13, oVar5, i13, hVar3);
                } else {
                    l.c.r(i13, oVar5, i13, hVar3);
                }
                l.c.v(oVar5, aVarH9, oVar5, 0, 2058660585);
                if (z13) {
                    oVar5.W(52688952);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.cf_third_party);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str4 = (String) objI;
                        if (str4 == null) {
                            str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                        }
                    } else {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                    num = 0;
                    hVar4 = hVar3;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r7 = 0;
                    obj = obj3;
                    aVar2 = aVar;
                    r0Var2 = r0Var;
                    j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l0.o oVar10 = oVar;
                    oVar10.s(false);
                    oVar2 = oVar10;
                } else {
                    aVar2 = aVar;
                    hVar4 = hVar3;
                    num = 0;
                    hVar5 = hVar2;
                    hVar6 = hVar;
                    r0Var2 = r0Var;
                    obj = obj3;
                    r7 = 0;
                    oVar5.W(52881152);
                    oVar5.s(false);
                    oVar2 = oVar5;
                }
                j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                oVar3 = oVar;
                if (z12) {
                    oVar3.W(-1660854483);
                    x.e0 e0VarC5 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                    oVar3.W(-1323940314);
                    i14 = oVar3.P;
                    l0.e1 e1VarO10 = oVar3.o();
                    t0.a aVarH10 = q1.v0.h(lVar);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(aVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(e0VarC5, hVar6, oVar3);
                    l0.p.V(e1VarO10, hVar5, oVar3);
                    if (oVar3.O) {
                        l.c.r(i14, oVar3, i14, hVar4);
                    } else {
                        l.c.r(i14, oVar3, i14, hVar4);
                    }
                    l.c.v(oVar3, aVarH10, oVar3, num, 2058660585);
                    if (str == null) {
                        oVar3.W(689620849);
                        oVar3.s(r7);
                        str3 = str;
                        obj2 = obj;
                        r0Var3 = r0Var2;
                    } else {
                        oVar3.W(689620850);
                        oVar3.W(-1746271574);
                        r0Var3 = r0Var2;
                        str3 = str;
                        zI = oVar3.i(r0Var3) | oVar3.g(str3);
                        objM = oVar3.M();
                        if (zI) {
                            obj2 = obj;
                            if (objM == obj2) {
                            }
                            oVar3.s(r7);
                            of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                            oVar3.s(r7);
                        } else {
                            obj2 = obj;
                        }
                        objM = new b0(r0Var3, str3, r7);
                        oVar3.i0(objM);
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    if (str2 == null) {
                        oVar3.W(689792744);
                        oVar3.s(r7);
                        z14 = true;
                    } else {
                        oVar3.W(689792745);
                        oVar3.W(-1746271574);
                        zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                        objM2 = oVar3.M();
                        if (zI2) {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        } else {
                            z14 = true;
                            objM2 = new b0(r0Var3, str2, 1);
                            oVar3.i0(objM2);
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    }
                    l.c.w(oVar3, r7, z14, r7, r7);
                    oVar3.s(r7);
                } else {
                    str3 = str;
                    z14 = true;
                    oVar3.W(53528928);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                z15 = z12;
                z16 = z13;
                oVar4 = oVar3;
            }
            i1VarW = oVar4.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(project, author, str3, str2, z15, z16, i4, i10);
            }
        }
        i15 |= 196608;
        z11 = z8;
        if ((i15 & 74899) == 74898) {
            if (i16 != 0) {
                z12 = true;
            } else {
                z12 = z10;
            }
            if (i11 != 0) {
                z13 = true;
            } else {
                z13 = z11;
            }
            r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
            lVar = x0.l.f35300a;
            x0.o oVarA6 = t1.f0.A(lVar, "cf_notice");
            x.d dVar6 = x.i.f35174a;
            q1.h0 h0VarA6 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
            oVar5.W(-1323940314);
            i13 = oVar5.P;
            l0.e1 e1VarO11 = oVar5.o();
            s1.k.f31854y.getClass();
            aVar = s1.j.f31843b;
            t0.a aVarH11 = q1.v0.h(oVarA6);
            oVar5.Z();
            if (oVar5.O) {
                oVar5.n(aVar);
            } else {
                oVar5.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarA6, hVar, oVar5);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO11, hVar2, oVar5);
            hVar3 = s1.j.f31848g;
            if (oVar5.O) {
                l.c.r(i13, oVar5, i13, hVar3);
            } else {
                l.c.r(i13, oVar5, i13, hVar3);
            }
            l.c.v(oVar5, aVarH11, oVar5, 0, 2058660585);
            if (z13) {
                oVar5.W(52688952);
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.cf_third_party);
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str4 = (String) objI;
                    if (str4 == null) {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                } else {
                    str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                }
                num = 0;
                hVar4 = hVar3;
                hVar5 = hVar2;
                hVar6 = hVar;
                r7 = 0;
                obj = obj3;
                aVar2 = aVar;
                r0Var2 = r0Var;
                j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                l0.o oVar11 = oVar;
                oVar11.s(false);
                oVar2 = oVar11;
            } else {
                aVar2 = aVar;
                hVar4 = hVar3;
                num = 0;
                hVar5 = hVar2;
                hVar6 = hVar;
                r0Var2 = r0Var;
                obj = obj3;
                r7 = 0;
                oVar5.W(52881152);
                oVar5.s(false);
                oVar2 = oVar5;
            }
            j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
            oVar3 = oVar;
            if (z12) {
                oVar3.W(-1660854483);
                x.e0 e0VarC6 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                oVar3.W(-1323940314);
                i14 = oVar3.P;
                l0.e1 e1VarO12 = oVar3.o();
                t0.a aVarH12 = q1.v0.h(lVar);
                oVar3.Z();
                if (oVar3.O) {
                    oVar3.n(aVar2);
                } else {
                    oVar3.l0();
                }
                l0.p.V(e0VarC6, hVar6, oVar3);
                l0.p.V(e1VarO12, hVar5, oVar3);
                if (oVar3.O) {
                    l.c.r(i14, oVar3, i14, hVar4);
                } else {
                    l.c.r(i14, oVar3, i14, hVar4);
                }
                l.c.v(oVar3, aVarH12, oVar3, num, 2058660585);
                if (str == null) {
                    oVar3.W(689620849);
                    oVar3.s(r7);
                    str3 = str;
                    obj2 = obj;
                    r0Var3 = r0Var2;
                } else {
                    oVar3.W(689620850);
                    oVar3.W(-1746271574);
                    r0Var3 = r0Var2;
                    str3 = str;
                    zI = oVar3.i(r0Var3) | oVar3.g(str3);
                    objM = oVar3.M();
                    if (zI) {
                        obj2 = obj;
                        if (objM == obj2) {
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    } else {
                        obj2 = obj;
                    }
                    objM = new b0(r0Var3, str3, r7);
                    oVar3.i0(objM);
                    oVar3.s(r7);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                    oVar3.s(r7);
                }
                if (str2 == null) {
                    oVar3.W(689792744);
                    oVar3.s(r7);
                    z14 = true;
                } else {
                    oVar3.W(689792745);
                    oVar3.W(-1746271574);
                    zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                    objM2 = oVar3.M();
                    if (zI2) {
                        z14 = true;
                        objM2 = new b0(r0Var3, str2, 1);
                        oVar3.i0(objM2);
                    } else {
                        z14 = true;
                        objM2 = new b0(r0Var3, str2, 1);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(r7);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                oVar3.s(r7);
            } else {
                str3 = str;
                z14 = true;
                oVar3.W(53528928);
                oVar3.s(r7);
            }
            l.c.w(oVar3, r7, z14, r7, r7);
            z15 = z12;
            z16 = z13;
            oVar4 = oVar3;
        } else {
            if (i16 != 0) {
                z12 = true;
            } else {
                z12 = z10;
            }
            if (i11 != 0) {
                z13 = true;
            } else {
                z13 = z11;
            }
            r0Var = (t1.r0) oVar5.l(t1.c1.f32543o);
            lVar = x0.l.f35300a;
            x0.o oVarA7 = t1.f0.A(lVar, "cf_notice");
            x.d dVar7 = x.i.f35174a;
            q1.h0 h0VarA7 = x.s.a(x8.b.e(2, oVar5, -483455358), x0.b.H, oVar5);
            oVar5.W(-1323940314);
            i13 = oVar5.P;
            l0.e1 e1VarO13 = oVar5.o();
            s1.k.f31854y.getClass();
            aVar = s1.j.f31843b;
            t0.a aVarH13 = q1.v0.h(oVarA7);
            oVar5.Z();
            if (oVar5.O) {
                oVar5.n(aVar);
            } else {
                oVar5.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarA7, hVar, oVar5);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO13, hVar2, oVar5);
            hVar3 = s1.j.f31848g;
            if (oVar5.O) {
                l.c.r(i13, oVar5, i13, hVar3);
            } else {
                l.c.r(i13, oVar5, i13, hVar3);
            }
            l.c.v(oVar5, aVarH13, oVar5, 0, 2058660585);
            if (z13) {
                oVar5.W(52688952);
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.cf_third_party);
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str4 = (String) objI;
                    if (str4 == null) {
                        str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                    }
                } else {
                    str4 = "Third-party content – not from McHost or Mojang/Microsoft.";
                }
                num = 0;
                hVar4 = hVar3;
                hVar5 = hVar2;
                hVar6 = hVar;
                r7 = 0;
                obj = obj3;
                aVar2 = aVar;
                r0Var2 = r0Var;
                j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar5.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                l0.o oVar12 = oVar;
                oVar12.s(false);
                oVar2 = oVar12;
            } else {
                aVar2 = aVar;
                hVar4 = hVar3;
                num = 0;
                hVar5 = hVar2;
                hVar6 = hVar;
                r0Var2 = r0Var;
                obj = obj3;
                r7 = 0;
                oVar5.W(52881152);
                oVar5.s(false);
                oVar2 = oVar5;
            }
            j0.a7.b(qf.c.b(new Object[]{project, author}, R.string.cf_attribution, "%1$s by %2$s · Data from CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
            oVar3 = oVar;
            if (z12) {
                oVar3.W(-1660854483);
                x.e0 e0VarC7 = x.c0.c(x8.b.e(4, oVar3, 1098475987), x.i.f35176c, oVar3);
                oVar3.W(-1323940314);
                i14 = oVar3.P;
                l0.e1 e1VarO14 = oVar3.o();
                t0.a aVarH14 = q1.v0.h(lVar);
                oVar3.Z();
                if (oVar3.O) {
                    oVar3.n(aVar2);
                } else {
                    oVar3.l0();
                }
                l0.p.V(e0VarC7, hVar6, oVar3);
                l0.p.V(e1VarO14, hVar5, oVar3);
                if (oVar3.O) {
                    l.c.r(i14, oVar3, i14, hVar4);
                } else {
                    l.c.r(i14, oVar3, i14, hVar4);
                }
                l.c.v(oVar3, aVarH14, oVar3, num, 2058660585);
                if (str == null) {
                    oVar3.W(689620849);
                    oVar3.s(r7);
                    str3 = str;
                    obj2 = obj;
                    r0Var3 = r0Var2;
                } else {
                    oVar3.W(689620850);
                    oVar3.W(-1746271574);
                    r0Var3 = r0Var2;
                    str3 = str;
                    zI = oVar3.i(r0Var3) | oVar3.g(str3);
                    objM = oVar3.M();
                    if (zI) {
                        obj2 = obj;
                        if (objM == obj2) {
                        }
                        oVar3.s(r7);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                        oVar3.s(r7);
                    } else {
                        obj2 = obj;
                    }
                    objM = new b0(r0Var3, str3, r7);
                    oVar3.i0(objM);
                    oVar3.s(r7);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, q.f27396o, oVar3, 805306368, 510);
                    oVar3.s(r7);
                }
                if (str2 == null) {
                    oVar3.W(689792744);
                    oVar3.s(r7);
                    z14 = true;
                } else {
                    oVar3.W(689792745);
                    oVar3.W(-1746271574);
                    zI2 = oVar3.i(r0Var3) | oVar3.g(str2);
                    objM2 = oVar3.M();
                    if (zI2) {
                        z14 = true;
                        objM2 = new b0(r0Var3, str2, 1);
                        oVar3.i0(objM2);
                    } else {
                        z14 = true;
                        objM2 = new b0(r0Var3, str2, 1);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(r7);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, q.f27399p, oVar3, 805306368, 510);
                    oVar3.s(r7);
                }
                l.c.w(oVar3, r7, z14, r7, r7);
                oVar3.s(r7);
            } else {
                str3 = str;
                z14 = true;
                oVar3.W(53528928);
                oVar3.s(r7);
            }
            l.c.w(oVar3, r7, z14, r7, r7);
            z15 = z12;
            z16 = z13;
            oVar4 = oVar3;
        }
        i1VarW = oVar4.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.o0(project, author, str3, str2, z15, z16, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01aa  */
    public static final void l0(String str, String str2, String str3, boolean z2, l0.o oVar, int i4) throws Throwable {
        boolean z8;
        String str4;
        Object objI;
        l0.o oVar2 = oVar;
        oVar2.X(1151910169);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(str2) ? 32 : 16) | (oVar2.g(str3) ? 256 : 128) | (oVar2.h(z2) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(12);
            x0.f fVar2 = x0.b.F;
            oVar2.W(693286680);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.a1.a(fVar, fVar2, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            jf.a.a(str, androidx.compose.foundation.layout.c.l(lVar, 40), oVar2, (i10 & 14) | 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(layoutWeightElement);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            l0.i2 i2Var = j0.d7.f24060a;
            j0.a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar2.l(i2Var)).f24014h, oVar, (i10 >> 3) & 14, 3120, 55294);
            long j10 = of.k.f28743u;
            j0.a7.b(str3, null, j10, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, ((i10 >> 6) & 14) | 384, 3120, 55290);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            if (z2) {
                oVar2.W(-1708620360);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_7bb4405cdf);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str4 = (String) objI;
                    if (str4 == null) {
                        str4 = "Installed";
                    }
                } else {
                    str4 = "Installed";
                }
                j0.a7.b(str4, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24019n, oVar, 384, 3072, 57338);
                oVar2 = oVar;
                z8 = false;
                oVar2.s(false);
            } else {
                z8 = false;
                oVar2.W(-193658980);
                of.f0.g(cf.n5.n(), null, null, j10, oVar2, 3120, 4);
                oVar2.s(false);
            }
            l.c.w(oVar2, z8, true, z8, z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.o2(str, str2, str3, z2, i4);
        }
    }

    public static final void m(cf.l0 l0Var, final String str, final boolean z2, final boolean z8, final boolean z10, final kg.a aVar, final kg.a aVar2, l0.o oVar, final int i4) throws Throwable {
        final cf.l0 l0Var2 = l0Var;
        oVar.X(-1952225177);
        int i10 = i4 | (oVar.i(l0Var2) ? 4 : 2) | (oVar.g(str) ? 32 : 16) | (oVar.h(z2) ? 256 : 128) | (oVar.h(z8) ? 2048 : 1024) | (oVar.h(z10) ? 16384 : 8192) | (oVar.i(aVar) ? 131072 : 65536) | (oVar.i(aVar2) ? 1048576 : 524288);
        if ((599187 & i10) == 599186 && oVar.E()) {
            oVar.Q();
        } else {
            t1.r0 r0Var = (t1.r0) oVar.l(t1.c1.f32543o);
            boolean zA = kotlin.jvm.internal.m.a(l0Var2.f4189d, "DISTRIBUTION");
            l0Var2 = l0Var;
            j0.w.a(aVar2, t0.f.b(oVar, 1405518111, new a3(zA, r0Var, l0Var, z10, z8, aVar)), null, t0.f.b(oVar, 2011292893, new af.y0(23, aVar2)), null, t0.f.b(oVar, -1677899621, new af.d0(l0Var2, 13)), t0.f.b(oVar, -1375012230, new bf.q(l0Var2, str, z2, zA)), of.h0.a(22.0f), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 18) & 14) | 102435888, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(str, z2, z8, z10, aVar, aVar2, i4) { // from class: lf.b3
                public final /* synthetic */ kg.a C;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f26729b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f26730c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f26731d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f26732e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ kg.a f26733f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    x.m(this.f26728a, this.f26729b, this.f26730c, this.f26731d, this.f26732e, this.f26733f, this.C, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void m0(gf.m mVar, gf.u uVar, kg.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        gf.u uVar2;
        oVar.X(-596477609);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(mVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(uVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(aVar) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
            uVar2 = uVar;
        } else {
            oVar.W(5004770);
            boolean zI = oVar.i(uVar);
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                uVar2 = uVar;
                androidx.room.h0 h0Var = new androidx.room.h0(0, uVar2, gf.u.class, "resetFilters", "resetFilters()V", 0, 14);
                oVar.i0(h0Var);
                objM = h0Var;
            } else {
                uVar2 = uVar;
            }
            qg.e eVar = (qg.e) objM;
            oVar.s(false);
            if (!mVar.d()) {
                eVar = null;
            }
            f(aVar, (kg.a) eVar, t0.f.b(oVar, 1197981930, new af.t0(7, mVar, uVar2)), oVar, ((i10 >> 6) & 14) | 384);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.i(mVar, uVar2, aVar, i4, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01ea  */
    public static final void n(kg.a onClick, l0.o oVar, int i4) throws Throwable {
        String str;
        l0.o oVar2;
        Object objI;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar.X(-1799219551);
        if (((i4 | (oVar.i(onClick) ? 4 : 2)) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            x0.l lVar = x0.l.f35300a;
            x0.o oVarF = androidx.compose.foundation.a.f(androidx.room.p0.d(androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 68), of.h0.a(20)), false, null, null, onClick, 7);
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarF);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            x0.o oVarD = androidx.compose.foundation.layout.c.d(1.0f);
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new e4(4);
                oVar.i0(objM);
            }
            oVar.s(false);
            sj.a(oVarD, (kg.c) objM, oVar, 54);
            x0.o oVarD2 = androidx.compose.foundation.layout.c.d(1.0f);
            x.c cVar = x.i.f35178e;
            x0.f fVar = x0.b.F;
            oVar.W(693286680);
            q1.h0 h0VarA = x.a1.a(cVar, fVar, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(oVarD2);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            h1.f fVarB = kb.a2.f25542a;
            if (fVarB == null) {
                h1.e eVar = new h1.e("Filled.AddCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i12 = h1.i0.f23008a;
                d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
                gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
                gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
                gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
                gVarG.c();
                gVarG.j(17.0f, 13.0f);
                gVarG.g(-4.0f);
                gVarG.o(4.0f);
                gVarG.g(-2.0f);
                gVarG.o(-4.0f);
                gVarG.h(7.0f, 13.0f);
                gVarG.o(-2.0f);
                gVarG.g(4.0f);
                gVarG.h(11.0f, 7.0f);
                gVarG.g(2.0f);
                gVarG.o(4.0f);
                gVarG.g(4.0f);
                gVarG.o(2.0f);
                gVarG.c();
                h1.e.a(eVar, gVarG.f22978a, o0Var);
                fVarB = eVar.b();
                kb.a2.f25542a = fVarB;
            }
            of.f0.g(fVarB, null, androidx.compose.foundation.layout.c.l(lVar, 22), of.k.f28729f, oVar, 3504, 0);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 10));
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_1047ce353a);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Create another server";
                }
            } else {
                str = "Create another server";
            }
            j0.a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24015i, oVar, 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(onClick, i4, 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void n0(final String str, final kg.a onGetPremium, x0.o oVar, l0.o oVar2, final int i4, final int i10) throws Throwable {
        String str2;
        int i11;
        x0.o oVar3;
        x0.o oVar4;
        int i12;
        s1.i iVar;
        s1.h hVar;
        x0.o oVar5;
        l0.o oVar6;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(onGetPremium, "onGetPremium");
        oVar2.X(-1635370406);
        if ((i4 & 6) == 0) {
            str2 = str;
            i11 = (oVar2.g(str2) ? 4 : 2) | i4;
        } else {
            str2 = str;
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(onGetPremium) ? 32 : 16;
        }
        int i13 = i10 & 4;
        if (i13 == 0) {
            if ((i4 & 384) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 256 : 128;
            }
            if ((i11 & 147) == 146 || !oVar2.E()) {
                if (i13 != 0) {
                    oVar4 = x0.l.f35300a;
                } else {
                    oVar4 = oVar3;
                }
                x0.o oVarJ = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                oVar2.W(-483455358);
                q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i12 = oVar2.P;
                l0.e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarJ);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar2, i12, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                int i14 = i11;
                oVar5 = oVar4;
                j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, (i14 & 14) | 384, 0, 65530);
                oVar6 = oVar2;
                p0(onGetPremium, null, oVar6, (i14 >> 3) & 14, 2);
                l.c.w(oVar6, false, true, false, false);
            } else {
                oVar2.Q();
                oVar6 = oVar2;
                oVar5 = oVar3;
            }
            i1VarW = oVar6.w();
            if (i1VarW != null) {
                final x0.o oVar7 = oVar5;
                i1VarW.f26296d = new kg.e() { // from class: lf.v3
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x.n0(str, onGetPremium, oVar7, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        oVar3 = oVar;
        if ((i11 & 147) == 146) {
            if (i13 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            x0.o oVarJ2 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
            oVar2.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH2 = q1.v0.h(oVarJ2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
            int i15 = i11;
            oVar5 = oVar4;
            j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, (i15 & 14) | 384, 0, 65530);
            oVar6 = oVar2;
            p0(onGetPremium, null, oVar6, (i15 >> 3) & 14, 2);
            l.c.w(oVar6, false, true, false, false);
        } else {
            if (i13 != 0) {
                oVar4 = x0.l.f35300a;
            } else {
                oVar4 = oVar3;
            }
            x0.o oVarJ3 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
            oVar2.W(-483455358);
            q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH3 = q1.v0.h(oVarJ3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA3, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH3, new l0.r1(oVar2), oVar2, 2058660585);
            int i16 = i11;
            oVar5 = oVar4;
            j0.a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l, oVar2, (i16 & 14) | 384, 0, 65530);
            oVar6 = oVar2;
            p0(onGetPremium, null, oVar6, (i16 >> 3) & 14, 2);
            l.c.w(oVar6, false, true, false, false);
        }
        i1VarW = oVar6.w();
        if (i1VarW != null) {
            final x0.o oVar8 = oVar5;
            i1VarW.f26296d = new kg.e() { // from class: lf.v3
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x.n0(str, onGetPremium, oVar8, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void o(Float f10, String str, l0.o oVar, int i4) throws Throwable {
        oVar.X(-75553071);
        if ((((oVar.g(f10) ? 4 : 2) | i4 | (oVar.g(str) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            Float fValueOf = null;
            if (f10 != null) {
                Float f11 = f10.floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f10 : null;
                if (f11 != null) {
                    fValueOf = Float.valueOf(cf.l3.m(f11.floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f));
                }
            }
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 1694952044, new e5(fValueOf, str)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e5(f10, str, i4);
        }
    }

    public static final void o0(xe.g gVar, boolean z2, kg.a onGetPremium, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(onGetPremium, "onGetPremium");
        oVar.X(-1071117945);
        int i10 = i4 | (oVar.g(gVar) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.i(onGetPremium) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            p(gVar, oVar, i10 & 14);
            if (z2) {
                oVar.W(1932461997);
                u(qf.c.f(R.string.pst_icon_title, "Server icon"), th.z(), t0.f.b(oVar, 1068439208, new af.q0(gVar, 1)), oVar, 384);
                u(qf.c.f(R.string.pst_tools_title, "Schedule and friends"), v6.a.k(), t0.f.b(oVar, -2053481583, new af.q0(gVar, 2)), oVar, 384);
                u(qf.c.f(R.string.pst_stats_title, "Player statistics"), cf.v.B(), t0.f.b(oVar, 2026656560, new af.q0(gVar, 3)), oVar, 384);
                oVar.s(false);
            } else {
                oVar.W(1932843514);
                int i11 = (i10 << 3) & 7168;
                I(i11, th.z(), qf.c.f(R.string.pst_icon_title, "Server icon"), qf.c.f(R.string.c109p_lock_icon, "Your own picture next to the server in friends' Minecraft list."), onGetPremium, oVar);
                I(i11, v6.a.k(), qf.c.f(R.string.pst_tools_title, "Schedule and friends"), qf.c.f(R.string.c109p_lock_tools, "Daily start reminder, automatic stop and a Discord message with the address."), onGetPremium, oVar);
                I(i11, cf.v.B(), qf.c.f(R.string.pst_stats_title, "Player statistics"), qf.c.f(R.string.c109p_lock_stats, "Who played, for how long, and the most players at once."), onGetPremium, oVar);
                oVar.s(false);
            }
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.z0(gVar, z2, onGetPremium, i4, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    public static final void p(xe.g gVar, l0.o oVar, int i4) throws Throwable {
        String str;
        l0.t0 t0Var;
        String str2;
        Object objI;
        Object objI2;
        l0.o0 o0Var = l0.o0.f26392e;
        oVar.X(-1081028376);
        int i10 = 3;
        if ((((oVar.g(gVar) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                cf.t3 t3Var = cf.t3.f4887a;
                objM = l0.p.M(Boolean.valueOf(cf.t3.c(context)), o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var2 = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj) {
                objH = l0.p.M(null, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var3 = (l0.t0) objH;
            oVar.s(false);
            g4.x xVar = new g4.x(6);
            oVar.W(-1746271574);
            boolean zI = oVar.i(context);
            Object objM2 = oVar.M();
            if (zI || objM2 == obj) {
                objM2 = new af.h0(10, (Object) context, (Object) t0Var3, t0Var2);
                oVar.i0(objM2);
            }
            oVar.s(false);
            e.h hVarH = cf.l3.H(xVar, (kg.c) objM2, oVar, 0);
            androidx.lifecycle.p lifecycle = ((androidx.lifecycle.v) oVar.l(t1.n0.f32619d)).getLifecycle();
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            if (objM3 == obj) {
                objM3 = l0.p.M(null, o0Var);
                oVar.i0(objM3);
            }
            l0.t0 t0Var4 = (l0.t0) objM3;
            oVar.s(false);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.pst_drive_retry);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Google Drive could not open. Tap the switch again.";
                }
            } else {
                str = "Google Drive could not open. Tap the switch again.";
            }
            String str3 = str;
            oVar.W(-1224400529);
            boolean zI2 = oVar.i(lifecycle) | oVar.i(hVarH) | oVar.g(str3);
            Object objM4 = oVar.M();
            if (zI2 || objM4 == obj) {
                t0Var = t0Var3;
                Object u1Var = new af.u1(lifecycle, t0Var4, str3, hVarH, t0Var, (ag.c) null);
                oVar.i0(u1Var);
                objM4 = u1Var;
            } else {
                t0Var = t0Var3;
            }
            oVar.s(false);
            l0.p.h(lifecycle, (kg.e) objM4, oVar);
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI = context3.getString(R.string.pst_drive_title);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Google Drive backup";
                }
            } else {
                str2 = "Google Drive backup";
            }
            u(str2, th.x(), t0.f.b(oVar, 493157580, new f0(gVar, context, str3, t0Var2, t0Var4, t0Var)), oVar, 384);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.c1(gVar, i4, i10);
        }
    }

    public static final void p0(kg.a onGetPremium, x0.o oVar, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        kotlin.jvm.internal.m.f(onGetPremium, "onGetPremium");
        oVar2.X(-749771184);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.i(onGetPremium) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i4 & 48) == 0) {
            i11 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            if (i12 != 0) {
                oVar = x0.l.f35300a;
            }
            of.f0.o(onGetPremium, t1.f0.A(androidx.compose.foundation.layout.c.i(oVar, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), "premium_try"), false, null, null, androidx.compose.foundation.layout.a.a(2, 6), null, q.f27346a1, oVar2, (i11 & 14) | 817889280, 380);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new jf.h(onGetPremium, oVar, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    public static final void q(xe.g gVar, l0.o oVar, int i4) throws Throwable {
        String str;
        Context context;
        l0.t0 t0Var;
        zg.d dVar;
        l0.t0 t0Var2;
        l0.t0 t0Var3;
        boolean z2;
        l0.t0 t0Var4;
        Object obj;
        l0.o oVar2;
        boolean z8;
        l0.t0 t0Var5;
        Object objI;
        l0.o oVar3 = oVar;
        l0.o0 o0Var = l0.o0.f26392e;
        Object obj2 = l0.k.f26310a;
        oVar3.X(1136171836);
        int i10 = i4 | (oVar3.g(gVar) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar3.E()) {
            oVar3.Q();
        } else {
            Context context2 = (Context) oVar3.l(t1.n0.f32617b);
            Object objC = t.f.c(773894976, -492369756, oVar3);
            if (objC == obj2) {
                objC = s.f0.s(l0.p.A(oVar3), oVar3);
            }
            oVar3.s(false);
            zg.d dVar2 = ((l0.w) objC).f26446a;
            oVar3.s(false);
            oVar3.W(1890788296);
            androidx.lifecycle.h1 h1VarA = m4.b.a(oVar3);
            if (h1VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar3);
            oVar3.W(1729797275);
            androidx.lifecycle.z0 z0VarA = cf.a5.A(gf.z.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar3);
            oVar3.s(false);
            oVar3.s(false);
            gf.z zVar = (gf.z) z0VarA;
            oVar3.W(1849434622);
            Object objM = oVar3.M();
            if (objM == obj2) {
                objM = l0.p.M(Boolean.FALSE, o0Var);
                oVar3.i0(objM);
            }
            l0.t0 t0Var6 = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            if (objH == obj2) {
                objH = l0.p.M(null, o0Var);
                oVar3.i0(objH);
            }
            l0.t0 t0Var7 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            if (objH2 == obj2) {
                objH2 = l0.p.M(null, o0Var);
                oVar3.i0(objH2);
            }
            l0.t0 t0Var8 = (l0.t0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            if (objH3 == obj2) {
                objH3 = l0.p.M(null, o0Var);
                oVar3.i0(objH3);
            }
            l0.t0 t0Var9 = (l0.t0) objH3;
            oVar3.s(false);
            l0.t0 t0VarY = l0.p.y(zVar.f22878o, oVar3);
            List list = (List) t0VarY.getValue();
            String str2 = gVar.f35954a;
            String str3 = gVar.f35955b;
            oVar3.W(-1746271574);
            boolean zG = oVar3.g(str2) | oVar3.g(list) | oVar3.g(str3);
            Object objM2 = oVar3.M();
            if (zG || objM2 == obj2) {
                List<xe.g> list2 = (List) t0VarY.getValue();
                int iJ0 = wf.a0.j0(wf.n.T(list2, 10));
                if (iJ0 < 16) {
                    iJ0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                for (xe.g gVar2 : list2) {
                    linkedHashMap.put(gVar2.f35954a, gVar2.f35955b);
                }
                objM2 = wf.z.u0(linkedHashMap, new vf.g(gVar.f35954a, gVar.f35955b));
                oVar3.i0(objM2);
            }
            Map map = (Map) objM2;
            oVar3.s(false);
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI = context3.getString(R.string.drive_get_failed);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "The backup could not be downloaded. Check the connection and try again.";
                }
            } else {
                str = "The backup could not be downloaded. Check the connection and try again.";
            }
            boolean z10 = !((Boolean) t0Var6.getValue()).booleanValue();
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar3.W(-1224400529);
            boolean zI = oVar3.i(context2) | oVar3.i(dVar2) | ((i10 & 14) == 4) | oVar3.g(str);
            Object objM3 = oVar3.M();
            if (zI || objM3 == obj2) {
                af.f0 f0Var = new af.f0(context2, t0Var6, t0Var7, dVar2, str, gVar, t0Var8, t0Var9);
                context = context2;
                t0Var = t0Var7;
                dVar = dVar2;
                t0Var2 = t0Var8;
                t0Var3 = t0Var9;
                oVar3.i0(f0Var);
                objM3 = f0Var;
            } else {
                t0Var = t0Var7;
                t0Var3 = t0Var9;
                t0Var2 = t0Var8;
                context = context2;
                dVar = dVar2;
            }
            oVar3.s(false);
            l0.t0 t0Var10 = t0Var3;
            of.f0.j((kg.a) objM3, fillElement, z10, null, null, null, null, null, q.f27379j1, oVar3, 805306416, 504);
            l0.o oVar4 = oVar3;
            if (((Boolean) t0Var6.getValue()).booleanValue()) {
                oVar4.W(939515769);
                of.f0.h(fillElement, of.k.f28729f, of.k.f28727d, 0, oVar, 438, 8);
                oVar4 = oVar;
                z2 = false;
            } else {
                z2 = false;
                oVar4.W(-939692858);
            }
            oVar4.s(z2);
            String str4 = (String) t0Var.getValue();
            if (str4 == null) {
                oVar4.W(-939679529);
                oVar4.s(z2);
                z8 = z2;
                oVar2 = oVar4;
                obj = obj2;
                t0Var4 = t0Var10;
            } else {
                oVar4.W(-939679528);
                t0Var4 = t0Var10;
                obj = obj2;
                j0.a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                z8 = false;
                oVar2.s(false);
            }
            List list3 = (List) t0Var4.getValue();
            if (list3 != null) {
                oVar2.W(-939453600);
                long j10 = of.k.f28725b;
                d1.m0 m0VarA = of.h0.a(20);
                oVar2.W(5004770);
                Object objM4 = oVar2.M();
                if (objM4 == obj) {
                    t0Var5 = t0Var4;
                    objM4 = new x3(t0Var5, 0);
                    oVar2.i0(objM4);
                } else {
                    t0Var5 = t0Var4;
                }
                oVar2.s(z8);
                j0.w.a((kg.a) objM4, t0.f.b(oVar2, -815486778, new af.j2(t0Var5, 20)), null, null, null, q.f27387l1, t0.f.b(oVar2, -1399591135, new d1(context, zVar, list3, map, t0Var2, t0Var5, t0Var6, t0Var, gVar, dVar)), m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432822, 0, 15900);
                oVar3 = oVar;
                oVar3.s(false);
            } else {
                oVar3 = oVar2;
                oVar3.W(-936126618);
                oVar3.s(z8);
            }
        }
        l0.i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.c1(gVar, i4, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void q0(String str, kg.a aVar, boolean z2, Integer num, kg.c cVar, df.b bVar, l0.o oVar, int i4, int i10) throws Throwable {
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        df.b bVar2;
        int i15;
        int i16;
        boolean z10;
        df.b bVar3;
        String str2;
        boolean z11;
        df.b bVar4;
        String strS;
        l0.i1 i1VarW;
        oVar.X(-1866271994);
        int i17 = (oVar.g(str) ? 4 : 2) | i4 | (oVar.i(aVar) ? 32 : 16);
        int i18 = i10 & 4;
        if (i18 == 0) {
            if ((i4 & 384) == 0) {
                z8 = z2;
                i17 |= oVar.h(z8) ? 256 : 128;
            }
            if (oVar.g(num)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            int i19 = i17 | i11;
            if (oVar.i(cVar)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i13 = i19 | i12;
            i14 = i10 & 32;
            if (i14 != 0) {
                i16 = i13 | 196608;
                bVar2 = bVar;
            } else {
                bVar2 = bVar;
                if (oVar.g(bVar2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i16 = i13 | i15;
            }
            if ((74899 & i16) == 74898 || !oVar.E()) {
                if (i18 != 0) {
                    z10 = false;
                } else {
                    z10 = z8;
                }
                if (i14 != 0) {
                    bVar3 = null;
                } else {
                    bVar3 = bVar2;
                }
                if (z10 && (strS = cf.g1.s(str)) != null) {
                    str2 = strS;
                } else {
                    str2 = str;
                }
                Context context = (Context) oVar.l(t1.n0.f32617b);
                String str3 = str2;
                z(str3, z10, num, bVar3, oVar, ((i16 >> 6) & 7168) | ((i16 >> 3) & 1008));
                boolean z12 = z10;
                j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 524810785, new gf.u2(aVar, num, context, str3, z12, bVar3, cVar)), oVar, 14156166, 56);
                z11 = z12;
                bVar4 = bVar3;
            } else {
                oVar.Q();
                z11 = z8;
                bVar4 = bVar2;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.g1(str, aVar, z11, num, cVar, bVar4, i4, i10);
            }
        }
        i17 |= 384;
        z8 = z2;
        if (oVar.g(num)) {
            i11 = 2048;
        } else {
            i11 = 1024;
        }
        int i110 = i17 | i11;
        if (oVar.i(cVar)) {
            i12 = 16384;
        } else {
            i12 = 8192;
        }
        i13 = i110 | i12;
        i14 = i10 & 32;
        if (i14 != 0) {
            i16 = i13 | 196608;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            if (oVar.g(bVar2)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i16 = i13 | i15;
        }
        if ((74899 & i16) == 74898) {
            if (i18 != 0) {
                z10 = false;
            } else {
                z10 = z8;
            }
            if (i14 != 0) {
                bVar3 = null;
            } else {
                bVar3 = bVar2;
            }
            if (z10) {
                str2 = str;
            } else {
                str2 = strS;
            }
            Context context2 = (Context) oVar.l(t1.n0.f32617b);
            String str4 = str2;
            z(str4, z10, num, bVar3, oVar, ((i16 >> 6) & 7168) | ((i16 >> 3) & 1008));
            boolean z13 = z10;
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 524810785, new gf.u2(aVar, num, context2, str4, z13, bVar3, cVar)), oVar, 14156166, 56);
            z11 = z13;
            bVar4 = bVar3;
        } else {
            if (i18 != 0) {
                z10 = false;
            } else {
                z10 = z8;
            }
            if (i14 != 0) {
                bVar3 = null;
            } else {
                bVar3 = bVar2;
            }
            if (z10) {
                str2 = str;
            } else {
                str2 = strS;
            }
            Context context3 = (Context) oVar.l(t1.n0.f32617b);
            String str5 = str2;
            z(str5, z10, num, bVar3, oVar, ((i16 >> 6) & 7168) | ((i16 >> 3) & 1008));
            boolean z14 = z10;
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 524810785, new gf.u2(aVar, num, context3, str5, z14, bVar3, cVar)), oVar, 14156166, 56);
            z11 = z14;
            bVar4 = bVar3;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.g1(str, aVar, z11, num, cVar, bVar4, i4, i10);
        }
    }

    public static final void r(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void r0(h6 h6Var, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        oVar.X(-1963781383);
        if ((((oVar.i(h6Var) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            float f10 = 16;
            oVar2 = oVar;
            of.l.c(null, null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, 1302582936, new bf.l2(h6Var, 9)), oVar2, 3456, 3);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i6(h6Var, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    public static final void s(final kg.c onStart, final float f10, l0.o oVar, final int i4) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        Object obj = l0.k.f26310a;
        kotlin.jvm.internal.m.f(onStart, "onStart");
        oVar.X(-712841973);
        if ((((oVar.i(onStart) ? 4 : 2) | i4 | (oVar.d(f10) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(-2141328472);
            String str3 = ((Context) oVar.l(t1.n0.f32617b)).getApplicationInfo().nativeLibraryDir;
            oVar.W(5004770);
            boolean zG = oVar.g(str3);
            Object objM = oVar.M();
            if (zG || objM == obj) {
                kotlin.jvm.internal.m.c(str3);
                File file = new File(str3, "libpumpkin.so");
                objM = Boolean.valueOf(file.isFile() && file.length() > 1000000);
                oVar.i0(objM);
            }
            boolean zBooleanValue = ((Boolean) objM).booleanValue();
            oVar.s(false);
            oVar.s(false);
            oVar.W(5004770);
            boolean zH = oVar.h(zBooleanValue);
            Object objM2 = oVar.M();
            if (zH || objM2 == obj) {
                objM2 = m7.a(zBooleanValue);
                oVar.i0(objM2);
            }
            final List list = (List) objM2;
            oVar.s(false);
            Object[] objArr = new Object[0];
            oVar.W(1849434622);
            Object objM3 = oVar.M();
            if (objM3 == obj) {
                objM3 = new y1(22);
                oVar.i0(objM3);
            }
            oVar.s(false);
            final l0.t0 t0Var = (l0.t0) we.c.k(objArr, null, (kg.a) objM3, oVar, 6);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.uh_start_title);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Which server do you want?";
                }
            } else {
                str = "Which server do you want?";
            }
            final String str4 = str;
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.uh_start_sub);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Pick one and McHost sets it up for you. Everything can be changed later.";
                }
            } else {
                str2 = "Pick one and McHost sets it up for you. Everything can be changed later.";
            }
            final String str5 = str2;
            ea.z.a(androidx.compose.foundation.layout.c.f1153a, null, t0.f.b(oVar, 326271093, new kg.f() { // from class: lf.r4
                /* JADX WARN: Code duplicated, block: B:103:0x0358  */
                /* JADX WARN: Code duplicated, block: B:108:0x037a  */
                /* JADX WARN: Code duplicated, block: B:49:0x019b  */
                /* JADX WARN: Code duplicated, block: B:51:0x01a1  */
                /* JADX WARN: Code duplicated, block: B:54:0x01ce  */
                /* JADX WARN: Code duplicated, block: B:55:0x01d2  */
                /* JADX WARN: Code duplicated, block: B:62:0x01f2  */
                /* JADX WARN: Code duplicated, block: B:65:0x01fb  */
                /* JADX WARN: Code duplicated, block: B:66:0x01fe  */
                /* JADX WARN: Code duplicated, block: B:69:0x020e  */
                /* JADX WARN: Code duplicated, block: B:71:0x0217  */
                /* JADX WARN: Code duplicated, block: B:74:0x023f  */
                /* JADX WARN: Code duplicated, block: B:75:0x0243  */
                /* JADX WARN: Code duplicated, block: B:82:0x0263  */
                /* JADX WARN: Code duplicated, block: B:85:0x0278  */
                /* JADX WARN: Code duplicated, block: B:88:0x02a2  */
                /* JADX WARN: Code duplicated, block: B:90:0x02e4  */
                /* JADX WARN: Code duplicated, block: B:94:0x0306  */
                /* JADX WARN: Code duplicated, block: B:97:0x0331  */
                @Override // kg.f
                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                    boolean z2;
                    boolean z8;
                    Object objValueOf;
                    a2.b0 b0Var;
                    int i10;
                    int i11;
                    float f11;
                    int i12;
                    Object objM4;
                    l0.o oVar2;
                    boolean z10;
                    l0.o0 o0Var;
                    l0.t0 t0Var2;
                    boolean zG2;
                    Object objM5;
                    kg.c cVar;
                    boolean zG3;
                    Object objM6;
                    x.r BoxWithConstraints = (x.r) obj2;
                    l0.o oVar3 = (l0.o) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= oVar3.g(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && oVar3.E()) {
                        oVar3.Q();
                    } else {
                        m2.b bVar = (m2.b) oVar3.l(t1.c1.f32534e);
                        a2.z zVarO = cf.c1.o(oVar3);
                        l0.i2 i2Var = j0.d7.f24060a;
                        a2.b0 b0Var2 = ((j0.c7) oVar3.l(i2Var)).f24012f;
                        a2.b0 b0Var3 = ((j0.c7) oVar3.l(i2Var)).f24017l;
                        int iH = m2.a.h(BoxWithConstraints.f35247b);
                        oVar3.W(-1224400529);
                        float f12 = f10;
                        boolean zD = oVar3.d(f12) | oVar3.e(iH) | oVar3.g(bVar) | oVar3.g(zVarO) | oVar3.g(b0Var2) | oVar3.g(b0Var3);
                        String str6 = str5;
                        boolean zG4 = zD | oVar3.g(str6);
                        List<String> list2 = list;
                        boolean zG5 = zG4 | oVar3.g(list2);
                        Object objM7 = oVar3.M();
                        l0.o0 o0Var2 = l0.k.f26310a;
                        if (zG5 || objM7 == o0Var2) {
                            if (m2.e.a(f12, Float.POSITIVE_INFINITY)) {
                                z2 = true;
                            } else {
                                int iD0 = iH - bVar.d0(62.92105f);
                                if (iD0 < 1) {
                                    iD0 = 1;
                                }
                                z2 = true;
                                float fMax = Math.max(52.0f, bVar.N((int) (a2.z.a(zVarO, str6, b0Var3, cf.v.b(iD0, 0, 13), 988).f157c & 4294967295L)) + bVar.w(b0Var2.f62b.f112c));
                                int size = list2.size();
                                if (fMax + 8.0f + (size <= 0 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (Math.max(56.0f, (bVar.getFontScale() * 37.0f) + 16.0f) * size) + ((size - 1) * 6.0f)) > f12) {
                                    z8 = false;
                                }
                                objValueOf = Boolean.valueOf(z8);
                                oVar3.i0(objValueOf);
                            }
                            z8 = z2;
                            objValueOf = Boolean.valueOf(z8);
                            oVar3.i0(objValueOf);
                        } else {
                            objValueOf = objM7;
                        }
                        boolean zBooleanValue2 = ((Boolean) objValueOf).booleanValue();
                        oVar3.s(false);
                        x.d dVar = x.i.f35174a;
                        x.f fVarE = x8.b.e(6.0f, oVar3, -483455358);
                        x0.e eVar = x0.b.H;
                        q1.h0 h0VarA = x.s.a(fVarE, eVar, oVar3);
                        oVar3.W(-1323940314);
                        int i13 = oVar3.P;
                        l0.e1 e1VarO = oVar3.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        x0.l lVar = x0.l.f35300a;
                        t0.a aVarH = q1.v0.h(lVar);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar);
                        } else {
                            oVar3.l0();
                        }
                        s1.h hVar = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar, oVar3);
                        s1.h hVar2 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar2, oVar3);
                        s1.h hVar3 = s1.j.f31848g;
                        if (oVar3.O) {
                            b0Var = b0Var2;
                        } else {
                            b0Var = b0Var2;
                            if (!kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i13))) {
                            }
                            l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                            x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 7);
                            x0.f fVar = x0.b.F;
                            if (zBooleanValue2) {
                                i10 = 14;
                            } else {
                                i10 = 10;
                            }
                            x.f fVar2 = new x.f(i10);
                            oVar3.W(693286680);
                            q1.h0 h0VarA2 = x.a1.a(fVar2, fVar, oVar3);
                            oVar3.W(-1323940314);
                            i11 = oVar3.P;
                            l0.e1 e1VarO2 = oVar3.o();
                            t0.a aVarH2 = q1.v0.h(oVarN);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(iVar);
                            } else {
                                oVar3.l0();
                            }
                            l0.p.V(h0VarA2, hVar, oVar3);
                            l0.p.V(e1VarO2, hVar2, oVar3);
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                                l.c.r(i11, oVar3, i11, hVar3);
                            }
                            l.c.v(oVar3, aVarH2, oVar3, 0, 2058660585);
                            if (zBooleanValue2) {
                                f11 = 52.0f;
                            } else {
                                f11 = 36.0f;
                            }
                            of.l.g(null, f11, oVar3, 0);
                            if (1.0f > 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                            oVar3.W(-483455358);
                            q1.h0 h0VarA3 = x.s.a(x.i.f35176c, eVar, oVar3);
                            oVar3.W(-1323940314);
                            i12 = oVar3.P;
                            l0.e1 e1VarO3 = oVar3.o();
                            t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(iVar);
                            } else {
                                oVar3.l0();
                            }
                            l0.p.V(h0VarA3, hVar, oVar3);
                            l0.p.V(e1VarO3, hVar2, oVar3);
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                                l.c.r(i12, oVar3, i12, hVar3);
                            }
                            l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
                            long j10 = of.k.f28742t;
                            oVar3.W(1849434622);
                            objM4 = oVar3.M();
                            if (objM4 == o0Var2) {
                                objM4 = new e4(5);
                                oVar3.i0(objM4);
                            }
                            oVar3.s(false);
                            n0.c(str4, b0Var, j10, y1.l.a(lVar, false, (kg.c) objM4), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar3, 384, 16);
                            oVar2 = oVar3;
                            if (zBooleanValue2) {
                                oVar2.W(1554421614);
                                o0Var = o0Var2;
                                z10 = false;
                                j0.a7.b(str6, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, 384, 0, 65530);
                                oVar2 = oVar2;
                            } else {
                                z10 = false;
                                o0Var = o0Var2;
                                oVar2.W(1554466781);
                            }
                            oVar2.s(z10);
                            l.c.w(oVar2, z10, true, z10, z10);
                            l.c.w(oVar2, z10, true, z10, z10);
                            oVar2.W(-637738872);
                            for (String str7 : list2) {
                                t0Var2 = t0Var;
                                boolean zA = kotlin.jvm.internal.m.a((String) t0Var2.getValue(), str7);
                                oVar2.W(-1633490746);
                                zG2 = oVar2.g(t0Var2) | oVar2.g(str7);
                                objM5 = oVar2.M();
                                l0.o0 o0Var3 = o0Var;
                                if (zG2 || objM5 == o0Var3) {
                                    objM5 = new af.u0(str7, t0Var2, 3);
                                    oVar2.i0(objM5);
                                }
                                kg.a aVar = (kg.a) objM5;
                                oVar2.s(z10);
                                oVar2.W(-1633490746);
                                cVar = onStart;
                                zG3 = oVar2.g(cVar) | oVar2.g(str7);
                                objM6 = oVar2.M();
                                if (zG3 || objM6 == o0Var3) {
                                    objM6 = new ef.d(cVar, str7, 2);
                                    oVar2.i0(objM6);
                                }
                                oVar2.s(z10);
                                x.A(str7, zA, aVar, (kg.a) objM6, oVar2, 0);
                                o0Var = o0Var3;
                            }
                            l.c.w(oVar2, z10, z10, true, z10);
                            oVar2.s(z10);
                        }
                        l.c.r(i13, oVar3, i13, hVar3);
                        l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
                        x0.o oVarN2 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 7);
                        x0.f fVar3 = x0.b.F;
                        if (zBooleanValue2) {
                            i10 = 14;
                        } else {
                            i10 = 10;
                        }
                        x.f fVar4 = new x.f(i10);
                        oVar3.W(693286680);
                        q1.h0 h0VarA4 = x.a1.a(fVar4, fVar3, oVar3);
                        oVar3.W(-1323940314);
                        i11 = oVar3.P;
                        l0.e1 e1VarO4 = oVar3.o();
                        t0.a aVarH4 = q1.v0.h(oVarN2);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarA4, hVar, oVar3);
                        l0.p.V(e1VarO4, hVar2, oVar3);
                        if (oVar3.O) {
                            l.c.r(i11, oVar3, i11, hVar3);
                        } else {
                            l.c.r(i11, oVar3, i11, hVar3);
                        }
                        l.c.v(oVar3, aVarH4, oVar3, 0, 2058660585);
                        if (zBooleanValue2) {
                            f11 = 52.0f;
                        } else {
                            f11 = 36.0f;
                        }
                        of.l.g(null, f11, oVar3, 0);
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        oVar3.W(-483455358);
                        q1.h0 h0VarA5 = x.s.a(x.i.f35176c, eVar, oVar3);
                        oVar3.W(-1323940314);
                        i12 = oVar3.P;
                        l0.e1 e1VarO5 = oVar3.o();
                        t0.a aVarH5 = q1.v0.h(layoutWeightElement2);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarA5, hVar, oVar3);
                        l0.p.V(e1VarO5, hVar2, oVar3);
                        if (oVar3.O) {
                            l.c.r(i12, oVar3, i12, hVar3);
                        } else {
                            l.c.r(i12, oVar3, i12, hVar3);
                        }
                        l.c.v(oVar3, aVarH5, oVar3, 0, 2058660585);
                        long j11 = of.k.f28742t;
                        oVar3.W(1849434622);
                        objM4 = oVar3.M();
                        if (objM4 == o0Var2) {
                            objM4 = new e4(5);
                            oVar3.i0(objM4);
                        }
                        oVar3.s(false);
                        n0.c(str4, b0Var, j11, y1.l.a(lVar, false, (kg.c) objM4), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar3, 384, 16);
                        oVar2 = oVar3;
                        if (zBooleanValue2) {
                            oVar2.W(1554421614);
                            o0Var = o0Var2;
                            z10 = false;
                            j0.a7.b(str6, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, 384, 0, 65530);
                            oVar2 = oVar2;
                        } else {
                            z10 = false;
                            o0Var = o0Var2;
                            oVar2.W(1554466781);
                        }
                        oVar2.s(z10);
                        l.c.w(oVar2, z10, true, z10, z10);
                        l.c.w(oVar2, z10, true, z10, z10);
                        oVar2.W(-637738872);
                        while (r8.hasNext()) {
                            t0Var2 = t0Var;
                            boolean zA2 = kotlin.jvm.internal.m.a((String) t0Var2.getValue(), str7);
                            oVar2.W(-1633490746);
                            zG2 = oVar2.g(t0Var2) | oVar2.g(str7);
                            objM5 = oVar2.M();
                            l0.o0 o0Var4 = o0Var;
                            if (zG2) {
                                objM5 = new af.u0(str7, t0Var2, 3);
                                oVar2.i0(objM5);
                            } else {
                                objM5 = new af.u0(str7, t0Var2, 3);
                                oVar2.i0(objM5);
                            }
                            kg.a aVar2 = (kg.a) objM5;
                            oVar2.s(z10);
                            oVar2.W(-1633490746);
                            cVar = onStart;
                            zG3 = oVar2.g(cVar) | oVar2.g(str7);
                            objM6 = oVar2.M();
                            if (zG3) {
                                objM6 = new ef.d(cVar, str7, 2);
                                oVar2.i0(objM6);
                            } else {
                                objM6 = new ef.d(cVar, str7, 2);
                                oVar2.i0(objM6);
                            }
                            oVar2.s(z10);
                            x.A(str7, zA2, aVar2, (kg.a) objM6, oVar2, 0);
                            o0Var = o0Var4;
                        }
                        l.c.w(oVar2, z10, z10, true, z10);
                        oVar2.s(z10);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 3078, 6);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(f10, i4) { // from class: lf.s4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ float f27518b;

                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    ((Integer) obj3).getClass();
                    int iX = l0.p.X(1);
                    x.s(this.f27517a, this.f27518b, (l0.o) obj2, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    public static final void s0(final boolean z2, final boolean z8, final boolean z10, final kg.a onStop, final kg.a onRestart, l0.o oVar, final int i4) throws Throwable {
        String str;
        Object objI;
        String str2;
        boolean z11;
        Object objI2;
        Object objI3;
        Object obj = l0.k.f26310a;
        kotlin.jvm.internal.m.f(onStop, "onStop");
        kotlin.jvm.internal.m.f(onRestart, "onRestart");
        oVar.X(-1535208976);
        int i10 = (oVar.i(onRestart) ? 16384 : 8192) | i4 | (oVar.h(z2) ? 4 : 2) | (oVar.h(z8) ? 32 : 16) | (oVar.h(z10) ? 256 : 128) | (oVar.i(onStop) ? 2048 : 1024);
        if ((i10 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.a1.a(x8.b.e(6, oVar, 693286680), x0.b.E, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(fillElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            x.f0 f0Var = x.f0.f35158c;
            kg.a aVarF = jf.a.f(oVar);
            if (z2) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI3 = context.getString(R.string.t_930576e83c);
                    } catch (Throwable th2) {
                        objI3 = cf.n5.i(th2);
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    str = (String) objI3;
                    if (str == null) {
                        str = "Stopping";
                    }
                } else {
                    str = "Stopping";
                }
            } else {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_9e253470c8);
                    } catch (Throwable th3) {
                        objI = cf.n5.i(th3);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Stop";
                    }
                } else {
                    str = "Stop";
                }
            }
            oVar.W(-1633490746);
            boolean zG = ((i10 & 7168) == 2048) | oVar.g(aVarF);
            Object objM = oVar.M();
            if (zG || objM == obj) {
                objM = new b4(aVarF, onStop, 0);
                oVar.i0(objM);
            }
            oVar.s(false);
            float f10 = 44;
            of.l.b(str, (kg.a) objM, f0Var.b(1.2f, true), of.a.Redstone, cf.n5.s(), z8, f10, false, false, oVar, ((i10 << 12) & 458752) | 1575936, 384);
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI2 = context3.getString(R.string.t_b134bd555a);
                } catch (Throwable th4) {
                    objI2 = cf.n5.i(th4);
                }
                str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 == null) {
                    str2 = "Restart";
                }
            } else {
                str2 = "Restart";
            }
            String str3 = str2;
            oVar.W(-1633490746);
            boolean zG2 = oVar.g(aVarF) | ((i10 & 57344) == 16384);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == obj) {
                z11 = true;
                objM2 = new b4(aVarF, onRestart, 1);
                oVar.i0(objM2);
            } else {
                z11 = true;
            }
            oVar.s(false);
            of.l.b(str3, (kg.a) objM2, f0Var.b(1.0f, z11), of.a.Stone, we.c.h(), z10, f10, false, false, oVar, ((i10 << 9) & 458752) | 1575936, 384);
            l.c.w(oVar, false, z11, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, z8, z10, onStop, onRestart, i4) { // from class: lf.c4

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f26793a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f26794b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f26795c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ kg.a f26796d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.a f26797e;

                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    ((Integer) obj3).getClass();
                    int iX = l0.p.X(1);
                    x.s0(this.f26793a, this.f26794b, this.f26795c, this.f26796d, this.f26797e, (l0.o) obj2, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void t(int i4, l0.o oVar) {
        l0.o oVar2;
        oVar.X(88134459);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            float f10 = 24;
            oVar2 = oVar;
            of.l.c(t1.f0.A(x0.l.f35300a, "stats_empty"), null, new x.u0(f10, f10, f10, f10), q.f27355c2, oVar2, 3462, 2);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v(i4, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    public static final void t0(xe.j jVar, l0.o oVar, int i4) throws Throwable {
        String str;
        long j10;
        String strF;
        long j11;
        String strB;
        long j12;
        Double d10 = jVar.f35985a;
        Long l10 = jVar.f35990f;
        double d11 = jVar.f35987c;
        Integer num = jVar.f35988d;
        boolean z2 = jVar.f35992h;
        oVar.X(-101516218);
        if ((((oVar.i(jVar) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            String strF2 = qf.c.f(R.string.t_6b68e97973, "Ping");
            String str2 = "--";
            if (num != null) {
                String str3 = num.intValue() + " ms";
                if (str3 == null) {
                    str = "--";
                } else {
                    str = str3;
                }
            } else {
                str = "--";
            }
            if (num == null) {
                j10 = of.k.f28743u;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue < 0 || iIntValue >= 121) {
                    int iIntValue2 = num.intValue();
                    j10 = (121 > iIntValue2 || iIntValue2 >= 251) ? of.k.f28748z : of.k.f28746x;
                } else {
                    j10 = of.k.f28729f;
                }
            }
            a4 a4Var = new a4(strF2, str, j10, null);
            String strF3 = qf.c.f(R.string.t_89c8a2851d, "Memory");
            if (z2) {
                strF = l.c.f((int) jVar.f35986b, " MB", new StringBuilder());
            } else {
                strF = "--";
            }
            a4 a4Var2 = new a4(strF3, strF, z2 ? of.k.f28729f : of.k.f28743u, null);
            String strF4 = qf.c.f(R.string.t_71aab4216c, "Phone load");
            String strConcat = z2 ? String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d11)}, 1)).concat("%") : "--";
            if (!z2) {
                j11 = of.k.f28743u;
            } else if (jVar.f35991g) {
                j11 = d11 < 95.0d ? of.k.f28746x : of.k.f28748z;
            } else {
                j11 = of.k.f28729f;
            }
            a4 a4Var3 = new a4(strF4, strConcat, j11, null);
            String strF5 = qf.c.f(R.string.t_bea024ab0f, "Running for");
            if (l10 != null) {
                long jLongValue = l10.longValue();
                long j13 = 3600;
                long j14 = jLongValue / j13;
                long j15 = (jLongValue % j13) / ((long) 60);
                strB = j14 > 0 ? qf.c.b(new Object[]{Long.valueOf(j14), Long.valueOf(j15)}, R.string.t_e8c54e68ab, "%1$s h %2$s min") : qf.c.b(new Object[]{Long.valueOf(j15)}, R.string.card_minutes, "%1$d min");
            } else {
                strB = "--";
            }
            a4 a4Var4 = new a4(strF5, strB, l10 != null ? of.k.f28729f : of.k.f28743u, v6.a.k());
            String strF6 = qf.c.f(R.string.t_6e8fae6a7d, "Smoothness");
            if (d10 != null) {
                double dDoubleValue = d10.doubleValue();
                if (dDoubleValue > 20.0d) {
                    dDoubleValue = 20.0d;
                }
                str2 = String.format("%.0f / 20", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
            }
            String str4 = str2;
            if (d10 == null) {
                j12 = of.k.f28743u;
            } else if (d10.doubleValue() >= 18.0d) {
                j12 = of.k.f28729f;
            } else {
                j12 = d10.doubleValue() >= 14.0d ? of.k.f28746x : of.k.f28748z;
            }
            ArrayList arrayListH = wf.l.H(new a4[]{a4Var, a4Var2, a4Var3, a4Var4, new a4(strF6, str4, j12, cf.v.B())});
            Object[] objArr = new Object[0];
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new y1(21);
                oVar.i0(objM);
            }
            oVar.s(false);
            ea.z.a(androidx.compose.foundation.layout.c.f1153a, null, t0.f.b(oVar, -1085080932, new bf.r2(10, (Object) jVar, (Object) arrayListH, we.c.k(objArr, null, (kg.a) objM, oVar, 6))), oVar, 3078, 6);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new jf.f(jVar, i4, 1);
        }
    }

    public static final void u(String str, h1.f fVar, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(-80116007);
        if (((i4 | (oVar.g(str) ? 4 : 2) | (oVar.g(fVar) ? 32 : 16)) & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            j0.k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(16), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, -332291554, new kf.z(aVar, fVar, str)), oVar, 14156166, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.z(str, fVar, aVar, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x027c  */
    /* JADX WARN: Code duplicated, block: B:91:0x033c  */
    public static final void u0(xe.g gVar, l0.o oVar, int i4) throws Throwable {
        String str;
        int i10;
        String str2;
        l0.i2 i2Var;
        l0.t0 t0Var;
        Object objI;
        Object objI2;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.o0.f26392e;
        l0.o0 o0Var2 = l0.k.f26310a;
        oVar2.X(343524292);
        int i11 = i4 | (oVar2.g(gVar) ? 4 : 2);
        if ((i11 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            Context context = (Context) oVar2.l(t1.n0.f32617b);
            String str3 = gVar.f35954a;
            oVar2.W(5004770);
            boolean zG = oVar2.g(str3);
            Object objM = oVar2.M();
            if (zG || objM == o0Var2) {
                qf.n3 n3Var = qf.n3.f30844a;
                objM = qf.n3.d(context, gVar.f35954a);
                oVar2.i0(objM);
            }
            qf.l3 l3Var = (qf.l3) objM;
            oVar2.s(false);
            String str4 = gVar.f35954a;
            oVar2.W(5004770);
            boolean zG2 = oVar2.g(str4);
            Object objM2 = oVar2.M();
            if (zG2 || objM2 == o0Var2) {
                objM2 = l0.p.M(l3Var.f30799a, o0Var);
                oVar2.i0(objM2);
            }
            l0.t0 t0Var2 = (l0.t0) objM2;
            oVar2.s(false);
            String str5 = gVar.f35954a;
            oVar2.W(5004770);
            boolean zG3 = oVar2.g(str5);
            Object objM3 = oVar2.M();
            if (zG3 || objM3 == o0Var2) {
                objM3 = l0.p.M(l3Var.f30800b, o0Var);
                oVar2.i0(objM3);
            }
            l0.t0 t0Var3 = (l0.t0) objM3;
            oVar2.s(false);
            String str6 = gVar.f35954a;
            oVar2.W(5004770);
            boolean zG4 = oVar2.g(str6);
            Object objM4 = oVar2.M();
            if (zG4 || objM4 == o0Var2) {
                objM4 = l0.p.M(l3Var.f30801c, o0Var);
                oVar2.i0(objM4);
            }
            l0.t0 t0Var4 = (l0.t0) objM4;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var2) {
                objH = l0.p.M(null, o0Var);
                oVar2.i0(objH);
            }
            l0.t0 t0Var5 = (l0.t0) objH;
            oVar2.s(false);
            qf.n3 n3Var2 = qf.n3.f30844a;
            boolean z2 = qf.n3.f((String) t0Var2.getValue()) && qf.n3.f((String) t0Var3.getValue()) && qf.n3.g((String) t0Var4.getValue());
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(8, oVar2, 693286680);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.a1.a(fVarE, x0.b.E, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            x.f0 f0Var = x.f0.f35158c;
            String str7 = (String) t0Var2.getValue();
            x0.o oVarB = f0Var.b(1.0f, true);
            boolean z8 = !qf.n3.f((String) t0Var2.getValue());
            oVar2.W(5004770);
            boolean zG5 = oVar2.g(t0Var2);
            Object objM5 = oVar2.M();
            if (zG5 || objM5 == o0Var2) {
                objM5 = new g2(t0Var2, 5);
                oVar2.i0(objM5);
            }
            oVar2.s(false);
            j0.i4.a(str7, (kg.c) objM5, oVarB, false, null, q.f27354c1, q.f27358d1, null, null, null, null, z8, null, null, null, true, 0, 0, null, null, null, oVar, 14155776, 12582912, 8249144);
            String str8 = (String) t0Var3.getValue();
            x0.o oVarB2 = f0Var.b(1.0f, true);
            boolean z10 = !qf.n3.f((String) t0Var3.getValue());
            oVar.W(5004770);
            boolean zG6 = oVar.g(t0Var3);
            Object objM6 = oVar.M();
            if (zG6 || objM6 == o0Var2) {
                objM6 = new g2(t0Var3, 6);
                oVar.i0(objM6);
            }
            oVar.s(false);
            j0.i4.a(str8, (kg.c) objM6, oVarB2, false, null, q.f27362e1, q.f27366f1, null, null, null, null, z10, null, null, null, true, 0, 0, null, null, null, oVar, 14155776, 12582912, 8249144);
            l.c.w(oVar, false, true, false, false);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.pst_schedule_note);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                Object obj = objI2;
                if (obj instanceof vf.h) {
                    obj = null;
                }
                str = (String) obj;
                if (str == null) {
                    str = "Every day. At the start time you get a notification; one tap starts the server. Leave empty to turn off.";
                }
            } else {
                str = "Every day. At the start time you get a notification; one tap starts the server. Leave empty to turn off.";
            }
            String str9 = str;
            long j10 = of.k.f28743u;
            j0.a7.b(str9, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
            String str10 = (String) t0Var4.getValue();
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            boolean z11 = !qf.n3.g((String) t0Var4.getValue());
            oVar.W(5004770);
            boolean zG7 = oVar.g(t0Var4);
            Object objM7 = oVar.M();
            if (zG7 || objM7 == o0Var2) {
                i10 = 4;
                objM7 = new g2(t0Var4, i10);
                oVar.i0(objM7);
            } else {
                i10 = 4;
            }
            oVar.s(false);
            int i13 = i10;
            j0.i4.a(str10, (kg.c) objM7, fillElement, false, null, q.f27369g1, null, null, null, null, null, z11, null, null, null, true, 0, 0, null, null, null, oVar, 1573248, 12582912, 8249272);
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI = context3.getString(R.string.pst_webhook_note);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                Object obj2 = objI;
                if (obj2 instanceof vf.h) {
                    obj2 = null;
                }
                str2 = (String) obj2;
                if (str2 == null) {
                    str2 = "When the server is online, McHost posts its address to your Discord channel so friends can join.";
                }
            } else {
                str2 = "When the server is online, McHost posts its address to your Discord channel so friends can join.";
            }
            String str11 = str2;
            l0.i2 i2Var2 = j0.d7.f24060a;
            j0.a7.b(str11, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var2)).f24017l, oVar, 384, 0, 65530);
            FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
            x.u0 u0Var = j0.n0.f24398a;
            long j11 = of.k.f28729f;
            j0.m0 m0VarA = j0.n0.a(j11, of.k.f28724a, 0L, 0L, oVar, 12);
            oVar2 = oVar;
            oVar2.W(-1224400529);
            boolean zI = oVar2.i(context) | ((i11 & 14) == i13) | oVar2.g(t0Var2) | oVar2.g(t0Var3) | oVar2.g(t0Var4);
            Object objM8 = oVar2.M();
            if (zI || objM8 == o0Var2) {
                i2Var = i2Var2;
                af.k0 k0Var = new af.k0(context, gVar, t0Var2, t0Var3, t0Var4, t0Var5);
                t0Var = t0Var5;
                oVar2.i0(k0Var);
                objM8 = k0Var;
            } else {
                i2Var = i2Var2;
                t0Var = t0Var5;
            }
            oVar2.s(r36);
            of.f0.a((kg.a) objM8, fillElement2, z2, null, m0VarA, null, null, q.f27372h1, oVar2, 805306416, 488);
            String str12 = (String) t0Var.getValue();
            if (str12 == null) {
                oVar2.W(-972552691);
                oVar2.s(false);
            } else {
                oVar2.W(-972552690);
                j0.a7.b(str12, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(false);
            }
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.c1(gVar, i4, 2);
        }
    }

    public static final void v(File file, kg.a onBack, gf.i iVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        l0.t0 t0Var;
        File file2 = file;
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar.X(-175607471);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(file2) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(onBack) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(iVar) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                objM = l0.p.M("", o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var2 = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(Boolean.TRUE, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var3 = (l0.t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == o0Var2) {
                objH2 = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objH2);
            }
            l0.t0 t0Var4 = (l0.t0) objH2;
            oVar.s(false);
            oVar.W(773894976);
            oVar.W(-492369756);
            Object objM2 = oVar.M();
            if (objM2 == o0Var2) {
                objM2 = s.f0.s(l0.p.A(oVar), oVar);
            }
            oVar.s(false);
            zg.d dVar = ((l0.w) objM2).f26446a;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH3 == o0Var2) {
                objH3 = new j0.y5();
                oVar.i0(objH3);
            }
            j0.y5 y5Var = (j0.y5) objH3;
            oVar.s(false);
            oVar.W(-1224400529);
            boolean zI = oVar.i(iVar) | oVar.i(file2);
            Object objM3 = oVar.M();
            if (zI || objM3 == o0Var2) {
                t0Var = t0Var2;
                af.u1 u1Var = new af.u1(iVar, file2, t0Var, t0Var3, (ag.c) null);
                file2 = file2;
                oVar.i0(u1Var);
                objM3 = u1Var;
            } else {
                t0Var = t0Var2;
            }
            oVar.s(false);
            l0.p.h(file2, (kg.e) objM3, oVar);
            l0.t0 t0Var5 = t0Var;
            j0.v4.b(null, t0.f.b(oVar, -960516851, new d0(file2, onBack, dVar, iVar, t0Var4, y5Var, t0Var5)), null, t0.f.b(oVar, -285356725, new af.d0(y5Var, 8)), null, 0, 0L, 0L, null, t0.f.b(oVar, -2034601566, new af.t0(2, t0Var3, t0Var5)), oVar, 805309488, 501);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kf.i(file, onBack, iVar, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static final void v0(final h1.f fVar, final String str, long j10, final boolean z2, final kg.a onClick, x0.o oVar, l0.o oVar2, final int i4, final int i10) throws Throwable {
        x0.o oVar3;
        int i11;
        x0.o oVarL;
        final x0.o oVar4;
        final long j11;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar2.X(1982669350);
        int i12 = i4 | (oVar2.g(fVar) ? 4 : 2) | (oVar2.g(str) ? 32 : 16) | 384 | (oVar2.h(z2) ? 2048 : 1024) | (oVar2.i(onClick) ? 16384 : 8192);
        int i13 = i10 & 32;
        if (i13 == 0) {
            if ((i4 & 196608) == 0) {
                oVar3 = oVar;
                i12 |= oVar2.g(oVar3) ? 131072 : 65536;
            }
            i11 = i12;
            if ((74899 & i11) == 74898 || !oVar2.E()) {
                final long j12 = of.k.f28743u;
                if (i13 != 0) {
                    oVarL = androidx.compose.foundation.layout.c.l(x0.l.f35300a, 46);
                } else {
                    oVarL = oVar;
                }
                x0.o oVar5 = oVarL;
                j0.k6.a(oVar5, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar2, -1528007615, new kg.e() { // from class: lf.b5
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        l0.o oVar6 = (l0.o) obj;
                        if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                            oVar6.Q();
                        } else {
                            boolean z8 = z2;
                            j0.t1.i(onClick, null, z8, null, null, t0.f.b(oVar6, -667068284, new kf.u(z8, j12, fVar, str)), oVar6, 196608, 26);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar2, ((i11 >> 15) & 14) | 14156160, 56);
                oVar4 = oVar5;
                j11 = j12;
            } else {
                oVar2.Q();
                oVar4 = oVar3;
                j11 = j10;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.c5
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        x.v0(fVar, str, j11, z2, onClick, oVar4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i12 |= 196608;
        oVar3 = oVar;
        i11 = i12;
        if ((74899 & i11) == 74898) {
            final long j13 = of.k.f28743u;
            if (i13 != 0) {
                oVarL = androidx.compose.foundation.layout.c.l(x0.l.f35300a, 46);
            } else {
                oVarL = oVar;
            }
            x0.o oVar6 = oVarL;
            j0.k6.a(oVar6, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar2, -1528007615, new kg.e() { // from class: lf.b5
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.o oVar7 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                        oVar7.Q();
                    } else {
                        boolean z8 = z2;
                        j0.t1.i(onClick, null, z8, null, null, t0.f.b(oVar7, -667068284, new kf.u(z8, j13, fVar, str)), oVar7, 196608, 26);
                    }
                    return vf.r.f34459a;
                }
            }), oVar2, ((i11 >> 15) & 14) | 14156160, 56);
            oVar4 = oVar6;
            j11 = j13;
        } else {
            final long j14 = of.k.f28743u;
            if (i13 != 0) {
                oVarL = androidx.compose.foundation.layout.c.l(x0.l.f35300a, 46);
            } else {
                oVarL = oVar;
            }
            x0.o oVar7 = oVarL;
            j0.k6.a(oVar7, of.h0.a(12), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar2, -1528007615, new kg.e() { // from class: lf.b5
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.o oVar8 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                        oVar8.Q();
                    } else {
                        boolean z8 = z2;
                        j0.t1.i(onClick, null, z8, null, null, t0.f.b(oVar8, -667068284, new kf.u(z8, j14, fVar, str)), oVar8, 196608, 26);
                    }
                    return vf.r.f34459a;
                }
            }), oVar2, ((i11 >> 15) & 14) | 14156160, 56);
            oVar4 = oVar7;
            j11 = j14;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.c5
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    x.v0(fVar, str, j11, z2, onClick, oVar4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void w(kg.a r51, gf.i r52, l0.o r53, int r54) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x.w(kg.a, gf.i, l0.o, int):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 40411. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void w0(kg.a r98, kg.c r99, gf.l2 r100, gf.z r101, kg.c r102, kg.a r103, l0.o r104, int r105) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 4041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf.x.w0(kg.a, kg.c, gf.l2, gf.z, kg.c, kg.a, l0.o, int):void");
    }

    public static final void x(cf.i4 entry, kg.a onClick, kg.a onDelete, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(entry, "entry");
        kotlin.jvm.internal.m.f(onClick, "onClick");
        kotlin.jvm.internal.m.f(onDelete, "onDelete");
        oVar.X(-2120902810);
        int i10 = i4 | (oVar.i(entry) ? 4 : 2) | (oVar.i(onClick) ? 32 : 16) | (oVar.i(onDelete) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            float f10 = 12;
            x0.o oVarD = androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(f10));
            oVar.W(5004770);
            boolean z2 = (i10 & 112) == 32;
            Object objM = oVar.M();
            if (z2 || objM == l0.k.f26310a) {
                objM = new kf.t(1, onClick);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.k6.a(androidx.compose.foundation.a.f(oVarD, false, null, null, (kg.a) objM, 7), of.h0.a(f10), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, of.k.f28727d), t0.f.b(oVar, 1511624705, new af.a1(entry, onDelete, 17)), oVar, 14156160, 56);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.x0(entry, onClick, onDelete, i4, 12);
        }
    }

    public static final boolean x0(l0.t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final void y(final String str, final List options, Object obj, final kg.c label, final kg.c onSelect, String str2, l0.o oVar, final int i4, final int i10) throws Throwable {
        String str3;
        int i11;
        l0.o oVar2;
        final Object obj2 = obj;
        kotlin.jvm.internal.m.f(options, "options");
        kotlin.jvm.internal.m.f(label, "label");
        kotlin.jvm.internal.m.f(onSelect, "onSelect");
        oVar.X(1723984222);
        int i12 = (oVar.g(str) ? 4 : 2) | i4;
        if ((i4 & 48) == 0) {
            i12 |= oVar.i(options) ? 32 : 16;
        }
        int i13 = i12 | (oVar.g(obj2) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i13 |= oVar.i(label) ? 2048 : 1024;
        }
        int i14 = i13 | (oVar.i(onSelect) ? 16384 : 8192);
        int i15 = i10 & 32;
        if (i15 != 0) {
            i11 = i14 | 196608;
            str3 = str2;
        } else {
            str3 = str2;
            i11 = i14 | (oVar.g(str3) ? 131072 : 65536);
        }
        if ((i11 & 74899) == 74898 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            String str4 = i15 != 0 ? null : str3;
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(6, oVar, -483455358), x0.b.H, oVar);
            oVar.W(-1323940314);
            int i16 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            x0.l lVar = x0.l.f35300a;
            t0.a aVarH = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i16))) {
                l.c.r(i16, oVar, i16, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            int i17 = i11;
            int i18 = i17;
            j0.a7.b(str, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24015i, oVar, (i17 & 14) | 384, 0, 65530);
            oVar2 = oVar;
            x.f fVar = new x.f(8);
            x.f fVar2 = new x.f(4);
            oVar2.W(1098475987);
            x.e0 e0VarC = x.c0.c(fVar, fVar2, oVar2);
            oVar2.W(-1323940314);
            int i19 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(e0VarC, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i19))) {
                l.c.r(i19, oVar2, i19, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            oVar2.W(-2101684043);
            Iterator it = options.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                boolean zA = kotlin.jvm.internal.m.a(next, obj);
                oVar2.W(-1746271574);
                int i20 = i18;
                boolean zI = ((57344 & i20) == 16384) | oVar2.i(next) | ((i20 & 896) == 256);
                Object objM = oVar2.M();
                if (zI || objM == l0.k.f26310a) {
                    objM = new af.r0(18, next, obj, onSelect);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                l0.o oVar3 = oVar2;
                i18 = i20;
                of.f0.f(zA, (kg.a) objM, t0.f.b(oVar2, -1425137967, new af.a1(16, label, next)), null, false, null, null, null, null, null, oVar3, 384, 4088);
                oVar2 = oVar3;
            }
            obj2 = obj;
            boolean z2 = false;
            l.c.w(oVar2, false, false, true, false);
            oVar2.s(false);
            if (str4 == null) {
                oVar2.W(1461799115);
                oVar2.s(false);
                str3 = str4;
            } else {
                oVar2.W(1461799116);
                a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24017l;
                l0.o oVar4 = oVar2;
                String str5 = str4;
                j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar4, 384, 0, 65530);
                str3 = str5;
                oVar2 = oVar4;
                z2 = false;
                oVar2.s(false);
            }
            l.c.w(oVar2, z2, true, z2, z2);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            final String str6 = str3;
            i1VarW.f26296d = new kg.e() { // from class: lf.l
                @Override // kg.e
                public final Object invoke(Object obj3, Object obj4) throws Throwable {
                    ((Integer) obj4).getClass();
                    x.y(str, options, obj2, label, onSelect, str6, (l0.o) obj3, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void y0(l0.t0 t0Var, boolean z2) {
        t0Var.setValue(Boolean.valueOf(z2));
    }

    public static final void z(final String str, final boolean z2, final Integer num, final df.b bVar, l0.o oVar, final int i4) throws Throwable {
        final String str2;
        int i10;
        final Integer num2;
        final df.b bVar2;
        l0.i1 i1VarW;
        kg.e eVar;
        oVar.X(22639790);
        if ((i4 & 6) == 0) {
            str2 = str;
            i10 = (oVar.g(str2) ? 4 : 2) | i4;
        } else {
            str2 = str;
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            num2 = num;
            i10 |= oVar.g(num2) ? 256 : 128;
        } else {
            num2 = num;
        }
        if ((i4 & 3072) == 0) {
            bVar2 = bVar;
            i10 |= oVar.g(bVar2) ? 2048 : 1024;
        } else {
            bVar2 = bVar;
        }
        if ((i10 & 1171) != 1170 || !oVar.E()) {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            oVar.W(1849434622);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = context.getSharedPreferences("mchost_hints", 0);
                oVar.i0(objM);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj) {
                objH = l0.p.M(Boolean.valueOf((sg.k.s0(str2) || sharedPreferences.getBoolean("first_online_done", false)) ? false : true), l0.o0.f26392e);
                oVar.i0(objH);
            }
            l0.t0 t0Var = (l0.t0) objH;
            oVar.s(false);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar.W(5004770);
                boolean zI = oVar.i(sharedPreferences);
                Object objM2 = oVar.M();
                if (zI || objM2 == obj) {
                    objM2 = new d6.h(sharedPreferences, null, 7);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                l0.p.h(vf.r.f34459a, (kg.e) objM2, oVar);
                long j10 = of.k.f28725b;
                d1.m0 m0VarA = of.h0.a(22);
                oVar.W(5004770);
                Object objM3 = oVar.M();
                if (objM3 == obj) {
                    objM3 = new x3(t0Var, 11);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                j0.w.a((kg.a) objM3, t0.f.b(oVar, -851424010, new af.j2(t0Var, 22)), null, null, q.Y1, q.Z1, t0.f.b(oVar, 498476347, new bf.z(context, bVar, num, str, t0Var, z2)), m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102457398, 0, 15884);
            } else {
                i1VarW = oVar.w();
                if (i1VarW == null) {
                    return;
                }
                final int i11 = 0;
                eVar = new kg.e() { // from class: lf.j4
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) throws Throwable {
                        switch (i11) {
                            case 0:
                                ((Integer) obj3).getClass();
                                x.z(str2, z2, num2, bVar2, (l0.o) obj2, l0.p.X(i4 | 1));
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                x.z(str2, z2, num2, bVar2, (l0.o) obj2, l0.p.X(i4 | 1));
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
            }
            i1VarW.f26296d = eVar;
        }
        oVar.Q();
        i1VarW = oVar.w();
        if (i1VarW != null) {
            final int i12 = 1;
            eVar = new kg.e() { // from class: lf.j4
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    switch (i12) {
                        case 0:
                            ((Integer) obj3).getClass();
                            x.z(str, z2, num, bVar, (l0.o) obj2, l0.p.X(i4 | 1));
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            x.z(str, z2, num, bVar, (l0.o) obj2, l0.p.X(i4 | 1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
            i1VarW.f26296d = eVar;
        }
    }

    public static final List z0(l0.t0 t0Var) {
        return (List) t0Var.getValue();
    }
}
