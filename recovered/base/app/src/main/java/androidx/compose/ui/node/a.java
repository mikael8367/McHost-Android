package androidx.compose.ui.node;

import a0.g;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import b0.d;
import b2.j;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.m;
import l0.a1;
import l0.i;
import m2.l;
import n0.f;
import p2.c;
import p2.n;
import q1.d0;
import q1.h0;
import s.f0;
import s1.a0;
import s1.b0;
import s1.b1;
import s1.c0;
import s1.c1;
import s1.d1;
import s1.e0;
import s1.f1;
import s1.g0;
import s1.i1;
import s1.j0;
import s1.k;
import s1.k0;
import s1.m0;
import s1.s0;
import s1.t0;
import s1.u;
import s1.v;
import s1.w0;
import t1.e2;
import t1.s;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements i, c1, k {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final c0 f1208e0 = new c0("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b0 f1209f0 = new b0();
    public static final j g0 = new j(7);
    public boolean C;
    public a D;
    public b1 E;
    public n F;
    public int G;
    public boolean H;
    public y1.j I;
    public final f J;
    public boolean K;
    public h0 L;
    public final v M;
    public m2.b N;
    public l O;
    public e2 P;
    public l0.v Q;
    public boolean R;
    public final c10 S;
    public final m0 T;
    public d0 U;
    public w0 V;
    public boolean W;
    public o X;
    public c Y;
    public n1.v Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1210a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1211a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1212b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1213b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1214c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1215c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1216d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f1217d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j7 f1218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f1219f;

    public a(int i4) {
        this(y1.l.f36425a.addAndGet(1), (i4 & 1) == 0);
    }

    public static void N(a aVar, boolean z2, int i4) {
        a aVarR;
        if ((i4 & 1) != 0) {
            z2 = false;
        }
        boolean z8 = (i4 & 2) != 0;
        if (aVar.f1214c == null) {
            throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        b1 b1Var = aVar.E;
        if (b1Var == null || aVar.H || aVar.f1210a) {
            return;
        }
        ((s) b1Var).t(aVar, true, z2, z8);
        j0 j0Var = aVar.T.f31873p;
        m.c(j0Var);
        m0 m0Var = j0Var.S;
        a aVarR2 = m0Var.f31859a.r();
        int i10 = m0Var.f31859a.f1215c0;
        if (aVarR2 == null || i10 == 3) {
            return;
        }
        while (aVarR2.f1215c0 == i10 && (aVarR = aVarR2.r()) != null) {
            aVarR2 = aVarR;
        }
        int iD = t.f.d(i10);
        if (iD == 0) {
            if (aVarR2.f1214c != null) {
                N(aVarR2, z2, 2);
                return;
            } else {
                P(aVarR2, z2, 2);
                return;
            }
        }
        if (iD != 1) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (aVarR2.f1214c != null) {
            aVarR2.M(z2);
        } else {
            aVarR2.O(z2);
        }
    }

    public static void P(a aVar, boolean z2, int i4) {
        b1 b1Var;
        a aVarR;
        if ((i4 & 1) != 0) {
            z2 = false;
        }
        boolean z8 = (i4 & 2) != 0;
        if (aVar.H || aVar.f1210a || (b1Var = aVar.E) == null) {
            return;
        }
        ((s) b1Var).t(aVar, false, z2, z8);
        a aVar2 = aVar.T.f31872o.f31855a0.f31859a;
        a aVarR2 = aVar2.r();
        int i10 = aVar2.f1215c0;
        if (aVarR2 == null || i10 == 3) {
            return;
        }
        while (aVarR2.f1215c0 == i10 && (aVarR = aVarR2.r()) != null) {
            aVarR2 = aVarR;
        }
        int iD = t.f.d(i10);
        if (iD == 0) {
            P(aVarR2, z2, 2);
        } else {
            if (iD != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            aVarR2.O(z2);
        }
    }

    public static void Q(a aVar) {
        m0 m0Var = aVar.T;
        if (e0.f31812a[t.f.d(m0Var.f31861c)] != 1) {
            throw new IllegalStateException("Unexpected state ".concat(f0.y(m0Var.f31861c)));
        }
        if (m0Var.f31865g) {
            N(aVar, true, 2);
            return;
        }
        if (m0Var.f31866h) {
            aVar.M(true);
        }
        if (m0Var.f31862d) {
            P(aVar, true, 2);
        } else if (m0Var.f31863e) {
            aVar.O(true);
        }
    }

    public final void A() {
        this.I = null;
        ((s) s1.f.B(this)).u();
    }

    public final void B() {
        a aVar;
        if (this.f1216d > 0) {
            this.C = true;
        }
        if (!this.f1210a || (aVar = this.D) == null) {
            return;
        }
        aVar.B();
    }

    public final boolean C() {
        return this.E != null;
    }

    public final boolean D() {
        return this.T.f31872o.N;
    }

    public final Boolean E() {
        j0 j0Var = this.T.f31873p;
        if (j0Var != null) {
            return Boolean.valueOf(j0Var.K);
        }
        return null;
    }

    public final void F() {
        a aVarR;
        if (this.f1215c0 == 3) {
            e();
        }
        j0 j0Var = this.T.f31873p;
        m.c(j0Var);
        try {
            j0Var.f31849f = true;
            if (!j0Var.G) {
                throw new IllegalStateException("replace() called on item that was not placed");
            }
            j0Var.R = false;
            boolean z2 = j0Var.K;
            j0Var.c0(j0Var.J, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
            if (z2 && !j0Var.R && (aVarR = j0Var.S.f31859a.r()) != null) {
                aVarR.M(false);
            }
            j0Var.f31849f = false;
        } catch (Throwable th2) {
            j0Var.f31849f = false;
            throw th2;
        }
    }

    public final void G(int i4, int i10, int i11) {
        if (i4 == i10) {
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i4 > i10 ? i4 + i12 : i4;
            int i14 = i4 > i10 ? i10 + i12 : (i10 + i11) - 2;
            j7 j7Var = this.f1218e;
            f fVar = (f) j7Var.f16542b;
            s1.f0 f0Var = (s1.f0) j7Var.f16543c;
            Object objM = fVar.m(i13);
            f0Var.invoke();
            ((f) j7Var.f16542b).a(i14, (a) objM);
            f0Var.invoke();
        }
        I();
        B();
        z();
    }

    public final void H(a aVar) {
        if (aVar.T.f31871n > 0) {
            m0 m0Var = this.T;
            m0Var.b(m0Var.f31871n - 1);
        }
        if (this.E != null) {
            aVar.g();
        }
        aVar.D = null;
        ((w0) aVar.S.f6748d).G = null;
        if (aVar.f1210a) {
            this.f1216d--;
            f fVar = (f) aVar.f1218e.f16542b;
            int i4 = fVar.f28283c;
            if (i4 > 0) {
                Object[] objArr = fVar.f28281a;
                int i10 = 0;
                do {
                    ((w0) ((a) objArr[i10]).S.f6748d).G = null;
                    i10++;
                } while (i10 < i4);
            }
        }
        B();
        I();
    }

    public final void I() {
        if (!this.f1210a) {
            this.K = true;
            return;
        }
        a aVarR = r();
        if (aVarR != null) {
            aVarR.I();
        }
    }

    public final void J() {
        j7 j7Var = this.f1218e;
        f fVar = (f) j7Var.f16542b;
        f fVar2 = (f) j7Var.f16542b;
        int i4 = fVar.f28283c;
        while (true) {
            i4--;
            if (-1 >= i4) {
                fVar2.f();
                ((s1.f0) j7Var.f16543c).invoke();
                return;
            }
            H((a) fVar2.f28281a[i4]);
        }
    }

    public final void K(int i4, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(f0.n("count (", i10, ") must be greater than 0").toString());
        }
        int i11 = (i10 + i4) - 1;
        if (i4 > i11) {
            return;
        }
        while (true) {
            j7 j7Var = this.f1218e;
            Object objM = ((f) j7Var.f16542b).m(i11);
            ((s1.f0) j7Var.f16543c).invoke();
            H((a) objM);
            if (i11 == i4) {
                return;
            } else {
                i11--;
            }
        }
    }

    public final void L() {
        a aVarR;
        if (this.f1215c0 == 3) {
            e();
        }
        k0 k0Var = this.T.f31872o;
        k0Var.getClass();
        try {
            k0Var.f31856f = true;
            if (!k0Var.F) {
                throw new IllegalStateException("replace called on unplaced item");
            }
            boolean z2 = k0Var.N;
            k0Var.q0(k0Var.I, k0Var.K, k0Var.J);
            if (z2 && !k0Var.V && (aVarR = k0Var.f31855a0.f31859a.r()) != null) {
                aVarR.O(false);
            }
            k0Var.f31856f = false;
        } catch (Throwable th2) {
            k0Var.f31856f = false;
            throw th2;
        }
    }

    public final void M(boolean z2) {
        b1 b1Var;
        if (this.f1210a || (b1Var = this.E) == null) {
            return;
        }
        s sVar = (s) b1Var;
        if (sVar.f32683d0.m(this, z2)) {
            sVar.w(null);
        }
    }

    public final void O(boolean z2) {
        b1 b1Var;
        if (this.f1210a || (b1Var = this.E) == null) {
            return;
        }
        s sVar = (s) b1Var;
        if (sVar.f32683d0.o(this, z2)) {
            sVar.w(null);
        }
    }

    public final void R() {
        int i4;
        c10 c10Var = this.S;
        x0.n nVar = (i1) c10Var.f6749e;
        for (x0.n nVar2 = (i1) c10Var.f6749e; nVar2 != null; nVar2 = nVar2.f35305e) {
            if (nVar2.I) {
                nVar2.v0();
            }
        }
        f fVar = (f) c10Var.C;
        if (fVar != null && (i4 = fVar.f28283c) > 0) {
            Object[] objArr = fVar.f28281a;
            int i10 = 0;
            do {
                x0.m mVar = (x0.m) objArr[i10];
                if (mVar instanceof SuspendPointerInputElement) {
                    fVar.o(i10, new ForceUpdateElement((s0) mVar));
                }
                i10++;
            } while (i10 < i4);
        }
        for (x0.n nVar3 = nVar; nVar3 != null; nVar3 = nVar3.f35305e) {
            if (nVar3.I) {
                nVar3.x0();
            }
        }
        while (nVar != null) {
            if (nVar.I) {
                nVar.r0();
            }
            nVar = nVar.f35305e;
        }
    }

    public final void S() {
        f fVarU = u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                a aVar = (a) objArr[i10];
                int i11 = aVar.f1217d0;
                aVar.f1215c0 = i11;
                if (i11 != 3) {
                    aVar.S();
                }
                i10++;
            } while (i10 < i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void T(m2.b bVar) {
        if (m.a(this.N, bVar)) {
            return;
        }
        this.N = bVar;
        z();
        a aVarR = r();
        if (aVarR != null) {
            aVarR.x();
        }
        y();
        x0.n nVar = (x0.n) this.S.f6750f;
        if ((nVar.f35304d & 16) != 0) {
            while (nVar != null) {
                if ((nVar.f35303c & 16) != 0) {
                    ?? F = nVar;
                    ?? fVar = 0;
                    while (F != 0) {
                        if (F instanceof f1) {
                            ((f1) F).S();
                        } else if ((F.f35303c & 16) != 0 && (F instanceof s1.n)) {
                            x0.n nVar2 = ((s1.n) F).K;
                            int i4 = 0;
                            F = F;
                            fVar = fVar;
                            while (nVar2 != null) {
                                if ((nVar2.f35303c & 16) != 0) {
                                    i4++;
                                    fVar = fVar;
                                    if (i4 == 1) {
                                        F = nVar2;
                                    } else {
                                        if (fVar == 0) {
                                            fVar = new f(new x0.n[16]);
                                        }
                                        if (F != 0) {
                                            fVar.b(F);
                                            F = 0;
                                        }
                                        fVar.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f35306f;
                                F = F;
                                fVar = fVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        F = s1.f.f(fVar);
                    }
                }
                if ((nVar.f35304d & 16) == 0) {
                    return;
                } else {
                    nVar = nVar.f35306f;
                }
            }
        }
    }

    public final void U(a aVar) {
        if (m.a(aVar, this.f1214c)) {
            return;
        }
        this.f1214c = aVar;
        if (aVar != null) {
            m0 m0Var = this.T;
            if (m0Var.f31873p == null) {
                m0Var.f31873p = new j0(m0Var);
            }
            c10 c10Var = this.S;
            w0 w0Var = ((u) c10Var.f6747c).F;
            for (w0 w0Var2 = (w0) c10Var.f6748d; !m.a(w0Var2, w0Var) && w0Var2 != null; w0Var2 = w0Var2.F) {
                w0Var2.z0();
            }
        }
        z();
    }

    public final void V(h0 h0Var) {
        if (m.a(this.L, h0Var)) {
            return;
        }
        this.L = h0Var;
        ((a1) this.M.f31916c).setValue(h0Var);
        z();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void W(o oVar) {
        boolean z2;
        f fVar;
        if (this.f1210a && this.X != x0.l.f35300a) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.f1213b0) {
            throw new IllegalArgumentException("modifier is updated when deactivated");
        }
        this.X = oVar;
        c10 c10Var = this.S;
        u uVar = (u) c10Var.f6747c;
        x0.n nVar = (i1) c10Var.f6749e;
        a aVar = (a) c10Var.f6746b;
        x0.n nVar2 = (x0.n) c10Var.f6750f;
        x0.n nVarC = b.f1220a;
        if (nVar2 == nVarC) {
            throw new IllegalStateException("padChain called on already padded chain");
        }
        nVar2.f35305e = nVarC;
        nVarC.f35306f = nVar2;
        f fVar2 = (f) c10Var.C;
        int i4 = 0;
        int i10 = fVar2 != null ? fVar2.f28283c : 0;
        f fVar3 = (f) c10Var.D;
        if (fVar3 == null) {
            fVar3 = new f(new x0.m[16]);
        }
        int i11 = fVar3.f28283c;
        if (i11 < 16) {
            i11 = 16;
        }
        f fVar4 = new f(new o[i11]);
        fVar4.b(oVar);
        d dVar = null;
        while (true) {
            z2 = true;
            if (!fVar4.k()) {
                break;
            }
            o oVar2 = (o) fVar4.m(fVar4.f28283c - 1);
            if (oVar2 instanceof x0.i) {
                x0.i iVar = (x0.i) oVar2;
                fVar4.b(iVar.f35297b);
                fVar4.b(iVar.f35296a);
            } else if (oVar2 instanceof x0.m) {
                fVar3.b(oVar2);
            } else {
                if (dVar == null) {
                    dVar = new d(fVar3, 25);
                }
                oVar2.d(dVar);
                dVar = dVar;
            }
        }
        if (fVar3.f28283c == i10) {
            x0.n nVar3 = nVarC.f35306f;
            int i12 = 0;
            while (nVar3 != null && i12 < i10) {
                if (fVar2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                x0.m mVar = (x0.m) fVar2.f28281a[i12];
                x0.m mVar2 = (x0.m) fVar3.f28281a[i12];
                int iA = b.a(mVar, mVar2);
                if (iA == 0) {
                    nVar3 = nVar3.f35305e;
                    break;
                }
                if (iA == 1) {
                    c10.i(mVar, mVar2, nVar3);
                }
                nVar3 = nVar3.f35306f;
                i12++;
            }
            x0.n nVar4 = nVar3;
            if (i12 >= i10) {
                z2 = false;
                fVar = fVar3;
            } else {
                if (fVar2 == null) {
                    throw new IllegalStateException("expected prior modifier list to be non-empty");
                }
                if (nVar4 == null) {
                    throw new IllegalStateException("structuralUpdate requires a non-null tail");
                }
                fVar = fVar3;
                c10Var.g(i12, fVar2, fVar, nVar4, aVar.C());
            }
        } else if (!aVar.C() && i10 == 0) {
            for (int i13 = 0; i13 < fVar3.f28283c; i13++) {
                nVarC = c10.c((x0.m) fVar3.f28281a[i13], nVarC);
            }
            for (x0.n nVar5 = nVar.f35305e; nVar5 != null && nVar5 != b.f1220a; nVar5 = nVar5.f35305e) {
                i4 |= nVar5.f35303c;
                nVar5.f35304d = i4;
            }
            fVar = fVar3;
        } else if (fVar3.f28283c != 0) {
            if (fVar2 == null) {
                fVar2 = new f(new x0.m[16]);
            }
            fVar = fVar3;
            c10Var.g(0, fVar2, fVar, nVarC, aVar.C());
        } else {
            if (fVar2 == null) {
                throw new IllegalStateException("expected prior modifier list to be non-empty");
            }
            x0.n nVar6 = nVarC.f35306f;
            for (int i14 = 0; nVar6 != null && i14 < fVar2.f28283c; i14++) {
                nVar6 = c10.d(nVar6).f35306f;
            }
            a aVarR = aVar.r();
            uVar.G = aVarR != null ? (u) aVarR.S.f6747c : null;
            c10Var.f6748d = uVar;
            z2 = false;
            fVar = fVar3;
        }
        c10Var.C = fVar;
        if (fVar2 != null) {
            fVar2.f();
        } else {
            fVar2 = null;
        }
        c10Var.D = fVar2;
        t0 t0Var = b.f1220a;
        x0.n nVar7 = t0Var.f35306f;
        if (nVar7 != null) {
            nVar = nVar7;
        }
        nVar.f35305e = null;
        t0Var.f35306f = null;
        t0Var.f35304d = -1;
        t0Var.D = null;
        if (nVar == t0Var) {
            throw new IllegalStateException("trimChain did not update the head");
        }
        c10Var.f6750f = nVar;
        if (z2) {
            c10Var.h();
        }
        this.T.e();
        if (c10Var.e(512) && this.f1214c == null) {
            U(this);
        }
    }

    public final void X() {
        if (this.f1216d <= 0 || !this.C) {
            return;
        }
        int i4 = 0;
        this.C = false;
        f fVar = this.f1219f;
        if (fVar == null) {
            fVar = new f(new a[16]);
            this.f1219f = fVar;
        }
        fVar.f();
        f fVar2 = (f) this.f1218e.f16542b;
        int i10 = fVar2.f28283c;
        if (i10 > 0) {
            Object[] objArr = fVar2.f28281a;
            do {
                a aVar = (a) objArr[i4];
                if (aVar.f1210a) {
                    fVar.c(fVar.f28283c, aVar.u());
                } else {
                    fVar.b(aVar);
                }
                i4++;
            } while (i4 < i10);
        }
        m0 m0Var = this.T;
        m0Var.f31872o.R = true;
        j0 j0Var = m0Var.f31873p;
        if (j0Var != null) {
            j0Var.N = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(b1 b1Var) {
        a aVar;
        if (this.E != null) {
            throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + f(0)).toString());
        }
        a aVar2 = this.D;
        if (aVar2 != null && !m.a(aVar2.E, b1Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(b1Var);
            sb2.append(") than the parent's owner(");
            a aVarR = r();
            sb2.append(aVarR != null ? aVarR.E : null);
            sb2.append("). This tree: ");
            sb2.append(f(0));
            sb2.append(" Parent tree: ");
            a aVar3 = this.D;
            sb2.append(aVar3 != null ? aVar3.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        a aVarR2 = r();
        m0 m0Var = this.T;
        if (aVarR2 == null) {
            m0Var.f31872o.N = true;
            j0 j0Var = m0Var.f31873p;
            if (j0Var != null) {
                j0Var.K = true;
            }
        }
        c10 c10Var = this.S;
        ((w0) c10Var.f6748d).G = aVarR2 != null ? (u) aVarR2.S.f6747c : null;
        this.E = b1Var;
        this.G = (aVarR2 != null ? aVarR2.G : -1) + 1;
        if (c10Var.e(8)) {
            A();
        }
        b1Var.getClass();
        a aVar4 = this.D;
        if (aVar4 == null || (aVar = aVar4.f1214c) == null) {
            aVar = this.f1214c;
        }
        U(aVar);
        if (!this.f1213b0) {
            for (x0.n nVar = (x0.n) c10Var.f6750f; nVar != null; nVar = nVar.f35306f) {
                nVar.q0();
            }
        }
        f fVar = (f) this.f1218e.f16542b;
        int i4 = fVar.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVar.f28281a;
            int i10 = 0;
            do {
                ((a) objArr[i10]).a(b1Var);
                i10++;
            } while (i10 < i4);
        }
        if (!this.f1213b0) {
            c10Var.f();
        }
        z();
        if (aVarR2 != null) {
            aVarR2.z();
        }
        w0 w0Var = ((u) c10Var.f6747c).F;
        for (w0 w0Var2 = (w0) c10Var.f6748d; !m.a(w0Var2, w0Var) && w0Var2 != null; w0Var2 = w0Var2.F) {
            w0Var2.W0(w0Var2.J, true);
            s1.a1 a1Var = w0Var2.W;
            if (a1Var != null) {
                a1Var.invalidate();
            }
        }
        c cVar = this.Y;
        if (cVar != null) {
            cVar.invoke(b1Var);
        }
        m0Var.e();
        if (this.f1213b0) {
            return;
        }
        x0.n nVar2 = (x0.n) c10Var.f6750f;
        if ((nVar2.f35304d & 7168) != 0) {
            while (nVar2 != null) {
                int i11 = nVar2.f35303c;
                if (((i11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) | (((i11 & 1024) != 0) | ((i11 & 2048) != 0) ? 1 : 0)) {
                    s1.f.h(nVar2);
                }
                nVar2 = nVar2.f35306f;
            }
        }
    }

    @Override // l0.i
    public final void b() {
        n nVar = this.F;
        if (nVar != null) {
            nVar.b();
        }
        d0 d0Var = this.U;
        if (d0Var != null) {
            d0Var.b();
        }
        c10 c10Var = this.S;
        w0 w0Var = ((u) c10Var.f6747c).F;
        for (w0 w0Var2 = (w0) c10Var.f6748d; !m.a(w0Var2, w0Var) && w0Var2 != null; w0Var2 = w0Var2.F) {
            w0Var2.H = true;
            w0Var2.U.invoke();
            if (w0Var2.W != null) {
                w0Var2.W0(null, false);
            }
        }
    }

    @Override // l0.i
    public final void c() {
        n nVar = this.F;
        if (nVar != null) {
            nVar.c();
        }
        d0 d0Var = this.U;
        if (d0Var != null) {
            d0Var.e(true);
        }
        this.f1213b0 = true;
        R();
        if (C()) {
            A();
        }
    }

    public final void d() {
        this.f1217d0 = this.f1215c0;
        this.f1215c0 = 3;
        f fVarU = u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                a aVar = (a) objArr[i10];
                if (aVar.f1215c0 != 3) {
                    aVar.d();
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public final void e() {
        this.f1217d0 = this.f1215c0;
        this.f1215c0 = 3;
        f fVarU = u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                a aVar = (a) objArr[i10];
                if (aVar.f1215c0 == 2) {
                    aVar.e();
                }
                i10++;
            } while (i10 < i4);
        }
    }

    public final String f(int i4) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i4; i10++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        f fVarU = u();
        int i11 = fVarU.f28283c;
        if (i11 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i12 = 0;
            do {
                sb2.append(((a) objArr[i12]).f(i4 + 1));
                i12++;
            } while (i12 < i11);
        }
        String string = sb2.toString();
        if (i4 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void g() {
        g0 g0Var;
        b1 b1Var = this.E;
        if (b1Var == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            a aVarR = r();
            sb2.append(aVarR != null ? aVarR.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        c10 c10Var = this.S;
        x0.n nVar = (x0.n) c10Var.f6750f;
        x0.n nVar2 = (i1) c10Var.f6749e;
        if ((nVar.f35304d & 1024) != 0) {
            for (x0.n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f35305e) {
                if ((nVar3.f35303c & 1024) != 0) {
                    f fVar = null;
                    x0.n nVarF = nVar3;
                    while (nVarF != null) {
                        if (nVarF instanceof b1.o) {
                            b1.o oVar = (b1.o) nVarF;
                            if (oVar.A0().a()) {
                                ((b1.f) ((s) s1.f.B(this)).getFocusOwner()).a(true, false);
                                oVar.C0();
                            }
                        } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                            int i4 = 0;
                            for (x0.n nVar4 = ((s1.n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                if ((nVar4.f35303c & 1024) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        nVarF = nVar4;
                                    } else {
                                        if (fVar == null) {
                                            fVar = new f(new x0.n[16]);
                                        }
                                        if (nVarF != null) {
                                            fVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        fVar.b(nVar4);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        nVarF = s1.f.f(fVar);
                    }
                }
            }
        }
        a aVarR2 = r();
        m0 m0Var = this.T;
        if (aVarR2 != null) {
            aVarR2.x();
            aVarR2.z();
            m0Var.f31872o.G = 3;
            j0 j0Var = m0Var.f31873p;
            if (j0Var != null) {
                j0Var.E = 3;
            }
        }
        g0 g0Var2 = m0Var.f31872o.P;
        g0Var2.f31820b = true;
        g0Var2.f31821c = false;
        g0Var2.f31823e = false;
        g0Var2.f31822d = false;
        g0Var2.f31824f = false;
        g0Var2.f31825g = false;
        g0Var2.f31826h = null;
        j0 j0Var2 = m0Var.f31873p;
        if (j0Var2 != null && (g0Var = j0Var2.L) != null) {
            g0Var.f31820b = true;
            g0Var.f31821c = false;
            g0Var.f31823e = false;
            g0Var.f31822d = false;
            g0Var.f31824f = false;
            g0Var.f31825g = false;
            g0Var.f31826h = null;
        }
        n1.v vVar = this.Z;
        if (vVar != null) {
            vVar.invoke(b1Var);
        }
        if (c10Var.e(8)) {
            A();
        }
        for (x0.n nVar5 = nVar2; nVar5 != null; nVar5 = nVar5.f35305e) {
            if (nVar5.I) {
                nVar5.x0();
            }
        }
        this.H = true;
        f fVar2 = (f) this.f1218e.f16542b;
        int i10 = fVar2.f28283c;
        if (i10 > 0) {
            Object[] objArr = fVar2.f28281a;
            int i11 = 0;
            do {
                ((a) objArr[i11]).g();
                i11++;
            } while (i11 < i10);
        }
        this.H = false;
        while (nVar2 != null) {
            if (nVar2.I) {
                nVar2.r0();
            }
            nVar2 = nVar2.f35305e;
        }
        s sVar = (s) b1Var;
        j7 j7Var = (j7) sVar.f32683d0.f31896d;
        ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16542b).l(this);
        ((com.google.android.gms.internal.p000firebaseauthapi.f) j7Var.f16543c).l(this);
        sVar.R = true;
        this.E = null;
        U(null);
        this.G = 0;
        k0 k0Var = m0Var.f31872o;
        k0Var.D = Integer.MAX_VALUE;
        k0Var.C = Integer.MAX_VALUE;
        k0Var.N = false;
        j0 j0Var3 = m0Var.f31873p;
        if (j0Var3 != null) {
            j0Var3.D = Integer.MAX_VALUE;
            j0Var3.C = Integer.MAX_VALUE;
            j0Var3.K = false;
        }
    }

    public final void h(d1.s sVar) {
        ((w0) this.S.f6748d).w0(sVar);
    }

    @Override // l0.i
    public final void i() {
        if (!C()) {
            throw new IllegalArgumentException("onReuse is only expected on attached node");
        }
        n nVar = this.F;
        if (nVar != null) {
            nVar.i();
        }
        d0 d0Var = this.U;
        if (d0Var != null) {
            d0Var.e(false);
        }
        if (this.f1213b0) {
            this.f1213b0 = false;
            A();
        } else {
            R();
        }
        this.f1212b = y1.l.f36425a.addAndGet(1);
        c10 c10Var = this.S;
        for (x0.n nVar2 = (x0.n) c10Var.f6750f; nVar2 != null; nVar2 = nVar2.f35306f) {
            nVar2.q0();
        }
        c10Var.f();
        Q(this);
    }

    public final void j() {
        if (this.f1214c != null) {
            N(this, false, 1);
        } else {
            P(this, false, 1);
        }
        k0 k0Var = this.T.f31872o;
        m2.a aVar = k0Var.E ? new m2.a(k0Var.f30211d) : null;
        if (aVar != null) {
            b1 b1Var = this.E;
            if (b1Var != null) {
                ((s) b1Var).p(this, aVar.f28095a);
                return;
            }
            return;
        }
        b1 b1Var2 = this.E;
        if (b1Var2 != null) {
            ((s) b1Var2).o(true);
        }
    }

    public final List k() {
        j0 j0Var = this.T.f31873p;
        m.c(j0Var);
        f fVar = j0Var.M;
        m0 m0Var = j0Var.S;
        m0Var.f31859a.m();
        if (!j0Var.N) {
            return fVar.e();
        }
        a aVar = m0Var.f31859a;
        f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                a aVar2 = (a) objArr[i10];
                if (fVar.f28283c <= i10) {
                    j0 j0Var2 = aVar2.T.f31873p;
                    m.c(j0Var2);
                    fVar.b(j0Var2);
                } else {
                    j0 j0Var3 = aVar2.T.f31873p;
                    m.c(j0Var3);
                    fVar.o(i10, j0Var3);
                }
                i10++;
            } while (i10 < i4);
        }
        fVar.n(((n0.c) aVar.m()).f28275a.f28283c, fVar.f28283c);
        j0Var.N = false;
        return fVar.e();
    }

    public final List l() {
        return this.T.f31872o.h0();
    }

    public final List m() {
        return u().e();
    }

    public final y1.j n() {
        if (!this.S.e(8) || this.I != null) {
            return this.I;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f26126a = new y1.j();
        d1 snapshotObserver = ((s) s1.f.B(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f31801d, new g(16, this, c0Var));
        y1.j jVar = (y1.j) c0Var.f26126a;
        this.I = jVar;
        return jVar;
    }

    public final List o() {
        return ((f) this.f1218e.f16542b).e();
    }

    @Override // s1.c1
    public final boolean p() {
        return C();
    }

    public final int q() {
        int i4;
        j0 j0Var = this.T.f31873p;
        if (j0Var == null || (i4 = j0Var.E) == 0) {
            return 3;
        }
        return i4;
    }

    public final a r() {
        a aVar = this.D;
        while (aVar != null && aVar.f1210a) {
            aVar = aVar.D;
        }
        return aVar;
    }

    public final int s() {
        return this.T.f31872o.D;
    }

    public final f t() {
        boolean z2 = this.K;
        f fVar = this.J;
        if (z2) {
            fVar.f();
            fVar.c(fVar.f28283c, u());
            Arrays.sort(fVar.f28281a, 0, fVar.f28283c, g0);
            this.K = false;
        }
        return fVar;
    }

    public final String toString() {
        return t1.f0.z(this) + " children: " + ((n0.c) m()).f28275a.f28283c + " measurePolicy: " + this.L;
    }

    public final f u() {
        X();
        if (this.f1216d == 0) {
            return (f) this.f1218e.f16542b;
        }
        f fVar = this.f1219f;
        m.c(fVar);
        return fVar;
    }

    public final void v(long j, s1.s sVar, boolean z2, boolean z8) {
        c10 c10Var = this.S;
        ((w0) c10Var.f6748d).H0(w0.f31927a0, ((w0) c10Var.f6748d).B0(j), sVar, z2, z8);
    }

    public final void w(int i4, a aVar) {
        if (aVar.D != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(aVar);
            sb2.append(" because it already has a parent. This tree: ");
            sb2.append(f(0));
            sb2.append(" Other tree: ");
            a aVar2 = aVar.D;
            sb2.append(aVar2 != null ? aVar2.f(0) : null);
            throw new IllegalStateException(sb2.toString().toString());
        }
        if (aVar.E != null) {
            throw new IllegalStateException(("Cannot insert " + aVar + " because it already has an owner. This tree: " + f(0) + " Other tree: " + aVar.f(0)).toString());
        }
        aVar.D = this;
        j7 j7Var = this.f1218e;
        ((f) j7Var.f16542b).a(i4, aVar);
        ((s1.f0) j7Var.f16543c).invoke();
        I();
        if (aVar.f1210a) {
            this.f1216d++;
        }
        B();
        b1 b1Var = this.E;
        if (b1Var != null) {
            aVar.a(b1Var);
        }
        if (aVar.T.f31871n > 0) {
            m0 m0Var = this.T;
            m0Var.b(m0Var.f31871n + 1);
        }
    }

    public final void x() {
        if (this.W) {
            c10 c10Var = this.S;
            w0 w0Var = (u) c10Var.f6747c;
            w0 w0Var2 = ((w0) c10Var.f6748d).G;
            this.V = null;
            while (!m.a(w0Var, w0Var2)) {
                if ((w0Var != null ? w0Var.W : null) != null) {
                    this.V = w0Var;
                    break;
                }
                w0Var = w0Var != null ? w0Var.G : null;
            }
        }
        w0 w0Var3 = this.V;
        if (w0Var3 != null && w0Var3.W == null) {
            throw new IllegalStateException("layer was not set");
        }
        if (w0Var3 != null) {
            w0Var3.J0();
            return;
        }
        a aVarR = r();
        if (aVarR != null) {
            aVarR.x();
        }
    }

    public final void y() {
        c10 c10Var = this.S;
        w0 w0Var = (w0) c10Var.f6748d;
        u uVar = (u) c10Var.f6747c;
        while (w0Var != uVar) {
            m.d(w0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            a0 a0Var = (a0) w0Var;
            s1.a1 a1Var = a0Var.W;
            if (a1Var != null) {
                a1Var.invalidate();
            }
            w0Var = a0Var.F;
        }
        s1.a1 a1Var2 = ((u) c10Var.f6747c).W;
        if (a1Var2 != null) {
            a1Var2.invalidate();
        }
    }

    public final void z() {
        if (this.f1214c != null) {
            N(this, false, 3);
        } else {
            P(this, false, 3);
        }
    }

    public a(int i4, boolean z2) {
        this.f1210a = z2;
        this.f1212b = i4;
        this.f1218e = new j7(25, new f(new a[16]), new s1.f0(this, 0), false);
        this.J = new f(new a[16]);
        this.K = true;
        this.L = f1208e0;
        this.M = new v(this);
        this.N = s1.f.f31814b;
        this.O = l.f28118a;
        this.P = f1209f0;
        l0.v.f26440x.getClass();
        this.Q = l0.u.f26435b;
        this.f1215c0 = 3;
        this.f1217d0 = 3;
        this.S = new c10(this);
        this.T = new m0(this);
        this.W = true;
        this.X = x0.l.f35300a;
    }
}
