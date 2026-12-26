package v0;

import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.ads.gw0;
import com.google.android.gms.internal.ads.vf0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ze.f f33946a = new ze.f(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f33947b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static k f33948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f33949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final vf0 f33950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j0 f33951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f33952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f33953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference f33954i;
    public static final g j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l0.d f33955k;

    static {
        k kVar = k.f33938e;
        f33948c = kVar;
        f33949d = 1;
        vf0 vf0Var = new vf0();
        vf0Var.f13884c = new int[16];
        vf0Var.f13885d = new int[16];
        int[] iArr = new int[16];
        int i4 = 0;
        while (i4 < 16) {
            int i10 = i4 + 1;
            iArr[i4] = i10;
            i4 = i10;
        }
        vf0Var.f13886e = iArr;
        f33950e = vf0Var;
        j0 j0Var = new j0((char) 0, 11);
        j0Var.f6014c = new int[16];
        j0Var.f6015d = new gw0[16];
        f33951f = j0Var;
        wf.t tVar = wf.t.f35060a;
        f33952g = tVar;
        f33953h = tVar;
        int i11 = f33949d;
        f33949d = i11 + 1;
        b bVar = new b(i11, kVar);
        f33948c = f33948c.g(bVar.f33929b);
        AtomicReference atomicReference = new AtomicReference(bVar);
        f33954i = atomicReference;
        j = (g) atomicReference.get();
        f33955k = new l0.d(0);
    }

    public static final void a() {
        f(l.f33943b);
    }

    public static final kg.c b(kg.c cVar, kg.c cVar2) {
        if (cVar == null || cVar2 == null || cVar.equals(cVar2)) {
            return cVar == null ? cVar2 : cVar;
        }
        return new a(cVar, cVar2, 3);
    }

    public static final HashMap c(c cVar, c cVar2, k kVar) {
        b0 b0VarR;
        n0.b bVarW = cVar2.w();
        int iD = cVar.d();
        if (bVarW != null) {
            k kVarF = cVar2.e().g(cVar2.d()).f(cVar2.j);
            Object[] objArr = bVarW.f28274b;
            int i4 = bVarW.f28273a;
            HashMap map = null;
            for (int i10 = 0; i10 < i4; i10++) {
                Object obj = objArr[i10];
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                z zVar = (z) obj;
                b0 b0VarA = zVar.a();
                b0 b0VarR2 = r(b0VarA, iD, kVar);
                if (b0VarR2 != null && (b0VarR = r(b0VarA, iD, kVarF)) != null && !b0VarR2.equals(b0VarR)) {
                    b0 b0VarR3 = r(b0VarA, cVar2.d(), cVar2.e());
                    if (b0VarR3 == null) {
                        q();
                        throw null;
                    }
                    b0 b0VarE = zVar.e(b0VarR, b0VarR2, b0VarR3);
                    if (b0VarE != null) {
                        if (map == null) {
                            map = new HashMap();
                        }
                        map.put(b0VarR2, b0VarE);
                        map = map;
                    }
                }
            }
            return map;
        }
        return null;
    }

    public static final void d(g gVar) {
        int i4;
        if (f33948c.e(gVar.d())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: id=");
        sb2.append(gVar.d());
        sb2.append(", disposed=");
        sb2.append(gVar.f33930c);
        sb2.append(", applied=");
        c cVar = gVar instanceof c ? (c) gVar : null;
        sb2.append(cVar != null ? Boolean.valueOf(cVar.f33908m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f33947b) {
            vf0 vf0Var = f33950e;
            i4 = vf0Var.f13882a > 0 ? ((int[]) vf0Var.f13884c)[0] : -1;
        }
        sb2.append(i4);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final k e(k kVar, int i4, int i10) {
        while (i4 < i10) {
            kVar = kVar.g(i4);
            i4++;
        }
        return kVar;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public static final Object f(kg.c cVar) {
        Object obj;
        n0.b bVar;
        Object objU;
        g gVar = j;
        kotlin.jvm.internal.m.d(gVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f33947b) {
            try {
                obj = f33954i.get();
                bVar = ((b) obj).f33904h;
                if (bVar != null) {
                    f33955k.addAndGet(1);
                }
                objU = u((g) obj, cVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bVar != null) {
            try {
                ?? r7 = f33952g;
                int size = r7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((kg.e) r7.get(i4)).invoke(bVar, obj);
                }
                f33955k.addAndGet(-1);
            } catch (Throwable th3) {
                f33955k.addAndGet(-1);
                throw th3;
            }
        }
        synchronized (f33947b) {
            g();
            if (bVar != null) {
                Object[] objArr = bVar.f28274b;
                int i10 = bVar.f28273a;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object obj2 = objArr[i11];
                    kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                    p((z) obj2);
                }
            }
        }
        return objU;
    }

    public static final void g() {
        j0 j0Var = f33951f;
        int i4 = j0Var.f6013b;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= i4) {
                break;
            }
            gw0 gw0Var = ((gw0[]) j0Var.f6015d)[i10];
            Object obj = gw0Var != null ? gw0Var.get() : null;
            if (obj != null && o((z) obj)) {
                if (i11 != i10) {
                    ((gw0[]) j0Var.f6015d)[i11] = gw0Var;
                    int[] iArr = (int[]) j0Var.f6014c;
                    iArr[i11] = iArr[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < i4; i12++) {
            ((gw0[]) j0Var.f6015d)[i12] = null;
            ((int[]) j0Var.f6014c)[i12] = 0;
        }
        if (i11 != i4) {
            j0Var.f6013b = i11;
        }
    }

    public static final g h(g gVar, kg.c cVar, boolean z2) {
        boolean z8 = gVar instanceof c;
        if (z8 || gVar == null) {
            return new e0(z8 ? (c) gVar : null, cVar, null, false, z2);
        }
        return new f0(gVar, cVar, z2);
    }

    public static final b0 i(b0 b0Var) {
        b0 b0VarR;
        g gVarJ = j();
        b0 b0VarR2 = r(b0Var, gVarJ.d(), gVarJ.e());
        if (b0VarR2 != null) {
            return b0VarR2;
        }
        synchronized (f33947b) {
            g gVarJ2 = j();
            b0VarR = r(b0Var, gVarJ2.d(), gVarJ2.e());
        }
        if (b0VarR != null) {
            return b0VarR;
        }
        q();
        throw null;
    }

    public static final g j() {
        g gVar = (g) f33946a.l();
        return gVar == null ? (g) f33954i.get() : gVar;
    }

    public static final kg.c k(kg.c cVar, kg.c cVar2, boolean z2) {
        if (!z2) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || cVar.equals(cVar2)) {
            return cVar == null ? cVar2 : cVar;
        }
        return new a(cVar, cVar2, 2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:33:0x005a BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0057]] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final v0.b0 l(v0.b0 r12, v0.z r13) {
        /*
            v0.b0 r0 = r13.a()
            int r1 = v0.m.f33949d
            com.google.android.gms.internal.ads.vf0 r2 = v0.m.f33950e
            int r3 = r2.f13882a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f13884c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L5a
            int r6 = r0.f33898a
            if (r6 != 0) goto L1e
            goto L53
        L1e:
            if (r6 == 0) goto L57
            if (r6 > r1) goto L57
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L38
            if (r6 >= r11) goto L38
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
        L34:
            r6 = r2
            goto L47
        L36:
            r6 = r4
            goto L47
        L38:
            if (r6 < r11) goto L36
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L36
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
            goto L34
        L47:
            if (r6 != 0) goto L57
            if (r5 != 0) goto L4d
            r5 = r0
            goto L57
        L4d:
            int r1 = r0.f33898a
            int r2 = r5.f33898a
            if (r1 >= r2) goto L55
        L53:
            r3 = r0
            goto L5a
        L55:
            r3 = r5
            goto L5a
        L57:
            v0.b0 r0 = r0.f33899b
            goto L17
        L5a:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L62
            r3.f33898a = r0
            return r3
        L62:
            v0.b0 r12 = r12.b()
            r12.f33898a = r0
            v0.b0 r0 = r13.a()
            r12.f33899b = r0
            r13.d(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.m.l(v0.b0, v0.z):v0.b0");
    }

    public static final void m(g gVar, z zVar) {
        gVar.s(gVar.h() + 1);
        kg.c cVarI = gVar.i();
        if (cVarI != null) {
            cVarI.invoke(zVar);
        }
    }

    public static final b0 n(b0 b0Var, a0 a0Var, g gVar, b0 b0Var2) {
        b0 b0VarL;
        if (gVar.g()) {
            gVar.n(a0Var);
        }
        int iD = gVar.d();
        if (b0Var2.f33898a == iD) {
            return b0Var2;
        }
        synchronized (f33947b) {
            b0VarL = l(b0Var, a0Var);
        }
        b0VarL.f33898a = iD;
        gVar.n(a0Var);
        return b0VarL;
    }

    public static final boolean o(z zVar) {
        b0 b0Var;
        int i4 = f33949d;
        vf0 vf0Var = f33950e;
        if (vf0Var.f13882a > 0) {
            i4 = ((int[]) vf0Var.f13884c)[0];
        }
        b0 b0Var2 = null;
        b0 b0VarA = null;
        int i10 = 0;
        for (b0 b0VarA2 = zVar.a(); b0VarA2 != null; b0VarA2 = b0VarA2.f33899b) {
            int i11 = b0VarA2.f33898a;
            if (i11 != 0) {
                if (i11 >= i4) {
                    i10++;
                } else if (b0Var2 == null) {
                    i10++;
                    b0Var2 = b0VarA2;
                } else {
                    if (i11 < b0Var2.f33898a) {
                        b0Var = b0Var2;
                        b0Var2 = b0VarA2;
                    } else {
                        b0Var = b0VarA2;
                    }
                    if (b0VarA == null) {
                        b0VarA = zVar.a();
                        b0 b0Var3 = b0VarA;
                        while (true) {
                            if (b0VarA == null) {
                                b0VarA = b0Var3;
                                break;
                            }
                            int i12 = b0VarA.f33898a;
                            if (i12 >= i4) {
                                break;
                            }
                            if (b0Var3.f33898a < i12) {
                                b0Var3 = b0VarA;
                            }
                            b0VarA = b0VarA.f33899b;
                        }
                    }
                    b0Var2.f33898a = 0;
                    b0Var2.a(b0VarA);
                    b0Var2 = b0Var;
                }
            }
        }
        return i10 > 1;
    }

    public static final void p(z zVar) {
        if (o(zVar)) {
            j0 j0Var = f33951f;
            int i4 = j0Var.f6013b;
            int iIdentityHashCode = System.identityHashCode(zVar);
            int i10 = -1;
            if (i4 > 0) {
                int i11 = j0Var.f6013b - 1;
                int i12 = 0;
                while (true) {
                    if (i12 > i11) {
                        i10 = -(i12 + 1);
                        break;
                    }
                    int i13 = (i12 + i11) >>> 1;
                    int i14 = ((int[]) j0Var.f6014c)[i13];
                    if (i14 < iIdentityHashCode) {
                        i12 = i13 + 1;
                    } else if (i14 > iIdentityHashCode) {
                        i11 = i13 - 1;
                    } else {
                        gw0 gw0Var = ((gw0[]) j0Var.f6015d)[i13];
                        if (zVar == (gw0Var != null ? gw0Var.get() : null)) {
                            i10 = i13;
                            break;
                        }
                        int i15 = i13 - 1;
                        while (true) {
                            if (-1 >= i15 || ((int[]) j0Var.f6014c)[i15] != iIdentityHashCode) {
                                i13++;
                                int i16 = j0Var.f6013b;
                                while (true) {
                                    if (i13 >= i16) {
                                        i10 = -(j0Var.f6013b + 1);
                                        break;
                                    }
                                    if (((int[]) j0Var.f6014c)[i13] != iIdentityHashCode) {
                                        i10 = -(i13 + 1);
                                        break;
                                    }
                                    gw0 gw0Var2 = ((gw0[]) j0Var.f6015d)[i13];
                                    if ((gw0Var2 != null ? gw0Var2.get() : null) == zVar) {
                                        i10 = i13;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                gw0 gw0Var3 = ((gw0[]) j0Var.f6015d)[i15];
                                if ((gw0Var3 != null ? gw0Var3.get() : null) == zVar) {
                                    i10 = i15;
                                    break;
                                }
                                i15--;
                            }
                        }
                    }
                }
                if (i10 >= 0) {
                    return;
                }
            }
            int i17 = -(i10 + 1);
            gw0[] gw0VarArr = (gw0[]) j0Var.f6015d;
            int length = gw0VarArr.length;
            if (i4 == length) {
                int i18 = length * 2;
                gw0[] gw0VarArr2 = new gw0[i18];
                int[] iArr = new int[i18];
                int i19 = i17 + 1;
                wf.l.y(i19, i17, i4, gw0VarArr, gw0VarArr2);
                wf.l.A(0, i17, 6, (gw0[]) j0Var.f6015d, gw0VarArr2);
                wf.l.x(i19, i17, i4, (int[]) j0Var.f6014c, iArr);
                wf.l.B(i17, 6, (int[]) j0Var.f6014c, iArr);
                j0Var.f6015d = gw0VarArr2;
                j0Var.f6014c = iArr;
            } else {
                int i20 = i17 + 1;
                wf.l.y(i20, i17, i4, gw0VarArr, gw0VarArr);
                int[] iArr2 = (int[]) j0Var.f6014c;
                wf.l.x(i20, i17, i4, iArr2, iArr2);
            }
            ((gw0[]) j0Var.f6015d)[i17] = new gw0(zVar);
            ((int[]) j0Var.f6014c)[i17] = iIdentityHashCode;
            j0Var.f6013b++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final b0 r(b0 b0Var, int i4, k kVar) {
        b0 b0Var2 = null;
        while (b0Var != null) {
            int i10 = b0Var.f33898a;
            if (i10 != 0 && i10 <= i4 && !kVar.e(i10) && (b0Var2 == null || b0Var2.f33898a < b0Var.f33898a)) {
                b0Var2 = b0Var;
            }
            b0Var = b0Var.f33899b;
        }
        if (b0Var2 != null) {
            return b0Var2;
        }
        return null;
    }

    public static final b0 s(b0 b0Var, z zVar) {
        b0 b0VarR;
        g gVarJ = j();
        kg.c cVarF = gVarJ.f();
        if (cVarF != null) {
            cVarF.invoke(zVar);
        }
        b0 b0VarR2 = r(b0Var, gVarJ.d(), gVarJ.e());
        if (b0VarR2 != null) {
            return b0VarR2;
        }
        synchronized (f33947b) {
            g gVarJ2 = j();
            b0 b0VarA = zVar.a();
            kotlin.jvm.internal.m.d(b0VarA, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            b0VarR = r(b0VarA, gVarJ2.d(), gVarJ2.e());
            if (b0VarR == null) {
                q();
                throw null;
            }
        }
        return b0VarR;
    }

    public static final void t(int i4) {
        int i10;
        vf0 vf0Var = f33950e;
        int i11 = ((int[]) vf0Var.f13886e)[i4];
        vf0Var.v(i11, vf0Var.f13882a - 1);
        vf0Var.f13882a--;
        int[] iArr = (int[]) vf0Var.f13884c;
        int i12 = iArr[i11];
        int i13 = i11;
        while (i13 > 0) {
            int i14 = ((i13 + 1) >> 1) - 1;
            if (iArr[i14] <= i12) {
                break;
            }
            vf0Var.v(i14, i13);
            i13 = i14;
        }
        int[] iArr2 = (int[]) vf0Var.f13884c;
        int i15 = vf0Var.f13882a >> 1;
        while (i11 < i15) {
            int i16 = (i11 + 1) << 1;
            int i17 = i16 - 1;
            if (i16 < vf0Var.f13882a && (i10 = iArr2[i16]) < iArr2[i17]) {
                if (i10 >= iArr2[i11]) {
                    break;
                }
                vf0Var.v(i16, i11);
                i11 = i16;
            } else {
                if (iArr2[i17] >= iArr2[i11]) {
                    break;
                }
                vf0Var.v(i17, i11);
                i11 = i17;
            }
        }
        ((int[]) vf0Var.f13886e)[i4] = vf0Var.f13883b;
        vf0Var.f13883b = i4;
    }

    public static final Object u(g gVar, kg.c cVar) {
        Object objInvoke = cVar.invoke(f33948c.d(gVar.d()));
        synchronized (f33947b) {
            int i4 = f33949d;
            f33949d = i4 + 1;
            k kVarD = f33948c.d(gVar.d());
            f33948c = kVarD;
            f33954i.set(new b(i4, kVarD));
            gVar.c();
            f33948c = f33948c.g(i4);
        }
        return objInvoke;
    }

    public static final b0 v(b0 b0Var, z zVar, g gVar) {
        b0 b0VarL;
        if (gVar.g()) {
            gVar.n(zVar);
        }
        b0 b0VarR = r(b0Var, gVar.d(), gVar.e());
        if (b0VarR == null) {
            q();
            throw null;
        }
        if (b0VarR.f33898a == gVar.d()) {
            return b0VarR;
        }
        synchronized (f33947b) {
            b0VarL = l(b0VarR, zVar);
            b0VarL.a(b0VarR);
            b0VarL.f33898a = gVar.d();
        }
        gVar.n(zVar);
        return b0VarL;
    }
}
