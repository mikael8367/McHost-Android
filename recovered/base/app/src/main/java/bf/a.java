package bf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.a5;
import cf.jg;
import cf.n5;
import cf.nh;
import cf.nj;
import cf.rc;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c4;
import j0.c7;
import j0.d7;
import j0.i4;
import j0.m6;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lf.h7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final /* synthetic */ int N = 0;
    public static final /* synthetic */ int O = 0;
    public static final /* synthetic */ int P = 0;
    public static final /* synthetic */ int Q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f2301a = new t0.a(1407121764, new af.b(8), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f2302b = new t0.a(1745624934, new af.b(9), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f2303c = new t0.a(1604014071, new af.b(10), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f2304d = new t0.a(-172061003, new af.b(11), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f2305e = new t0.a(209522287, new af.a(23), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f2306f = new t0.a(804418426, new af.a(24), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f2307g = new t0.a(-2097774016, new af.b(12), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f2308h = new t0.a(1472230336, new af.b(13), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f2309i = new t0.a(-489898521, new af.b(14), false);
    public static final t0.a j = new t0.a(1391189100, new af.a(25), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f2310k = new t0.a(-890443103, new af.a(26), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f2311l = new t0.a(-1627299740, new af.b(15), false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t0.a f2312m = new t0.a(-238005726, new af.b(16), false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t0.a f2313n = new t0.a(-1192117986, new af.a(27), false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t0.a f2314o = new t0.a(-497470979, new af.a(28), false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0.a f2315p = new t0.a(197176028, new af.a(29), false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0.a f2316q = new t0.a(-1056286445, new af.b(17), false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t0.a f2317r = new t0.a(182064156, new af.b(18), false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t0.a f2318s = new t0.a(-1725714694, new af.b(19), false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t0.a f2319t = new t0.a(189060287, new af.a(22), false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t0.a f2320u = new t0.a(2136727214, new b(0), false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t0.a f2321v = new t0.a(-1101674754, new af.b(20), false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final t0.a f2322w = new t0.a(594468754, new c(4), false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t0.a f2323x = new t0.a(539826614, new af.b(21), false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final t0.a f2324y = new t0.a(-1885011053, new af.b(22), false);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final t0.a f2325z = new t0.a(-480475603, new af.b(23), false);
    public static final t0.a A = new t0.a(-1126506536, new b(1), false);
    public static final t0.a B = new t0.a(-2027835570, new b(2), false);
    public static final t0.a C = new t0.a(-1901596480, new af.b(24), false);
    public static final t0.a D = new t0.a(-1778692543, new af.b(25), false);
    public static final t0.a E = new t0.a(1298987075, new af.b(26), false);
    public static final t0.a F = new t0.a(1953579236, new af.b(27), false);
    public static final t0.a G = new t0.a(1450689686, new af.b(28), false);
    public static final t0.a H = new t0.a(-159624547, new b(3), false);
    public static final t0.a I = new t0.a(-2137462895, new af.b(29), false);
    public static final t0.a J = new t0.a(991440712, new c(0), false);
    public static final t0.a K = new t0.a(1767416626, new c(1), false);
    public static final t0.a L = new t0.a(398956016, new c(2), false);
    public static final t0.a M = new t0.a(1688847369, new c(3), false);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    public static final void a(final e server, final boolean z2, final String str, final kg.c onCommand, final kg.c onNotify, final kg.a onLeave, final kg.a onConsole, final boolean z8, final kg.a aVar, l0.o oVar, final int i4) throws Throwable {
        vf.g gVar;
        kotlin.jvm.internal.m.f(server, "server");
        kotlin.jvm.internal.m.f(onCommand, "onCommand");
        kotlin.jvm.internal.m.f(onNotify, "onNotify");
        kotlin.jvm.internal.m.f(onLeave, "onLeave");
        kotlin.jvm.internal.m.f(onConsole, "onConsole");
        oVar.X(870449794);
        if (((i4 | (oVar.i(server) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.g(str) ? 256 : 128) | (oVar.i(onCommand) ? 2048 : 1024) | (oVar.i(onNotify) ? 16384 : 8192) | (oVar.i(onLeave) ? 131072 : 65536) | (oVar.i(onConsole) ? 1048576 : 524288) | (oVar.h(z8) ? 8388608 : 4194304) | (oVar.i(aVar) ? 67108864 : 33554432)) & 38347923) == 38347922 && oVar.E()) {
            oVar.Q();
        } else {
            final t1.y0 y0Var = (t1.y0) oVar.l(t1.c1.f32533d);
            final Context context = (Context) oVar.l(t1.n0.f32617b);
            switch (server.f2407d) {
                case "RUNNING":
                    gVar = new vf.g(new d1.u(of.k.f28745w), new d1.u(of.k.f28732i));
                    break;
                case "STOPPING":
                    gVar = new vf.g(new d1.u(of.k.f28746x), new d1.u(of.k.f28732i));
                    break;
                case "UNKNOWN":
                    gVar = new vf.g(new d1.u(of.k.A), new d1.u(of.k.D));
                    break;
                case "STARTING":
                    gVar = new vf.g(new d1.u(of.k.f28746x), new d1.u(of.k.f28732i));
                    break;
                default:
                    gVar = new vf.g(new d1.u(of.k.f28747y), new d1.u(of.k.f28726c));
                    break;
            }
            final long j10 = ((d1.u) gVar.f34445a).f19351a;
            final long j11 = ((d1.u) gVar.f34446b).f19351a;
            float f10 = 16;
            of.l.c(t1.f0.A(x0.l.f35300a, "friend_server_card"), server.b() ? new d1.u(of.k.f28730g) : null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, 1897880003, new kg.f() { // from class: bf.x
                /* JADX WARN: Code duplicated, block: B:101:0x04cb  */
                /* JADX WARN: Code duplicated, block: B:103:0x04df  */
                /* JADX WARN: Code duplicated, block: B:107:0x04ef  */
                /* JADX WARN: Code duplicated, block: B:111:0x0509  */
                /* JADX WARN: Code duplicated, block: B:115:0x0512  */
                /* JADX WARN: Code duplicated, block: B:123:0x055c  */
                /* JADX WARN: Code duplicated, block: B:126:0x0566  */
                /* JADX WARN: Code duplicated, block: B:127:0x057c  */
                /* JADX WARN: Code duplicated, block: B:129:0x05a1  */
                /* JADX WARN: Code duplicated, block: B:130:0x05a3  */
                /* JADX WARN: Code duplicated, block: B:133:0x05be A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:136:0x05cb  */
                /* JADX WARN: Code duplicated, block: B:140:0x061c  */
                /* JADX WARN: Code duplicated, block: B:141:0x061f  */
                /* JADX WARN: Code duplicated, block: B:143:0x0627  */
                /* JADX WARN: Code duplicated, block: B:145:0x062b  */
                /* JADX WARN: Code duplicated, block: B:153:0x063d  */
                /* JADX WARN: Code duplicated, block: B:157:0x0644  */
                /* JADX WARN: Code duplicated, block: B:158:0x0647  */
                /* JADX WARN: Code duplicated, block: B:160:0x064d  */
                /* JADX WARN: Code duplicated, block: B:163:0x06a5  */
                /* JADX WARN: Code duplicated, block: B:165:0x06f6  */
                /* JADX WARN: Code duplicated, block: B:168:0x0703  */
                /* JADX WARN: Code duplicated, block: B:170:0x0751  */
                /* JADX WARN: Code duplicated, block: B:172:0x075c  */
                /* JADX WARN: Code duplicated, block: B:174:0x07ef  */
                /* JADX WARN: Code duplicated, block: B:176:0x080f  */
                /* JADX WARN: Code duplicated, block: B:178:0x082b  */
                /* JADX WARN: Code duplicated, block: B:179:0x0876  */
                /* JADX WARN: Code duplicated, block: B:187:0x08aa  */
                /* JADX WARN: Code duplicated, block: B:189:0x08bd  */
                /* JADX WARN: Code duplicated, block: B:193:0x08ed  */
                /* JADX WARN: Code duplicated, block: B:196:0x0907  */
                /* JADX WARN: Code duplicated, block: B:198:0x090f  */
                /* JADX WARN: Code duplicated, block: B:200:0x092b A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:201:0x092d  */
                /* JADX WARN: Code duplicated, block: B:204:0x0957  */
                /* JADX WARN: Code duplicated, block: B:207:0x0960  */
                /* JADX WARN: Code duplicated, block: B:209:0x0978  */
                /* JADX WARN: Code duplicated, block: B:212:0x0989  */
                /* JADX WARN: Code duplicated, block: B:214:0x0991  */
                /* JADX WARN: Code duplicated, block: B:216:0x09ad A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:219:0x09b2  */
                /* JADX WARN: Code duplicated, block: B:222:0x09df  */
                /* JADX WARN: Code duplicated, block: B:225:0x09e8  */
                /* JADX WARN: Code duplicated, block: B:227:0x09fc  */
                /* JADX WARN: Code duplicated, block: B:230:0x0a0c  */
                /* JADX WARN: Code duplicated, block: B:233:0x0a16  */
                /* JADX WARN: Code duplicated, block: B:236:0x0a1f A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:239:0x0a34  */
                /* JADX WARN: Code duplicated, block: B:241:0x0a80  */
                /* JADX WARN: Code duplicated, block: B:242:0x0a84  */
                /* JADX WARN: Code duplicated, block: B:245:0x0a91  */
                /* JADX WARN: Code duplicated, block: B:249:0x0aa6  */
                /* JADX WARN: Code duplicated, block: B:252:0x0aaf  */
                /* JADX WARN: Code duplicated, block: B:254:0x0acb A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:255:0x0acd  */
                /* JADX WARN: Code duplicated, block: B:258:0x0aeb  */
                /* JADX WARN: Code duplicated, block: B:261:0x0af6  */
                /* JADX WARN: Code duplicated, block: B:263:0x0b0a  */
                /* JADX WARN: Code duplicated, block: B:265:0x0b15  */
                /* JADX WARN: Code duplicated, block: B:267:0x0b46  */
                /* JADX WARN: Code duplicated, block: B:270:0x0b5e  */
                /* JADX WARN: Code duplicated, block: B:271:0x0b6c  */
                /* JADX WARN: Code duplicated, block: B:275:0x0bef  */
                /* JADX WARN: Code duplicated, block: B:276:0x0bf3  */
                /* JADX WARN: Code duplicated, block: B:281:0x0c0e  */
                /* JADX WARN: Code duplicated, block: B:284:0x0c44  */
                /* JADX WARN: Code duplicated, block: B:285:0x0c48  */
                /* JADX WARN: Code duplicated, block: B:28:0x0139  */
                /* JADX WARN: Code duplicated, block: B:290:0x0c63  */
                /* JADX WARN: Code duplicated, block: B:294:0x0cbf  */
                /* JADX WARN: Code duplicated, block: B:29:0x013d  */
                /* JADX WARN: Code duplicated, block: B:303:0x0527 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:36:0x015d  */
                /* JADX WARN: Code duplicated, block: B:39:0x01c1  */
                /* JADX WARN: Code duplicated, block: B:41:0x01dd  */
                /* JADX WARN: Code duplicated, block: B:42:0x0213  */
                /* JADX WARN: Code duplicated, block: B:44:0x021f  */
                /* JADX WARN: Code duplicated, block: B:47:0x0288  */
                /* JADX WARN: Code duplicated, block: B:50:0x02a0  */
                /* JADX WARN: Code duplicated, block: B:52:0x02a4  */
                /* JADX WARN: Code duplicated, block: B:61:0x02f6  */
                /* JADX WARN: Code duplicated, block: B:62:0x02fa  */
                /* JADX WARN: Code duplicated, block: B:69:0x031a  */
                /* JADX WARN: Code duplicated, block: B:72:0x035b  */
                /* JADX WARN: Code duplicated, block: B:73:0x035f  */
                /* JADX WARN: Code duplicated, block: B:80:0x037f  */
                /* JADX WARN: Code duplicated, block: B:83:0x0388  */
                /* JADX WARN: Code duplicated, block: B:85:0x0394  */
                /* JADX WARN: Code duplicated, block: B:89:0x0400  */
                /* JADX WARN: Code duplicated, block: B:91:0x047f  */
                /* JADX WARN: Code duplicated, block: B:95:0x04b1  */
                /* JADX WARN: Code duplicated, block: B:97:0x04b5  */
                /* JADX WARN: Code duplicated, block: B:99:0x04bd  */
                /* JADX WARN: Instruction removed from duplicated block: B:47:0x0288, please report this as an issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v27 */
                /* JADX WARN: Type inference failed for: r0v28 */
                /* JADX WARN: Type inference failed for: r0v44 */
                /* JADX WARN: Type inference failed for: r25v10 */
                /* JADX WARN: Type inference failed for: r25v11, types: [boolean] */
                /* JADX WARN: Type inference failed for: r25v12 */
                /* JADX WARN: Type inference failed for: r25v6 */
                /* JADX WARN: Type inference failed for: r25v7, types: [boolean] */
                /* JADX WARN: Type inference failed for: r25v8 */
                /* JADX WARN: Type inference failed for: r8v2 */
                /* JADX WARN: Type inference failed for: r8v24 */
                /* JADX WARN: Type inference failed for: r8v27 */
                /* JADX WARN: Type inference failed for: r8v3, types: [int] */
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    l0.o0 o0Var;
                    x.f0 f0Var;
                    long j12;
                    float f11;
                    float f12;
                    x0.e eVar;
                    int i10;
                    x.b bVar;
                    int i11;
                    String str2;
                    boolean z10;
                    String str3;
                    String str4;
                    Set set;
                    long j13;
                    String str5;
                    String string;
                    long j14;
                    float f13;
                    Integer num;
                    x0.l lVar;
                    l0.o0 o0Var2;
                    Set set2;
                    ?? r10;
                    l0.o oVar2;
                    float f14;
                    l0.o oVar3;
                    Set set3;
                    l0.o oVar4;
                    float f15;
                    boolean z11;
                    ?? r7;
                    boolean zContains;
                    int iF;
                    s1.i iVarA;
                    s1.h hVarN;
                    Integer num2;
                    int i12;
                    boolean zG;
                    Object obj4;
                    boolean z12;
                    x0.l lVar2;
                    int i13;
                    g2 g2Var;
                    boolean zG2;
                    Object obj5;
                    ?? r25;
                    g2 g2Var2;
                    boolean zG3;
                    Object obj6;
                    ?? r26;
                    l0.o oVar5;
                    int iF2;
                    s1.i iVarA2;
                    s1.h hVarN2;
                    int iF3;
                    s1.i iVarA3;
                    s1.h hVarN3;
                    kg.c cVar;
                    boolean zG4;
                    Object obj7;
                    String str6;
                    Context context2;
                    t1.y0 y0Var2;
                    x.b bVar2;
                    l0.o oVar6;
                    String bedrock;
                    String name;
                    String strR0;
                    String str7;
                    Integer numA0;
                    int iIntValue;
                    StringBuilder sb2;
                    int length;
                    long j15;
                    int i14;
                    String strT0;
                    int i15;
                    String string2;
                    char cCharAt;
                    char cCharAt2;
                    boolean z13;
                    boolean z14;
                    boolean zI;
                    Object objM;
                    l0.o oVar7;
                    float f16;
                    String strB;
                    String str8;
                    Context context3;
                    Object objI;
                    String str9;
                    l0.o oVar8;
                    boolean z15;
                    String strB2;
                    int i16;
                    String str10;
                    int i17;
                    int i18;
                    String str11;
                    boolean zI2;
                    Object objM2;
                    String strS;
                    Locale locale;
                    String lowerCase;
                    e server2 = server;
                    boolean z16 = z8;
                    boolean z17 = z2;
                    kg.a aVar2 = aVar;
                    kg.c cVar2 = onCommand;
                    String str12 = str;
                    kg.a aVar3 = onLeave;
                    long j16 = j10;
                    long j17 = j11;
                    t1.y0 y0Var3 = y0Var;
                    Context context4 = context;
                    kg.a aVar4 = onConsole;
                    kg.c cVar3 = onNotify;
                    x.t BlockCard = (x.t) obj;
                    l0.o oVar9 = (l0.o) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    l0.o0 o0Var3 = l0.k.f26310a;
                    kg.c cVar4 = cVar3;
                    kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= oVar9.g(BlockCard) ? 4 : 2;
                    }
                    int i19 = iIntValue2;
                    if ((i19 & 19) == 18 && oVar9.E()) {
                        oVar9.Q();
                    } else {
                        x0.f fVar = x0.b.F;
                        oVar9.W(693286680);
                        x0.l lVar3 = x0.l.f35300a;
                        x.d dVar = x.i.f35174a;
                        q1.h0 h0VarA = x.a1.a(dVar, fVar, oVar9);
                        kg.c cVar5 = cVar2;
                        oVar9.W(-1323940314);
                        int i20 = oVar9.P;
                        l0.e1 e1VarO = oVar9.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(lVar3);
                        oVar9.Z();
                        if (oVar9.O) {
                            oVar9.n(iVar);
                        } else {
                            oVar9.l0();
                        }
                        s1.h hVar = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar, oVar9);
                        s1.h hVar2 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar2, oVar9);
                        s1.h hVar3 = s1.j.f31848g;
                        if (oVar9.O) {
                            o0Var = o0Var3;
                        } else {
                            o0Var = o0Var3;
                            if (!kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i20))) {
                            }
                            l.c.v(oVar9, aVarH, oVar9, 0, 2058660585);
                            f0Var = x.f0.f35158c;
                            h1.f fVarM = n5.m();
                            j12 = of.k.f28737o;
                            float f17 = 48;
                            of.l.e(fVarM, j12, of.k.f28738p, null, f17, oVar9, 25008, 8);
                            f11 = 12;
                            we.c.c(oVar9, androidx.compose.foundation.layout.c.o(lVar3, f11));
                            f12 = f17;
                            x0.o oVarB = f0Var.b(1.0f, true);
                            oVar9.W(-483455358);
                            x.b bVar3 = x.i.f35176c;
                            eVar = x0.b.H;
                            q1.h0 h0VarA2 = x.s.a(bVar3, eVar, oVar9);
                            oVar9.W(-1323940314);
                            i10 = oVar9.P;
                            l0.e1 e1VarO2 = oVar9.o();
                            bVar = bVar3;
                            t0.a aVarH2 = q1.v0.h(oVarB);
                            oVar9.Z();
                            if (oVar9.O) {
                                oVar9.n(iVar);
                            } else {
                                oVar9.l0();
                            }
                            l0.p.V(h0VarA2, hVar, oVar9);
                            l0.p.V(e1VarO2, hVar2, oVar9);
                            if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i10))) {
                                l.c.r(i10, oVar9, i10, hVar3);
                            }
                            l.c.v(oVar9, aVarH2, oVar9, 0, 2058660585);
                            String str13 = server2.f2405b;
                            i11 = server2.f2412i;
                            str2 = server2.f2405b;
                            z10 = server2.f2410g;
                            str3 = server2.f2406c;
                            str4 = server2.f2407d;
                            set = server2.j;
                            a2.b0 b0Var = j0.t1.A(oVar9).f24014h;
                            j13 = of.k.f28742t;
                            a7.b(str13, null, j13, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar9, 384, 3120, 55290);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(qf.c.f(R.string.hr_friend_badge, "Friend's server"));
                            if (sg.k.s0(str3)) {
                                str5 = "";
                                f0Var = f0Var;
                                str2 = str2;
                                string = str5;
                            } else {
                                StringBuilder sb4 = new StringBuilder(" · ");
                                locale = Locale.ROOT;
                                lowerCase = str3.toLowerCase(locale);
                                str5 = "";
                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                if (lowerCase.length() > 0) {
                                    StringBuilder sb5 = new StringBuilder();
                                    String strValueOf = String.valueOf(lowerCase.charAt(0));
                                    kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                    String upperCase = strValueOf.toUpperCase(locale);
                                    kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                                    sb5.append((Object) upperCase);
                                    String strSubstring = lowerCase.substring(1);
                                    kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                                    sb5.append(strSubstring);
                                    lowerCase = sb5.toString();
                                }
                                sb4.append(lowerCase);
                                string = sb4.toString();
                            }
                            sb3.append(string);
                            String string3 = sb3.toString();
                            a2.b0 b0Var2 = j0.t1.A(oVar9).f24017l;
                            long j18 = of.k.f28743u;
                            a7.b(string3, null, j18, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var2, oVar9, 384, 3120, 55290);
                            j14 = j18;
                            f13 = 6;
                            we.c.c(oVar9, androidx.compose.foundation.layout.c.g(lVar3, f13));
                            Set set4 = i.f2480a;
                            of.l.k(i.d(str4), j16, j17, null, false, oVar9, 0);
                            l.c.w(oVar9, false, true, false, false);
                            l.c.w(oVar9, false, true, false, false);
                            if (server2.b()) {
                                oVar9.W(794668523);
                                we.c.c(oVar9, androidx.compose.foundation.layout.c.g(lVar3, f11));
                                str6 = server2.f2408e;
                                if (sg.k.s0(str6)) {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    oVar9.W(794735917);
                                    if (!z10 && (strS = cf.g1.s(str6)) != null) {
                                        str6 = strS;
                                    }
                                    f14 = f11;
                                    x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f1153a, of.k.f28726c, of.h0.a(f14)), f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                                    oVar9.W(693286680);
                                    q1.h0 h0VarA3 = x.a1.a(dVar, fVar, oVar9);
                                    oVar9.W(-1323940314);
                                    i16 = oVar9.P;
                                    l0.e1 e1VarO3 = oVar9.o();
                                    t0.a aVarH3 = q1.v0.h(oVarN);
                                    oVar9.Z();
                                    str10 = str6;
                                    if (oVar9.O) {
                                        oVar9.n(iVar);
                                    } else {
                                        oVar9.l0();
                                    }
                                    l0.p.V(h0VarA3, hVar, oVar9);
                                    l0.p.V(e1VarO3, hVar2, oVar9);
                                    if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i16))) {
                                        l.c.r(i16, oVar9, i16, hVar3);
                                    }
                                    l.c.v(oVar9, aVarH3, oVar9, 0, 2058660585);
                                    x0.o oVarL = androidx.compose.foundation.layout.a.l(f0Var.b(1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 1);
                                    oVar9.W(-483455358);
                                    bVar2 = bVar;
                                    q1.h0 h0VarA4 = x.s.a(bVar2, eVar, oVar9);
                                    oVar9.W(-1323940314);
                                    i17 = oVar9.P;
                                    l0.e1 e1VarO4 = oVar9.o();
                                    t0.a aVarH4 = q1.v0.h(oVarL);
                                    oVar9.Z();
                                    if (oVar9.O) {
                                        oVar9.n(iVar);
                                    } else {
                                        oVar9.l0();
                                    }
                                    l0.p.V(h0VarA4, hVar, oVar9);
                                    l0.p.V(e1VarO4, hVar2, oVar9);
                                    if (oVar9.O || !kotlin.jvm.internal.m.a(oVar9.M(), Integer.valueOf(i17))) {
                                        l.c.r(i17, oVar9, i17, hVar3);
                                    }
                                    l.c.v(oVar9, aVarH4, oVar9, 0, 2058660585);
                                    if (z10) {
                                        i18 = R.string.hr_address_home;
                                        str11 = "Address (same Wi-Fi only)";
                                    } else {
                                        i18 = R.string.hr_address;
                                        str11 = "Server address";
                                    }
                                    a7.b(qf.c.f(i18, str11), null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24019n, oVar9, 384, 0, 65530);
                                    j14 = j14;
                                    a7.b(str10, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24016k, oVar9, 384, 0, 65530);
                                    l.c.w(oVar9, false, true, false, false);
                                    oVar9.W(-1746271574);
                                    y0Var2 = y0Var3;
                                    context2 = context4;
                                    zI2 = oVar9.i(y0Var2) | oVar9.g(str10) | oVar9.i(context2);
                                    objM2 = oVar9.M();
                                    o0Var2 = o0Var;
                                    if (zI2 || objM2 == o0Var2) {
                                        objM2 = new af.r0(5, y0Var2, str10, context2);
                                        oVar9.i0(objM2);
                                    }
                                    oVar9.s(false);
                                    j0.t1.i((kg.a) objM2, androidx.compose.foundation.layout.c.l(lVar3, f12), false, null, null, a.f2306f, oVar9, 196656, 28);
                                    l.c.w(oVar9, false, true, false, false);
                                    a7.b(qf.c.f(R.string.hr_java_hint, "Minecraft Java: Multiplayer › Add Server › paste the address."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24020o, oVar9, 432, 0, 65528);
                                    oVar6 = oVar9;
                                    oVar6.s(false);
                                } else {
                                    f14 = f11;
                                    o0Var2 = o0Var;
                                    context2 = context4;
                                    y0Var2 = y0Var3;
                                    bVar2 = bVar;
                                    oVar6 = oVar9;
                                    oVar6.W(796044799);
                                    oVar6.s(false);
                                }
                                bedrock = server2.f2409f;
                                name = str2;
                                kotlin.jvm.internal.m.f(name, "name");
                                kotlin.jvm.internal.m.f(bedrock, "bedrock");
                                strR0 = sg.k.R0(':', bedrock, bedrock);
                                if (sg.k.s0(strR0)) {
                                    strR0 = null;
                                }
                                if (strR0 == null) {
                                    num = 0;
                                } else {
                                    num = 0;
                                    str7 = str5;
                                    numA0 = sg.r.a0(sg.k.M0(':', bedrock, str7));
                                    if (numA0 != null) {
                                        iIntValue = numA0.intValue();
                                        sb2 = new StringBuilder();
                                        str5 = str7;
                                        length = name.length();
                                        j15 = j14;
                                        i14 = 0;
                                        while (i14 < length) {
                                            cCharAt2 = name.charAt(i14);
                                            String str14 = name;
                                            if (Character.isLetterOrDigit(cCharAt2) || cCharAt2 == ' ') {
                                                sb2.append(cCharAt2);
                                            }
                                            i14++;
                                            name = str14;
                                        }
                                        name = name;
                                        strT0 = sg.k.T0(30, sb2.toString());
                                        if (sg.k.s0(strT0)) {
                                            strT0 = "McHost";
                                        }
                                        i15 = 0;
                                        while (true) {
                                            if (i15 < strR0.length()) {
                                                StringBuilder sb6 = new StringBuilder("minecraft://?addExternalServer=");
                                                sg.i iVar2 = h.f2464a;
                                                String strEncode = URLEncoder.encode(strT0, "UTF-8");
                                                kotlin.jvm.internal.m.e(strEncode, "encode(...)");
                                                sb6.append(sg.r.V(strEncode, "+", "%20"));
                                                sb6.append('|');
                                                sb6.append(strR0);
                                                sb6.append(':');
                                                sb6.append(iIntValue);
                                                string2 = sb6.toString();
                                                break;
                                            }
                                            cCharAt = strR0.charAt(i15);
                                            if (Character.isLetterOrDigit(cCharAt) && cCharAt != '.' && cCharAt != '-') {
                                                string2 = null;
                                                break;
                                            }
                                            i15++;
                                        }
                                    } else {
                                        str5 = str7;
                                    }
                                    if (string2 == null) {
                                        oVar6.W(796136589);
                                        oVar6.s(false);
                                        z13 = false;
                                        oVar7 = oVar6;
                                        num = num;
                                        cVar4 = cVar4;
                                    } else {
                                        z13 = false;
                                        oVar6.W(796136590);
                                        we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar3, 8));
                                        String strF = qf.c.f(R.string.hr_connect_bedrock, "Connect in Minecraft (Bedrock)");
                                        oVar6.W(-1224400529);
                                        if ((i19 & 14) == 4) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        zI = oVar6.i(context2) | z14 | oVar6.g(string2) | oVar6.i(y0Var2) | oVar6.i(server2);
                                        objM = oVar6.M();
                                        if (zI || objM == o0Var2) {
                                            af.j0 j0Var = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                            oVar6.i0(j0Var);
                                            objM = j0Var;
                                        }
                                        oVar6.s(z13);
                                        l0.o oVar10 = oVar6;
                                        of.l.b(strF, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, a5.o(), false, f12, false, false, oVar10, 1573248, 424);
                                        f12 = f12;
                                        oVar7 = oVar10;
                                        oVar7.s(z13);
                                    }
                                    f16 = 10;
                                    we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                    kotlin.jvm.internal.m.f(server2, "server");
                                    if (server2.b()) {
                                        if (server2.f2411h.isEmpty()) {
                                            context3 = qf.c.f30553c;
                                            if (context3 != null) {
                                                try {
                                                    objI = context3.getString(R.string.hr_nobody);
                                                } catch (Throwable th2) {
                                                    objI = n5.i(th2);
                                                }
                                                str9 = (String) (objI instanceof vf.h ? null : objI);
                                                if (str9 == null) {
                                                    strB = "Nobody is playing right now";
                                                } else {
                                                    strB = str9;
                                                }
                                            } else {
                                                strB = "Nobody is playing right now";
                                            }
                                        } else {
                                            strB = qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), wf.m.s0(server2.f2411h, ", ", null, null, null, 62)}, R.string.hr_playing, "Playing (%1$s): %2$s");
                                        }
                                        str8 = strB;
                                    } else {
                                        str8 = str5;
                                    }
                                    a7.b(str8, null, j13, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24016k, oVar7, 384, 0, 65530);
                                    if (i11 > 0) {
                                        oVar7.W(797003071);
                                        a7.b(qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), Integer.valueOf(i11)}, R.string.t_5e4fa9e0d1, "%1$s / %2$s online"), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24020o, oVar7, 384, 0, 65530);
                                    } else {
                                        oVar7.W(797156831);
                                    }
                                    oVar7.s(z13);
                                    if (server2.a()) {
                                        oVar7.W(797340754);
                                        we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                        l0.o oVar11 = oVar7;
                                        a7.b(qf.c.b(new Object[]{cf.j3.j(server2.f2415m)}, R.string.win_left, "Internet play: %1$s left"), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24017l, oVar11, 384, 0, 65530);
                                        if (z16) {
                                            strB2 = qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…");
                                        } else {
                                            strB2 = qf.c.b(new Object[]{name}, R.string.win_friend_extend, "Watch an ad and play on %1$s for 2 hours again");
                                        }
                                        boolean z18 = z13;
                                        bVar = bVar2;
                                        of.l.b(strB2, aVar2, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "friend_extend"), null, nh.j(), !z17, f12, false, false, oVar11, 1573248, 392);
                                        lVar = lVar3;
                                        a7.b(qf.c.f(R.string.win_friend_note, "Without watching the ad to the end nothing changes."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar11).f24020o, oVar11, 432, 0, 65528);
                                        l0.o oVar12 = oVar11;
                                        oVar12.s(z18);
                                        z15 = z18;
                                        oVar8 = oVar12;
                                    } else {
                                        l0.o oVar13 = oVar7;
                                        boolean z19 = z13;
                                        lVar = lVar3;
                                        bVar = bVar2;
                                        oVar13.W(798183551);
                                        oVar13.s(z19);
                                        z15 = z19;
                                        oVar8 = oVar13;
                                    }
                                    oVar8.s(z15);
                                    set3 = set;
                                    r10 = z15;
                                    oVar3 = oVar8;
                                }
                                j15 = j14;
                                string2 = null;
                                if (string2 == null) {
                                    oVar6.W(796136589);
                                    oVar6.s(false);
                                    z13 = false;
                                    oVar7 = oVar6;
                                    num = num;
                                    cVar4 = cVar4;
                                } else {
                                    z13 = false;
                                    oVar6.W(796136590);
                                    we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar3, 8));
                                    String strF2 = qf.c.f(R.string.hr_connect_bedrock, "Connect in Minecraft (Bedrock)");
                                    oVar6.W(-1224400529);
                                    if ((i19 & 14) == 4) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    zI = oVar6.i(context2) | z14 | oVar6.g(string2) | oVar6.i(y0Var2) | oVar6.i(server2);
                                    objM = oVar6.M();
                                    if (zI) {
                                        af.j0 j0Var2 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                        oVar6.i0(j0Var2);
                                        objM = j0Var2;
                                    } else {
                                        af.j0 j0Var3 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                        oVar6.i0(j0Var3);
                                        objM = j0Var3;
                                    }
                                    oVar6.s(z13);
                                    l0.o oVar14 = oVar6;
                                    of.l.b(strF2, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, a5.o(), false, f12, false, false, oVar14, 1573248, 424);
                                    f12 = f12;
                                    oVar7 = oVar14;
                                    oVar7.s(z13);
                                }
                                f16 = 10;
                                we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                kotlin.jvm.internal.m.f(server2, "server");
                                if (server2.b()) {
                                    str8 = str5;
                                } else {
                                    if (server2.f2411h.isEmpty()) {
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            objI = context3.getString(R.string.hr_nobody);
                                            str9 = (String) (objI instanceof vf.h ? null : objI);
                                            if (str9 == null) {
                                                strB = "Nobody is playing right now";
                                            } else {
                                                strB = str9;
                                            }
                                        } else {
                                            strB = "Nobody is playing right now";
                                        }
                                    } else {
                                        strB = qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), wf.m.s0(server2.f2411h, ", ", null, null, null, 62)}, R.string.hr_playing, "Playing (%1$s): %2$s");
                                    }
                                    str8 = strB;
                                }
                                a7.b(str8, null, j13, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24016k, oVar7, 384, 0, 65530);
                                if (i11 > 0) {
                                    oVar7.W(797003071);
                                    a7.b(qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), Integer.valueOf(i11)}, R.string.t_5e4fa9e0d1, "%1$s / %2$s online"), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24020o, oVar7, 384, 0, 65530);
                                } else {
                                    oVar7.W(797156831);
                                }
                                oVar7.s(z13);
                                if (server2.a()) {
                                    oVar7.W(797340754);
                                    we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                    l0.o oVar15 = oVar7;
                                    a7.b(qf.c.b(new Object[]{cf.j3.j(server2.f2415m)}, R.string.win_left, "Internet play: %1$s left"), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24017l, oVar15, 384, 0, 65530);
                                    if (z16) {
                                        strB2 = qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…");
                                    } else {
                                        strB2 = qf.c.b(new Object[]{name}, R.string.win_friend_extend, "Watch an ad and play on %1$s for 2 hours again");
                                    }
                                    boolean z110 = z13;
                                    bVar = bVar2;
                                    of.l.b(strB2, aVar2, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "friend_extend"), null, nh.j(), !z17, f12, false, false, oVar15, 1573248, 392);
                                    lVar = lVar3;
                                    a7.b(qf.c.f(R.string.win_friend_note, "Without watching the ad to the end nothing changes."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar15).f24020o, oVar15, 432, 0, 65528);
                                    l0.o oVar16 = oVar15;
                                    oVar16.s(z110);
                                    z15 = z110;
                                    oVar8 = oVar16;
                                } else {
                                    l0.o oVar17 = oVar7;
                                    boolean z111 = z13;
                                    lVar = lVar3;
                                    bVar = bVar2;
                                    oVar17.W(798183551);
                                    oVar17.s(z111);
                                    z15 = z111;
                                    oVar8 = oVar17;
                                }
                                oVar8.s(z15);
                                set3 = set;
                                r10 = z15;
                                oVar3 = oVar8;
                            } else {
                                num = 0;
                                lVar = lVar3;
                                cVar4 = cVar4;
                                cVar5 = cVar5;
                                o0Var2 = o0Var;
                                str4 = str4;
                                set2 = set;
                                r10 = 0;
                                r10 = 0;
                                f13 = f13;
                                oVar2 = oVar9;
                                f14 = f11;
                                f0Var = f0Var;
                                if (str4.equals("UNKNOWN")) {
                                    oVar2.W(798237584);
                                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 8));
                                    a7.b(qf.c.f(R.string.hr_unknown_hint, "We will show the address again as soon as the owner's phone reports in."), null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar2).f24017l, oVar2, 384, 0, 65530);
                                    oVar2.v();
                                    set3 = set2;
                                    oVar3 = oVar2;
                                } else {
                                    oVar2.W(798467263);
                                    oVar2.v();
                                    set3 = set2;
                                    oVar3 = oVar2;
                                }
                            }
                            if (!i.c(server2) || set3.contains(g2.f2452d)) {
                                oVar3.W(798637577);
                                we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f14));
                                if (i.c(server2) || server2.f2413k) {
                                    l0.o oVar18 = oVar3;
                                    oVar18.W(798890847);
                                    oVar4 = oVar18;
                                } else {
                                    oVar3.W(-1498256026);
                                    l0.o oVar19 = oVar3;
                                    of.l.f(qf.c.f(R.string.hr_power_premium, "The owner allowed you to switch the server on and off. This works while the owner has Premium."), f9.f.l(), of.k.e(), of.k.D, null, null, oVar19, 3456, 48);
                                    oVar4 = oVar19;
                                }
                                oVar4.v();
                                if (wf.d0.J("OFFLINE", "FAILED").contains(str4)) {
                                    g2Var2 = g2.f2449a;
                                    if (set3.contains(g2Var2)) {
                                        oVar4.W(-1498240933);
                                        String strF3 = qf.c.f(R.string.t_201c97dfd5, "Start server");
                                        oVar4.W(5004770);
                                        zG3 = oVar4.g(cVar5);
                                        Object objM3 = oVar4.M();
                                        obj6 = objM3;
                                        if (zG3 || objM3 == o0Var2) {
                                            b0 b0Var3 = new b0(cVar5, r10);
                                            oVar4.i0(b0Var3);
                                            obj6 = b0Var3;
                                        }
                                        kg.a aVar5 = (kg.a) obj6;
                                        oVar4.v();
                                        x0.o oVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                        h1.f fVarO = jg.o();
                                        if (z17 && i.a(server2, g2Var2)) {
                                            r26 = 1;
                                        } else {
                                            r26 = r10;
                                        }
                                        f15 = f12;
                                        of.l.b(strF3, aVar5, oVarN2, null, fVarO, r26, f15, false, false, oVar4, 1573248, 392);
                                        oVar4.v();
                                    } else {
                                        f15 = f12;
                                        oVar4.W(799440415);
                                        oVar4.v();
                                    }
                                } else {
                                    f15 = f12;
                                    oVar4.W(799440415);
                                    oVar4.v();
                                }
                                if (server2.b()) {
                                    g2Var = g2.f2450b;
                                    if (set3.contains(g2Var)) {
                                        oVar4.W(-1498228880);
                                        String strF4 = qf.c.f(R.string.t_8f1e7c92cd, "Stop server");
                                        oVar4.W(5004770);
                                        zG2 = oVar4.g(cVar5);
                                        Object objM4 = oVar4.M();
                                        if (!zG2 || objM4 == o0Var2) {
                                            z11 = true;
                                            b0 b0Var4 = new b0(cVar5, 1);
                                            oVar4.i0(b0Var4);
                                            obj5 = b0Var4;
                                        } else {
                                            z11 = true;
                                            obj5 = objM4;
                                        }
                                        kg.a aVar6 = (kg.a) obj5;
                                        oVar4.v();
                                        x0.o oVarN3 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                        of.a aVar7 = of.a.Redstone;
                                        h1.f fVarS = n5.s();
                                        if (z17 && i.a(server2, g2Var)) {
                                            r25 = z11;
                                        } else {
                                            r25 = r10;
                                        }
                                        of.l.b(strF4, aVar6, oVarN3, aVar7, fVarS, r25, f15, false, false, oVar4, 1576320, 384);
                                        oVar4.v();
                                    } else {
                                        z11 = true;
                                        oVar4.W(799834239);
                                        oVar4.v();
                                    }
                                } else {
                                    z11 = true;
                                    oVar4.W(799834239);
                                    oVar4.v();
                                }
                                if (server2.b() || !set3.contains(g2.f2451c)) {
                                    r7 = r10;
                                } else {
                                    r7 = z11;
                                }
                                zContains = set3.contains(g2.f2452d);
                                if (r7 == 0 || zContains) {
                                    oVar4.W(-1498212303);
                                    float f18 = 8;
                                    x0.o oVarN4 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f18, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                    x.f fVarG = x.i.g(f18);
                                    oVar4.W(693286680);
                                    q1.h0 h0VarA5 = x.a1.a(fVarG, x0.b.E, oVar4);
                                    oVar4.W(-1323940314);
                                    iF = l0.p.F(oVar4);
                                    boolean z20 = z11;
                                    l0.e1 e1VarA = oVar4.A();
                                    iVarA = s1.j.a();
                                    t0.a aVarH5 = q1.v0.h(oVarN4);
                                    oVar4.Z();
                                    if (oVar4.D()) {
                                        oVar4.n(iVarA);
                                    } else {
                                        oVar4.l0();
                                    }
                                    hVarN = a4.a.n(oVar4, h0VarA5, oVar4, e1VarA);
                                    if (oVar4.D() || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(iF))) {
                                        l.c.r(iF, oVar4, iF, hVarN);
                                    }
                                    num2 = num;
                                    i12 = 2058660585;
                                    a4.a.v(oVar4, aVarH5, oVar4, num2, 2058660585);
                                    if (r7 != 0) {
                                        oVar4.W(1616435977);
                                        String strF5 = qf.c.f(R.string.hr_restart, "Restart");
                                        oVar4.W(5004770);
                                        zG = oVar4.g(cVar5);
                                        Object objM5 = oVar4.M();
                                        obj4 = objM5;
                                        if (zG || objM5 == o0Var2) {
                                            b0 b0Var5 = new b0(cVar5, 2);
                                            oVar4.i0(b0Var5);
                                            obj4 = b0Var5;
                                        }
                                        kg.a aVar8 = (kg.a) obj4;
                                        oVar4.v();
                                        x0.o oVarB2 = f0Var.b(1.0f, true);
                                        of.a aVar9 = of.a.Stone;
                                        h1.f fVarH = we.c.h();
                                        if (z17 && i.a(server2, g2.f2451c)) {
                                            z12 = z20;
                                        } else {
                                            z12 = false;
                                        }
                                        of.l.b(strF5, aVar8, oVarB2, aVar9, fVarH, z12, f15, false, false, oVar4, 1575936, 384);
                                        oVar4.v();
                                    } else {
                                        oVar4.W(-1429819339);
                                        oVar4.v();
                                    }
                                    if (zContains) {
                                        oVar4.W(1616446535);
                                        of.l.b(qf.c.f(R.string.hr_console, "Console"), aVar4, f0Var.b(1.0f, true), of.a.Stone, rc.r(), false, f15, false, false, oVar4, 1575936, 416);
                                    } else {
                                        oVar4.W(-1429616971);
                                    }
                                    oVar4.v();
                                    oVar4.v();
                                    oVar4.u();
                                    oVar4.v();
                                    oVar4.v();
                                    oVar4.v();
                                } else {
                                    oVar4.W(800687359);
                                    oVar4.v();
                                    num2 = num;
                                    i12 = 2058660585;
                                }
                                if (str12 == null) {
                                    oVar4.W(800717831);
                                    oVar4.v();
                                    lVar2 = lVar;
                                    i13 = -1323940314;
                                } else {
                                    oVar4.W(800717832);
                                    x0.l lVar4 = lVar;
                                    lVar2 = lVar4;
                                    i13 = -1323940314;
                                    a7.b(str12, androidx.compose.foundation.layout.a.n(lVar4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar4).a(), oVar4, 432, 0, 65528);
                                    oVar4.v();
                                }
                                oVar4.v();
                                oVar5 = oVar4;
                            } else {
                                oVar3.W(800842111);
                                oVar3.v();
                                oVar5 = oVar3;
                                lVar2 = lVar;
                                num2 = num;
                                i12 = 2058660585;
                                i13 = -1323940314;
                            }
                            we.c.c(oVar5, androidx.compose.foundation.layout.c.g(lVar2, 8));
                            x0.o oVarF = androidx.compose.foundation.layout.c.f(lVar2);
                            oVar5.W(693286680);
                            q1.h0 h0VarA6 = x.a1.a(dVar, fVar, oVar5);
                            oVar5.W(i13);
                            iF2 = l0.p.F(oVar5);
                            l0.e1 e1VarA2 = oVar5.A();
                            iVarA2 = s1.j.a();
                            t0.a aVarH6 = q1.v0.h(oVarF);
                            oVar5.Z();
                            if (oVar5.D()) {
                                oVar5.n(iVarA2);
                            } else {
                                oVar5.l0();
                            }
                            hVarN2 = a4.a.n(oVar5, h0VarA6, oVar5, e1VarA2);
                            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF2))) {
                                l.c.r(iF2, oVar5, iF2, hVarN2);
                            }
                            a4.a.v(oVar5, aVarH6, oVar5, num2, i12);
                            x0.o oVarB3 = f0Var.b(1.0f, true);
                            oVar5.W(-483455358);
                            q1.h0 h0VarA7 = x.s.a(bVar, eVar, oVar5);
                            oVar5.W(i13);
                            iF3 = l0.p.F(oVar5);
                            l0.e1 e1VarA3 = oVar5.A();
                            iVarA3 = s1.j.a();
                            t0.a aVarH7 = q1.v0.h(oVarB3);
                            oVar5.Z();
                            if (oVar5.D()) {
                                oVar5.n(iVarA3);
                            } else {
                                oVar5.l0();
                            }
                            hVarN3 = a4.a.n(oVar5, h0VarA7, oVar5, e1VarA3);
                            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF3))) {
                                l.c.r(iF3, oVar5, iF3, hVarN3);
                            }
                            a4.a.v(oVar5, aVarH7, oVar5, num2, i12);
                            a7.b(qf.c.f(R.string.hr_notify_row, "Notify me when it is switched on"), null, of.k.h(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar5).f24016k, oVar5, 384, 0, 65530);
                            oVar5.v();
                            oVar5.u();
                            oVar5.v();
                            oVar5.v();
                            boolean z21 = server2.f2414l;
                            oVar5.W(5004770);
                            cVar = cVar4;
                            zG4 = oVar5.g(cVar);
                            Object objM6 = oVar5.M();
                            obj7 = objM6;
                            if (zG4 || objM6 == o0Var2) {
                                p pVar = new p(cVar, 2);
                                oVar5.i0(pVar);
                                obj7 = pVar;
                            }
                            oVar5.v();
                            l0.o oVar20 = oVar5;
                            of.f0.n(z21, (kg.c) obj7, null, !z17, null, null, oVar20, 0, 108);
                            oVar20.v();
                            oVar20.u();
                            oVar20.v();
                            oVar20.v();
                            of.f0.o(aVar3, null, false, null, null, null, null, a.f2307g, oVar20, 805306368, 510);
                        }
                        l.c.r(i20, oVar9, i20, hVar3);
                        l.c.v(oVar9, aVarH, oVar9, 0, 2058660585);
                        f0Var = x.f0.f35158c;
                        h1.f fVarM2 = n5.m();
                        j12 = of.k.f28737o;
                        float f19 = 48;
                        of.l.e(fVarM2, j12, of.k.f28738p, null, f19, oVar9, 25008, 8);
                        f11 = 12;
                        we.c.c(oVar9, androidx.compose.foundation.layout.c.o(lVar3, f11));
                        f12 = f19;
                        x0.o oVarB4 = f0Var.b(1.0f, true);
                        oVar9.W(-483455358);
                        x.b bVar4 = x.i.f35176c;
                        eVar = x0.b.H;
                        q1.h0 h0VarA8 = x.s.a(bVar4, eVar, oVar9);
                        oVar9.W(-1323940314);
                        i10 = oVar9.P;
                        l0.e1 e1VarO5 = oVar9.o();
                        bVar = bVar4;
                        t0.a aVarH8 = q1.v0.h(oVarB4);
                        oVar9.Z();
                        if (oVar9.O) {
                            oVar9.n(iVar);
                        } else {
                            oVar9.l0();
                        }
                        l0.p.V(h0VarA8, hVar, oVar9);
                        l0.p.V(e1VarO5, hVar2, oVar9);
                        if (oVar9.O) {
                            l.c.r(i10, oVar9, i10, hVar3);
                        } else {
                            l.c.r(i10, oVar9, i10, hVar3);
                        }
                        l.c.v(oVar9, aVarH8, oVar9, 0, 2058660585);
                        String str15 = server2.f2405b;
                        i11 = server2.f2412i;
                        str2 = server2.f2405b;
                        z10 = server2.f2410g;
                        str3 = server2.f2406c;
                        str4 = server2.f2407d;
                        set = server2.j;
                        a2.b0 b0Var6 = j0.t1.A(oVar9).f24014h;
                        j13 = of.k.f28742t;
                        a7.b(str15, null, j13, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var6, oVar9, 384, 3120, 55290);
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(qf.c.f(R.string.hr_friend_badge, "Friend's server"));
                        if (sg.k.s0(str3)) {
                            StringBuilder sb8 = new StringBuilder(" · ");
                            locale = Locale.ROOT;
                            lowerCase = str3.toLowerCase(locale);
                            str5 = "";
                            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                            if (lowerCase.length() > 0) {
                                StringBuilder sb9 = new StringBuilder();
                                String strValueOf2 = String.valueOf(lowerCase.charAt(0));
                                kotlin.jvm.internal.m.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                                String upperCase2 = strValueOf2.toUpperCase(locale);
                                kotlin.jvm.internal.m.e(upperCase2, "toUpperCase(...)");
                                sb9.append((Object) upperCase2);
                                String strSubstring2 = lowerCase.substring(1);
                                kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                                sb9.append(strSubstring2);
                                lowerCase = sb9.toString();
                            }
                            sb8.append(lowerCase);
                            string = sb8.toString();
                        } else {
                            str5 = "";
                            f0Var = f0Var;
                            str2 = str2;
                            string = str5;
                        }
                        sb7.append(string);
                        String string4 = sb7.toString();
                        a2.b0 b0Var7 = j0.t1.A(oVar9).f24017l;
                        long j19 = of.k.f28743u;
                        a7.b(string4, null, j19, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var7, oVar9, 384, 3120, 55290);
                        j14 = j19;
                        f13 = 6;
                        we.c.c(oVar9, androidx.compose.foundation.layout.c.g(lVar3, f13));
                        Set set5 = i.f2480a;
                        of.l.k(i.d(str4), j16, j17, null, false, oVar9, 0);
                        l.c.w(oVar9, false, true, false, false);
                        l.c.w(oVar9, false, true, false, false);
                        if (server2.b()) {
                            oVar9.W(794668523);
                            we.c.c(oVar9, androidx.compose.foundation.layout.c.g(lVar3, f11));
                            str6 = server2.f2408e;
                            if (sg.k.s0(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                oVar9.W(794735917);
                                if (!z10) {
                                    str6 = strS;
                                }
                                f14 = f11;
                                x0.o oVarN5 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f1153a, of.k.f28726c, of.h0.a(f14)), f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                                oVar9.W(693286680);
                                q1.h0 h0VarA9 = x.a1.a(dVar, fVar, oVar9);
                                oVar9.W(-1323940314);
                                i16 = oVar9.P;
                                l0.e1 e1VarO6 = oVar9.o();
                                t0.a aVarH9 = q1.v0.h(oVarN5);
                                oVar9.Z();
                                str10 = str6;
                                if (oVar9.O) {
                                    oVar9.n(iVar);
                                } else {
                                    oVar9.l0();
                                }
                                l0.p.V(h0VarA9, hVar, oVar9);
                                l0.p.V(e1VarO6, hVar2, oVar9);
                                if (oVar9.O) {
                                    l.c.r(i16, oVar9, i16, hVar3);
                                } else {
                                    l.c.r(i16, oVar9, i16, hVar3);
                                }
                                l.c.v(oVar9, aVarH9, oVar9, 0, 2058660585);
                                x0.o oVarL2 = androidx.compose.foundation.layout.a.l(f0Var.b(1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 1);
                                oVar9.W(-483455358);
                                bVar2 = bVar;
                                q1.h0 h0VarA10 = x.s.a(bVar2, eVar, oVar9);
                                oVar9.W(-1323940314);
                                i17 = oVar9.P;
                                l0.e1 e1VarO7 = oVar9.o();
                                t0.a aVarH10 = q1.v0.h(oVarL2);
                                oVar9.Z();
                                if (oVar9.O) {
                                    oVar9.n(iVar);
                                } else {
                                    oVar9.l0();
                                }
                                l0.p.V(h0VarA10, hVar, oVar9);
                                l0.p.V(e1VarO7, hVar2, oVar9);
                                if (oVar9.O) {
                                    l.c.r(i17, oVar9, i17, hVar3);
                                } else {
                                    l.c.r(i17, oVar9, i17, hVar3);
                                }
                                l.c.v(oVar9, aVarH10, oVar9, 0, 2058660585);
                                if (z10) {
                                    i18 = R.string.hr_address_home;
                                    str11 = "Address (same Wi-Fi only)";
                                } else {
                                    i18 = R.string.hr_address;
                                    str11 = "Server address";
                                }
                                a7.b(qf.c.f(i18, str11), null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24019n, oVar9, 384, 0, 65530);
                                j14 = j14;
                                a7.b(str10, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24016k, oVar9, 384, 0, 65530);
                                l.c.w(oVar9, false, true, false, false);
                                oVar9.W(-1746271574);
                                y0Var2 = y0Var3;
                                context2 = context4;
                                zI2 = oVar9.i(y0Var2) | oVar9.g(str10) | oVar9.i(context2);
                                objM2 = oVar9.M();
                                o0Var2 = o0Var;
                                if (zI2) {
                                    objM2 = new af.r0(5, y0Var2, str10, context2);
                                    oVar9.i0(objM2);
                                } else {
                                    objM2 = new af.r0(5, y0Var2, str10, context2);
                                    oVar9.i0(objM2);
                                }
                                oVar9.s(false);
                                j0.t1.i((kg.a) objM2, androidx.compose.foundation.layout.c.l(lVar3, f12), false, null, null, a.f2306f, oVar9, 196656, 28);
                                l.c.w(oVar9, false, true, false, false);
                                a7.b(qf.c.f(R.string.hr_java_hint, "Minecraft Java: Multiplayer › Add Server › paste the address."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar9).f24020o, oVar9, 432, 0, 65528);
                                oVar6 = oVar9;
                                oVar6.s(false);
                            } else {
                                f14 = f11;
                                o0Var2 = o0Var;
                                context2 = context4;
                                y0Var2 = y0Var3;
                                bVar2 = bVar;
                                oVar6 = oVar9;
                                oVar6.W(796044799);
                                oVar6.s(false);
                            }
                            bedrock = server2.f2409f;
                            name = str2;
                            kotlin.jvm.internal.m.f(name, "name");
                            kotlin.jvm.internal.m.f(bedrock, "bedrock");
                            strR0 = sg.k.R0(':', bedrock, bedrock);
                            if (sg.k.s0(strR0)) {
                                strR0 = null;
                            }
                            if (strR0 == null) {
                                num = 0;
                            } else {
                                num = 0;
                                str7 = str5;
                                numA0 = sg.r.a0(sg.k.M0(':', bedrock, str7));
                                if (numA0 != null) {
                                    iIntValue = numA0.intValue();
                                    sb2 = new StringBuilder();
                                    str5 = str7;
                                    length = name.length();
                                    j15 = j14;
                                    i14 = 0;
                                    while (i14 < length) {
                                        cCharAt2 = name.charAt(i14);
                                        String str16 = name;
                                        if (Character.isLetterOrDigit(cCharAt2)) {
                                            sb2.append(cCharAt2);
                                        } else {
                                            sb2.append(cCharAt2);
                                        }
                                        i14++;
                                        name = str16;
                                    }
                                    name = name;
                                    strT0 = sg.k.T0(30, sb2.toString());
                                    if (sg.k.s0(strT0)) {
                                        strT0 = "McHost";
                                    }
                                    i15 = 0;
                                    while (true) {
                                        if (i15 < strR0.length()) {
                                            StringBuilder sb10 = new StringBuilder("minecraft://?addExternalServer=");
                                            sg.i iVar3 = h.f2464a;
                                            String strEncode2 = URLEncoder.encode(strT0, "UTF-8");
                                            kotlin.jvm.internal.m.e(strEncode2, "encode(...)");
                                            sb10.append(sg.r.V(strEncode2, "+", "%20"));
                                            sb10.append('|');
                                            sb10.append(strR0);
                                            sb10.append(':');
                                            sb10.append(iIntValue);
                                            string2 = sb10.toString();
                                            break;
                                        }
                                        cCharAt = strR0.charAt(i15);
                                        if (Character.isLetterOrDigit(cCharAt)) {
                                        }
                                        i15++;
                                    }
                                } else {
                                    str5 = str7;
                                }
                                if (string2 == null) {
                                    oVar6.W(796136589);
                                    oVar6.s(false);
                                    z13 = false;
                                    oVar7 = oVar6;
                                    num = num;
                                    cVar4 = cVar4;
                                } else {
                                    z13 = false;
                                    oVar6.W(796136590);
                                    we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar3, 8));
                                    String strF6 = qf.c.f(R.string.hr_connect_bedrock, "Connect in Minecraft (Bedrock)");
                                    oVar6.W(-1224400529);
                                    if ((i19 & 14) == 4) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    zI = oVar6.i(context2) | z14 | oVar6.g(string2) | oVar6.i(y0Var2) | oVar6.i(server2);
                                    objM = oVar6.M();
                                    if (zI) {
                                        af.j0 j0Var4 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                        oVar6.i0(j0Var4);
                                        objM = j0Var4;
                                    } else {
                                        af.j0 j0Var5 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                        oVar6.i0(j0Var5);
                                        objM = j0Var5;
                                    }
                                    oVar6.s(z13);
                                    l0.o oVar110 = oVar6;
                                    of.l.b(strF6, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, a5.o(), false, f12, false, false, oVar110, 1573248, 424);
                                    f12 = f12;
                                    oVar7 = oVar110;
                                    oVar7.s(z13);
                                }
                                f16 = 10;
                                we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                kotlin.jvm.internal.m.f(server2, "server");
                                if (server2.b()) {
                                    str8 = str5;
                                } else {
                                    if (server2.f2411h.isEmpty()) {
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            objI = context3.getString(R.string.hr_nobody);
                                            str9 = (String) (objI instanceof vf.h ? null : objI);
                                            if (str9 == null) {
                                                strB = "Nobody is playing right now";
                                            } else {
                                                strB = str9;
                                            }
                                        } else {
                                            strB = "Nobody is playing right now";
                                        }
                                    } else {
                                        strB = qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), wf.m.s0(server2.f2411h, ", ", null, null, null, 62)}, R.string.hr_playing, "Playing (%1$s): %2$s");
                                    }
                                    str8 = strB;
                                }
                                a7.b(str8, null, j13, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24016k, oVar7, 384, 0, 65530);
                                if (i11 > 0) {
                                    oVar7.W(797003071);
                                    a7.b(qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), Integer.valueOf(i11)}, R.string.t_5e4fa9e0d1, "%1$s / %2$s online"), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24020o, oVar7, 384, 0, 65530);
                                } else {
                                    oVar7.W(797156831);
                                }
                                oVar7.s(z13);
                                if (server2.a()) {
                                    oVar7.W(797340754);
                                    we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                    l0.o oVar111 = oVar7;
                                    a7.b(qf.c.b(new Object[]{cf.j3.j(server2.f2415m)}, R.string.win_left, "Internet play: %1$s left"), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24017l, oVar111, 384, 0, 65530);
                                    if (z16) {
                                        strB2 = qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…");
                                    } else {
                                        strB2 = qf.c.b(new Object[]{name}, R.string.win_friend_extend, "Watch an ad and play on %1$s for 2 hours again");
                                    }
                                    boolean z112 = z13;
                                    bVar = bVar2;
                                    of.l.b(strB2, aVar2, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "friend_extend"), null, nh.j(), !z17, f12, false, false, oVar111, 1573248, 392);
                                    lVar = lVar3;
                                    a7.b(qf.c.f(R.string.win_friend_note, "Without watching the ad to the end nothing changes."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar111).f24020o, oVar111, 432, 0, 65528);
                                    l0.o oVar112 = oVar111;
                                    oVar112.s(z112);
                                    z15 = z112;
                                    oVar8 = oVar112;
                                } else {
                                    l0.o oVar113 = oVar7;
                                    boolean z113 = z13;
                                    lVar = lVar3;
                                    bVar = bVar2;
                                    oVar113.W(798183551);
                                    oVar113.s(z113);
                                    z15 = z113;
                                    oVar8 = oVar113;
                                }
                                oVar8.s(z15);
                                set3 = set;
                                r10 = z15;
                                oVar3 = oVar8;
                            }
                            j15 = j14;
                            string2 = null;
                            if (string2 == null) {
                                oVar6.W(796136589);
                                oVar6.s(false);
                                z13 = false;
                                oVar7 = oVar6;
                                num = num;
                                cVar4 = cVar4;
                            } else {
                                z13 = false;
                                oVar6.W(796136590);
                                we.c.c(oVar6, androidx.compose.foundation.layout.c.g(lVar3, 8));
                                String strF7 = qf.c.f(R.string.hr_connect_bedrock, "Connect in Minecraft (Bedrock)");
                                oVar6.W(-1224400529);
                                if ((i19 & 14) == 4) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                zI = oVar6.i(context2) | z14 | oVar6.g(string2) | oVar6.i(y0Var2) | oVar6.i(server2);
                                objM = oVar6.M();
                                if (zI) {
                                    af.j0 j0Var6 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                    oVar6.i0(j0Var6);
                                    objM = j0Var6;
                                } else {
                                    af.j0 j0Var7 = new af.j0(BlockCard, context2, string2, y0Var2, server2, 3);
                                    oVar6.i0(j0Var7);
                                    objM = j0Var7;
                                }
                                oVar6.s(z13);
                                l0.o oVar114 = oVar6;
                                of.l.b(strF7, (kg.a) objM, androidx.compose.foundation.layout.c.f1153a, null, a5.o(), false, f12, false, false, oVar114, 1573248, 424);
                                f12 = f12;
                                oVar7 = oVar114;
                                oVar7.s(z13);
                            }
                            f16 = 10;
                            we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                            kotlin.jvm.internal.m.f(server2, "server");
                            if (server2.b()) {
                                str8 = str5;
                            } else {
                                if (server2.f2411h.isEmpty()) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        objI = context3.getString(R.string.hr_nobody);
                                        str9 = (String) (objI instanceof vf.h ? null : objI);
                                        if (str9 == null) {
                                            strB = "Nobody is playing right now";
                                        } else {
                                            strB = str9;
                                        }
                                    } else {
                                        strB = "Nobody is playing right now";
                                    }
                                } else {
                                    strB = qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), wf.m.s0(server2.f2411h, ", ", null, null, null, 62)}, R.string.hr_playing, "Playing (%1$s): %2$s");
                                }
                                str8 = strB;
                            }
                            a7.b(str8, null, j13, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24016k, oVar7, 384, 0, 65530);
                            if (i11 > 0) {
                                oVar7.W(797003071);
                                a7.b(qf.c.b(new Object[]{Integer.valueOf(server2.f2411h.size()), Integer.valueOf(i11)}, R.string.t_5e4fa9e0d1, "%1$s / %2$s online"), null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24020o, oVar7, 384, 0, 65530);
                            } else {
                                oVar7.W(797156831);
                            }
                            oVar7.s(z13);
                            if (server2.a()) {
                                oVar7.W(797340754);
                                we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar3, f16));
                                l0.o oVar115 = oVar7;
                                a7.b(qf.c.b(new Object[]{cf.j3.j(server2.f2415m)}, R.string.win_left, "Internet play: %1$s left"), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar7).f24017l, oVar115, 384, 0, 65530);
                                if (z16) {
                                    strB2 = qf.c.f(R.string.t_da25c8d0dc, "Preparing Ad…");
                                } else {
                                    strB2 = qf.c.b(new Object[]{name}, R.string.win_friend_extend, "Watch an ad and play on %1$s for 2 hours again");
                                }
                                boolean z114 = z13;
                                bVar = bVar2;
                                of.l.b(strB2, aVar2, t1.f0.A(androidx.compose.foundation.layout.c.f1153a, "friend_extend"), null, nh.j(), !z17, f12, false, false, oVar115, 1573248, 392);
                                lVar = lVar3;
                                a7.b(qf.c.f(R.string.win_friend_note, "Without watching the ad to the end nothing changes."), androidx.compose.foundation.layout.a.n(lVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar115).f24020o, oVar115, 432, 0, 65528);
                                l0.o oVar116 = oVar115;
                                oVar116.s(z114);
                                z15 = z114;
                                oVar8 = oVar116;
                            } else {
                                l0.o oVar117 = oVar7;
                                boolean z115 = z13;
                                lVar = lVar3;
                                bVar = bVar2;
                                oVar117.W(798183551);
                                oVar117.s(z115);
                                z15 = z115;
                                oVar8 = oVar117;
                            }
                            oVar8.s(z15);
                            set3 = set;
                            r10 = z15;
                            oVar3 = oVar8;
                        } else {
                            num = 0;
                            lVar = lVar3;
                            cVar4 = cVar4;
                            cVar5 = cVar5;
                            o0Var2 = o0Var;
                            str4 = str4;
                            set2 = set;
                            r10 = 0;
                            r10 = 0;
                            f13 = f13;
                            oVar2 = oVar9;
                            f14 = f11;
                            f0Var = f0Var;
                            if (str4.equals("UNKNOWN")) {
                                oVar2.W(798237584);
                                we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 8));
                                a7.b(qf.c.f(R.string.hr_unknown_hint, "We will show the address again as soon as the owner's phone reports in."), null, of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar2).f24017l, oVar2, 384, 0, 65530);
                                oVar2.v();
                                set3 = set2;
                                oVar3 = oVar2;
                            } else {
                                oVar2.W(798467263);
                                oVar2.v();
                                set3 = set2;
                                oVar3 = oVar2;
                            }
                        }
                        if (i.c(server2)) {
                            oVar3.W(798637577);
                            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f14));
                            if (i.c(server2)) {
                                l0.o oVar118 = oVar3;
                                oVar118.W(798890847);
                                oVar4 = oVar118;
                            } else {
                                l0.o oVar119 = oVar3;
                                oVar119.W(798890847);
                                oVar4 = oVar119;
                            }
                            oVar4.v();
                            if (wf.d0.J("OFFLINE", "FAILED").contains(str4)) {
                                g2Var2 = g2.f2449a;
                                if (set3.contains(g2Var2)) {
                                    oVar4.W(-1498240933);
                                    String strF8 = qf.c.f(R.string.t_201c97dfd5, "Start server");
                                    oVar4.W(5004770);
                                    zG3 = oVar4.g(cVar5);
                                    Object objM7 = oVar4.M();
                                    obj6 = objM7;
                                    if (zG3) {
                                        b0 b0Var8 = new b0(cVar5, r10);
                                        oVar4.i0(b0Var8);
                                        obj6 = b0Var8;
                                    } else {
                                        b0 b0Var9 = new b0(cVar5, r10);
                                        oVar4.i0(b0Var9);
                                        obj6 = b0Var9;
                                    }
                                    kg.a aVar10 = (kg.a) obj6;
                                    oVar4.v();
                                    x0.o oVarN6 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                    h1.f fVarO2 = jg.o();
                                    if (z17) {
                                        r26 = r10;
                                    } else {
                                        r26 = r10;
                                    }
                                    f15 = f12;
                                    of.l.b(strF8, aVar10, oVarN6, null, fVarO2, r26, f15, false, false, oVar4, 1573248, 392);
                                    oVar4.v();
                                } else {
                                    f15 = f12;
                                    oVar4.W(799440415);
                                    oVar4.v();
                                }
                            } else {
                                f15 = f12;
                                oVar4.W(799440415);
                                oVar4.v();
                            }
                            if (server2.b()) {
                                g2Var = g2.f2450b;
                                if (set3.contains(g2Var)) {
                                    oVar4.W(-1498228880);
                                    String strF9 = qf.c.f(R.string.t_8f1e7c92cd, "Stop server");
                                    oVar4.W(5004770);
                                    zG2 = oVar4.g(cVar5);
                                    Object objM8 = oVar4.M();
                                    if (zG2) {
                                        z11 = true;
                                        b0 b0Var10 = new b0(cVar5, 1);
                                        oVar4.i0(b0Var10);
                                        obj5 = b0Var10;
                                    } else {
                                        z11 = true;
                                        b0 b0Var11 = new b0(cVar5, 1);
                                        oVar4.i0(b0Var11);
                                        obj5 = b0Var11;
                                    }
                                    kg.a aVar11 = (kg.a) obj5;
                                    oVar4.v();
                                    x0.o oVarN7 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                    of.a aVar12 = of.a.Redstone;
                                    h1.f fVarS2 = n5.s();
                                    if (z17) {
                                        r25 = r10;
                                    } else {
                                        r25 = r10;
                                    }
                                    of.l.b(strF9, aVar11, oVarN7, aVar12, fVarS2, r25, f15, false, false, oVar4, 1576320, 384);
                                    oVar4.v();
                                } else {
                                    z11 = true;
                                    oVar4.W(799834239);
                                    oVar4.v();
                                }
                            } else {
                                z11 = true;
                                oVar4.W(799834239);
                                oVar4.v();
                            }
                            if (server2.b()) {
                                r7 = r10;
                            } else {
                                r7 = r10;
                            }
                            zContains = set3.contains(g2.f2452d);
                            if (r7 == 0) {
                                oVar4.W(-1498212303);
                                float f110 = 8;
                                x0.o oVarN8 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f110, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                x.f fVarG2 = x.i.g(f110);
                                oVar4.W(693286680);
                                q1.h0 h0VarA11 = x.a1.a(fVarG2, x0.b.E, oVar4);
                                oVar4.W(-1323940314);
                                iF = l0.p.F(oVar4);
                                boolean z22 = z11;
                                l0.e1 e1VarA4 = oVar4.A();
                                iVarA = s1.j.a();
                                t0.a aVarH11 = q1.v0.h(oVarN8);
                                oVar4.Z();
                                if (oVar4.D()) {
                                    oVar4.n(iVarA);
                                } else {
                                    oVar4.l0();
                                }
                                hVarN = a4.a.n(oVar4, h0VarA11, oVar4, e1VarA4);
                                if (oVar4.D()) {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                } else {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                }
                                num2 = num;
                                i12 = 2058660585;
                                a4.a.v(oVar4, aVarH11, oVar4, num2, 2058660585);
                                if (r7 != 0) {
                                    oVar4.W(1616435977);
                                    String strF10 = qf.c.f(R.string.hr_restart, "Restart");
                                    oVar4.W(5004770);
                                    zG = oVar4.g(cVar5);
                                    Object objM9 = oVar4.M();
                                    obj4 = objM9;
                                    if (zG) {
                                        b0 b0Var12 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var12);
                                        obj4 = b0Var12;
                                    } else {
                                        b0 b0Var13 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var13);
                                        obj4 = b0Var13;
                                    }
                                    kg.a aVar13 = (kg.a) obj4;
                                    oVar4.v();
                                    x0.o oVarB5 = f0Var.b(1.0f, true);
                                    of.a aVar14 = of.a.Stone;
                                    h1.f fVarH2 = we.c.h();
                                    if (z17) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    of.l.b(strF10, aVar13, oVarB5, aVar14, fVarH2, z12, f15, false, false, oVar4, 1575936, 384);
                                    oVar4.v();
                                } else {
                                    oVar4.W(-1429819339);
                                    oVar4.v();
                                }
                                if (zContains) {
                                    oVar4.W(1616446535);
                                    of.l.b(qf.c.f(R.string.hr_console, "Console"), aVar4, f0Var.b(1.0f, true), of.a.Stone, rc.r(), false, f15, false, false, oVar4, 1575936, 416);
                                } else {
                                    oVar4.W(-1429616971);
                                }
                                oVar4.v();
                                oVar4.v();
                                oVar4.u();
                                oVar4.v();
                                oVar4.v();
                                oVar4.v();
                            } else {
                                oVar4.W(-1498212303);
                                float f111 = 8;
                                x0.o oVarN9 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f111, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                x.f fVarG3 = x.i.g(f111);
                                oVar4.W(693286680);
                                q1.h0 h0VarA12 = x.a1.a(fVarG3, x0.b.E, oVar4);
                                oVar4.W(-1323940314);
                                iF = l0.p.F(oVar4);
                                boolean z23 = z11;
                                l0.e1 e1VarA5 = oVar4.A();
                                iVarA = s1.j.a();
                                t0.a aVarH12 = q1.v0.h(oVarN9);
                                oVar4.Z();
                                if (oVar4.D()) {
                                    oVar4.n(iVarA);
                                } else {
                                    oVar4.l0();
                                }
                                hVarN = a4.a.n(oVar4, h0VarA12, oVar4, e1VarA5);
                                if (oVar4.D()) {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                } else {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                }
                                num2 = num;
                                i12 = 2058660585;
                                a4.a.v(oVar4, aVarH12, oVar4, num2, 2058660585);
                                if (r7 != 0) {
                                    oVar4.W(1616435977);
                                    String strF11 = qf.c.f(R.string.hr_restart, "Restart");
                                    oVar4.W(5004770);
                                    zG = oVar4.g(cVar5);
                                    Object objM10 = oVar4.M();
                                    obj4 = objM10;
                                    if (zG) {
                                        b0 b0Var14 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var14);
                                        obj4 = b0Var14;
                                    } else {
                                        b0 b0Var15 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var15);
                                        obj4 = b0Var15;
                                    }
                                    kg.a aVar15 = (kg.a) obj4;
                                    oVar4.v();
                                    x0.o oVarB6 = f0Var.b(1.0f, true);
                                    of.a aVar16 = of.a.Stone;
                                    h1.f fVarH3 = we.c.h();
                                    if (z17) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    of.l.b(strF11, aVar15, oVarB6, aVar16, fVarH3, z12, f15, false, false, oVar4, 1575936, 384);
                                    oVar4.v();
                                } else {
                                    oVar4.W(-1429819339);
                                    oVar4.v();
                                }
                                if (zContains) {
                                    oVar4.W(1616446535);
                                    of.l.b(qf.c.f(R.string.hr_console, "Console"), aVar4, f0Var.b(1.0f, true), of.a.Stone, rc.r(), false, f15, false, false, oVar4, 1575936, 416);
                                } else {
                                    oVar4.W(-1429616971);
                                }
                                oVar4.v();
                                oVar4.v();
                                oVar4.u();
                                oVar4.v();
                                oVar4.v();
                                oVar4.v();
                            }
                            if (str12 == null) {
                                oVar4.W(800717831);
                                oVar4.v();
                                lVar2 = lVar;
                                i13 = -1323940314;
                            } else {
                                oVar4.W(800717832);
                                x0.l lVar5 = lVar;
                                lVar2 = lVar5;
                                i13 = -1323940314;
                                a7.b(str12, androidx.compose.foundation.layout.a.n(lVar5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar4).a(), oVar4, 432, 0, 65528);
                                oVar4.v();
                            }
                            oVar4.v();
                            oVar5 = oVar4;
                        } else {
                            oVar3.W(798637577);
                            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, f14));
                            if (i.c(server2)) {
                                l0.o oVar1110 = oVar3;
                                oVar1110.W(798890847);
                                oVar4 = oVar1110;
                            } else {
                                l0.o oVar1111 = oVar3;
                                oVar1111.W(798890847);
                                oVar4 = oVar1111;
                            }
                            oVar4.v();
                            if (wf.d0.J("OFFLINE", "FAILED").contains(str4)) {
                                g2Var2 = g2.f2449a;
                                if (set3.contains(g2Var2)) {
                                    oVar4.W(-1498240933);
                                    String strF12 = qf.c.f(R.string.t_201c97dfd5, "Start server");
                                    oVar4.W(5004770);
                                    zG3 = oVar4.g(cVar5);
                                    Object objM11 = oVar4.M();
                                    obj6 = objM11;
                                    if (zG3) {
                                        b0 b0Var16 = new b0(cVar5, r10);
                                        oVar4.i0(b0Var16);
                                        obj6 = b0Var16;
                                    } else {
                                        b0 b0Var17 = new b0(cVar5, r10);
                                        oVar4.i0(b0Var17);
                                        obj6 = b0Var17;
                                    }
                                    kg.a aVar17 = (kg.a) obj6;
                                    oVar4.v();
                                    x0.o oVarN10 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                    h1.f fVarO3 = jg.o();
                                    if (z17) {
                                        r26 = r10;
                                    } else {
                                        r26 = r10;
                                    }
                                    f15 = f12;
                                    of.l.b(strF12, aVar17, oVarN10, null, fVarO3, r26, f15, false, false, oVar4, 1573248, 392);
                                    oVar4.v();
                                } else {
                                    f15 = f12;
                                    oVar4.W(799440415);
                                    oVar4.v();
                                }
                            } else {
                                f15 = f12;
                                oVar4.W(799440415);
                                oVar4.v();
                            }
                            if (server2.b()) {
                                g2Var = g2.f2450b;
                                if (set3.contains(g2Var)) {
                                    oVar4.W(-1498228880);
                                    String strF13 = qf.c.f(R.string.t_8f1e7c92cd, "Stop server");
                                    oVar4.W(5004770);
                                    zG2 = oVar4.g(cVar5);
                                    Object objM12 = oVar4.M();
                                    if (zG2) {
                                        z11 = true;
                                        b0 b0Var18 = new b0(cVar5, 1);
                                        oVar4.i0(b0Var18);
                                        obj5 = b0Var18;
                                    } else {
                                        z11 = true;
                                        b0 b0Var19 = new b0(cVar5, 1);
                                        oVar4.i0(b0Var19);
                                        obj5 = b0Var19;
                                    }
                                    kg.a aVar18 = (kg.a) obj5;
                                    oVar4.v();
                                    x0.o oVarN11 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                    of.a aVar19 = of.a.Redstone;
                                    h1.f fVarS3 = n5.s();
                                    if (z17) {
                                        r25 = r10;
                                    } else {
                                        r25 = r10;
                                    }
                                    of.l.b(strF13, aVar18, oVarN11, aVar19, fVarS3, r25, f15, false, false, oVar4, 1576320, 384);
                                    oVar4.v();
                                } else {
                                    z11 = true;
                                    oVar4.W(799834239);
                                    oVar4.v();
                                }
                            } else {
                                z11 = true;
                                oVar4.W(799834239);
                                oVar4.v();
                            }
                            if (server2.b()) {
                                r7 = r10;
                            } else {
                                r7 = r10;
                            }
                            zContains = set3.contains(g2.f2452d);
                            if (r7 == 0) {
                                oVar4.W(-1498212303);
                                float f112 = 8;
                                x0.o oVarN12 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f112, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                x.f fVarG4 = x.i.g(f112);
                                oVar4.W(693286680);
                                q1.h0 h0VarA13 = x.a1.a(fVarG4, x0.b.E, oVar4);
                                oVar4.W(-1323940314);
                                iF = l0.p.F(oVar4);
                                boolean z24 = z11;
                                l0.e1 e1VarA6 = oVar4.A();
                                iVarA = s1.j.a();
                                t0.a aVarH13 = q1.v0.h(oVarN12);
                                oVar4.Z();
                                if (oVar4.D()) {
                                    oVar4.n(iVarA);
                                } else {
                                    oVar4.l0();
                                }
                                hVarN = a4.a.n(oVar4, h0VarA13, oVar4, e1VarA6);
                                if (oVar4.D()) {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                } else {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                }
                                num2 = num;
                                i12 = 2058660585;
                                a4.a.v(oVar4, aVarH13, oVar4, num2, 2058660585);
                                if (r7 != 0) {
                                    oVar4.W(1616435977);
                                    String strF14 = qf.c.f(R.string.hr_restart, "Restart");
                                    oVar4.W(5004770);
                                    zG = oVar4.g(cVar5);
                                    Object objM13 = oVar4.M();
                                    obj4 = objM13;
                                    if (zG) {
                                        b0 b0Var110 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var110);
                                        obj4 = b0Var110;
                                    } else {
                                        b0 b0Var111 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var111);
                                        obj4 = b0Var111;
                                    }
                                    kg.a aVar110 = (kg.a) obj4;
                                    oVar4.v();
                                    x0.o oVarB7 = f0Var.b(1.0f, true);
                                    of.a aVar111 = of.a.Stone;
                                    h1.f fVarH4 = we.c.h();
                                    if (z17) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    of.l.b(strF14, aVar110, oVarB7, aVar111, fVarH4, z12, f15, false, false, oVar4, 1575936, 384);
                                    oVar4.v();
                                } else {
                                    oVar4.W(-1429819339);
                                    oVar4.v();
                                }
                                if (zContains) {
                                    oVar4.W(1616446535);
                                    of.l.b(qf.c.f(R.string.hr_console, "Console"), aVar4, f0Var.b(1.0f, true), of.a.Stone, rc.r(), false, f15, false, false, oVar4, 1575936, 416);
                                } else {
                                    oVar4.W(-1429616971);
                                }
                                oVar4.v();
                                oVar4.v();
                                oVar4.u();
                                oVar4.v();
                                oVar4.v();
                                oVar4.v();
                            } else {
                                oVar4.W(-1498212303);
                                float f113 = 8;
                                x0.o oVarN13 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f113, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                x.f fVarG5 = x.i.g(f113);
                                oVar4.W(693286680);
                                q1.h0 h0VarA14 = x.a1.a(fVarG5, x0.b.E, oVar4);
                                oVar4.W(-1323940314);
                                iF = l0.p.F(oVar4);
                                boolean z25 = z11;
                                l0.e1 e1VarA7 = oVar4.A();
                                iVarA = s1.j.a();
                                t0.a aVarH14 = q1.v0.h(oVarN13);
                                oVar4.Z();
                                if (oVar4.D()) {
                                    oVar4.n(iVarA);
                                } else {
                                    oVar4.l0();
                                }
                                hVarN = a4.a.n(oVar4, h0VarA14, oVar4, e1VarA7);
                                if (oVar4.D()) {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                } else {
                                    l.c.r(iF, oVar4, iF, hVarN);
                                }
                                num2 = num;
                                i12 = 2058660585;
                                a4.a.v(oVar4, aVarH14, oVar4, num2, 2058660585);
                                if (r7 != 0) {
                                    oVar4.W(1616435977);
                                    String strF15 = qf.c.f(R.string.hr_restart, "Restart");
                                    oVar4.W(5004770);
                                    zG = oVar4.g(cVar5);
                                    Object objM14 = oVar4.M();
                                    obj4 = objM14;
                                    if (zG) {
                                        b0 b0Var112 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var112);
                                        obj4 = b0Var112;
                                    } else {
                                        b0 b0Var113 = new b0(cVar5, 2);
                                        oVar4.i0(b0Var113);
                                        obj4 = b0Var113;
                                    }
                                    kg.a aVar112 = (kg.a) obj4;
                                    oVar4.v();
                                    x0.o oVarB8 = f0Var.b(1.0f, true);
                                    of.a aVar113 = of.a.Stone;
                                    h1.f fVarH5 = we.c.h();
                                    if (z17) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    of.l.b(strF15, aVar112, oVarB8, aVar113, fVarH5, z12, f15, false, false, oVar4, 1575936, 384);
                                    oVar4.v();
                                } else {
                                    oVar4.W(-1429819339);
                                    oVar4.v();
                                }
                                if (zContains) {
                                    oVar4.W(1616446535);
                                    of.l.b(qf.c.f(R.string.hr_console, "Console"), aVar4, f0Var.b(1.0f, true), of.a.Stone, rc.r(), false, f15, false, false, oVar4, 1575936, 416);
                                } else {
                                    oVar4.W(-1429616971);
                                }
                                oVar4.v();
                                oVar4.v();
                                oVar4.u();
                                oVar4.v();
                                oVar4.v();
                                oVar4.v();
                            }
                            if (str12 == null) {
                                oVar4.W(800717831);
                                oVar4.v();
                                lVar2 = lVar;
                                i13 = -1323940314;
                            } else {
                                oVar4.W(800717832);
                                x0.l lVar6 = lVar;
                                lVar2 = lVar6;
                                i13 = -1323940314;
                                a7.b(str12, androidx.compose.foundation.layout.a.n(lVar6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar4).a(), oVar4, 432, 0, 65528);
                                oVar4.v();
                            }
                            oVar4.v();
                            oVar5 = oVar4;
                        }
                        we.c.c(oVar5, androidx.compose.foundation.layout.c.g(lVar2, 8));
                        x0.o oVarF2 = androidx.compose.foundation.layout.c.f(lVar2);
                        oVar5.W(693286680);
                        q1.h0 h0VarA15 = x.a1.a(dVar, fVar, oVar5);
                        oVar5.W(i13);
                        iF2 = l0.p.F(oVar5);
                        l0.e1 e1VarA8 = oVar5.A();
                        iVarA2 = s1.j.a();
                        t0.a aVarH15 = q1.v0.h(oVarF2);
                        oVar5.Z();
                        if (oVar5.D()) {
                            oVar5.n(iVarA2);
                        } else {
                            oVar5.l0();
                        }
                        hVarN2 = a4.a.n(oVar5, h0VarA15, oVar5, e1VarA8);
                        if (oVar5.D()) {
                            l.c.r(iF2, oVar5, iF2, hVarN2);
                        } else {
                            l.c.r(iF2, oVar5, iF2, hVarN2);
                        }
                        a4.a.v(oVar5, aVarH15, oVar5, num2, i12);
                        x0.o oVarB9 = f0Var.b(1.0f, true);
                        oVar5.W(-483455358);
                        q1.h0 h0VarA16 = x.s.a(bVar, eVar, oVar5);
                        oVar5.W(i13);
                        iF3 = l0.p.F(oVar5);
                        l0.e1 e1VarA9 = oVar5.A();
                        iVarA3 = s1.j.a();
                        t0.a aVarH16 = q1.v0.h(oVarB9);
                        oVar5.Z();
                        if (oVar5.D()) {
                            oVar5.n(iVarA3);
                        } else {
                            oVar5.l0();
                        }
                        hVarN3 = a4.a.n(oVar5, h0VarA16, oVar5, e1VarA9);
                        if (oVar5.D()) {
                            l.c.r(iF3, oVar5, iF3, hVarN3);
                        } else {
                            l.c.r(iF3, oVar5, iF3, hVarN3);
                        }
                        a4.a.v(oVar5, aVarH16, oVar5, num2, i12);
                        a7.b(qf.c.f(R.string.hr_notify_row, "Notify me when it is switched on"), null, of.k.h(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, j0.t1.A(oVar5).f24016k, oVar5, 384, 0, 65530);
                        oVar5.v();
                        oVar5.u();
                        oVar5.v();
                        oVar5.v();
                        boolean z26 = server2.f2414l;
                        oVar5.W(5004770);
                        cVar = cVar4;
                        zG4 = oVar5.g(cVar);
                        Object objM15 = oVar5.M();
                        obj7 = objM15;
                        if (zG4) {
                            p pVar2 = new p(cVar, 2);
                            oVar5.i0(pVar2);
                            obj7 = pVar2;
                        } else {
                            p pVar3 = new p(cVar, 2);
                            oVar5.i0(pVar3);
                            obj7 = pVar3;
                        }
                        oVar5.v();
                        l0.o oVar21 = oVar5;
                        of.f0.n(z26, (kg.c) obj7, null, !z17, null, null, oVar21, 0, 108);
                        oVar21.v();
                        oVar21.u();
                        oVar21.v();
                        oVar21.v();
                        of.f0.o(aVar3, null, false, null, null, null, null, a.f2307g, oVar21, 805306368, 510);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 3462, 0);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, str, onCommand, onNotify, onLeave, onConsole, z8, aVar, i4) { // from class: bf.y
                public final /* synthetic */ kg.a C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ kg.a E;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f2808b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f2809c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ kg.c f2810d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.c f2811e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ kg.a f2812f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    a.a(this.f2807a, this.f2808b, this.f2809c, this.f2810d, this.f2811e, this.f2812f, this.C, this.D, this.E, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0348  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:218:0x05e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    public static final void b(l0 l0Var, final boolean z2, final boolean z8, final kg.a onSignIn, final kg.a onCreateServer, final kg.c onOpenConsole, final boolean z10, l0.o oVar, final int i4) throws Throwable {
        Object f0Var;
        Boolean bool;
        boolean z11;
        l0.t0 t0Var;
        Object g0Var;
        l0.t0 t0Var2;
        l0.t0 t0Var3;
        boolean z12;
        int i10;
        String str;
        boolean z13;
        Object obj;
        l0.t0 t0Var4;
        l0.t0 t0Var5;
        ?? r13;
        float f10;
        l0.o0 o0Var;
        l0.t0 t0Var6;
        Object obj2;
        final l0.t0 t0Var7;
        Object obj3;
        Object obj4;
        Object objI;
        String str2;
        String str3;
        boolean z14;
        Object obj5;
        l0.t0 t0Var8;
        Object obj6;
        Object objI2;
        l0.o oVar2;
        final l0 l0Var2 = l0Var;
        l0.o oVar3 = oVar;
        l0.o0 o0Var2 = l0.o0.f26392e;
        l0.o0 o0Var3 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(onSignIn, "onSignIn");
        kotlin.jvm.internal.m.f(onCreateServer, "onCreateServer");
        kotlin.jvm.internal.m.f(onOpenConsole, "onOpenConsole");
        oVar3.X(-1023299634);
        int i11 = (i4 & 6) == 0 ? (oVar3.i(l0Var2) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i11 |= oVar3.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar3.h(z8) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar3.i(onSignIn) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar3.i(onCreateServer) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i11 |= oVar3.i(onOpenConsole) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i11 |= oVar3.h(z10) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((i12 & 599187) == 599186 && oVar3.E()) {
            oVar3.Q();
            oVar2 = oVar3;
        } else {
            l0.t0 t0VarY = l0.p.y(l0Var2.f2536d, oVar3);
            l0.t0 t0VarY2 = l0.p.y(l0Var2.f2539g, oVar3);
            l0.t0 t0VarY3 = l0.p.y(l0Var2.f2540h, oVar3);
            l0.t0 t0VarY4 = l0.p.y(l0Var2.f2537e, oVar3);
            l0.t0 t0VarY5 = l0.p.y(l0Var2.f2541i, oVar3);
            l0.t0 t0VarY6 = l0.p.y(l0Var2.j, oVar3);
            l0.t0 t0VarY7 = l0.p.y(l0Var2.f2534b.f30695m, oVar3);
            l0.t0 t0VarY8 = l0.p.y(l0Var2.f2542k, oVar3);
            l0.t0 t0VarY9 = l0.p.y(e2.f2422a, oVar3);
            oVar3.W(1849434622);
            Object objM = oVar3.M();
            Object obj7 = objM;
            if (objM == o0Var3) {
                Object objM2 = l0.p.M(Boolean.FALSE, o0Var2);
                oVar3.i0(objM2);
                obj7 = objM2;
            }
            final l0.t0 t0Var9 = (l0.t0) obj7;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            Object obj8 = objH;
            if (objH == o0Var3) {
                Object objM3 = l0.p.M("", o0Var2);
                oVar3.i0(objM3);
                obj8 = objM3;
            }
            l0.t0 t0Var10 = (l0.t0) obj8;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            Object obj9 = objH2;
            if (objH2 == o0Var3) {
                Object objM4 = l0.p.M(null, o0Var2);
                oVar3.i0(objM4);
                obj9 = objM4;
            }
            l0.t0 t0Var11 = (l0.t0) obj9;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar3, false);
            Object obj10 = objH3;
            if (objH3 == o0Var3) {
                Object objM5 = l0.p.M(Boolean.FALSE, o0Var2);
                oVar3.i0(objM5);
                obj10 = objM5;
            }
            l0.t0 t0Var12 = (l0.t0) obj10;
            oVar3.s(false);
            Object obj11 = (Context) oVar3.l(t1.n0.f32617b);
            oVar3.W(1036479141);
            boolean z15 = !((Boolean) l0.p.y(ff.f.f21757f, oVar3).getValue()).booleanValue() && ((Boolean) l0.p.y(qf.e.f30603h, oVar3).getValue()).booleanValue();
            oVar3.s(false);
            Boolean boolValueOf = Boolean.valueOf(z2);
            oVar3.W(-1633490746);
            int i13 = i12 & 112;
            boolean zI = oVar3.i(l0Var2) | (i13 == 32);
            Object objM6 = oVar3.M();
            Object obj12 = objM6;
            if (zI || objM6 == o0Var3) {
                Object d0Var = new d0(l0Var2, z2);
                oVar3.i0(d0Var);
                obj12 = d0Var;
            }
            oVar3.s(false);
            l0.p.e(boolValueOf, (kg.c) obj12, oVar3);
            String str4 = (String) t0VarY9.getValue();
            oVar3.W(-1746271574);
            boolean zG = oVar3.g(t0VarY9);
            Object objM7 = oVar3.M();
            if (zG || objM7 == o0Var3) {
                objM7 = new e0(t0VarY9, t0Var10, t0Var9, null, 0);
                oVar3.i0(objM7);
            }
            oVar3.s(false);
            l0.p.h(str4, (kg.e) objM7, oVar3);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            Boolean bool2 = (Boolean) t0Var9.getValue();
            bool2.getClass();
            String str5 = (String) t0Var10.getValue();
            oVar3.W(-1224400529);
            boolean zG2 = (i13 == 32) | oVar3.g(t0VarY4) | oVar3.i(l0Var2);
            Object objM8 = oVar3.M();
            if (zG2 || objM8 == o0Var3) {
                bool = bool2;
                z11 = false;
                f0Var = new f0(z2, l0Var2, t0Var9, t0Var10, t0VarY4, (ag.c) null);
                l0Var2 = l0Var2;
                t0Var = t0VarY4;
                oVar3.i0(f0Var);
            } else {
                bool = bool2;
                t0Var = t0VarY4;
                f0Var = objM8;
                z11 = false;
            }
            oVar3.s(z11);
            l0.p.f(boolValueOf2, bool, str5, (kg.e) f0Var, oVar3);
            Boolean bool3 = (Boolean) t0VarY8.getValue();
            bool3.getClass();
            oVar3.W(-1224400529);
            boolean zG3 = oVar3.g(t0VarY8) | oVar3.i(l0Var2) | oVar3.i(obj11);
            Object objM9 = oVar3.M();
            if (zG3 || objM9 == o0Var3) {
                t0Var2 = t0Var12;
                g0Var = new g0(l0Var2, obj11, t0VarY8, t0Var2, (ag.c) null, 0);
                oVar3.i0(g0Var);
            } else {
                g0Var = objM9;
                t0Var2 = t0Var12;
            }
            oVar3.s(z11);
            l0.p.h(bool3, (kg.e) g0Var, oVar3);
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(12);
            x0.l lVar = x0.l.f35300a;
            x0.o oVarA = t1.f0.A(lVar, "friend_servers");
            oVar3.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar3);
            oVar3.W(-1323940314);
            int i14 = oVar3.P;
            l0.e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            kg.a aVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(aVar);
            } else {
                oVar3.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar3);
            l0.p.V(e1VarO, s1.j.f31846e, oVar3);
            s1.h hVar = s1.j.f31848g;
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar3, i14, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
            if (((List) t0VarY.getValue()).isEmpty()) {
                t0Var3 = t0Var11;
                z12 = false;
                i10 = 458752;
                oVar3.W(1213544682);
                oVar3.s(false);
            } else {
                oVar3.W(1212502958);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.hr_title);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str2 = (String) objI2;
                    if (str2 == null) {
                        str2 = "Friends' servers";
                    }
                } else {
                    str2 = "Friends' servers";
                }
                i10 = 458752;
                a7.b(str2, androidx.compose.foundation.layout.a.n(lVar, 4, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12), of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24012f, oVar3, 432, 0, 65528);
                oVar3.W(1563140027);
                for (e eVar : (List) t0VarY.getValue()) {
                    boolean zBooleanValue = ((Boolean) t0VarY3.getValue()).booleanValue();
                    vf.g gVar = (vf.g) t0VarY5.getValue();
                    if (gVar == null) {
                        str3 = null;
                    } else {
                        if (!kotlin.jvm.internal.m.a(gVar.f34445a, eVar.f2404a)) {
                            gVar = null;
                        }
                        if (gVar != null) {
                            str3 = (String) gVar.f34446b;
                        } else {
                            str3 = null;
                        }
                    }
                    oVar3.W(-1633490746);
                    boolean zI2 = oVar3.i(l0Var2) | oVar3.i(eVar);
                    Object objM10 = oVar3.M();
                    if (zI2 || objM10 == o0Var3) {
                        z14 = false;
                        Object lVar2 = new l(l0Var2, eVar, false ? 1 : 0);
                        oVar3.i0(lVar2);
                        obj5 = lVar2;
                    } else {
                        z14 = false;
                        obj5 = objM10;
                    }
                    kg.c cVar = (kg.c) obj5;
                    oVar3.s(z14);
                    oVar3.W(-1633490746);
                    boolean zI3 = oVar3.i(l0Var2) | oVar3.i(eVar);
                    Object objM11 = oVar3.M();
                    Object obj13 = objM11;
                    if (zI3 || objM11 == o0Var3) {
                        Object lVar3 = new l(l0Var2, eVar, 1);
                        oVar3.i0(lVar3);
                        obj13 = lVar3;
                    }
                    kg.c cVar2 = (kg.c) obj13;
                    oVar3.s(false);
                    oVar3.W(-1633490746);
                    boolean zI4 = oVar3.i(eVar);
                    Object objM12 = oVar3.M();
                    if (zI4 || objM12 == o0Var3) {
                        t0Var8 = t0Var11;
                        Object c0Var = new af.c0(1, eVar, t0Var8);
                        oVar3.i0(c0Var);
                        obj6 = c0Var;
                    } else {
                        t0Var8 = t0Var11;
                        obj6 = objM12;
                    }
                    kg.a aVar2 = (kg.a) obj6;
                    oVar3.s(false);
                    oVar3.W(-1633490746);
                    boolean zI5 = ((i12 & 458752) == 131072) | oVar3.i(eVar);
                    Object objM13 = oVar3.M();
                    Object obj14 = objM13;
                    if (zI5 || objM13 == o0Var3) {
                        Object c0Var2 = new af.c0(2, onOpenConsole, eVar);
                        oVar3.i0(c0Var2);
                        obj14 = c0Var2;
                    }
                    kg.a aVar3 = (kg.a) obj14;
                    oVar3.s(false);
                    boolean zBooleanValue2 = ((Boolean) t0VarY7.getValue()).booleanValue();
                    oVar3.W(-1746271574);
                    boolean zI6 = oVar3.i(obj11) | oVar3.i(l0Var2) | oVar3.i(eVar);
                    Object objM14 = oVar3.M();
                    Object obj15 = objM14;
                    if (zI6 || objM14 == o0Var3) {
                        Object r0Var = new af.r0(2, obj11, l0Var2, eVar);
                        oVar3.i0(r0Var);
                        obj15 = r0Var;
                    }
                    oVar3.s(false);
                    a(eVar, zBooleanValue, str3, cVar, cVar2, aVar2, aVar3, zBooleanValue2, (kg.a) obj15, oVar3, 0);
                    if (eVar.a()) {
                        oVar3.W(-544211578);
                        qf.t.a(l0Var2.f2534b, "friend_extend", oVar3, 48);
                    } else {
                        oVar3.W(309349669);
                    }
                    oVar3.s(false);
                    t0Var11 = t0Var8;
                }
                t0Var3 = t0Var11;
                z12 = false;
                oVar3.s(false);
                if (z8) {
                    oVar3.W(1213534762);
                } else {
                    oVar3.W(1563166006);
                    f(onCreateServer, oVar3, (i12 >> 12) & 14);
                }
                oVar3.s(false);
                oVar3.s(false);
            }
            String str6 = (String) r26.getValue();
            if (str6 == null) {
                oVar3.W(1213563374);
            } else {
                oVar3.W(1213563375);
                if (((Boolean) t0Var9.getValue()).booleanValue()) {
                    z12 = false;
                    oVar3.W(-1844501940);
                } else {
                    oVar3.W(633234459);
                    a7.b(str6, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                    z12 = false;
                }
                oVar3.s(z12);
            }
            oVar3.s(z12);
            String str7 = (String) t0VarY6.getValue();
            if (str7 == null) {
                oVar3.W(1213670169);
            } else {
                oVar3.W(1213670170);
                a7.b(str7, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                z12 = false;
            }
            oVar3.s(z12);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.hr_add);
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "Add a friend's server";
                }
            } else {
                str = "Add a friend's server";
            }
            String str8 = str;
            oVar3.W(-1633490746);
            boolean zI7 = oVar3.i(l0Var2);
            Object objM15 = oVar3.M();
            if (zI7 || objM15 == o0Var3) {
                z13 = false;
                final boolean z16 = false ? 1 : 0;
                Object obj16 = new kg.a() { // from class: bf.o
                    @Override // kg.a
                    public final Object invoke() {
                        switch (z16) {
                            case 0:
                                t0Var9.setValue(Boolean.TRUE);
                                l0Var2.f2539g.j(null);
                                break;
                            default:
                                String raw = (String) t0Var9.getValue();
                                kotlin.jvm.internal.m.f(raw, "raw");
                                l0 l0Var3 = l0Var2;
                                l0Var3.a(new b5.q(raw, l0Var3, (ag.c) null, 3));
                                break;
                        }
                        return vf.r.f34459a;
                    }
                };
                oVar3.i0(obj16);
                obj = obj16;
            } else {
                z13 = false;
                obj = objM15;
            }
            kg.a aVar4 = (kg.a) obj;
            oVar3.s(z13);
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            of.a aVar5 = of.a.Stone;
            h1.f fVarF = a5.f3203c;
            if (fVarF != null) {
                t0Var4 = t0Var10;
            } else {
                h1.e eVar2 = new h1.e("Filled.GroupAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i15 = h1.i0.f23008a;
                long j10 = d1.u.f19344b;
                d1.o0 o0Var4 = new d1.o0(j10);
                h1.g gVar2 = new h1.g(0);
                t0Var4 = r21;
                gVar2.j(22.0f, 9.0f);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f);
                gVar2.i(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f);
                gVar2.i(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f);
                gVar2.i(2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f);
                gVar2.i(2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f);
                gVar2.i(2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                gVar2.i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f);
                gVar2.c();
                h1.e.a(eVar2, gVar2.f22978a, o0Var4);
                d1.o0 o0Var5 = new d1.o0(j10);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new h1.o(8.0f, 12.0f));
                arrayList.add(new h1.t(2.21f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.0f, -1.79f, 4.0f, -4.0f));
                arrayList.add(new h1.y(-1.79f, -4.0f, -4.0f, -4.0f));
                arrayList.add(new h1.q(4.0f, 5.79f, 4.0f, 8.0f));
                arrayList.add(new h1.q(5.79f, 12.0f, 8.0f, 12.0f));
                h1.k kVar = h1.k.f23016c;
                arrayList.add(kVar);
                h1.e.a(eVar2, arrayList, o0Var5);
                d1.o0 o0Var6 = new d1.o0(j10);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new h1.o(8.0f, 13.0f));
                arrayList2.add(new h1.t(-2.67f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, 1.34f, -8.0f, 4.0f));
                arrayList2.add(new h1.a0(3.0f));
                arrayList2.add(new h1.u(16.0f));
                arrayList2.add(new h1.a0(-3.0f));
                arrayList2.add(new h1.l(16.0f, 14.34f, 10.67f, 13.0f, 8.0f, 13.0f));
                arrayList2.add(kVar);
                h1.e.a(eVar2, arrayList2, o0Var6);
                d1.o0 o0Var7 = new d1.o0(j10);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new h1.o(12.51f, 4.05f));
                arrayList3.add(new h1.l(13.43f, 5.11f, 14.0f, 6.49f, 14.0f, 8.0f));
                arrayList3.add(new h1.y(-0.57f, 2.89f, -1.49f, 3.95f));
                arrayList3.add(new h1.l(14.47f, 11.7f, 16.0f, 10.04f, 16.0f, 8.0f));
                arrayList3.add(new h1.q(14.47f, 4.3f, 12.51f, 4.05f));
                arrayList3.add(kVar);
                h1.e.a(eVar2, arrayList3, o0Var7);
                d1.o0 o0Var8 = new d1.o0(j10);
                ArrayList arrayList4 = new ArrayList(32);
                arrayList4.add(new h1.o(16.53f, 13.83f));
                arrayList4.add(new h1.l(17.42f, 14.66f, 18.0f, 15.7f, 18.0f, 17.0f));
                arrayList4.add(new h1.a0(3.0f));
                arrayList4.add(new h1.u(2.0f));
                arrayList4.add(new h1.a0(-3.0f));
                arrayList4.add(new h1.l(20.0f, 15.55f, 18.41f, 14.49f, 16.53f, 13.83f));
                fVarF = com.google.android.recaptcha.internal.a.f(arrayList4, kVar, eVar2, arrayList4, o0Var8);
                a5.f3203c = fVarF;
            }
            of.l.b(str8, aVar4, fillElement, aVar5, fVarF, false, 48, false, false, oVar, 1576320, 416);
            l0.o oVar4 = oVar;
            l.c.w(oVar4, false, true, false, false);
            if (z15 && ((Boolean) t0Var9.getValue()).booleanValue() && ((h2) t0Var.getValue()) == null) {
                oVar4.W(156671710);
                String str9 = (String) t0Var4.getValue();
                oVar4.W(5004770);
                Object objM16 = oVar4.M();
                if (objM16 == o0Var3) {
                    t0Var7 = t0Var4;
                    af.z zVar = new af.z(t0Var7, 5);
                    oVar4.i0(zVar);
                    obj3 = zVar;
                } else {
                    t0Var7 = t0Var4;
                    obj3 = objM16;
                }
                kg.c cVar3 = (kg.c) obj3;
                oVar4.s(false);
                boolean zBooleanValue3 = ((Boolean) t0VarY3.getValue()).booleanValue();
                String str10 = (String) t0VarY2.getValue();
                oVar4.W(-1633490746);
                boolean zI8 = oVar4.i(l0Var2);
                Object objM17 = oVar4.M();
                Object obj17 = objM17;
                if (zI8 || objM17 == o0Var3) {
                    af.t2 t2Var = new af.t2(3, l0Var2, t0Var7);
                    oVar4.i0(t2Var);
                    obj17 = t2Var;
                }
                kg.c cVar4 = (kg.c) obj17;
                oVar4.s(false);
                oVar4.W(-1633490746);
                boolean zI9 = oVar4.i(l0Var2);
                Object objM18 = oVar4.M();
                Object obj18 = objM18;
                if (zI9 || objM18 == o0Var3) {
                    final int i16 = 1;
                    kg.a aVar6 = new kg.a() { // from class: bf.o
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i16) {
                                case 0:
                                    t0Var7.setValue(Boolean.TRUE);
                                    l0Var2.f2539g.j(null);
                                    break;
                                default:
                                    String raw = (String) t0Var7.getValue();
                                    kotlin.jvm.internal.m.f(raw, "raw");
                                    l0 l0Var3 = l0Var2;
                                    l0Var3.a(new b5.q(raw, l0Var3, (ag.c) null, 3));
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    oVar4.i0(aVar6);
                    obj18 = aVar6;
                }
                kg.a aVar7 = (kg.a) obj18;
                oVar4.s(false);
                oVar4.W(-1746271574);
                boolean zI10 = oVar4.i(l0Var2);
                Object objM19 = oVar4.M();
                if (zI10 || objM19 == o0Var3) {
                    w wVar = new w(l0Var2, t0Var9, t0Var7, 2);
                    oVar4.i0(wVar);
                    obj4 = wVar;
                } else {
                    obj4 = objM19;
                }
                oVar4.s(false);
                t0Var5 = t0Var7;
                r13 = 0;
                f10 = 22.0f;
                d(str9, cVar3, z2, zBooleanValue3, str10, onSignIn, z10, cVar4, aVar7, (kg.a) obj4, oVar4, ((i12 << 3) & 896) | 48 | ((i12 << 6) & i10) | (i12 & 3670016));
                oVar4.s(false);
            } else {
                t0Var5 = t0Var4;
                r13 = 0;
                f10 = 22.0f;
                oVar4.W(562117108);
                oVar4.s(false);
            }
            int i17 = 6;
            if (z15) {
                oVar4.W(156682554);
                h2 h2Var = (h2) t0Var.getValue();
                if (h2Var == null) {
                    oVar4.W(562191879);
                    oVar4.s(r13);
                    l0Var2 = l0Var2;
                    o0Var = o0Var3;
                } else {
                    oVar4.W(562191880);
                    d1.m0 m0VarA = of.h0.a(f10);
                    long j11 = of.k.f28725b;
                    oVar4.W(5004770);
                    boolean zI11 = oVar4.i(l0Var2);
                    Object objM20 = oVar4.M();
                    o0Var = o0Var3;
                    Object obj19 = objM20;
                    if (zI11 || objM20 == o0Var) {
                        af.y yVar = new af.y(l0Var2, i17);
                        oVar4.i0(yVar);
                        obj19 = yVar;
                    }
                    kg.a aVar8 = (kg.a) obj19;
                    oVar4.s(r13);
                    l0Var2 = l0Var2;
                    l0.t0 t0Var13 = t0Var5;
                    int i18 = 1;
                    j0.w.a(aVar8, t0.f.b(oVar4, -1513644313, new af.z0((Object) l0Var2, t0Var9, t0Var13, t0VarY3, 1)), null, t0.f.b(oVar4, -1175141143, new af.x0(i18, l0Var2, t0Var9, t0Var13)), null, t0.f.b(oVar4, -836637973, new k(h2Var, r13)), t0.f.b(oVar4, -667386388, new af.a1(i18, h2Var, (Object) r26)), m0VarA, j11, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar4, 102435888, 0, 15892);
                    oVar4.s(r13);
                }
                oVar4.s(r13);
            } else {
                l0Var2 = l0Var2;
                o0Var = o0Var3;
                oVar4.W(563771764);
                oVar4.s(r13);
            }
            e eVar3 = (e) t0Var3.getValue();
            if (eVar3 == null) {
                oVar4.W(563808994);
                oVar4.s(r13);
            } else {
                oVar4.W(563808995);
                d1.m0 m0VarA2 = of.h0.a(f10);
                long j12 = of.k.f28725b;
                oVar4.W(5004770);
                Object objM21 = oVar4.M();
                if (objM21 == o0Var) {
                    t0Var6 = t0Var3;
                    af.i0 i0Var = new af.i0(t0Var6, 17);
                    oVar4.i0(i0Var);
                    obj2 = i0Var;
                } else {
                    t0Var6 = t0Var3;
                    obj2 = objM21;
                }
                oVar4.s(r13);
                int i19 = 2;
                j0.w.a((kg.a) obj2, t0.f.b(oVar4, 354742676, new af.x0(i19, l0Var2, eVar3, t0Var6)), null, t0.f.b(oVar4, -1421332398, new af.j2(t0Var6, 1)), null, t0.f.b(oVar4, 1097559824, new af.d0(eVar3, i19)), f2305e, m0VarA2, j12, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar4, 102435894, 0, 15892);
                oVar4.s(r13);
            }
            if (z15 && ((Boolean) t0Var2.getValue()).booleanValue()) {
                Object objC = t.f.c(156759232, 5004770, oVar4);
                Object obj20 = objC;
                if (objC == o0Var) {
                    af.i0 i0Var2 = new af.i0(t0Var2, 18);
                    oVar4.i0(i0Var2);
                    obj20 = i0Var2;
                }
                oVar4.s(r13);
                e((kg.a) obj20, oVar4, 6);
            } else {
                oVar4.W(564616948);
            }
            oVar4.s(r13);
            oVar2 = oVar4;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: bf.n
                @Override // kg.e
                public final Object invoke(Object obj21, Object obj22) throws Throwable {
                    ((Integer) obj22).getClass();
                    a.b(l0Var2, z2, z8, onSignIn, onCreateServer, onOpenConsole, z10, (l0.o) obj21, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void c(final xe.g gVar, final boolean z2, final l0 l0Var, final kg.a onGetPremium, kg.c onManage, final kg.a onDismiss, l0.o oVar, int i4) throws Throwable {
        l0.o0 o0Var = l0.o0.f26392e;
        kotlin.jvm.internal.m.f(onGetPremium, "onGetPremium");
        kotlin.jvm.internal.m.f(onManage, "onManage");
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-750685325);
        if (((i4 | (oVar.g(gVar) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.i(l0Var) ? 256 : 128) | (oVar.i(onManage) ? 16384 : 8192)) & 74899) == 74898 && oVar.E()) {
            oVar.Q();
        } else {
            l0.t0 t0VarY = l0.p.y(l0Var.f2538f, oVar);
            final l0.t0 t0VarY2 = l0.p.y(l0Var.f2540h, oVar);
            final l0.t0 t0VarY3 = l0.p.y(l0Var.f2539g, oVar);
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                objM = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objM);
            }
            final l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(Boolean.FALSE, o0Var);
                oVar.i0(objH);
            }
            final l0.t0 t0Var2 = (l0.t0) objH;
            oVar.s(false);
            final Context context = (Context) oVar.l(t1.n0.f32617b);
            final t1.y0 y0Var = (t1.y0) oVar.l(t1.c1.f32533d);
            oVar.W(5004770);
            boolean zI = oVar.i(l0Var);
            Object objM2 = oVar.M();
            if (zI || objM2 == o0Var2) {
                objM2 = new j(l0Var, 0);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.e(vf.r.f34459a, (kg.c) objM2, oVar);
            final g gVar2 = (g) t0VarY.getValue();
            j0.w.a(onDismiss, t0.f.b(oVar, -1145703493, new kg.e() { // from class: bf.m
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.o oVar2 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                        oVar2.Q();
                    } else if (gVar2 == null) {
                        oVar2.W(-1509427519);
                        oVar2.W(-1224400529);
                        boolean z8 = z2;
                        boolean zH = oVar2.h(z8);
                        l0 l0Var2 = l0Var;
                        boolean zI2 = zH | oVar2.i(l0Var2);
                        xe.g gVar3 = gVar;
                        boolean zG = zI2 | oVar2.g(gVar3);
                        Object objM3 = oVar2.M();
                        if (zG || objM3 == l0.k.f26310a) {
                            objM3 = new c0(0, l0Var2, gVar3, t0Var, t0Var2, z8);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        of.f0.o((kg.a) objM3, null, !((Boolean) t0VarY2.getValue()).booleanValue(), null, null, null, null, a.f2316q, oVar2, 805306368, 506);
                        oVar2.s(false);
                    } else {
                        oVar2.W(-1509415768);
                        of.f0.o(onDismiss, null, false, null, null, null, null, a.f2317r, oVar2, 805306368, 510);
                        oVar2.s(false);
                    }
                    return vf.r.f34459a;
                }
            }), null, t0.f.b(oVar, -478321603, new af.x0(3, onManage, gVar, onDismiss)), null, f2319t, t0.f.b(oVar, -1624732416, new kg.e() { // from class: bf.t
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    l0.o oVar2;
                    t tVar;
                    boolean z8;
                    boolean z10;
                    s1.i iVar;
                    s1.h hVar;
                    l0.o oVar3;
                    boolean z11;
                    s1.i iVar2;
                    s1.h hVar2;
                    l0.o oVar4 = (l0.o) obj;
                    if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                        oVar4.Q();
                    } else {
                        u.n1 n1VarL = kb.a2.l(oVar4);
                        x0.l lVar = x0.l.f35300a;
                        x0.o oVarO = kb.a2.o(lVar, n1VarL);
                        x.d dVar = x.i.f35174a;
                        x.f fVar = new x.f(10);
                        oVar4.W(-483455358);
                        x0.e eVar = x0.b.H;
                        q1.h0 h0VarA = x.s.a(fVar, eVar, oVar4);
                        oVar4.W(-1323940314);
                        int i10 = oVar4.P;
                        l0.e1 e1VarO = oVar4.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar3 = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarO);
                        oVar4.Z();
                        if (oVar4.O) {
                            oVar4.n(iVar3);
                        } else {
                            oVar4.l0();
                        }
                        s1.h hVar3 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar3, oVar4);
                        s1.h hVar4 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar4, oVar4);
                        s1.h hVar5 = s1.j.f31848g;
                        if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar4, i10, hVar5);
                        }
                        l.c.v(oVar4, aVarH, oVar4, 0, 2058660585);
                        g gVar3 = gVar2;
                        l0.o0 o0Var3 = l0.k.f26310a;
                        if (gVar3 == null) {
                            oVar4.W(-440900558);
                            String strB = qf.c.b(new Object[]{gVar.f35955b}, R.string.hr_invite_text, "Friends add %1$s in McHost: they see whether it runs, the address and who plays, and get a notice when you switch it on. Free for everyone.");
                            long j10 = of.k.f28743u;
                            a7.b(strB, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar4, 384, 0, 131066);
                            x0.f fVar2 = x0.b.F;
                            oVar4.W(693286680);
                            x.d dVar2 = x.i.f35174a;
                            q1.h0 h0VarA2 = x.a1.a(dVar2, fVar2, oVar4);
                            oVar4.W(-1323940314);
                            int i11 = oVar4.P;
                            l0.e1 e1VarO2 = oVar4.o();
                            t0.a aVarH2 = q1.v0.h(lVar);
                            oVar4.Z();
                            if (oVar4.O) {
                                iVar = iVar3;
                                oVar4.n(iVar);
                            } else {
                                iVar = iVar3;
                                oVar4.l0();
                            }
                            l0.p.V(h0VarA2, hVar3, oVar4);
                            l0.p.V(e1VarO2, hVar4, oVar4);
                            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i11))) {
                                hVar = hVar5;
                                l.c.r(i11, oVar4, i11, hVar);
                            } else {
                                hVar = hVar5;
                            }
                            l.c.v(oVar4, aVarH2, oVar4, 0, 2058660585);
                            x.f0 f0Var = x.f0.f35158c;
                            x0.o oVarB = f0Var.b(1.0f, true);
                            oVar4.W(-483455358);
                            x.b bVar = x.i.f35176c;
                            q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar4);
                            oVar4.W(-1323940314);
                            int i12 = oVar4.P;
                            l0.e1 e1VarO3 = oVar4.o();
                            t0.a aVarH3 = q1.v0.h(oVarB);
                            oVar4.Z();
                            if (oVar4.O) {
                                oVar4.n(iVar);
                            } else {
                                oVar4.l0();
                            }
                            l0.p.V(h0VarA3, hVar3, oVar4);
                            l0.p.V(e1VarO3, hVar4, oVar4);
                            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i12))) {
                                l.c.r(i12, oVar4, i12, hVar);
                            }
                            l.c.v(oVar4, aVarH3, oVar4, 0, 2058660585);
                            String strF = qf.c.f(R.string.hr_power_row, "Friends may switch it on and off");
                            long j11 = of.k.f28742t;
                            l0.i2 i2Var = d7.f24060a;
                            s1.h hVar6 = hVar;
                            s1.i iVar4 = iVar;
                            a7.b(strF, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var)).f24016k, oVar4, 384, 0, 65530);
                            a7.b(qf.c.f(R.string.hr_power_premium_owner, "A server owner with Premium lets friends switch the server on and off."), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var)).f24017l, oVar4, 384, 0, 65530);
                            l.c.w(oVar4, false, true, false, false);
                            l0.t0 t0Var3 = t0Var;
                            boolean zBooleanValue = ((Boolean) t0Var3.getValue()).booleanValue();
                            boolean z12 = z2;
                            boolean z13 = zBooleanValue && z12;
                            l0.h2 h2Var = t0VarY2;
                            boolean z14 = z12 && !((Boolean) h2Var.getValue()).booleanValue();
                            x0.o oVarA = t1.f0.A(lVar, "invite_power");
                            oVar4.W(5004770);
                            Object objM3 = oVar4.M();
                            if (objM3 == o0Var3) {
                                objM3 = new af.z(t0Var3, 6);
                                oVar4.i0(objM3);
                            }
                            oVar4.s(false);
                            of.f0.n(z13, (kg.c) objM3, oVarA, z14, null, null, oVar4, 432, 104);
                            l.c.w(oVar4, false, true, false, false);
                            if (z12) {
                                oVar3 = oVar4;
                                z11 = false;
                                oVar3.W(-439807188);
                            } else {
                                oVar4.W(-1399666106);
                                oVar3 = oVar4;
                                of.l.b(qf.c.f(R.string.hr_get_premium, "Get Premium"), onGetPremium, androidx.compose.foundation.layout.c.f1153a, of.a.Gold, f9.f.l(), false, 44, false, false, oVar3, 1576320, 416);
                                z11 = false;
                            }
                            oVar3.s(z11);
                            oVar3.W(693286680);
                            q1.h0 h0VarA4 = x.a1.a(dVar2, fVar2, oVar3);
                            oVar3.W(-1323940314);
                            int i13 = oVar3.P;
                            l0.e1 e1VarO4 = oVar3.o();
                            t0.a aVarH4 = q1.v0.h(lVar);
                            oVar3.Z();
                            if (oVar3.O) {
                                iVar2 = iVar4;
                                oVar3.n(iVar2);
                            } else {
                                iVar2 = iVar4;
                                oVar3.l0();
                            }
                            l0.p.V(h0VarA4, hVar3, oVar3);
                            l0.p.V(e1VarO4, hVar4, oVar3);
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i13))) {
                                hVar2 = hVar6;
                                l.c.r(i13, oVar3, i13, hVar2);
                            } else {
                                hVar2 = hVar6;
                            }
                            l.c.v(oVar3, aVarH4, oVar3, 0, 2058660585);
                            x0.o oVarB2 = f0Var.b(1.0f, true);
                            oVar3.W(-483455358);
                            q1.h0 h0VarA5 = x.s.a(bVar, eVar, oVar3);
                            oVar3.W(-1323940314);
                            int i14 = oVar3.P;
                            l0.e1 e1VarO5 = oVar3.o();
                            t0.a aVarH5 = q1.v0.h(oVarB2);
                            oVar3.Z();
                            if (oVar3.O) {
                                oVar3.n(iVar2);
                            } else {
                                oVar3.l0();
                            }
                            l0.p.V(h0VarA5, hVar3, oVar3);
                            l0.p.V(e1VarO5, hVar4, oVar3);
                            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                                l.c.r(i14, oVar3, i14, hVar2);
                            }
                            l.c.v(oVar3, aVarH5, oVar3, 0, 2058660585);
                            l0.o oVar5 = oVar3;
                            a7.b(qf.c.f(R.string.hr_console_row, "Friends may watch the console"), null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var)).f24016k, oVar5, 384, 0, 65530);
                            a7.b(qf.c.f(R.string.hr_console_hint, "The console can show players' connection details. Only for people you trust."), null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar5.l(i2Var)).f24017l, oVar5, 384, 0, 65530);
                            l.c.w(oVar5, false, true, false, false);
                            l0.t0 t0Var4 = t0Var2;
                            boolean zBooleanValue2 = ((Boolean) t0Var4.getValue()).booleanValue();
                            oVar5.W(5004770);
                            Object objM4 = oVar5.M();
                            if (objM4 == o0Var3) {
                                objM4 = new af.z(t0Var4, 7);
                                oVar5.i0(objM4);
                            }
                            oVar5.s(false);
                            of.f0.n(zBooleanValue2, (kg.c) objM4, null, !((Boolean) h2Var.getValue()).booleanValue(), null, null, oVar5, 48, 108);
                            l.c.w(oVar5, false, true, false, false);
                            a7.b(qf.c.f(R.string.hr_invite_rules, "One invitation is good for up to 10 friends for 7 days. You can remove anyone later."), null, of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar5.l(i2Var)).f24020o, oVar5, 384, 0, 65530);
                            oVar2 = oVar5;
                            oVar2.s(false);
                            tVar = this;
                            z8 = false;
                        } else {
                            oVar4.W(-438875204);
                            String strA = gVar3.a();
                            oVar4.W(5004770);
                            boolean zG = oVar4.g(strA);
                            Object objM5 = oVar4.M();
                            if (zG || objM5 == o0Var3) {
                                objM5 = new d1.f(cf.e1.s(gVar3.a()));
                                oVar4.i0(objM5);
                            }
                            d1.f fVar3 = (d1.f) objM5;
                            oVar4.s(false);
                            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(fillElement, d1.u.f19345c, of.h0.a(12)), 8);
                            x0.g gVar4 = x0.b.f35287d;
                            oVar4.W(733328855);
                            q1.h0 h0VarC = x.n.c(gVar4, false, oVar4);
                            oVar4.W(-1323940314);
                            int i15 = oVar4.P;
                            l0.e1 e1VarO6 = oVar4.o();
                            t0.a aVarH6 = q1.v0.h(oVarJ);
                            oVar4.Z();
                            if (oVar4.O) {
                                oVar4.n(iVar3);
                            } else {
                                oVar4.l0();
                            }
                            l0.p.V(h0VarC, hVar3, oVar4);
                            l0.p.V(e1VarO6, hVar4, oVar4);
                            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i15))) {
                                l.c.r(i15, oVar4, i15, hVar5);
                            }
                            l.c.v(oVar4, aVarH6, oVar4, 0, 2058660585);
                            f9.f.c(fVar3, qf.c.f(R.string.t_c5b4388de9, "Invitation QR code"), androidx.compose.foundation.layout.c.l(lVar, 200), oVar4, 384, 248);
                            l.c.w(oVar4, false, true, false, false);
                            String strF2 = qf.c.f(R.string.hr_code_label, "Code");
                            long j12 = of.k.f28743u;
                            l0.i2 i2Var2 = d7.f24060a;
                            a7.b(strF2, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var2)).f24019n, oVar4, 384, 0, 65530);
                            a7.b(gVar3.b(), t1.f0.A(lVar, "invite_code"), of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var2)).f24012f, oVar4, 432, 0, 65528);
                            a7.b(qf.c.f(R.string.hr_invite_after, "Friends without McHost get it from Google Play through the link; the invitation opens by itself after the install."), null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(i2Var2)).f24017l, oVar4, 384, 0, 65530);
                            oVar2 = oVar4;
                            String strF3 = qf.c.f(R.string.hr_share_invite, "Share invitation");
                            oVar2.W(-1633490746);
                            tVar = this;
                            Context context2 = context;
                            boolean zI2 = oVar2.i(context2) | oVar2.g(gVar3);
                            Object objM6 = oVar2.M();
                            if (zI2 || objM6 == o0Var3) {
                                objM6 = new af.c0(3, context2, gVar3);
                                oVar2.i0(objM6);
                            }
                            oVar2.s(false);
                            of.l.b(strF3, (kg.a) objM6, fillElement, null, cf.c1.j(), false, 48, false, false, oVar2, 1573248, 424);
                            String strF4 = qf.c.f(R.string.hr_copy_code, "Copy code");
                            oVar2.W(-1633490746);
                            t1.y0 y0Var2 = y0Var;
                            boolean zI3 = oVar2.i(y0Var2) | oVar2.g(gVar3);
                            Object objM7 = oVar2.M();
                            if (zI3 || objM7 == o0Var3) {
                                objM7 = new af.c0(4, y0Var2, gVar3);
                                oVar2.i0(objM7);
                            }
                            z8 = false;
                            oVar2.s(false);
                            of.l.b(strF4, (kg.a) objM7, fillElement, of.a.Stone, nj.i(), false, 44, false, false, oVar2, 1576320, 416);
                            oVar2.s(false);
                        }
                        String str = (String) t0VarY3.getValue();
                        if (str == null) {
                            oVar2.W(-437080770);
                            oVar2.s(z8);
                            z10 = z8;
                        } else {
                            oVar2.W(-437080769);
                            l0.o oVar6 = oVar2;
                            a7.b(str, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                            oVar2 = oVar6;
                            z10 = false;
                            oVar2.s(false);
                        }
                        l.c.w(oVar2, z10, true, z10, z10);
                    }
                    return vf.r.f34459a;
                }
            }), of.h0.a(22.0f), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z(gVar, z2, l0Var, onGetPremium, onManage, onDismiss, i4);
        }
    }

    public static final void d(final String str, final kg.c cVar, final boolean z2, final boolean z8, final String str2, final kg.a aVar, final boolean z10, final kg.c cVar2, final kg.a aVar2, final kg.a aVar3, l0.o oVar, final int i4) throws Throwable {
        int i10;
        boolean z11;
        oVar.X(1477031456);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(cVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.h(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.h(z8) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.g(str2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar.i(aVar) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            z11 = z10;
            i10 |= oVar.h(z11) ? 1048576 : 524288;
        } else {
            z11 = z10;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar.i(cVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i10 |= oVar.i(aVar2) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i10 |= oVar.i(aVar3) ? 536870912 : 268435456;
        }
        int i11 = i10;
        if ((306783379 & i11) == 306783378 && oVar.E()) {
            oVar.Q();
        } else {
            g4.x xVar = new g4.x(7, false);
            oVar.W(5004770);
            boolean z12 = (29360128 & i11) == 8388608;
            Object objM = oVar.M();
            if (z12 || objM == l0.k.f26310a) {
                objM = new p(cVar2, 0);
                oVar.i0(objM);
            }
            oVar.s(false);
            e.h hVarH = cf.l3.H(xVar, (kg.c) objM, oVar, 0);
            j0.w.a(aVar3, t0.f.b(oVar, -1807109016, new q(z2, aVar2, z8, str)), null, t0.f.b(oVar, -207959958, new af.y0(1, aVar3)), null, j, t0.f.b(oVar, -2104203667, new h7(z2, z11, aVar, str, cVar, hVarH, str2)), of.h0.a(22.0f), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i11 >> 27) & 14) | 102435888, 0, 15892);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: bf.r
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    a.d(str, cVar, z2, z8, str2, aVar, z10, cVar2, aVar2, aVar3, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void e(kg.a aVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(-1500103223);
        if ((i4 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            g4.x xVar = new g4.x(4);
            oVar.W(5004770);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = new androidx.room.c0(1, aVar);
                oVar.i0(objM);
            }
            oVar.s(false);
            e.h hVarH = cf.l3.H(xVar, (kg.c) objM, oVar, 0);
            d1.m0 m0VarA = of.h0.a(22.0f);
            long j10 = of.k.f28725b;
            oVar.W(-1633490746);
            boolean zI = oVar.i(context);
            Object objM2 = oVar.M();
            if (zI || objM2 == obj) {
                objM2 = new s(context, aVar, 0);
                oVar.i0(objM2);
            }
            oVar.s(false);
            j0.w.a((kg.a) objM2, t0.f.b(oVar, 1018908289, new af.x0(4, context, hVarH, aVar)), null, t0.f.b(oVar, -1886764993, new af.a1(context, aVar, 2)), f2313n, f2314o, f2315p, m0VarA, j10, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102460464, 0, 15876);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.y0(aVar, i4, 2);
        }
    }

    public static final void f(kg.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        l0.o oVar2;
        oVar.X(-996034718);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            float f10 = 16;
            oVar2 = oVar;
            of.l.c(null, null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, -1432425373, new u(0, aVar)), oVar2, 3456, 3);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v(aVar, i4, 0);
        }
    }

    public static final void g(Set set, boolean z2, kg.a aVar, kg.e eVar, l0.o oVar, int i4) throws Throwable {
        l0.o0 o0Var = l0.o0.f26392e;
        oVar.X(2097775024);
        if (((i4 | (oVar.i(set) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.i(eVar) ? 2048 : 1024)) & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM == o0Var2) {
                objM = l0.p.M(set, o0Var);
                oVar.i0(objM);
            }
            l0.t0 t0Var = (l0.t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var2) {
                objH = l0.p.M(3600, o0Var);
                oVar.i0(objH);
            }
            l0.t0 t0Var2 = (l0.t0) objH;
            oVar.s(false);
            j0.w.a(aVar, t0.f.b(oVar, -1054465432, new o2(eVar, t0Var, t0Var2, z2)), null, t0.f.b(oVar, -2147100634, new af.y0(3, aVar)), null, t0.f.b(oVar, 1055231460, new af.e3(z2, 1, (byte) 0)), t0.f.b(oVar, -1638569789, new z0(1, t0Var, t0Var2, z2)), null, of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 16020);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new o2(set, z2, aVar, eVar, i4);
        }
    }

    public static final void h(String str, kg.a onBack, l0.o oVar, int i4) throws Throwable {
        int i10;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar2.X(465987215);
        int i11 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.i(onBack) ? 32 : 16);
        if ((i11 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            i10 = 0;
        } else {
            float f10 = 12;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 7);
            x0.f fVar = x0.b.F;
            x.d dVar = x.i.f35174a;
            x.f fVar2 = new x.f(f10);
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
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
            j0.t1.i(onBack, androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(x0.l.f35300a, 44), of.h0.a(f10)), of.k.f28725b, d1.h0.f19312a), false, null, null, f2320u, oVar2, ((i11 >> 3) & 14) | 196608, 28);
            a2.b0 b0Var = ((c7) oVar2.l(d7.f24060a)).f24012f;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            a7.b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), of.k.f28742t, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, (i11 & 14) | 384, 3120, 55288);
            oVar2 = oVar;
            i10 = 0;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y0(str, onBack, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:171:0x0539  */
    /* JADX WARN: Code duplicated, block: B:248:0x0866  */
    /* JADX WARN: Code duplicated, block: B:262:0x088a  */
    /* JADX WARN: Code duplicated, block: B:292:0x09db  */
    /* JADX WARN: Code duplicated, block: B:311:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:340:0x0bc9 A[EDGE_INSN: B:340:0x0bc9->B:339:0x0bc6 BREAK  A[LOOP:3: B:329:0x0bad->B:337:0x0bc2]] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(kg.a onBack, p3 p3Var, l0.o oVar, int i4) throws Throwable {
        final p3 p3Var2;
        int i10;
        Object next;
        l0.t0 t0Var;
        l0.t0 t0Var2;
        l0.t0 t0Var3;
        g3 g3Var;
        p3 p3Var3;
        String str;
        Object objI;
        Object j0Var;
        String str2;
        l0.t0 t0Var4;
        l0.t0 t0Var5;
        char c10;
        d1.u uVar;
        final p3 p3Var4;
        l0.t0 t0Var6;
        g3 g3Var2;
        d1.u uVar2;
        g3 g3Var3;
        l0.t0 t0Var7;
        l0.t0 t0Var8;
        int i11;
        l0.t0 t0Var9;
        l0.t0 t0Var10;
        l0.o0 o0Var;
        p3 p3Var5;
        x0.o oVar2;
        g3 g3Var4;
        l0.t0 t0Var11;
        l0.o0 o0Var2;
        char c11;
        char c12;
        String str3;
        l0.t0 t0Var12;
        String str4;
        l0.t0 t0Var13;
        boolean z2;
        Object objI2;
        Object objI3;
        String str5;
        Object objI4;
        Object objI5;
        g3 g3Var5;
        l0.t0 t0Var14;
        l0.t0 t0Var15;
        l0.t0 t0Var16;
        Set set;
        l0.t0 t0Var17;
        l0.t0 t0Var18;
        g3 g3Var6;
        l0.o0 o0Var3;
        p3 p3Var6;
        p3 p3Var7;
        p3 p3Var8;
        String str6;
        Object objI6;
        Object objI7;
        l0.o oVar3 = oVar;
        x0.l lVar = x0.l.f35300a;
        l0.o0 o0Var4 = l0.k.f26310a;
        final int i12 = 0;
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar3.X(1222585443);
        int i13 = i4 | (oVar3.i(onBack) ? 4 : 2) | 16;
        if ((i13 & 19) == 18 && oVar3.E()) {
            oVar3.Q();
            p3Var8 = p3Var;
        } else {
            oVar3.S();
            if ((i4 & 1) == 0 || oVar3.C()) {
                oVar3.W(1890788296);
                androidx.lifecycle.h1 h1VarA = m4.b.a(oVar3);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar3);
                oVar3.W(1729797275);
                androidx.lifecycle.z0 z0VarA = a5.A(p3.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar3);
                oVar3.s(false);
                oVar3.s(false);
                p3Var2 = (p3) z0VarA;
                i10 = i13 & (-113);
            } else {
                oVar3.Q();
                i10 = i13 & (-113);
                p3Var2 = p3Var;
            }
            int i14 = i10;
            oVar3.t();
            final l0.t0 t0VarY = l0.p.y(p3Var2.f2649b, oVar3);
            l0.t0 t0VarY2 = l0.p.y(p3Var2.f2650c, oVar3);
            l0.t0 t0VarY3 = l0.p.y(p3Var2.f2651d, oVar3);
            l0.t0 t0VarY4 = l0.p.y(p3Var2.f2652e, oVar3);
            l0.t0 t0VarY5 = l0.p.y(p3Var2.f2653f, oVar3);
            l0.t0 t0VarY6 = l0.p.y(p3Var2.f2656i, oVar3);
            final l0.t0 t0VarY7 = l0.p.y(p3Var2.j, oVar3);
            l0.t0 t0VarY8 = l0.p.y(p3Var2.f2654g, oVar3);
            l0.t0 t0VarY9 = l0.p.y(p3Var2.f2655h, oVar3);
            l0.t0 t0VarY10 = l0.p.y(p3Var2.f2657k, oVar3);
            l0.t0 t0VarY11 = l0.p.y(p3Var2.f2660n, oVar3);
            l0.t0 t0VarY12 = l0.p.y(p3Var2.f2658l, oVar3);
            l0.t0 t0VarY13 = l0.p.y(p3Var2.f2659m, oVar3);
            l0.p.y(e2.a(), oVar3);
            oVar3.W(1849434622);
            Object objM = oVar3.M();
            if (objM == o0Var4) {
                objM = l0.p.M("", l0.o0.f26392e);
                oVar3.i0(objM);
            }
            final l0.t0 t0Var19 = (l0.t0) objM;
            Object objE = a4.a.e(1849434622, oVar3);
            if (objE == o0Var4) {
                objE = l0.p.M(null, l0.o0.f26392e);
                oVar3.i0(objE);
            }
            l0.t0 t0Var20 = (l0.t0) objE;
            Object objE2 = a4.a.e(1849434622, oVar3);
            if (objE2 == o0Var4) {
                objE2 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar3.i0(objE2);
            }
            l0.t0 t0Var21 = (l0.t0) objE2;
            Object objE3 = a4.a.e(1849434622, oVar3);
            if (objE3 == o0Var4) {
                objE3 = l0.p.M(null, l0.o0.f26392e);
                oVar3.i0(objE3);
            }
            l0.t0 t0Var22 = (l0.t0) objE3;
            Object objE4 = a4.a.e(1849434622, oVar3);
            if (objE4 == o0Var4) {
                objE4 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar3.i0(objE4);
            }
            l0.t0 t0Var23 = (l0.t0) objE4;
            Object objE5 = a4.a.e(1849434622, oVar3);
            if (objE5 == o0Var4) {
                objE5 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar3.i0(objE5);
            }
            l0.t0 t0Var24 = (l0.t0) objE5;
            Object objE6 = a4.a.e(1849434622, oVar3);
            if (objE6 == o0Var4) {
                objE6 = l0.p.M("", l0.o0.f26392e);
                oVar3.i0(objE6);
            }
            l0.t0 t0Var25 = (l0.t0) objE6;
            oVar3.v();
            Context context = (Context) oVar3.l(t1.n0.c());
            androidx.lifecycle.p lifecycle = ((androidx.lifecycle.v) oVar3.l(t1.n0.f32619d)).getLifecycle();
            g4.x xVar = new g4.x(7);
            oVar3.W(5004770);
            boolean zI = oVar3.i(p3Var2);
            Object objM2 = oVar3.M();
            if (zI || objM2 == o0Var4) {
                objM2 = new kg.c() { // from class: bf.i2
                    @Override // kg.c
                    public final Object invoke(Object obj) {
                        switch (i12) {
                            case 0:
                                String str7 = ((se.s) obj).f32149a;
                                if (str7 != null) {
                                    p3 p3Var9 = p3Var2;
                                    p3Var9.b(new n3(str7, p3Var9, null));
                                }
                                return vf.r.f34459a;
                            default:
                                l0.d0 DisposableEffect = (l0.d0) obj;
                                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                                return new a3(p3Var2, 0);
                        }
                    }
                };
                oVar3.i0(objM2);
            }
            oVar3.v();
            final e.h hVarH = cf.l3.H(xVar, (kg.c) objM2, oVar3, 0);
            Iterator it = ((List) t0VarY3.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.m.a(((g3) next).f2455a, (String) t0Var20.getValue()));
            g3 g3Var7 = (g3) next;
            vf.r rVar = vf.r.f34459a;
            oVar3.W(-1633490746);
            boolean zI2 = oVar3.i(lifecycle) | oVar3.i(p3Var2);
            Object objM3 = oVar3.M();
            int i15 = 14;
            if (zI2 || objM3 == o0Var4) {
                objM3 = new a0.k(lifecycle, p3Var2, null, i15);
                oVar3.i0(objM3);
            }
            oVar3.v();
            l0.p.h(rVar, (kg.e) objM3, oVar3);
            l0.t0 t0VarY14 = l0.p.y(e2.f2423b, oVar3);
            l0.t0 t0VarY15 = l0.p.y(e2.f2424c, oVar3);
            String str7 = (String) t0VarY14.getValue();
            oVar3.W(-1746271574);
            boolean zG = oVar3.g(t0VarY14) | oVar3.i(p3Var2);
            Object objM4 = oVar3.M();
            if (zG || objM4 == o0Var4) {
                objM4 = new af.s(t0VarY14, p3Var2, t0Var20, null, 1);
                oVar3.i0(objM4);
            }
            oVar3.v();
            l0.p.h(str7, (kg.e) objM4, oVar3);
            String str8 = (String) t0VarY15.getValue();
            List list = (List) t0VarY2.getValue();
            oVar3.W(-1224400529);
            boolean zG2 = oVar3.g(t0VarY15) | oVar3.g(t0VarY2) | oVar3.i(p3Var2);
            Object objM5 = oVar3.M();
            if (zG2 || objM5 == o0Var4) {
                objM5 = new g0(t0VarY15, t0VarY2, (Object) p3Var2, t0Var20, (ag.c) null, 1);
                t0Var = t0VarY2;
                t0Var2 = t0Var20;
                oVar3.i0(objM5);
            } else {
                t0Var = t0VarY2;
                t0Var2 = t0Var20;
            }
            oVar3.v();
            l0.p.g(str8, list, (kg.e) objM5, oVar3);
            oVar3.W(5004770);
            boolean zI3 = oVar3.i(p3Var2);
            Object objM6 = oVar3.M();
            final int i16 = 1;
            if (zI3 || objM6 == o0Var4) {
                objM6 = new kg.c() { // from class: bf.i2
                    @Override // kg.c
                    public final Object invoke(Object obj) {
                        switch (i16) {
                            case 0:
                                String str9 = ((se.s) obj).f32149a;
                                if (str9 != null) {
                                    p3 p3Var9 = p3Var2;
                                    p3Var9.b(new n3(str9, p3Var9, null));
                                }
                                return vf.r.f34459a;
                            default:
                                l0.d0 DisposableEffect = (l0.d0) obj;
                                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                                return new a3(p3Var2, 0);
                        }
                    }
                };
                oVar3.i0(objM6);
            }
            oVar3.v();
            l0.p.e(rVar, (kg.c) objM6, oVar3);
            Boolean bool = (Boolean) t0Var23.getValue();
            bool.getClass();
            String str9 = g3Var7 != null ? g3Var7.f2455a : null;
            oVar3.W(-1224400529);
            boolean zI4 = oVar3.i(g3Var7) | oVar3.i(lifecycle) | oVar3.i(p3Var2);
            Object objM7 = oVar3.M();
            if (zI4 || objM7 == o0Var4) {
                p3 p3Var9 = p3Var2;
                t0Var3 = t0Var23;
                objM7 = new af.k2(g3Var7, lifecycle, p3Var9, t0Var3, null, 10);
                g3Var = g3Var7;
                p3Var3 = p3Var9;
                oVar3.i0(objM7);
            } else {
                g3Var = g3Var7;
                p3Var3 = p3Var2;
                t0Var3 = t0Var23;
            }
            oVar3.v();
            l0.p.g(bool, str9, (kg.e) objM7, oVar3);
            float f10 = 16;
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.c(), d1.h0.f19312a), f10);
            oVar3.W(-483455358);
            x.b bVar = x.i.f35176c;
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(bVar, eVar, oVar3);
            oVar3.W(-1323940314);
            int iF = l0.p.F(oVar3);
            l0.e1 e1VarA = oVar3.A();
            s1.k.f31854y.getClass();
            s1.i iVarA = s1.j.a();
            t0.a aVarH = q1.v0.h(oVarJ);
            oVar3.Z();
            if (oVar3.D()) {
                oVar3.n(iVarA);
            } else {
                oVar3.l0();
            }
            s1.h hVarN = a4.a.n(oVar3, h0VarA, oVar3, e1VarA);
            if (oVar3.D() || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(iF))) {
                l.c.r(iF, oVar3, iF, hVarN);
            }
            a4.a.v(oVar3, aVarH, oVar3, 0, 2058660585);
            oVar3.W(-1049615439);
            if (g3Var == null || !g3Var.f2459e) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_8f1c0b14ca);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Remote Control";
                    }
                } else {
                    str = "Remote Control";
                }
            } else {
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI7 = context3.getString(R.string.hr_manage_header);
                    } catch (Throwable th3) {
                        objI7 = n5.i(th3);
                    }
                    if (objI7 instanceof vf.h) {
                        objI7 = null;
                    }
                    str = (String) objI7;
                    if (str == null) {
                        str = "Player management";
                    }
                } else {
                    str = "Player management";
                }
            }
            oVar3.W(-1224400529);
            boolean z8 = (i14 & 14) == 4;
            Object objM8 = oVar3.M();
            if (z8 || objM8 == o0Var4) {
                l0.t0 t0Var26 = t0Var2;
                str2 = str;
                j0Var = new af.j0((Object) onBack, t0Var26, t0Var3, t0Var24, 4);
                t0Var4 = t0Var26;
                t0Var5 = t0Var24;
                oVar3.i0(j0Var);
            } else {
                str2 = str;
                j0Var = objM8;
                t0Var5 = t0Var24;
                t0Var4 = t0Var2;
            }
            oVar3.v();
            h(str2, (kg.a) j0Var, oVar3, 0);
            if (j(t0VarY7)) {
                oVar3.W(658874573);
                c10 = 2;
                uVar = null;
                jf.a.b(androidx.compose.foundation.layout.a.l(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, 1), null, oVar3, 6, 2);
            } else {
                c10 = 2;
                uVar = null;
                oVar3.W(-1049674743);
            }
            oVar3.v();
            String str10 = (String) t0VarY6.getValue();
            if (str10 == null) {
                oVar3.W(-1049653850);
                oVar3.v();
                t0Var6 = t0VarY3;
                p3Var4 = p3Var3;
                g3Var2 = g3Var;
                uVar2 = uVar;
            } else {
                oVar3.W(-1049653849);
                p3Var4 = p3Var3;
                t0Var6 = t0VarY3;
                g3Var2 = g3Var;
                uVar2 = uVar;
                of.l.f(str10, af.x2.i(), of.k.f28739q, of.k.f28741s, null, null, oVar, 3456, 48);
                oVar.W(5004770);
                boolean zI5 = oVar.i(p3Var4);
                Object objM9 = oVar.M();
                if (zI5 || objM9 == o0Var4) {
                    objM9 = new k2(p3Var4, 0);
                    oVar.i0(objM9);
                }
                oVar.v();
                of.f0.o((kg.a) objM9, null, false, null, null, null, null, f2321v, oVar, 805306368, 510);
                oVar3 = oVar;
                oVar3.v();
            }
            p3Var4.f2648a.f2367b.getClass();
            if (q0.d() == null) {
                oVar3.W(-1049457836);
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI6 = context4.getString(R.string.si_share_sign_in);
                    } catch (Throwable th4) {
                        objI6 = n5.i(th4);
                    }
                    Object obj = objI6;
                    if (obj instanceof vf.h) {
                        obj = uVar2;
                    }
                    str6 = (String) obj;
                    if (str6 == null) {
                        str6 = "Sign in in Profile to share or control a server.";
                    }
                } else {
                    str6 = "Sign in in Profile to share or control a server.";
                }
                of.l.f(str6, z7.e0.h(), of.k.f28737o, of.k.f28738p, null, null, oVar, 3456, 48);
                oVar3 = oVar;
                oVar3.v();
                oVar3.v();
                g3Var3 = g3Var2;
                t0Var7 = t0Var21;
                t0Var8 = t0Var22;
                t0Var10 = t0VarY7;
                i11 = 0;
            } else {
                oVar3.W(-1049314647);
                oVar3.v();
                if (g3Var2 != null) {
                    oVar3.W(-1049057161);
                    d1.u uVarA = g3Var2.f2460f ? d1.u.a(of.k.f28730g) : uVar2;
                    x.u0 u0Var = new x.u0(f10, f10, f10, f10);
                    i11 = 0;
                    of.l.c(null, uVarA, u0Var, t0.f.b(oVar3, 681023051, new l2(g3Var2, i11)), oVar3, 3456, 1);
                    float f11 = 12;
                    x0.o oVar4 = lVar;
                    we.c.c(oVar3, androidx.compose.foundation.layout.c.g(oVar4, f11));
                    if (g3Var2.f2459e) {
                        oVar3.W(-1048133857);
                        x0.o oVarA = x.t.a(oVar4, 1.0f);
                        x.f fVarG = x.i.g(10);
                        oVar3.W(-1224400529);
                        boolean zI6 = oVar3.i(g3Var2) | oVar3.g(t0VarY4) | oVar3.i(p3Var4) | oVar3.g(t0VarY7) | oVar3.g(t0VarY5) | oVar3.g(t0VarY10) | oVar3.g(t0VarY);
                        Object objM10 = oVar3.M();
                        if (zI6 || objM10 == o0Var4) {
                            g3Var5 = g3Var2;
                            t0Var14 = t0Var21;
                            objM10 = new m2(g3Var5, t0Var14, t0VarY4, p3Var4, t0Var22, t0VarY7, t0VarY5, t0Var5, t0VarY10, t0VarY);
                            t0Var15 = t0Var22;
                            t0Var16 = t0VarY7;
                            oVar3.i0(objM10);
                        } else {
                            t0Var16 = t0VarY7;
                            g3Var5 = g3Var2;
                            t0Var14 = t0Var21;
                            t0Var15 = t0Var22;
                        }
                        oVar3.v();
                        g3Var3 = g3Var5;
                        t0Var7 = t0Var14;
                        t0Var8 = t0Var15;
                        t0VarY7 = t0Var16;
                        n5.a(oVarA, null, null, false, fVarG, null, null, false, (kg.c) objM10, oVar3, 24576, 238);
                        oVar3.v();
                    } else {
                        g3 g3Var8 = g3Var2;
                        t0Var7 = t0Var21;
                        t0Var8 = t0Var22;
                        oVar3.W(-1044318780);
                        x0.o oVarF = androidx.compose.foundation.layout.c.f(oVar4);
                        float f12 = 8;
                        x.f fVarG2 = x.i.g(f12);
                        oVar3.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(fVarG2, eVar, oVar3);
                        oVar3.W(-1323940314);
                        int iF2 = l0.p.F(oVar3);
                        l0.e1 e1VarA2 = oVar3.A();
                        s1.i iVarA2 = s1.j.a();
                        t0.a aVarH2 = q1.v0.h(oVarF);
                        oVar3.Z();
                        if (oVar3.D()) {
                            oVar3.n(iVarA2);
                        } else {
                            oVar3.l0();
                        }
                        s1.h hVarN2 = a4.a.n(oVar3, h0VarA2, oVar3, e1VarA2);
                        if (oVar3.D() || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(iF2))) {
                            l.c.r(iF2, oVar3, iF2, hVarN2);
                        }
                        a4.a.v(oVar3, aVarH2, oVar3, 0, 2058660585);
                        oVar3.W(-857765345);
                        List listF = th.F(g2.f2449a, g2.f2450b, g2.f2451c);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listF) {
                            if (g3Var8.f2463i.contains((g2) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        int size = arrayList.size();
                        int i17 = 0;
                        while (i17 < size) {
                            int i18 = i17 + 1;
                            g2 g2Var = (g2) arrayList.get(i17);
                            int i19 = size;
                            String strO = o(g2Var);
                            oVar3.W(-1746271574);
                            boolean zI7 = oVar3.i(p3Var4) | oVar3.i(g3Var8) | oVar3.e(g2Var.ordinal());
                            Object objM11 = oVar3.M();
                            if (zI7 || objM11 == o0Var4) {
                                objM11 = new af.r0(7, p3Var4, g3Var8, g2Var);
                                oVar3.i0(objM11);
                            }
                            kg.a aVar = (kg.a) objM11;
                            oVar3.v();
                            x0.o oVar5 = oVar4;
                            x0.o oVarF2 = androidx.compose.foundation.layout.c.f(oVar5);
                            int iOrdinal = g2Var.ordinal();
                            of.a aVar2 = iOrdinal != 0 ? iOrdinal != 1 ? of.a.Stone : of.a.Redstone : of.a.Grass;
                            int iOrdinal2 = g2Var.ordinal();
                            of.l.b(strO, aVar, oVarF2, aVar2, iOrdinal2 != 0 ? iOrdinal2 != 1 ? we.c.h() : n5.s() : jg.o(), !j(t0VarY7), 48, false, false, oVar3, 1573248, 384);
                            f12 = f12;
                            oVar4 = oVar5;
                            i17 = i18;
                            g3Var8 = g3Var8;
                            f11 = f11;
                            size = i19;
                            arrayList = arrayList;
                        }
                        float f13 = f11;
                        x0.o oVar6 = oVar4;
                        g3 g3Var9 = g3Var8;
                        float f14 = f12;
                        oVar3.v();
                        oVar3.v();
                        oVar3.u();
                        oVar3.v();
                        oVar3.v();
                        if (sg.k.s0((String) t0VarY11.getValue())) {
                            o0Var = o0Var4;
                            p3Var5 = p3Var4;
                            oVar2 = oVar6;
                            g3Var4 = g3Var9;
                            oVar3.W(-1043563031);
                        } else {
                            oVar3.W(-1043668741);
                            p3Var5 = p3Var4;
                            oVar2 = oVar6;
                            o0Var = o0Var4;
                            g3Var4 = g3Var9;
                            a7.b((String) t0VarY11.getValue(), androidx.compose.foundation.layout.a.l(oVar6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, 1), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).a(), oVar, 432, 0, 65528);
                            oVar3 = oVar;
                        }
                        oVar3.v();
                        g3Var3 = g3Var4;
                        if (g3Var3.f2463i.contains(g2.f2452d)) {
                            oVar3.W(659075895);
                            if (((Boolean) t0Var3.getValue()).booleanValue()) {
                                Context context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    try {
                                        objI5 = context5.getString(R.string.t_8517690967);
                                    } catch (Throwable th5) {
                                        objI5 = n5.i(th5);
                                    }
                                    Object obj3 = objI5;
                                    if (obj3 instanceof vf.h) {
                                        obj3 = uVar2;
                                    }
                                    str5 = (String) obj3;
                                    if (str5 == null) {
                                        str5 = "Close console";
                                    }
                                } else {
                                    str5 = "Close console";
                                }
                            } else {
                                Context context6 = qf.c.f30553c;
                                if (context6 != null) {
                                    try {
                                        objI4 = context6.getString(R.string.t_427ccd0a76);
                                    } catch (Throwable th6) {
                                        objI4 = n5.i(th6);
                                    }
                                    Object obj4 = objI4;
                                    if (obj4 instanceof vf.h) {
                                        obj4 = uVar2;
                                    }
                                    str5 = (String) obj4;
                                    if (str5 == null) {
                                        str5 = "Open console";
                                    }
                                } else {
                                    str5 = "Open console";
                                }
                            }
                            String str11 = str5;
                            c11 = 24034;
                            oVar3.W(5004770);
                            Object objM12 = oVar3.M();
                            o0Var2 = o0Var;
                            if (objM12 == o0Var2) {
                                t0Var11 = t0Var3;
                                objM12 = new af.i0(t0Var11, 20);
                                oVar3.i0(objM12);
                            } else {
                                t0Var11 = t0Var3;
                            }
                            oVar3.v();
                            of.l.b(str11, (kg.a) objM12, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(oVar2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.a.Stone, rc.r(), false, 48, false, false, oVar3, 1576368, 416);
                        } else {
                            t0Var11 = t0Var3;
                            o0Var2 = o0Var;
                            c11 = 24034;
                            oVar3.W(-1043239639);
                        }
                        oVar3.v();
                        if (((Boolean) t0Var11.getValue()).booleanValue()) {
                            oVar3.W(-1043166014);
                            float f15 = 6;
                            x0.o oVar7 = oVar2;
                            l0.o0 o0Var5 = o0Var2;
                            a7.b((String) t0VarY13.getValue(), androidx.compose.foundation.layout.a.l(oVar7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f15, 1), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).a(), oVar, 432, 0, 65528);
                            oVar3 = oVar;
                            x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f(x.t.a(oVar7, 1.0f)), of.h0.a(f13)), of.k.E, d1.h0.f19312a), f14);
                            oVar3.W(5004770);
                            boolean zG3 = oVar3.g(t0VarY12);
                            Object objM13 = oVar3.M();
                            if (zG3 || objM13 == o0Var5) {
                                c12 = 4;
                                objM13 = new af.i(t0VarY12, 4);
                                oVar3.i0(objM13);
                            } else {
                                c12 = 4;
                            }
                            oVar3.v();
                            n5.a(oVarJ2, null, null, true, null, null, null, false, (kg.c) objM13, oVar3, 3072, 246);
                            if (g3Var3.f2463i.contains(g2.f2453e)) {
                                oVar3.W(-1042717785);
                                Context context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    try {
                                        objI3 = context7.getString(R.string.t_ca3ed5d42d);
                                    } catch (Throwable th7) {
                                        objI3 = n5.i(th7);
                                    }
                                    if (objI3 instanceof vf.h) {
                                        objI3 = uVar2;
                                    }
                                    str3 = (String) objI3;
                                    if (str3 == null) {
                                        str3 = "Minecraft commands can grant operator access, ban players or stop the server.";
                                    }
                                } else {
                                    str3 = "Minecraft commands can grant operator access, ban players or stop the server.";
                                }
                                a7.b(str3, androidx.compose.foundation.layout.a.l(oVar7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f15, 1), of.k.e(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).b(), oVar, 432, 0, 65528);
                                String str12 = (String) t0Var25.getValue();
                                d1.m0 m0VarA = of.h0.a(f13);
                                c4 c4Var = c4.f23995a;
                                m6 m6VarC = c4.c(0L, 0L, 0L, 0L, 0L, 0L, of.k.a(), of.k.f28727d, 0L, 0L, 0L, oVar, 2147477503);
                                x0.o oVarF3 = androidx.compose.foundation.layout.c.f(oVar7);
                                oVar.W(5004770);
                                Object objM14 = oVar.M();
                                if (objM14 == o0Var5) {
                                    t0Var12 = t0Var25;
                                    objM14 = new af.z(t0Var12, 8);
                                    oVar.i0(objM14);
                                } else {
                                    t0Var12 = t0Var25;
                                }
                                oVar.v();
                                l0.t0 t0Var27 = t0Var12;
                                i4.a(str12, (kg.c) objM14, oVarF3, false, null, A, null, null, null, null, null, false, null, null, null, true, 0, 0, null, m0VarA, m6VarC, oVar, 1573296, 12582912, 1966008);
                                oVar3 = oVar;
                                Context context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    try {
                                        objI2 = context8.getString(R.string.t_9bc2575c39);
                                    } catch (Throwable th8) {
                                        objI2 = n5.i(th8);
                                    }
                                    Object obj5 = objI2;
                                    if (obj5 instanceof vf.h) {
                                        obj5 = uVar2;
                                    }
                                    str4 = (String) obj5;
                                    if (str4 == null) {
                                        str4 = "Send";
                                    }
                                } else {
                                    str4 = "Send";
                                }
                                String str13 = str4;
                                oVar3.W(-1746271574);
                                p3Var4 = p3Var5;
                                g3Var3 = g3Var3;
                                boolean zI8 = oVar3.i(p3Var4) | oVar3.i(g3Var3);
                                Object objM15 = oVar3.M();
                                o0Var4 = o0Var5;
                                if (zI8 || objM15 == o0Var4) {
                                    t0Var13 = t0Var27;
                                    i11 = 0;
                                    objM15 = new n2(p3Var4, g3Var3, t0Var13, i11);
                                    oVar3.i0(objM15);
                                } else {
                                    t0Var13 = t0Var27;
                                    i11 = 0;
                                }
                                kg.a aVar3 = (kg.a) objM15;
                                oVar3.v();
                                x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(oVar7), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                                h1.f fVarF = cf.v.f5045d;
                                if (fVarF == null) {
                                    h1.e eVar2 = new h1.e("Filled.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i20 = h1.i0.f23008a;
                                    d1.o0 o0Var6 = new d1.o0(d1.u.f19344b);
                                    ArrayList arrayList2 = new ArrayList(32);
                                    arrayList2.add(new h1.o(2.01f, 21.0f));
                                    arrayList2.add(new h1.n(23.0f, 12.0f));
                                    arrayList2.add(new h1.n(2.01f, 3.0f));
                                    arrayList2.add(new h1.n(2.0f, 10.0f));
                                    arrayList2.add(new h1.v(15.0f, 2.0f));
                                    arrayList2.add(new h1.v(-15.0f, 2.0f));
                                    fVarF = com.google.android.recaptcha.internal.a.f(arrayList2, h1.k.f23016c, eVar2, arrayList2, o0Var6);
                                    cf.v.f5045d = fVarF;
                                }
                                h1.f fVar = fVarF;
                                if (j(t0VarY7)) {
                                    z2 = i11;
                                    break;
                                }
                                String text = (String) t0Var13.getValue();
                                kotlin.jvm.internal.m.f(text, "text");
                                if (sg.k.s0(text)) {
                                    z2 = i11;
                                    break;
                                }
                                byte[] bytes = text.getBytes(sg.a.f32172a);
                                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                                if (bytes.length > 2048) {
                                    z2 = i11;
                                    break;
                                }
                                int i21 = i11;
                                while (true) {
                                    if (i21 >= text.length()) {
                                        z2 = 1;
                                        break;
                                    }
                                    char cCharAt = text.charAt(i21);
                                    if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == 0) {
                                        z2 = i11;
                                        break;
                                    }
                                    i21++;
                                }
                                of.l.b(str13, aVar3, oVarN, null, fVar, z2, 48, false, false, oVar3, 1573248, 392);
                                oVar3.v();
                            } else {
                                g3Var3 = g3Var3;
                                o0Var4 = o0Var5;
                                p3Var4 = p3Var5;
                                i11 = 0;
                                oVar3.W(-1041916311);
                                oVar3.v();
                            }
                            oVar3.v();
                        } else {
                            o0Var4 = o0Var2;
                            p3Var4 = p3Var5;
                            i11 = 0;
                            oVar3.W(-1041898455);
                            oVar3.v();
                        }
                        oVar3.v();
                    }
                    oVar3.v();
                    t0Var10 = t0VarY7;
                } else {
                    g3Var3 = g3Var2;
                    t0Var7 = t0Var21;
                    t0Var8 = t0Var22;
                    i11 = 0;
                    oVar3.W(659131895);
                    x0.o oVarA2 = x.t.a(lVar, 1.0f);
                    x.f fVarG3 = x.i.g(12);
                    oVar3.W(-1224400529);
                    final l0.t0 t0Var28 = t0Var;
                    final l0.t0 t0Var29 = t0Var6;
                    boolean zI9 = oVar3.i(p3Var4) | oVar3.g(t0VarY7) | oVar3.i(hVarH) | oVar3.g(t0VarY) | oVar3.g(t0Var28) | oVar3.g(t0Var29);
                    Object objM16 = oVar3.M();
                    if (zI9 || objM16 == o0Var4) {
                        final p3 p3Var10 = p3Var4;
                        final l0.t0 t0Var30 = t0Var4;
                        objM16 = new kg.c() { // from class: bf.p2
                            @Override // kg.c
                            public final Object invoke(Object obj6) {
                                y.f LazyColumn = (y.f) obj6;
                                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                l0.t0 t0Var31 = t0Var19;
                                p3 p3Var11 = p3Var10;
                                e.h hVar = hVarH;
                                l0.t0 t0Var32 = t0VarY7;
                                y.f.a(LazyColumn, null, new t0.a(-712917239, new q2(t0Var31, p3Var11, hVar, t0Var32, 0), true), 3);
                                y.f.a(LazyColumn, null, a.C, 3);
                                List list2 = (List) t0VarY.getValue();
                                af.l lVar2 = new af.l(17);
                                int size2 = list2.size();
                                af.x1 x1Var = new af.x1(5, lVar2, list2);
                                af.a2 a2Var = new af.a2(5, list2);
                                l0.t0 t0Var33 = t0Var28;
                                l0.t0 t0Var34 = t0Var30;
                                LazyColumn.b(size2, x1Var, a2Var, new t0.a(-632812321, new c3(list2, t0Var33, p3Var11, t0Var34, t0Var32, 1), true));
                                y.f.a(LazyColumn, null, a.D, 3);
                                l0.t0 t0Var35 = t0Var29;
                                List list3 = (List) t0Var35.getValue();
                                if (list3 != null && list3.isEmpty()) {
                                    y.f.a(LazyColumn, null, a.F, 3);
                                    break;
                                }
                                Iterator it2 = list3.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        y.f.a(LazyColumn, null, a.F, 3);
                                        break;
                                    }
                                } while (((g3) it2.next()).f2459e);
                                List list4 = (List) t0Var35.getValue();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj7 : list4) {
                                    if (!((g3) obj7).f2459e) {
                                        arrayList3.add(obj7);
                                    }
                                }
                                LazyColumn.b(arrayList3.size(), new af.x1(6, new af.l(18), arrayList3), new af.y1(1, arrayList3), new t0.a(-632812321, new f3(arrayList3, p3Var11, t0Var34, 0), true));
                                return vf.r.f34459a;
                            }
                        };
                        t0Var9 = t0VarY7;
                        oVar3.i0(objM16);
                    } else {
                        t0Var9 = t0VarY7;
                    }
                    oVar3.v();
                    t0Var10 = t0Var9;
                    n5.a(oVarA2, null, null, false, fVarG3, null, null, false, (kg.c) objM16, oVar3, 24576, 238);
                    oVar3.v();
                }
                oVar3.v();
            }
            oVar3.v();
            oVar3.u();
            oVar3.v();
            oVar3.v();
            if (((Boolean) t0Var7.getValue()).booleanValue() || ((c1) t0Var8.getValue()) != null) {
                oVar3.W(-1915957028);
                c1 c1Var = (c1) t0Var8.getValue();
                if (c1Var == null || (set = c1Var.f2365c) == null) {
                    set = wf.v.f35062a;
                }
                boolean z10 = ((c1) t0Var8.getValue()) == null ? 1 : i11;
                oVar3.W(-1633490746);
                Object objM17 = oVar3.M();
                if (objM17 == o0Var4) {
                    t0Var17 = t0Var7;
                    t0Var18 = t0Var8;
                    objM17 = new t2(t0Var17, t0Var18, i11);
                    oVar3.i0(objM17);
                } else {
                    t0Var17 = t0Var7;
                    t0Var18 = t0Var8;
                }
                kg.a aVar4 = (kg.a) objM17;
                oVar3.v();
                oVar3.W(-1224400529);
                boolean zI10 = oVar3.i(g3Var3) | oVar3.i(p3Var4);
                Object objM18 = oVar3.M();
                if (zI10 || objM18 == o0Var4) {
                    g3Var6 = g3Var3;
                    objM18 = new af.z0((Object) g3Var6, (Object) p3Var4, (Object) t0Var18, (Object) t0Var17, 2);
                    oVar3.i0(objM18);
                } else {
                    g3Var6 = g3Var3;
                }
                oVar3.v();
                g(set, z10, aVar4, (kg.e) objM18, oVar3, 384);
                oVar3.v();
            } else {
                oVar3.W(735175071);
                oVar3.v();
                g3Var6 = g3Var3;
            }
            d2 d2Var = (d2) t0VarY8.getValue();
            if (d2Var == null) {
                oVar3.W(735230002);
                oVar3.v();
                o0Var3 = o0Var4;
                p3Var6 = p3Var4;
            } else {
                oVar3.W(735230003);
                String str14 = "https://mchostapp.com/remote/" + d2Var.f2398c;
                oVar3.W(5004770);
                boolean zG4 = oVar3.g(str14);
                Object objM19 = oVar3.M();
                if (zG4 || objM19 == o0Var4) {
                    objM19 = new d1.f(cf.e1.s(str14));
                    oVar3.i0(objM19);
                }
                d1.f fVar2 = (d1.f) objM19;
                oVar3.v();
                d1.m0 m0VarA2 = of.h0.a(22.0f);
                long jB = of.k.b();
                oVar3.W(5004770);
                boolean zI11 = oVar3.i(p3Var4);
                Object objM20 = oVar3.M();
                if (zI11 || objM20 == o0Var4) {
                    objM20 = new k2(p3Var4, 4);
                    oVar3.i0(objM20);
                }
                oVar3.v();
                final int i22 = 1;
                o0Var3 = o0Var4;
                p3Var6 = p3Var4;
                j0.w.a((kg.a) objM20, t0.f.b(oVar3, -1214412647, new kg.e() { // from class: bf.j2
                    @Override // kg.e
                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                        switch (i22) {
                            case 0:
                                l0.o oVar8 = (l0.o) obj6;
                                if ((((Integer) obj7).intValue() & 3) == 2 && oVar8.E()) {
                                    oVar8.Q();
                                } else {
                                    oVar8.W(5004770);
                                    p3 p3Var11 = p3Var4;
                                    boolean zI12 = oVar8.i(p3Var11);
                                    Object objM21 = oVar8.M();
                                    if (zI12 || objM21 == l0.k.f26310a) {
                                        objM21 = new k2(p3Var11, 3);
                                        oVar8.i0(objM21);
                                    }
                                    oVar8.s(false);
                                    of.f0.o((kg.a) objM21, null, false, null, null, null, null, a.L, oVar8, 805306368, 510);
                                }
                                break;
                            default:
                                l0.o oVar9 = (l0.o) obj6;
                                if ((((Integer) obj7).intValue() & 3) == 2 && oVar9.E()) {
                                    oVar9.Q();
                                } else {
                                    oVar9.W(5004770);
                                    p3 p3Var12 = p3Var4;
                                    boolean zI13 = oVar9.i(p3Var12);
                                    Object objM22 = oVar9.M();
                                    if (zI13 || objM22 == l0.k.f26310a) {
                                        objM22 = new k2(p3Var12, 2);
                                        oVar9.i0(objM22);
                                    }
                                    oVar9.s(false);
                                    of.f0.o((kg.a) objM22, null, false, null, null, null, null, a.G, oVar9, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), null, null, null, H, t0.f.b(oVar3, 104072478, new af.o0(fVar2, d2Var, context, str14, g3Var6, p3Var4, 2)), m0VarA2, jB, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432816, 0, 15900);
                oVar3 = oVar;
                oVar3.v();
            }
            h2 h2Var = (h2) t0VarY9.getValue();
            if (h2Var == null) {
                oVar3.W(736577045);
                oVar3.v();
                p3Var7 = p3Var6;
            } else {
                oVar3.W(736577046);
                d1.m0 m0VarA3 = of.h0.a(22.0f);
                long jB2 = of.k.b();
                oVar3.W(5004770);
                final p3 p3Var11 = p3Var6;
                boolean zI12 = oVar3.i(p3Var11);
                Object objM21 = oVar3.M();
                int i23 = 5;
                if (zI12 || objM21 == o0Var3) {
                    objM21 = new k2(p3Var11, i23);
                    oVar3.i0(objM21);
                }
                oVar3.v();
                final int i24 = 0;
                p3Var7 = p3Var11;
                j0.w.a((kg.a) objM21, t0.f.b(oVar3, 1681445583, new af.a1(i23, p3Var11, t0Var10)), null, t0.f.b(oVar3, 312984973, new kg.e() { // from class: bf.j2
                    @Override // kg.e
                    public final Object invoke(Object obj6, Object obj7) throws Throwable {
                        switch (i24) {
                            case 0:
                                l0.o oVar8 = (l0.o) obj6;
                                if ((((Integer) obj7).intValue() & 3) == 2 && oVar8.E()) {
                                    oVar8.Q();
                                } else {
                                    oVar8.W(5004770);
                                    p3 p3Var12 = p3Var11;
                                    boolean zI13 = oVar8.i(p3Var12);
                                    Object objM22 = oVar8.M();
                                    if (zI13 || objM22 == l0.k.f26310a) {
                                        objM22 = new k2(p3Var12, 3);
                                        oVar8.i0(objM22);
                                    }
                                    oVar8.s(false);
                                    of.f0.o((kg.a) objM22, null, false, null, null, null, null, a.L, oVar8, 805306368, 510);
                                }
                                break;
                            default:
                                l0.o oVar9 = (l0.o) obj6;
                                if ((((Integer) obj7).intValue() & 3) == 2 && oVar9.E()) {
                                    oVar9.Q();
                                } else {
                                    oVar9.W(5004770);
                                    p3 p3Var13 = p3Var11;
                                    boolean zI14 = oVar9.i(p3Var13);
                                    Object objM23 = oVar9.M();
                                    if (zI14 || objM23 == l0.k.f26310a) {
                                        objM23 = new k2(p3Var13, 2);
                                        oVar9.i0(objM23);
                                    }
                                    oVar9.s(false);
                                    of.f0.o((kg.a) objM23, null, false, null, null, null, null, a.G, oVar9, 805306368, 510);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), null, t0.f.b(oVar3, -1055475637, new k(h2Var, 1)), t0.f.b(oVar3, -1739705942, new k(h2Var, 2)), m0VarA3, jB2, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
                oVar.v();
            }
            p3Var8 = p3Var7;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.d(new af.a1(onBack, i4, 3, p3Var8));
        }
    }

    public static final boolean j(l0.h2 h2Var) {
        return ((Boolean) h2Var.getValue()).booleanValue();
    }

    public static final void k(String str, l0.o oVar, int i4) {
        oVar.X(1082692427);
        int i10 = i4 | (oVar.g(str) ? 4 : 2);
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            a7.b(str, androidx.compose.foundation.layout.a.n(x0.l.f35300a, 4, 10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, 4), of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, (i10 & 14) | 432, 0, 65528);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g0(str, i4, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0217  */
    /* JADX WARN: Code duplicated, block: B:87:0x0236  */
    public static final void l(String name, String subtitle, boolean z2, l0.o oVar, int i4) {
        boolean z8;
        String str;
        Object objI;
        Object objI2;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(subtitle, "subtitle");
        oVar2.X(1931337448);
        int i10 = i4 | (oVar2.g(name) ? 4 : 2) | (oVar2.g(subtitle) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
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
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            of.l.e(kb.a2.f(), z2 ? of.k.f28729f : of.k.f28743u, z2 ? of.k.f28732i : of.k.f28726c, null, 48, oVar2, 24576, 8);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 12));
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
            long j10 = of.k.f28742t;
            l0.i2 i2Var = d7.f24060a;
            a7.b(name, null, j10, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((c7) oVar2.l(i2Var)).f24014h, oVar, (i10 & 14) | 384, 3120, 55290);
            oVar2 = oVar;
            if (sg.k.s0(subtitle)) {
                z8 = false;
                oVar2.W(-1235975468);
            } else {
                oVar2.W(-1236083100);
                a7.b(subtitle, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar, ((i10 >> 3) & 14) | 384, 3120, 55290);
                oVar2 = oVar;
                z8 = false;
            }
            oVar2.s(z8);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 6));
            if (z2) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.hr_shared_on);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str == null) {
                        str = "Shared";
                    }
                } else {
                    str = "Shared";
                }
            } else {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.hr_shared_off);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Not shared";
                    }
                } else {
                    str = "Not shared";
                }
            }
            of.l.k(str, z2 ? of.k.f28745w : of.k.f28747y, z2 ? of.k.f28732i : of.k.f28726c, null, false, oVar2, 0);
            l.c.w(oVar2, z8, true, z8, z8);
            l.c.w(oVar2, z8, true, z8, z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z0(name, subtitle, z2, i4, 0);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String m(String str, String str2) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        switch (str.hashCode()) {
            case -1895367309:
                if (str.equals("QUEUED")) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_e0795d5c6a);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        String str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str3 != null) {
                            return str3;
                        }
                        break;
                    }
                    return "Waiting for the host device";
                }
                break;
            case -1750699932:
                if (str.equals("DELIVERED")) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.t_db7075c387);
                        } catch (Throwable th3) {
                            objI3 = n5.i(th3);
                        }
                        String str4 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str4 != null) {
                            return str4;
                        }
                        break;
                    }
                    return "Delivered · waiting for execution";
                }
                break;
            case -1031784143:
                if (str.equals("CANCELLED")) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI4 = context3.getString(R.string.t_fe169fac73);
                        } catch (Throwable th4) {
                            objI4 = n5.i(th4);
                        }
                        String str5 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str5 != null) {
                            return str5;
                        }
                        break;
                    }
                    return "Request cancelled";
                }
                break;
            case -591252731:
                if (str.equals("EXPIRED")) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI5 = context4.getString(R.string.t_e8a6c6d3b3);
                        } catch (Throwable th5) {
                            objI5 = n5.i(th5);
                        }
                        String str6 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str6 != null) {
                            return str6;
                        }
                        break;
                    }
                    return "Request expired · host unavailable";
                }
                break;
            case -562638271:
                if (str.equals("SUCCEEDED")) {
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI6 = context5.getString(R.string.t_55deb536b8);
                        } catch (Throwable th6) {
                            objI6 = n5.i(th6);
                        }
                        String str7 = (String) (objI6 instanceof vf.h ? null : objI6);
                        if (str7 != null) {
                            return str7;
                        }
                        break;
                    }
                    return "Request completed";
                }
                break;
            case 1695619794:
                if (str.equals("EXECUTING")) {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI7 = context6.getString(R.string.t_e5fc8f1c1e);
                        } catch (Throwable th7) {
                            objI7 = n5.i(th7);
                        }
                        String str8 = (String) (objI7 instanceof vf.h ? null : objI7);
                        if (str8 != null) {
                            return str8;
                        }
                        break;
                    }
                    return "The host is processing your request";
                }
                break;
            case 2066319421:
                if (str.equals("FAILED")) {
                    if (!sg.k.s0(str2)) {
                        return new b1(str2).b();
                    }
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI8 = context7.getString(R.string.t_9fcda32cc0);
                        } catch (Throwable th8) {
                            objI8 = n5.i(th8);
                        }
                        String str9 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str9 != null) {
                            return str9;
                        }
                        break;
                    }
                    return "Request failed";
                }
                break;
        }
        Context context8 = qf.c.f30553c;
        if (context8 != null) {
            try {
                objI = context8.getString(R.string.t_fe70a1d04a);
            } catch (Throwable th9) {
                objI = n5.i(th9);
            }
            String str10 = (String) (objI instanceof vf.h ? null : objI);
            if (str10 != null) {
                return str10;
            }
        }
        return "Request status unavailable";
    }

    public static boolean n(String str, xe.i iVar, boolean z2, String requestedId) {
        kotlin.jvm.internal.m.f(requestedId, "requestedId");
        if (str == null || str.equals(requestedId)) {
            return false;
        }
        return z2 || iVar == xe.i.f35981b;
    }

    public static final String o(g2 g2Var) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        int iOrdinal = g2Var.ordinal();
        if (iOrdinal == 0) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_201c97dfd5);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str = (String) (objI instanceof vf.h ? null : objI);
                if (str != null) {
                    return str;
                }
            }
            return "Start server";
        }
        if (iOrdinal == 1) {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI2 = context2.getString(R.string.t_8f1e7c92cd);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 != null) {
                    return str2;
                }
            }
            return "Stop server";
        }
        if (iOrdinal == 2) {
            Context context3 = qf.c.f30553c;
            if (context3 != null) {
                try {
                    objI3 = context3.getString(R.string.t_8bf26d7cde);
                } catch (Throwable th4) {
                    objI3 = n5.i(th4);
                }
                String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                if (str3 != null) {
                    return str3;
                }
            }
            return "Restart server";
        }
        if (iOrdinal == 3) {
            Context context4 = qf.c.f30553c;
            if (context4 != null) {
                try {
                    objI4 = context4.getString(R.string.t_4256fdb964);
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                if (str4 != null) {
                    return str4;
                }
            }
            return "View console";
        }
        if (iOrdinal != 4) {
            throw new bb.m(false);
        }
        Context context5 = qf.c.f30553c;
        if (context5 != null) {
            try {
                objI5 = context5.getString(R.string.t_458bd873e1);
            } catch (Throwable th6) {
                objI5 = n5.i(th6);
            }
            String str5 = (String) (objI5 instanceof vf.h ? null : objI5);
            if (str5 != null) {
                return str5;
            }
        }
        return "Send console commands";
    }

    public static final String p(String software) {
        String str;
        kotlin.jvm.internal.m.f(software, "software");
        List listG0 = sg.k.G0(sg.k.V0(software).toString(), new char[]{' '}, 2);
        StringBuilder sb2 = new StringBuilder();
        String str2 = (String) listG0.get(0);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb3 = new StringBuilder();
            String strValueOf = String.valueOf(lowerCase.charAt(0));
            kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(locale);
            kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
            sb3.append((Object) upperCase);
            String strSubstring = lowerCase.substring(1);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            sb3.append(strSubstring);
            lowerCase = sb3.toString();
        }
        sb2.append(lowerCase);
        if (listG0.size() > 1) {
            str = " " + ((String) listG0.get(1));
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static boolean q(String str) {
        if (!sg.k.s0(str)) {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            if (bytes.length <= 2048) {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char cCharAt = str.charAt(i4);
                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != 0) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
