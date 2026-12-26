package q2;

import af.y1;
import cf.th;
import java.util.ArrayList;
import java.util.List;
import q1.g0;
import q1.h0;
import q1.i0;
import q1.j0;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f30269b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f30270c = new e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30271a;

    public /* synthetic */ e(int i4) {
        this.f30271a = i4;
    }

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        Object obj;
        int iMax;
        switch (this.f30271a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((g0) list.get(i4)).B(j));
                }
                Object obj2 = null;
                int i10 = 1;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i11 = ((q0) obj).f30208a;
                    int iB = th.B(arrayList);
                    if (1 <= iB) {
                        int i12 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i12);
                            int i13 = ((q0) obj3).f30208a;
                            if (i11 < i13) {
                                obj = obj3;
                                i11 = i13;
                            }
                            if (i12 != iB) {
                                i12++;
                            }
                        }
                    }
                }
                q0 q0Var = (q0) obj;
                int iJ = q0Var != null ? q0Var.f30208a : m2.a.j(j);
                if (!arrayList.isEmpty()) {
                    obj2 = arrayList.get(0);
                    int i14 = ((q0) obj2).f30209b;
                    int iB2 = th.B(arrayList);
                    if (1 <= iB2) {
                        while (true) {
                            Object obj4 = arrayList.get(i10);
                            int i15 = ((q0) obj4).f30209b;
                            if (i14 < i15) {
                                obj2 = obj4;
                                i14 = i15;
                            }
                            if (i10 != iB2) {
                                i10++;
                            }
                        }
                    }
                }
                q0 q0Var2 = (q0) obj2;
                return j0Var.E(iJ, q0Var2 != null ? q0Var2.f30209b : m2.a.i(j), wf.u.f35061a, new y1(7, arrayList));
            default:
                int size2 = list.size();
                wf.u uVar = wf.u.f35061a;
                int i16 = 0;
                if (size2 == 0) {
                    return j0Var.E(0, 0, uVar, c.f30263f);
                }
                if (size2 == 1) {
                    q0 q0VarB = ((g0) list.get(0)).B(j);
                    return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, uVar, new a1.h(q0VarB, 7));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i17 = 0; i17 < size3; i17++) {
                    arrayList2.add(((g0) list.get(i17)).B(j));
                }
                int iB3 = th.B(arrayList2);
                if (iB3 >= 0) {
                    int iMax2 = 0;
                    iMax = 0;
                    while (true) {
                        q0 q0Var3 = (q0) arrayList2.get(i16);
                        iMax2 = Math.max(iMax2, q0Var3.f30208a);
                        iMax = Math.max(iMax, q0Var3.f30209b);
                        if (i16 != iB3) {
                            i16++;
                        } else {
                            i16 = iMax2;
                        }
                    }
                } else {
                    iMax = 0;
                }
                return j0Var.E(i16, iMax, uVar, new y1(8, arrayList2));
        }
    }
}
