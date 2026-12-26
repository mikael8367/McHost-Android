package s;

import cf.e1;
import cf.th;
import java.util.List;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f31720a;

    public h(l lVar) {
        this.f31720a = lVar;
    }

    @Override // q1.h0
    public final int a(q1.o oVar, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((q1.g0) list.get(0)).c(i4));
            int iB = th.B(list);
            int i10 = 1;
            if (1 <= iB) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((q1.g0) list.get(i10)).c(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iB) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // q1.h0
    public final int b(q1.o oVar, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((q1.g0) list.get(0)).m(i4));
            int iB = th.B(list);
            int i10 = 1;
            if (1 <= iB) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((q1.g0) list.get(i10)).m(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iB) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        q0 q0Var;
        q0 q0Var2;
        int size = list.size();
        q0[] q0VarArr = new q0[size];
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            q0Var = null;
            if (i4 >= size2) {
                break;
            }
            q1.g0 g0Var = (q1.g0) list.get(i4);
            Object objF = g0Var.F();
            j jVar = objF instanceof j ? (j) objF : null;
            if (jVar != null && jVar.f31724a) {
                q0VarArr[i4] = g0Var.B(j);
            }
            i4++;
        }
        int size3 = list.size();
        for (int i10 = 0; i10 < size3; i10++) {
            q1.g0 g0Var2 = (q1.g0) list.get(i10);
            if (q0VarArr[i10] == null) {
                q0VarArr[i10] = g0Var2.B(j);
            }
        }
        if (size == 0) {
            q0Var2 = null;
        } else {
            q0Var2 = q0VarArr[0];
            int i11 = size - 1;
            if (i11 != 0) {
                int i12 = q0Var2 != null ? q0Var2.f30208a : 0;
                pg.f it = new pg.g(1, i11, 1).iterator();
                while (it.f29952c) {
                    q0 q0Var3 = q0VarArr[it.nextInt()];
                    int i13 = q0Var3 != null ? q0Var3.f30208a : 0;
                    if (i12 < i13) {
                        q0Var2 = q0Var3;
                        i12 = i13;
                    }
                }
            }
        }
        int i14 = q0Var2 != null ? q0Var2.f30208a : 0;
        if (size != 0) {
            q0Var = q0VarArr[0];
            int i15 = size - 1;
            if (i15 != 0) {
                int i16 = q0Var != null ? q0Var.f30209b : 0;
                pg.f it2 = new pg.g(1, i15, 1).iterator();
                while (it2.f29952c) {
                    q0 q0Var4 = q0VarArr[it2.nextInt()];
                    int i17 = q0Var4 != null ? q0Var4.f30209b : 0;
                    if (i16 < i17) {
                        q0Var = q0Var4;
                        i16 = i17;
                    }
                }
            }
        }
        int i18 = q0Var != null ? q0Var.f30209b : 0;
        this.f31720a.f31731c.setValue(new m2.k(e1.a(i14, i18)));
        return j0Var.E(i14, i18, wf.u.f35061a, new g(q0VarArr, this, i14, i18));
    }

    @Override // q1.h0
    public final int d(q1.o oVar, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((q1.g0) list.get(0)).r(i4));
            int iB = th.B(list);
            int i10 = 1;
            if (1 <= iB) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((q1.g0) list.get(i10)).r(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iB) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // q1.h0
    public final int e(q1.o oVar, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((q1.g0) list.get(0)).S(i4));
            int iB = th.B(list);
            int i10 = 1;
            if (1 <= iB) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((q1.g0) list.get(i10)).S(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iB) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
