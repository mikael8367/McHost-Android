package j0;

import cf.th;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p4 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ x.h1 C;
    public final /* synthetic */ long D;
    public final /* synthetic */ kg.e E;
    public final /* synthetic */ t0.a F;
    public final /* synthetic */ int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1.z0 f24459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24464f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(q1.z0 z0Var, t0.a aVar, kg.e eVar, kg.e eVar2, int i4, int i10, x.h1 h1Var, long j, kg.e eVar3, t0.a aVar2, int i11) {
        super(1);
        this.f24459a = z0Var;
        this.f24460b = aVar;
        this.f24461c = eVar;
        this.f24462d = eVar2;
        this.f24463e = i4;
        this.f24464f = i10;
        this.C = h1Var;
        this.D = j;
        this.E = eVar3;
        this.F = aVar2;
        this.G = i11;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        long j;
        Object obj2;
        x.h1 h1Var;
        Object obj3;
        Object obj4;
        com.google.android.gms.internal.ads.q3 q3Var;
        Object obj5;
        ArrayList arrayList;
        Integer numValueOf;
        int iIntValue;
        int i4;
        int iIntValue2;
        int iD0;
        Object obj6;
        Object obj7;
        int i10;
        int iD1;
        int iD2;
        q1.p0 p0Var = (q1.p0) obj;
        w4 w4Var = w4.f24686a;
        t0.a aVar = this.f24460b;
        q1.z0 z0Var = this.f24459a;
        List listT = z0Var.t(w4Var, aVar);
        ArrayList arrayList2 = new ArrayList(listT.size());
        int size = listT.size();
        int i11 = 0;
        while (true) {
            j = this.D;
            if (i11 >= size) {
                break;
            }
            arrayList2.add(((q1.g0) listT.get(i11)).B(j));
            i11++;
        }
        if (!arrayList2.isEmpty()) {
            obj2 = arrayList2.get(0);
            int i12 = ((q1.q0) obj2).f30209b;
            int iB = th.B(arrayList2);
            if (1 <= iB) {
                int i13 = 1;
                while (true) {
                    Object obj8 = arrayList2.get(i13);
                    int i14 = ((q1.q0) obj8).f30209b;
                    if (i12 < i14) {
                        obj2 = obj8;
                        i12 = i14;
                    }
                    if (i13 == iB) {
                        break;
                    }
                    i13++;
                }
            }
        } else {
            obj2 = null;
        }
        q1.q0 q0Var = (q1.q0) obj2;
        int i15 = q0Var != null ? q0Var.f30209b : 0;
        List listT2 = z0Var.t(w4.f24688c, this.f24461c);
        ArrayList arrayList3 = new ArrayList(listT2.size());
        int size2 = listT2.size();
        int i16 = 0;
        while (true) {
            h1Var = this.C;
            if (i16 >= size2) {
                break;
            }
            arrayList3.add(((q1.g0) listT2.get(i16)).B(cf.v.G((-h1Var.a(z0Var, z0Var.getLayoutDirection())) - h1Var.b(z0Var, z0Var.getLayoutDirection()), j, -h1Var.c(z0Var))));
            i16++;
        }
        if (!arrayList3.isEmpty()) {
            obj3 = arrayList3.get(0);
            int i17 = ((q1.q0) obj3).f30209b;
            int iB2 = th.B(arrayList3);
            if (1 <= iB2) {
                int i18 = 1;
                while (true) {
                    Object obj9 = arrayList3.get(i18);
                    int i19 = ((q1.q0) obj9).f30209b;
                    if (i17 < i19) {
                        obj3 = obj9;
                        i17 = i19;
                    }
                    if (i18 == iB2) {
                        break;
                    }
                    i18++;
                }
            }
        } else {
            obj3 = null;
        }
        q1.q0 q0Var2 = (q1.q0) obj3;
        int i20 = q0Var2 != null ? q0Var2.f30209b : 0;
        if (!arrayList3.isEmpty()) {
            obj4 = arrayList3.get(0);
            int i21 = ((q1.q0) obj4).f30208a;
            int iB3 = th.B(arrayList3);
            if (1 <= iB3) {
                int i22 = 1;
                while (true) {
                    Object obj10 = arrayList3.get(i22);
                    int i23 = ((q1.q0) obj10).f30208a;
                    if (i21 < i23) {
                        obj4 = obj10;
                        i21 = i23;
                    }
                    if (i22 == iB3) {
                        break;
                    }
                    i22++;
                }
            }
        } else {
            obj4 = null;
        }
        q1.q0 q0Var3 = (q1.q0) obj4;
        int i24 = q0Var3 != null ? q0Var3.f30208a : 0;
        List listT3 = z0Var.t(w4.f24689d, this.f24462d);
        ArrayList arrayList4 = new ArrayList(listT3.size());
        int size3 = listT3.size();
        int i25 = 0;
        while (i25 < size3) {
            int i26 = i20;
            int i27 = i24;
            q1.q0 q0VarB = ((q1.g0) listT3.get(i25)).B(cf.v.G((-h1Var.a(z0Var, z0Var.getLayoutDirection())) - h1Var.b(z0Var, z0Var.getLayoutDirection()), j, -h1Var.c(z0Var)));
            if (q0VarB.f30209b == 0 || q0VarB.f30208a == 0) {
                q0VarB = null;
            }
            if (q0VarB != null) {
                arrayList4.add(q0VarB);
            }
            i25++;
            i20 = i26;
            i24 = i27;
        }
        int i28 = i20;
        int i29 = i24;
        boolean zIsEmpty = arrayList4.isEmpty();
        int i30 = this.f24464f;
        if (zIsEmpty) {
            q3Var = null;
        } else {
            if (!arrayList4.isEmpty()) {
                obj6 = arrayList4.get(0);
                int i31 = ((q1.q0) obj6).f30208a;
                int iB4 = th.B(arrayList4);
                if (1 <= iB4) {
                    int i32 = 1;
                    while (true) {
                        Object obj11 = arrayList4.get(i32);
                        int i33 = ((q1.q0) obj11).f30208a;
                        if (i31 < i33) {
                            i31 = i33;
                            obj6 = obj11;
                        }
                        if (i32 == iB4) {
                            break;
                        }
                        i32++;
                    }
                }
            } else {
                obj6 = null;
            }
            kotlin.jvm.internal.m.c(obj6);
            int i34 = ((q1.q0) obj6).f30208a;
            if (arrayList4.isEmpty()) {
                i10 = i34;
                obj7 = null;
            } else {
                obj7 = arrayList4.get(0);
                int i35 = ((q1.q0) obj7).f30209b;
                int iB5 = th.B(arrayList4);
                if (1 <= iB5) {
                    int i36 = 1;
                    while (true) {
                        Object obj12 = arrayList4.get(i36);
                        i10 = i34;
                        int i37 = ((q1.q0) obj12).f30209b;
                        if (i35 < i37) {
                            i35 = i37;
                            obj7 = obj12;
                        }
                        if (i36 == iB5) {
                            break;
                        }
                        i36++;
                        i34 = i10;
                    }
                } else {
                    i10 = i34;
                }
            }
            kotlin.jvm.internal.m.c(obj7);
            int i38 = ((q1.q0) obj7).f30209b;
            m2.l lVar = m2.l.f28118a;
            int i39 = this.f24463e;
            if (i39 == 0) {
                if (z0Var.getLayoutDirection() == lVar) {
                    iD1 = z0Var.d0(v4.f24654c);
                } else {
                    iD2 = z0Var.d0(v4.f24654c);
                    iD1 = (i30 - iD2) - i10;
                }
            } else if (i39 != 2) {
                iD1 = (i30 - i10) / 2;
            } else if (z0Var.getLayoutDirection() == lVar) {
                iD2 = z0Var.d0(v4.f24654c);
                iD1 = (i30 - iD2) - i10;
            } else {
                iD1 = z0Var.d0(v4.f24654c);
            }
            q3Var = new com.google.android.gms.internal.ads.q3(iD1, i38, 7);
        }
        List listT4 = z0Var.t(w4.f24690e, new t0.a(-791102355, new o4(q3Var, this.E, 0), true));
        ArrayList arrayList5 = new ArrayList(listT4.size());
        int size4 = listT4.size();
        int i40 = 0;
        while (i40 < size4) {
            arrayList5.add(((q1.g0) listT4.get(i40)).B(j));
            i40++;
            listT4 = listT4;
        }
        if (arrayList5.isEmpty()) {
            arrayList = arrayList3;
            obj5 = null;
        } else {
            obj5 = arrayList5.get(0);
            int i41 = ((q1.q0) obj5).f30209b;
            int iB6 = th.B(arrayList5);
            if (1 <= iB6) {
                int i42 = i41;
                Object obj13 = obj5;
                int i43 = 1;
                while (true) {
                    Object obj14 = arrayList5.get(i43);
                    arrayList = arrayList3;
                    int i44 = ((q1.q0) obj14).f30209b;
                    if (i42 < i44) {
                        i42 = i44;
                        obj13 = obj14;
                    }
                    if (i43 == iB6) {
                        break;
                    }
                    i43++;
                    arrayList3 = arrayList;
                }
                obj5 = obj13;
            } else {
                arrayList = arrayList3;
            }
        }
        q1.q0 q0Var4 = (q1.q0) obj5;
        Integer numValueOf2 = q0Var4 != null ? Integer.valueOf(q0Var4.f30209b) : null;
        if (q3Var != null) {
            int i45 = q3Var.f11888c;
            if (numValueOf2 == null) {
                iIntValue2 = z0Var.d0(v4.f24654c) + i45;
                iD0 = h1Var.c(z0Var);
            } else {
                iIntValue2 = numValueOf2.intValue() + i45;
                iD0 = z0Var.d0(v4.f24654c);
            }
            numValueOf = Integer.valueOf(iD0 + iIntValue2);
        } else {
            numValueOf = null;
        }
        if (i28 != 0) {
            iIntValue = i28 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : h1Var.c(z0Var));
        } else {
            iIntValue = 0;
        }
        t0.a aVar2 = this.F;
        x.h1 h1Var2 = this.C;
        q1.z0 z0Var2 = this.f24459a;
        Integer num = numValueOf;
        ArrayList arrayList6 = arrayList;
        List listT5 = z0Var2.t(w4.f24687b, new t0.a(495329982, new n4(h1Var2, z0Var2, arrayList2, i15, arrayList5, numValueOf2, aVar2, 0), true));
        ArrayList arrayList7 = new ArrayList(listT5.size());
        int size5 = listT5.size();
        for (int i46 = 0; i46 < size5; i46++) {
            arrayList7.add(((q1.g0) listT5.get(i46)).B(j));
        }
        int size6 = arrayList7.size();
        for (int i47 = 0; i47 < size6; i47++) {
            q1.p0.d(p0Var, (q1.q0) arrayList7.get(i47), 0, 0);
        }
        int i48 = 0;
        int size7 = arrayList2.size();
        int i49 = 0;
        while (i49 < size7) {
            q1.p0.d(p0Var, (q1.q0) arrayList2.get(i49), i48, i48);
            i49++;
            i48 = 0;
        }
        int size8 = arrayList6.size();
        int i50 = 0;
        while (true) {
            i4 = this.G;
            if (i50 >= size8) {
                break;
            }
            q1.p0.d(p0Var, (q1.q0) arrayList6.get(i50), h1Var.a(z0Var, z0Var.getLayoutDirection()) + ((i30 - i29) / 2), i4 - iIntValue);
            i50++;
        }
        int size9 = arrayList5.size();
        for (int i51 = 0; i51 < size9; i51++) {
            q1.p0.d(p0Var, (q1.q0) arrayList5.get(i51), 0, i4 - (numValueOf2 != null ? numValueOf2.intValue() : 0));
        }
        if (q3Var != null) {
            int size10 = arrayList4.size();
            for (int i52 = 0; i52 < size10; i52++) {
                q1.q0 q0Var5 = (q1.q0) arrayList4.get(i52);
                int i53 = q3Var.f11887b;
                kotlin.jvm.internal.m.c(num);
                q1.p0.d(p0Var, q0Var5, i53, i4 - num.intValue());
            }
        }
        return vf.r.f34459a;
    }
}
