package s1;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.measurement.d7;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f31897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f31899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f31900h;

    public r0(Context context, d7 d7Var, Long l10, Long l11) {
        this.f31894b = true;
        w8.z.h(context);
        Context applicationContext = context.getApplicationContext();
        w8.z.h(applicationContext);
        this.f31895c = applicationContext;
        this.f31898f = l10;
        this.f31899g = l11;
        if (d7Var != null) {
            this.f31897e = d7Var;
            this.f31894b = d7Var.f17117c;
            this.f31893a = d7Var.f17116b;
            this.f31900h = d7Var.f17119e;
            Bundle bundle = d7Var.f17118d;
            if (bundle != null) {
                this.f31896d = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }

    public static boolean f(androidx.compose.ui.node.a aVar) {
        k0 k0Var = aVar.T.f31872o;
        return k0Var.G == 1 || k0Var.P.e();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z2) {
        Object[] objArr;
        v vVar = (v) this.f31897e;
        if (z2) {
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f31895c;
            n0.f fVar = (n0.f) vVar.f31915b;
            fVar.f();
            fVar.b(aVar);
            aVar.f1211a0 = true;
        }
        n0.f fVar2 = (n0.f) vVar.f31915b;
        Arrays.sort(fVar2.f28281a, 0, fVar2.f28283c, z0.f31930b);
        int i4 = fVar2.f28283c;
        androidx.compose.ui.node.a[] aVarArr = (androidx.compose.ui.node.a[]) vVar.f31916c;
        if (aVarArr != null) {
            int length = aVarArr.length;
            objArr = aVarArr;
            if (length < i4) {
                objArr = new androidx.compose.ui.node.a[Math.max(16, i4)];
            }
        } else {
            objArr = new androidx.compose.ui.node.a[Math.max(16, i4)];
        }
        vVar.f31916c = null;
        for (int i10 = 0; i10 < i4; i10++) {
            objArr[i10] = fVar2.f28281a[i10];
        }
        fVar2.f();
        for (int i11 = i4 - 1; -1 < i11; i11--) {
            androidx.compose.ui.node.a aVar2 = objArr[i11];
            kotlin.jvm.internal.m.c(aVar2);
            if (aVar2.f1211a0) {
                v.d(aVar2);
            }
        }
        vVar.f31916c = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public boolean b(androidx.compose.ui.node.a aVar, m2.a aVar2) {
        boolean zP0;
        androidx.compose.ui.node.a aVar3 = aVar.f1214c;
        m0 m0Var = aVar.T;
        if (aVar3 == null) {
            return false;
        }
        if (aVar2 == null) {
            j0 j0Var = m0Var.f31873p;
            m2.a aVar4 = j0Var != null ? j0Var.I : null;
            if (aVar4 == null || aVar3 == null) {
                zP0 = false;
            } else {
                kotlin.jvm.internal.m.c(j0Var);
                zP0 = j0Var.p0(aVar4.f28095a);
            }
        } else if (aVar3 != null) {
            j0 j0Var2 = m0Var.f31873p;
            kotlin.jvm.internal.m.c(j0Var2);
            zP0 = j0Var2.p0(aVar2.f28095a);
        } else {
            zP0 = false;
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        if (zP0 && aVarR != null) {
            if (aVarR.f1214c == null) {
                p(aVarR, false);
                return zP0;
            }
            if (aVar.q() == 1) {
                n(aVarR, false);
                return zP0;
            }
            if (aVar.q() == 2) {
                m(aVarR, false);
            }
        }
        return zP0;
    }

    public boolean c(androidx.compose.ui.node.a aVar, m2.a aVar2) {
        boolean zR0;
        if (aVar2 != null) {
            if (aVar.f1215c0 == 3) {
                aVar.d();
            }
            zR0 = aVar.T.f31872o.r0(aVar2.f28095a);
        } else {
            k0 k0Var = aVar.T.f31872o;
            m2.a aVar3 = k0Var.E ? new m2.a(k0Var.f30211d) : null;
            if (aVar3 != null) {
                if (aVar.f1215c0 == 3) {
                    aVar.d();
                }
                zR0 = aVar.T.f31872o.r0(aVar3.f28095a);
            } else {
                aVar.getClass();
                zR0 = false;
            }
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        if (zR0 && aVarR != null) {
            int i4 = aVar.T.f31872o.G;
            if (i4 == 1) {
                p(aVarR, false);
                return zR0;
            }
            if (i4 == 2) {
                o(aVarR, false);
            }
        }
        return zR0;
    }

    public void d(androidx.compose.ui.node.a aVar, boolean z2) {
        j7 j7Var = (j7) this.f31896d;
        if (((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) (z2 ? j7Var.f16542b : j7Var.f16543c)).f16407c).isEmpty()) {
            return;
        }
        if (!this.f31894b) {
            throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        m0 m0Var = aVar.T;
        if (z2 ? m0Var.f31865g : m0Var.f31862d) {
            throw new IllegalArgumentException("node not yet measured");
        }
        e(aVar, z2);
    }

    public void e(androidx.compose.ui.node.a aVar, boolean z2) {
        j0 j0Var;
        g0 g0Var;
        j7 j7Var = (j7) this.f31896d;
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        boolean z8 = true;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if ((!z2 && f(aVar2)) || (z2 && (aVar2.q() == 1 || ((j0Var = aVar2.T.f31873p) != null && (g0Var = j0Var.L) != null && g0Var.e())))) {
                    boolean zX = f.x(aVar2);
                    m0 m0Var = aVar2.T;
                    if (zX && !z2) {
                        if (m0Var.f31865g && ((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).f16407c).contains(aVar2)) {
                            j(aVar2, true, false);
                        } else {
                            d(aVar2, true);
                        }
                    }
                    if (z2 ? m0Var.f31865g : m0Var.f31862d) {
                        boolean zContains = ((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).f16407c).contains(aVar2);
                        if (!z2) {
                            zContains = zContains || ((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16543c).f16407c).contains(aVar2);
                        }
                        if (zContains) {
                            j(aVar2, z2, false);
                        }
                    }
                    if (!(z2 ? m0Var.f31865g : m0Var.f31862d)) {
                        e(aVar2, z2);
                    }
                }
                i10++;
            } while (i10 < i4);
        }
        m0 m0Var2 = aVar.T;
        if (z2 ? m0Var2.f31865g : m0Var2.f31862d) {
            boolean zContains2 = ((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).f16407c).contains(aVar);
            if (z2) {
                z8 = zContains2;
            } else if (!zContains2 && !((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16543c).f16407c).contains(aVar)) {
                z8 = false;
            }
            if (z8) {
                j(aVar, z2, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x010d A[LOOP:1: B:38:0x0086->B:80:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:38:0x0086->B:80:0x010d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v4 */
    public boolean g(t1.r rVar) {
        boolean z2;
        x0.n nVar;
        x0.n F;
        androidx.compose.ui.node.a aVar;
        j7 j7Var = (j7) this.f31896d;
        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) this.f31895c;
        if (!aVar2.C()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!aVar2.D()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.f31894b) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        int i4 = 0;
        if (((m2.a) this.f31900h) != null) {
            this.f31894b = true;
            try {
                if (j7Var.E()) {
                    z2 = false;
                    while (true) {
                        boolean zE = j7Var.E();
                        com.google.android.gms.internal.p000firebaseauthapi.f fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b;
                        if (!zE) {
                            break;
                        }
                        boolean zIsEmpty = ((l1) fVar.f16407c).isEmpty();
                        boolean z8 = !zIsEmpty;
                        if (zIsEmpty) {
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = (com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16543c;
                            androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) ((l1) fVar2.f16407c).first();
                            fVar2.l(aVar3);
                            aVar = aVar3;
                        } else {
                            aVar = (androidx.compose.ui.node.a) ((l1) fVar.f16407c).first();
                            fVar.l(aVar);
                        }
                        boolean zJ = j(aVar, z8, true);
                        if (aVar == aVar2 && zJ) {
                            z2 = true;
                        }
                    }
                    if (rVar != null) {
                        rVar.invoke();
                    }
                } else {
                    z2 = false;
                }
                this.f31894b = false;
            } catch (Throwable th2) {
                this.f31894b = false;
                throw th2;
            }
        } else {
            z2 = false;
        }
        n0.f fVar3 = (n0.f) this.f31898f;
        int i10 = fVar3.f28283c;
        if (i10 > 0) {
            Object[] objArr = fVar3.f28281a;
            int i11 = 0;
            while (true) {
                c10 c10Var = ((androidx.compose.ui.node.a) objArr[i11]).S;
                u uVar = (u) c10Var.f6747c;
                boolean zS = f.s(128);
                if (zS) {
                    nVar = uVar.f31906c0;
                } else {
                    nVar = uVar.f31906c0.f35305e;
                    if (nVar != null) {
                    }
                    i11++;
                    if (i11 >= i10) {
                        break;
                    }
                    i4 = 0;
                }
                d1.j0 j0Var = w0.X;
                x0.n nVarG0 = uVar.G0(zS);
                while (nVarG0 != null && (nVarG0.f35304d & 128) != 0) {
                    if ((nVarG0.f35303c & 128) != 0) {
                        x0.n r13 = nVarG0;
                        n0.f fVar4 = null;
                        while (r13 != null) {
                            if (r13 instanceof x) {
                                ((x) r13).a0((u) c10Var.f6747c);
                            } else {
                                if ((r13.f35303c & 128) != 0 && (r13 instanceof n)) {
                                    x0.n nVar2 = ((n) r13).K;
                                    F = r13;
                                    fVar4 = fVar4;
                                    while (nVar2 != null) {
                                        if ((nVar2.f35303c & 128) != 0) {
                                            i4++;
                                            fVar4 = fVar4;
                                            if (i4 == 1) {
                                                F = nVar2;
                                            } else {
                                                if (fVar4 == null) {
                                                    fVar4 = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar4.b(F);
                                                    F = null;
                                                }
                                                fVar4.b(nVar2);
                                            }
                                        }
                                        nVar2 = nVar2.f35306f;
                                        F = F;
                                        fVar4 = fVar4;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                i4 = 0;
                                r13 = F;
                                fVar4 = fVar4;
                            }
                            F = f.f(fVar4);
                            i4 = 0;
                            r13 = F;
                            fVar4 = fVar4;
                        }
                    }
                    if (nVarG0 == nVar) {
                        break;
                    }
                    nVarG0 = nVarG0.f35306f;
                    i4 = 0;
                }
                i11++;
                if (i11 >= i10) {
                    break;
                    break;
                }
                i4 = 0;
            }
        }
        fVar3.f();
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0142 A[EDGE_INSN: B:103:0x0142->B:91:0x0142 BREAK  A[LOOP:0: B:48:0x00b5->B:90:0x013f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x013f A[LOOP:0: B:48:0x00b5->B:90:0x013f, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [androidx.compose.ui.node.a, java.lang.Object] */
    public void h(androidx.compose.ui.node.a aVar, long j) {
        x0.n nVar;
        x0.n F;
        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) this.f31895c;
        boolean z2 = aVar.f1213b0;
        m0 m0Var = aVar.T;
        if (z2) {
            return;
        }
        if (aVar.equals(aVar2)) {
            throw new IllegalArgumentException("measureAndLayout called on root");
        }
        if (!aVar2.C()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!aVar2.D()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.f31894b) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        int i4 = 0;
        if (((m2.a) this.f31900h) != null) {
            this.f31894b = true;
            try {
                j7 j7Var = (j7) this.f31896d;
                ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).l(aVar);
                ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16543c).l(aVar);
                boolean zB = b(aVar, new m2.a(j));
                if (aVar.f1215c0 == 3) {
                    aVar.d();
                }
                boolean zR0 = m0Var.f31872o.r0(j);
                androidx.compose.ui.node.a aVarR = aVar.r();
                if (zR0 && aVarR != null) {
                    int i10 = m0Var.f31872o.G;
                    if (i10 == 1) {
                        p(aVarR, false);
                    } else if (i10 == 2) {
                        o(aVarR, false);
                    }
                }
                if (zB || m0Var.f31866h) {
                    if (kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE)) {
                        aVar.F();
                    }
                }
                if (m0Var.f31863e && aVar.D()) {
                    aVar.L();
                    ((n0.f) ((v) this.f31897e).f31915b).b(aVar);
                    aVar.f1211a0 = true;
                }
                this.f31894b = false;
            } catch (Throwable th2) {
                this.f31894b = false;
                throw th2;
            }
        }
        n0.f fVar = (n0.f) this.f31898f;
        int i11 = fVar.f28283c;
        if (i11 > 0) {
            Object[] objArr = fVar.f28281a;
            int i12 = 0;
            while (true) {
                c10 c10Var = ((androidx.compose.ui.node.a) objArr[i12]).S;
                u uVar = (u) c10Var.f6747c;
                boolean zS = f.s(128);
                if (zS) {
                    nVar = uVar.f31906c0;
                } else {
                    nVar = uVar.f31906c0.f35305e;
                    if (nVar != null) {
                    }
                    i12++;
                    if (i12 >= i11) {
                        break;
                    } else {
                        i4 = 0;
                    }
                }
                d1.j0 j0Var = w0.X;
                x0.n nVarG0 = uVar.G0(zS);
                while (nVarG0 != null && (nVarG0.f35304d & 128) != 0) {
                    if ((nVarG0.f35303c & 128) != 0) {
                        x0.n r12 = nVarG0;
                        n0.f fVar2 = null;
                        while (r12 != null) {
                            if (r12 instanceof x) {
                                ((x) r12).a0((u) c10Var.f6747c);
                            } else {
                                if ((r12.f35303c & 128) != 0 && (r12 instanceof n)) {
                                    x0.n nVar2 = ((n) r12).K;
                                    int i13 = i4;
                                    F = r12;
                                    fVar2 = fVar2;
                                    while (nVar2 != null) {
                                        if ((nVar2.f35303c & 128) != 0) {
                                            i13++;
                                            fVar2 = fVar2;
                                            if (i13 == 1) {
                                                F = nVar2;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar2.b(F);
                                                    F = null;
                                                }
                                                fVar2.b(nVar2);
                                            }
                                        }
                                        nVar2 = nVar2.f35306f;
                                        F = F;
                                        fVar2 = fVar2;
                                    }
                                    if (i13 == 1) {
                                    }
                                }
                                i4 = 0;
                                r12 = F;
                                fVar2 = fVar2;
                            }
                            F = f.f(fVar2);
                            i4 = 0;
                            r12 = F;
                            fVar2 = fVar2;
                        }
                    }
                    if (nVarG0 == nVar) {
                        break;
                    }
                    nVarG0 = nVarG0.f35306f;
                    i4 = 0;
                }
                i12++;
                if (i12 >= i11) {
                    break;
                    break;
                }
                i4 = 0;
            }
        }
        fVar.f();
    }

    public void i() {
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f31895c;
        j7 j7Var = (j7) this.f31896d;
        if (j7Var.E()) {
            if (!aVar.C()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!aVar.D()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.f31894b) {
                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (((m2.a) this.f31900h) != null) {
                this.f31894b = true;
                try {
                    if (!((l1) ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).f16407c).isEmpty()) {
                        if (aVar.f1214c != null) {
                            l(aVar, true);
                        } else {
                            k(aVar);
                        }
                    }
                    l(aVar, false);
                } finally {
                    this.f31894b = false;
                }
            }
        }
    }

    public boolean j(androidx.compose.ui.node.a aVar, boolean z2, boolean z8) {
        m2.a aVar2;
        boolean zB;
        boolean zC;
        q1.p0 placementScope;
        u uVar;
        androidx.compose.ui.node.a aVarR;
        j0 j0Var;
        g0 g0Var;
        j0 j0Var2;
        g0 g0Var2;
        n0.f fVar = (n0.f) this.f31899g;
        androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) this.f31895c;
        boolean z10 = aVar.f1213b0;
        m0 m0Var = aVar.T;
        int i4 = 0;
        if (z10 || (!aVar.D() && !m0Var.f31872o.O && ((!m0Var.f31862d || !f(aVar)) && !kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE) && ((!m0Var.f31865g || (aVar.q() != 1 && ((j0Var2 = m0Var.f31873p) == null || (g0Var2 = j0Var2.L) == null || !g0Var2.e()))) && !m0Var.f31872o.P.e() && ((j0Var = m0Var.f31873p) == null || (g0Var = j0Var.L) == null || !g0Var.e()))))) {
            return false;
        }
        if (m0Var.f31865g || m0Var.f31862d) {
            if (aVar == aVar3) {
                aVar2 = (m2.a) this.f31900h;
                kotlin.jvm.internal.m.c(aVar2);
            } else {
                aVar2 = null;
            }
            zB = (m0Var.f31865g && z2) ? b(aVar, aVar2) : false;
            zC = c(aVar, aVar2);
        } else {
            zC = false;
            zB = false;
        }
        if (z8) {
            if ((zB || m0Var.f31866h) && kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE) && z2) {
                aVar.F();
            }
            if (m0Var.f31863e && (aVar == aVar3 || ((aVarR = aVar.r()) != null && aVarR.D() && m0Var.f31872o.O))) {
                if (aVar == aVar3) {
                    if (aVar.f1215c0 == 3) {
                        aVar.e();
                    }
                    androidx.compose.ui.node.a aVarR2 = aVar.r();
                    if (aVarR2 == null || (uVar = (u) aVarR2.S.f6747c) == null || (placementScope = uVar.D) == null) {
                        placementScope = ((t1.s) f.B(aVar)).getPlacementScope();
                    }
                    q1.p0.g(placementScope, m0Var.f31872o, 0, 0);
                } else {
                    aVar.L();
                }
                ((n0.f) ((v) this.f31897e).f31915b).b(aVar);
                aVar.f1211a0 = true;
            }
        }
        if (fVar.k()) {
            int i10 = fVar.f28283c;
            if (i10 > 0) {
                Object[] objArr = fVar.f28281a;
                do {
                    q0 q0Var = (q0) objArr[i4];
                    androidx.compose.ui.node.a aVar4 = q0Var.f31887a;
                    boolean z11 = q0Var.f31889c;
                    if (aVar4.C()) {
                        if (q0Var.f31888b) {
                            n(aVar4, z11);
                        } else {
                            p(aVar4, z11);
                        }
                    }
                    i4++;
                } while (i4 < i10);
            }
            fVar.f();
        }
        return zC;
    }

    public void k(androidx.compose.ui.node.a aVar) {
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if (f(aVar2)) {
                    if (f.x(aVar2)) {
                        l(aVar2, true);
                    } else {
                        k(aVar2);
                    }
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public void l(androidx.compose.ui.node.a aVar, boolean z2) {
        m2.a aVar2;
        if (aVar == ((androidx.compose.ui.node.a) this.f31895c)) {
            aVar2 = (m2.a) this.f31900h;
            kotlin.jvm.internal.m.c(aVar2);
        } else {
            aVar2 = null;
        }
        if (z2) {
            b(aVar, aVar2);
        } else {
            c(aVar, aVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x0080 A[RETURN] */
    public boolean m(androidx.compose.ui.node.a aVar, boolean z2) {
        j7 j7Var = (j7) this.f31896d;
        m0 m0Var = aVar.T;
        int iD = t.f.d(m0Var.f31861c);
        if (iD == 0) {
            if ((m0Var.f31865g && !m0Var.f31866h) || z2) {
                m0Var.f31866h = true;
                m0Var.f31867i = true;
                m0Var.f31863e = true;
                m0Var.f31864f = true;
                if (!aVar.f1213b0) {
                    androidx.compose.ui.node.a aVarR = aVar.r();
                    if (!kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE) && ((aVarR == null || !aVarR.T.f31865g) && (aVarR == null || !aVarR.T.f31866h))) {
                        j7Var.a(aVar, true);
                    } else if (aVar.D() && ((aVarR == null || !aVarR.T.f31863e) && (aVarR == null || !aVarR.T.f31862d))) {
                        j7Var.a(aVar, false);
                    }
                    if (!this.f31894b) {
                        return true;
                    }
                }
            }
        } else if (iD != 1) {
            if (iD == 2) {
                if (m0Var.f31865g) {
                    m0Var.f31866h = true;
                    m0Var.f31867i = true;
                    m0Var.f31863e = true;
                    m0Var.f31864f = true;
                    if (!aVar.f1213b0) {
                        androidx.compose.ui.node.a aVarR2 = aVar.r();
                        if (!kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE)) {
                            if (aVar.D()) {
                                j7Var.a(aVar, false);
                            }
                        } else if (aVar.D()) {
                            j7Var.a(aVar, false);
                        }
                        if (!this.f31894b) {
                            return true;
                        }
                    }
                } else {
                    m0Var.f31866h = true;
                    m0Var.f31867i = true;
                    m0Var.f31863e = true;
                    m0Var.f31864f = true;
                    if (!aVar.f1213b0) {
                        androidx.compose.ui.node.a aVarR3 = aVar.r();
                        if (!kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE)) {
                            if (aVar.D()) {
                                j7Var.a(aVar, false);
                            }
                        } else if (aVar.D()) {
                            j7Var.a(aVar, false);
                        }
                        if (!this.f31894b) {
                            return true;
                        }
                    }
                }
            } else if (iD != 3) {
                if (iD != 4) {
                    throw new bb.m(false);
                }
                if (m0Var.f31865g) {
                    m0Var.f31866h = true;
                    m0Var.f31867i = true;
                    m0Var.f31863e = true;
                    m0Var.f31864f = true;
                    if (!aVar.f1213b0) {
                        androidx.compose.ui.node.a aVarR4 = aVar.r();
                        if (!kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE)) {
                            if (aVar.D()) {
                                j7Var.a(aVar, false);
                            }
                        } else if (aVar.D()) {
                            j7Var.a(aVar, false);
                        }
                        if (!this.f31894b) {
                            return true;
                        }
                    }
                } else {
                    m0Var.f31866h = true;
                    m0Var.f31867i = true;
                    m0Var.f31863e = true;
                    m0Var.f31864f = true;
                    if (!aVar.f1213b0) {
                        androidx.compose.ui.node.a aVarR5 = aVar.r();
                        if (!kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE)) {
                            if (aVar.D()) {
                                j7Var.a(aVar, false);
                            }
                        } else if (aVar.D()) {
                            j7Var.a(aVar, false);
                        }
                        if (!this.f31894b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean n(androidx.compose.ui.node.a aVar, boolean z2) {
        androidx.compose.ui.node.a aVarR;
        androidx.compose.ui.node.a aVarR2;
        j0 j0Var;
        g0 g0Var;
        j7 j7Var = (j7) this.f31896d;
        androidx.compose.ui.node.a aVar2 = aVar.f1214c;
        m0 m0Var = aVar.T;
        if (aVar2 == null) {
            throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iD = t.f.d(m0Var.f31861c);
        if (iD != 0) {
            if (iD != 1) {
                if (iD != 2 && iD != 3) {
                    if (iD != 4) {
                        throw new bb.m(false);
                    }
                    if (!m0Var.f31865g || z2) {
                        m0Var.f31865g = true;
                        m0Var.f31862d = true;
                        if (!aVar.f1213b0) {
                            if ((kotlin.jvm.internal.m.a(aVar.E(), Boolean.TRUE) || (m0Var.f31865g && (aVar.q() == 1 || !((j0Var = m0Var.f31873p) == null || (g0Var = j0Var.L) == null || !g0Var.e())))) && ((aVarR = aVar.r()) == null || !aVarR.T.f31865g)) {
                                j7Var.a(aVar, true);
                            } else if ((aVar.D() || (m0Var.f31862d && f(aVar))) && ((aVarR2 = aVar.r()) == null || !aVarR2.T.f31862d)) {
                                j7Var.a(aVar, false);
                            }
                            if (!this.f31894b) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        ((n0.f) this.f31899g).b(new q0(aVar, true, z2));
        return false;
    }

    public boolean o(androidx.compose.ui.node.a aVar, boolean z2) {
        androidx.compose.ui.node.a aVarR;
        m0 m0Var = aVar.T;
        int iD = t.f.d(m0Var.f31861c);
        if (iD != 0 && iD != 1 && iD != 2 && iD != 3) {
            if (iD != 4) {
                throw new bb.m(false);
            }
            if (z2 || aVar.D() != m0Var.f31872o.O || (!m0Var.f31862d && !m0Var.f31863e)) {
                m0Var.f31863e = true;
                m0Var.f31864f = true;
                if (!aVar.f1213b0) {
                    if (m0Var.f31872o.O && (((aVarR = aVar.r()) == null || !aVarR.T.f31863e) && (aVarR == null || !aVarR.T.f31862d))) {
                        ((j7) this.f31896d).a(aVar, false);
                    }
                    if (!this.f31894b) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean p(androidx.compose.ui.node.a aVar, boolean z2) {
        androidx.compose.ui.node.a aVarR;
        m0 m0Var = aVar.T;
        m0 m0Var2 = aVar.T;
        int iD = t.f.d(m0Var.f31861c);
        if (iD != 0 && iD != 1) {
            if (iD == 2 || iD == 3) {
                ((n0.f) this.f31899g).b(new q0(aVar, false, z2));
            } else {
                if (iD != 4) {
                    throw new bb.m(false);
                }
                if (!m0Var2.f31862d || z2) {
                    m0Var2.f31862d = true;
                    if (!aVar.f1213b0) {
                        if ((aVar.D() || (m0Var2.f31862d && f(aVar))) && ((aVarR = aVar.r()) == null || !aVarR.T.f31862d)) {
                            ((j7) this.f31896d).a(aVar, false);
                        }
                        if (!this.f31894b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void q(long j) {
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f31895c;
        m2.a aVar2 = (m2.a) this.f31900h;
        if (aVar2 == null ? false : m2.a.b(aVar2.f28095a, j)) {
            return;
        }
        if (this.f31894b) {
            throw new IllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.f31900h = new m2.a(j);
        androidx.compose.ui.node.a aVar3 = aVar.f1214c;
        m0 m0Var = aVar.T;
        if (aVar3 != null) {
            m0Var.f31865g = true;
        }
        m0Var.f31862d = true;
        ((j7) this.f31896d).a(aVar, aVar3 != null);
    }

    public r0(androidx.compose.ui.node.a aVar) {
        this.f31895c = aVar;
        this.f31896d = new j7(24);
        this.f31897e = new v(1);
        this.f31898f = new n0.f(new androidx.compose.ui.node.a[16]);
        this.f31893a = 1L;
        this.f31899g = new n0.f(new q0[16]);
    }
}
