package jf;

import cf.l3;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import d1.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kb.a2;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f25048m = h0.d(4281612091L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f25049n = z.p0(new vf.g('G', new u(h0.d(4286366271L))), new vf.g('g', new u(h0.d(4283404071L))), new vf.g('K', new u(h0.d(4279571994L))));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f25050o = z.p0(new vf.g('G', new u(h0.d(4294177260L))), new vf.g('g', new u(h0.d(4291875024L))), new vf.g('K', new u(h0.d(4286611584L))));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final List f25051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ArrayList f25052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f25053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final List f25054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ArrayList f25055t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ArrayList f25056u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final long f25057v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final long f25058w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final long f25059x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final long f25060y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final xf.b f25061z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f25062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f25068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f25069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f25070i;
    public final float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f25071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f25072l;

    /* JADX WARN: Code duplicated, block: B:20:0x0207  */
    /* JADX WARN: Code duplicated, block: B:35:0x0217 A[SYNTHETIC] */
    static {
        int i4;
        u uVar;
        u uVar2;
        List listF = th.F("GGGGGG", "GKGGKG", "GGGGGG", "GGGGGG", "gggggg", "gggggg", "gggggg", "gggggg", "gg..gg", "gg....");
        f25051p = listF;
        f25052q = wf.m.A0(th.F("gg..gg", "....gg"), wf.m.h0(2, listF));
        f25053r = z.p0(new vf.g('O', new u(h0.d(4294089520L))), new vf.g('S', new u(h0.d(4292916362L))), new vf.g('K', new u(h0.d(4279571994L))), new vf.g('R', new u(h0.d(4290787627L))), new vf.g('D', new u(h0.d(4285221419L))));
        List listF2 = th.F(".OOOO.", "OOOOOO", ".SKKS.", ".SSSS.", "RRRRRR", "SRRRRS", ".RRRR.", ".DDDD.", ".D..D.", ".D..D.");
        f25054s = listF2;
        f25055t = wf.m.A0(th.F("D....D", "D....D"), wf.m.h0(2, listF2));
        f25056u = wf.m.A0(wf.m.g0(6, listF2), wf.m.A0(th.F(".SSSSS", "RRRRRS", "SRRRR."), wf.m.I0(listF2, 3)));
        f25057v = h0.d(4289759312L);
        f25058w = h0.d(4285221419L);
        f25059x = h0.d(4287511342L);
        f25060y = h0.d(4288664816L);
        xf.b bVarR = th.r();
        int i10 = 0;
        while (true) {
            if (i10 >= 3) {
                break;
            }
            int i11 = 0;
            while (i11 < 5) {
                if (i11 == 0 || i11 == 4) {
                    uVar = new u(f25058w);
                } else {
                    if (i11 != 2 || i10 >= 2) {
                        uVar = (i11 == 3 && i10 == 1) ? new u(f25060y) : new u(f25057v);
                    } else {
                        uVar2 = null;
                    }
                    if (uVar2 != null) {
                        bVarR.add(new vf.l(Integer.valueOf(i11), Integer.valueOf(i10), uVar2));
                    }
                    i11++;
                }
                uVar2 = uVar;
                if (uVar2 != null) {
                    bVarR.add(new vf.l(Integer.valueOf(i11), Integer.valueOf(i10), uVar2));
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = -1; i12 < 6; i12++) {
            bVarR.add(new vf.l(Integer.valueOf(i12), 3, new u(f25059x)));
        }
        for (int i13 = 0; i13 < 5; i13++) {
            bVarR.add(new vf.l(Integer.valueOf(i13), 4, new u(f25059x)));
        }
        for (i4 = 1; i4 < 4; i4++) {
            bVarR.add(new vf.l(Integer.valueOf(i4), 5, new u(f25059x)));
        }
        f25061z = th.g(bVarR);
    }

    public p(q qVar, float f10, float f11) {
        this.f25062a = qVar;
        this.f25063b = f10;
        this.f25064c = f11;
        this.f25065d = (c.f25016a * f11) / c.f25017b;
        float f12 = qVar.f25074b ? (-14) * f11 : (6 * f11) + f10;
        this.f25066e = f12;
        float f13 = f10 * qVar.f25075c;
        this.f25067f = f13;
        long jAbs = (long) ((Math.abs(f13 - f12) / (20 * f11)) * 1000);
        this.f25068g = jAbs;
        this.f25069h = jAbs + ((long) 2600);
        this.f25070i = 1400L;
        this.j = 34 * f11;
        this.f25071k = th.F(new vf.g(-2, 0), new vf.g(-1, 0), new vf.g(0, 0), new vf.g(1, 0), new vf.g(-1, 1), new vf.g(0, 1));
        this.f25072l = 4 * f11;
    }

    public static /* synthetic */ void c(p pVar, f1.d dVar, List list, float f10, float f11, Map map, boolean z2, int i4) {
        if ((i4 & 32) != 0) {
            z2 = false;
        }
        pVar.b(dVar, list, f10, f11, map, z2, 1.0f);
    }

    public final float a(long j) {
        float f10 = this.f25067f;
        float f11 = this.f25066e;
        return (l3.m(j / this.f25068g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * (f10 - f11)) + f11;
    }

    public final void b(f1.d dVar, List list, float f10, float f11, Map map, boolean z2, float f12) {
        int i4 = 0;
        int length = ((String) list.get(0)).length();
        int size = list.size();
        float f13 = this.f25064c * f12 * 1.6f;
        float f14 = f10 - ((length * f13) / 2);
        float f15 = f11 - (size * f13);
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                th.N();
                throw null;
            }
            String str = (String) next;
            int i12 = i4;
            int i13 = i12;
            while (i12 < str.length()) {
                int i14 = i13 + 1;
                u uVar = (u) map.get(Character.valueOf(str.charAt(i12)));
                Iterator it2 = it;
                if (uVar != null) {
                    long j = uVar.f19351a;
                    if (z2) {
                        i13 = (length - 1) - i13;
                    }
                    long jA = d9.a.a((i13 * f13) + f14, (i10 * f13) + f15);
                    float f16 = 0.5f + f13;
                    f1.d.s(dVar, j, jA, a2.a(f16, f16), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                }
                i12++;
                it = it2;
                i13 = i14;
                i4 = 0;
            }
            i10 = i11;
        }
    }
}
