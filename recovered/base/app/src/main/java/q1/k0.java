package q1;

import af.y1;
import cf.e1;
import cf.th;
import j0.v2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30195b;

    public /* synthetic */ k0(Object obj, int i4) {
        this.f30194a = i4;
        this.f30195b = obj;
    }

    @Override // q1.h0
    public final int a(o oVar, List list, int i4) {
        Integer num;
        switch (this.f30194a) {
            case 0:
                v2 v2Var = (v2) this.f30195b;
                ArrayList arrayListQ = s1.f.q(oVar);
                v2Var.getClass();
                ArrayList arrayList = new ArrayList(arrayListQ.size());
                int size = arrayListQ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    List list2 = (List) arrayListQ.get(i10);
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        arrayList2.add(new k((g0) list2.get(i11), 2, 2, 0));
                    }
                    arrayList.add(arrayList2);
                }
                return v2Var.a(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(i4, 0, 13)).getHeight();
            default:
                if (list.isEmpty()) {
                    num = null;
                } else {
                    Integer numValueOf = Integer.valueOf(((g0) list.get(0)).c(i4));
                    int iB = th.B(list);
                    int i12 = 1;
                    if (1 <= iB) {
                        while (true) {
                            Integer numValueOf2 = Integer.valueOf(((g0) list.get(i12)).c(i4));
                            if (numValueOf2.compareTo(numValueOf) > 0) {
                                numValueOf = numValueOf2;
                            }
                            if (i12 != iB) {
                                i12++;
                            }
                        }
                    }
                    num = numValueOf;
                }
                if (num != null) {
                    return num.intValue();
                }
                return 0;
        }
    }

    @Override // q1.h0
    public final int b(o oVar, List list, int i4) {
        Integer num;
        switch (this.f30194a) {
            case 0:
                v2 v2Var = (v2) this.f30195b;
                ArrayList arrayListQ = s1.f.q(oVar);
                v2Var.getClass();
                ArrayList arrayList = new ArrayList(arrayListQ.size());
                int size = arrayListQ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    List list2 = (List) arrayListQ.get(i10);
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        arrayList2.add(new k((g0) list2.get(i11), 1, 1, 0));
                    }
                    arrayList.add(arrayList2);
                }
                return v2Var.a(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(0, i4, 7)).getWidth();
            default:
                if (list.isEmpty()) {
                    num = null;
                } else {
                    Integer numValueOf = Integer.valueOf(((g0) list.get(0)).m(i4));
                    int iB = th.B(list);
                    int i12 = 1;
                    if (1 <= iB) {
                        while (true) {
                            Integer numValueOf2 = Integer.valueOf(((g0) list.get(i12)).m(i4));
                            if (numValueOf2.compareTo(numValueOf) > 0) {
                                numValueOf = numValueOf2;
                            }
                            if (i12 != iB) {
                                i12++;
                            }
                        }
                    }
                    num = numValueOf;
                }
                if (num != null) {
                    return num.intValue();
                }
                return 0;
        }
    }

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        Object obj;
        switch (this.f30194a) {
            case 0:
                return ((v2) this.f30195b).a(j0Var, s1.f.q(j0Var), j);
            default:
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
                int i14 = q0Var != null ? q0Var.f30208a : 0;
                if (!arrayList.isEmpty()) {
                    obj2 = arrayList.get(0);
                    int i15 = ((q0) obj2).f30209b;
                    int iB2 = th.B(arrayList);
                    if (1 <= iB2) {
                        while (true) {
                            Object obj4 = arrayList.get(i10);
                            int i16 = ((q0) obj4).f30209b;
                            if (i15 < i16) {
                                obj2 = obj4;
                                i15 = i16;
                            }
                            if (i10 != iB2) {
                                i10++;
                            }
                        }
                    }
                }
                q0 q0Var2 = (q0) obj2;
                int i17 = q0Var2 != null ? q0Var2.f30209b : 0;
                ((s.q) this.f30195b).f31755a.setValue(new m2.k(e1.a(i14, i17)));
                return j0Var.E(i14, i17, wf.u.f35061a, new y1(9, arrayList));
        }
    }

    @Override // q1.h0
    public final int d(o oVar, List list, int i4) {
        Integer num;
        switch (this.f30194a) {
            case 0:
                v2 v2Var = (v2) this.f30195b;
                ArrayList arrayListQ = s1.f.q(oVar);
                v2Var.getClass();
                ArrayList arrayList = new ArrayList(arrayListQ.size());
                int size = arrayListQ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    List list2 = (List) arrayListQ.get(i10);
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        arrayList2.add(new k((g0) list2.get(i11), 2, 1, 0));
                    }
                    arrayList.add(arrayList2);
                }
                return v2Var.a(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(0, i4, 7)).getWidth();
            default:
                if (list.isEmpty()) {
                    num = null;
                } else {
                    Integer numValueOf = Integer.valueOf(((g0) list.get(0)).r(i4));
                    int iB = th.B(list);
                    int i12 = 1;
                    if (1 <= iB) {
                        while (true) {
                            Integer numValueOf2 = Integer.valueOf(((g0) list.get(i12)).r(i4));
                            if (numValueOf2.compareTo(numValueOf) > 0) {
                                numValueOf = numValueOf2;
                            }
                            if (i12 != iB) {
                                i12++;
                            }
                        }
                    }
                    num = numValueOf;
                }
                if (num != null) {
                    return num.intValue();
                }
                return 0;
        }
    }

    @Override // q1.h0
    public final int e(o oVar, List list, int i4) {
        Integer num;
        switch (this.f30194a) {
            case 0:
                v2 v2Var = (v2) this.f30195b;
                ArrayList arrayListQ = s1.f.q(oVar);
                v2Var.getClass();
                ArrayList arrayList = new ArrayList(arrayListQ.size());
                int size = arrayListQ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    List list2 = (List) arrayListQ.get(i10);
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        arrayList2.add(new k((g0) list2.get(i11), 1, 2, 0));
                    }
                    arrayList.add(arrayList2);
                }
                return v2Var.a(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(i4, 0, 13)).getHeight();
            default:
                if (list.isEmpty()) {
                    num = null;
                } else {
                    Integer numValueOf = Integer.valueOf(((g0) list.get(0)).S(i4));
                    int iB = th.B(list);
                    int i12 = 1;
                    if (1 <= iB) {
                        while (true) {
                            Integer numValueOf2 = Integer.valueOf(((g0) list.get(i12)).S(i4));
                            if (numValueOf2.compareTo(numValueOf) > 0) {
                                numValueOf = numValueOf2;
                            }
                            if (i12 != iB) {
                                i12++;
                            }
                        }
                    }
                    num = numValueOf;
                }
                if (num != null) {
                    return num.intValue();
                }
                return 0;
        }
    }
}
