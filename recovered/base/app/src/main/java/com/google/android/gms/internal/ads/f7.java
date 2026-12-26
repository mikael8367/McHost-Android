package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7905e;

    public static void a(rh.l lVar, uh.d dVar) {
        int iA = lVar.f31660e.a(1);
        while (iA != -1 && !dVar.d(iA)) {
            lVar.b();
            iA = lVar.f31660e.a(1);
        }
    }

    public static String b(String str) {
        return s.f0.o("'", str.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t"), "'");
    }

    public static uh.d c(rh.l lVar) {
        sh.a aVar = ((sh.i0) lVar.f31674b).f32243a;
        uh.d dVar = new uh.d(new int[0]);
        for (rh.m mVar = lVar.f31662g; mVar != null; mVar = mVar.f31676a) {
            int i4 = mVar.f31677b;
            if (i4 < 0) {
                break;
            }
            dVar.c(aVar.c(((sh.s0) ((sh.h) ((ArrayList) aVar.f32204c).get(i4)).c(0)).f32287d));
        }
        dVar.f();
        return dVar;
    }

    public static String d(rh.c cVar) {
        if (cVar == null) {
            return "<no token>";
        }
        int i4 = cVar.f31637a;
        String strA = cVar.a();
        if (strA == null) {
            strA = i4 == -1 ? "<EOF>" : s.f0.n("<", i4, ">");
        }
        return b(strA);
    }

    public void e(rh.l lVar) {
        uh.d dVar;
        if (this.f7902b == lVar.f31660e.f6020c && (dVar = (uh.d) this.f7904d) != null && dVar.d(lVar.f31675c)) {
            lVar.b();
        }
        this.f7902b = lVar.f31660e.f6020c;
        if (((uh.d) this.f7904d) == null) {
            this.f7904d = new uh.d(new int[0]);
        }
        ((uh.d) this.f7904d).a(lVar.f31675c);
        a(lVar, c(lVar));
    }

    public rh.c f(ni.k kVar) {
        String str;
        rh.c cVarI = i(kVar);
        if (cVarI != null) {
            kVar.b();
            return cVarI;
        }
        int i4 = 0;
        if (!((sh.i0) kVar.f31674b).f32243a.d(((sh.h) ((ArrayList) ((sh.i0) kVar.f31674b).f32243a.f32204c).get(kVar.f31675c)).c(0).f32246a, kVar.f31662g).d(kVar.f31660e.a(1))) {
            if (((rh.m) this.f7905e) == null) {
                throw new rh.f(kVar);
            }
            int i10 = this.f7903c;
            rh.f fVar = new rh.f(kVar, kVar.f31660e, (rh.m) this.f7905e);
            fVar.f31672e = i10;
            fVar.f31671d = kVar.f();
            throw fVar;
        }
        if (!this.f7901a) {
            this.f7901a = true;
            rh.c cVarF = kVar.f();
            kVar.i(cVarF, "missing " + kVar.g().h(ni.k.f28486m) + " at " + d(cVarF), null);
        }
        rh.c cVarF2 = kVar.f();
        uh.d dVarG = kVar.g();
        if (!dVarG.e()) {
            if (dVarG.e()) {
                throw new RuntimeException("set is empty");
            }
            i4 = ((uh.c) dVarG.f33637a.get(0)).f33635a;
        }
        if (i4 == -1) {
            str = "<missing EOF>";
        } else {
            str = "<missing " + ni.k.f28486m.a(i4) + ">";
        }
        String str2 = str;
        rh.c cVarB = kVar.f31660e.b(-1);
        if (cVarF2.f31637a == -1 && cVarB != null) {
            cVarF2 = cVarB;
        }
        rh.d dVar = ((ni.a) kVar.f31660e.f6021d).f31647f;
        Object obj = cVarF2.f31641e.f33640a;
        return dVar.a(new uh.f((rh.r) obj, ((rh.h) ((rh.r) obj)).f31645d), i4, str2, 0, -1, -1, cVarF2.f31638b, cVarF2.f31639c);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    public void g(rh.l lVar, rh.n nVar) {
        String string;
        if (this.f7901a) {
            return;
        }
        this.f7901a = true;
        if (!(nVar instanceof rh.j)) {
            if (!(nVar instanceof rh.f)) {
                System.err.println("unknown recognition error type: ".concat(nVar.getClass().getName()));
                lVar.i(nVar.f31671d, nVar.getMessage(), nVar);
                return;
            }
            rh.n nVar2 = (rh.f) nVar;
            StringBuilder sb2 = new StringBuilder("mismatched input ");
            sb2.append(d(nVar2.f31671d));
            sb2.append(" expecting ");
            rh.p pVar = nVar2.f31668a;
            uh.d dVarB = pVar != null ? pVar.a().b(nVar2.f31672e, nVar2.f31669b) : null;
            ((ni.k) lVar).getClass();
            sb2.append(dVarB.h(ni.k.f28486m));
            lVar.i(nVar2.f31671d, sb2.toString(), nVar2);
            return;
        }
        rh.j jVar = (rh.j) nVar;
        com.google.android.gms.common.api.internal.m mVar = lVar.f31660e;
        if (mVar != null) {
            rh.c cVar = jVar.f31658f;
            if (cVar.f31637a == -1) {
                string = "<EOF>";
            } else {
                rh.c cVar2 = jVar.f31671d;
                if (cVar == null || cVar2 == null) {
                    string = "";
                } else {
                    uh.c cVarA = uh.c.a(cVar.C, cVar2.C);
                    ArrayList arrayList = (ArrayList) mVar.f6018a;
                    int i4 = cVarA.f33635a;
                    int size = cVarA.f33636b;
                    if (i4 < 0 || size < 0) {
                        string = "";
                    } else {
                        mVar.h(size);
                        if (size >= arrayList.size()) {
                            size = arrayList.size() - 1;
                        }
                        StringBuilder sb3 = new StringBuilder();
                        while (i4 <= size) {
                            rh.c cVar3 = (rh.c) arrayList.get(i4);
                            if (cVar3.f31637a == -1) {
                                break;
                            }
                            sb3.append(cVar3.a());
                            i4++;
                        }
                        string = sb3.toString();
                    }
                }
            }
        } else {
            string = "<unknown input>";
        }
        lVar.i(jVar.f31671d, "no viable alternative at input " + b(string), jVar);
    }

    public void h(rh.l lVar) {
        if (this.f7901a) {
            return;
        }
        this.f7901a = true;
        rh.c cVarF = lVar.f();
        String strD = d(cVarF);
        uh.d dVarG = lVar.g();
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("extraneous input ", strD, " expecting ");
        sbO.append(dVarG.h(ni.k.f28486m));
        lVar.i(cVarF, sbO.toString(), null);
    }

    public rh.c i(rh.l lVar) {
        if (!lVar.g().d(lVar.f31660e.a(2))) {
            return null;
        }
        h(lVar);
        lVar.b();
        rh.c cVarF = lVar.f();
        this.f7901a = false;
        this.f7904d = null;
        this.f7902b = -1;
        return cVarF;
    }

    public void j(rh.l lVar) {
        sh.h hVar = (sh.h) ((ArrayList) ((sh.i0) lVar.f31674b).f32243a.f32204c).get(lVar.f31675c);
        if (this.f7901a) {
            return;
        }
        int iA = lVar.f31660e.a(1);
        uh.d dVarC = ni.k.f28488o.c(hVar);
        if (dVarC.d(iA)) {
            this.f7905e = null;
            this.f7903c = -1;
            return;
        }
        if (dVarC.d(-2)) {
            if (((rh.m) this.f7905e) == null) {
                this.f7905e = lVar.f31662g;
                this.f7903c = lVar.f31675c;
                return;
            }
            return;
        }
        int iB = hVar.b();
        if (iB != 3 && iB != 4 && iB != 5) {
            switch (iB) {
                case 9:
                case 11:
                    h(lVar);
                    uh.d dVarG = lVar.g();
                    uh.d dVarC2 = c(lVar);
                    uh.d dVar = new uh.d(new int[0]);
                    dVar.c(dVarG);
                    dVar.c(dVarC2);
                    a(lVar, dVar);
                    return;
                case 10:
                    break;
                default:
                    return;
            }
        }
        if (i(lVar) == null) {
            throw new rh.f(lVar);
        }
    }

    public boolean k(q2 q2Var) {
        int i4;
        g7 g7Var = (g7) this.f7904d;
        bn0 bn0Var = (bn0) this.f7905e;
        if (this.f7901a) {
            this.f7901a = false;
            bn0Var.y(0);
        }
        while (true) {
            if (this.f7901a) {
                return true;
            }
            int i10 = this.f7902b;
            if (i10 < 0) {
                if (g7Var.a(q2Var, -1L) && g7Var.b(q2Var, true)) {
                    int iL = g7Var.f8204d;
                    if ((g7Var.f8201a & 1) == 1 && bn0Var.f6619c == 0) {
                        iL += l(0);
                        i4 = this.f7903c;
                    } else {
                        i4 = 0;
                    }
                    try {
                        q2Var.e(iL);
                        this.f7902b = i4;
                        i10 = i4;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iL2 = l(i10);
            int i11 = this.f7902b + this.f7903c;
            if (iL2 > 0) {
                bn0Var.A(bn0Var.f6619c + iL2);
                try {
                    q2Var.d(bn0Var.f6617a, bn0Var.f6619c, iL2);
                    bn0Var.C(bn0Var.f6619c + iL2);
                    this.f7901a = g7Var.f8206f[i11 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i11 == g7Var.f8203c) {
                i11 = -1;
            }
            this.f7902b = i11;
        }
    }

    public int l(int i4) {
        int i10;
        int i11 = 0;
        this.f7903c = 0;
        do {
            int i12 = this.f7903c;
            int i13 = i4 + i12;
            g7 g7Var = (g7) this.f7904d;
            if (i13 >= g7Var.f8203c) {
                break;
            }
            this.f7903c = i12 + 1;
            i10 = g7Var.f8206f[i13];
            i11 += i10;
        } while (i10 == 255);
        return i11;
    }
}
