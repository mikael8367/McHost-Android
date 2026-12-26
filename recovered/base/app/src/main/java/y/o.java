package y;

import af.x2;
import cf.c1;
import cf.ii;
import cf.l3;
import cf.th;
import com.google.android.gms.internal.ads.t9;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import l0.a1;
import l0.x0;
import q1.i0;
import q1.z0;
import v.r0;
import x.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ x.e C;
    public final /* synthetic */ x0.c D;
    public final /* synthetic */ x0.f E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f36306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f36307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f36308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f36309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.a f36310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x.g f36311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, boolean z2, t0 t0Var, boolean z8, qg.l lVar, x.g gVar, x.e eVar, x0.c cVar, x0.f fVar) {
        super(2);
        this.f36306a = vVar;
        this.f36307b = z2;
        this.f36308c = t0Var;
        this.f36309d = z8;
        this.f36310e = lVar;
        this.f36311f = gVar;
        this.C = eVar;
        this.D = cVar;
        this.E = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0499  */
    /* JADX WARN: Code duplicated, block: B:212:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:217:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:224:0x04df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x0506  */
    /* JADX WARN: Code duplicated, block: B:233:0x0509  */
    /* JADX WARN: Code duplicated, block: B:236:0x0519 A[LOOP:4: B:232:0x0507->B:236:0x0519, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:237:0x051e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0529 A[LOOP:5: B:240:0x0529->B:247:0x0548, LOOP_START, PHI: r2 r4
      0x0529: PHI (r2v111 java.util.List) = (r2v40 java.util.List), (r2v112 java.util.List) binds: [B:239:0x0527, B:247:0x0548] A[DONT_GENERATE, DONT_INLINE]
      0x0529: PHI (r4v54 int) = (r4v25 int), (r4v58 int) binds: [B:239:0x0527, B:247:0x0548] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x0537 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x0539  */
    /* JADX WARN: Code duplicated, block: B:247:0x0548 A[LOOP:5: B:240:0x0529->B:247:0x0548, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x054d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0558 A[LOOP:6: B:251:0x0556->B:252:0x0558, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x058d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0591  */
    /* JADX WARN: Code duplicated, block: B:260:0x05a5 A[LOOP:7: B:256:0x058f->B:260:0x05a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:261:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:332:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:339:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:341:0x0702 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:342:0x0704  */
    /* JADX WARN: Code duplicated, block: B:346:0x0715  */
    /* JADX WARN: Code duplicated, block: B:349:0x0720 A[LOOP:15: B:348:0x071e->B:349:0x0720, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x0747  */
    /* JADX WARN: Code duplicated, block: B:359:0x074a  */
    /* JADX WARN: Code duplicated, block: B:361:0x074e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0756  */
    /* JADX WARN: Code duplicated, block: B:367:0x075d  */
    /* JADX WARN: Code duplicated, block: B:368:0x075f  */
    /* JADX WARN: Code duplicated, block: B:371:0x0766  */
    /* JADX WARN: Code duplicated, block: B:372:0x0768  */
    /* JADX WARN: Code duplicated, block: B:380:0x078b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0864  */
    /* JADX WARN: Code duplicated, block: B:428:0x0873 A[LOOP:20: B:427:0x0871->B:428:0x0873, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:431:0x0894 A[LOOP:21: B:430:0x0892->B:431:0x0894, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:434:0x08ad A[LOOP:22: B:433:0x08ab->B:434:0x08ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:440:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:443:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:444:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:446:0x090c  */
    /* JADX WARN: Code duplicated, block: B:457:0x094e  */
    /* JADX WARN: Code duplicated, block: B:491:0x0521 A[EDGE_INSN: B:491:0x0521->B:238:0x0521 BREAK  A[LOOP:4: B:232:0x0507->B:236:0x0519], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x054b A[EDGE_INSN: B:492:0x054b->B:248:0x054b BREAK  A[LOOP:5: B:240:0x0529->B:247:0x0548], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x05b3 A[EDGE_INSN: B:494:0x05b3->B:262:0x05b3 BREAK  A[LOOP:7: B:256:0x058f->B:260:0x05a5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x04f8 A[ADDED_TO_REGION, EDGE_INSN: B:531:0x04f8->B:228:0x04f8 BREAK  A[LOOP:23: B:221:0x04cf->B:227:0x04e9], REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v52, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        float fA;
        long jA;
        int i4;
        t9 t9Var;
        pg.g gVar;
        List list;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        float f10;
        float f11;
        boolean z2;
        int i18;
        r rVar;
        int i19;
        int i20;
        int i21;
        int i22;
        int iMax;
        int i23;
        float f12;
        List arrayList;
        int size;
        int size2;
        int iMax2;
        int i24;
        int iMin;
        int i25;
        int i26;
        int i27;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size3;
        List arrayList4;
        int i28;
        int size4;
        int iMax3;
        int i29;
        boolean z8;
        int i30;
        int iN;
        int iM;
        int i31;
        boolean z10;
        ArrayList arrayList5;
        boolean z11;
        int size5;
        int i32;
        int i33;
        int iA;
        int i34;
        int i35;
        int size6;
        int i36;
        int i37;
        boolean z12;
        int size7;
        int i38;
        ArrayList arrayList6;
        r rVar2;
        q qVar;
        pg.e eVar;
        int i39;
        int iIntValue;
        r rVar3;
        float f13;
        r rVar4;
        Object obj3;
        int i40;
        Object obj4;
        int i41;
        int iMin2;
        r rVar5;
        Object obj5;
        ArrayList arrayList7;
        int i42;
        int iIntValue2;
        int i43;
        z.t tVar = (z.t) obj;
        long j = ((m2.a) obj2).f28095a;
        v vVar = this.f36306a;
        boolean z13 = vVar.f36353a || tVar.f36863b.V();
        boolean z14 = this.f36307b;
        d9.a.e(j, z14 ? r0.f33811a : r0.f33812b);
        t0 t0Var = this.f36308c;
        int iD0 = z14 ? tVar.f36863b.d0(t0Var.b(tVar.f36863b.getLayoutDirection())) : tVar.f36863b.d0(androidx.compose.foundation.layout.a.e(t0Var, tVar.f36863b.getLayoutDirection()));
        int iD1 = z14 ? tVar.f36863b.d0(t0Var.c(tVar.f36863b.getLayoutDirection())) : tVar.f36863b.d0(androidx.compose.foundation.layout.a.d(t0Var, tVar.f36863b.getLayoutDirection()));
        int iD2 = tVar.f36863b.d0(t0Var.d());
        float fA2 = t0Var.a();
        z0 z0Var = tVar.f36863b;
        int iD3 = z0Var.d0(fA2);
        int i44 = iD2 + iD3;
        int i45 = iD0 + iD1;
        int i46 = z14 ? i44 : i45;
        boolean z15 = this.f36309d;
        if (z14 && !z15) {
            iD1 = iD2;
        } else if (z14 && z15) {
            iD1 = iD3;
        } else if (!z14 && !z15) {
            iD1 = iD0;
        }
        int i47 = i46 - iD1;
        long jG = cf.v.G(-i45, j, -i44);
        vVar.f36360h = tVar;
        k kVar = (k) this.f36310e.invoke();
        c cVar = kVar.f36293c;
        int iH = m2.a.h(jG);
        int iG = m2.a.g(jG);
        cVar.f36277a.i(iH);
        cVar.f36278b.i(iG);
        x.e eVar2 = this.C;
        x.g gVar2 = this.f36311f;
        if (z14) {
            if (gVar2 == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
            }
            fA = gVar2.a();
        } else {
            if (eVar2 == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
            }
            fA = eVar2.a();
        }
        int iD4 = z0Var.d0(fA);
        int iC = kVar.c();
        int iG2 = z14 ? m2.a.g(j) - i44 : m2.a.h(j) - i45;
        if (!z15 || iG2 > 0) {
            jA = c1.a(iD0, iD2);
        } else {
            if (!z14) {
                iD0 += iG2;
            }
            if (z14) {
                iD2 += iG2;
            }
            jA = c1.a(iD0, iD2);
        }
        int i48 = iD1;
        int i49 = iG2;
        t9 t9Var2 = new t9(jG, this.f36307b, kVar, tVar, iC, iD4, this.D, this.E, this.f36309d, i48, i47, jA, this.f36306a);
        z.t tVar2 = tVar;
        vVar.f36370s = t9Var2.f13166a;
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                int iH2 = vVar.h();
                com.google.android.gms.common.api.internal.j jVar = vVar.f36355c;
                int iJ = ii.j(iH2, jVar.f6010d, kVar);
                if (iH2 != iJ) {
                    ((x0) jVar.f6008b).i(iJ);
                    z.u uVar = (z.u) jVar.f6011e;
                    if (iH2 != uVar.f36867b) {
                        uVar.f36867b = iH2;
                        int i50 = (iH2 / 30) * 30;
                        uVar.f36866a.setValue(l3.L(Math.max(i50 - 100, 0), i50 + 130));
                    }
                }
                int i51 = vVar.i();
                v0.g.p(gVarJ);
                gVarH.c();
                z.w wVar = vVar.f36371t;
                n0.f fVar = vVar.f36369r.f28304a;
                boolean zK = fVar.k();
                wf.t tVar3 = wf.t.f35060a;
                if (zK || !wVar.f36874a.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    if (!fVar.k()) {
                        i4 = 0;
                        t9Var = t9Var2;
                        gVar = pg.g.f29954d;
                    } else {
                        if (fVar.j()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        i4 = 0;
                        Object[] objArr = fVar.f28281a;
                        int i52 = ((z.m) objArr[0]).f36843a;
                        int i53 = fVar.f28283c;
                        if (i53 > 0) {
                            int i54 = i52;
                            int i55 = 0;
                            while (true) {
                                t9Var = t9Var2;
                                int i56 = ((z.m) objArr[i55]).f36843a;
                                if (i56 < i54) {
                                    i54 = i56;
                                }
                                int i57 = i55 + 1;
                                if (i57 >= i53) {
                                    break;
                                }
                                i55 = i57;
                                t9Var2 = t9Var;
                            }
                            i10 = i54;
                        } else {
                            t9Var = t9Var2;
                            i10 = i52;
                        }
                        if (i10 < 0) {
                            throw new IllegalArgumentException("negative minIndex");
                        }
                        if (fVar.j()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        Object[] objArr2 = fVar.f28281a;
                        int i58 = ((z.m) objArr2[0]).f36844b;
                        int i59 = fVar.f28283c;
                        if (i59 > 0) {
                            int i60 = i58;
                            int i61 = 0;
                            while (true) {
                                Object[] objArr3 = objArr2;
                                int i62 = ((z.m) objArr2[i61]).f36844b;
                                if (i62 > i60) {
                                    i60 = i62;
                                }
                                i61++;
                                if (i61 >= i59) {
                                    break;
                                }
                                objArr2 = objArr3;
                            }
                            i58 = i60;
                        }
                        gVar = new pg.g(i10, Math.min(i58, kVar.c() - 1), 1);
                    }
                    int size8 = wVar.f36874a.size();
                    for (int i63 = i4; i63 < size8; i63++) {
                        z.v vVar2 = (z.v) wVar.get(i63);
                        int iJ2 = ii.j(vVar2.f36870c.h(), vVar2.f36868a, kVar);
                        int i64 = gVar.f29947a;
                        if ((iJ2 > gVar.f29948b || i64 > iJ2) && iJ2 >= 0 && iJ2 < kVar.c()) {
                            arrayList8.add(Integer.valueOf(iJ2));
                        }
                    }
                    int i65 = gVar.f29947a;
                    int i66 = gVar.f29948b;
                    if (i65 <= i66) {
                        while (true) {
                            arrayList8.add(Integer.valueOf(i65));
                            if (i65 == i66) {
                                break;
                            }
                            i65++;
                        }
                    }
                    list = arrayList8;
                } else {
                    i4 = 0;
                    tVar2 = tVar2;
                    t9Var = t9Var2;
                    list = tVar3;
                }
                float fFloatValue = (z0Var.V() || !z13) ? vVar.f36359g : ((Number) vVar.f36377z.f32389b.getValue()).floatValue();
                kVar.f36292b.getClass();
                nb.c cVar2 = vVar.f36368q;
                boolean zV = z0Var.V();
                q qVar2 = vVar.f36354b;
                if (vVar.f36376y == null) {
                    throw new IllegalArgumentException("coroutineScope should be not null");
                }
                a1 a1Var = vVar.f36374w;
                z.t tVar4 = tVar2;
                n nVar = new n(tVar4, j, i45, i44);
                if (i48 < 0) {
                    throw new IllegalArgumentException("invalid beforeContentPadding");
                }
                if (i47 < 0) {
                    throw new IllegalArgumentException("invalid afterContentPadding");
                }
                int i67 = iJ;
                boolean z16 = this.f36307b;
                if (iC <= 0) {
                    int iJ3 = m2.a.j(jG);
                    int i68 = m2.a.i(jG);
                    cVar2.j(0, iJ3, i68, new ArrayList(), t9Var, z16, zV, z13);
                    qVar = new q(null, 0, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (i0) nVar.invoke(Integer.valueOf(iJ3), Integer.valueOf(i68), p.f36312b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, tVar3, -i48, i49 + i47, 0, iD4);
                } else {
                    boolean z17 = z13;
                    t9 t9Var3 = t9Var;
                    nb.c cVar3 = cVar2;
                    if (i67 >= iC) {
                        i67 = iC - 1;
                        i11 = i4;
                    } else {
                        i11 = i51;
                    }
                    int iQ = x2.q(fFloatValue);
                    int i69 = i11 - iQ;
                    if (i67 == 0 && i69 < 0) {
                        iQ += i69;
                        i69 = i4;
                    }
                    wf.k kVar2 = new wf.k();
                    int i70 = iQ;
                    int i71 = -i48;
                    int i72 = i71 + (iD4 < 0 ? iD4 : i4);
                    int i73 = i69 + i72;
                    int iMax4 = i4;
                    while (i73 < 0 && i67 > 0) {
                        int i74 = i67 - 1;
                        int i75 = i71;
                        r rVarD = t9Var3.d(i74);
                        kVar2.add(i4, rVarD);
                        iMax4 = Math.max(iMax4, rVarD.f36341p);
                        i73 += rVarD.f36340o;
                        i71 = i75;
                        i67 = i74;
                        i4 = 0;
                    }
                    int i76 = i71;
                    if (i73 < i72) {
                        i12 = i70 + i73;
                        i73 = i72;
                    } else {
                        i12 = i70;
                    }
                    int i77 = i73 - i72;
                    int i78 = i49 + i47;
                    int i79 = iMax4;
                    int i80 = i78 < 0 ? 0 : i78;
                    int i81 = i67;
                    int i82 = -i77;
                    int i83 = i81;
                    int i84 = 0;
                    boolean z18 = false;
                    while (i84 < kVar2.f35058c) {
                        if (i82 >= i80) {
                            kVar2.d(i84);
                            z18 = true;
                        } else {
                            i83++;
                            i82 += ((r) kVar2.get(i84)).f36340o;
                            i84++;
                        }
                    }
                    int i85 = i82;
                    int iMax5 = i79;
                    int i86 = i77;
                    int i87 = i83;
                    boolean z19 = z18;
                    while (i87 < iC && (i85 < i80 || i85 <= 0 || kVar2.isEmpty())) {
                        int i88 = i80;
                        r rVarD2 = t9Var3.d(i87);
                        nb.c cVar4 = cVar3;
                        int i89 = rVarD2.f36340o;
                        i85 += i89;
                        if (i85 <= i72) {
                            i43 = i72;
                            if (i87 != iC - 1) {
                                i81 = i87 + 1;
                                i86 -= i89;
                                z19 = true;
                            }
                            i87++;
                            i80 = i88;
                            cVar3 = cVar4;
                            i72 = i43;
                        } else {
                            i43 = i72;
                        }
                        int iMax6 = Math.max(iMax5, rVarD2.f36341p);
                        kVar2.addLast(rVarD2);
                        iMax5 = iMax6;
                        i87++;
                        i80 = i88;
                        cVar3 = cVar4;
                        i72 = i43;
                    }
                    nb.c cVar5 = cVar3;
                    if (i85 < i49) {
                        int i90 = i49 - i85;
                        int i91 = i85 + i90;
                        int i92 = i86 - i90;
                        while (i92 < i48 && i81 > 0) {
                            int i93 = i81 - 1;
                            int i94 = i90;
                            r rVarD3 = t9Var3.d(i93);
                            kVar2.add(0, rVarD3);
                            iMax5 = Math.max(iMax5, rVarD3.f36341p);
                            i92 += rVarD3.f36340o;
                            i81 = i93;
                            i90 = i94;
                        }
                        i86 = i92;
                        i14 = i12 + i90;
                        if (i86 < 0) {
                            i14 += i86;
                            i13 = i91 + i86;
                            i16 = i81;
                            i15 = 0;
                        } else {
                            i13 = i91;
                        }
                        i17 = iMax5;
                        if (Integer.signum(x2.q(fFloatValue)) == Integer.signum(i14) || Math.abs(x2.q(fFloatValue)) < Math.abs(i14)) {
                            f10 = fFloatValue;
                        } else {
                            f10 = i14;
                        }
                        float f14 = fFloatValue - f10;
                        f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (zV || i14 <= i12 || f14 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            z2 = false;
                        } else {
                            f11 = (i14 - i12) + f14;
                            z2 = false;
                        }
                        if (i15 >= 0) {
                            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                        }
                        i18 = -i15;
                        rVar = (r) kVar2.first();
                        if (i48 <= 0 || iD4 < 0) {
                            i19 = kVar2.f35058c;
                            r rVar6 = rVar;
                            i20 = i15;
                            i21 = 0;
                            while (i21 < i19) {
                                int i95 = i19;
                                int i96 = ((r) kVar2.get(i21)).f36340o;
                                if (i20 != 0 || i96 > i20 || i21 == th.B(kVar2)) {
                                    break;
                                }
                                i20 -= i96;
                                i21++;
                                rVar6 = (r) kVar2.get(i21);
                                i19 = i95;
                            }
                            r rVar7 = rVar6;
                            i22 = i20;
                            rVar = rVar7;
                        } else {
                            i22 = i15;
                        }
                        iMax = Math.max(0, i16);
                        i23 = i16 - 1;
                        if (iMax <= i23) {
                            arrayList = null;
                            while (true) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                f12 = f10;
                                arrayList.add(t9Var3.d(i23));
                                if (i23 != iMax) {
                                    break;
                                }
                                i23--;
                                f10 = f12;
                            }
                        } else {
                            f12 = f10;
                            arrayList = null;
                        }
                        size = list.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                i42 = size - 1;
                                iIntValue2 = ((Number) list.get(size)).intValue();
                                if (iIntValue2 < iMax) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(t9Var3.d(iIntValue2));
                                }
                                if (i42 < 0) {
                                    break;
                                }
                                size = i42;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = tVar3;
                        }
                        iMax2 = i17;
                        i24 = 0;
                        for (size2 = arrayList.size(); i24 < size2; size2 = size2) {
                            iMax2 = Math.max(iMax2, ((r) arrayList.get(i24)).f36341p);
                            i24++;
                        }
                        int i97 = iC - 1;
                        iMin = Math.min(((r) wf.m.t0(kVar2)).f36327a, i97);
                        i25 = ((r) wf.m.t0(kVar2)).f36327a + 1;
                        if (i25 <= iMin) {
                            arrayList7 = null;
                            while (true) {
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                i26 = iMax2;
                                arrayList2 = arrayList7;
                                i27 = i87;
                                arrayList2.add(t9Var3.d(i25));
                                if (i25 != iMin) {
                                    break;
                                }
                                i25++;
                                i87 = i27;
                                arrayList7 = arrayList2;
                                iMax2 = i26;
                            }
                        } else {
                            i26 = iMax2;
                            i27 = i87;
                            arrayList2 = null;
                        }
                        if (zV || qVar2 == null) {
                            arrayList = arrayList;
                            zV = zV;
                            arrayList3 = arrayList2;
                        } else {
                            ?? r7 = qVar2.f36322g;
                            if (r7.isEmpty()) {
                                arrayList = arrayList;
                                zV = zV;
                                arrayList3 = arrayList2;
                            } else {
                                int size9 = r7.size() - 1;
                                ArrayList arrayList9 = arrayList2;
                                while (true) {
                                    if (-1 >= size9) {
                                        rVar3 = null;
                                        break;
                                    }
                                    if (((r) r7.get(size9)).f36327a > iMin && (size9 == 0 || ((r) r7.get(size9 - 1)).f36327a <= iMin)) {
                                        rVar3 = (r) r7.get(size9);
                                        break;
                                    }
                                    size9--;
                                }
                                r rVar8 = (r) wf.m.t0(r7);
                                if (rVar3 != null && (i41 = rVar3.f36327a) <= (iMin2 = Math.min(rVar8.f36327a, i97))) {
                                    int i98 = i41;
                                    arrayList3 = arrayList9;
                                    while (true) {
                                        if (arrayList3 != null) {
                                            int size10 = arrayList3.size();
                                            int i99 = 0;
                                            while (true) {
                                                if (i99 >= size10) {
                                                    obj5 = null;
                                                    break;
                                                }
                                                obj5 = arrayList3.get(i99);
                                                int i100 = i99;
                                                if (((r) obj5).f36327a == i98) {
                                                    break;
                                                }
                                                i99 = i100 + 1;
                                            }
                                            rVar5 = (r) obj5;
                                        } else {
                                            rVar5 = null;
                                        }
                                        if (rVar5 == null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(t9Var3.d(i98));
                                        }
                                        if (i98 == iMin2) {
                                            break;
                                        }
                                        i98++;
                                        zV = zV;
                                        arrayList = arrayList;
                                    }
                                } else {
                                    arrayList = arrayList;
                                    zV = zV;
                                    arrayList3 = arrayList9;
                                }
                                float f15 = ((qVar2.f36324i - rVar8.f36338m) - rVar8.f36339n) - f12;
                                if (f15 > z2) {
                                    int i101 = rVar8.f36327a + 1;
                                    ArrayList arrayList10 = arrayList3;
                                    int i102 = 0;
                                    while (i101 < iC && i102 < f15) {
                                        if (i101 <= iMin) {
                                            int iA2 = kVar2.a();
                                            int i103 = 0;
                                            while (true) {
                                                if (i103 >= iA2) {
                                                    f13 = f15;
                                                    obj4 = null;
                                                    break;
                                                }
                                                obj4 = kVar2.get(i103);
                                                f13 = f15;
                                                if (((r) obj4).f36327a == i101) {
                                                    break;
                                                }
                                                i103++;
                                                f15 = f13;
                                            }
                                            rVar4 = (r) obj4;
                                        } else {
                                            f13 = f15;
                                            if (arrayList10 != null) {
                                                int size11 = arrayList10.size();
                                                int i104 = 0;
                                                while (true) {
                                                    if (i104 >= size11) {
                                                        obj3 = null;
                                                        break;
                                                    }
                                                    obj3 = arrayList10.get(i104);
                                                    if (((r) obj3).f36327a == i101) {
                                                        break;
                                                    }
                                                    i104++;
                                                }
                                                rVar4 = (r) obj3;
                                            } else {
                                                rVar4 = null;
                                            }
                                        }
                                        if (rVar4 != null) {
                                            i101++;
                                            i40 = rVar4.f36340o;
                                        } else {
                                            if (arrayList10 == null) {
                                                arrayList10 = new ArrayList();
                                            }
                                            arrayList10.add(t9Var3.d(i101));
                                            i101++;
                                            i40 = ((r) wf.m.t0(arrayList10)).f36340o;
                                        }
                                        i102 += i40;
                                        f15 = f13;
                                    }
                                    arrayList3 = arrayList10;
                                }
                            }
                        }
                        if (arrayList3 != null && ((r) wf.m.t0(arrayList3)).f36327a > iMin) {
                            iMin = ((r) wf.m.t0(arrayList3)).f36327a;
                        }
                        size3 = list.size();
                        arrayList4 = arrayList3;
                        for (i28 = 0; i28 < size3; i28++) {
                            iIntValue = ((Number) list.get(i28)).intValue();
                            if (iIntValue <= iMin) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(t9Var3.d(iIntValue));
                            }
                        }
                        if (arrayList4 == null) {
                            arrayList4 = tVar3;
                        }
                        size4 = arrayList4.size();
                        iMax3 = i26;
                        for (i29 = 0; i29 < size4; i29++) {
                            iMax3 = Math.max(iMax3, ((r) arrayList4.get(i29)).f36341p);
                        }
                        if (!kotlin.jvm.internal.m.a(rVar, kVar2.first()) && arrayList.isEmpty() && arrayList4.isEmpty()) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z16) {
                            i30 = iMax3;
                        } else {
                            i30 = i13;
                        }
                        iN = cf.v.n(i30, jG);
                        if (z16) {
                            iMax3 = i13;
                        }
                        iM = cf.v.m(iMax3, jG);
                        if (z16) {
                            i31 = iM;
                        } else {
                            i31 = iN;
                        }
                        if (i13 < Math.min(i31, i49)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10 && i18 != 0) {
                            throw new IllegalStateException("non-zero itemsScrollOffset");
                        }
                        arrayList5 = new ArrayList(arrayList4.size() + arrayList.size() + kVar2.a());
                        if (!z10) {
                            z8 = z8;
                            f12 = f12;
                            z11 = true;
                            i32 = i18;
                            i33 = 0;
                            for (size5 = arrayList.size(); i33 < size5; size5 = size5) {
                                r rVar9 = (r) arrayList.get(i33);
                                i32 -= rVar9.f36340o;
                                rVar9.c(i32, iN, iM);
                                arrayList5.add(rVar9);
                                i33++;
                            }
                            iA = kVar2.a();
                            i34 = i18;
                            for (i35 = 0; i35 < iA; i35++) {
                                r rVar10 = (r) kVar2.get(i35);
                                rVar10.c(i34, iN, iM);
                                arrayList5.add(rVar10);
                                i34 += rVar10.f36340o;
                            }
                            size6 = arrayList4.size();
                            for (i36 = 0; i36 < size6; i36++) {
                                r rVar11 = (r) arrayList4.get(i36);
                                rVar11.c(i34, iN, iM);
                                arrayList5.add(rVar11);
                                i34 += rVar11.f36340o;
                            }
                        } else {
                            if (arrayList.isEmpty() || !arrayList4.isEmpty()) {
                                throw new IllegalArgumentException("no extra items");
                            }
                            int iA3 = kVar2.a();
                            int[] iArr = new int[iA3];
                            for (int i105 = 0; i105 < iA3; i105++) {
                                iArr[i105] = ((r) kVar2.get(!z15 ? i105 : (iA3 - i105) - 1)).f36339n;
                            }
                            int[] iArr2 = new int[iA3];
                            for (int i106 = 0; i106 < iA3; i106++) {
                                iArr2[i106] = 0;
                            }
                            if (z16) {
                                if (gVar2 == null) {
                                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                                }
                                gVar2.c(tVar4, i31, iArr, iArr2);
                            } else {
                                if (eVar2 == null) {
                                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                                }
                                eVar2.b(tVar4, i31, iArr, m2.l.f28118a, iArr2);
                            }
                            if (z15) {
                                pg.g gVar3 = new pg.g(0, iA3 - 1, 1);
                                eVar = new pg.e(gVar3.f29948b, 0, -gVar3.f29949c);
                            } else {
                                eVar = new pg.g(0, iA3 - 1, 1);
                            }
                            int i107 = eVar.f29947a;
                            int i108 = eVar.f29948b;
                            int i109 = eVar.f29949c;
                            if ((i109 > 0 && i107 <= i108) || (i109 < 0 && i108 <= i107)) {
                                while (true) {
                                    int i110 = iArr2[i107];
                                    if (z15) {
                                        z11 = true;
                                        i39 = (iA3 - i107) - 1;
                                    } else {
                                        i39 = i107;
                                        z11 = true;
                                    }
                                    r rVar12 = (r) kVar2.get(i39);
                                    if (z15) {
                                        i110 = (i31 - i110) - rVar12.f36339n;
                                    }
                                    rVar12.c(i110, iN, iM);
                                    arrayList5.add(rVar12);
                                    if (i107 == i108) {
                                        break;
                                    }
                                    i107 += i109;
                                    i31 = i31;
                                    i109 = i109;
                                }
                            } else {
                                z11 = true;
                            }
                        }
                        r rVar13 = rVar;
                        int i111 = i13;
                        i37 = i27;
                        boolean z20 = zV;
                        cVar5.j((int) f12, iN, iM, arrayList5, t9Var3, z16, z20, z17);
                        if (i37 >= iC || i111 > i49) {
                            z12 = z11;
                        } else {
                            z12 = false;
                        }
                        i0 i0Var = (i0) nVar.invoke(Integer.valueOf(iN), Integer.valueOf(iM), new b1.e(arrayList5, (r) null, z20, a1Var));
                        if (z8) {
                            arrayList6 = arrayList5;
                        } else {
                            ArrayList arrayList11 = new ArrayList(arrayList5.size());
                            size7 = arrayList5.size();
                            for (i38 = 0; i38 < size7; i38++) {
                                Object obj6 = arrayList5.get(i38);
                                rVar2 = (r) obj6;
                                if (rVar2.f36327a < ((r) kVar2.first()).f36327a && rVar2.f36327a <= ((r) kVar2.last()).f36327a) {
                                    arrayList11.add(obj6);
                                }
                            }
                            arrayList6 = arrayList11;
                        }
                        qVar = new q(rVar13, i22, z12, f12, i0Var, f11, z19, arrayList6, i76, i78, iC, iD4);
                    } else {
                        i13 = i85;
                        i14 = i12;
                    }
                    i15 = i86;
                    i16 = i81;
                    i17 = iMax5;
                    if (Integer.signum(x2.q(fFloatValue)) == Integer.signum(i14)) {
                        f10 = fFloatValue;
                    } else {
                        f10 = fFloatValue;
                    }
                    float f16 = fFloatValue - f10;
                    f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    if (zV) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (i15 >= 0) {
                        throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                    }
                    i18 = -i15;
                    rVar = (r) kVar2.first();
                    if (i48 <= 0) {
                        i19 = kVar2.f35058c;
                        r rVar14 = rVar;
                        i20 = i15;
                        i21 = 0;
                        while (i21 < i19) {
                            int i910 = i19;
                            int i911 = ((r) kVar2.get(i21)).f36340o;
                            if (i20 != 0) {
                                break;
                            }
                            break;
                        }
                        r rVar15 = rVar14;
                        i22 = i20;
                        rVar = rVar15;
                    } else {
                        i19 = kVar2.f35058c;
                        r rVar16 = rVar;
                        i20 = i15;
                        i21 = 0;
                        while (i21 < i19) {
                            int i912 = i19;
                            int i913 = ((r) kVar2.get(i21)).f36340o;
                            if (i20 != 0) {
                                break;
                                break;
                            }
                            break;
                            break;
                        }
                        r rVar17 = rVar16;
                        i22 = i20;
                        rVar = rVar17;
                    }
                    iMax = Math.max(0, i16);
                    i23 = i16 - 1;
                    if (iMax <= i23) {
                        arrayList = null;
                        while (true) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            f12 = f10;
                            arrayList.add(t9Var3.d(i23));
                            if (i23 != iMax) {
                                break;
                                break;
                            }
                            i23--;
                            f10 = f12;
                        }
                    } else {
                        f12 = f10;
                        arrayList = null;
                    }
                    size = list.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            i42 = size - 1;
                            iIntValue2 = ((Number) list.get(size)).intValue();
                            if (iIntValue2 < iMax) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(t9Var3.d(iIntValue2));
                            }
                            if (i42 < 0) {
                                break;
                                break;
                            }
                            size = i42;
                        }
                    }
                    if (arrayList == null) {
                        arrayList = tVar3;
                    }
                    iMax2 = i17;
                    i24 = 0;
                    while (i24 < size2) {
                        iMax2 = Math.max(iMax2, ((r) arrayList.get(i24)).f36341p);
                        i24++;
                    }
                    int i914 = iC - 1;
                    iMin = Math.min(((r) wf.m.t0(kVar2)).f36327a, i914);
                    i25 = ((r) wf.m.t0(kVar2)).f36327a + 1;
                    if (i25 <= iMin) {
                        arrayList7 = null;
                        while (true) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            i26 = iMax2;
                            arrayList2 = arrayList7;
                            i27 = i87;
                            arrayList2.add(t9Var3.d(i25));
                            if (i25 != iMin) {
                                break;
                                break;
                            }
                            i25++;
                            i87 = i27;
                            arrayList7 = arrayList2;
                            iMax2 = i26;
                        }
                    } else {
                        i26 = iMax2;
                        i27 = i87;
                        arrayList2 = null;
                    }
                    if (zV) {
                        arrayList = arrayList;
                        zV = zV;
                        arrayList3 = arrayList2;
                    } else {
                        arrayList = arrayList;
                        zV = zV;
                        arrayList3 = arrayList2;
                    }
                    if (arrayList3 != null) {
                        iMin = ((r) wf.m.t0(arrayList3)).f36327a;
                    }
                    size3 = list.size();
                    arrayList4 = arrayList3;
                    while (i28 < size3) {
                        iIntValue = ((Number) list.get(i28)).intValue();
                        if (iIntValue <= iMin) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(t9Var3.d(iIntValue));
                        }
                    }
                    if (arrayList4 == null) {
                        arrayList4 = tVar3;
                    }
                    size4 = arrayList4.size();
                    iMax3 = i26;
                    while (i29 < size4) {
                        iMax3 = Math.max(iMax3, ((r) arrayList4.get(i29)).f36341p);
                    }
                    if (!kotlin.jvm.internal.m.a(rVar, kVar2.first())) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z16) {
                        i30 = iMax3;
                    } else {
                        i30 = i13;
                    }
                    iN = cf.v.n(i30, jG);
                    if (z16) {
                        iMax3 = i13;
                    }
                    iM = cf.v.m(iMax3, jG);
                    if (z16) {
                        i31 = iM;
                    } else {
                        i31 = iN;
                    }
                    if (i13 < Math.min(i31, i49)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                    }
                    arrayList5 = new ArrayList(arrayList4.size() + arrayList.size() + kVar2.a());
                    if (!z10) {
                        if (arrayList.isEmpty()) {
                        }
                        throw new IllegalArgumentException("no extra items");
                    }
                    z8 = z8;
                    f12 = f12;
                    z11 = true;
                    i32 = i18;
                    i33 = 0;
                    while (i33 < size5) {
                        r rVar18 = (r) arrayList.get(i33);
                        i32 -= rVar18.f36340o;
                        rVar18.c(i32, iN, iM);
                        arrayList5.add(rVar18);
                        i33++;
                    }
                    iA = kVar2.a();
                    i34 = i18;
                    while (i35 < iA) {
                        r rVar19 = (r) kVar2.get(i35);
                        rVar19.c(i34, iN, iM);
                        arrayList5.add(rVar19);
                        i34 += rVar19.f36340o;
                    }
                    size6 = arrayList4.size();
                    while (i36 < size6) {
                        r rVar110 = (r) arrayList4.get(i36);
                        rVar110.c(i34, iN, iM);
                        arrayList5.add(rVar110);
                        i34 += rVar110.f36340o;
                    }
                    r rVar111 = rVar;
                    int i112 = i13;
                    i37 = i27;
                    boolean z21 = zV;
                    cVar5.j((int) f12, iN, iM, arrayList5, t9Var3, z16, z21, z17);
                    if (i37 >= iC) {
                        z12 = z11;
                    } else {
                        z12 = z11;
                    }
                    i0 i0Var2 = (i0) nVar.invoke(Integer.valueOf(iN), Integer.valueOf(iM), new b1.e(arrayList5, (r) null, z21, a1Var));
                    if (z8) {
                        arrayList6 = arrayList5;
                    } else {
                        ArrayList arrayList12 = new ArrayList(arrayList5.size());
                        size7 = arrayList5.size();
                        while (i38 < size7) {
                            Object obj7 = arrayList5.get(i38);
                            rVar2 = (r) obj7;
                            if (rVar2.f36327a < ((r) kVar2.first()).f36327a) {
                            }
                        }
                        arrayList6 = arrayList12;
                    }
                    qVar = new q(rVar111, i22, z12, f12, i0Var2, f11, z19, arrayList6, i76, i78, iC, iD4);
                }
                q qVar3 = qVar;
                vVar.g(qVar3, z0Var.V(), false);
                return qVar3;
            } catch (Throwable th2) {
                v0.g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            gVarH.c();
            throw th3;
        }
    }
}
