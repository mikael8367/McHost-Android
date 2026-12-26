package j0;

import cf.th;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ kg.e C;
    public final /* synthetic */ t0.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x.h1 f24493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q4(t0.a aVar, kg.e eVar, kg.e eVar2, int i4, x.h1 h1Var, kg.e eVar3, t0.a aVar2, int i10) {
        super(2);
        this.f24488a = i10;
        this.f24489b = aVar;
        this.f24490c = eVar;
        this.f24491d = eVar2;
        this.f24492e = i4;
        this.f24493f = h1Var;
        this.C = eVar3;
        this.D = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        Object obj5;
        int i4;
        com.google.android.gms.internal.ads.q3 q3Var;
        ArrayList arrayList;
        Object obj6;
        Integer numValueOf;
        int iIntValue;
        int iD0;
        int iC;
        Object obj7;
        Object obj8;
        int i10;
        int iD1;
        int iD2;
        switch (this.f24488a) {
            case 0:
                q1.z0 z0Var = (q1.z0) obj;
                long j = ((m2.a) obj2).f28095a;
                int iH = m2.a.h(j);
                int iG = m2.a.g(j);
                return z0Var.E(iH, iG, wf.u.f35061a, new p4(z0Var, this.f24489b, this.f24490c, this.f24491d, this.f24492e, iH, this.f24493f, m2.a.a(j, 0, 0, 0, 0, 10), this.C, this.D, iG));
            default:
                q1.z0 z0Var2 = (q1.z0) obj;
                long j10 = ((m2.a) obj2).f28095a;
                int iH2 = m2.a.h(j10);
                int iG2 = m2.a.g(j10);
                long jA = m2.a.a(j10, 0, 0, 0, 0, 10);
                List listT = z0Var2.t(w4.f24686a, this.f24489b);
                ArrayList arrayList2 = new ArrayList(listT.size());
                int size = listT.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList2.add(((q1.g0) listT.get(i11)).B(jA));
                }
                if (arrayList2.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i12 = ((q1.q0) obj3).f30209b;
                    int iB = th.B(arrayList2);
                    if (1 <= iB) {
                        int i13 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i13);
                            int i14 = ((q1.q0) obj9).f30209b;
                            if (i12 < i14) {
                                obj3 = obj9;
                                i12 = i14;
                            }
                            if (i13 != iB) {
                                i13++;
                            }
                        }
                    }
                }
                q1.q0 q0Var = (q1.q0) obj3;
                int i15 = q0Var != null ? q0Var.f30209b : 0;
                List listT2 = z0Var2.t(w4.f24688c, this.f24490c);
                ArrayList arrayList3 = new ArrayList(listT2.size());
                int size2 = listT2.size();
                int i16 = 0;
                while (true) {
                    x.h1 h1Var = this.f24493f;
                    if (i16 >= size2) {
                        if (arrayList3.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList3.get(0);
                            int i17 = ((q1.q0) obj4).f30209b;
                            int iB2 = th.B(arrayList3);
                            if (1 <= iB2) {
                                Object obj10 = obj4;
                                int i18 = i17;
                                int i19 = 1;
                                while (true) {
                                    Object obj11 = arrayList3.get(i19);
                                    int i20 = ((q1.q0) obj11).f30209b;
                                    if (i18 < i20) {
                                        obj10 = obj11;
                                        i18 = i20;
                                    }
                                    if (i19 != iB2) {
                                        i19++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        q1.q0 q0Var2 = (q1.q0) obj4;
                        int i21 = q0Var2 != null ? q0Var2.f30209b : 0;
                        if (arrayList3.isEmpty()) {
                            i4 = iH2;
                            obj5 = null;
                        } else {
                            obj5 = arrayList3.get(0);
                            int i22 = ((q1.q0) obj5).f30208a;
                            int iB3 = th.B(arrayList3);
                            if (1 <= iB3) {
                                Object obj12 = obj5;
                                int i23 = i22;
                                int i24 = 1;
                                while (true) {
                                    Object obj13 = arrayList3.get(i24);
                                    i4 = iH2;
                                    int i25 = ((q1.q0) obj13).f30208a;
                                    if (i23 < i25) {
                                        i23 = i25;
                                        obj12 = obj13;
                                    }
                                    if (i24 != iB3) {
                                        i24++;
                                        iH2 = i4;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            } else {
                                i4 = iH2;
                            }
                        }
                        q1.q0 q0Var3 = (q1.q0) obj5;
                        int i26 = q0Var3 != null ? q0Var3.f30208a : 0;
                        List listT3 = z0Var2.t(w4.f24689d, this.f24491d);
                        ArrayList arrayList4 = new ArrayList(listT3.size());
                        int size3 = listT3.size();
                        int i27 = 0;
                        while (i27 < size3) {
                            int i28 = i26;
                            int i29 = i21;
                            q1.q0 q0VarB = ((q1.g0) listT3.get(i27)).B(cf.v.G((-h1Var.a(z0Var2, z0Var2.getLayoutDirection())) - h1Var.b(z0Var2, z0Var2.getLayoutDirection()), jA, -h1Var.c(z0Var2)));
                            if (q0VarB.f30209b == 0 || q0VarB.f30208a == 0) {
                                q0VarB = null;
                            }
                            if (q0VarB != null) {
                                arrayList4.add(q0VarB);
                            }
                            i27++;
                            i26 = i28;
                            i21 = i29;
                        }
                        int i30 = i26;
                        int i31 = i21;
                        boolean zIsEmpty = arrayList4.isEmpty();
                        int i32 = this.f24492e;
                        if (zIsEmpty) {
                            q3Var = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i33 = ((q1.q0) obj7).f30208a;
                                int iB4 = th.B(arrayList4);
                                if (1 <= iB4) {
                                    Object obj14 = obj7;
                                    int i34 = i33;
                                    int i35 = 1;
                                    while (true) {
                                        Object obj15 = arrayList4.get(i35);
                                        int i36 = ((q1.q0) obj15).f30208a;
                                        if (i34 < i36) {
                                            i34 = i36;
                                            obj14 = obj15;
                                        }
                                        if (i35 != iB4) {
                                            i35++;
                                        } else {
                                            obj7 = obj14;
                                        }
                                    }
                                }
                            }
                            kotlin.jvm.internal.m.c(obj7);
                            int i37 = ((q1.q0) obj7).f30208a;
                            if (arrayList4.isEmpty()) {
                                i10 = i37;
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i38 = ((q1.q0) obj8).f30209b;
                                int iB5 = th.B(arrayList4);
                                if (1 <= iB5) {
                                    Object obj16 = obj8;
                                    int i39 = i38;
                                    int i40 = 1;
                                    while (true) {
                                        Object obj17 = arrayList4.get(i40);
                                        i10 = i37;
                                        int i41 = ((q1.q0) obj17).f30209b;
                                        if (i39 < i41) {
                                            i39 = i41;
                                            obj16 = obj17;
                                        }
                                        if (i40 != iB5) {
                                            i40++;
                                            i37 = i10;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    i10 = i37;
                                }
                            }
                            kotlin.jvm.internal.m.c(obj8);
                            int i42 = ((q1.q0) obj8).f30209b;
                            m2.l lVar = m2.l.f28118a;
                            if (i32 == 0) {
                                if (z0Var2.getLayoutDirection() == lVar) {
                                    iD1 = z0Var2.d0(v4.f24654c);
                                } else {
                                    iD2 = z0Var2.d0(v4.f24654c);
                                    iD1 = (i4 - iD2) - i10;
                                }
                            } else if (i32 != 2 && i32 != 3) {
                                iD1 = (i4 - i10) / 2;
                            } else if (z0Var2.getLayoutDirection() == lVar) {
                                iD2 = z0Var2.d0(v4.f24654c);
                                iD1 = (i4 - iD2) - i10;
                            } else {
                                iD1 = z0Var2.d0(v4.f24654c);
                            }
                            q3Var = new com.google.android.gms.internal.ads.q3(iD1, i42, 7);
                        }
                        List listT4 = z0Var2.t(w4.f24690e, new t0.a(1843374446, new o4(q3Var, this.C, 1), true));
                        ArrayList arrayList5 = new ArrayList(listT4.size());
                        int size4 = listT4.size();
                        int i43 = 0;
                        while (i43 < size4) {
                            arrayList5.add(((q1.g0) listT4.get(i43)).B(jA));
                            i43++;
                            listT4 = listT4;
                        }
                        if (arrayList5.isEmpty()) {
                            arrayList = arrayList2;
                            obj6 = null;
                        } else {
                            Object obj18 = arrayList5.get(0);
                            int i44 = ((q1.q0) obj18).f30209b;
                            int iB6 = th.B(arrayList5);
                            Object obj19 = obj18;
                            if (1 <= iB6) {
                                int i45 = i44;
                                int i46 = 1;
                                while (true) {
                                    Object obj20 = arrayList5.get(i46);
                                    arrayList = arrayList2;
                                    int i47 = ((q1.q0) obj20).f30209b;
                                    if (i45 < i47) {
                                        i45 = i47;
                                        obj19 = obj20;
                                    }
                                    if (i46 != iB6) {
                                        i46++;
                                        arrayList2 = arrayList;
                                    }
                                }
                            } else {
                                arrayList = arrayList2;
                            }
                            obj6 = obj19;
                        }
                        q1.q0 q0Var4 = (q1.q0) obj6;
                        Integer numValueOf2 = q0Var4 != null ? Integer.valueOf(q0Var4.f30209b) : null;
                        if (q3Var != null) {
                            int i48 = q3Var.f11888c;
                            if (numValueOf2 == null || i32 == 3) {
                                iD0 = z0Var2.d0(v4.f24654c) + i48;
                                iC = h1Var.c(z0Var2);
                            } else {
                                iD0 = numValueOf2.intValue() + i48;
                                iC = z0Var2.d0(v4.f24654c);
                            }
                            numValueOf = Integer.valueOf(iC + iD0);
                        } else {
                            numValueOf = null;
                        }
                        if (i31 != 0) {
                            iIntValue = i31 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : h1Var.c(z0Var2));
                        } else {
                            iIntValue = 0;
                        }
                        Integer num = numValueOf2;
                        ArrayList arrayList6 = arrayList;
                        List listT5 = z0Var2.t(w4.f24687b, new t0.a(1655277373, new n4(this.f24493f, z0Var2, arrayList6, i15, arrayList5, num, this.D, 1), true));
                        ArrayList arrayList7 = new ArrayList(listT5.size());
                        int size5 = listT5.size();
                        for (int i49 = 0; i49 < size5; i49++) {
                            arrayList7.add(((q1.g0) listT5.get(i49)).B(jA));
                        }
                        int i50 = i4;
                        return z0Var2.E(i50, iG2, wf.u.f35061a, new u4(arrayList7, arrayList6, arrayList3, arrayList5, q3Var, i50, i30, this.f24493f, z0Var2, iG2, iIntValue, num, arrayList4, numValueOf));
                    }
                    arrayList3.add(((q1.g0) listT2.get(i16)).B(cf.v.G((-h1Var.a(z0Var2, z0Var2.getLayoutDirection())) - h1Var.b(z0Var2, z0Var2.getLayoutDirection()), jA, -h1Var.c(z0Var2))));
                    i16++;
                }
                break;
        }
    }
}
