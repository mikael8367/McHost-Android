package j0;

import cf.nj;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k4 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f24284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x.t0 f24287d;

    public k4(kg.c cVar, boolean z2, float f10, x.t0 t0Var) {
        this.f24284a = cVar;
        this.f24285b = z2;
        this.f24286c = f10;
        this.f24287d = t0Var;
    }

    @Override // q1.h0
    public final int a(q1.o oVar, List list, int i4) {
        return f(oVar, list, i4, l1.J);
    }

    @Override // q1.h0
    public final int b(q1.o oVar, List list, int i4) {
        return g(oVar, list, i4, l1.M);
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int i4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        k4 k4Var = this;
        List list2 = list;
        x.t0 t0Var = k4Var.f24287d;
        int iD0 = j0Var.d0(t0Var.a());
        long jA = m2.a.a(j, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i17);
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj), "Leading")) {
                break;
            }
            i17++;
        }
        q1.g0 g0Var = (q1.g0) obj;
        q1.q0 q0VarB = g0Var != null ? g0Var.B(jA) : null;
        float f10 = u6.f24628b;
        int i18 = q0VarB != null ? q0VarB.f30208a : 0;
        int iMax = Math.max(0, q0VarB != null ? q0VarB.f30209b : 0);
        int size2 = list2.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i19);
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj2), "Trailing")) {
                break;
            }
            i19++;
        }
        q1.g0 g0Var2 = (q1.g0) obj2;
        q1.q0 q0VarB2 = g0Var2 != null ? g0Var2.B(cf.v.H(-i18, 0, 2, jA)) : null;
        int i20 = i18 + (q0VarB2 != null ? q0VarB2.f30208a : 0);
        int iMax2 = Math.max(iMax, q0VarB2 != null ? q0VarB2.f30209b : 0);
        int size3 = list2.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i21);
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj3), "Prefix")) {
                break;
            }
            i21++;
        }
        q1.g0 g0Var3 = (q1.g0) obj3;
        q1.q0 q0VarB3 = g0Var3 != null ? g0Var3.B(cf.v.H(-i20, 0, 2, jA)) : null;
        int i22 = i20 + (q0VarB3 != null ? q0VarB3.f30208a : 0);
        int iMax3 = Math.max(iMax2, q0VarB3 != null ? q0VarB3.f30209b : 0);
        int size4 = list2.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i23);
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj4), "Suffix")) {
                break;
            }
            i23++;
        }
        q1.g0 g0Var4 = (q1.g0) obj4;
        q1.q0 q0VarB4 = g0Var4 != null ? g0Var4.B(cf.v.H(-i22, 0, 2, jA)) : null;
        int i24 = i22 + (q0VarB4 != null ? q0VarB4.f30208a : 0);
        int iMax4 = Math.max(iMax3, q0VarB4 != null ? q0VarB4.f30209b : 0);
        int iD1 = j0Var.d0(t0Var.c(j0Var.getLayoutDirection())) + j0Var.d0(t0Var.b(j0Var.getLayoutDirection()));
        int i25 = -i24;
        int iQ = nj.q(k4Var.f24286c, i25 - iD1, -iD1);
        int i26 = -iD0;
        long jG = cf.v.G(iQ, jA, i26);
        int size5 = list2.size();
        int i27 = 0;
        while (true) {
            if (i27 >= size5) {
                i4 = iD0;
                obj5 = null;
                break;
            }
            obj5 = list2.get(i27);
            int i28 = i27;
            i4 = iD0;
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj5), "Label")) {
                break;
            }
            i27 = i28 + 1;
            iD0 = i4;
        }
        q1.g0 g0Var5 = (q1.g0) obj5;
        q1.q0 q0VarB5 = g0Var5 != null ? g0Var5.B(jG) : null;
        if (q0VarB5 != null) {
            k4Var.f24284a.invoke(new c1.f(kb.a2.a(q0VarB5.f30208a, q0VarB5.f30209b)));
        }
        int size6 = list2.size();
        int i29 = 0;
        while (true) {
            if (i29 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i29);
            int i30 = size6;
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj6), "Supporting")) {
                break;
            }
            i29++;
            size6 = i30;
        }
        q1.g0 g0Var6 = (q1.g0) obj6;
        int iS = g0Var6 != null ? g0Var6.S(m2.a.j(j)) : 0;
        int iMax5 = Math.max((q0VarB5 != null ? q0VarB5.f30209b : 0) / 2, j0Var.d0(t0Var.d()));
        long jA2 = m2.a.a(cf.v.G(i25, j, (i26 - iMax5) - iS), 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i31 = 0;
        while (i31 < size7) {
            q1.g0 g0Var7 = (q1.g0) list2.get(i31);
            int i32 = i31;
            int i33 = size7;
            if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var7), "TextField")) {
                q1.q0 q0VarB6 = g0Var7.B(jA2);
                long jA3 = m2.a.a(jA2, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i34);
                    int i35 = size8;
                    int i36 = i34;
                    if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj7), "Hint")) {
                        break;
                    }
                    i34 = i36 + 1;
                    size8 = i35;
                }
                q1.g0 g0Var8 = (q1.g0) obj7;
                q1.q0 q0VarB7 = g0Var8 != null ? g0Var8.B(jA3) : null;
                int iMax6 = Math.max(iMax4, Math.max(q0VarB6.f30209b, q0VarB7 != null ? q0VarB7.f30209b : 0) + iMax5 + i4);
                q1.q0 q0Var = q0VarB;
                int i37 = q0VarB != null ? q0Var.f30208a : 0;
                int i38 = q0VarB2 != null ? q0VarB2.f30208a : 0;
                if (q0VarB3 != null) {
                    i10 = q0VarB3.f30208a;
                    i37 = i37;
                } else {
                    i10 = 0;
                }
                if (q0VarB4 != null) {
                    i11 = i37;
                    i12 = q0VarB4.f30208a;
                } else {
                    i11 = i37;
                    i12 = 0;
                }
                int i39 = q0VarB6.f30208a;
                if (q0VarB5 != null) {
                    i15 = q0VarB5.f30208a;
                    i14 = i11;
                    i13 = i39;
                } else {
                    int i40 = i11;
                    i13 = i39;
                    i14 = i40;
                    i15 = 0;
                }
                if (q0VarB7 != null) {
                    i16 = q0VarB7.f30208a;
                    i14 = i14;
                } else {
                    i16 = 0;
                }
                int iD = i4.d(i14, i38, i10, i12, i13, i15, i16, k4Var.f24286c, j, j0Var.b(), k4Var.f24287d);
                int i41 = 0;
                int i42 = iD;
                q1.q0 q0VarB8 = g0Var6 != null ? g0Var6.B(m2.a.a(cf.v.H(0, -iMax6, 1, jA), 0, iD, 0, 0, 9)) : null;
                int i43 = q0VarB8 != null ? q0VarB8.f30209b : 0;
                int i44 = q0Var != null ? q0Var.f30209b : 0;
                if (q0VarB2 != null) {
                    i41 = q0VarB2.f30209b;
                }
                q1.q0 q0Var2 = q0VarB3;
                q1.q0 q0Var3 = q0VarB5;
                int iC = i4.c(i44, i41, q0VarB3 != null ? q0VarB3.f30209b : i41, q0VarB4 != null ? q0VarB4.f30209b : i41, q0VarB6.f30209b, q0VarB5 != null ? q0VarB5.f30209b : i41, q0VarB7 != null ? q0VarB7.f30209b : i41, q0VarB8 != null ? q0VarB8.f30209b : i41, k4Var.f24286c, j, j0Var.b(), k4Var.f24287d);
                int i45 = iC - i43;
                int size9 = list2.size();
                int i46 = i41;
                while (i46 < size9) {
                    q1.g0 g0Var9 = (q1.g0) list2.get(i46);
                    if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var9), "Container")) {
                        q1.q0 q0VarB9 = g0Var9.B(cf.v.a(i42 != Integer.MAX_VALUE ? i42 : i41, i42, i45 != Integer.MAX_VALUE ? i45 : 0, i45));
                        q1.q0 q0Var4 = q0VarB6;
                        q1.q0 q0Var5 = q0VarB8;
                        int i47 = i42;
                        return j0Var.E(i47, iC, wf.u.f35061a, new j4(iC, i47, q0Var, q0VarB2, q0Var2, q0VarB4, q0Var4, q0Var3, q0VarB7, q0VarB9, q0Var5, k4Var, j0Var));
                    }
                    i46++;
                    i42 = i42;
                    q0VarB8 = q0VarB8;
                    q0VarB6 = q0VarB6;
                    q0Var2 = q0Var2;
                    q0VarB4 = q0VarB4;
                    q0Var = q0Var;
                    k4Var = this;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i31 = i32 + 1;
            k4Var = this;
            list2 = list;
            q0VarB4 = q0VarB4;
            size7 = i33;
            jA2 = jA2;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // q1.h0
    public final int d(q1.o oVar, List list, int i4) {
        return g(oVar, list, i4, l1.K);
    }

    @Override // q1.h0
    public final int e(q1.o oVar, List list, int i4) {
        return f(oVar, list, i4, l1.L);
    }

    public final int f(q1.o oVar, List list, int i4, kg.e eVar) {
        Object obj;
        int iR;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i10;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj), "Leading")) {
                break;
            }
            i11++;
        }
        q1.g0 g0Var = (q1.g0) obj;
        if (g0Var != null) {
            iR = i4 == Integer.MAX_VALUE ? i4 : i4 - g0Var.r(Integer.MAX_VALUE);
            iIntValue = ((Number) eVar.invoke(g0Var, Integer.valueOf(i4))).intValue();
        } else {
            iR = i4;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        q1.g0 g0Var2 = (q1.g0) obj2;
        if (g0Var2 != null) {
            int iR2 = g0Var2.r(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR2;
            }
            iIntValue2 = ((Number) eVar.invoke(g0Var2, Integer.valueOf(i4))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i13);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj3), "Label")) {
                break;
            }
            i13++;
        }
        Object obj8 = (q1.g0) obj3;
        int iIntValue4 = obj8 != null ? ((Number) eVar.invoke(obj8, Integer.valueOf(nj.q(this.f24286c, iR, i4)))).intValue() : 0;
        int size4 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i14);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj4), "Prefix")) {
                break;
            }
            i14++;
        }
        q1.g0 g0Var3 = (q1.g0) obj4;
        if (g0Var3 != null) {
            iIntValue3 = ((Number) eVar.invoke(g0Var3, Integer.valueOf(iR))).intValue();
            int iR3 = g0Var3.r(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR3;
            }
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i15);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj5), "Suffix")) {
                break;
            }
            i15++;
        }
        q1.g0 g0Var4 = (q1.g0) obj5;
        if (g0Var4 != null) {
            int iIntValue5 = ((Number) eVar.invoke(g0Var4, Integer.valueOf(iR))).intValue();
            int iR4 = g0Var4.r(Integer.MAX_VALUE);
            if (iR != Integer.MAX_VALUE) {
                iR -= iR4;
            }
            i10 = iIntValue5;
        } else {
            i10 = 0;
        }
        int size6 = list.size();
        for (int i16 = 0; i16 < size6; i16++) {
            Object obj9 = list.get(i16);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj9), "TextField")) {
                int iIntValue6 = ((Number) eVar.invoke(obj9, Integer.valueOf(iR))).intValue();
                int size7 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i17);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj6), "Hint")) {
                        break;
                    }
                    i17++;
                }
                Object obj10 = (q1.g0) obj6;
                int iIntValue7 = obj10 != null ? ((Number) eVar.invoke(obj10, Integer.valueOf(iR))).intValue() : 0;
                int size8 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i18);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i18++;
                }
                Object obj12 = (q1.g0) obj7;
                return i4.c(iIntValue, iIntValue2, iIntValue3, i10, iIntValue6, iIntValue4, iIntValue7, obj12 != null ? ((Number) eVar.invoke(obj12, Integer.valueOf(i4))).intValue() : 0, this.f24286c, u6.f24627a, oVar.b(), this.f24287d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int g(q1.o oVar, List list, int i4, kg.e eVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj7 = list.get(i10);
            if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj7), "TextField")) {
                int iIntValue = ((Number) eVar.invoke(obj7, Integer.valueOf(i4))).intValue();
                int size2 = list.size();
                int i11 = 0;
                while (true) {
                    obj = null;
                    if (i11 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i11);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj2), "Label")) {
                        break;
                    }
                    i11++;
                }
                q1.g0 g0Var = (q1.g0) obj2;
                int iIntValue2 = g0Var != null ? ((Number) eVar.invoke(g0Var, Integer.valueOf(i4))).intValue() : 0;
                int size3 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i12);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj3), "Trailing")) {
                        break;
                    }
                    i12++;
                }
                q1.g0 g0Var2 = (q1.g0) obj3;
                int iIntValue3 = g0Var2 != null ? ((Number) eVar.invoke(g0Var2, Integer.valueOf(i4))).intValue() : 0;
                int size4 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i13);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj4), "Leading")) {
                        break;
                    }
                    i13++;
                }
                q1.g0 g0Var3 = (q1.g0) obj4;
                int iIntValue4 = g0Var3 != null ? ((Number) eVar.invoke(g0Var3, Integer.valueOf(i4))).intValue() : 0;
                int size5 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i14);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj5), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                q1.g0 g0Var4 = (q1.g0) obj5;
                int iIntValue5 = g0Var4 != null ? ((Number) eVar.invoke(g0Var4, Integer.valueOf(i4))).intValue() : 0;
                int size6 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i15);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj6), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                q1.g0 g0Var5 = (q1.g0) obj6;
                int iIntValue6 = g0Var5 != null ? ((Number) eVar.invoke(g0Var5, Integer.valueOf(i4))).intValue() : 0;
                int size7 = list.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    Object obj8 = list.get(i16);
                    if (kotlin.jvm.internal.m.a(u6.c((q1.g0) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                q1.g0 g0Var6 = (q1.g0) obj;
                return i4.d(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, g0Var6 != null ? ((Number) eVar.invoke(g0Var6, Integer.valueOf(i4))).intValue() : 0, this.f24286c, u6.f24627a, oVar.b(), this.f24287d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
