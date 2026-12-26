package j0;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements q1.h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b1 f23943b = new b1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23944a;

    public /* synthetic */ b1(int i4) {
        this.f23944a = i4;
    }

    public static final void f(ArrayList arrayList, kotlin.jvm.internal.a0 a0Var, q1.j0 j0Var, ArrayList arrayList2, ArrayList arrayList3, kotlin.jvm.internal.a0 a0Var2, ArrayList arrayList4, kotlin.jvm.internal.a0 a0Var3, kotlin.jvm.internal.a0 a0Var4) {
        float f10 = w.f24664b;
        if (!arrayList.isEmpty()) {
            a0Var.f26120a = j0Var.d0(f10) + a0Var.f26120a;
        }
        arrayList.add(0, wf.m.N0(arrayList2));
        arrayList3.add(Integer.valueOf(a0Var2.f26120a));
        arrayList4.add(Integer.valueOf(a0Var.f26120a));
        a0Var.f26120a += a0Var2.f26120a;
        a0Var3.f26120a = Math.max(a0Var3.f26120a, a0Var4.f26120a);
        arrayList2.clear();
        a0Var4.f26120a = 0;
        a0Var2.f26120a = 0;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0116 A[PHI: r1 r6
      0x0116: PHI (r1v28 int) = (r1v27 int), (r1v31 int), (r1v31 int) binds: [B:66:0x0131, B:59:0x010b, B:61:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r6v14 int) = (r6v13 int), (r6v20 int), (r6v20 int) binds: [B:66:0x0131, B:59:0x010b, B:61:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x01fb  */
    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        Object obj;
        Object obj2;
        long j10;
        q1.q0 q0VarB;
        ArrayList arrayList;
        q1.q0 q0Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int iD0;
        int iMax;
        int i4;
        int iT;
        int i10 = this.f23944a;
        wf.u uVar = wf.u.f35061a;
        switch (i10) {
            case 0:
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        obj = list.get(i11);
                        if (!kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj), "leadingIcon")) {
                            i11++;
                        }
                    } else {
                        obj = null;
                    }
                }
                q1.g0 g0Var = (q1.g0) obj;
                q1.q0 q0VarB2 = g0Var != null ? g0Var.B(m2.a.a(j, 0, 0, 0, 0, 10)) : null;
                float f10 = u6.f24628b;
                int i12 = q0VarB2 != null ? q0VarB2.f30208a : 0;
                int i13 = q0VarB2 != null ? q0VarB2.f30209b : 0;
                int size2 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size2) {
                        obj2 = list.get(i14);
                        if (!kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj2), "trailingIcon")) {
                            i14++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                q1.g0 g0Var2 = (q1.g0) obj2;
                if (g0Var2 != null) {
                    j10 = j;
                    q0VarB = g0Var2.B(m2.a.a(j10, 0, 0, 0, 0, 10));
                } else {
                    j10 = j;
                    q0VarB = null;
                }
                int i15 = q0VarB != null ? q0VarB.f30208a : 0;
                int i16 = q0VarB != null ? q0VarB.f30209b : 0;
                int size3 = list.size();
                for (int i17 = 0; i17 < size3; i17++) {
                    q1.g0 g0Var3 = (q1.g0) list.get(i17);
                    if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var3), "label")) {
                        q1.q0 q0VarB3 = g0Var3.B(cf.v.H(-(i12 + i15), 0, 2, j10));
                        int i18 = i12 + q0VarB3.f30208a + i15;
                        int iMax2 = Math.max(i13, Math.max(q0VarB3.f30209b, i16));
                        return j0Var.E(i18, iMax2, uVar, new a1(q0VarB2, i13, iMax2, q0VarB3, i12, q0VarB, i16));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 1:
                long j11 = j;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
                kotlin.jvm.internal.a0 a0Var2 = new kotlin.jvm.internal.a0();
                ArrayList arrayList7 = new ArrayList();
                kotlin.jvm.internal.a0 a0Var3 = new kotlin.jvm.internal.a0();
                ArrayList arrayList8 = arrayList5;
                kotlin.jvm.internal.a0 a0Var4 = new kotlin.jvm.internal.a0();
                float f11 = w.f24663a;
                float f12 = w.f24663a;
                int size4 = list.size();
                int i19 = 0;
                while (i19 < size4) {
                    ArrayList arrayList9 = arrayList4;
                    q1.q0 q0VarB4 = ((q1.g0) list.get(i19)).B(j11);
                    if (arrayList7.isEmpty()) {
                        q0Var = q0VarB4;
                    } else {
                        kotlin.jvm.internal.a0 a0Var5 = a0Var2;
                        if (j0Var.d0(f11) + a0Var3.f26120a + q0VarB4.f30208a <= m2.a.h(j11)) {
                            a0Var2 = a0Var5;
                            q0Var = q0VarB4;
                        } else {
                            arrayList7 = arrayList7;
                            arrayList2 = arrayList8;
                            a0Var2 = a0Var5;
                            arrayList3 = arrayList9;
                            q0Var = q0VarB4;
                            f(arrayList3, a0Var2, j0Var, arrayList7, arrayList2, a0Var4, arrayList6, a0Var, a0Var3);
                        }
                        if (!arrayList7.isEmpty()) {
                            a0Var3.f26120a = j0Var.d0(f11) + a0Var3.f26120a;
                        }
                        arrayList7.add(q0Var);
                        a0Var3.f26120a += q0Var.f30208a;
                        a0Var4.f26120a = Math.max(a0Var4.f26120a, q0Var.f30209b);
                        i19++;
                        arrayList7 = arrayList7;
                        arrayList8 = arrayList2;
                        arrayList4 = arrayList3;
                        j11 = j;
                    }
                    arrayList2 = arrayList8;
                    arrayList3 = arrayList9;
                    if (!arrayList7.isEmpty()) {
                        a0Var3.f26120a = j0Var.d0(f11) + a0Var3.f26120a;
                    }
                    arrayList7.add(q0Var);
                    a0Var3.f26120a += q0Var.f30208a;
                    a0Var4.f26120a = Math.max(a0Var4.f26120a, q0Var.f30209b);
                    i19++;
                    arrayList7 = arrayList7;
                    arrayList8 = arrayList2;
                    arrayList4 = arrayList3;
                    j11 = j;
                }
                ArrayList arrayList10 = arrayList4;
                ArrayList arrayList11 = arrayList7;
                ArrayList arrayList12 = arrayList8;
                if (arrayList11.isEmpty()) {
                    arrayList = arrayList10;
                } else {
                    float f13 = w.f24663a;
                    arrayList = arrayList10;
                    f(arrayList, a0Var2, j0Var, arrayList11, arrayList12, a0Var4, arrayList6, a0Var, a0Var3);
                }
                int iMax3 = Math.max(a0Var.f26120a, m2.a.j(j));
                int iMax4 = Math.max(a0Var2.f26120a, m2.a.i(j));
                float f14 = w.f24663a;
                return j0Var.E(iMax3, iMax4, uVar, new d0.u0(arrayList, j0Var, iMax3, arrayList6));
            default:
                int iMin = Math.min(m2.a.h(j), j0Var.d0(f6.f24125a));
                int size5 = list.size();
                int i20 = 0;
                while (true) {
                    if (i20 < size5) {
                        obj3 = list.get(i20);
                        if (!kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj3), HandleInvocationsFromAdViewer.KEY_ACTION)) {
                            i20++;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                q1.g0 g0Var4 = (q1.g0) obj3;
                q1.q0 q0VarB5 = g0Var4 != null ? g0Var4.B(j) : null;
                int size6 = list.size();
                int i21 = 0;
                while (true) {
                    if (i21 < size6) {
                        obj4 = list.get(i21);
                        if (!kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a((q1.g0) obj4), "dismissAction")) {
                            i21++;
                        }
                    } else {
                        obj4 = null;
                    }
                }
                q1.g0 g0Var5 = (q1.g0) obj4;
                q1.q0 q0VarB6 = g0Var5 != null ? g0Var5.B(j) : null;
                int i22 = q0VarB5 != null ? q0VarB5.f30208a : 0;
                int i23 = q0VarB5 != null ? q0VarB5.f30209b : 0;
                int i24 = q0VarB6 != null ? q0VarB6.f30208a : 0;
                int i25 = q0VarB6 != null ? q0VarB6.f30209b : 0;
                int iD1 = ((iMin - i22) - i24) - (i24 == 0 ? j0Var.d0(f6.f24130f) : 0);
                int iJ = m2.a.j(j);
                if (iD1 >= iJ) {
                    iJ = iD1;
                }
                int size7 = list.size();
                int i26 = 0;
                while (i26 < size7) {
                    q1.g0 g0Var6 = (q1.g0) list.get(i26);
                    if (kotlin.jvm.internal.m.a(androidx.compose.ui.layout.a.a(g0Var6), "text")) {
                        int i27 = i25;
                        q1.q0 q0Var2 = q0VarB6;
                        int i28 = i23;
                        q1.q0 q0VarB7 = g0Var6.B(m2.a.a(j, 0, iJ, 0, 0, 9));
                        q1.n nVar = q1.c.f30167a;
                        int iT2 = q0VarB7.T(nVar);
                        if (iT2 == Integer.MIN_VALUE) {
                            throw new IllegalArgumentException("No baselines for text");
                        }
                        int iT3 = q0VarB7.T(q1.c.f30168b);
                        if (iT3 == Integer.MIN_VALUE) {
                            throw new IllegalArgumentException("No baselines for text");
                        }
                        int i29 = iMin - i24;
                        int i30 = i29 - i22;
                        if (iT2 == iT3) {
                            iMax = Math.max(j0Var.d0(k0.y.f25411f), Math.max(i28, i27));
                            iD0 = (iMax - q0VarB7.f30209b) / 2;
                            if (q0VarB5 == null || (iT = q0VarB5.T(nVar)) == Integer.MIN_VALUE) {
                                i4 = 0;
                            } else {
                                i4 = (iT2 + iD0) - iT;
                            }
                        } else {
                            iD0 = j0Var.d0(f6.f24126b) - iT2;
                            iMax = Math.max(j0Var.d0(k0.y.f25412g), q0VarB7.f30209b + iD0);
                            if (q0VarB5 != null) {
                                i4 = (iMax - q0VarB5.f30209b) / 2;
                            } else {
                                i4 = 0;
                            }
                        }
                        return j0Var.E(iMin, iMax, uVar, new z5(q0VarB7, iD0, q0Var2, i29, q0Var2 != null ? (iMax - q0Var2.f30209b) / 2 : 0, q0VarB5, i30, i4));
                    }
                    i26++;
                    q0VarB6 = q0VarB6;
                    i23 = i23;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
