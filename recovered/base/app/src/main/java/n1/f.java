package n1;

import com.google.android.gms.internal.ads.mh0;
import java.util.ArrayList;
import java.util.List;
import s1.f1;
import s1.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0.n f28296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mh0 f28297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q.j f28298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w0 f28299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f28300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28303i;

    public f(x0.n nVar) {
        super(0);
        this.f28296b = nVar;
        mh0 mh0Var = new mh0();
        mh0Var.f10611b = new long[2];
        this.f28297c = mh0Var;
        this.f28298d = new q.j(2);
        this.f28302h = true;
        this.f28303i = true;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x026f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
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
    @Override // n1.g
    public final boolean a(q.j jVar, q1.r rVar, b1.p pVar, boolean z2) {
        q.j jVar2;
        mh0 mh0Var;
        Object obj;
        boolean z8;
        boolean z10;
        h hVar;
        int i4;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        boolean zA = super.a(jVar, rVar, pVar, z2);
        ?? F = this.f28296b;
        boolean z13 = true;
        if (!F.I) {
            return true;
        }
        ?? fVar = 0;
        while (F != 0) {
            if (F instanceof f1) {
                this.f28299e = s1.f.z((f1) F, 16);
            } else if ((F.f35303c & 16) != 0 && (F instanceof s1.n)) {
                x0.n nVar = ((s1.n) F).K;
                int i12 = 0;
                F = F;
                fVar = fVar;
                while (nVar != null) {
                    if ((nVar.f35303c & 16) != 0) {
                        i12++;
                        fVar = fVar;
                        if (i12 == 1) {
                            F = nVar;
                        } else {
                            if (fVar == 0) {
                                fVar = new n0.f(new x0.n[16]);
                            }
                            if (F != 0) {
                                fVar.b(F);
                                F = 0;
                            }
                            fVar.b(nVar);
                        }
                    }
                    nVar = nVar.f35306f;
                    F = F;
                    fVar = fVar;
                }
                if (i12 == 1) {
                }
            }
            F = s1.f.f(fVar);
        }
        int iD = jVar.d();
        int i13 = 0;
        while (true) {
            jVar2 = this.f28298d;
            mh0Var = this.f28297c;
            if (i13 >= iD) {
                break;
            }
            long jB = jVar.b(i13);
            q qVar = (q) jVar.e(i13);
            int i14 = mh0Var.f10610a;
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    z11 = zA;
                    i10 = iD;
                    z12 = z13;
                    i11 = i13;
                    break;
                }
                z12 = z13;
                if (mh0Var.f10611b[i15] == jB) {
                    List list = qVar.f28326k;
                    List list2 = wf.t.f35060a;
                    if (list == null) {
                        list = list2;
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    ArrayList arrayList2 = qVar.f28326k;
                    if (arrayList2 != null) {
                        list2 = arrayList2;
                    }
                    int size = list2.size();
                    int i16 = 0;
                    while (i16 < size) {
                        c cVar = (c) list2.get(i16);
                        boolean z14 = zA;
                        long j = cVar.f28286a;
                        w0 w0Var = this.f28299e;
                        kotlin.jvm.internal.m.c(w0Var);
                        arrayList.add(new c(j, w0Var.k(rVar, cVar.f28287b), cVar.f28288c));
                        i16++;
                        i13 = i13;
                        size = size;
                        zA = z14;
                        iD = iD;
                    }
                    z11 = zA;
                    i10 = iD;
                    w0 w0Var2 = this.f28299e;
                    kotlin.jvm.internal.m.c(w0Var2);
                    long jK = w0Var2.k(rVar, qVar.f28323g);
                    w0 w0Var3 = this.f28299e;
                    kotlin.jvm.internal.m.c(w0Var3);
                    i11 = i13;
                    q qVar2 = new q(qVar.f28317a, qVar.f28318b, w0Var3.k(rVar, qVar.f28319c), qVar.f28320d, qVar.f28321e, qVar.f28322f, jK, qVar.f28324h, qVar.f28325i, arrayList, qVar.j, qVar.f28327l);
                    qVar2.f28328m = qVar.f28328m;
                    jVar2.c(jB, qVar2);
                    break;
                }
                i15++;
                rVar = rVar;
                z13 = z12;
            }
            i13 = i11 + 1;
            z13 = z12;
            zA = z11;
            iD = i10;
        }
        boolean z15 = zA;
        boolean z16 = z13;
        if (jVar2.d() == 0) {
            mh0Var.f10610a = 0;
            this.f28304a.f();
            return z16;
        }
        int i17 = mh0Var.f10610a;
        while (true) {
            i17--;
            if (-1 >= i17) {
                break;
            }
            long j10 = mh0Var.f10611b[i17];
            if (jVar.f30074a) {
                int i18 = jVar.f30077d;
                long[] jArr = jVar.f30075b;
                Object[] objArr = jVar.f30076c;
                int i19 = 0;
                for (int i20 = 0; i20 < i18; i20++) {
                    Object obj2 = objArr[i20];
                    if (obj2 != q.k.f30078a) {
                        if (i20 != i19) {
                            jArr[i19] = jArr[i20];
                            objArr[i19] = obj2;
                            objArr[i20] = null;
                        }
                        i19++;
                    }
                }
                jVar.f30074a = false;
                jVar.f30077d = i19;
            }
            if (r.a.b(jVar.f30075b, jVar.f30077d, j10) < 0) {
                mh0Var.b(i17);
            }
        }
        ArrayList arrayList3 = new ArrayList(jVar2.d());
        int iD2 = jVar2.d();
        for (int i21 = 0; i21 < iD2; i21++) {
            arrayList3.add(jVar2.e(i21));
        }
        h hVar2 = new h(arrayList3, pVar);
        int size2 = arrayList3.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i22);
            if (pVar.c(((q) obj).f28317a)) {
                break;
            }
            i22++;
        }
        q qVar3 = (q) obj;
        if (qVar3 != null) {
            boolean z17 = qVar3.f28320d;
            if (z2) {
                z8 = false;
                if (!this.f28302h && (z17 || qVar3.f28324h)) {
                    w0 w0Var4 = this.f28299e;
                    kotlin.jvm.internal.m.c(w0Var4);
                    this.f28302h = !o.d(qVar3, w0Var4.f30210c);
                }
            } else {
                z8 = false;
                this.f28302h = false;
            }
            boolean z18 = this.f28302h;
            boolean z19 = this.f28301g;
            if (z18 == z19 || !((i4 = hVar2.f28308d) == 3 || i4 == 4 || i4 == 5)) {
                int i23 = hVar2.f28308d;
                if (i23 == 4 && z19 && !this.f28303i) {
                    hVar2.f28308d = 3;
                } else if (i23 == 5 && z18 && z17) {
                    hVar2.f28308d = 3;
                }
            } else {
                hVar2.f28308d = z18 ? 4 : 5;
            }
        } else {
            z8 = false;
        }
        if (z15 || hVar2.f28308d != 3 || (hVar = this.f28300f) == null) {
            z10 = z16;
        } else {
            ?? r7 = hVar.f28305a;
            int size3 = r7.size();
            ?? r10 = hVar2.f28305a;
            if (size3 != r10.size()) {
                z10 = z16;
            } else {
                int size4 = r10.size();
                ?? r11 = z8;
                while (true) {
                    if (r11 >= size4) {
                        z10 = z8;
                    } else {
                        if (!c1.c.b(((q) r7.get(r11)).f28319c, ((q) r10.get(r11)).f28319c)) {
                            break;
                        }
                        r11++;
                    }
                }
                z10 = z16;
            }
        }
        this.f28300f = hVar2;
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // n1.g
    public final void c(b1.p pVar) {
        super.c(pVar);
        h hVar = this.f28300f;
        if (hVar == null) {
            return;
        }
        this.f28301g = this.f28302h;
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        for (int i4 = 0; i4 < size; i4++) {
            q qVar = (q) r7.get(i4);
            boolean z2 = qVar.f28320d;
            long j = qVar.f28317a;
            if (!z2 && (!pVar.c(j) || !this.f28302h)) {
                mh0 mh0Var = this.f28297c;
                int i10 = mh0Var.f10610a;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (j == mh0Var.f10611b[i11]) {
                        mh0Var.b(i11);
                        break;
                    }
                }
            }
        }
        this.f28302h = false;
        this.f28303i = hVar.f28308d == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void f() {
        n0.f fVar = this.f28304a;
        int i4 = fVar.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVar.f28281a;
            int i10 = 0;
            do {
                ((f) objArr[i10]).f();
                i10++;
            } while (i10 < i4);
        }
        ?? F = this.f28296b;
        ?? fVar2 = 0;
        while (F != 0) {
            if (F instanceof f1) {
                ((f1) F).F();
            } else if ((F.f35303c & 16) != 0 && (F instanceof s1.n)) {
                x0.n nVar = ((s1.n) F).K;
                int i11 = 0;
                F = F;
                fVar2 = fVar2;
                while (nVar != null) {
                    if ((nVar.f35303c & 16) != 0) {
                        i11++;
                        fVar2 = fVar2;
                        if (i11 == 1) {
                            F = nVar;
                        } else {
                            if (fVar2 == 0) {
                                fVar2 = new n0.f(new x0.n[16]);
                            }
                            if (F != 0) {
                                fVar2.b(F);
                                F = 0;
                            }
                            fVar2.b(nVar);
                        }
                    }
                    nVar = nVar.f35306f;
                    F = F;
                    fVar2 = fVar2;
                }
                if (i11 == 1) {
                }
            }
            F = s1.f.f(fVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean g(b1.p pVar) {
        boolean z2;
        n0.f fVar;
        int i4;
        q.j jVar = this.f28298d;
        if (jVar.d() == 0) {
            z2 = false;
        } else {
            x0.n nVar = this.f28296b;
            if (nVar.I) {
                h hVar = this.f28300f;
                kotlin.jvm.internal.m.c(hVar);
                w0 w0Var = this.f28299e;
                kotlin.jvm.internal.m.c(w0Var);
                long j = w0Var.f30210c;
                ?? F = nVar;
                ?? fVar2 = 0;
                while (true) {
                    z2 = true;
                    if (F == 0) {
                        break;
                    }
                    if (F instanceof f1) {
                        ((f1) F).X(hVar, i.f28311c, j);
                    } else if ((F.f35303c & 16) != 0 && (F instanceof s1.n)) {
                        x0.n nVar2 = ((s1.n) F).K;
                        int i10 = 0;
                        F = F;
                        fVar2 = fVar2;
                        while (nVar2 != null) {
                            if ((nVar2.f35303c & 16) != 0) {
                                i10++;
                                fVar2 = fVar2;
                                if (i10 == 1) {
                                    F = nVar2;
                                } else {
                                    if (fVar2 == 0) {
                                        fVar2 = new n0.f(new x0.n[16]);
                                    }
                                    if (F != 0) {
                                        fVar2.b(F);
                                        F = 0;
                                    }
                                    fVar2.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f35306f;
                            F = F;
                            fVar2 = fVar2;
                        }
                        if (i10 == 1) {
                        }
                    }
                    F = s1.f.f(fVar2);
                }
                if (nVar.I && (i4 = (fVar = this.f28304a).f28283c) > 0) {
                    Object[] objArr = fVar.f28281a;
                    int i11 = 0;
                    do {
                        ((f) objArr[i11]).g(pVar);
                        i11++;
                    } while (i11 < i4);
                }
            } else {
                z2 = false;
            }
        }
        c(pVar);
        int i12 = jVar.f30077d;
        Object[] objArr2 = jVar.f30076c;
        for (int i13 = 0; i13 < i12; i13++) {
            objArr2[i13] = null;
        }
        jVar.f30077d = 0;
        jVar.f30074a = false;
        this.f28299e = null;
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v3, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean h(b1.p pVar, boolean z2) {
        n0.f fVar;
        int i4;
        if (this.f28298d.d() == 0) {
            return false;
        }
        ?? F = this.f28296b;
        if (!F.I) {
            return false;
        }
        h hVar = this.f28300f;
        kotlin.jvm.internal.m.c(hVar);
        w0 w0Var = this.f28299e;
        kotlin.jvm.internal.m.c(w0Var);
        long j = w0Var.f30210c;
        ?? F2 = F;
        ?? fVar2 = 0;
        while (F2 != 0) {
            if (F2 instanceof f1) {
                ((f1) F2).X(hVar, i.f28309a, j);
            } else if ((F2.f35303c & 16) != 0 && (F2 instanceof s1.n)) {
                x0.n nVar = ((s1.n) F2).K;
                int i10 = 0;
                F2 = F2;
                fVar2 = fVar2;
                while (nVar != null) {
                    if ((nVar.f35303c & 16) != 0) {
                        i10++;
                        fVar2 = fVar2;
                        if (i10 == 1) {
                            F2 = nVar;
                        } else {
                            if (fVar2 == 0) {
                                fVar2 = new n0.f(new x0.n[16]);
                            }
                            if (F2 != 0) {
                                fVar2.b(F2);
                                F2 = 0;
                            }
                            fVar2.b(nVar);
                        }
                    }
                    nVar = nVar.f35306f;
                    F2 = F2;
                    fVar2 = fVar2;
                }
                if (i10 == 1) {
                }
            }
            F2 = s1.f.f(fVar2);
        }
        if (F.I && (i4 = (fVar = this.f28304a).f28283c) > 0) {
            Object[] objArr = fVar.f28281a;
            int i11 = 0;
            do {
                f fVar3 = (f) objArr[i11];
                kotlin.jvm.internal.m.c(this.f28299e);
                fVar3.h(pVar, z2);
                i11++;
            } while (i11 < i4);
        }
        if (F.I) {
            ?? fVar4 = 0;
            while (F != 0) {
                if (F instanceof f1) {
                    ((f1) F).X(hVar, i.f28310b, j);
                } else if ((F.f35303c & 16) != 0 && (F instanceof s1.n)) {
                    x0.n nVar2 = ((s1.n) F).K;
                    int i12 = 0;
                    F = F;
                    fVar4 = fVar4;
                    while (nVar2 != null) {
                        if ((nVar2.f35303c & 16) != 0) {
                            i12++;
                            fVar4 = fVar4;
                            if (i12 == 1) {
                                F = nVar2;
                            } else {
                                if (fVar4 == 0) {
                                    fVar4 = new n0.f(new x0.n[16]);
                                }
                                if (F != 0) {
                                    fVar4.b(F);
                                    F = 0;
                                }
                                fVar4.b(nVar2);
                            }
                        }
                        nVar2 = nVar2.f35306f;
                        F = F;
                        fVar4 = fVar4;
                    }
                    if (i12 == 1) {
                    }
                }
                F = s1.f.f(fVar4);
            }
        }
        return true;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f28296b + ", children=" + this.f28304a + ", pointerIds=" + this.f28297c + ')';
    }
}
