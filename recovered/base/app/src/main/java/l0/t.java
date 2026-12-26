package l0;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t implements q {
    public final q5.j C;
    public final HashSet D;
    public final q5.j E;
    public final xc.c F;
    public final xc.c G;
    public final q5.j H;
    public com.google.android.gms.common.api.internal.j0 I;
    public boolean J;
    public final o0 K;
    public final o L;
    public boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f26422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.e f26423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f26424c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f26425d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f26426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t1 f26427f;

    public t(r rVar, k9.e eVar) {
        this.f26422a = rVar;
        this.f26423b = eVar;
        HashSet hashSet = new HashSet();
        this.f26426e = hashSet;
        t1 t1Var = new t1();
        this.f26427f = t1Var;
        this.C = new q5.j(29);
        this.D = new HashSet();
        this.E = new q5.j(29);
        xc.c cVar = new xc.c(27);
        this.F = cVar;
        xc.c cVar2 = new xc.c(27);
        this.G = cVar2;
        this.H = new q5.j(29);
        this.I = new com.google.android.gms.common.api.internal.j0(8, (byte) 0);
        this.K = new o0(5);
        o oVar = new o(eVar, rVar, t1Var, hashSet, cVar, cVar2, this);
        rVar.j(oVar);
        this.L = oVar;
        t0.a aVar = h.f26284a;
    }

    public final void a() {
        this.f26424c.set(null);
        ((m0.a0) this.F.f35910b).b();
        ((m0.a0) this.G.f35910b).b();
        this.f26426e.clear();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    public final HashSet b(HashSet hashSet, Object obj, boolean z2) {
        int i4;
        Object objE = ((q.p) this.C.f30337b).e(obj);
        if (objE != null) {
            boolean z8 = objE instanceof q.q;
            HashSet hashSet2 = this.D;
            q5.j jVar = this.H;
            if (z8) {
                q.q qVar = (q.q) objE;
                Object[] objArr = qVar.f30110b;
                long[] jArr = qVar.f30109a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    HashSet hashSet3 = hashSet;
                    int i10 = 0;
                    while (true) {
                        long j = jArr[i10];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j & 255) < 128) {
                                    i1 i1Var = (i1) objArr[(i10 << 3) + i13];
                                    if (jVar.p(obj, i1Var)) {
                                        i4 = i11;
                                    } else {
                                        i4 = i11;
                                        if (i1Var.b(obj) != 1) {
                                            if (i1Var.f26299g == null || z2) {
                                                if (hashSet3 == null) {
                                                    hashSet3 = new HashSet();
                                                }
                                                hashSet3.add(i1Var);
                                            } else {
                                                hashSet2.add(i1Var);
                                            }
                                        }
                                    }
                                } else {
                                    i4 = i11;
                                }
                                j >>= i4;
                                i13++;
                                i11 = i4;
                            }
                            if (i12 != i11) {
                                return hashSet3;
                            }
                        }
                        if (i10 == length) {
                            return hashSet3;
                        }
                        i10++;
                    }
                }
            } else {
                i1 i1Var2 = (i1) objE;
                if (!jVar.p(obj, i1Var2) && i1Var2.b(obj) != 1) {
                    if (i1Var2.f26299g != null && !z2) {
                        hashSet2.add(i1Var2);
                        return hashSet;
                    }
                    HashSet hashSet4 = hashSet == null ? new HashSet() : hashSet;
                    hashSet4.add(i1Var2);
                    return hashSet4;
                }
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa A[LOOP:9: B:138:0x02a5->B:156:0x02fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x00a6 A[EDGE_INSN: B:177:0x00a6->B:29:0x00a6 BREAK  A[LOOP:1: B:17:0x005d->B:27:0x0091], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0307 A[EDGE_INSN: B:197:0x0307->B:158:0x0307 BREAK  A[LOOP:9: B:138:0x02a5->B:156:0x02fa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x00c8 A[EDGE_INSN: B:211:0x00c8->B:206:0x00c8 BREAK  A[LOOP:12: B:44:0x00fc->B:54:0x012b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x008f A[DONT_INVERT, PHI: r5
      0x008f: PHI (r5v16 java.util.HashSet) = (r5v15 java.util.HashSet), (r5v17 java.util.HashSet) binds: [B:18:0x0069, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[LOOP:1: B:17:0x005d->B:27:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 A[DONT_INVERT, PHI: r5
      0x0129: PHI (r5v5 java.util.HashSet) = (r5v4 java.util.HashSet), (r5v6 java.util.HashSet) binds: [B:45:0x0106, B:52:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x012b A[LOOP:12: B:44:0x00fc->B:54:0x012b, LOOP_END] */
    public final void c(Set set, boolean z2) {
        long j;
        long j10;
        char c10;
        long j11;
        HashSet hashSetB;
        long[] jArr;
        long[] jArr2;
        int i4;
        long j12;
        boolean zContains;
        int i10;
        long j13;
        long[] jArr3;
        long[] jArr4;
        long j14;
        int i11;
        int i12;
        boolean z8;
        boolean zG;
        long[] jArr5;
        long j15;
        int i13;
        boolean z10 = set instanceof n0.b;
        q5.j jVar = this.E;
        int i14 = 8;
        Object obj = null;
        if (z10) {
            n0.b bVar = (n0.b) set;
            Object[] objArr = bVar.f28274b;
            int i15 = bVar.f28273a;
            hashSetB = null;
            int i16 = 0;
            j = 128;
            while (i16 < i15) {
                Object obj2 = objArr[i16];
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                if (obj2 instanceof i1) {
                    ((i1) obj2).b(obj);
                } else {
                    hashSetB = b(hashSetB, obj2, z2);
                    Object objE = ((q.p) jVar.f30337b).e(obj2);
                    if (objE != null) {
                        if (objE instanceof q.q) {
                            q.q qVar = (q.q) objE;
                            Object[] objArr2 = qVar.f30110b;
                            long[] jArr6 = qVar.f30109a;
                            int length = jArr6.length - 2;
                            if (length >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j16 = jArr6[i17];
                                    i13 = i16;
                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                                        for (int i19 = 0; i19 < i18; i19++) {
                                            if ((j16 & 255) < 128) {
                                                hashSetB = b(hashSetB, (a0) objArr2[(i17 << 3) + i19], z2);
                                            }
                                            j16 >>= 8;
                                        }
                                        if (i18 != 8) {
                                            break;
                                        }
                                        if (i17 != length) {
                                            break;
                                        }
                                        i17++;
                                        i16 = i13;
                                    } else if (i17 != length) {
                                        break;
                                        break;
                                    } else {
                                        i17++;
                                        i16 = i13;
                                    }
                                }
                            }
                        } else {
                            i13 = i16;
                            hashSetB = b(hashSetB, (a0) objE, z2);
                        }
                    }
                    i16 = i13 + 1;
                    obj = null;
                }
                i13 = i16;
                i16 = i13 + 1;
                obj = null;
            }
            j10 = 255;
            c10 = 7;
            j11 = -9187201950435737472L;
        } else {
            j = 128;
            j10 = 255;
            c10 = 7;
            j11 = -9187201950435737472L;
            hashSetB = null;
            for (Object obj3 : set) {
                if (obj3 instanceof i1) {
                    ((i1) obj3).b(null);
                } else {
                    hashSetB = b(hashSetB, obj3, z2);
                    Object objE2 = ((q.p) jVar.f30337b).e(obj3);
                    if (objE2 != null) {
                        if (objE2 instanceof q.q) {
                            q.q qVar2 = (q.q) objE2;
                            Object[] objArr3 = qVar2.f30110b;
                            long[] jArr7 = qVar2.f30109a;
                            int length2 = jArr7.length - 2;
                            if (length2 >= 0) {
                                int i20 = 0;
                                while (true) {
                                    long j17 = jArr7[i20];
                                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i20 != length2) {
                                            break;
                                            break;
                                        }
                                        i20++;
                                    } else {
                                        int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                        for (int i22 = 0; i22 < i21; i22++) {
                                            if ((j17 & 255) < 128) {
                                                hashSetB = b(hashSetB, (a0) objArr3[(i20 << 3) + i22], z2);
                                            }
                                            j17 >>= 8;
                                        }
                                        if (i21 != 8) {
                                            break;
                                        } else if (i20 != length2) {
                                            break;
                                        } else {
                                            i20++;
                                        }
                                    }
                                }
                            }
                        } else {
                            hashSetB = b(hashSetB, (a0) objE2, z2);
                        }
                    }
                }
            }
        }
        q5.j jVar2 = this.C;
        if (z2) {
            HashSet hashSet = this.D;
            if (!hashSet.isEmpty()) {
                q.p pVar = (q.p) jVar2.f30337b;
                long[] jArr8 = pVar.f30103a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i23 = 0;
                    while (true) {
                        long j18 = jArr8[i23];
                        if ((((~j18) << c10) & j18 & j11) != j11) {
                            int i24 = 8 - ((~(i23 - length3)) >>> 31);
                            int i25 = 0;
                            while (i25 < i24) {
                                if ((j18 & j10) < j) {
                                    int i26 = (i23 << 3) + i25;
                                    Object obj4 = pVar.f30104b[i26];
                                    Object obj5 = pVar.f30105c[i26];
                                    int i27 = i14;
                                    if (obj5 instanceof q.q) {
                                        q.q qVar3 = (q.q) obj5;
                                        Object[] objArr4 = qVar3.f30110b;
                                        long[] jArr9 = qVar3.f30109a;
                                        int length4 = jArr9.length - 2;
                                        if (length4 >= 0) {
                                            j14 = j18;
                                            int i28 = 0;
                                            while (true) {
                                                long j19 = jArr9[i28];
                                                i11 = i25;
                                                Object[] objArr5 = objArr4;
                                                if ((((~j19) << c10) & j19 & j11) != j11) {
                                                    int i29 = 8 - ((~(i28 - length4)) >>> 31);
                                                    int i30 = 0;
                                                    while (i30 < i29) {
                                                        if ((j19 & j10) < j) {
                                                            jArr5 = jArr8;
                                                            int i31 = (i28 << 3) + i30;
                                                            j15 = j19;
                                                            i1 i1Var = (i1) objArr5[i31];
                                                            if (hashSet.contains(i1Var) || (hashSetB != null && hashSetB.contains(i1Var))) {
                                                                qVar3.h(i31);
                                                            }
                                                        } else {
                                                            jArr5 = jArr8;
                                                            j15 = j19;
                                                        }
                                                        j19 = j15 >> i27;
                                                        i30++;
                                                        jArr8 = jArr5;
                                                    }
                                                    jArr4 = jArr8;
                                                    if (i29 != i27) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr8;
                                                }
                                                if (i28 == length4) {
                                                    break;
                                                }
                                                i28++;
                                                i25 = i11;
                                                objArr4 = objArr5;
                                                jArr8 = jArr4;
                                                i27 = 8;
                                            }
                                        } else {
                                            jArr4 = jArr8;
                                            j14 = j18;
                                            i11 = i25;
                                        }
                                        zG = qVar3.g();
                                    } else {
                                        jArr4 = jArr8;
                                        j14 = j18;
                                        i11 = i25;
                                        kotlin.jvm.internal.m.d(obj5, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                                        i1 i1Var2 = (i1) obj5;
                                        if (hashSet.contains(i1Var2)) {
                                            z8 = true;
                                        } else {
                                            if (hashSetB != null) {
                                                z8 = true;
                                                if (hashSetB.contains(i1Var2)) {
                                                }
                                            }
                                            zG = false;
                                        }
                                        zG = z8;
                                    }
                                    if (zG) {
                                        pVar.h(i26);
                                    }
                                    i12 = 8;
                                } else {
                                    jArr4 = jArr8;
                                    j14 = j18;
                                    i11 = i25;
                                    i12 = i14;
                                }
                                j18 = j14 >> i12;
                                i25 = i11 + 1;
                                i14 = i12;
                                jArr8 = jArr4;
                            }
                            jArr3 = jArr8;
                            if (i24 != i14) {
                                break;
                            }
                        } else {
                            jArr3 = jArr8;
                        }
                        if (i23 == length3) {
                            break;
                        }
                        i23++;
                        i14 = 8;
                        jArr8 = jArr3;
                    }
                }
                hashSet.clear();
                h();
                return;
            }
        }
        boolean z11 = true;
        if (hashSetB != null) {
            q.p pVar2 = (q.p) jVar2.f30337b;
            long[] jArr10 = pVar2.f30103a;
            int length5 = jArr10.length - 2;
            if (length5 >= 0) {
                int i32 = 0;
                while (true) {
                    long j20 = jArr10[i32];
                    if ((((~j20) << c10) & j20 & j11) != j11) {
                        int i33 = 8 - ((~(i32 - length5)) >>> 31);
                        int i34 = 0;
                        while (i34 < i33) {
                            if ((j20 & j10) < j ? z11 : false) {
                                int i35 = (i32 << 3) + i34;
                                Object obj6 = pVar2.f30104b[i35];
                                Object obj7 = pVar2.f30105c[i35];
                                if (obj7 instanceof q.q) {
                                    q.q qVar4 = (q.q) obj7;
                                    Object[] objArr6 = qVar4.f30110b;
                                    long[] jArr11 = qVar4.f30109a;
                                    int length6 = jArr11.length - 2;
                                    if (length6 >= 0) {
                                        j12 = j20;
                                        int i36 = 0;
                                        while (true) {
                                            long j21 = jArr11[i36];
                                            jArr2 = jArr10;
                                            i4 = length5;
                                            if ((((~j21) << c10) & j21 & j11) != j11) {
                                                int i37 = 8 - ((~(i36 - length6)) >>> 31);
                                                int i38 = 0;
                                                while (i38 < i37) {
                                                    if ((j21 & j10) < j) {
                                                        i10 = i38;
                                                        int i39 = (i36 << 3) + i10;
                                                        j13 = j21;
                                                        if (hashSetB.contains((i1) objArr6[i39])) {
                                                            qVar4.h(i39);
                                                        }
                                                    } else {
                                                        i10 = i38;
                                                        j13 = j21;
                                                    }
                                                    i38 = i10 + 1;
                                                    j21 = j13 >> 8;
                                                }
                                                if (i37 != 8) {
                                                    break;
                                                }
                                                if (i36 != length6) {
                                                    break;
                                                }
                                                i36++;
                                                length5 = i4;
                                                jArr10 = jArr2;
                                            } else if (i36 != length6) {
                                                break;
                                                break;
                                            } else {
                                                i36++;
                                                length5 = i4;
                                                jArr10 = jArr2;
                                            }
                                        }
                                    } else {
                                        jArr2 = jArr10;
                                        i4 = length5;
                                        j12 = j20;
                                    }
                                    zContains = qVar4.g();
                                } else {
                                    jArr2 = jArr10;
                                    i4 = length5;
                                    j12 = j20;
                                    kotlin.jvm.internal.m.d(obj7, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                                    zContains = hashSetB.contains((i1) obj7);
                                }
                                if (zContains) {
                                    pVar2.h(i35);
                                }
                            } else {
                                jArr2 = jArr10;
                                i4 = length5;
                                j12 = j20;
                            }
                            i34++;
                            j20 = j12 >> 8;
                            jArr10 = jArr2;
                            z11 = true;
                            length5 = i4;
                        }
                        jArr = jArr10;
                        int i40 = length5;
                        if (i33 != 8) {
                            break;
                        } else {
                            length5 = i40;
                        }
                    } else {
                        jArr = jArr10;
                    }
                    if (i32 == length5) {
                        break;
                    }
                    i32++;
                    jArr10 = jArr;
                    z11 = true;
                }
            }
            h();
        }
    }

    public final void d() {
        synchronized (this.f26425d) {
            try {
                e(this.F);
                n();
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f26426e.isEmpty()) {
                            HashSet hashSet = this.f26426e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        n1 n1Var = (n1) it.next();
                                        it.remove();
                                        n1Var.a();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                } catch (Exception e10) {
                    a();
                    throw e10;
                }
            }
        }
    }

    public final void e(xc.c cVar) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c10;
        long j10;
        int i4;
        boolean zG;
        long[] jArr3;
        k9.e eVar = this.f26423b;
        xc.c cVar2 = this.G;
        we.d dVar = new we.d(this.f26426e);
        try {
            if (((m0.a0) cVar.f35910b).d()) {
                if (((m0.a0) cVar2.f35910b).d()) {
                    dVar.k();
                    return;
                }
                return;
            }
            Trace.beginSection("Compose:applyChanges");
            try {
                w1 w1VarE = this.f26427f.e();
                try {
                    ((m0.a0) cVar.f35910b).c(eVar, w1VarE, dVar);
                    w1VarE.e();
                    eVar.o();
                    Trace.endSection();
                    dVar.l();
                    ArrayList arrayList = (ArrayList) dVar.f34993e;
                    int i10 = 0;
                    if (!arrayList.isEmpty()) {
                        Trace.beginSection("Compose:sideeffects");
                        try {
                            int size = arrayList.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                ((kg.a) arrayList.get(i11)).invoke();
                            }
                            arrayList.clear();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                    if (this.J) {
                        Trace.beginSection("Compose:unobserve");
                        try {
                            this.J = false;
                            q.p pVar = (q.p) this.C.f30337b;
                            long[] jArr4 = pVar.f30103a;
                            int length = jArr4.length - 2;
                            if (length >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr4[i12];
                                    char c11 = 7;
                                    long j12 = -9187201950435737472L;
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8;
                                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                                        int i15 = i10;
                                        while (i15 < i14) {
                                            if ((j11 & 255) < 128) {
                                                int i16 = (i12 << 3) + i15;
                                                c10 = c11;
                                                Object obj = pVar.f30104b[i16];
                                                Object obj2 = pVar.f30105c[i16];
                                                j10 = j12;
                                                if (obj2 instanceof q.q) {
                                                    q.q qVar = (q.q) obj2;
                                                    Object[] objArr = qVar.f30110b;
                                                    long[] jArr5 = qVar.f30109a;
                                                    int i17 = i13;
                                                    int length2 = jArr5.length - 2;
                                                    if (length2 >= 0) {
                                                        j = j11;
                                                        int i18 = 0;
                                                        while (true) {
                                                            long j13 = jArr5[i18];
                                                            Object[] objArr2 = objArr;
                                                            long[] jArr6 = jArr5;
                                                            if ((((~j13) << c10) & j13 & j10) != j10) {
                                                                int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                                int i20 = 0;
                                                                while (i20 < i19) {
                                                                    if ((j13 & 255) < 128) {
                                                                        jArr3 = jArr4;
                                                                        int i21 = (i18 << 3) + i20;
                                                                        if (!((i1) objArr2[i21]).a()) {
                                                                            qVar.h(i21);
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr4;
                                                                    }
                                                                    j13 >>= i17;
                                                                    i20++;
                                                                    jArr4 = jArr3;
                                                                }
                                                                jArr2 = jArr4;
                                                                if (i19 != i17) {
                                                                    break;
                                                                }
                                                            } else {
                                                                jArr2 = jArr4;
                                                            }
                                                            if (i18 == length2) {
                                                                break;
                                                            }
                                                            i18++;
                                                            objArr = objArr2;
                                                            jArr5 = jArr6;
                                                            jArr4 = jArr2;
                                                            i17 = 8;
                                                        }
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j = j11;
                                                    }
                                                    zG = qVar.g();
                                                } else {
                                                    jArr2 = jArr4;
                                                    j = j11;
                                                    kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                                                    zG = !((i1) obj2).a();
                                                }
                                                if (zG) {
                                                    pVar.h(i16);
                                                }
                                                i4 = 8;
                                            } else {
                                                jArr2 = jArr4;
                                                j = j11;
                                                c10 = c11;
                                                j10 = j12;
                                                i4 = i13;
                                            }
                                            j11 = j >> i4;
                                            i15++;
                                            i13 = i4;
                                            c11 = c10;
                                            j12 = j10;
                                            jArr4 = jArr2;
                                        }
                                        jArr = jArr4;
                                        if (i14 != i13) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr4;
                                    }
                                    if (i12 == length) {
                                        break;
                                    }
                                    i12++;
                                    i10 = 0;
                                    jArr4 = jArr;
                                }
                            }
                            h();
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    if (((m0.a0) cVar2.f35910b).d()) {
                        dVar.k();
                    }
                } catch (Throwable th4) {
                    w1VarE.e();
                    throw th4;
                }
            } catch (Throwable th5) {
                Trace.endSection();
                throw th5;
            }
        } catch (Throwable th6) {
            if (((m0.a0) cVar2.f35910b).d()) {
                dVar.k();
            }
            throw th6;
        }
    }

    public final void f() {
        synchronized (this.f26425d) {
            try {
                if (((m0.a0) this.G.f35910b).e()) {
                    e(this.G);
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f26426e.isEmpty()) {
                            HashSet hashSet = this.f26426e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        n1 n1Var = (n1) it.next();
                                        it.remove();
                                        n1Var.a();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e10) {
                        a();
                        throw e10;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f26425d) {
            try {
                this.L.f26383u = null;
                if (!this.f26426e.isEmpty()) {
                    HashSet hashSet = this.f26426e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                n1 n1Var = (n1) it.next();
                                it.remove();
                                n1Var.a();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    try {
                        if (!this.f26426e.isEmpty()) {
                            HashSet hashSet2 = this.f26426e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet2.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = hashSet2.iterator();
                                    while (it2.hasNext()) {
                                        n1 n1Var2 = (n1) it2.next();
                                        it2.remove();
                                        n1Var2.a();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                        }
                        throw th3;
                    } catch (Exception e10) {
                        a();
                        throw e10;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    public final void h() {
        long[] jArr;
        long[] jArr2;
        long j;
        char c10;
        long j10;
        int i4;
        int i10;
        boolean zG;
        long[] jArr3;
        long j11;
        q.p pVar = (q.p) this.E.f30337b;
        long[] jArr4 = pVar.f30103a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j12 = jArr4[i11];
                char c11 = 7;
                long j13 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j12 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            Object obj = pVar.f30104b[i15];
                            Object obj2 = pVar.f30105c[i15];
                            c10 = c11;
                            boolean z2 = obj2 instanceof q.q;
                            j10 = j13;
                            q5.j jVar = this.C;
                            if (z2) {
                                q.q qVar = (q.q) obj2;
                                Object[] objArr = qVar.f30110b;
                                long[] jArr5 = qVar.f30109a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j = j12;
                                    int i16 = i12;
                                    int i17 = 0;
                                    while (true) {
                                        long j14 = jArr5[i17];
                                        long[] jArr6 = jArr5;
                                        i4 = i14;
                                        if ((((~j14) << c10) & j14 & j10) != j10) {
                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                            int i19 = 0;
                                            while (i19 < i18) {
                                                if ((j14 & 255) < 128) {
                                                    jArr3 = jArr4;
                                                    int i20 = (i17 << 3) + i19;
                                                    j11 = j14;
                                                    if (!((q.p) jVar.f30337b).b((a0) objArr[i20])) {
                                                        qVar.h(i20);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    j11 = j14;
                                                }
                                                j14 = j11 >> i16;
                                                i19++;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            if (i18 != i16) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                        }
                                        if (i17 == length2) {
                                            break;
                                        }
                                        i17++;
                                        i14 = i4;
                                        jArr5 = jArr6;
                                        jArr4 = jArr2;
                                        i16 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j = j12;
                                    i4 = i14;
                                }
                                zG = qVar.g();
                            } else {
                                jArr2 = jArr4;
                                j = j12;
                                i4 = i14;
                                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                                zG = !((q.p) jVar.f30337b).b((a0) obj2);
                            }
                            if (zG) {
                                pVar.h(i15);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr4;
                            j = j12;
                            c10 = c11;
                            j10 = j13;
                            i4 = i14;
                            i10 = i12;
                        }
                        j12 = j >> i10;
                        i14 = i4 + 1;
                        i12 = i10;
                        c11 = c10;
                        j13 = j10;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                jArr4 = jArr;
            }
        }
        HashSet hashSet = this.D;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (!(((i1) it.next()).f26299g != null)) {
                it.remove();
            }
        }
    }

    public final void i(t0.a aVar) throws Exception {
        try {
            synchronized (this.f26425d) {
                m();
                com.google.android.gms.common.api.internal.j0 j0Var = this.I;
                this.I = new com.google.android.gms.common.api.internal.j0(8, (byte) 0);
                try {
                    this.K.getClass();
                    this.f26422a.getClass();
                    o oVar = this.L;
                    if (!((m0.a0) oVar.f26368e.f35910b).d()) {
                        p.z("Expected applyChanges() to have been called");
                        throw null;
                    }
                    oVar.q(j0Var, aVar);
                } catch (Exception e10) {
                    this.I = j0Var;
                    throw e10;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f26426e.isEmpty()) {
                    HashSet hashSet = this.f26426e;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                n1 n1Var = (n1) it.next();
                                it.remove();
                                n1Var.a();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e11) {
                a();
                throw e11;
            }
        }
    }

    public final void j(t0.a aVar) {
        if (this.M) {
            throw new IllegalStateException("The composition is disposed");
        }
        this.f26422a.a(this, aVar);
    }

    public final void k() {
        k9.e eVar = this.f26423b;
        t1 t1Var = this.f26427f;
        boolean z2 = t1Var.f26429b > 0;
        HashSet hashSet = this.f26426e;
        if (z2 || !hashSet.isEmpty()) {
            Trace.beginSection("Compose:deactivate");
            try {
                we.d dVar = new we.d(hashSet);
                if (z2) {
                    w1 w1VarE = t1Var.e();
                    try {
                        p.B(w1VarE, dVar);
                        w1VarE.e();
                        eVar.o();
                        dVar.l();
                    } catch (Throwable th2) {
                        w1VarE.e();
                        throw th2;
                    }
                }
                dVar.k();
                Trace.endSection();
            } catch (Throwable th3) {
                Trace.endSection();
                throw th3;
            }
        }
        ((q.p) this.C.f30337b).a();
        ((q.p) this.E.f30337b).a();
        com.google.android.gms.common.api.internal.j0 j0Var = this.I;
        j0Var.f6013b = 0;
        Object[] objArr = (Object[]) j0Var.f6014c;
        wf.l.E(0, objArr.length, null, objArr);
        Object[] objArr2 = (Object[]) j0Var.f6015d;
        wf.l.E(0, objArr2.length, null, objArr2);
        ((m0.a0) this.F.f35910b).b();
        o oVar = this.L;
        oVar.D.f22978a.clear();
        oVar.f26380r.clear();
        ((m0.a0) oVar.f26368e.f35910b).b();
        oVar.f26383u = null;
    }

    public final void l() {
        synchronized (this.f26425d) {
            try {
                o oVar = this.L;
                if (oVar.E) {
                    throw new IllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.M) {
                    boolean z2 = true;
                    this.M = true;
                    t0.a aVar = h.f26285b;
                    xc.c cVar = oVar.K;
                    if (cVar != null) {
                        e(cVar);
                    }
                    if (this.f26427f.f26429b <= 0) {
                        z2 = false;
                    }
                    if (z2 || !this.f26426e.isEmpty()) {
                        we.d dVar = new we.d(this.f26426e);
                        if (z2) {
                            w1 w1VarE = this.f26427f.e();
                            try {
                                p.S(w1VarE, dVar);
                                w1VarE.e();
                                this.f26423b.c();
                                this.f26423b.o();
                                dVar.l();
                            } catch (Throwable th2) {
                                w1VarE.e();
                                throw th2;
                            }
                        }
                        dVar.k();
                    }
                    o oVar2 = this.L;
                    oVar2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        oVar2.f26365b.m(oVar2);
                        oVar2.D.f22978a.clear();
                        oVar2.f26380r.clear();
                        ((m0.a0) oVar2.f26368e.f35910b).b();
                        oVar2.f26383u = null;
                        oVar2.f26364a.c();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f26422a.n(this);
    }

    public final void m() {
        Object obj = p.f26401g;
        AtomicReference atomicReference = this.f26424c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                p.z("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                p.z("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f26424c;
        Object andSet = atomicReference.getAndSet(null);
        if (kotlin.jvm.internal.m.a(andSet, p.f26401g)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            p.z("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        p.z("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void o(ArrayList arrayList) throws Exception {
        HashSet hashSet = this.f26426e;
        if (arrayList.size() > 0) {
            ((s0) ((vf.g) arrayList.get(0)).f34445a).getClass();
            throw null;
        }
        p.T(true);
        try {
            o oVar = this.L;
            oVar.getClass();
            try {
                oVar.F(arrayList);
                oVar.j();
            } catch (Throwable th2) {
                oVar.a();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!hashSet.isEmpty()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                n1 n1Var = (n1) it.next();
                                it.remove();
                                n1Var.a();
                            }
                            Trace.endSection();
                        } catch (Throwable th4) {
                            Trace.endSection();
                            throw th4;
                        }
                    }
                }
                throw th3;
            } catch (Exception e10) {
                a();
                throw e10;
            }
        }
    }

    public final int p(i1 i1Var, Object obj) {
        int iU;
        int i4 = i1Var.f26293a;
        if ((i4 & 2) != 0) {
            i1Var.f26293a = i4 | 4;
        }
        c cVar = i1Var.f26295c;
        if (cVar != null && cVar.f26240a != Integer.MIN_VALUE) {
            t1 t1Var = this.f26427f;
            t1Var.getClass();
            int i10 = cVar.f26240a;
            if (!(i10 != Integer.MIN_VALUE && (iU = p.U(t1Var.D, i10, t1Var.f26429b)) >= 0 && kotlin.jvm.internal.m.a(t1Var.D.get(iU), cVar))) {
                synchronized (this.f26425d) {
                }
                return 1;
            }
            if (i1Var.f26296d != null) {
                synchronized (this.f26425d) {
                    try {
                        o oVar = this.L;
                        if (oVar.E && oVar.b0(i1Var, obj)) {
                            return 4;
                        }
                        if (obj == null) {
                            this.I.q(i1Var, null);
                        } else {
                            com.google.android.gms.common.api.internal.j0 j0Var = this.I;
                            if (j0Var.j(i1Var) >= 0) {
                                int iJ = j0Var.j(i1Var);
                                n0.b bVar = (n0.b) (iJ >= 0 ? ((Object[]) j0Var.f6015d)[iJ] : null);
                                if (bVar != null) {
                                    bVar.add(obj);
                                }
                            } else {
                                n0.b bVar2 = new n0.b();
                                bVar2.add(obj);
                                j0Var.q(i1Var, bVar2);
                            }
                        }
                        this.f26422a.h(this);
                        return this.L.E ? 3 : 2;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return 1;
    }

    public final void q() {
        t tVar;
        synchronized (this.f26425d) {
            try {
                for (Object obj : this.f26427f.f26430c) {
                    i1 i1Var = obj instanceof i1 ? (i1) obj : null;
                    if (i1Var != null && (tVar = i1Var.f26294b) != null) {
                        tVar.p(i1Var, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void r(Object obj) {
        Object objE = ((q.p) this.C.f30337b).e(obj);
        if (objE == null) {
            return;
        }
        boolean z2 = objE instanceof q.q;
        q5.j jVar = this.H;
        if (!z2) {
            i1 i1Var = (i1) objE;
            if (i1Var.b(obj) == 4) {
                jVar.l(obj, i1Var);
                return;
            }
            return;
        }
        q.q qVar = (q.q) objE;
        Object[] objArr = qVar.f30110b;
        long[] jArr = qVar.f30109a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i4 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        i1 i1Var2 = (i1) objArr[(i4 << 3) + i11];
                        if (i1Var2.b(obj) == 4) {
                            jVar.l(obj, i1Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final boolean s(Set set) {
        boolean z2 = set instanceof n0.b;
        q5.j jVar = this.E;
        q5.j jVar2 = this.C;
        if (!z2) {
            for (Object obj : set) {
                if (((q.p) jVar2.f30337b).b(obj) || ((q.p) jVar.f30337b).b(obj)) {
                    return true;
                }
            }
            return false;
        }
        n0.b bVar = (n0.b) set;
        Object[] objArr = bVar.f28274b;
        int i4 = bVar.f28273a;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj2 = objArr[i10];
            kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
            if (((q.p) jVar2.f30337b).b(obj2) || ((q.p) jVar.f30337b).b(obj2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        boolean zH;
        synchronized (this.f26425d) {
            try {
                m();
                try {
                    com.google.android.gms.common.api.internal.j0 j0Var = this.I;
                    this.I = new com.google.android.gms.common.api.internal.j0(8, (byte) 0);
                    try {
                        this.K.getClass();
                        this.f26422a.getClass();
                        zH = this.L.H(j0Var);
                        if (!zH) {
                            n();
                        }
                    } catch (Exception e10) {
                        this.I = j0Var;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    try {
                        if (!this.f26426e.isEmpty()) {
                            HashSet hashSet = this.f26426e;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        n1 n1Var = (n1) it.next();
                                        it.remove();
                                        n1Var.a();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e11) {
                        a();
                        throw e11;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zH;
    }

    public final void u() {
        this.J = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(Set set) {
        Object obj;
        boolean z2;
        Object obj2;
        do {
            obj = this.f26424c.get();
            z2 = true;
            if (obj == null ? true : obj.equals(p.f26401g)) {
                obj2 = set;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f26424c).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = set;
                obj2 = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f26424c;
            while (!atomicReference.compareAndSet(obj, obj2)) {
                if (atomicReference.get() != obj) {
                    z2 = false;
                    break;
                }
            }
        } while (!z2);
        if (obj == null) {
            synchronized (this.f26425d) {
                n();
            }
        }
    }

    public final void w(Object obj) {
        i1 i1VarB;
        int i4;
        o oVar = this.L;
        if (oVar.f26388z > 0 || (i1VarB = oVar.B()) == null) {
            return;
        }
        int i10 = i1VarB.f26293a | 1;
        i1VarB.f26293a = i10;
        if ((i10 & 32) == 0) {
            q.o oVar2 = i1VarB.f26298f;
            if (oVar2 == null) {
                oVar2 = new q.o();
                i1VarB.f26298f = oVar2;
            }
            int i11 = i1VarB.f26297e;
            int iB = oVar2.b(obj);
            if (iB < 0) {
                iB = ~iB;
                i4 = -1;
            } else {
                i4 = oVar2.f30099c[iB];
            }
            oVar2.f30098b[iB] = obj;
            oVar2.f30099c[iB] = i11;
            if (i4 == i1VarB.f26297e) {
                return;
            }
            if (obj instanceof a0) {
                q.p pVar = i1VarB.f26299g;
                if (pVar == null) {
                    pVar = new q.p();
                    i1VarB.f26299g = pVar;
                }
                pVar.i(obj, ((a0) obj).i().f26482f);
            }
        }
        if (obj instanceof v0.a0) {
            ((v0.a0) obj).g(1);
        }
        this.C.l(obj, i1VarB);
        if (!(obj instanceof a0)) {
            return;
        }
        q5.j jVar = this.E;
        jVar.q(obj);
        q.o oVar3 = ((a0) obj).i().f26481e;
        Object[] objArr = oVar3.f30098b;
        long[] jArr = oVar3.f30097a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j = jArr[i12];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j) < 128) {
                        v0.z zVar = (v0.z) objArr[(i12 << 3) + i14];
                        if (zVar instanceof v0.a0) {
                            ((v0.a0) zVar).g(1);
                        }
                        jVar.l(zVar, obj);
                    }
                    j >>= 8;
                }
                if (i13 != 8) {
                    return;
                }
            }
            if (i12 == length) {
                return;
            } else {
                i12++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void x(Object obj) {
        synchronized (this.f26425d) {
            try {
                r(obj);
                Object objE = ((q.p) this.E.f30337b).e(obj);
                if (objE != null) {
                    if (objE instanceof q.q) {
                        q.q qVar = (q.q) objE;
                        Object[] objArr = qVar.f30110b;
                        long[] jArr = qVar.f30109a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i4 != length) {
                                        break;
                                        break;
                                    }
                                    i4++;
                                } else {
                                    int i10 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        if ((255 & j) < 128) {
                                            r((a0) objArr[(i4 << 3) + i11]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i10 != 8) {
                                        break;
                                    } else if (i4 != length) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                    } else {
                        r((a0) objE);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
