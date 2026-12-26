package f6;

import android.content.Context;
import androidx.room.p0;
import coil.compose.ContentPainterElement;
import kb.a2;
import l0.e1;
import l0.i1;
import q1.l0;
import s.f0;
import t1.n0;
import t1.n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f21636a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f21637b = new t();

    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:104:0x0165  */
    /* JADX WARN: Code duplicated, block: B:106:0x0182  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:92:0x0119  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136  */
    public static final void a(o oVar, String str, x0.o oVar2, kg.c cVar, x0.g gVar, q1.j jVar, l0.o oVar3, int i4, int i10) throws Throwable {
        String str2;
        x0.g gVar2;
        int i11;
        Object objM;
        q6.h hVar;
        Context context;
        boolean zG;
        Object objM2;
        p6.i iVar;
        boolean zG2;
        Object objM3;
        p6.i iVar2;
        oVar3.X(-421592773);
        int i12 = (oVar3.g(oVar) ? 4 : 2) | i4;
        if ((i4 & 112) == 0) {
            str2 = str;
            i12 |= oVar3.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i4 & 896) == 0) {
            i12 |= oVar3.g(oVar2) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i12 |= oVar3.i(cVar) ? 2048 : 1024;
        }
        if ((i4 & 57344) == 0) {
            i12 |= oVar3.i(null) ? 16384 : 8192;
        }
        if ((i4 & 458752) == 0) {
            gVar2 = gVar;
            i12 |= oVar3.g(gVar2) ? 131072 : 65536;
        } else {
            gVar2 = gVar;
        }
        if ((i4 & 3670016) == 0) {
            i12 |= oVar3.g(jVar) ? 1048576 : 524288;
        }
        if ((i4 & 29360128) == 0) {
            i12 |= oVar3.d(1.0f) ? 8388608 : 4194304;
        }
        if ((234881024 & i4) == 0) {
            i12 |= oVar3.g(null) ? 67108864 : 33554432;
        }
        if ((1879048192 & i4) == 0) {
            i12 |= oVar3.e(1) ? 536870912 : 268435456;
        }
        if ((i10 & 14) == 0) {
            i11 = i10 | (oVar3.h(true) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i12 & 1533916891) == 306783378 && (i11 & 11) == 2 && oVar3.E()) {
            oVar3.Q();
        } else {
            Object obj = oVar.f21638a;
            q6.e eVar = x.f21651b;
            oVar3.W(1677680258);
            boolean z2 = obj instanceof p6.i;
            Object obj2 = l0.k.f26310a;
            if (z2) {
                iVar = (p6.i) obj;
                if (iVar.f29700y.f29652a != null) {
                    oVar3.s(false);
                } else {
                    oVar3.W(-679565543);
                    if (kotlin.jvm.internal.m.a(jVar, q1.i.f30189d)) {
                        hVar = x.f21651b;
                    } else {
                        oVar3.W(-679565452);
                        objM = oVar3.M();
                        if (objM == obj2) {
                            objM = new q();
                            oVar3.i0(objM);
                        }
                        hVar = (q) objM;
                        oVar3.s(false);
                    }
                    oVar3.s(false);
                    if (z2) {
                        oVar3.W(-679565365);
                        oVar3.W(-679565358);
                        zG2 = oVar3.g(obj) | oVar3.g(hVar);
                        objM3 = oVar3.M();
                        if (zG2 || objM3 == obj2) {
                            p6.h hVarA = p6.i.a((p6.i) obj);
                            hVarA.f29672m = hVar;
                            hVarA.f29674o = null;
                            hVarA.f29675p = null;
                            hVarA.f29676q = null;
                            objM3 = hVarA.a();
                            oVar3.i0(objM3);
                        }
                        iVar = (p6.i) objM3;
                        com.google.android.recaptcha.internal.a.t(oVar3, false, false, false);
                    } else {
                        oVar3.W(-679565199);
                        context = (Context) oVar3.l(n0.f32617b);
                        oVar3.W(-679565153);
                        zG = oVar3.g(context) | oVar3.g(obj) | oVar3.g(hVar);
                        objM2 = oVar3.M();
                        if (zG || objM2 == obj2) {
                            p6.h hVar2 = new p6.h(context);
                            hVar2.f29663c = obj;
                            hVar2.f29672m = hVar;
                            hVar2.f29674o = null;
                            hVar2.f29675p = null;
                            hVar2.f29676q = null;
                            objM2 = hVar2.a();
                            oVar3.i0(objM2);
                        }
                        iVar = (p6.i) objM2;
                        com.google.android.recaptcha.internal.a.t(oVar3, false, false, false);
                    }
                }
            } else {
                oVar3.W(-679565543);
                if (kotlin.jvm.internal.m.a(jVar, q1.i.f30189d)) {
                    hVar = x.f21651b;
                } else {
                    oVar3.W(-679565452);
                    objM = oVar3.M();
                    if (objM == obj2) {
                        objM = new q();
                        oVar3.i0(objM);
                    }
                    hVar = (q) objM;
                    oVar3.s(false);
                }
                oVar3.s(false);
                if (z2) {
                    oVar3.W(-679565365);
                    oVar3.W(-679565358);
                    zG2 = oVar3.g(obj) | oVar3.g(hVar);
                    objM3 = oVar3.M();
                    if (zG2) {
                        p6.h hVarA2 = p6.i.a((p6.i) obj);
                        hVarA2.f29672m = hVar;
                        hVarA2.f29674o = null;
                        hVarA2.f29675p = null;
                        hVarA2.f29676q = null;
                        objM3 = hVarA2.a();
                        oVar3.i0(objM3);
                    } else {
                        p6.h hVarA3 = p6.i.a((p6.i) obj);
                        hVarA3.f29672m = hVar;
                        hVarA3.f29674o = null;
                        hVarA3.f29675p = null;
                        hVarA3.f29676q = null;
                        objM3 = hVarA3.a();
                        oVar3.i0(objM3);
                    }
                    iVar = (p6.i) objM3;
                    com.google.android.recaptcha.internal.a.t(oVar3, false, false, false);
                } else {
                    oVar3.W(-679565199);
                    context = (Context) oVar3.l(n0.f32617b);
                    oVar3.W(-679565153);
                    zG = oVar3.g(context) | oVar3.g(obj) | oVar3.g(hVar);
                    objM2 = oVar3.M();
                    if (zG) {
                        p6.h hVar3 = new p6.h(context);
                        hVar3.f29663c = obj;
                        hVar3.f29672m = hVar;
                        hVar3.f29674o = null;
                        hVar3.f29675p = null;
                        hVar3.f29676q = null;
                        objM2 = hVar3.a();
                        oVar3.i0(objM2);
                    } else {
                        p6.h hVar4 = new p6.h(context);
                        hVar4.f29663c = obj;
                        hVar4.f29672m = hVar;
                        hVar4.f29674o = null;
                        hVar4.f29675p = null;
                        hVar4.f29676q = null;
                        objM2 = hVar4.a();
                        oVar3.i0(objM2);
                    }
                    iVar = (p6.i) objM2;
                    com.google.android.recaptcha.internal.a.t(oVar3, false, false, false);
                }
            }
            e6.g gVar3 = oVar.f21640c;
            int i13 = i12 >> 6;
            int i14 = i13 & 57344;
            oVar3.W(1645646697);
            oVar3.W(952940650);
            oVar3.W(1087186730);
            if (iVar != null) {
                oVar3.s(false);
                iVar2 = iVar;
            } else {
                Context context2 = (Context) oVar3.l(n0.f32617b);
                oVar3.W(375474364);
                boolean zG3 = oVar3.g(context2) | oVar3.g(iVar);
                Object objM4 = oVar3.M();
                if (zG3 || objM4 == obj2) {
                    p6.h hVar5 = new p6.h(context2);
                    hVar5.f29663c = iVar;
                    objM4 = hVar5.a();
                    oVar3.i0(objM4);
                }
                iVar2 = (p6.i) objM4;
                oVar3.s(false);
                oVar3.s(false);
            }
            Object obj3 = iVar2.f29678b;
            if (obj3 instanceof p6.h) {
                throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            }
            if (obj3 instanceof d1.f) {
                d("ImageBitmap");
                throw null;
            }
            if (obj3 instanceof h1.f) {
                d("ImageVector");
                throw null;
            }
            if (obj3 instanceof g1.b) {
                d("Painter");
                throw null;
            }
            if (iVar2.f29679c != null) {
                throw new IllegalArgumentException("request.target must be null.");
            }
            oVar3.W(294038899);
            Object objM5 = oVar3.M();
            if (objM5 == obj2) {
                objM5 = new l(iVar2, gVar3);
                oVar3.i0(objM5);
            }
            l lVar = (l) objM5;
            oVar3.s(false);
            lVar.I = cVar;
            lVar.J = jVar;
            lVar.K = 1;
            lVar.L = ((Boolean) oVar3.l(n1.f32622a)).booleanValue();
            lVar.O.setValue(gVar3);
            lVar.N.setValue(iVar2);
            lVar.g();
            oVar3.s(false);
            oVar3.s(false);
            q6.h hVar6 = iVar.f29697v;
            c(hVar6 instanceof q ? oVar2.j((x0.o) hVar6) : oVar2, lVar, str2, gVar2, jVar, oVar3, ((i12 << 3) & 896) | (i13 & 7168) | i14 | (i13 & 458752) | (i13 & 3670016) | ((i11 << 21) & 29360128));
        }
        i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a(oVar, str, oVar2, cVar, gVar, jVar, i4, i10);
        }
    }

    public static final void b(Object obj, String str, x0.o oVar, l0.o oVar2, int i4, int i10) throws Throwable {
        l0 l0Var = q1.i.f30186a;
        oVar2.W(1451072229);
        b bVar = b.f21615c;
        x0.g gVar = x0.b.f35287d;
        if ((i10 & 64) != 0) {
            l0Var = q1.i.f30187b;
        }
        l0 l0Var2 = l0Var;
        t tVar = f21637b;
        e6.g gVar2 = (e6.g) oVar2.l(v.f21647a);
        e6.g gVar3 = gVar2;
        if (gVar2 == null) {
            Context context = (Context) oVar2.l(n0.f32617b);
            e6.i iVar = e6.a.f20721b;
            if (iVar == null) {
                synchronized (e6.a.f20720a) {
                    iVar = e6.a.f20721b;
                    if (iVar != null) {
                        gVar3 = iVar;
                    } else {
                        context.getApplicationContext();
                        e6.i iVarD = a2.d(context);
                        e6.a.f20721b = iVarD;
                        gVar3 = iVarD;
                    }
                }
            } else {
                gVar3 = iVar;
            }
        }
        int i11 = (i4 & 112) | 3592 | ((i4 << 3) & 29360128);
        oVar2.W(2032051394);
        a(new o(obj, tVar, gVar3), str, oVar, bVar, gVar, l0Var2, oVar2, (i11 & 112) | 384 | ((i11 >> 3) & 3670016), 0);
        oVar2.s(false);
        oVar2.s(false);
    }

    public static final void c(x0.o oVar, l lVar, String str, x0.g gVar, q1.j jVar, l0.o oVar2, int i4) {
        int i10;
        oVar2.X(777774312);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 112) == 0) {
            i10 |= oVar2.g(lVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i10 |= oVar2.g(str) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i10 |= oVar2.g(gVar) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i10 |= oVar2.g(jVar) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i10 |= oVar2.d(1.0f) ? 131072 : 65536;
        }
        if ((3670016 & i4) == 0) {
            i10 |= oVar2.g(null) ? 1048576 : 524288;
        }
        if ((29360128 & i4) == 0) {
            i10 |= oVar2.h(true) ? 8388608 : 4194304;
        }
        if ((i10 & 23967451) == 4793490 && oVar2.E()) {
            oVar2.Q();
        } else {
            q6.e eVar = x.f21651b;
            x0.o oVarJ = p0.e(str != null ? y1.l.a(oVar, false, new w(str, 0)) : oVar).j(new ContentPainterElement(lVar, gVar, jVar));
            oVar2.W(544976794);
            int i11 = oVar2.P;
            x0.o oVarC = x0.a.c(oVar2, oVarJ);
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            oVar2.W(1405779621);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(new d0.r(2, iVar));
            } else {
                oVar2.l0();
            }
            l0.p.V(c.f21617a, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            l0.p.V(oVarC, s1.j.f31845d, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d(oVar, lVar, str, gVar, jVar, i4, 0);
        }
    }

    public static void d(String str) {
        throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.l("Unsupported type: ", str, ". ", f0.o("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
