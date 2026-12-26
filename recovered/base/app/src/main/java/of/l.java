package of;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.room.p0;
import cf.nj;
import cf.sj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import ef.d1;
import ef.g1;
import ef.l1;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb.a2;
import l0.e1;
import l0.i1;
import l0.i2;
import l0.o0;
import l0.r1;
import lf.e4;
import lf.k6;
import lf.s3;
import q1.v0;
import t1.n0;
import x.a1;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f28749a = new t0.a(1463680280, new lf.y(9), false);

    public static final void a(final String str, final h1.f fVar, final kg.a onClick, final x0.o oVar, final boolean z2, long j, l0.o oVar2, final int i4) {
        long j10;
        l0.o oVar3 = oVar2;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar3.X(59627963);
        int i10 = i4 | (oVar3.g(str) ? 4 : 2) | (oVar3.g(fVar) ? 32 : 16) | (oVar3.i(onClick) ? 256 : 128) | (oVar3.g(oVar) ? 2048 : 1024) | (oVar3.h(z2) ? 16384 : 8192) | 1769472;
        if ((i10 & 599187) == 599186 && oVar3.E()) {
            oVar3.Q();
            j10 = j;
        } else {
            j10 = k.f28743u;
            oVar3.W(-1738617465);
            oVar3.s(false);
            x0.o blockFace = p0.d(androidx.compose.foundation.layout.c.i(oVar, 64, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
            long j11 = k.f28726c;
            long jD = d1.h0.d(4279901215L);
            kotlin.jvm.internal.m.f(blockFace, "$this$blockFace");
            float f10 = 6;
            x0.o oVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.f(androidx.compose.ui.draw.a.a(blockFace, new d(jD, j11)), z2, null, new y1.g(0), onClick, 2), f10, 8, f10, 12);
            x0.e eVar = x0.b.I;
            x.c cVar = x.i.f35178e;
            oVar3.W(-483455358);
            q1.h0 h0VarA = x.s.a(cVar, eVar, oVar3);
            oVar3.W(-1323940314);
            int i11 = oVar3.P;
            e1 e1VarO = oVar3.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarM);
            oVar3.Z();
            if (oVar3.O) {
                oVar3.n(iVar);
            } else {
                oVar3.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar3);
            l0.p.V(e1VarO, s1.j.f31846e, oVar3);
            s1.h hVar = s1.j.f31848g;
            if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar3, i11, hVar);
            }
            l.c.v(oVar3, aVarH, oVar3, 0, 2058660585);
            long j12 = z2 ? j10 : k.f28744v;
            x0.l lVar = x0.l.f35300a;
            f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 22), j12, oVar3, ((i10 >> 3) & 14) | 432, 0);
            we.c.c(oVar3, androidx.compose.foundation.layout.c.g(lVar, 4));
            a7.b(str, null, z2 ? k.f28742t : k.f28744v, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 1, 0, ((c7) oVar3.l(d7.f24060a)).f24019n, oVar2, i10 & 14, 3120, 54778);
            oVar3 = oVar2;
            l.c.w(oVar3, false, true, false, false);
        }
        i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            final long j13 = j10;
            i1VarW.f26296d = new kg.e(str, fVar, onClick, oVar, z2, j13, i4) { // from class: of.j

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28713a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h1.f f28714b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ kg.a f28715c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ x0.o f28716d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f28717e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f28718f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    l.a(this.f28713a, this.f28714b, this.f28715c, this.f28716d, this.f28717e, this.f28718f, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0131  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x0148  */
    /* JADX WARN: Code duplicated, block: B:116:0x014f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:119:0x0155  */
    /* JADX WARN: Code duplicated, block: B:122:0x0165  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x01af  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x0219  */
    /* JADX WARN: Code duplicated, block: B:151:0x021b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0233  */
    /* JADX WARN: Code duplicated, block: B:155:0x0235  */
    /* JADX WARN: Code duplicated, block: B:158:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0243  */
    /* JADX WARN: Code duplicated, block: B:164:0x027b  */
    /* JADX WARN: Code duplicated, block: B:165:0x027d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0285 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0287  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:178:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:181:0x0309  */
    /* JADX WARN: Code duplicated, block: B:182:0x033e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0342  */
    /* JADX WARN: Code duplicated, block: B:185:0x036f  */
    /* JADX WARN: Code duplicated, block: B:189:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    public static final void b(final String text, final kg.a onClick, x0.o oVar, a aVar, h1.f fVar, boolean z2, float f10, boolean z8, boolean z10, l0.o oVar2, final int i4, final int i10) {
        int i11;
        x0.o oVar3;
        int i12;
        int iOrdinal;
        int i13;
        int i14;
        h1.f fVar2;
        int i15;
        int i16;
        boolean z11;
        int i17;
        int i18;
        float f11;
        int i19;
        int i20;
        boolean z12;
        int i21;
        int i22;
        int i23;
        x0.l lVar;
        x0.o oVar4;
        a aVar2;
        h1.f fVar3;
        boolean z13;
        boolean z14;
        Object objM;
        Object obj;
        t.b bVar;
        Object objM2;
        zg.d dVar;
        jf.i iVar;
        long j;
        long j10;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objM3;
        boolean z19;
        boolean z20;
        Object objM4;
        float f12;
        int i24;
        kg.a aVar3;
        s1.h hVar;
        long j11;
        h1.f fVar4;
        boolean z21;
        final boolean z22;
        final boolean z23;
        final a aVar4;
        final x0.o oVar5;
        final h1.f fVar5;
        final float f13;
        final boolean z24;
        i1 i1VarW;
        kotlin.jvm.internal.m.f(text, "text");
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar2.X(-818778041);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(text) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.i(onClick) ? 32 : 16;
        }
        int i25 = i10 & 4;
        if (i25 == 0) {
            if ((i4 & 384) == 0) {
                oVar3 = oVar;
                i11 |= oVar2.g(oVar3) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                i11 |= 3072;
            } else if ((i4 & 3072) == 0) {
                if (aVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = aVar.ordinal();
                }
                if (oVar2.e(iOrdinal)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i4 & 24576) == 0) {
                    fVar2 = fVar;
                    if (oVar2.g(fVar2)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    z11 = z2;
                } else {
                    z11 = z2;
                    if ((i4 & 196608) == 0) {
                        if (oVar2.h(z11)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    f11 = f10;
                } else {
                    f11 = f10;
                    if ((i4 & 1572864) == 0) {
                        if (oVar2.d(f11)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    z12 = z8;
                } else {
                    z12 = z8;
                    if ((i4 & 12582912) == 0) {
                        if (oVar2.h(z12)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (oVar2.h(z10)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i11 |= i23;
                    }
                    if ((i11 & 38347923) == 38347922 || !oVar2.E()) {
                        lVar = x0.l.f35300a;
                        if (i25 != 0) {
                            oVar4 = lVar;
                        } else {
                            oVar4 = oVar3;
                        }
                        if (i12 != 0) {
                            aVar2 = a.Grass;
                        } else {
                            aVar2 = aVar;
                        }
                        if (i14 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar2;
                        }
                        if (i16 != 0) {
                            z13 = true;
                        } else {
                            z13 = z11;
                        }
                        if (i18 != 0) {
                            f11 = 56;
                        }
                        if (i20 != 0) {
                            z12 = false;
                        }
                        if (i22 != 0) {
                            z14 = false;
                        } else {
                            z14 = z10;
                        }
                        oVar2.W(1849434622);
                        objM = oVar2.M();
                        obj = l0.k.f26310a;
                        if (objM == obj) {
                            objM = t.c.a(1.0f);
                            oVar2.i0(objM);
                        }
                        bVar = (t.b) objM;
                        oVar2.s(false);
                        oVar2.W(773894976);
                        oVar2.W(-492369756);
                        objM2 = oVar2.M();
                        if (objM2 == obj) {
                            objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                        }
                        oVar2.s(false);
                        dVar = ((l0.w) objM2).f26446a;
                        oVar2.s(false);
                        iVar = (jf.i) oVar2.l(jf.o.f25047a);
                        if (!z13 || z14) {
                            j = aVar2.f28641a;
                        } else {
                            j = k.f28726c;
                        }
                        j10 = (!z13 || z14) ? aVar2.f28643c : k.f28744v;
                        x0.o oVar6 = oVar4;
                        x0.o blockFace = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                        long jD = (!z13 || z14) ? aVar2.f28642b : d1.h0.d(4279901215L);
                        kotlin.jvm.internal.m.f(blockFace, "$this$blockFace");
                        x0.o oVarA = androidx.compose.ui.draw.a.a(blockFace, new d(jD, j));
                        if (z13 || z14) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        y1.g gVar = new y1.g(0);
                        oVar2.W(-1224400529);
                        if ((29360128 & i11) == 8388608) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zG = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                        if ((i11 & 112) == 32) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        z18 = zG | z17;
                        objM3 = oVar2.M();
                        if (z18 || objM3 == obj) {
                            objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        x0.o oVarF = androidx.compose.foundation.a.f(oVarA, z15, null, gVar, (kg.a) objM3, 2);
                        oVar2.W(-1633490746);
                        boolean zI = oVar2.i(bVar);
                        if ((i11 & 7168) == 2048) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        z20 = zI | z19;
                        objM4 = oVar2.M();
                        if (z20 || objM4 == obj) {
                            objM4 = new k6(3, bVar, aVar2);
                            oVar2.i0(objM4);
                        }
                        oVar2.s(false);
                        float f14 = 16;
                        f12 = 8;
                        x0.o oVarM = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF, (kg.c) objM4), f14, f12, f14, 12);
                        x.c cVar = x.i.f35178e;
                        x0.f fVar6 = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA = a1.a(cVar, fVar6, oVar2);
                        oVar2.W(-1323940314);
                        i24 = oVar2.P;
                        e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        aVar3 = s1.j.f31843b;
                        t0.a aVarH = v0.h(oVarM);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(aVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                        hVar = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i24))) {
                            l.c.r(i24, oVar2, i24, hVar);
                        }
                        l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                        if (z14) {
                            oVar2.W(-1363683152);
                            float f15 = 10;
                            long j12 = j10;
                            h(j12, androidx.compose.foundation.layout.c.m(lVar, 28, f15), oVar2, 48, 0);
                            j11 = j12;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f15));
                            z21 = false;
                            oVar2.s(false);
                            fVar4 = fVar3;
                        } else {
                            j11 = j10;
                            if (fVar3 != 0) {
                                oVar2.W(-1363548116);
                                int i26 = ((i11 >> 12) & 14) | 432;
                                h1.f fVar7 = fVar3;
                                f0.g(fVar7, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i26, 0);
                                fVar4 = fVar7;
                                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                                z21 = false;
                                oVar2.s(false);
                            } else {
                                fVar4 = fVar3;
                                z21 = false;
                                oVar2.W(-1363406849);
                                oVar2.s(false);
                            }
                        }
                        a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                        l.c.w(oVar2, false, true, false, false);
                        z22 = z14;
                        z23 = z13;
                        aVar4 = aVar2;
                        oVar5 = oVar6;
                        fVar5 = fVar4;
                        f13 = f11;
                        z24 = z12;
                    } else {
                        oVar2.Q();
                        x0.o oVar7 = oVar3;
                        z24 = z12;
                        oVar5 = oVar7;
                        aVar4 = aVar;
                        z22 = z10;
                        z23 = z11;
                        f13 = f11;
                        fVar5 = fVar2;
                    }
                    i1VarW = oVar2.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new kg.e() { // from class: of.c
                            @Override // kg.e
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                                return vf.r.f34459a;
                            }
                        };
                    }
                }
                i11 |= 100663296;
                if ((i11 & 38347923) == 38347922) {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar8 = oVar4;
                    x0.o blockFace2 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace2, "$this$blockFace");
                    x0.o oVarA2 = androidx.compose.ui.draw.a.a(blockFace2, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar2 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG2 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG2 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF2 = androidx.compose.foundation.a.f(oVarA2, z15, null, gVar2, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI2 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI2 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f16 = 16;
                    f12 = 8;
                    x0.o oVarM2 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF2, (kg.c) objM4), f16, f12, f16, 12);
                    x.c cVar2 = x.i.f35178e;
                    x0.f fVar8 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA2 = a1.a(cVar2, fVar8, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH2 = v0.h(oVarM2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH2, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f17 = 10;
                        long j13 = j10;
                        h(j13, androidx.compose.foundation.layout.c.m(lVar, 28, f17), oVar2, 48, 0);
                        j11 = j13;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f17));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i27 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar9 = fVar3;
                            f0.g(fVar9, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i27, 0);
                            fVar4 = fVar9;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar8;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                } else {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar9 = oVar4;
                    x0.o blockFace3 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace3, "$this$blockFace");
                    x0.o oVarA3 = androidx.compose.ui.draw.a.a(blockFace3, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar3 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG3 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG3 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF3 = androidx.compose.foundation.a.f(oVarA3, z15, null, gVar3, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI3 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI3 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f18 = 16;
                    f12 = 8;
                    x0.o oVarM3 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF3, (kg.c) objM4), f18, f12, f18, 12);
                    x.c cVar3 = x.i.f35178e;
                    x0.f fVar10 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA3 = a1.a(cVar3, fVar10, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO3 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH3 = v0.h(oVarM3);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA3, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH3, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f19 = 10;
                        long j14 = j10;
                        h(j14, androidx.compose.foundation.layout.c.m(lVar, 28, f19), oVar2, 48, 0);
                        j11 = j14;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f19));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i28 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar11 = fVar3;
                            f0.g(fVar11, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i28, 0);
                            fVar4 = fVar11;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar9;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c
                        @Override // kg.e
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 24576;
            fVar2 = fVar;
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                z11 = z2;
            } else {
                z11 = z2;
                if ((i4 & 196608) == 0) {
                    if (oVar2.h(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                f11 = f10;
            } else {
                f11 = f10;
                if ((i4 & 1572864) == 0) {
                    if (oVar2.d(f11)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                z12 = z8;
            } else {
                z12 = z8;
                if ((i4 & 12582912) == 0) {
                    if (oVar2.h(z12)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (oVar2.h(z10)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i11 & 38347923) == 38347922) {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar10 = oVar4;
                    x0.o blockFace4 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace4, "$this$blockFace");
                    x0.o oVarA4 = androidx.compose.ui.draw.a.a(blockFace4, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar4 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG4 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG4 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF4 = androidx.compose.foundation.a.f(oVarA4, z15, null, gVar4, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI4 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI4 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f110 = 16;
                    f12 = 8;
                    x0.o oVarM4 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF4, (kg.c) objM4), f110, f12, f110, 12);
                    x.c cVar4 = x.i.f35178e;
                    x0.f fVar12 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA4 = a1.a(cVar4, fVar12, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO4 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH4 = v0.h(oVarM4);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA4, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH4, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f111 = 10;
                        long j15 = j10;
                        h(j15, androidx.compose.foundation.layout.c.m(lVar, 28, f111), oVar2, 48, 0);
                        j11 = j15;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f111));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i29 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar13 = fVar3;
                            f0.g(fVar13, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i29, 0);
                            fVar4 = fVar13;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar10;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                } else {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar11 = oVar4;
                    x0.o blockFace5 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace5, "$this$blockFace");
                    x0.o oVarA5 = androidx.compose.ui.draw.a.a(blockFace5, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar5 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG5 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG5 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF5 = androidx.compose.foundation.a.f(oVarA5, z15, null, gVar5, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI5 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI5 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f112 = 16;
                    f12 = 8;
                    x0.o oVarM5 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF5, (kg.c) objM4), f112, f12, f112, 12);
                    x.c cVar5 = x.i.f35178e;
                    x0.f fVar14 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA5 = a1.a(cVar5, fVar14, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO5 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH5 = v0.h(oVarM5);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA5, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO5, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH5, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f113 = 10;
                        long j16 = j10;
                        h(j16, androidx.compose.foundation.layout.c.m(lVar, 28, f113), oVar2, 48, 0);
                        j11 = j16;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f113));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i210 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar15 = fVar3;
                            f0.g(fVar15, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i210, 0);
                            fVar4 = fVar15;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar11;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c
                        @Override // kg.e
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 100663296;
            if ((i11 & 38347923) == 38347922) {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar12 = oVar4;
                x0.o blockFace6 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace6, "$this$blockFace");
                x0.o oVarA6 = androidx.compose.ui.draw.a.a(blockFace6, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar6 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG6 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG6 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF6 = androidx.compose.foundation.a.f(oVarA6, z15, null, gVar6, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI6 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI6 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f114 = 16;
                f12 = 8;
                x0.o oVarM6 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF6, (kg.c) objM4), f114, f12, f114, 12);
                x.c cVar6 = x.i.f35178e;
                x0.f fVar16 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA6 = a1.a(cVar6, fVar16, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO6 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH6 = v0.h(oVarM6);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA6, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO6, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH6, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f115 = 10;
                    long j17 = j10;
                    h(j17, androidx.compose.foundation.layout.c.m(lVar, 28, f115), oVar2, 48, 0);
                    j11 = j17;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f115));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i211 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar17 = fVar3;
                        f0.g(fVar17, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i211, 0);
                        fVar4 = fVar17;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar12;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            } else {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar13 = oVar4;
                x0.o blockFace7 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace7, "$this$blockFace");
                x0.o oVarA7 = androidx.compose.ui.draw.a.a(blockFace7, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar7 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG7 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG7 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF7 = androidx.compose.foundation.a.f(oVarA7, z15, null, gVar7, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI7 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI7 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f116 = 16;
                f12 = 8;
                x0.o oVarM7 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF7, (kg.c) objM4), f116, f12, f116, 12);
                x.c cVar7 = x.i.f35178e;
                x0.f fVar18 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA7 = a1.a(cVar7, fVar18, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO7 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH7 = v0.h(oVarM7);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA7, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO7, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH7, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f117 = 10;
                    long j18 = j10;
                    h(j18, androidx.compose.foundation.layout.c.m(lVar, 28, f117), oVar2, 48, 0);
                    j11 = j18;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f117));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i212 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar19 = fVar3;
                        f0.g(fVar19, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i212, 0);
                        fVar4 = fVar19;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar13;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        oVar3 = oVar;
        i12 = i10 & 8;
        if (i12 != 0) {
            i11 |= 3072;
        } else if ((i4 & 3072) == 0) {
            if (aVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = aVar.ordinal();
            }
            if (oVar2.e(iOrdinal)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i11 |= i13;
        }
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i4 & 24576) == 0) {
                fVar2 = fVar;
                if (oVar2.g(fVar2)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                z11 = z2;
            } else {
                z11 = z2;
                if ((i4 & 196608) == 0) {
                    if (oVar2.h(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                f11 = f10;
            } else {
                f11 = f10;
                if ((i4 & 1572864) == 0) {
                    if (oVar2.d(f11)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                z12 = z8;
            } else {
                z12 = z8;
                if ((i4 & 12582912) == 0) {
                    if (oVar2.h(z12)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (oVar2.h(z10)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i11 & 38347923) == 38347922) {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar14 = oVar4;
                    x0.o blockFace8 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace8, "$this$blockFace");
                    x0.o oVarA8 = androidx.compose.ui.draw.a.a(blockFace8, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar8 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG8 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG8 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF8 = androidx.compose.foundation.a.f(oVarA8, z15, null, gVar8, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI8 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI8 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f118 = 16;
                    f12 = 8;
                    x0.o oVarM8 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF8, (kg.c) objM4), f118, f12, f118, 12);
                    x.c cVar8 = x.i.f35178e;
                    x0.f fVar110 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA8 = a1.a(cVar8, fVar110, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO8 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH8 = v0.h(oVarM8);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA8, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO8, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH8, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f119 = 10;
                        long j19 = j10;
                        h(j19, androidx.compose.foundation.layout.c.m(lVar, 28, f119), oVar2, 48, 0);
                        j11 = j19;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f119));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i213 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar111 = fVar3;
                            f0.g(fVar111, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i213, 0);
                            fVar4 = fVar111;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar14;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                } else {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar4 = lVar;
                    } else {
                        oVar4 = oVar3;
                    }
                    if (i12 != 0) {
                        aVar2 = a.Grass;
                    } else {
                        aVar2 = aVar;
                    }
                    if (i14 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar2;
                    }
                    if (i16 != 0) {
                        z13 = true;
                    } else {
                        z13 = z11;
                    }
                    if (i18 != 0) {
                        f11 = 56;
                    }
                    if (i20 != 0) {
                        z12 = false;
                    }
                    if (i22 != 0) {
                        z14 = false;
                    } else {
                        z14 = z10;
                    }
                    oVar2.W(1849434622);
                    objM = oVar2.M();
                    obj = l0.k.f26310a;
                    if (objM == obj) {
                        objM = t.c.a(1.0f);
                        oVar2.i0(objM);
                    }
                    bVar = (t.b) objM;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM2 = oVar2.M();
                    if (objM2 == obj) {
                        objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar = ((l0.w) objM2).f26446a;
                    oVar2.s(false);
                    iVar = (jf.i) oVar2.l(jf.o.f25047a);
                    if (z13) {
                        j = aVar2.f28641a;
                    } else {
                        j = aVar2.f28641a;
                    }
                    if (z13) {
                    }
                    x0.o oVar15 = oVar4;
                    x0.o blockFace9 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                    if (z13) {
                    }
                    kotlin.jvm.internal.m.f(blockFace9, "$this$blockFace");
                    x0.o oVarA9 = androidx.compose.ui.draw.a.a(blockFace9, new d(jD, j));
                    if (z13) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    y1.g gVar9 = new y1.g(0);
                    oVar2.W(-1224400529);
                    if ((29360128 & i11) == 8388608) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zG9 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                    if ((i11 & 112) == 32) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = zG9 | z17;
                    objM3 = oVar2.M();
                    if (z18) {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    x0.o oVarF9 = androidx.compose.foundation.a.f(oVarA9, z15, null, gVar9, (kg.a) objM3, 2);
                    oVar2.W(-1633490746);
                    boolean zI9 = oVar2.i(bVar);
                    if ((i11 & 7168) == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zI9 | z19;
                    objM4 = oVar2.M();
                    if (z20) {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    } else {
                        objM4 = new k6(3, bVar, aVar2);
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    float f1110 = 16;
                    f12 = 8;
                    x0.o oVarM9 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF9, (kg.c) objM4), f1110, f12, f1110, 12);
                    x.c cVar9 = x.i.f35178e;
                    x0.f fVar112 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA9 = a1.a(cVar9, fVar112, oVar2);
                    oVar2.W(-1323940314);
                    i24 = oVar2.P;
                    e1 e1VarO9 = oVar2.o();
                    s1.k.f31854y.getClass();
                    aVar3 = s1.j.f31843b;
                    t0.a aVarH9 = v0.h(oVarM9);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(aVar3);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA9, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO9, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i24, oVar2, i24, hVar);
                    } else {
                        l.c.r(i24, oVar2, i24, hVar);
                    }
                    l.c.s(0, aVarH9, new r1(oVar2), oVar2, 2058660585);
                    if (z14) {
                        oVar2.W(-1363683152);
                        float f1111 = 10;
                        long j110 = j10;
                        h(j110, androidx.compose.foundation.layout.c.m(lVar, 28, f1111), oVar2, 48, 0);
                        j11 = j110;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1111));
                        z21 = false;
                        oVar2.s(false);
                        fVar4 = fVar3;
                    } else {
                        j11 = j10;
                        if (fVar3 != 0) {
                            oVar2.W(-1363548116);
                            int i214 = ((i11 >> 12) & 14) | 432;
                            h1.f fVar113 = fVar3;
                            f0.g(fVar113, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i214, 0);
                            fVar4 = fVar113;
                            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                            z21 = false;
                            oVar2.s(false);
                        } else {
                            fVar4 = fVar3;
                            z21 = false;
                            oVar2.W(-1363406849);
                            oVar2.s(false);
                        }
                    }
                    a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                    l.c.w(oVar2, false, true, false, false);
                    z22 = z14;
                    z23 = z13;
                    aVar4 = aVar2;
                    oVar5 = oVar15;
                    fVar5 = fVar4;
                    f13 = f11;
                    z24 = z12;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.c
                        @Override // kg.e
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 100663296;
            if ((i11 & 38347923) == 38347922) {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar16 = oVar4;
                x0.o blockFace10 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace10, "$this$blockFace");
                x0.o oVarA10 = androidx.compose.ui.draw.a.a(blockFace10, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar10 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG10 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG10 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF10 = androidx.compose.foundation.a.f(oVarA10, z15, null, gVar10, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI10 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI10 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f1112 = 16;
                f12 = 8;
                x0.o oVarM10 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF10, (kg.c) objM4), f1112, f12, f1112, 12);
                x.c cVar10 = x.i.f35178e;
                x0.f fVar114 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA10 = a1.a(cVar10, fVar114, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO10 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH10 = v0.h(oVarM10);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA10, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO10, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH10, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f1113 = 10;
                    long j111 = j10;
                    h(j111, androidx.compose.foundation.layout.c.m(lVar, 28, f1113), oVar2, 48, 0);
                    j11 = j111;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1113));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i215 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar115 = fVar3;
                        f0.g(fVar115, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i215, 0);
                        fVar4 = fVar115;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar16;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            } else {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar17 = oVar4;
                x0.o blockFace11 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace11, "$this$blockFace");
                x0.o oVarA11 = androidx.compose.ui.draw.a.a(blockFace11, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar11 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG11 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG11 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF11 = androidx.compose.foundation.a.f(oVarA11, z15, null, gVar11, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI11 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI11 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f1114 = 16;
                f12 = 8;
                x0.o oVarM11 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF11, (kg.c) objM4), f1114, f12, f1114, 12);
                x.c cVar11 = x.i.f35178e;
                x0.f fVar116 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA11 = a1.a(cVar11, fVar116, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO11 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH11 = v0.h(oVarM11);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA11, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO11, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH11, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f1115 = 10;
                    long j112 = j10;
                    h(j112, androidx.compose.foundation.layout.c.m(lVar, 28, f1115), oVar2, 48, 0);
                    j11 = j112;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1115));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i216 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar117 = fVar3;
                        f0.g(fVar117, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i216, 0);
                        fVar4 = fVar117;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar17;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 24576;
        fVar2 = fVar;
        i16 = i10 & 32;
        if (i16 != 0) {
            i11 |= 196608;
            z11 = z2;
        } else {
            z11 = z2;
            if ((i4 & 196608) == 0) {
                if (oVar2.h(z11)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i11 |= i17;
            }
        }
        i18 = i10 & 64;
        if (i18 != 0) {
            i11 |= 1572864;
            f11 = f10;
        } else {
            f11 = f10;
            if ((i4 & 1572864) == 0) {
                if (oVar2.d(f11)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i11 |= i19;
            }
        }
        i20 = i10 & 128;
        if (i20 != 0) {
            i11 |= 12582912;
            z12 = z8;
        } else {
            z12 = z8;
            if ((i4 & 12582912) == 0) {
                if (oVar2.h(z12)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i11 |= i21;
            }
        }
        i22 = i10 & 256;
        if (i22 != 0) {
            if ((i4 & 100663296) == 0) {
                if (oVar2.h(z10)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i11 & 38347923) == 38347922) {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar18 = oVar4;
                x0.o blockFace12 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace12, "$this$blockFace");
                x0.o oVarA12 = androidx.compose.ui.draw.a.a(blockFace12, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar12 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG12 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG12 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF12 = androidx.compose.foundation.a.f(oVarA12, z15, null, gVar12, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI12 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI12 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f1116 = 16;
                f12 = 8;
                x0.o oVarM12 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF12, (kg.c) objM4), f1116, f12, f1116, 12);
                x.c cVar12 = x.i.f35178e;
                x0.f fVar118 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA12 = a1.a(cVar12, fVar118, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO12 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH12 = v0.h(oVarM12);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA12, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO12, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH12, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f1117 = 10;
                    long j113 = j10;
                    h(j113, androidx.compose.foundation.layout.c.m(lVar, 28, f1117), oVar2, 48, 0);
                    j11 = j113;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1117));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i217 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar119 = fVar3;
                        f0.g(fVar119, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i217, 0);
                        fVar4 = fVar119;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar18;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            } else {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar4 = lVar;
                } else {
                    oVar4 = oVar3;
                }
                if (i12 != 0) {
                    aVar2 = a.Grass;
                } else {
                    aVar2 = aVar;
                }
                if (i14 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar2;
                }
                if (i16 != 0) {
                    z13 = true;
                } else {
                    z13 = z11;
                }
                if (i18 != 0) {
                    f11 = 56;
                }
                if (i20 != 0) {
                    z12 = false;
                }
                if (i22 != 0) {
                    z14 = false;
                } else {
                    z14 = z10;
                }
                oVar2.W(1849434622);
                objM = oVar2.M();
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = t.c.a(1.0f);
                    oVar2.i0(objM);
                }
                bVar = (t.b) objM;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM2 = oVar2.M();
                if (objM2 == obj) {
                    objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar = ((l0.w) objM2).f26446a;
                oVar2.s(false);
                iVar = (jf.i) oVar2.l(jf.o.f25047a);
                if (z13) {
                    j = aVar2.f28641a;
                } else {
                    j = aVar2.f28641a;
                }
                if (z13) {
                }
                x0.o oVar19 = oVar4;
                x0.o blockFace13 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
                if (z13) {
                }
                kotlin.jvm.internal.m.f(blockFace13, "$this$blockFace");
                x0.o oVarA13 = androidx.compose.ui.draw.a.a(blockFace13, new d(jD, j));
                if (z13) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                y1.g gVar13 = new y1.g(0);
                oVar2.W(-1224400529);
                if ((29360128 & i11) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zG13 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
                if ((i11 & 112) == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zG13 | z17;
                objM3 = oVar2.M();
                if (z18) {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                x0.o oVarF13 = androidx.compose.foundation.a.f(oVarA13, z15, null, gVar13, (kg.a) objM3, 2);
                oVar2.W(-1633490746);
                boolean zI13 = oVar2.i(bVar);
                if ((i11 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zI13 | z19;
                objM4 = oVar2.M();
                if (z20) {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                } else {
                    objM4 = new k6(3, bVar, aVar2);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                float f1118 = 16;
                f12 = 8;
                x0.o oVarM13 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF13, (kg.c) objM4), f1118, f12, f1118, 12);
                x.c cVar13 = x.i.f35178e;
                x0.f fVar1110 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA13 = a1.a(cVar13, fVar1110, oVar2);
                oVar2.W(-1323940314);
                i24 = oVar2.P;
                e1 e1VarO13 = oVar2.o();
                s1.k.f31854y.getClass();
                aVar3 = s1.j.f31843b;
                t0.a aVarH13 = v0.h(oVarM13);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(aVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA13, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO13, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i24, oVar2, i24, hVar);
                } else {
                    l.c.r(i24, oVar2, i24, hVar);
                }
                l.c.s(0, aVarH13, new r1(oVar2), oVar2, 2058660585);
                if (z14) {
                    oVar2.W(-1363683152);
                    float f1119 = 10;
                    long j114 = j10;
                    h(j114, androidx.compose.foundation.layout.c.m(lVar, 28, f1119), oVar2, 48, 0);
                    j11 = j114;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f1119));
                    z21 = false;
                    oVar2.s(false);
                    fVar4 = fVar3;
                } else {
                    j11 = j10;
                    if (fVar3 != 0) {
                        oVar2.W(-1363548116);
                        int i218 = ((i11 >> 12) & 14) | 432;
                        h1.f fVar1111 = fVar3;
                        f0.g(fVar1111, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i218, 0);
                        fVar4 = fVar1111;
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                        z21 = false;
                        oVar2.s(false);
                    } else {
                        fVar4 = fVar3;
                        z21 = false;
                        oVar2.W(-1363406849);
                        oVar2.s(false);
                    }
                }
                a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
                l.c.w(oVar2, false, true, false, false);
                z22 = z14;
                z23 = z13;
                aVar4 = aVar2;
                oVar5 = oVar19;
                fVar5 = fVar4;
                f13 = f11;
                z24 = z12;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.c
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 100663296;
        if ((i11 & 38347923) == 38347922) {
            lVar = x0.l.f35300a;
            if (i25 != 0) {
                oVar4 = lVar;
            } else {
                oVar4 = oVar3;
            }
            if (i12 != 0) {
                aVar2 = a.Grass;
            } else {
                aVar2 = aVar;
            }
            if (i14 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            if (i16 != 0) {
                z13 = true;
            } else {
                z13 = z11;
            }
            if (i18 != 0) {
                f11 = 56;
            }
            if (i20 != 0) {
                z12 = false;
            }
            if (i22 != 0) {
                z14 = false;
            } else {
                z14 = z10;
            }
            oVar2.W(1849434622);
            objM = oVar2.M();
            obj = l0.k.f26310a;
            if (objM == obj) {
                objM = t.c.a(1.0f);
                oVar2.i0(objM);
            }
            bVar = (t.b) objM;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM2 = oVar2.M();
            if (objM2 == obj) {
                objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            dVar = ((l0.w) objM2).f26446a;
            oVar2.s(false);
            iVar = (jf.i) oVar2.l(jf.o.f25047a);
            if (z13) {
                j = aVar2.f28641a;
            } else {
                j = aVar2.f28641a;
            }
            if (z13) {
            }
            x0.o oVar110 = oVar4;
            x0.o blockFace14 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
            if (z13) {
            }
            kotlin.jvm.internal.m.f(blockFace14, "$this$blockFace");
            x0.o oVarA14 = androidx.compose.ui.draw.a.a(blockFace14, new d(jD, j));
            if (z13) {
                z15 = false;
            } else {
                z15 = false;
            }
            y1.g gVar14 = new y1.g(0);
            oVar2.W(-1224400529);
            if ((29360128 & i11) == 8388608) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zG14 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
            if ((i11 & 112) == 32) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zG14 | z17;
            objM3 = oVar2.M();
            if (z18) {
                objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                oVar2.i0(objM3);
            } else {
                objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            x0.o oVarF14 = androidx.compose.foundation.a.f(oVarA14, z15, null, gVar14, (kg.a) objM3, 2);
            oVar2.W(-1633490746);
            boolean zI14 = oVar2.i(bVar);
            if ((i11 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            z20 = zI14 | z19;
            objM4 = oVar2.M();
            if (z20) {
                objM4 = new k6(3, bVar, aVar2);
                oVar2.i0(objM4);
            } else {
                objM4 = new k6(3, bVar, aVar2);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            float f11110 = 16;
            f12 = 8;
            x0.o oVarM14 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF14, (kg.c) objM4), f11110, f12, f11110, 12);
            x.c cVar14 = x.i.f35178e;
            x0.f fVar1112 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA14 = a1.a(cVar14, fVar1112, oVar2);
            oVar2.W(-1323940314);
            i24 = oVar2.P;
            e1 e1VarO14 = oVar2.o();
            s1.k.f31854y.getClass();
            aVar3 = s1.j.f31843b;
            t0.a aVarH14 = v0.h(oVarM14);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(aVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA14, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO14, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i24, oVar2, i24, hVar);
            } else {
                l.c.r(i24, oVar2, i24, hVar);
            }
            l.c.s(0, aVarH14, new r1(oVar2), oVar2, 2058660585);
            if (z14) {
                oVar2.W(-1363683152);
                float f11111 = 10;
                long j115 = j10;
                h(j115, androidx.compose.foundation.layout.c.m(lVar, 28, f11111), oVar2, 48, 0);
                j11 = j115;
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f11111));
                z21 = false;
                oVar2.s(false);
                fVar4 = fVar3;
            } else {
                j11 = j10;
                if (fVar3 != 0) {
                    oVar2.W(-1363548116);
                    int i219 = ((i11 >> 12) & 14) | 432;
                    h1.f fVar1113 = fVar3;
                    f0.g(fVar1113, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i219, 0);
                    fVar4 = fVar1113;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                    z21 = false;
                    oVar2.s(false);
                } else {
                    fVar4 = fVar3;
                    z21 = false;
                    oVar2.W(-1363406849);
                    oVar2.s(false);
                }
            }
            a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
            l.c.w(oVar2, false, true, false, false);
            z22 = z14;
            z23 = z13;
            aVar4 = aVar2;
            oVar5 = oVar110;
            fVar5 = fVar4;
            f13 = f11;
            z24 = z12;
        } else {
            lVar = x0.l.f35300a;
            if (i25 != 0) {
                oVar4 = lVar;
            } else {
                oVar4 = oVar3;
            }
            if (i12 != 0) {
                aVar2 = a.Grass;
            } else {
                aVar2 = aVar;
            }
            if (i14 != 0) {
                fVar3 = null;
            } else {
                fVar3 = fVar2;
            }
            if (i16 != 0) {
                z13 = true;
            } else {
                z13 = z11;
            }
            if (i18 != 0) {
                f11 = 56;
            }
            if (i20 != 0) {
                z12 = false;
            }
            if (i22 != 0) {
                z14 = false;
            } else {
                z14 = z10;
            }
            oVar2.W(1849434622);
            objM = oVar2.M();
            obj = l0.k.f26310a;
            if (objM == obj) {
                objM = t.c.a(1.0f);
                oVar2.i0(objM);
            }
            bVar = (t.b) objM;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM2 = oVar2.M();
            if (objM2 == obj) {
                objM2 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            dVar = ((l0.w) objM2).f26446a;
            oVar2.s(false);
            iVar = (jf.i) oVar2.l(jf.o.f25047a);
            if (z13) {
                j = aVar2.f28641a;
            } else {
                j = aVar2.f28641a;
            }
            if (z13) {
            }
            x0.o oVar111 = oVar4;
            x0.o blockFace15 = p0.d(androidx.compose.foundation.layout.c.i(oVar4, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(14));
            if (z13) {
            }
            kotlin.jvm.internal.m.f(blockFace15, "$this$blockFace");
            x0.o oVarA15 = androidx.compose.ui.draw.a.a(blockFace15, new d(jD, j));
            if (z13) {
                z15 = false;
            } else {
                z15 = false;
            }
            y1.g gVar15 = new y1.g(0);
            oVar2.W(-1224400529);
            if ((29360128 & i11) == 8388608) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zG15 = z16 | oVar2.g(iVar) | oVar2.i(dVar) | oVar2.i(bVar);
            if ((i11 & 112) == 32) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zG15 | z17;
            objM3 = oVar2.M();
            if (z18) {
                objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                oVar2.i0(objM3);
            } else {
                objM3 = new bf.c0(z12, iVar, dVar, onClick, bVar);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            x0.o oVarF15 = androidx.compose.foundation.a.f(oVarA15, z15, null, gVar15, (kg.a) objM3, 2);
            oVar2.W(-1633490746);
            boolean zI15 = oVar2.i(bVar);
            if ((i11 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            z20 = zI15 | z19;
            objM4 = oVar2.M();
            if (z20) {
                objM4 = new k6(3, bVar, aVar2);
                oVar2.i0(objM4);
            } else {
                objM4 = new k6(3, bVar, aVar2);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            float f11112 = 16;
            f12 = 8;
            x0.o oVarM15 = androidx.compose.foundation.layout.a.m(androidx.compose.ui.draw.a.c(oVarF15, (kg.c) objM4), f11112, f12, f11112, 12);
            x.c cVar15 = x.i.f35178e;
            x0.f fVar1114 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA15 = a1.a(cVar15, fVar1114, oVar2);
            oVar2.W(-1323940314);
            i24 = oVar2.P;
            e1 e1VarO15 = oVar2.o();
            s1.k.f31854y.getClass();
            aVar3 = s1.j.f31843b;
            t0.a aVarH15 = v0.h(oVarM15);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(aVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA15, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO15, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i24, oVar2, i24, hVar);
            } else {
                l.c.r(i24, oVar2, i24, hVar);
            }
            l.c.s(0, aVarH15, new r1(oVar2), oVar2, 2058660585);
            if (z14) {
                oVar2.W(-1363683152);
                float f11113 = 10;
                long j116 = j10;
                h(j116, androidx.compose.foundation.layout.c.m(lVar, 28, f11113), oVar2, 48, 0);
                j11 = j116;
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f11113));
                z21 = false;
                oVar2.s(false);
                fVar4 = fVar3;
            } else {
                j11 = j10;
                if (fVar3 != 0) {
                    oVar2.W(-1363548116);
                    int i2110 = ((i11 >> 12) & 14) | 432;
                    h1.f fVar1115 = fVar3;
                    f0.g(fVar1115, null, androidx.compose.foundation.layout.c.l(lVar, 22), j11, oVar2, i2110, 0);
                    fVar4 = fVar1115;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f12));
                    z21 = false;
                    oVar2.s(false);
                } else {
                    fVar4 = fVar3;
                    z21 = false;
                    oVar2.W(-1363406849);
                    oVar2.s(false);
                }
            }
            a7.b(text, null, j11, 0L, null, null, 0L, new l2.i(3), 0L, 2, false, 2, 0, ((c7) oVar2.l(d7.f24060a)).f24018m, oVar2, i11 & 14, 3120, 54778);
            l.c.w(oVar2, false, true, false, false);
            z22 = z14;
            z23 = z13;
            aVar4 = aVar2;
            oVar5 = oVar111;
            fVar5 = fVar4;
            f13 = f11;
            z24 = z12;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.c
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    l.b(text, onClick, oVar5, aVar4, fVar5, z23, f13, z24, z22, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void c(x0.o oVar, d1.u uVar, u0 u0Var, t0.a aVar, l0.o oVar2, int i4, int i10) {
        int i11;
        int i12;
        oVar2.X(348017338);
        int i13 = i10 & 1;
        if (i13 != 0) {
            i11 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i11 = i4 | (oVar2.g(oVar) ? 4 : 2);
        } else {
            i11 = i4;
        }
        int i14 = i10 & 2;
        if (i14 != 0) {
            i12 = i11 | 48;
        } else {
            i12 = i11 | (oVar2.g(uVar) ? 32 : 16);
        }
        if ((i12 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarD = x0.l.f35300a;
            if (i13 != 0) {
                oVar = oVarD;
            }
            if (i14 != 0) {
                uVar = null;
            }
            float f10 = 20;
            x0.o oVarB = androidx.compose.foundation.a.b(p0.d(oVar.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f10)), k.f28725b, d1.h0.f19312a);
            if (uVar != null) {
                oVarD = nj.d(oVarD, 2, uVar.f19351a, h0.a(f10));
            }
            x0.o oVarI = androidx.compose.foundation.layout.a.i(oVarB.j(oVarD), u0Var);
            oVar2.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i15 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarI);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i15))) {
                l.c.r(i15, oVar2, i15, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            aVar.invoke(x.t.f35249a, oVar2, 54);
            oVar2.s(false);
            com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
        }
        x0.o oVar3 = oVar;
        d1.u uVar2 = uVar;
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s3(oVar3, uVar2, u0Var, aVar, i4, i10);
        }
    }

    public static final void d(ArrayList arrayList, int i4, kg.c onSelect, x0.o oVar, boolean z2, l0.o oVar2, int i10) throws Throwable {
        l0.o oVar3;
        ArrayList arrayList2 = arrayList;
        boolean z8 = z2;
        l0.o oVar4 = oVar2;
        Integer num = 0;
        kotlin.jvm.internal.m.f(onSelect, "onSelect");
        oVar4.X(-1066908756);
        int i11 = i10 | (oVar4.i(arrayList2) ? 4 : 2) | (oVar4.e(i4) ? 32 : 16) | (oVar4.i(onSelect) ? 256 : 128) | (oVar4.h(z8) ? 16384 : 8192);
        if ((i11 & 9363) == 9362 && oVar4.E()) {
            oVar4.Q();
            oVar3 = oVar4;
        } else {
            Iterable<List> iterableT0 = arrayList2.size() > 3 ? wf.m.T0(th.A(arrayList2), 2, 2) : th.E(wf.m.N0(th.A(arrayList2)));
            x0.o oVarD = p0.d(oVar.j(androidx.compose.foundation.layout.c.f1153a), h0.a(12));
            int i12 = i11;
            long j = k.f28726c;
            zb.d dVar = d1.h0.f19312a;
            x0.o oVarB = androidx.compose.foundation.a.b(oVarD, j, dVar);
            float f10 = 4;
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(oVarB, f10);
            x.d dVar2 = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar4, -483455358), x0.b.H, oVar4);
            oVar4.W(-1323940314);
            int i13 = oVar4.P;
            e1 e1VarO = oVar4.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarJ);
            oVar4.Z();
            if (oVar4.O) {
                oVar4.n(iVar);
            } else {
                oVar4.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar4);
            l0.p.V(e1VarO, s1.j.f31846e, oVar4);
            s1.h hVar = s1.j.f31848g;
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar4, i13, hVar);
            }
            l.c.v(oVar4, aVarH, oVar4, num, 2058660585);
            oVar4.W(-1582098931);
            for (List list : iterableT0) {
                FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                x.d dVar3 = x.i.f35174a;
                q1.h0 h0VarA2 = a1.a(x8.b.e(f10, oVar4, 693286680), x0.b.E, oVar4);
                oVar4.W(-1323940314);
                int i14 = oVar4.P;
                e1 e1VarO2 = oVar4.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = v0.h(fillElement);
                oVar4.Z();
                if (oVar4.O) {
                    oVar4.n(iVar2);
                } else {
                    oVar4.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar4);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar4);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar4, i14, hVar2);
                }
                l.c.v(oVar4, aVarH2, oVar4, num, 2058660585);
                oVar4.W(1306957670);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    String str = (String) arrayList2.get(iIntValue);
                    boolean z10 = iIntValue == i4;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    float f11 = 9;
                    x0.o oVarB2 = androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.i(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 40, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), h0.a(f11)), z10 ? k.f28729f : d1.u.f19348f, dVar);
                    y1.g gVar = new y1.g(3);
                    oVar4.W(-1633490746);
                    int i15 = i12;
                    boolean zE = ((i15 & 896) == 256) | oVar4.e(iIntValue);
                    Object objM = oVar4.M();
                    if (zE || objM == l0.k.f26310a) {
                        objM = new lf.n(onSelect, iIntValue, 7);
                        oVar4.i0(objM);
                    }
                    oVar4.s(false);
                    zb.d dVar4 = dVar;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(oVarB2, z8, null, gVar, (kg.a) objM, 2), f10, f11);
                    x0.g gVar2 = x0.b.f35287d;
                    oVar4.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar2, false, oVar4);
                    oVar4.W(-1323940314);
                    int i16 = oVar4.P;
                    e1 e1VarO3 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = v0.h(oVarK);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar3);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar4);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i16))) {
                        l.c.r(i16, oVar4, i16, hVar3);
                    }
                    l.c.v(oVar4, aVarH3, oVar4, num, 2058660585);
                    a2.b0 b0Var = ((c7) oVar4.l(d7.f24060a)).f24019n;
                    l0.o oVar5 = oVar4;
                    a7.b(str, null, z10 ? k.f28731h : z2 ? k.f28743u : k.f28744v, 0L, z10 ? f2.s.D : f2.s.f21565f, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar5, 0, 3120, 55258);
                    l.c.w(oVar5, false, true, false, false);
                    arrayList2 = arrayList;
                    z8 = z2;
                    oVar4 = oVar5;
                    dVar = dVar4;
                    i12 = i15;
                    num = num;
                    f10 = f10;
                }
                l0.o oVar6 = oVar4;
                l.c.w(oVar6, false, false, true, false);
                oVar6.s(false);
                arrayList2 = arrayList;
                z8 = z2;
                oVar4 = oVar6;
            }
            oVar3 = oVar4;
            l.c.w(oVar3, false, false, true, false);
            oVar3.s(false);
        }
        i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l1(arrayList, i4, onSelect, oVar, z2, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void e(final h1.f icon, final long j, final long j10, x0.o oVar, float f10, l0.o oVar2, final int i4, final int i10) {
        int i11;
        float f11;
        int i12;
        s1.i iVar;
        s1.h hVar;
        final float f12;
        final x0.o oVar3;
        i1 i1VarW;
        kotlin.jvm.internal.m.f(icon, "icon");
        oVar2.X(-557052518);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(icon) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.f(j) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar2.f(j10) ? 256 : 128;
        }
        int i13 = i11 | 3072;
        int i14 = i10 & 16;
        if (i14 == 0) {
            if ((i4 & 24576) == 0) {
                f11 = f10;
                i13 |= oVar2.d(f11) ? 16384 : 8192;
            }
            if ((i13 & 9363) == 9362 || !oVar2.E()) {
                if (i14 != 0) {
                    f11 = 44;
                }
                float f13 = f11;
                x0.l lVar = x0.l.f35300a;
                x0.o oVarB = androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.l(lVar, f13), h0.a(12)), j10, d1.h0.f19312a);
                x0.g gVar = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
                oVar2.W(-1323940314);
                i12 = oVar2.P;
                e1 e1VarO = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH = v0.h(oVarB);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar2, i12, hVar);
                }
                aVarH.invoke(new r1(oVar2), oVar2, 0);
                oVar2.W(2058660585);
                f0.g(icon, null, androidx.compose.foundation.layout.c.l(lVar, 0.52f * f13), j, oVar2, (i13 & 14) | 48 | ((i13 << 6) & 7168), 0);
                l.c.w(oVar2, false, true, false, false);
                f12 = f13;
                oVar3 = lVar;
            } else {
                oVar2.Q();
                oVar3 = oVar;
                f12 = f11;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.g
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.e(icon, j, j10, oVar3, f12, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i13 = i11 | 27648;
        f11 = f10;
        if ((i13 & 9363) == 9362) {
            if (i14 != 0) {
                f11 = 44;
            }
            float f14 = f11;
            x0.l lVar2 = x0.l.f35300a;
            x0.o oVarB2 = androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.l(lVar2, f14), h0.a(12)), j10, d1.h0.f19312a);
            x0.g gVar2 = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            e1 e1VarO2 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH2 = v0.h(oVarB2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC2, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            aVarH2.invoke(new r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            f0.g(icon, null, androidx.compose.foundation.layout.c.l(lVar2, 0.52f * f14), j, oVar2, (i13 & 14) | 48 | ((i13 << 6) & 7168), 0);
            l.c.w(oVar2, false, true, false, false);
            f12 = f14;
            oVar3 = lVar2;
        } else {
            if (i14 != 0) {
                f11 = 44;
            }
            float f15 = f11;
            x0.l lVar3 = x0.l.f35300a;
            x0.o oVarB3 = androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.l(lVar3, f15), h0.a(12)), j10, d1.h0.f19312a);
            x0.g gVar3 = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC3 = x.n.c(gVar3, false, oVar2);
            oVar2.W(-1323940314);
            i12 = oVar2.P;
            e1 e1VarO3 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH3 = v0.h(oVarB3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC3, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i12, oVar2, i12, hVar);
            } else {
                l.c.r(i12, oVar2, i12, hVar);
            }
            aVarH3.invoke(new r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            f0.g(icon, null, androidx.compose.foundation.layout.c.l(lVar3, 0.52f * f15), j, oVar2, (i13 & 14) | 48 | ((i13 << 6) & 7168), 0);
            l.c.w(oVar2, false, true, false, false);
            f12 = f15;
            oVar3 = lVar3;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.g
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.e(icon, j, j10, oVar3, f12, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf A[PHI: r0 r3 r10 r12
      0x00cf: PHI (r0v34 int) = (r0v11 int), (r0v11 int), (r0v35 int) binds: [B:82:0x00e0, B:72:0x00cb, B:73:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r3v11 long) = (r3v3 long), (r3v2 long), (r3v2 long) binds: [B:82:0x00e0, B:72:0x00cb, B:73:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r10v6 long) = (r10v2 long), (r10v1 long), (r10v1 long) binds: [B:82:0x00e0, B:72:0x00cb, B:73:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r12v6 x0.o) = (r12v3 x0.o), (r12v2 x0.o), (r12v2 x0.o) binds: [B:82:0x00e0, B:72:0x00cb, B:73:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0142  */
    /* JADX WARN: Code duplicated, block: B:87:0x0146  */
    /* JADX WARN: Code duplicated, block: B:90:0x0159  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:96:0x01de  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void f(final String str, final h1.f fVar, long j, long j10, x0.o oVar, a2.b0 b0Var, l0.o oVar2, final int i4, final int i10) {
        int i11;
        final long j11;
        int i12;
        long j12;
        int i13;
        int i14;
        x0.o oVar3;
        int i15;
        a2.b0 b0Var2;
        int i16;
        x0.l lVar;
        int i17;
        a2.b0 b0Var3;
        int i18;
        s1.i iVar;
        s1.h hVar;
        final a2.b0 b0Var4;
        final long j13;
        final x0.o oVar4;
        i1 i1VarW;
        oVar2.X(-1369689110);
        if ((i4 & 6) == 0) {
            i11 = (oVar2.g(str) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.g(fVar) ? 32 : 16;
        }
        int i19 = i10 & 4;
        if (i19 == 0) {
            if ((i4 & 384) == 0) {
                j11 = j;
                i11 |= oVar2.f(j11) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                i11 |= 3072;
                j12 = j10;
            } else {
                j12 = j10;
                if ((i4 & 3072) == 0) {
                    if (oVar2.f(j12)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i4 & 24576) == 0) {
                    oVar3 = oVar;
                    if (oVar2.g(oVar3)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((196608 & i4) == 0) {
                    if ((i10 & 32) == 0) {
                        b0Var2 = b0Var;
                        int i20 = oVar2.g(b0Var2) ? 131072 : 65536;
                        i11 |= i20;
                    } else {
                        b0Var2 = b0Var;
                    }
                    i11 |= i20;
                } else {
                    b0Var2 = b0Var;
                }
                if ((74899 & i11) == 74898 || !oVar2.E()) {
                    oVar2.S();
                    i16 = i4 & 1;
                    lVar = x0.l.f35300a;
                    if (i16 != 0 || oVar2.C()) {
                        if (i19 != 0) {
                            j11 = k.f28735m;
                        }
                        if (i12 != 0) {
                            j12 = k.f28736n;
                        }
                        if (i14 != 0) {
                            oVar3 = lVar;
                        }
                        if ((i10 & 32) != 0) {
                            i17 = i11 & (-458753);
                            b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                        }
                        oVar2.t();
                        float f10 = 12;
                        float f11 = 10;
                        x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f10)), j12, d1.h0.f19312a), f10, f11);
                        x0.f fVar2 = x0.b.F;
                        oVar2.W(693286680);
                        q1.h0 h0VarA = a1.a(x.i.f35174a, fVar2, oVar2);
                        oVar2.W(-1323940314);
                        i18 = oVar2.P;
                        e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        iVar = s1.j.f31843b;
                        t0.a aVarH = v0.h(oVarK);
                        oVar2.Z();
                        long j14 = j11;
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                        hVar = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i18))) {
                            l.c.r(i18, oVar2, i18, hVar);
                        }
                        l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                        int i21 = i17 << 3;
                        f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j14, oVar2, ((i17 >> 3) & 14) | 432 | (i21 & 7168), 0);
                        we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f11));
                        a7.b(str, null, j14, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i21 & 3670016, 65530);
                        l.c.w(oVar2, false, true, false, false);
                        j11 = j14;
                        b0Var4 = b0Var3;
                        j13 = j12;
                        oVar4 = oVar3;
                    } else {
                        oVar2.Q();
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                        }
                    }
                    b0Var3 = b0Var2;
                    i17 = i11;
                    oVar2.t();
                    float f12 = 12;
                    float f13 = 10;
                    x0.o oVarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f12)), j12, d1.h0.f19312a), f12, f13);
                    x0.f fVar3 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar3, oVar2);
                    oVar2.W(-1323940314);
                    i18 = oVar2.P;
                    e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH2 = v0.h(oVarK2);
                    oVar2.Z();
                    long j15 = j11;
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i18, oVar2, i18, hVar);
                    } else {
                        l.c.r(i18, oVar2, i18, hVar);
                    }
                    l.c.s(0, aVarH2, new r1(oVar2), oVar2, 2058660585);
                    int i22 = i17 << 3;
                    f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j15, oVar2, ((i17 >> 3) & 14) | 432 | (i22 & 7168), 0);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f13));
                    a7.b(str, null, j15, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i22 & 3670016, 65530);
                    l.c.w(oVar2, false, true, false, false);
                    j11 = j15;
                    b0Var4 = b0Var3;
                    j13 = j12;
                    oVar4 = oVar3;
                } else {
                    oVar2.Q();
                    j13 = j12;
                    oVar4 = oVar3;
                    b0Var4 = b0Var2;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: of.f
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            l.f(str, fVar, j11, j13, oVar4, b0Var4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 24576;
            oVar3 = oVar;
            if ((196608 & i4) == 0) {
                if ((i10 & 32) == 0) {
                    b0Var2 = b0Var;
                    if (oVar2.g(b0Var2)) {
                    }
                    i11 |= i20;
                } else {
                    b0Var2 = b0Var;
                }
                i11 |= i20;
            } else {
                b0Var2 = b0Var;
            }
            if ((74899 & i11) == 74898) {
                oVar2.S();
                i16 = i4 & 1;
                lVar = x0.l.f35300a;
                if (i16 != 0) {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                } else {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                }
                oVar2.t();
                float f14 = 12;
                float f15 = 10;
                x0.o oVarK3 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f14)), j12, d1.h0.f19312a), f14, f15);
                x0.f fVar4 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA3 = a1.a(x.i.f35174a, fVar4, oVar2);
                oVar2.W(-1323940314);
                i18 = oVar2.P;
                e1 e1VarO3 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH3 = v0.h(oVarK3);
                oVar2.Z();
                long j16 = j11;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA3, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i18, oVar2, i18, hVar);
                } else {
                    l.c.r(i18, oVar2, i18, hVar);
                }
                l.c.s(0, aVarH3, new r1(oVar2), oVar2, 2058660585);
                int i23 = i17 << 3;
                f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j16, oVar2, ((i17 >> 3) & 14) | 432 | (i23 & 7168), 0);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f15));
                a7.b(str, null, j16, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i23 & 3670016, 65530);
                l.c.w(oVar2, false, true, false, false);
                j11 = j16;
                b0Var4 = b0Var3;
                j13 = j12;
                oVar4 = oVar3;
            } else {
                oVar2.S();
                i16 = i4 & 1;
                lVar = x0.l.f35300a;
                if (i16 != 0) {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                } else {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                }
                oVar2.t();
                float f16 = 12;
                float f17 = 10;
                x0.o oVarK4 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f16)), j12, d1.h0.f19312a), f16, f17);
                x0.f fVar5 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA4 = a1.a(x.i.f35174a, fVar5, oVar2);
                oVar2.W(-1323940314);
                i18 = oVar2.P;
                e1 e1VarO4 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH4 = v0.h(oVarK4);
                oVar2.Z();
                long j17 = j11;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA4, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO4, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i18, oVar2, i18, hVar);
                } else {
                    l.c.r(i18, oVar2, i18, hVar);
                }
                l.c.s(0, aVarH4, new r1(oVar2), oVar2, 2058660585);
                int i24 = i17 << 3;
                f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j17, oVar2, ((i17 >> 3) & 14) | 432 | (i24 & 7168), 0);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f17));
                a7.b(str, null, j17, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i24 & 3670016, 65530);
                l.c.w(oVar2, false, true, false, false);
                j11 = j17;
                b0Var4 = b0Var3;
                j13 = j12;
                oVar4 = oVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.f
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.f(str, fVar, j11, j13, oVar4, b0Var4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 384;
        j11 = j;
        i12 = i10 & 8;
        if (i12 != 0) {
            i11 |= 3072;
            j12 = j10;
        } else {
            j12 = j10;
            if ((i4 & 3072) == 0) {
                if (oVar2.f(j12)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
        }
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i4 & 24576) == 0) {
                oVar3 = oVar;
                if (oVar2.g(oVar3)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if ((196608 & i4) == 0) {
                if ((i10 & 32) == 0) {
                    b0Var2 = b0Var;
                    if (oVar2.g(b0Var2)) {
                    }
                    i11 |= i20;
                } else {
                    b0Var2 = b0Var;
                }
                i11 |= i20;
            } else {
                b0Var2 = b0Var;
            }
            if ((74899 & i11) == 74898) {
                oVar2.S();
                i16 = i4 & 1;
                lVar = x0.l.f35300a;
                if (i16 != 0) {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                } else {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                }
                oVar2.t();
                float f18 = 12;
                float f19 = 10;
                x0.o oVarK5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f18)), j12, d1.h0.f19312a), f18, f19);
                x0.f fVar6 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA5 = a1.a(x.i.f35174a, fVar6, oVar2);
                oVar2.W(-1323940314);
                i18 = oVar2.P;
                e1 e1VarO5 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH5 = v0.h(oVarK5);
                oVar2.Z();
                long j18 = j11;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA5, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO5, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i18, oVar2, i18, hVar);
                } else {
                    l.c.r(i18, oVar2, i18, hVar);
                }
                l.c.s(0, aVarH5, new r1(oVar2), oVar2, 2058660585);
                int i25 = i17 << 3;
                f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j18, oVar2, ((i17 >> 3) & 14) | 432 | (i25 & 7168), 0);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f19));
                a7.b(str, null, j18, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i25 & 3670016, 65530);
                l.c.w(oVar2, false, true, false, false);
                j11 = j18;
                b0Var4 = b0Var3;
                j13 = j12;
                oVar4 = oVar3;
            } else {
                oVar2.S();
                i16 = i4 & 1;
                lVar = x0.l.f35300a;
                if (i16 != 0) {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                } else {
                    if (i19 != 0) {
                        j11 = k.f28735m;
                    }
                    if (i12 != 0) {
                        j12 = k.f28736n;
                    }
                    if (i14 != 0) {
                        oVar3 = lVar;
                    }
                    if ((i10 & 32) != 0) {
                        i17 = i11 & (-458753);
                        b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                    } else {
                        b0Var3 = b0Var2;
                        i17 = i11;
                    }
                }
                oVar2.t();
                float f110 = 12;
                float f111 = 10;
                x0.o oVarK6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f110)), j12, d1.h0.f19312a), f110, f111);
                x0.f fVar7 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA6 = a1.a(x.i.f35174a, fVar7, oVar2);
                oVar2.W(-1323940314);
                i18 = oVar2.P;
                e1 e1VarO6 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH6 = v0.h(oVarK6);
                oVar2.Z();
                long j19 = j11;
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA6, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO6, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i18, oVar2, i18, hVar);
                } else {
                    l.c.r(i18, oVar2, i18, hVar);
                }
                l.c.s(0, aVarH6, new r1(oVar2), oVar2, 2058660585);
                int i26 = i17 << 3;
                f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j19, oVar2, ((i17 >> 3) & 14) | 432 | (i26 & 7168), 0);
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f111));
                a7.b(str, null, j19, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i26 & 3670016, 65530);
                l.c.w(oVar2, false, true, false, false);
                j11 = j19;
                b0Var4 = b0Var3;
                j13 = j12;
                oVar4 = oVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: of.f
                    @Override // kg.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.f(str, fVar, j11, j13, oVar4, b0Var4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 24576;
        oVar3 = oVar;
        if ((196608 & i4) == 0) {
            if ((i10 & 32) == 0) {
                b0Var2 = b0Var;
                if (oVar2.g(b0Var2)) {
                }
                i11 |= i20;
            } else {
                b0Var2 = b0Var;
            }
            i11 |= i20;
        } else {
            b0Var2 = b0Var;
        }
        if ((74899 & i11) == 74898) {
            oVar2.S();
            i16 = i4 & 1;
            lVar = x0.l.f35300a;
            if (i16 != 0) {
                if (i19 != 0) {
                    j11 = k.f28735m;
                }
                if (i12 != 0) {
                    j12 = k.f28736n;
                }
                if (i14 != 0) {
                    oVar3 = lVar;
                }
                if ((i10 & 32) != 0) {
                    i17 = i11 & (-458753);
                    b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                } else {
                    b0Var3 = b0Var2;
                    i17 = i11;
                }
            } else {
                if (i19 != 0) {
                    j11 = k.f28735m;
                }
                if (i12 != 0) {
                    j12 = k.f28736n;
                }
                if (i14 != 0) {
                    oVar3 = lVar;
                }
                if ((i10 & 32) != 0) {
                    i17 = i11 & (-458753);
                    b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                } else {
                    b0Var3 = b0Var2;
                    i17 = i11;
                }
            }
            oVar2.t();
            float f112 = 12;
            float f113 = 10;
            x0.o oVarK7 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f112)), j12, d1.h0.f19312a), f112, f113);
            x0.f fVar8 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA7 = a1.a(x.i.f35174a, fVar8, oVar2);
            oVar2.W(-1323940314);
            i18 = oVar2.P;
            e1 e1VarO7 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH7 = v0.h(oVarK7);
            oVar2.Z();
            long j110 = j11;
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA7, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO7, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i18, oVar2, i18, hVar);
            } else {
                l.c.r(i18, oVar2, i18, hVar);
            }
            l.c.s(0, aVarH7, new r1(oVar2), oVar2, 2058660585);
            int i27 = i17 << 3;
            f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j110, oVar2, ((i17 >> 3) & 14) | 432 | (i27 & 7168), 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f113));
            a7.b(str, null, j110, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i27 & 3670016, 65530);
            l.c.w(oVar2, false, true, false, false);
            j11 = j110;
            b0Var4 = b0Var3;
            j13 = j12;
            oVar4 = oVar3;
        } else {
            oVar2.S();
            i16 = i4 & 1;
            lVar = x0.l.f35300a;
            if (i16 != 0) {
                if (i19 != 0) {
                    j11 = k.f28735m;
                }
                if (i12 != 0) {
                    j12 = k.f28736n;
                }
                if (i14 != 0) {
                    oVar3 = lVar;
                }
                if ((i10 & 32) != 0) {
                    i17 = i11 & (-458753);
                    b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                } else {
                    b0Var3 = b0Var2;
                    i17 = i11;
                }
            } else {
                if (i19 != 0) {
                    j11 = k.f28735m;
                }
                if (i12 != 0) {
                    j12 = k.f28736n;
                }
                if (i14 != 0) {
                    oVar3 = lVar;
                }
                if ((i10 & 32) != 0) {
                    i17 = i11 & (-458753);
                    b0Var3 = ((c7) oVar2.l(d7.f24060a)).f24017l;
                } else {
                    b0Var3 = b0Var2;
                    i17 = i11;
                }
            }
            oVar2.t();
            float f114 = 12;
            float f115 = 10;
            x0.o oVarK8 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(p0.d(oVar3.j(androidx.compose.foundation.layout.c.f1153a), h0.a(f114)), j12, d1.h0.f19312a), f114, f115);
            x0.f fVar9 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA8 = a1.a(x.i.f35174a, fVar9, oVar2);
            oVar2.W(-1323940314);
            i18 = oVar2.P;
            e1 e1VarO8 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH8 = v0.h(oVarK8);
            oVar2.Z();
            long j111 = j11;
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA8, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO8, s1.j.f31846e, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i18, oVar2, i18, hVar);
            } else {
                l.c.r(i18, oVar2, i18, hVar);
            }
            l.c.s(0, aVarH8, new r1(oVar2), oVar2, 2058660585);
            int i28 = i17 << 3;
            f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), j111, oVar2, ((i17 >> 3) & 14) | 432 | (i28 & 7168), 0);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f115));
            a7.b(str, null, j111, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar2, i17 & 910, i28 & 3670016, 65530);
            l.c.w(oVar2, false, true, false, false);
            j11 = j111;
            b0Var4 = b0Var3;
            j13 = j12;
            oVar4 = oVar3;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.f
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.f(str, fVar, j11, j13, oVar4, b0Var4, (l0.o) obj, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void g(final x0.o oVar, final float f10, l0.o oVar2, final int i4) {
        l0.o oVar3;
        oVar2.X(1431546776);
        int i10 = i4 | 6;
        if ((i4 & 48) == 0) {
            i10 |= oVar2.d(f10) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar2;
        } else {
            oVar2.W(-304919470);
            Context context = (Context) oVar2.l(n0.f32617b);
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new TypedValue();
                oVar2.i0(objM);
            }
            oVar2.s(false);
            TypedValue typedValue = (TypedValue) objM;
            context.getResources().getValue(R.drawable.mchost_logo, typedValue, true);
            CharSequence charSequence = typedValue.string;
            kotlin.jvm.internal.m.c(charSequence);
            String string = charSequence.toString();
            oVar2.W(1157296644);
            boolean zG = oVar2.g(string);
            Object objM2 = oVar2.M();
            if (zG || objM2 == o0Var) {
                Drawable drawable = context.getResources().getDrawable(R.drawable.mchost_logo, null);
                kotlin.jvm.internal.m.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                objM2 = new d1.f(((BitmapDrawable) drawable).getBitmap());
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            oVar2.s(false);
            oVar = x0.l.f35300a;
            oVar3 = oVar2;
            f9.f.c((d1.f) objM2, null, androidx.compose.foundation.layout.a.c(androidx.compose.foundation.layout.c.g(oVar, f10), 0.94078946f), oVar3, 24624, 104);
        }
        i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: of.b
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(i4 | 1);
                    l.g(oVar, f10, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void h(final long j, x0.o oVar, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        final float fFloatValue;
        oVar2.X(-2038053461);
        if ((i4 & 6) == 0) {
            i11 = i4 | (oVar2.f(j) ? 4 : 2);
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
            final jf.i iVar = (jf.i) oVar2.l(jf.o.f25047a);
            if (iVar.f25035b) {
                oVar2.W(-1992791693);
                oVar2.s(false);
                fFloatValue = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            } else {
                oVar2.W(-64273936);
                fFloatValue = ((Number) t.c.e(t.c.n("Pixel loader", oVar2), 3.0f, t.c.m(t.c.p(900, 0, t.v.f32464d, 2), 6), "Pixel loader phase", oVar2).f32338c.getValue()).floatValue();
                oVar2.s(false);
            }
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = new e4(14);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            x0.o oVarA = y1.l.a(oVar, false, (kg.c) objM);
            oVar2.W(-1746271574);
            boolean zG = ((i11 & 14) == 4) | oVar2.g(iVar) | oVar2.d(fFloatValue);
            Object objM2 = oVar2.M();
            if (zG || objM2 == obj) {
                objM2 = new kg.c() { // from class: of.e
                    @Override // kg.c
                    public final Object invoke(Object obj2) {
                        f1.d Canvas = (f1.d) obj2;
                        kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                        float fMin = Math.min(c1.f.b(Canvas.f()), c1.f.d(Canvas.f()) / 3.5f);
                        float f10 = 2;
                        float fD = (c1.f.d(Canvas.f()) - (3 * fMin)) / f10;
                        int i13 = 0;
                        while (i13 < 3) {
                            f1.d.s(Canvas, d1.u.c((iVar.f25035b || ((int) fFloatValue) == i13) ? 1.0f : 0.35f, j), d9.a.a((fMin + fD) * i13, (c1.f.b(Canvas.f()) - fMin) / f10), a2.a(fMin, fMin), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            i13++;
                        }
                        return vf.r.f34459a;
                    }
                };
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            sj.a(oVarA, (kg.c) objM2, oVar2, 0);
        }
        x0.o oVar3 = oVar;
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d1(j, oVar3, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x023e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0244  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x0126  */
    /* JADX WARN: Code duplicated, block: B:88:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:94:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c6  */
    public static final void i(String title, x0.o oVar, String str, kg.a aVar, boolean z2, kg.f fVar, l0.o oVar2, int i4, int i10) {
        x0.o oVar3;
        int i11;
        String str2;
        int i12;
        int i13;
        int i14;
        kg.a aVar2;
        int i15;
        int i16;
        int i17;
        boolean z8;
        int i18;
        int i19;
        kg.f fVar2;
        int i20;
        int i21;
        x0.l lVar;
        String str3;
        kg.a aVar3;
        boolean z10;
        x0.o oVar4;
        boolean z11;
        x0.o oVarF;
        int i22;
        s1.i iVar;
        s1.h hVar;
        int i23;
        l0.o oVar5;
        String str4;
        boolean z12;
        String str5;
        kg.f fVar3;
        x0.o oVar6;
        kg.a aVar4;
        boolean z13;
        i1 i1VarW;
        kotlin.jvm.internal.m.f(title, "title");
        oVar2.X(350333142);
        int i24 = (oVar2.g(title) ? 4 : 2) | i4;
        int i25 = i10 & 2;
        if (i25 == 0) {
            if ((i4 & 48) == 0) {
                oVar3 = oVar;
                i24 |= oVar2.g(oVar3) ? 32 : 16;
            }
            i11 = i10 & 4;
            if (i11 != 0) {
                i13 = i24 | 384;
                str2 = str;
            } else {
                str2 = str;
                if (oVar2.g(str2)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i13 = i24 | i12;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                i16 = i13 | 3072;
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
                if (oVar2.i(aVar2)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i16 = i13 | i15;
            }
            i17 = i10 & 16;
            if (i17 != 0) {
                if ((i4 & 24576) == 0) {
                    z8 = z2;
                    if (oVar2.h(z8)) {
                        i18 = 16384;
                    } else {
                        i18 = 8192;
                    }
                    i16 |= i18;
                }
                i19 = i10 & 32;
                if (i19 != 0) {
                    i16 |= 196608;
                    fVar2 = fVar;
                } else {
                    fVar2 = fVar;
                    if ((i4 & 196608) == 0) {
                        if (oVar2.i(fVar2)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i16 |= i20;
                    }
                }
                i21 = i16;
                if ((i21 & 74899) == 74898 || !oVar2.E()) {
                    lVar = x0.l.f35300a;
                    if (i25 != 0) {
                        oVar3 = lVar;
                    }
                    if (i11 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar2;
                    }
                    if (i17 != 0) {
                        z10 = true;
                    } else {
                        z10 = z8;
                    }
                    if (i19 != 0) {
                        fVar2 = f28749a;
                    }
                    if (z10) {
                        oVar2.W(1662708033);
                        oVar4 = oVar3;
                        t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                        z11 = false;
                    } else {
                        oVar4 = oVar3;
                        z11 = false;
                        oVar2.W(4413548);
                    }
                    oVar2.s(z11);
                    x0.o oVarJ = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                    if (aVar3 != null) {
                        oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
                    } else {
                        oVarF = lVar;
                    }
                    float f10 = 12;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f10);
                    x0.f fVar4 = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA = a1.a(x.i.f35174a, fVar4, oVar2);
                    oVar2.W(-1323940314);
                    i22 = oVar2.P;
                    e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarK);
                    oVar2.Z();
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
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                        l.c.r(i22, oVar2, i22, hVar);
                    }
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    x.f0 f0Var = x.f0.f35158c;
                    x0.o oVarB = f0Var.b(1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    i23 = oVar2.P;
                    e1 e1VarO2 = oVar2.o();
                    t0.a aVarH2 = v0.h(oVarB);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, hVar2, oVar2);
                    l0.p.V(e1VarO2, hVar3, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i23))) {
                        l.c.r(i23, oVar2, i23, hVar);
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    i2 i2Var = d7.f24060a;
                    kg.f fVar5 = fVar2;
                    x0.o oVar7 = oVar4;
                    a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
                    oVar5 = oVar2;
                    if (str3 != null || sg.k.s0(str3)) {
                        str4 = str3;
                        z12 = false;
                        oVar5.W(-2057220238);
                    } else {
                        oVar5.W(-2057293274);
                        a2.b0 b0Var = ((c7) oVar5.l(i2Var)).f24017l;
                        str4 = str3;
                        a7.b(str4, null, k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar2, ((i21 >> 6) & 14) | 384, 0, 65530);
                        oVar5 = oVar2;
                        z12 = false;
                    }
                    oVar5.s(z12);
                    l.c.w(oVar5, z12, true, z12, z12);
                    we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f10));
                    fVar5.invoke(f0Var, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
                    oVar5.s(z12);
                    com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
                    str5 = str4;
                    fVar3 = fVar5;
                    oVar6 = oVar7;
                    aVar4 = aVar3;
                    z13 = z10;
                } else {
                    oVar2.Q();
                    oVar6 = oVar3;
                    str5 = str2;
                    fVar3 = fVar2;
                    aVar4 = aVar2;
                    z13 = z8;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new g1(title, oVar6, str5, aVar4, z13, fVar3, i4, i10);
                }
            }
            i16 |= 24576;
            z8 = z2;
            i19 = i10 & 32;
            if (i19 != 0) {
                i16 |= 196608;
                fVar2 = fVar;
            } else {
                fVar2 = fVar;
                if ((i4 & 196608) == 0) {
                    if (oVar2.i(fVar2)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i16 |= i20;
                }
            }
            i21 = i16;
            if ((i21 & 74899) == 74898) {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar3 = lVar;
                }
                if (i11 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if (i19 != 0) {
                    fVar2 = f28749a;
                }
                if (z10) {
                    oVar2.W(1662708033);
                    oVar4 = oVar3;
                    t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                    z11 = false;
                } else {
                    oVar4 = oVar3;
                    z11 = false;
                    oVar2.W(4413548);
                }
                oVar2.s(z11);
                x0.o oVarJ2 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                if (aVar3 != null) {
                    oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
                } else {
                    oVarF = lVar;
                }
                float f11 = 12;
                x0.o oVarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ2.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f11);
                x0.f fVar6 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA3 = a1.a(x.i.f35174a, fVar6, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                e1 e1VarO3 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH3 = v0.h(oVarK2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar4 = s1.j.f31847f;
                l0.p.V(h0VarA3, hVar4, oVar2);
                s1.h hVar5 = s1.j.f31846e;
                l0.p.V(e1VarO3, hVar5, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i22, oVar2, i22, hVar);
                } else {
                    l.c.r(i22, oVar2, i22, hVar);
                }
                l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                x.f0 f0Var2 = x.f0.f35158c;
                x0.o oVarB2 = f0Var2.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                e1 e1VarO4 = oVar2.o();
                t0.a aVarH4 = v0.h(oVarB2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA4, hVar4, oVar2);
                l0.p.V(e1VarO4, hVar5, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                i2 i2Var2 = d7.f24060a;
                kg.f fVar7 = fVar2;
                x0.o oVar8 = oVar4;
                a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var2)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
                oVar5 = oVar2;
                if (str3 != null) {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                } else {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                }
                oVar5.s(z12);
                l.c.w(oVar5, z12, true, z12, z12);
                we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f11));
                fVar7.invoke(f0Var2, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
                oVar5.s(z12);
                com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
                str5 = str4;
                fVar3 = fVar7;
                oVar6 = oVar8;
                aVar4 = aVar3;
                z13 = z10;
            } else {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar3 = lVar;
                }
                if (i11 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if (i19 != 0) {
                    fVar2 = f28749a;
                }
                if (z10) {
                    oVar2.W(1662708033);
                    oVar4 = oVar3;
                    t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                    z11 = false;
                } else {
                    oVar4 = oVar3;
                    z11 = false;
                    oVar2.W(4413548);
                }
                oVar2.s(z11);
                x0.o oVarJ3 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                if (aVar3 != null) {
                    oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
                } else {
                    oVarF = lVar;
                }
                float f12 = 12;
                x0.o oVarK3 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ3.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f12);
                x0.f fVar8 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA5 = a1.a(x.i.f35174a, fVar8, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                e1 e1VarO5 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH5 = v0.h(oVarK3);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar6 = s1.j.f31847f;
                l0.p.V(h0VarA5, hVar6, oVar2);
                s1.h hVar7 = s1.j.f31846e;
                l0.p.V(e1VarO5, hVar7, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i22, oVar2, i22, hVar);
                } else {
                    l.c.r(i22, oVar2, i22, hVar);
                }
                l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                x.f0 f0Var3 = x.f0.f35158c;
                x0.o oVarB3 = f0Var3.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA6 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                e1 e1VarO6 = oVar2.o();
                t0.a aVarH6 = v0.h(oVarB3);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA6, hVar6, oVar2);
                l0.p.V(e1VarO6, hVar7, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH6, oVar2, 0, 2058660585);
                i2 i2Var3 = d7.f24060a;
                kg.f fVar9 = fVar2;
                x0.o oVar9 = oVar4;
                a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var3)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
                oVar5 = oVar2;
                if (str3 != null) {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                } else {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                }
                oVar5.s(z12);
                l.c.w(oVar5, z12, true, z12, z12);
                we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f12));
                fVar9.invoke(f0Var3, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
                oVar5.s(z12);
                com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
                str5 = str4;
                fVar3 = fVar9;
                oVar6 = oVar9;
                aVar4 = aVar3;
                z13 = z10;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new g1(title, oVar6, str5, aVar4, z13, fVar3, i4, i10);
            }
        }
        i24 |= 48;
        oVar3 = oVar;
        i11 = i10 & 4;
        if (i11 != 0) {
            i13 = i24 | 384;
            str2 = str;
        } else {
            str2 = str;
            if (oVar2.g(str2)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i13 = i24 | i12;
        }
        i14 = i10 & 8;
        if (i14 != 0) {
            i16 = i13 | 3072;
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            if (oVar2.i(aVar2)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i16 = i13 | i15;
        }
        i17 = i10 & 16;
        if (i17 != 0) {
            if ((i4 & 24576) == 0) {
                z8 = z2;
                if (oVar2.h(z8)) {
                    i18 = 16384;
                } else {
                    i18 = 8192;
                }
                i16 |= i18;
            }
            i19 = i10 & 32;
            if (i19 != 0) {
                i16 |= 196608;
                fVar2 = fVar;
            } else {
                fVar2 = fVar;
                if ((i4 & 196608) == 0) {
                    if (oVar2.i(fVar2)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i16 |= i20;
                }
            }
            i21 = i16;
            if ((i21 & 74899) == 74898) {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar3 = lVar;
                }
                if (i11 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if (i19 != 0) {
                    fVar2 = f28749a;
                }
                if (z10) {
                    oVar2.W(1662708033);
                    oVar4 = oVar3;
                    t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                    z11 = false;
                } else {
                    oVar4 = oVar3;
                    z11 = false;
                    oVar2.W(4413548);
                }
                oVar2.s(z11);
                x0.o oVarJ4 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                if (aVar3 != null) {
                    oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
                } else {
                    oVarF = lVar;
                }
                float f13 = 12;
                x0.o oVarK4 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ4.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f13);
                x0.f fVar10 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA7 = a1.a(x.i.f35174a, fVar10, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                e1 e1VarO7 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH7 = v0.h(oVarK4);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar8 = s1.j.f31847f;
                l0.p.V(h0VarA7, hVar8, oVar2);
                s1.h hVar9 = s1.j.f31846e;
                l0.p.V(e1VarO7, hVar9, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i22, oVar2, i22, hVar);
                } else {
                    l.c.r(i22, oVar2, i22, hVar);
                }
                l.c.v(oVar2, aVarH7, oVar2, 0, 2058660585);
                x.f0 f0Var4 = x.f0.f35158c;
                x0.o oVarB4 = f0Var4.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA8 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                e1 e1VarO8 = oVar2.o();
                t0.a aVarH8 = v0.h(oVarB4);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA8, hVar8, oVar2);
                l0.p.V(e1VarO8, hVar9, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH8, oVar2, 0, 2058660585);
                i2 i2Var4 = d7.f24060a;
                kg.f fVar11 = fVar2;
                x0.o oVar10 = oVar4;
                a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var4)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
                oVar5 = oVar2;
                if (str3 != null) {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                } else {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                }
                oVar5.s(z12);
                l.c.w(oVar5, z12, true, z12, z12);
                we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f13));
                fVar11.invoke(f0Var4, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
                oVar5.s(z12);
                com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
                str5 = str4;
                fVar3 = fVar11;
                oVar6 = oVar10;
                aVar4 = aVar3;
                z13 = z10;
            } else {
                lVar = x0.l.f35300a;
                if (i25 != 0) {
                    oVar3 = lVar;
                }
                if (i11 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i17 != 0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if (i19 != 0) {
                    fVar2 = f28749a;
                }
                if (z10) {
                    oVar2.W(1662708033);
                    oVar4 = oVar3;
                    t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                    z11 = false;
                } else {
                    oVar4 = oVar3;
                    z11 = false;
                    oVar2.W(4413548);
                }
                oVar2.s(z11);
                x0.o oVarJ5 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
                if (aVar3 != null) {
                    oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
                } else {
                    oVarF = lVar;
                }
                float f14 = 12;
                x0.o oVarK5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ5.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f14);
                x0.f fVar12 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA9 = a1.a(x.i.f35174a, fVar12, oVar2);
                oVar2.W(-1323940314);
                i22 = oVar2.P;
                e1 e1VarO9 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH9 = v0.h(oVarK5);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                s1.h hVar10 = s1.j.f31847f;
                l0.p.V(h0VarA9, hVar10, oVar2);
                s1.h hVar11 = s1.j.f31846e;
                l0.p.V(e1VarO9, hVar11, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i22, oVar2, i22, hVar);
                } else {
                    l.c.r(i22, oVar2, i22, hVar);
                }
                l.c.v(oVar2, aVarH9, oVar2, 0, 2058660585);
                x.f0 f0Var5 = x.f0.f35158c;
                x0.o oVarB5 = f0Var5.b(1.0f, true);
                oVar2.W(-483455358);
                q1.h0 h0VarA10 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                i23 = oVar2.P;
                e1 e1VarO10 = oVar2.o();
                t0.a aVarH10 = v0.h(oVarB5);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA10, hVar10, oVar2);
                l0.p.V(e1VarO10, hVar11, oVar2);
                if (oVar2.O) {
                    l.c.r(i23, oVar2, i23, hVar);
                } else {
                    l.c.r(i23, oVar2, i23, hVar);
                }
                l.c.v(oVar2, aVarH10, oVar2, 0, 2058660585);
                i2 i2Var5 = d7.f24060a;
                kg.f fVar13 = fVar2;
                x0.o oVar11 = oVar4;
                a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var5)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
                oVar5 = oVar2;
                if (str3 != null) {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                } else {
                    str4 = str3;
                    z12 = false;
                    oVar5.W(-2057220238);
                }
                oVar5.s(z12);
                l.c.w(oVar5, z12, true, z12, z12);
                we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f14));
                fVar13.invoke(f0Var5, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
                oVar5.s(z12);
                com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
                str5 = str4;
                fVar3 = fVar13;
                oVar6 = oVar11;
                aVar4 = aVar3;
                z13 = z10;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new g1(title, oVar6, str5, aVar4, z13, fVar3, i4, i10);
            }
        }
        i16 |= 24576;
        z8 = z2;
        i19 = i10 & 32;
        if (i19 != 0) {
            i16 |= 196608;
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            if ((i4 & 196608) == 0) {
                if (oVar2.i(fVar2)) {
                    i20 = 131072;
                } else {
                    i20 = 65536;
                }
                i16 |= i20;
            }
        }
        i21 = i16;
        if ((i21 & 74899) == 74898) {
            lVar = x0.l.f35300a;
            if (i25 != 0) {
                oVar3 = lVar;
            }
            if (i11 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i14 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i17 != 0) {
                z10 = true;
            } else {
                z10 = z8;
            }
            if (i19 != 0) {
                fVar2 = f28749a;
            }
            if (z10) {
                oVar2.W(1662708033);
                oVar4 = oVar3;
                t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                z11 = false;
            } else {
                oVar4 = oVar3;
                z11 = false;
                oVar2.W(4413548);
            }
            oVar2.s(z11);
            x0.o oVarJ6 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
            if (aVar3 != null) {
                oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
            } else {
                oVarF = lVar;
            }
            float f15 = 12;
            x0.o oVarK6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ6.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f15);
            x0.f fVar14 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA11 = a1.a(x.i.f35174a, fVar14, oVar2);
            oVar2.W(-1323940314);
            i22 = oVar2.P;
            e1 e1VarO11 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH11 = v0.h(oVarK6);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar12 = s1.j.f31847f;
            l0.p.V(h0VarA11, hVar12, oVar2);
            s1.h hVar13 = s1.j.f31846e;
            l0.p.V(e1VarO11, hVar13, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i22, oVar2, i22, hVar);
            } else {
                l.c.r(i22, oVar2, i22, hVar);
            }
            l.c.v(oVar2, aVarH11, oVar2, 0, 2058660585);
            x.f0 f0Var6 = x.f0.f35158c;
            x0.o oVarB6 = f0Var6.b(1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA12 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i23 = oVar2.P;
            e1 e1VarO12 = oVar2.o();
            t0.a aVarH12 = v0.h(oVarB6);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA12, hVar12, oVar2);
            l0.p.V(e1VarO12, hVar13, oVar2);
            if (oVar2.O) {
                l.c.r(i23, oVar2, i23, hVar);
            } else {
                l.c.r(i23, oVar2, i23, hVar);
            }
            l.c.v(oVar2, aVarH12, oVar2, 0, 2058660585);
            i2 i2Var6 = d7.f24060a;
            kg.f fVar15 = fVar2;
            x0.o oVar12 = oVar4;
            a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var6)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
            oVar5 = oVar2;
            if (str3 != null) {
                str4 = str3;
                z12 = false;
                oVar5.W(-2057220238);
            } else {
                str4 = str3;
                z12 = false;
                oVar5.W(-2057220238);
            }
            oVar5.s(z12);
            l.c.w(oVar5, z12, true, z12, z12);
            we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f15));
            fVar15.invoke(f0Var6, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
            oVar5.s(z12);
            com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
            str5 = str4;
            fVar3 = fVar15;
            oVar6 = oVar12;
            aVar4 = aVar3;
            z13 = z10;
        } else {
            lVar = x0.l.f35300a;
            if (i25 != 0) {
                oVar3 = lVar;
            }
            if (i11 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i14 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i17 != 0) {
                z10 = true;
            } else {
                z10 = z8;
            }
            if (i19 != 0) {
                fVar2 = f28749a;
            }
            if (z10) {
                oVar2.W(1662708033);
                oVar4 = oVar3;
                t1.h(androidx.compose.foundation.layout.a.l(lVar, 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, k.f28727d, oVar2, 390, 2);
                z11 = false;
            } else {
                oVar4 = oVar3;
                z11 = false;
                oVar2.W(4413548);
            }
            oVar2.s(z11);
            x0.o oVarJ7 = oVar4.j(androidx.compose.foundation.layout.c.f1153a);
            if (aVar3 != null) {
                oVarF = androidx.compose.foundation.a.f(lVar, false, null, null, aVar3, 7);
            } else {
                oVarF = lVar;
            }
            float f16 = 12;
            x0.o oVarK7 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.b(oVarJ7.j(oVarF), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 64, 1), 16, f16);
            x0.f fVar16 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA13 = a1.a(x.i.f35174a, fVar16, oVar2);
            oVar2.W(-1323940314);
            i22 = oVar2.P;
            e1 e1VarO13 = oVar2.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH13 = v0.h(oVarK7);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar14 = s1.j.f31847f;
            l0.p.V(h0VarA13, hVar14, oVar2);
            s1.h hVar15 = s1.j.f31846e;
            l0.p.V(e1VarO13, hVar15, oVar2);
            hVar = s1.j.f31848g;
            if (oVar2.O) {
                l.c.r(i22, oVar2, i22, hVar);
            } else {
                l.c.r(i22, oVar2, i22, hVar);
            }
            l.c.v(oVar2, aVarH13, oVar2, 0, 2058660585);
            x.f0 f0Var7 = x.f0.f35158c;
            x0.o oVarB7 = f0Var7.b(1.0f, true);
            oVar2.W(-483455358);
            q1.h0 h0VarA14 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            i23 = oVar2.P;
            e1 e1VarO14 = oVar2.o();
            t0.a aVarH14 = v0.h(oVarB7);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA14, hVar14, oVar2);
            l0.p.V(e1VarO14, hVar15, oVar2);
            if (oVar2.O) {
                l.c.r(i23, oVar2, i23, hVar);
            } else {
                l.c.r(i23, oVar2, i23, hVar);
            }
            l.c.v(oVar2, aVarH14, oVar2, 0, 2058660585);
            i2 i2Var7 = d7.f24060a;
            kg.f fVar17 = fVar2;
            x0.o oVar13 = oVar4;
            a7.b(title, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var7)).f24015i, oVar2, (i21 & 14) | 384, 0, 65530);
            oVar5 = oVar2;
            if (str3 != null) {
                str4 = str3;
                z12 = false;
                oVar5.W(-2057220238);
            } else {
                str4 = str3;
                z12 = false;
                oVar5.W(-2057220238);
            }
            oVar5.s(z12);
            l.c.w(oVar5, z12, true, z12, z12);
            we.c.c(oVar5, androidx.compose.foundation.layout.c.o(lVar, f16));
            fVar17.invoke(f0Var7, oVar5, Integer.valueOf(((i21 >> 12) & 112) | 6));
            oVar5.s(z12);
            com.google.android.recaptcha.internal.a.t(oVar5, true, z12, z12);
            str5 = str4;
            fVar3 = fVar17;
            oVar6 = oVar13;
            aVar4 = aVar3;
            z13 = z10;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g1(title, oVar6, str5, aVar4, z13, fVar3, i4, i10);
        }
    }

    public static final void j(final String str, final h1.f fVar, final long j, final long j10, x0.o oVar, t0.a aVar, l0.o oVar2, final int i4) throws Throwable {
        t0.a aVar2;
        final x0.o oVar3;
        l0.o oVar4 = oVar2;
        oVar4.X(-819850390);
        int i10 = i4 | (oVar4.g(str) ? 4 : 2) | (oVar4.g(fVar) ? 32 : 16) | 24576;
        if ((74899 & i10) == 74898 && oVar4.E()) {
            oVar4.Q();
            oVar3 = oVar;
            aVar2 = aVar;
        } else {
            x0.o oVarB = androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.f1153a, h0.a(20)), k.f28725b, d1.h0.f19312a);
            oVar4.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar4);
            oVar4.W(-1323940314);
            int i11 = oVar4.P;
            e1 e1VarO = oVar4.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarB);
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
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar4, i11, hVar3);
            }
            l.c.v(oVar4, aVarH, oVar4, 0, 2058660585);
            float f10 = 16;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarM = androidx.compose.foundation.layout.a.m(lVar, f10, f10, f10, 6);
            x0.f fVar2 = x0.b.F;
            oVar4.W(693286680);
            q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar2, oVar4);
            oVar4.W(-1323940314);
            int i12 = oVar4.P;
            e1 e1VarO2 = oVar4.o();
            t0.a aVarH2 = v0.h(oVarM);
            oVar4.Z();
            if (oVar4.O) {
                oVar4.n(iVar);
            } else {
                oVar4.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar4);
            l0.p.V(e1VarO2, hVar2, oVar4);
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar4, i12, hVar3);
            }
            l.c.v(oVar4, aVarH2, oVar4, 0, 2058660585);
            e(fVar, j, j10, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar4, (i10 >> 3) & 1022, 24);
            we.c.c(oVar4, androidx.compose.foundation.layout.c.o(lVar, 14));
            i2 i2Var = d7.f24060a;
            a2.b0 b0Var = ((c7) oVar4.l(i2Var)).f24013g;
            long j11 = ((c7) oVar4.l(i2Var)).f24012f.f61a.f127b;
            if (cf.g1.l(j11)) {
                throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
            }
            a7.b(str, null, k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, a2.b0.a(b0Var, 0L, cf.g1.m(m2.n.c(j11) * 0.86f, 1095216660480L & j11), null, null, 0L, 0L, null, 16777213), oVar2, (14 & i10) | 384, 0, 65530);
            oVar4 = oVar2;
            l.c.w(oVar4, false, true, false, false);
            aVar2 = aVar;
            aVar2.invoke(x.t.f35249a, oVar4, 54);
            oVar4.s(false);
            com.google.android.recaptcha.internal.a.t(oVar4, true, false, false);
            oVar3 = lVar;
        }
        i1 i1VarW = oVar4.w();
        if (i1VarW != null) {
            final t0.a aVar3 = aVar2;
            i1VarW.f26296d = new kg.e(str, fVar, j, j10, oVar3, aVar3, i4) { // from class: of.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28705a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h1.f f28706b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f28707c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f28708d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ x0.o f28709e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ t0.a f28710f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(200065);
                    l.j(this.f28705a, this.f28706b, this.f28707c, this.f28708d, this.f28709e, this.f28710f, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void k(final String text, final long j, final long j10, x0.o oVar, boolean z2, l0.o oVar2, final int i4) {
        final boolean z8;
        final x0.o oVar3;
        l0.o oVar4 = oVar2;
        kotlin.jvm.internal.m.f(text, "text");
        oVar4.X(1381532631);
        int i10 = i4 | (oVar4.g(text) ? 4 : 2) | (oVar4.f(j) ? 32 : 16) | (oVar4.f(j10) ? 256 : 128) | 27648;
        if ((i10 & 9363) == 9362 && oVar4.E()) {
            oVar4.Q();
            oVar3 = oVar;
            z8 = z2;
        } else {
            g0 g0Var = h0.f28704a;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarD = p0.d(lVar, g0Var);
            zb.d dVar = d1.h0.f19312a;
            float f10 = 5;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(oVarD, j10, dVar), 10, f10);
            x0.f fVar = x0.b.F;
            oVar4.W(693286680);
            q1.h0 h0VarA = a1.a(x.i.f35174a, fVar, oVar4);
            oVar4.W(-1323940314);
            int i11 = oVar4.P;
            e1 e1VarO = oVar4.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarK);
            oVar4.Z();
            if (oVar4.O) {
                oVar4.n(iVar);
            } else {
                oVar4.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar4);
            l0.p.V(e1VarO, s1.j.f31846e, oVar4);
            s1.h hVar = s1.j.f31848g;
            if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar4, i11, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar4), oVar4, 2058660585);
            oVar4.W(-2001348182);
            x.n.a(androidx.compose.foundation.a.b(p0.d(androidx.compose.foundation.layout.c.l(lVar, 7), g0Var), j, dVar), oVar4, 0);
            we.c.c(oVar4, androidx.compose.foundation.layout.c.o(lVar, f10));
            oVar4.s(false);
            a7.b(text, null, j, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar4.l(d7.f24060a)).f24020o, oVar2, (i10 & 14) | ((i10 << 3) & 896), 3072, 57338);
            oVar4 = oVar2;
            l.c.w(oVar4, false, true, false, false);
            z8 = true;
            oVar3 = lVar;
        }
        i1 i1VarW = oVar4.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(text, j, j10, oVar3, z8, i4) { // from class: of.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28699a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f28700b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f28701c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ x0.o f28702d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f28703e;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    l.k(this.f28699a, this.f28700b, this.f28701c, this.f28702d, this.f28703e, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }
}
