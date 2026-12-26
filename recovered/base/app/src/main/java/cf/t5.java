package cf;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Looper;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4894a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f4895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f4898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static h1.f f4899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static h1.f f4900g;

    /* JADX WARN: Code duplicated, block: B:102:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0132  */
    /* JADX WARN: Code duplicated, block: B:108:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0161  */
    /* JADX WARN: Code duplicated, block: B:120:0x0164  */
    /* JADX WARN: Code duplicated, block: B:121:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016a  */
    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:127:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0200  */
    /* JADX WARN: Code duplicated, block: B:137:0x0222  */
    /* JADX WARN: Code duplicated, block: B:141:0x026b A[LOOP:0: B:139:0x0267->B:141:0x026b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x028b  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:158:0x030b A[LOOP:1: B:156:0x0308->B:158:0x030b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x031c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0326 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0328  */
    /* JADX WARN: Code duplicated, block: B:166:0x032a  */
    /* JADX WARN: Code duplicated, block: B:169:0x034a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0352  */
    /* JADX WARN: Code duplicated, block: B:172:0x0356  */
    /* JADX WARN: Code duplicated, block: B:173:0x0360  */
    /* JADX WARN: Code duplicated, block: B:176:0x0367  */
    /* JADX WARN: Code duplicated, block: B:178:0x0370  */
    /* JADX WARN: Code duplicated, block: B:182:0x039a  */
    /* JADX WARN: Code duplicated, block: B:183:0x039d  */
    /* JADX WARN: Code duplicated, block: B:186:0x03c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:192:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:196:0x0402 A[LOOP:2: B:194:0x03ff->B:196:0x0402, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0414  */
    /* JADX WARN: Code duplicated, block: B:207:0x044a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x0450  */
    /* JADX WARN: Code duplicated, block: B:214:0x0479  */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean, int] */
    public static final void a(x0.o oVar, y.v vVar, x.t0 t0Var, boolean z2, boolean z8, v.n nVar, boolean z10, x0.c cVar, x.g gVar, x0.f fVar, x.e eVar, kg.c cVar2, l0.o oVar2, int i4, int i10, int i11) throws Throwable {
        int i12;
        x.g gVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        x0.c cVar3;
        x0.f fVar2;
        x.e eVar2;
        l0.t0 t0VarR;
        boolean zG;
        Object objM;
        l0.o0 o0Var;
        qg.l lVar;
        boolean zG2;
        Object objM2;
        y.d dVar;
        Object objM3;
        x.e eVar3;
        x.g gVar3;
        x0.c cVar4;
        Object[] objArr;
        int i19;
        boolean zG3;
        Object objM4;
        x0.c cVar5;
        boolean z11;
        x0.f fVar3;
        qg.l lVar2;
        y.v vVar2;
        v.r0 r0Var;
        v.r0 r0Var2;
        Object objM5;
        zg.d dVar2;
        Object[] objArr2;
        int i20;
        boolean zG4;
        Object objM6;
        boolean z12;
        f0.f fVar4;
        b1.e eVar4;
        y1.b bVar;
        ?? r11;
        x0.o oVar3;
        x0.o oVarJ;
        boolean zG5;
        Object objM7;
        y.e eVar5;
        n1.g gVar4;
        m2.l lVar3;
        Object[] objArr3;
        int i21;
        boolean zG6;
        v.r0 r0Var3;
        Object pVar;
        boolean z13;
        boolean z14;
        boolean z15;
        x0.c cVar6;
        x0.f fVar5;
        x.e eVar6;
        x.g gVar5;
        l0.i1 i1VarW;
        oVar2.X(620764179);
        int i22 = (i4 & 14) == 0 ? (oVar2.g(oVar) ? 4 : 2) | i4 : i4;
        if ((i4 & 112) == 0) {
            i22 |= oVar2.g(vVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i22 |= oVar2.g(t0Var) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i22 |= oVar2.h(z2) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i22 |= oVar2.h(z8) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i22 |= oVar2.g(nVar) ? 131072 : 65536;
        }
        if ((i4 & 3670016) == 0) {
            i22 |= oVar2.h(z10) ? 1048576 : 524288;
        }
        int i23 = i22 | 12582912;
        int i24 = i11 & 256;
        if (i24 == 0) {
            if ((234881024 & i4) == 0) {
                i23 |= oVar2.g(cVar) ? 67108864 : 33554432;
            }
            i12 = i11 & 512;
            if (i12 != 0) {
                i23 |= 805306368;
                gVar2 = gVar;
            } else {
                gVar2 = gVar;
                if ((i4 & 1879048192) == 0) {
                    if (oVar2.g(gVar2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i23 |= i13;
                }
            }
            i14 = i11 & 1024;
            if (i14 != 0) {
                i15 = i10 | 6;
            } else if ((i10 & 14) == 0) {
                if (oVar2.g(fVar)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i10 | i16;
            } else {
                i15 = i10;
            }
            i17 = i11 & 2048;
            if (i17 != 0) {
                if ((i10 & 112) == 0) {
                    if (oVar2.g(eVar)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                if ((i10 & 896) != 0) {
                    i15 |= oVar2.i(cVar2) ? 256 : 128;
                }
                int i25 = i15;
                if ((i23 & 1533916891) != 306783378 && (i25 & 731) == 146 && oVar2.E()) {
                    oVar2.Q();
                    cVar6 = cVar;
                    fVar5 = fVar;
                    eVar6 = eVar;
                    gVar5 = gVar2;
                } else {
                    if (i24 != 0) {
                        cVar3 = null;
                    } else {
                        cVar3 = cVar;
                    }
                    if (i12 != 0) {
                        gVar2 = null;
                    }
                    if (i14 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i17 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    oVar2.W(-343736148);
                    t0VarR = l0.p.R(cVar2, oVar2);
                    oVar2.W(1157296644);
                    zG = oVar2.g(vVar);
                    objM = oVar2.M();
                    o0Var = l0.k.f26310a;
                    if (zG || objM == o0Var) {
                        y.c cVar7 = new y.c();
                        cVar7.f36277a = l0.p.K(Integer.MAX_VALUE);
                        cVar7.f36278b = l0.p.K(Integer.MAX_VALUE);
                        l0.o0 o0Var2 = l0.o0.f26391d;
                        d0.o oVar4 = new d0.o(t0VarR, 3);
                        ze.f fVar6 = l0.c2.f26244a;
                        objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar4, o0Var2), vVar, cVar7), o0Var2), "value", "getValue()Ljava/lang/Object;");
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    lVar = (qg.l) objM;
                    oVar2.s(false);
                    oVar2.W(596174919);
                    Boolean boolValueOf = Boolean.valueOf(z8);
                    oVar2.W(511388516);
                    zG2 = oVar2.g(boolValueOf) | oVar2.g(vVar);
                    objM2 = oVar2.M();
                    if (zG2 || objM2 == o0Var) {
                        objM2 = new y.d(vVar, z8);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    dVar = (y.d) objM2;
                    oVar2.s(false);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM3 = oVar2.M();
                    if (objM3 == o0Var) {
                        objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    zg.d dVar3 = ((l0.w) objM3).f26446a;
                    oVar2.s(false);
                    vVar.f36376y = dVar3;
                    oVar2.W(183156450);
                    eVar3 = eVar2;
                    gVar3 = gVar2;
                    cVar4 = cVar3;
                    objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
                    oVar2.W(-568225417);
                    zG3 = false;
                    for (i19 = 0; i19 < 8; i19++) {
                        zG3 |= oVar2.g(objArr[i19]);
                    }
                    objM4 = oVar2.M();
                    if (!zG3 || objM4 == o0Var) {
                        x0.f fVar7 = fVar2;
                        cVar5 = cVar4;
                        objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar7);
                        z11 = z2;
                        fVar3 = fVar7;
                        lVar2 = lVar;
                        vVar2 = vVar;
                        oVar2.i0(objM4);
                    } else {
                        z11 = z2;
                        cVar5 = cVar4;
                        fVar3 = fVar2;
                        vVar2 = vVar;
                        lVar2 = lVar;
                    }
                    oVar2.s(false);
                    kg.e eVar7 = (kg.e) objM4;
                    oVar2.s(false);
                    u.e1 e1VarM = v.i0.m(oVar2);
                    r0Var = v.r0.f33811a;
                    if (z8) {
                        r0Var2 = r0Var;
                    } else {
                        r0Var2 = v.r0.f33812b;
                    }
                    x0.o oVarJ2 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
                    oVar2.W(1070136913);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM5 = oVar2.M();
                    if (objM5 == o0Var) {
                        objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    dVar2 = ((l0.w) objM5).f26446a;
                    oVar2.s(false);
                    objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
                    oVar2.W(-568225417);
                    zG4 = false;
                    for (i20 = 0; i20 < 4; i20++) {
                        zG4 |= oVar2.g(objArr2[i20]);
                    }
                    objM6 = oVar2.M();
                    if (!zG4 || objM6 == o0Var) {
                        if (r0Var2 == r0Var) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        f0.z0 z0Var = new f0.z0(4, lVar2);
                        y1.h hVar = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                        if (z10) {
                            fVar4 = new f0.f(z12, dVar2, dVar);
                        } else {
                            fVar4 = null;
                        }
                        if (z10) {
                            eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                        } else {
                            eVar4 = null;
                        }
                        if (dVar.f36280b) {
                            bVar = new y1.b(-1, 1);
                        } else {
                            bVar = new y1.b(1, -1);
                        }
                        r11 = 0;
                        objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var, z12, hVar, fVar4, eVar4, bVar));
                        oVar2.i0(objM6);
                    } else {
                        r11 = 0;
                    }
                    oVar2.s(r11);
                    x0.o oVarJ3 = oVarJ2.j((x0.o) objM6);
                    oVar2.s(r11);
                    if (r0Var2 == r0Var) {
                        oVar3 = u.w.f33177c;
                    } else {
                        oVar3 = u.w.f33176b;
                    }
                    oVarJ = oVarJ3.j(oVar3);
                    oVar2.W(-1877443446);
                    Integer numValueOf = Integer.valueOf((int) r11);
                    oVar2.W(511388516);
                    zG5 = oVar2.g(numValueOf) | oVar2.g(vVar2);
                    objM7 = oVar2.M();
                    if (zG5 || objM7 == o0Var) {
                        objM7 = new y.e(vVar2);
                        oVar2.i0(objM7);
                    }
                    oVar2.s(false);
                    eVar5 = (y.e) objM7;
                    oVar2.s(false);
                    gVar4 = vVar2.f36369r;
                    lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
                    oVar2.W(1331498025);
                    if (z10) {
                        objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                        oVar2.W(-568225417);
                        zG6 = false;
                        for (i21 = 0; i21 < 5; i21++) {
                            zG6 |= oVar2.g(objArr3[i21]);
                        }
                        Object objM8 = oVar2.M();
                        if (!zG6 || objM8 == o0Var) {
                            r0Var3 = r0Var;
                            pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                            oVar2.i0(pVar);
                        } else {
                            pVar = objM8;
                            r0Var3 = r0Var;
                        }
                        z13 = false;
                        oVar2.s(false);
                        oVarJ = oVarJ.j((x0.o) pVar);
                    } else {
                        r0Var3 = r0Var;
                        r0Var2 = r0Var2;
                        z13 = false;
                    }
                    oVar2.s(z13);
                    x0.o oVarJ4 = oVarJ.j(e1VarM.a());
                    z14 = !z2;
                    if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b || r0Var2 == r0Var3) {
                        z15 = z14;
                    } else {
                        z15 = z2;
                    }
                    y.v vVar3 = vVar2;
                    hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ4, vVar3, r0Var2, e1VarM, z10, z15, nVar, vVar2.f36358f), vVar3.f36375x, eVar7, oVar2, 0);
                    cVar6 = cVar5;
                    fVar5 = fVar3;
                    eVar6 = eVar3;
                    gVar5 = gVar3;
                }
                i1VarW = oVar2.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new y.m(oVar, vVar, t0Var, z2, z8, nVar, z10, cVar6, gVar5, fVar5, eVar6, cVar2, i4, i10, i11);
                }
            }
            i15 |= 48;
            if ((i10 & 896) != 0) {
                i15 |= oVar2.i(cVar2) ? 256 : 128;
            }
            int i26 = i15;
            if ((i23 & 1533916891) != 306783378) {
                if (i24 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                if (i12 != 0) {
                    gVar2 = null;
                }
                if (i14 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i17 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                oVar2.W(-343736148);
                t0VarR = l0.p.R(cVar2, oVar2);
                oVar2.W(1157296644);
                zG = oVar2.g(vVar);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    y.c cVar8 = new y.c();
                    cVar8.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar8.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var3 = l0.o0.f26391d;
                    d0.o oVar5 = new d0.o(t0VarR, 3);
                    ze.f fVar8 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar5, o0Var3), vVar, cVar8), o0Var3), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                } else {
                    y.c cVar9 = new y.c();
                    cVar9.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar9.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var4 = l0.o0.f26391d;
                    d0.o oVar6 = new d0.o(t0VarR, 3);
                    ze.f fVar9 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar6, o0Var4), vVar, cVar9), o0Var4), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                lVar = (qg.l) objM;
                oVar2.s(false);
                oVar2.W(596174919);
                Boolean boolValueOf2 = Boolean.valueOf(z8);
                oVar2.W(511388516);
                zG2 = oVar2.g(boolValueOf2) | oVar2.g(vVar);
                objM2 = oVar2.M();
                if (zG2) {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                dVar = (y.d) objM2;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM3 = oVar2.M();
                if (objM3 == o0Var) {
                    objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar4 = ((l0.w) objM3).f26446a;
                oVar2.s(false);
                vVar.f36376y = dVar4;
                oVar2.W(183156450);
                eVar3 = eVar2;
                gVar3 = gVar2;
                cVar4 = cVar3;
                objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
                oVar2.W(-568225417);
                zG3 = false;
                while (i19 < 8) {
                    zG3 |= oVar2.g(objArr[i19]);
                }
                objM4 = oVar2.M();
                if (zG3) {
                    x0.f fVar10 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar10);
                    z11 = z2;
                    fVar3 = fVar10;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                } else {
                    x0.f fVar11 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar11);
                    z11 = z2;
                    fVar3 = fVar11;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                kg.e eVar8 = (kg.e) objM4;
                oVar2.s(false);
                u.e1 e1VarM2 = v.i0.m(oVar2);
                r0Var = v.r0.f33811a;
                if (z8) {
                    r0Var2 = r0Var;
                } else {
                    r0Var2 = v.r0.f33812b;
                }
                x0.o oVarJ5 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
                oVar2.W(1070136913);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var) {
                    objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar2 = ((l0.w) objM5).f26446a;
                oVar2.s(false);
                objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
                oVar2.W(-568225417);
                zG4 = false;
                while (i20 < 4) {
                    zG4 |= oVar2.g(objArr2[i20]);
                }
                objM6 = oVar2.M();
                if (zG4) {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var2 = new f0.z0(4, lVar2);
                    y1.h hVar2 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var2, z12, hVar2, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                } else {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var3 = new f0.z0(4, lVar2);
                    y1.h hVar3 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var3, z12, hVar3, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                }
                oVar2.s(r11);
                x0.o oVarJ6 = oVarJ5.j((x0.o) objM6);
                oVar2.s(r11);
                if (r0Var2 == r0Var) {
                    oVar3 = u.w.f33177c;
                } else {
                    oVar3 = u.w.f33176b;
                }
                oVarJ = oVarJ6.j(oVar3);
                oVar2.W(-1877443446);
                Integer numValueOf2 = Integer.valueOf((int) r11);
                oVar2.W(511388516);
                zG5 = oVar2.g(numValueOf2) | oVar2.g(vVar2);
                objM7 = oVar2.M();
                if (zG5) {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                } else {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                eVar5 = (y.e) objM7;
                oVar2.s(false);
                gVar4 = vVar2.f36369r;
                lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
                oVar2.W(1331498025);
                if (z10) {
                    r0Var3 = r0Var;
                    r0Var2 = r0Var2;
                    z13 = false;
                } else {
                    objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                    oVar2.W(-568225417);
                    zG6 = false;
                    while (i21 < 5) {
                        zG6 |= oVar2.g(objArr3[i21]);
                    }
                    Object objM9 = oVar2.M();
                    if (zG6) {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    } else {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    }
                    z13 = false;
                    oVar2.s(false);
                    oVarJ = oVarJ.j((x0.o) pVar);
                }
                oVar2.s(z13);
                x0.o oVarJ7 = oVarJ.j(e1VarM2.a());
                z14 = !z2;
                if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                    z15 = z14;
                } else {
                    z15 = z14;
                }
                y.v vVar4 = vVar2;
                hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ7, vVar4, r0Var2, e1VarM2, z10, z15, nVar, vVar2.f36358f), vVar4.f36375x, eVar8, oVar2, 0);
                cVar6 = cVar5;
                fVar5 = fVar3;
                eVar6 = eVar3;
                gVar5 = gVar3;
            } else {
                if (i24 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                if (i12 != 0) {
                    gVar2 = null;
                }
                if (i14 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i17 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                oVar2.W(-343736148);
                t0VarR = l0.p.R(cVar2, oVar2);
                oVar2.W(1157296644);
                zG = oVar2.g(vVar);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    y.c cVar10 = new y.c();
                    cVar10.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar10.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var5 = l0.o0.f26391d;
                    d0.o oVar7 = new d0.o(t0VarR, 3);
                    ze.f fVar12 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar7, o0Var5), vVar, cVar10), o0Var5), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                } else {
                    y.c cVar11 = new y.c();
                    cVar11.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar11.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var6 = l0.o0.f26391d;
                    d0.o oVar8 = new d0.o(t0VarR, 3);
                    ze.f fVar13 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar8, o0Var6), vVar, cVar11), o0Var6), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                lVar = (qg.l) objM;
                oVar2.s(false);
                oVar2.W(596174919);
                Boolean boolValueOf3 = Boolean.valueOf(z8);
                oVar2.W(511388516);
                zG2 = oVar2.g(boolValueOf3) | oVar2.g(vVar);
                objM2 = oVar2.M();
                if (zG2) {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                dVar = (y.d) objM2;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM3 = oVar2.M();
                if (objM3 == o0Var) {
                    objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar5 = ((l0.w) objM3).f26446a;
                oVar2.s(false);
                vVar.f36376y = dVar5;
                oVar2.W(183156450);
                eVar3 = eVar2;
                gVar3 = gVar2;
                cVar4 = cVar3;
                objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
                oVar2.W(-568225417);
                zG3 = false;
                while (i19 < 8) {
                    zG3 |= oVar2.g(objArr[i19]);
                }
                objM4 = oVar2.M();
                if (zG3) {
                    x0.f fVar14 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar14);
                    z11 = z2;
                    fVar3 = fVar14;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                } else {
                    x0.f fVar15 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar15);
                    z11 = z2;
                    fVar3 = fVar15;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                kg.e eVar9 = (kg.e) objM4;
                oVar2.s(false);
                u.e1 e1VarM3 = v.i0.m(oVar2);
                r0Var = v.r0.f33811a;
                if (z8) {
                    r0Var2 = r0Var;
                } else {
                    r0Var2 = v.r0.f33812b;
                }
                x0.o oVarJ8 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
                oVar2.W(1070136913);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var) {
                    objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar2 = ((l0.w) objM5).f26446a;
                oVar2.s(false);
                objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
                oVar2.W(-568225417);
                zG4 = false;
                while (i20 < 4) {
                    zG4 |= oVar2.g(objArr2[i20]);
                }
                objM6 = oVar2.M();
                if (zG4) {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var4 = new f0.z0(4, lVar2);
                    y1.h hVar4 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var4, z12, hVar4, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                } else {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var5 = new f0.z0(4, lVar2);
                    y1.h hVar5 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var5, z12, hVar5, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                }
                oVar2.s(r11);
                x0.o oVarJ9 = oVarJ8.j((x0.o) objM6);
                oVar2.s(r11);
                if (r0Var2 == r0Var) {
                    oVar3 = u.w.f33177c;
                } else {
                    oVar3 = u.w.f33176b;
                }
                oVarJ = oVarJ9.j(oVar3);
                oVar2.W(-1877443446);
                Integer numValueOf3 = Integer.valueOf((int) r11);
                oVar2.W(511388516);
                zG5 = oVar2.g(numValueOf3) | oVar2.g(vVar2);
                objM7 = oVar2.M();
                if (zG5) {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                } else {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                eVar5 = (y.e) objM7;
                oVar2.s(false);
                gVar4 = vVar2.f36369r;
                lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
                oVar2.W(1331498025);
                if (z10) {
                    r0Var3 = r0Var;
                    r0Var2 = r0Var2;
                    z13 = false;
                } else {
                    objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                    oVar2.W(-568225417);
                    zG6 = false;
                    while (i21 < 5) {
                        zG6 |= oVar2.g(objArr3[i21]);
                    }
                    Object objM10 = oVar2.M();
                    if (zG6) {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    } else {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    }
                    z13 = false;
                    oVar2.s(false);
                    oVarJ = oVarJ.j((x0.o) pVar);
                }
                oVar2.s(z13);
                x0.o oVarJ10 = oVarJ.j(e1VarM3.a());
                z14 = !z2;
                if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                    z15 = z14;
                } else {
                    z15 = z14;
                }
                y.v vVar5 = vVar2;
                hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ10, vVar5, r0Var2, e1VarM3, z10, z15, nVar, vVar2.f36358f), vVar5.f36375x, eVar9, oVar2, 0);
                cVar6 = cVar5;
                fVar5 = fVar3;
                eVar6 = eVar3;
                gVar5 = gVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y.m(oVar, vVar, t0Var, z2, z8, nVar, z10, cVar6, gVar5, fVar5, eVar6, cVar2, i4, i10, i11);
            }
        }
        i23 = i22 | 113246208;
        i12 = i11 & 512;
        if (i12 != 0) {
            i23 |= 805306368;
            gVar2 = gVar;
        } else {
            gVar2 = gVar;
            if ((i4 & 1879048192) == 0) {
                if (oVar2.g(gVar2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i23 |= i13;
            }
        }
        i14 = i11 & 1024;
        if (i14 != 0) {
            i15 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            if (oVar2.g(fVar)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i10 | i16;
        } else {
            i15 = i10;
        }
        i17 = i11 & 2048;
        if (i17 != 0) {
            if ((i10 & 112) == 0) {
                if (oVar2.g(eVar)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            if ((i10 & 896) != 0) {
                i15 |= oVar2.i(cVar2) ? 256 : 128;
            }
            int i27 = i15;
            if ((i23 & 1533916891) != 306783378) {
                if (i24 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                if (i12 != 0) {
                    gVar2 = null;
                }
                if (i14 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i17 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                oVar2.W(-343736148);
                t0VarR = l0.p.R(cVar2, oVar2);
                oVar2.W(1157296644);
                zG = oVar2.g(vVar);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    y.c cVar12 = new y.c();
                    cVar12.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar12.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var7 = l0.o0.f26391d;
                    d0.o oVar9 = new d0.o(t0VarR, 3);
                    ze.f fVar16 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar9, o0Var7), vVar, cVar12), o0Var7), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                } else {
                    y.c cVar13 = new y.c();
                    cVar13.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar13.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var8 = l0.o0.f26391d;
                    d0.o oVar10 = new d0.o(t0VarR, 3);
                    ze.f fVar17 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar10, o0Var8), vVar, cVar13), o0Var8), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                lVar = (qg.l) objM;
                oVar2.s(false);
                oVar2.W(596174919);
                Boolean boolValueOf4 = Boolean.valueOf(z8);
                oVar2.W(511388516);
                zG2 = oVar2.g(boolValueOf4) | oVar2.g(vVar);
                objM2 = oVar2.M();
                if (zG2) {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                dVar = (y.d) objM2;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM3 = oVar2.M();
                if (objM3 == o0Var) {
                    objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar6 = ((l0.w) objM3).f26446a;
                oVar2.s(false);
                vVar.f36376y = dVar6;
                oVar2.W(183156450);
                eVar3 = eVar2;
                gVar3 = gVar2;
                cVar4 = cVar3;
                objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
                oVar2.W(-568225417);
                zG3 = false;
                while (i19 < 8) {
                    zG3 |= oVar2.g(objArr[i19]);
                }
                objM4 = oVar2.M();
                if (zG3) {
                    x0.f fVar18 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar18);
                    z11 = z2;
                    fVar3 = fVar18;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                } else {
                    x0.f fVar19 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar19);
                    z11 = z2;
                    fVar3 = fVar19;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                kg.e eVar10 = (kg.e) objM4;
                oVar2.s(false);
                u.e1 e1VarM4 = v.i0.m(oVar2);
                r0Var = v.r0.f33811a;
                if (z8) {
                    r0Var2 = r0Var;
                } else {
                    r0Var2 = v.r0.f33812b;
                }
                x0.o oVarJ11 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
                oVar2.W(1070136913);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var) {
                    objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar2 = ((l0.w) objM5).f26446a;
                oVar2.s(false);
                objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
                oVar2.W(-568225417);
                zG4 = false;
                while (i20 < 4) {
                    zG4 |= oVar2.g(objArr2[i20]);
                }
                objM6 = oVar2.M();
                if (zG4) {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var6 = new f0.z0(4, lVar2);
                    y1.h hVar6 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var6, z12, hVar6, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                } else {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var7 = new f0.z0(4, lVar2);
                    y1.h hVar7 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var7, z12, hVar7, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                }
                oVar2.s(r11);
                x0.o oVarJ12 = oVarJ11.j((x0.o) objM6);
                oVar2.s(r11);
                if (r0Var2 == r0Var) {
                    oVar3 = u.w.f33177c;
                } else {
                    oVar3 = u.w.f33176b;
                }
                oVarJ = oVarJ12.j(oVar3);
                oVar2.W(-1877443446);
                Integer numValueOf4 = Integer.valueOf((int) r11);
                oVar2.W(511388516);
                zG5 = oVar2.g(numValueOf4) | oVar2.g(vVar2);
                objM7 = oVar2.M();
                if (zG5) {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                } else {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                eVar5 = (y.e) objM7;
                oVar2.s(false);
                gVar4 = vVar2.f36369r;
                lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
                oVar2.W(1331498025);
                if (z10) {
                    r0Var3 = r0Var;
                    r0Var2 = r0Var2;
                    z13 = false;
                } else {
                    objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                    oVar2.W(-568225417);
                    zG6 = false;
                    while (i21 < 5) {
                        zG6 |= oVar2.g(objArr3[i21]);
                    }
                    Object objM11 = oVar2.M();
                    if (zG6) {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    } else {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    }
                    z13 = false;
                    oVar2.s(false);
                    oVarJ = oVarJ.j((x0.o) pVar);
                }
                oVar2.s(z13);
                x0.o oVarJ13 = oVarJ.j(e1VarM4.a());
                z14 = !z2;
                if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                    z15 = z14;
                } else {
                    z15 = z14;
                }
                y.v vVar6 = vVar2;
                hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ13, vVar6, r0Var2, e1VarM4, z10, z15, nVar, vVar2.f36358f), vVar6.f36375x, eVar10, oVar2, 0);
                cVar6 = cVar5;
                fVar5 = fVar3;
                eVar6 = eVar3;
                gVar5 = gVar3;
            } else {
                if (i24 != 0) {
                    cVar3 = null;
                } else {
                    cVar3 = cVar;
                }
                if (i12 != 0) {
                    gVar2 = null;
                }
                if (i14 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i17 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                oVar2.W(-343736148);
                t0VarR = l0.p.R(cVar2, oVar2);
                oVar2.W(1157296644);
                zG = oVar2.g(vVar);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    y.c cVar14 = new y.c();
                    cVar14.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar14.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var9 = l0.o0.f26391d;
                    d0.o oVar11 = new d0.o(t0VarR, 3);
                    ze.f fVar110 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar11, o0Var9), vVar, cVar14), o0Var9), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                } else {
                    y.c cVar15 = new y.c();
                    cVar15.f36277a = l0.p.K(Integer.MAX_VALUE);
                    cVar15.f36278b = l0.p.K(Integer.MAX_VALUE);
                    l0.o0 o0Var10 = l0.o0.f26391d;
                    d0.o oVar12 = new d0.o(t0VarR, 3);
                    ze.f fVar111 = l0.c2.f26244a;
                    objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar12, o0Var10), vVar, cVar15), o0Var10), "value", "getValue()Ljava/lang/Object;");
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                lVar = (qg.l) objM;
                oVar2.s(false);
                oVar2.W(596174919);
                Boolean boolValueOf5 = Boolean.valueOf(z8);
                oVar2.W(511388516);
                zG2 = oVar2.g(boolValueOf5) | oVar2.g(vVar);
                objM2 = oVar2.M();
                if (zG2) {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                } else {
                    objM2 = new y.d(vVar, z8);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                dVar = (y.d) objM2;
                oVar2.s(false);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM3 = oVar2.M();
                if (objM3 == o0Var) {
                    objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar7 = ((l0.w) objM3).f26446a;
                oVar2.s(false);
                vVar.f36376y = dVar7;
                oVar2.W(183156450);
                eVar3 = eVar2;
                gVar3 = gVar2;
                cVar4 = cVar3;
                objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
                oVar2.W(-568225417);
                zG3 = false;
                while (i19 < 8) {
                    zG3 |= oVar2.g(objArr[i19]);
                }
                objM4 = oVar2.M();
                if (zG3) {
                    x0.f fVar112 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar112);
                    z11 = z2;
                    fVar3 = fVar112;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                } else {
                    x0.f fVar113 = fVar2;
                    cVar5 = cVar4;
                    objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar113);
                    z11 = z2;
                    fVar3 = fVar113;
                    lVar2 = lVar;
                    vVar2 = vVar;
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                kg.e eVar11 = (kg.e) objM4;
                oVar2.s(false);
                u.e1 e1VarM5 = v.i0.m(oVar2);
                r0Var = v.r0.f33811a;
                if (z8) {
                    r0Var2 = r0Var;
                } else {
                    r0Var2 = v.r0.f33812b;
                }
                x0.o oVarJ14 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
                oVar2.W(1070136913);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var) {
                    objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                dVar2 = ((l0.w) objM5).f26446a;
                oVar2.s(false);
                objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
                oVar2.W(-568225417);
                zG4 = false;
                while (i20 < 4) {
                    zG4 |= oVar2.g(objArr2[i20]);
                }
                objM6 = oVar2.M();
                if (zG4) {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var8 = new f0.z0(4, lVar2);
                    y1.h hVar8 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var8, z12, hVar8, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                } else {
                    if (r0Var2 == r0Var) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    f0.z0 z0Var9 = new f0.z0(4, lVar2);
                    y1.h hVar9 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                    if (z10) {
                        fVar4 = new f0.f(z12, dVar2, dVar);
                    } else {
                        fVar4 = null;
                    }
                    if (z10) {
                        eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                    } else {
                        eVar4 = null;
                    }
                    if (dVar.f36280b) {
                        bVar = new y1.b(-1, 1);
                    } else {
                        bVar = new y1.b(1, -1);
                    }
                    r11 = 0;
                    objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var9, z12, hVar9, fVar4, eVar4, bVar));
                    oVar2.i0(objM6);
                }
                oVar2.s(r11);
                x0.o oVarJ15 = oVarJ14.j((x0.o) objM6);
                oVar2.s(r11);
                if (r0Var2 == r0Var) {
                    oVar3 = u.w.f33177c;
                } else {
                    oVar3 = u.w.f33176b;
                }
                oVarJ = oVarJ15.j(oVar3);
                oVar2.W(-1877443446);
                Integer numValueOf5 = Integer.valueOf((int) r11);
                oVar2.W(511388516);
                zG5 = oVar2.g(numValueOf5) | oVar2.g(vVar2);
                objM7 = oVar2.M();
                if (zG5) {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                } else {
                    objM7 = new y.e(vVar2);
                    oVar2.i0(objM7);
                }
                oVar2.s(false);
                eVar5 = (y.e) objM7;
                oVar2.s(false);
                gVar4 = vVar2.f36369r;
                lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
                oVar2.W(1331498025);
                if (z10) {
                    r0Var3 = r0Var;
                    r0Var2 = r0Var2;
                    z13 = false;
                } else {
                    objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                    oVar2.W(-568225417);
                    zG6 = false;
                    while (i21 < 5) {
                        zG6 |= oVar2.g(objArr3[i21]);
                    }
                    Object objM12 = oVar2.M();
                    if (zG6) {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    } else {
                        r0Var3 = r0Var;
                        pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                        oVar2.i0(pVar);
                    }
                    z13 = false;
                    oVar2.s(false);
                    oVarJ = oVarJ.j((x0.o) pVar);
                }
                oVar2.s(z13);
                x0.o oVarJ16 = oVarJ.j(e1VarM5.a());
                z14 = !z2;
                if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                    z15 = z14;
                } else {
                    z15 = z14;
                }
                y.v vVar7 = vVar2;
                hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ16, vVar7, r0Var2, e1VarM5, z10, z15, nVar, vVar2.f36358f), vVar7.f36375x, eVar11, oVar2, 0);
                cVar6 = cVar5;
                fVar5 = fVar3;
                eVar6 = eVar3;
                gVar5 = gVar3;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new y.m(oVar, vVar, t0Var, z2, z8, nVar, z10, cVar6, gVar5, fVar5, eVar6, cVar2, i4, i10, i11);
            }
        }
        i15 |= 48;
        if ((i10 & 896) != 0) {
            i15 |= oVar2.i(cVar2) ? 256 : 128;
        }
        int i28 = i15;
        if ((i23 & 1533916891) != 306783378) {
            if (i24 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar;
            }
            if (i12 != 0) {
                gVar2 = null;
            }
            if (i14 != 0) {
                fVar2 = null;
            } else {
                fVar2 = fVar;
            }
            if (i17 != 0) {
                eVar2 = null;
            } else {
                eVar2 = eVar;
            }
            oVar2.W(-343736148);
            t0VarR = l0.p.R(cVar2, oVar2);
            oVar2.W(1157296644);
            zG = oVar2.g(vVar);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (zG) {
                y.c cVar16 = new y.c();
                cVar16.f36277a = l0.p.K(Integer.MAX_VALUE);
                cVar16.f36278b = l0.p.K(Integer.MAX_VALUE);
                l0.o0 o0Var11 = l0.o0.f26391d;
                d0.o oVar13 = new d0.o(t0VarR, 3);
                ze.f fVar114 = l0.c2.f26244a;
                objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar13, o0Var11), vVar, cVar16), o0Var11), "value", "getValue()Ljava/lang/Object;");
                oVar2.i0(objM);
            } else {
                y.c cVar17 = new y.c();
                cVar17.f36277a = l0.p.K(Integer.MAX_VALUE);
                cVar17.f36278b = l0.p.K(Integer.MAX_VALUE);
                l0.o0 o0Var12 = l0.o0.f26391d;
                d0.o oVar14 = new d0.o(t0VarR, 3);
                ze.f fVar115 = l0.c2.f26244a;
                objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar14, o0Var12), vVar, cVar17), o0Var12), "value", "getValue()Ljava/lang/Object;");
                oVar2.i0(objM);
            }
            oVar2.s(false);
            lVar = (qg.l) objM;
            oVar2.s(false);
            oVar2.W(596174919);
            Boolean boolValueOf6 = Boolean.valueOf(z8);
            oVar2.W(511388516);
            zG2 = oVar2.g(boolValueOf6) | oVar2.g(vVar);
            objM2 = oVar2.M();
            if (zG2) {
                objM2 = new y.d(vVar, z8);
                oVar2.i0(objM2);
            } else {
                objM2 = new y.d(vVar, z8);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            dVar = (y.d) objM2;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM3 = oVar2.M();
            if (objM3 == o0Var) {
                objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar8 = ((l0.w) objM3).f26446a;
            oVar2.s(false);
            vVar.f36376y = dVar8;
            oVar2.W(183156450);
            eVar3 = eVar2;
            gVar3 = gVar2;
            cVar4 = cVar3;
            objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
            oVar2.W(-568225417);
            zG3 = false;
            while (i19 < 8) {
                zG3 |= oVar2.g(objArr[i19]);
            }
            objM4 = oVar2.M();
            if (zG3) {
                x0.f fVar116 = fVar2;
                cVar5 = cVar4;
                objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar116);
                z11 = z2;
                fVar3 = fVar116;
                lVar2 = lVar;
                vVar2 = vVar;
                oVar2.i0(objM4);
            } else {
                x0.f fVar117 = fVar2;
                cVar5 = cVar4;
                objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar117);
                z11 = z2;
                fVar3 = fVar117;
                lVar2 = lVar;
                vVar2 = vVar;
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            kg.e eVar12 = (kg.e) objM4;
            oVar2.s(false);
            u.e1 e1VarM6 = v.i0.m(oVar2);
            r0Var = v.r0.f33811a;
            if (z8) {
                r0Var2 = r0Var;
            } else {
                r0Var2 = v.r0.f33812b;
            }
            x0.o oVarJ17 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
            oVar2.W(1070136913);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM5 = oVar2.M();
            if (objM5 == o0Var) {
                objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            dVar2 = ((l0.w) objM5).f26446a;
            oVar2.s(false);
            objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
            oVar2.W(-568225417);
            zG4 = false;
            while (i20 < 4) {
                zG4 |= oVar2.g(objArr2[i20]);
            }
            objM6 = oVar2.M();
            if (zG4) {
                if (r0Var2 == r0Var) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                f0.z0 z0Var10 = new f0.z0(4, lVar2);
                y1.h hVar10 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                if (z10) {
                    fVar4 = new f0.f(z12, dVar2, dVar);
                } else {
                    fVar4 = null;
                }
                if (z10) {
                    eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                } else {
                    eVar4 = null;
                }
                if (dVar.f36280b) {
                    bVar = new y1.b(-1, 1);
                } else {
                    bVar = new y1.b(1, -1);
                }
                r11 = 0;
                objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var10, z12, hVar10, fVar4, eVar4, bVar));
                oVar2.i0(objM6);
            } else {
                if (r0Var2 == r0Var) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                f0.z0 z0Var11 = new f0.z0(4, lVar2);
                y1.h hVar11 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                if (z10) {
                    fVar4 = new f0.f(z12, dVar2, dVar);
                } else {
                    fVar4 = null;
                }
                if (z10) {
                    eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                } else {
                    eVar4 = null;
                }
                if (dVar.f36280b) {
                    bVar = new y1.b(-1, 1);
                } else {
                    bVar = new y1.b(1, -1);
                }
                r11 = 0;
                objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var11, z12, hVar11, fVar4, eVar4, bVar));
                oVar2.i0(objM6);
            }
            oVar2.s(r11);
            x0.o oVarJ18 = oVarJ17.j((x0.o) objM6);
            oVar2.s(r11);
            if (r0Var2 == r0Var) {
                oVar3 = u.w.f33177c;
            } else {
                oVar3 = u.w.f33176b;
            }
            oVarJ = oVarJ18.j(oVar3);
            oVar2.W(-1877443446);
            Integer numValueOf6 = Integer.valueOf((int) r11);
            oVar2.W(511388516);
            zG5 = oVar2.g(numValueOf6) | oVar2.g(vVar2);
            objM7 = oVar2.M();
            if (zG5) {
                objM7 = new y.e(vVar2);
                oVar2.i0(objM7);
            } else {
                objM7 = new y.e(vVar2);
                oVar2.i0(objM7);
            }
            oVar2.s(false);
            eVar5 = (y.e) objM7;
            oVar2.s(false);
            gVar4 = vVar2.f36369r;
            lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
            oVar2.W(1331498025);
            if (z10) {
                r0Var3 = r0Var;
                r0Var2 = r0Var2;
                z13 = false;
            } else {
                objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                oVar2.W(-568225417);
                zG6 = false;
                while (i21 < 5) {
                    zG6 |= oVar2.g(objArr3[i21]);
                }
                Object objM13 = oVar2.M();
                if (zG6) {
                    r0Var3 = r0Var;
                    pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                    oVar2.i0(pVar);
                } else {
                    r0Var3 = r0Var;
                    pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                    oVar2.i0(pVar);
                }
                z13 = false;
                oVar2.s(false);
                oVarJ = oVarJ.j((x0.o) pVar);
            }
            oVar2.s(z13);
            x0.o oVarJ19 = oVarJ.j(e1VarM6.a());
            z14 = !z2;
            if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                z15 = z14;
            } else {
                z15 = z14;
            }
            y.v vVar8 = vVar2;
            hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ19, vVar8, r0Var2, e1VarM6, z10, z15, nVar, vVar2.f36358f), vVar8.f36375x, eVar12, oVar2, 0);
            cVar6 = cVar5;
            fVar5 = fVar3;
            eVar6 = eVar3;
            gVar5 = gVar3;
        } else {
            if (i24 != 0) {
                cVar3 = null;
            } else {
                cVar3 = cVar;
            }
            if (i12 != 0) {
                gVar2 = null;
            }
            if (i14 != 0) {
                fVar2 = null;
            } else {
                fVar2 = fVar;
            }
            if (i17 != 0) {
                eVar2 = null;
            } else {
                eVar2 = eVar;
            }
            oVar2.W(-343736148);
            t0VarR = l0.p.R(cVar2, oVar2);
            oVar2.W(1157296644);
            zG = oVar2.g(vVar);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (zG) {
                y.c cVar18 = new y.c();
                cVar18.f36277a = l0.p.K(Integer.MAX_VALUE);
                cVar18.f36278b = l0.p.K(Integer.MAX_VALUE);
                l0.o0 o0Var13 = l0.o0.f26391d;
                d0.o oVar15 = new d0.o(t0VarR, 3);
                ze.f fVar118 = l0.c2.f26244a;
                objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar15, o0Var13), vVar, cVar18), o0Var13), "value", "getValue()Ljava/lang/Object;");
                oVar2.i0(objM);
            } else {
                y.c cVar19 = new y.c();
                cVar19.f36277a = l0.p.K(Integer.MAX_VALUE);
                cVar19.f36278b = l0.p.K(Integer.MAX_VALUE);
                l0.o0 o0Var14 = l0.o0.f26391d;
                d0.o oVar16 = new d0.o(t0VarR, 3);
                ze.f fVar119 = l0.c2.f26244a;
                objM = new y.l(0, 0, l0.h2.class, new l0.a0(new a0.m(6, new l0.a0(oVar16, o0Var14), vVar, cVar19), o0Var14), "value", "getValue()Ljava/lang/Object;");
                oVar2.i0(objM);
            }
            oVar2.s(false);
            lVar = (qg.l) objM;
            oVar2.s(false);
            oVar2.W(596174919);
            Boolean boolValueOf7 = Boolean.valueOf(z8);
            oVar2.W(511388516);
            zG2 = oVar2.g(boolValueOf7) | oVar2.g(vVar);
            objM2 = oVar2.M();
            if (zG2) {
                objM2 = new y.d(vVar, z8);
                oVar2.i0(objM2);
            } else {
                objM2 = new y.d(vVar, z8);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            dVar = (y.d) objM2;
            oVar2.s(false);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM3 = oVar2.M();
            if (objM3 == o0Var) {
                objM3 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar9 = ((l0.w) objM3).f26446a;
            oVar2.s(false);
            vVar.f36376y = dVar9;
            oVar2.W(183156450);
            eVar3 = eVar2;
            gVar3 = gVar2;
            cVar4 = cVar3;
            objArr = new Object[]{vVar, t0Var, Boolean.valueOf(z2), Boolean.valueOf(z8), cVar4, fVar2, eVar3, gVar3};
            oVar2.W(-568225417);
            zG3 = false;
            while (i19 < 8) {
                zG3 |= oVar2.g(objArr[i19]);
            }
            objM4 = oVar2.M();
            if (zG3) {
                x0.f fVar1110 = fVar2;
                cVar5 = cVar4;
                objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar1110);
                z11 = z2;
                fVar3 = fVar1110;
                lVar2 = lVar;
                vVar2 = vVar;
                oVar2.i0(objM4);
            } else {
                x0.f fVar1111 = fVar2;
                cVar5 = cVar4;
                objM4 = new y.o(vVar, z8, t0Var, z2, lVar, gVar3, eVar3, cVar5, fVar1111);
                z11 = z2;
                fVar3 = fVar1111;
                lVar2 = lVar;
                vVar2 = vVar;
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            kg.e eVar13 = (kg.e) objM4;
            oVar2.s(false);
            u.e1 e1VarM7 = v.i0.m(oVar2);
            r0Var = v.r0.f33811a;
            if (z8) {
                r0Var2 = r0Var;
            } else {
                r0Var2 = v.r0.f33812b;
            }
            x0.o oVarJ110 = oVar.j(vVar2.f36366o).j(vVar2.f36367p);
            oVar2.W(1070136913);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM5 = oVar2.M();
            if (objM5 == o0Var) {
                objM5 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            dVar2 = ((l0.w) objM5).f26446a;
            oVar2.s(false);
            objArr2 = new Object[]{lVar2, dVar, r0Var2, Boolean.valueOf(z10)};
            oVar2.W(-568225417);
            zG4 = false;
            while (i20 < 4) {
                zG4 |= oVar2.g(objArr2[i20]);
            }
            objM6 = oVar2.M();
            if (zG4) {
                if (r0Var2 == r0Var) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                f0.z0 z0Var12 = new f0.z0(4, lVar2);
                y1.h hVar12 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                if (z10) {
                    fVar4 = new f0.f(z12, dVar2, dVar);
                } else {
                    fVar4 = null;
                }
                if (z10) {
                    eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                } else {
                    eVar4 = null;
                }
                if (dVar.f36280b) {
                    bVar = new y1.b(-1, 1);
                } else {
                    bVar = new y1.b(1, -1);
                }
                r11 = 0;
                objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var12, z12, hVar12, fVar4, eVar4, bVar));
                oVar2.i0(objM6);
            } else {
                if (r0Var2 == r0Var) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                f0.z0 z0Var13 = new f0.z0(4, lVar2);
                y1.h hVar13 = new y1.h(new z.b0(dVar, 0), new z.b0(dVar, 1), z11);
                if (z10) {
                    fVar4 = new f0.f(z12, dVar2, dVar);
                } else {
                    fVar4 = null;
                }
                if (z10) {
                    eVar4 = new b1.e(22, lVar2, dVar2, dVar);
                } else {
                    eVar4 = null;
                }
                if (dVar.f36280b) {
                    bVar = new y1.b(-1, 1);
                } else {
                    bVar = new y1.b(1, -1);
                }
                r11 = 0;
                objM6 = y1.l.a(x0.l.f35300a, false, new z.a0(z0Var13, z12, hVar13, fVar4, eVar4, bVar));
                oVar2.i0(objM6);
            }
            oVar2.s(r11);
            x0.o oVarJ111 = oVarJ110.j((x0.o) objM6);
            oVar2.s(r11);
            if (r0Var2 == r0Var) {
                oVar3 = u.w.f33177c;
            } else {
                oVar3 = u.w.f33176b;
            }
            oVarJ = oVarJ111.j(oVar3);
            oVar2.W(-1877443446);
            Integer numValueOf7 = Integer.valueOf((int) r11);
            oVar2.W(511388516);
            zG5 = oVar2.g(numValueOf7) | oVar2.g(vVar2);
            objM7 = oVar2.M();
            if (zG5) {
                objM7 = new y.e(vVar2);
                oVar2.i0(objM7);
            } else {
                objM7 = new y.e(vVar2);
                oVar2.i0(objM7);
            }
            oVar2.s(false);
            eVar5 = (y.e) objM7;
            oVar2.s(false);
            gVar4 = vVar2.f36369r;
            lVar3 = (m2.l) oVar2.l(t1.c1.f32539k);
            oVar2.W(1331498025);
            if (z10) {
                r0Var3 = r0Var;
                r0Var2 = r0Var2;
                z13 = false;
            } else {
                objArr3 = new Object[]{eVar5, gVar4, Boolean.valueOf(z2), lVar3, r0Var2};
                oVar2.W(-568225417);
                zG6 = false;
                while (i21 < 5) {
                    zG6 |= oVar2.g(objArr3[i21]);
                }
                Object objM14 = oVar2.M();
                if (zG6) {
                    r0Var3 = r0Var;
                    pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                    oVar2.i0(pVar);
                } else {
                    r0Var3 = r0Var;
                    pVar = new z.p(eVar5, gVar4, z2, lVar3, r0Var2);
                    oVar2.i0(pVar);
                }
                z13 = false;
                oVar2.s(false);
                oVarJ = oVarJ.j((x0.o) pVar);
            }
            oVar2.s(z13);
            x0.o oVarJ112 = oVarJ.j(e1VarM7.a());
            z14 = !z2;
            if (((m2.l) oVar2.l(t1.c1.f32539k)) == m2.l.f28119b) {
                z15 = z14;
            } else {
                z15 = z14;
            }
            y.v vVar9 = vVar2;
            hj.a(lVar2, androidx.compose.foundation.gestures.a.b(oVarJ112, vVar9, r0Var2, e1VarM7, z10, z15, nVar, vVar2.f36358f), vVar9.f36375x, eVar13, oVar2, 0);
            cVar6 = cVar5;
            fVar5 = fVar3;
            eVar6 = eVar3;
            gVar5 = gVar3;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y.m(oVar, vVar, t0Var, z2, z8, nVar, z10, cVar6, gVar5, fVar5, eVar6, cVar2, i4, i10, i11);
        }
    }

    public static s5 b(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.3.12")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(245975L, "0ade741a9d56c2a39afd903f05e0f14ec97fca7753703e8a82212d78dfa6e056dfb7eb246e1228515da996de26e5062c292aba245f710007c6c5d877ce2f8105"));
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
        File file7 = new File(file2, "McHostManaOptionalIntegration.jar");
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
        InputStream resourceAsStream = t5.class.getResourceAsStream("/mchost-compat/mana-optional-integration-103.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new c5(7), 30), "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3")) {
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
                    return new s5(arrayList.size());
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

    public static final void e(AutoCloseable autoCloseable, Throwable th2) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th2 != null) {
                try {
                    l.c.t(autoCloseable);
                    return;
                } catch (Throwable th3) {
                    a5.f(th2, th3);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z2 = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z2) {
                        executorService.shutdownNow();
                        z2 = true;
                    }
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static boolean f(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = e3.e0.f20544a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = e3.d0.f20540d;
        e3.d0 d0Var = (e3.d0) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (d0Var == null) {
            d0Var = new e3.d0();
            d0Var.f20541a = null;
            d0Var.f20542b = null;
            d0Var.f20543c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, d0Var);
        }
        WeakReference weakReference2 = d0Var.f20543c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        d0Var.f20543c = new WeakReference(keyEvent);
        if (d0Var.f20542b == null) {
            d0Var.f20542b = new SparseArray();
        }
        SparseArray sparseArray = d0Var.f20542b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static final Object g(w3.g gVar, kg.e eVar, cg.c cVar) {
        return gVar.a(new a4.d(eVar, null, 1), cVar);
    }

    public static final h1.f i() {
        h1.f fVar = f4898e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.HealthAndSafety", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(10.5f, 13.0f);
        gVar.f(8.0f);
        gVar.o(-3.0f);
        gVar.g(2.5f);
        gVar.n(7.5f);
        gVar.g(3.0f);
        gVar.n(10.0f);
        gVar.f(16.0f);
        gVar.o(3.0f);
        gVar.g(-2.5f);
        gVar.o(2.5f);
        gVar.g(-3.0f);
        gVar.n(13.0f);
        gVar.c();
        gVar.j(12.0f, 2.0f);
        gVar.h(4.0f, 5.0f);
        gVar.o(6.09f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
        gVar.e(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
        gVar.n(5.0f);
        gVar.h(12.0f, 2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4898e = fVarB;
        return fVarB;
    }

    public static final h1.f k() {
        h1.f fVar = f4899f;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.PersonAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(15.0f, 12.0f);
        gVarG.e(2.21f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.0f, -1.79f, 4.0f, -4.0f);
        gVarG.l(-1.79f, -4.0f, -4.0f, -4.0f);
        gVarG.l(-4.0f, 1.79f, -4.0f, 4.0f);
        gVarG.l(1.79f, 4.0f, 4.0f, 4.0f);
        gVarG.c();
        gVarG.j(6.0f, 10.0f);
        gVarG.h(6.0f, 7.0f);
        gVarG.h(4.0f, 7.0f);
        gVarG.o(3.0f);
        gVarG.h(1.0f, 10.0f);
        gVarG.o(2.0f);
        gVarG.g(3.0f);
        gVarG.o(3.0f);
        gVarG.g(2.0f);
        gVarG.o(-3.0f);
        gVarG.g(3.0f);
        gVarG.o(-2.0f);
        gVarG.h(6.0f, 10.0f);
        gVarG.c();
        gVarG.j(15.0f, 14.0f);
        gVarG.e(-2.67f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -8.0f, 1.34f, -8.0f, 4.0f);
        gVarG.o(2.0f);
        gVarG.g(16.0f);
        gVarG.o(-2.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4899f = fVarB;
        return fVarB;
    }

    public static final t3.a l(View view) {
        t3.a aVar = (t3.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        t3.a aVar2 = new t3.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final h1.f m() {
        h1.f fVar = f4900g;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Storage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(2.0f, 20.0f);
        gVar.g(20.0f);
        gVar.o(-4.0f);
        gVar.h(2.0f, 16.0f);
        gVar.o(4.0f);
        gVar.c();
        gVar.j(4.0f, 17.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.h(4.0f, 19.0f);
        gVar.o(-2.0f);
        gVar.c();
        gVar.j(2.0f, 4.0f);
        gVar.o(4.0f);
        gVar.g(20.0f);
        gVar.h(22.0f, 4.0f);
        gVar.h(2.0f, 4.0f);
        gVar.c();
        gVar.j(6.0f, 7.0f);
        gVar.h(4.0f, 7.0f);
        gVar.h(4.0f, 5.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(2.0f, 14.0f);
        gVar.g(20.0f);
        gVar.o(-4.0f);
        gVar.h(2.0f, 10.0f);
        gVar.o(4.0f);
        gVar.c();
        gVar.j(4.0f, 11.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.h(4.0f, 13.0f);
        gVar.o(-2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4900g = fVarB;
        return fVarB;
    }

    public static v5 p(File file) {
        ZipFile zipFile;
        uh uhVar;
        kotlin.jvm.internal.m.f(file, "file");
        int i4 = 0;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(file);
            try {
                if (zipFile.size() > 65536) {
                    return new v5(zipFile, null, null, null);
                }
                HashSet hashSet = new HashSet();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                Iterator it = ((rg.a) rg.l.B(new h1.g0(enumerationEntries))).iterator();
                while (it.hasNext()) {
                    if (!hashSet.add(((ZipEntry) it.next()).getName())) {
                        zipFile.close();
                        v3.a(file, new af.w0(7), false, new c5(8));
                        yh.s0 s0Var = new yh.s0(file);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Enumeration enumeration = Collections.enumeration(s0Var.f36752a);
                            while (enumeration.hasMoreElements()) {
                                i4++;
                                if (i4 > 65536) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                yh.p0 p0Var = (yh.p0) enumeration.nextElement();
                                linkedHashMap.putIfAbsent(p0Var.getName(), p0Var);
                            }
                            return new v5(null, s0Var, linkedHashMap, null);
                        } catch (Throwable th2) {
                            s0Var.close();
                            throw th2;
                        }
                    }
                }
                return new v5(zipFile, null, null, null);
            } catch (ZipException e10) {
                e = e10;
                if (zipFile != null) {
                    zipFile.close();
                }
                byte[] bArrD = wh.d(file);
                if (bArrD == null) {
                    uhVar = null;
                } else {
                    File fileCreateTempFile = File.createTempFile("mchost-directory-proof-", ".jar", file.getParentFile());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            fileOutputStream.write(bArrD);
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            kotlin.jvm.internal.m.c(fileCreateTempFile);
                            wh.e(fileCreateTempFile);
                            uhVar = new uh(fileCreateTempFile, new ZipFile(fileCreateTempFile));
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                v6.a.e(fileOutputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        fileCreateTempFile.delete();
                        throw th5;
                    }
                }
                if (uhVar != null) {
                    return new v5(uhVar.f5033b, null, null, uhVar.f5032a);
                }
                String message = e.getMessage();
                if (message == null || !sg.r.Y(message, "Duplicate entry name:", false)) {
                    throw e;
                }
            } catch (Throwable th6) {
                th = th6;
                zipFile2 = zipFile;
                if (zipFile2 != null) {
                    zipFile2.close();
                }
                throw th;
            }
        } catch (ZipException e11) {
            e = e11;
            zipFile = null;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static final vf.g q(Object obj, Object obj2) {
        return new vf.g(obj, obj2);
    }

    public com.google.android.gms.common.api.c c(Context context, Looper looper, v7.n nVar, Object obj, com.google.android.gms.common.api.j jVar, com.google.android.gms.common.api.k kVar) {
        return d(context, looper, nVar, obj, (com.google.android.gms.common.api.internal.p) jVar, (com.google.android.gms.common.api.internal.p) kVar);
    }

    public com.google.android.gms.common.api.c d(Context context, Looper looper, v7.n nVar, Object obj, com.google.android.gms.common.api.internal.p pVar, com.google.android.gms.common.api.internal.p pVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public String h() {
        return null;
    }

    public String j() {
        return null;
    }

    public abstract void n(Throwable th2);

    public abstract void o(ic.v vVar);
}
