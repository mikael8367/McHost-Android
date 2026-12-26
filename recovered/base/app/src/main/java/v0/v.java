package v0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import l0.b2;
import l0.o0;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f33973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q.o f33975c;
    public int j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33976d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q5.j f33977e = new q5.j(29);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q.p f33978f = new q.p();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q.q f33979g = new q.q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n0.f f33980h = new n0.f(new l0.a0[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0.n f33981i = new l0.n(this, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q5.j f33982k = new q5.j(29);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f33983l = new HashMap();

    public v(kg.c cVar) {
        this.f33973a = cVar;
    }

    public final void a(Object obj, u.c cVar, kg.a aVar) {
        boolean z2;
        int i4;
        int i10;
        Object obj2 = this.f33974b;
        q.o oVar = this.f33975c;
        int i11 = this.f33976d;
        this.f33974b = obj;
        this.f33975c = (q.o) this.f33978f.e(obj);
        if (this.f33976d == -1) {
            this.f33976d = m.j().d();
        }
        l0.n nVar = this.f33981i;
        n0.f fVarC = l0.p.C();
        boolean z8 = true;
        try {
            fVarC.b(nVar);
            s.d(aVar, cVar);
            fVarC.m(fVarC.f28283c - 1);
            Object obj3 = this.f33974b;
            kotlin.jvm.internal.m.c(obj3);
            int i12 = this.f33976d;
            q.o oVar2 = this.f33975c;
            if (oVar2 != null) {
                long[] jArr = oVar2.f30097a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j = jArr[i13];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            z2 = z8;
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    i10 = i14;
                                    Object obj4 = oVar2.f30098b[i17];
                                    i4 = i16;
                                    boolean z10 = oVar2.f30099c[i17] != i12 ? z2 : false;
                                    if (z10) {
                                        d(obj3, obj4);
                                    }
                                    if (z10) {
                                        oVar2.e(i17);
                                    }
                                } else {
                                    i4 = i16;
                                    i10 = i14;
                                }
                                j >>= i10;
                                i16 = i4 + 1;
                                i14 = i10;
                            }
                            if (i15 != i14) {
                                break;
                            }
                        } else {
                            z2 = z8;
                        }
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                        z8 = z2;
                    }
                }
            }
            this.f33974b = obj2;
            this.f33975c = oVar;
            this.f33976d = i11;
        } catch (Throwable th2) {
            fVarC.m(fVarC.f28283c - 1);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x027e A[DONT_INVERT, PHI: r22
      0x027e: PHI (r22v34 boolean) = (r22v33 boolean), (r22v35 boolean) binds: [B:100:0x0255, B:108:0x027c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0280 A[LOOP:5: B:99:0x024b->B:110:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x03a6 A[DONT_INVERT, PHI: r22
      0x03a6: PHI (r22v21 boolean) = (r22v20 boolean), (r22v22 boolean) binds: [B:150:0x0374, B:160:0x03a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x03a8 A[LOOP:15: B:149:0x0368->B:162:0x03a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x0469 A[DONT_INVERT, PHI: r22
      0x0469: PHI (r22v11 boolean) = (r22v10 boolean), (r22v12 boolean) binds: [B:188:0x0440, B:196:0x0467] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x046b A[LOOP:19: B:187:0x0436->B:198:0x046b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0478  */
    /* JADX WARN: Code duplicated, block: B:219:0x04ce A[DONT_INVERT, PHI: r22
      0x04ce: PHI (r22v5 boolean) = (r22v4 boolean), (r22v6 boolean) binds: [B:210:0x04a5, B:218:0x04cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:220:0x04d0 A[LOOP:17: B:209:0x049b->B:220:0x04d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x0288 A[EDGE_INSN: B:276:0x0288->B:112:0x0288 BREAK  A[LOOP:5: B:99:0x024b->B:110:0x0280], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0144 A[EDGE_INSN: B:281:0x0144->B:54:0x0144 BREAK  A[LOOP:3: B:38:0x00e9->B:50:0x0125], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x022e A[EDGE_INSN: B:289:0x022e->B:92:0x022e BREAK  A[LOOP:7: B:77:0x01dd->B:88:0x0212], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x04d8 A[EDGE_INSN: B:303:0x04d8->B:222:0x04d8 BREAK  A[LOOP:17: B:209:0x049b->B:220:0x04d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x03bc A[EDGE_INSN: B:308:0x03bc->B:165:0x03bc BREAK  A[LOOP:15: B:149:0x0368->B:162:0x03a8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x047e A[EDGE_INSN: B:314:0x047e->B:202:0x047e BREAK  A[LOOP:19: B:187:0x0436->B:198:0x046b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0123 A[DONT_INVERT, PHI: r22
      0x0123: PHI (r22v51 boolean) = (r22v50 boolean), (r22v52 boolean) binds: [B:39:0x00f7, B:48:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0125 A[LOOP:3: B:38:0x00e9->B:50:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0210 A[DONT_INVERT, PHI: r22
      0x0210: PHI (r22v40 boolean) = (r22v39 boolean), (r22v41 boolean) binds: [B:78:0x01e7, B:86:0x020e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0212 A[LOOP:7: B:77:0x01dd->B:88:0x0212, LOOP_END] */
    public final boolean b(Set set) {
        char c10;
        long j;
        boolean z2;
        Iterator it;
        String str;
        Object objE;
        Object[] objArr;
        Iterator it2;
        String str2;
        int i4;
        Object[] objArr2;
        long j10;
        n0.f fVar;
        Object[] objArr3;
        int i10;
        q.o oVar;
        int i11;
        o0 o0Var;
        Object[] objArr4;
        q5.j jVar;
        HashMap map;
        int i12;
        int i13;
        Object obj;
        Object objE2;
        HashMap map2;
        long j11;
        Object[] objArr5;
        q5.j jVar2;
        HashMap map3;
        int i14;
        o0 o0Var2 = o0.f26392e;
        boolean z8 = set instanceof n0.b;
        String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        n0.f fVar2 = this.f33980h;
        int i15 = 2;
        q5.j jVar3 = this.f33982k;
        HashMap map4 = this.f33983l;
        q5.j jVar4 = this.f33977e;
        q.q qVar = this.f33979g;
        if (z8) {
            n0.b bVar = (n0.b) set;
            Object[] objArr6 = bVar.f28274b;
            int i16 = bVar.f28273a;
            int i17 = 0;
            z2 = false;
            c10 = 7;
            while (i17 < i16) {
                Object obj2 = objArr6[i17];
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                if (!(obj2 instanceof a0) || ((a0) obj2).f(i15)) {
                    if (!((q.p) jVar3.f30337b).b(obj2) || (objE2 = ((q.p) jVar3.f30337b).e(obj2)) == null) {
                        i11 = i16;
                        o0Var = o0Var2;
                        objArr4 = objArr6;
                        jVar = jVar3;
                        map = map4;
                        i12 = i17;
                        i13 = i15;
                        obj = obj2;
                    } else if (objE2 instanceof q.q) {
                        q.q qVar2 = (q.q) objE2;
                        Object[] objArr7 = qVar2.f30110b;
                        long[] jArr = qVar2.f30109a;
                        i13 = i15;
                        int length = jArr.length - 2;
                        i11 = i16;
                        o0Var = o0Var2;
                        if (length >= 0) {
                            int i18 = 0;
                            while (true) {
                                int i19 = 8;
                                long j12 = jArr[i18];
                                obj = obj2;
                                long[] jArr2 = jArr;
                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i20 = 8 - ((~(i18 - length)) >>> 31);
                                    int i21 = 0;
                                    while (i21 < i20) {
                                        if ((j12 & 255) < 128) {
                                            j11 = j12;
                                            l0.a0 a0Var = (l0.a0) objArr7[(i18 << 3) + i21];
                                            kotlin.jvm.internal.m.d(a0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                            Object obj3 = map4.get(a0Var);
                                            objArr5 = objArr6;
                                            b2 b2Var = a0Var.f26226c;
                                            if (b2Var == null) {
                                                b2Var = o0Var;
                                            }
                                            i14 = i17;
                                            if (b2Var.a(a0Var.i().f26482f, obj3)) {
                                                jVar2 = jVar3;
                                                map3 = map4;
                                                fVar2.b(a0Var);
                                            } else {
                                                Object objE3 = ((q.p) jVar4.f30337b).e(a0Var);
                                                if (objE3 == null) {
                                                    jVar2 = jVar3;
                                                    map3 = map4;
                                                } else if (objE3 instanceof q.q) {
                                                    q.q qVar3 = (q.q) objE3;
                                                    Object[] objArr8 = qVar3.f30110b;
                                                    long[] jArr3 = qVar3.f30109a;
                                                    int length2 = jArr3.length - 2;
                                                    if (length2 >= 0) {
                                                        jVar2 = jVar3;
                                                        map3 = map4;
                                                        int i22 = 0;
                                                        while (true) {
                                                            long j13 = jArr3[i22];
                                                            long[] jArr4 = jArr3;
                                                            Object[] objArr9 = objArr8;
                                                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                if (i22 != length2) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i22++;
                                                                objArr8 = objArr9;
                                                                jArr3 = jArr4;
                                                                i19 = 8;
                                                            } else {
                                                                int i23 = 8 - ((~(i22 - length2)) >>> 31);
                                                                for (int i24 = 0; i24 < i23; i24++) {
                                                                    if ((j13 & 255) < 128) {
                                                                        qVar.a(objArr9[(i22 << 3) + i24]);
                                                                        z2 = true;
                                                                    }
                                                                    j13 >>= i19;
                                                                }
                                                                if (i23 != i19) {
                                                                    break;
                                                                }
                                                                if (i22 != length2) {
                                                                    break;
                                                                }
                                                                i22++;
                                                                objArr8 = objArr9;
                                                                jArr3 = jArr4;
                                                                i19 = 8;
                                                            }
                                                        }
                                                    } else {
                                                        jVar2 = jVar3;
                                                        map3 = map4;
                                                    }
                                                } else {
                                                    jVar2 = jVar3;
                                                    map3 = map4;
                                                    qVar.a(objE3);
                                                    z2 = true;
                                                }
                                            }
                                        } else {
                                            j11 = j12;
                                            objArr5 = objArr6;
                                            jVar2 = jVar3;
                                            map3 = map4;
                                            i14 = i17;
                                        }
                                        i21++;
                                        i19 = 8;
                                        j12 = j11 >> 8;
                                        objArr6 = objArr5;
                                        i17 = i14;
                                        jVar3 = jVar2;
                                        map4 = map3;
                                    }
                                    objArr4 = objArr6;
                                    jVar = jVar3;
                                    map2 = map4;
                                    i12 = i17;
                                    if (i20 != i19) {
                                        break;
                                    }
                                } else {
                                    objArr4 = objArr6;
                                    jVar = jVar3;
                                    map2 = map4;
                                    i12 = i17;
                                }
                                if (i18 == length) {
                                    break;
                                }
                                i18++;
                                obj2 = obj;
                                jArr = jArr2;
                                objArr6 = objArr4;
                                i17 = i12;
                                jVar3 = jVar;
                                map4 = map2;
                            }
                        } else {
                            objArr4 = objArr6;
                            jVar = jVar3;
                            map2 = map4;
                            i12 = i17;
                            obj = obj2;
                        }
                        map = map2;
                    } else {
                        i11 = i16;
                        o0Var = o0Var2;
                        objArr4 = objArr6;
                        jVar = jVar3;
                        i12 = i17;
                        i13 = i15;
                        obj = obj2;
                        l0.a0 a0Var2 = (l0.a0) objE2;
                        map = map4;
                        Object obj4 = map.get(a0Var2);
                        b2 b2Var2 = a0Var2.f26226c;
                        if (b2Var2 == null) {
                            b2Var2 = o0Var;
                        }
                        if (b2Var2.a(a0Var2.i().f26482f, obj4)) {
                            fVar2.b(a0Var2);
                        } else {
                            Object objE4 = ((q.p) jVar4.f30337b).e(a0Var2);
                            if (objE4 != null) {
                                if (objE4 instanceof q.q) {
                                    q.q qVar4 = (q.q) objE4;
                                    Object[] objArr10 = qVar4.f30110b;
                                    long[] jArr5 = qVar4.f30109a;
                                    int length3 = jArr5.length - 2;
                                    if (length3 >= 0) {
                                        int i25 = 0;
                                        while (true) {
                                            long j14 = jArr5[i25];
                                            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i25 != length3) {
                                                    break;
                                                    break;
                                                }
                                                i25++;
                                            } else {
                                                int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                                for (int i27 = 0; i27 < i26; i27++) {
                                                    if ((j14 & 255) < 128) {
                                                        qVar.a(objArr10[(i25 << 3) + i27]);
                                                        z2 = true;
                                                    }
                                                    j14 >>= 8;
                                                }
                                                if (i26 != 8) {
                                                    break;
                                                }
                                                if (i25 != length3) {
                                                    break;
                                                }
                                                i25++;
                                            }
                                        }
                                    }
                                } else {
                                    qVar.a(objE4);
                                    z2 = true;
                                }
                            }
                        }
                    }
                    Object objE5 = ((q.p) jVar4.f30337b).e(obj);
                    if (objE5 != null) {
                        if (objE5 instanceof q.q) {
                            q.q qVar5 = (q.q) objE5;
                            Object[] objArr11 = qVar5.f30110b;
                            long[] jArr6 = qVar5.f30109a;
                            int length4 = jArr6.length - 2;
                            if (length4 >= 0) {
                                int i28 = 0;
                                while (true) {
                                    long j15 = jArr6[i28];
                                    if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i28 != length4) {
                                            break;
                                            break;
                                        }
                                        i28++;
                                    } else {
                                        int i29 = 8 - ((~(i28 - length4)) >>> 31);
                                        for (int i30 = 0; i30 < i29; i30++) {
                                            if ((j15 & 255) < 128) {
                                                qVar.a(objArr11[(i28 << 3) + i30]);
                                                z2 = true;
                                            }
                                            j15 >>= 8;
                                        }
                                        if (i29 != 8) {
                                            break;
                                        }
                                        if (i28 != length4) {
                                            break;
                                        }
                                        i28++;
                                    }
                                }
                            }
                        } else {
                            qVar.a(objE5);
                            z2 = true;
                        }
                    }
                } else {
                    i11 = i16;
                    o0Var = o0Var2;
                    objArr4 = objArr6;
                    jVar = jVar3;
                    map = map4;
                    i12 = i17;
                    i13 = i15;
                }
                i17 = i12 + 1;
                i16 = i11;
                map4 = map;
                i15 = i13;
                o0Var2 = o0Var;
                objArr6 = objArr4;
                jVar3 = jVar;
            }
            j = -9187201950435737472L;
        } else {
            q5.j jVar5 = jVar3;
            int i31 = 2;
            c10 = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z2 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof a0) || ((a0) next).f(i31)) {
                    q5.j jVar6 = jVar5;
                    if (!((q.p) jVar6.f30337b).b(next) || (objE = ((q.p) jVar6.f30337b).e(next)) == null) {
                        it = it3;
                        str = str3;
                        jVar5 = jVar6;
                    } else if (objE instanceof q.q) {
                        q.q qVar6 = (q.q) objE;
                        Object[] objArr12 = qVar6.f30110b;
                        long[] jArr7 = qVar6.f30109a;
                        int length5 = jArr7.length - 2;
                        if (length5 >= 0) {
                            int i32 = 0;
                            while (true) {
                                long j16 = jArr7[i32];
                                jVar5 = jVar6;
                                long[] jArr8 = jArr7;
                                if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i33 = 8 - ((~(i32 - length5)) >>> 31);
                                    int i34 = 0;
                                    while (i34 < i33) {
                                        if ((j16 & 255) < 128) {
                                            it2 = it3;
                                            l0.a0 a0Var3 = (l0.a0) objArr12[(i32 << 3) + i34];
                                            kotlin.jvm.internal.m.d(a0Var3, str3);
                                            str2 = str3;
                                            Object obj5 = map4.get(a0Var3);
                                            i4 = i34;
                                            b2 b2Var3 = a0Var3.f26226c;
                                            if (b2Var3 == null) {
                                                b2Var3 = o0Var2;
                                            }
                                            objArr2 = objArr12;
                                            if (b2Var3.a(a0Var3.i().f26482f, obj5)) {
                                                j10 = j16;
                                                fVar2.b(a0Var3);
                                            } else {
                                                Object objE6 = ((q.p) jVar4.f30337b).e(a0Var3);
                                                if (objE6 != null) {
                                                    if (objE6 instanceof q.q) {
                                                        q.q qVar7 = (q.q) objE6;
                                                        Object[] objArr13 = qVar7.f30110b;
                                                        long[] jArr9 = qVar7.f30109a;
                                                        int length6 = jArr9.length - 2;
                                                        if (length6 >= 0) {
                                                            j10 = j16;
                                                            int i35 = 0;
                                                            while (true) {
                                                                long j17 = jArr9[i35];
                                                                long[] jArr10 = jArr9;
                                                                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    if (i35 != length6) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i35++;
                                                                    jArr9 = jArr10;
                                                                } else {
                                                                    int i36 = 8 - ((~(i35 - length6)) >>> 31);
                                                                    for (int i37 = 0; i37 < i36; i37++) {
                                                                        if ((j17 & 255) < 128) {
                                                                            qVar.a(objArr13[(i35 << 3) + i37]);
                                                                            z2 = true;
                                                                        }
                                                                        j17 >>= 8;
                                                                    }
                                                                    if (i36 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i35 != length6) {
                                                                        break;
                                                                    }
                                                                    i35++;
                                                                    jArr9 = jArr10;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        j10 = j16;
                                                        qVar.a(objE6);
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                            i34 = i4 + 1;
                                            j16 = j10 >> 8;
                                            str3 = str2;
                                            objArr12 = objArr2;
                                            it3 = it2;
                                        } else {
                                            it2 = it3;
                                            str2 = str3;
                                            i4 = i34;
                                            objArr2 = objArr12;
                                        }
                                        j10 = j16;
                                        i34 = i4 + 1;
                                        j16 = j10 >> 8;
                                        str3 = str2;
                                        objArr12 = objArr2;
                                        it3 = it2;
                                    }
                                    it = it3;
                                    str = str3;
                                    objArr = objArr12;
                                    if (i33 != 8) {
                                        break;
                                    }
                                } else {
                                    it = it3;
                                    str = str3;
                                    objArr = objArr12;
                                }
                                if (i32 == length5) {
                                    break;
                                }
                                i32++;
                                it3 = it;
                                jArr7 = jArr8;
                                str3 = str;
                                objArr12 = objArr;
                                jVar6 = jVar5;
                            }
                        } else {
                            it = it3;
                            str = str3;
                            jVar5 = jVar6;
                        }
                    } else {
                        it = it3;
                        str = str3;
                        jVar5 = jVar6;
                        l0.a0 a0Var4 = (l0.a0) objE;
                        Object obj6 = map4.get(a0Var4);
                        b2 b2Var4 = a0Var4.f26226c;
                        if (b2Var4 == null) {
                            b2Var4 = o0Var2;
                        }
                        if (b2Var4.a(a0Var4.i().f26482f, obj6)) {
                            fVar2.b(a0Var4);
                        } else {
                            Object objE7 = ((q.p) jVar4.f30337b).e(a0Var4);
                            if (objE7 != null) {
                                if (objE7 instanceof q.q) {
                                    q.q qVar8 = (q.q) objE7;
                                    Object[] objArr14 = qVar8.f30110b;
                                    long[] jArr11 = qVar8.f30109a;
                                    int length7 = jArr11.length - 2;
                                    if (length7 >= 0) {
                                        int i38 = 0;
                                        while (true) {
                                            long j18 = jArr11[i38];
                                            if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i38 != length7) {
                                                    break;
                                                    break;
                                                }
                                                i38++;
                                            } else {
                                                int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                                for (int i40 = 0; i40 < i39; i40++) {
                                                    if ((j18 & 255) < 128) {
                                                        qVar.a(objArr14[(i38 << 3) + i40]);
                                                        z2 = true;
                                                    }
                                                    j18 >>= 8;
                                                }
                                                if (i39 != 8) {
                                                    break;
                                                }
                                                if (i38 != length7) {
                                                    break;
                                                }
                                                i38++;
                                            }
                                        }
                                    }
                                } else {
                                    qVar.a(objE7);
                                    z2 = true;
                                }
                            }
                        }
                    }
                    Object objE8 = ((q.p) jVar4.f30337b).e(next);
                    if (objE8 != null) {
                        if (objE8 instanceof q.q) {
                            q.q qVar9 = (q.q) objE8;
                            Object[] objArr15 = qVar9.f30110b;
                            long[] jArr12 = qVar9.f30109a;
                            int length8 = jArr12.length - 2;
                            if (length8 >= 0) {
                                int i41 = 0;
                                while (true) {
                                    long j19 = jArr12[i41];
                                    if ((((~j19) << 7) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i41 != length8) {
                                            break;
                                            break;
                                        }
                                        i41++;
                                    } else {
                                        int i42 = 8 - ((~(i41 - length8)) >>> 31);
                                        for (int i43 = 0; i43 < i42; i43++) {
                                            if ((j19 & 255) < 128) {
                                                qVar.a(objArr15[(i41 << 3) + i43]);
                                                z2 = true;
                                            }
                                            j19 >>= 8;
                                        }
                                        if (i42 != 8) {
                                            break;
                                        }
                                        if (i41 != length8) {
                                            break;
                                        }
                                        i41++;
                                    }
                                }
                            }
                        } else {
                            qVar.a(objE8);
                            z2 = true;
                        }
                    }
                } else {
                    it = it3;
                    str = str3;
                }
                i31 = 2;
                it3 = it;
                str3 = str;
            }
        }
        if (!fVar2.k()) {
            return z2;
        }
        int i44 = fVar2.f28283c;
        if (i44 > 0) {
            Object[] objArr16 = fVar2.f28281a;
            int i45 = 0;
            while (true) {
                l0.a0 a0Var5 = (l0.a0) objArr16[i45];
                int iD = m.j().d();
                Object objE9 = ((q.p) jVar4.f30337b).e(a0Var5);
                if (objE9 != null) {
                    boolean z10 = objE9 instanceof q.q;
                    q.p pVar = this.f33978f;
                    if (z10) {
                        q.q qVar10 = (q.q) objE9;
                        Object[] objArr17 = qVar10.f30110b;
                        long[] jArr13 = qVar10.f30109a;
                        int length9 = jArr13.length - 2;
                        if (length9 >= 0) {
                            int i46 = 0;
                            while (true) {
                                long j20 = jArr13[i46];
                                objArr3 = objArr16;
                                i10 = i45;
                                if ((((~j20) << c10) & j20 & j) != j) {
                                    int i47 = 8 - ((~(i46 - length9)) >>> 31);
                                    int i48 = 0;
                                    while (i48 < i47) {
                                        if ((j20 & 255) < 128) {
                                            Object obj7 = objArr17[(i46 << 3) + i48];
                                            q.o oVar2 = (q.o) pVar.e(obj7);
                                            if (oVar2 == null) {
                                                oVar = new q.o();
                                                pVar.i(obj7, oVar);
                                            } else {
                                                oVar = oVar2;
                                            }
                                            c(a0Var5, iD, obj7, oVar);
                                        }
                                        j20 >>= 8;
                                        i48++;
                                        fVar2 = fVar2;
                                    }
                                    fVar = fVar2;
                                    if (i47 != 8) {
                                        break;
                                    }
                                } else {
                                    fVar = fVar2;
                                }
                                if (i46 == length9) {
                                    break;
                                }
                                i46++;
                                i45 = i10;
                                objArr16 = objArr3;
                                fVar2 = fVar;
                            }
                        } else {
                            objArr3 = objArr16;
                            i10 = i45;
                            fVar = fVar2;
                        }
                    } else {
                        objArr3 = objArr16;
                        i10 = i45;
                        fVar = fVar2;
                        q.o oVar3 = (q.o) pVar.e(objE9);
                        if (oVar3 == null) {
                            oVar3 = new q.o();
                            pVar.i(objE9, oVar3);
                        }
                        c(a0Var5, iD, objE9, oVar3);
                    }
                } else {
                    objArr3 = objArr16;
                    i10 = i45;
                    fVar = fVar2;
                }
                int i49 = i10 + 1;
                if (i49 >= i44) {
                    break;
                }
                i45 = i49;
                objArr16 = objArr3;
                fVar2 = fVar;
            }
        } else {
            fVar = fVar2;
        }
        fVar.f();
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    public final void c(Object obj, int i4, Object obj2, q.o oVar) {
        int i10;
        if (this.j > 0) {
            return;
        }
        int iB = oVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i10 = -1;
        } else {
            i10 = oVar.f30099c[iB];
        }
        oVar.f30098b[iB] = obj;
        oVar.f30099c[iB] = i4;
        if ((obj instanceof l0.a0) && i10 != i4) {
            l0.z zVarI = ((l0.a0) obj).i();
            this.f33983l.put(obj, zVarI.f26482f);
            q.o oVar2 = zVarI.f26481e;
            q5.j jVar = this.f33982k;
            jVar.q(obj);
            Object[] objArr = oVar2.f30098b;
            long[] jArr = oVar2.f30097a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j = jArr[i11];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((j & 255) < 128) {
                                z zVar = (z) objArr[(i11 << 3) + i13];
                                if (zVar instanceof a0) {
                                    ((a0) zVar).g(2);
                                }
                                jVar.l(zVar, obj);
                            }
                            j >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        if (i10 == -1) {
            if (obj instanceof a0) {
                ((a0) obj).g(2);
            }
            this.f33977e.l(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        q5.j jVar = this.f33977e;
        jVar.p(obj2, obj);
        if (!(obj2 instanceof l0.a0) || ((q.p) jVar.f30337b).b(obj2)) {
            return;
        }
        this.f33982k.q(obj2);
        this.f33983l.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[LOOP:2: B:16:0x0066->B:28:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[EDGE_INSN: B:48:0x00b0->B:30:0x00b0 BREAK  A[LOOP:2: B:16:0x0066->B:28:0x00a1], SYNTHETIC] */
    public final void e() {
        long[] jArr;
        long[] jArr2;
        long j;
        char c10;
        long j10;
        int i4;
        boolean z2;
        q.p pVar = this.f33978f;
        long[] jArr3 = pVar.f30103a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j11 = jArr3[i10];
            char c11 = 7;
            long j12 = -9187201950435737472L;
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j11 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        c10 = c11;
                        Object obj = pVar.f30104b[i14];
                        j10 = j12;
                        q.o oVar = (q.o) pVar.f30105c[i14];
                        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        boolean zP = ((c1) obj).p();
                        if (zP) {
                            jArr2 = jArr3;
                            j = j11;
                            z2 = zP;
                        } else {
                            Object[] objArr = oVar.f30098b;
                            int[] iArr = oVar.f30099c;
                            long[] jArr4 = oVar.f30097a;
                            int i15 = i11;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j11;
                                int i16 = 0;
                                while (true) {
                                    long j13 = jArr4[i16];
                                    long[] jArr5 = jArr4;
                                    z2 = zP;
                                    if ((((~j13) << c10) & j13 & j10) == j10) {
                                        if (i16 != length2) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                        zP = z2;
                                        jArr4 = jArr5;
                                        i15 = 8;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j13 & 255) < 128) {
                                                int i19 = (i16 << 3) + i18;
                                                Object obj2 = objArr[i19];
                                                int i20 = iArr[i19];
                                                d(obj, obj2);
                                            }
                                            j13 >>= i15;
                                        }
                                        if (i17 != i15) {
                                            break;
                                        }
                                        if (i16 != length2) {
                                            break;
                                        }
                                        i16++;
                                        zP = z2;
                                        jArr4 = jArr5;
                                        i15 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j11;
                                z2 = zP;
                            }
                        }
                        if (!z2) {
                            pVar.h(i14);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j11;
                        c10 = c11;
                        j10 = j12;
                        i4 = i11;
                    }
                    i13++;
                    i11 = i4;
                    j11 = j >> i4;
                    c11 = c10;
                    j12 = j10;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i12 != i11) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i10 == length) {
                return;
            }
            i10++;
            jArr3 = jArr;
        }
    }
}
