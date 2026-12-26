package x;

import af.x2;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f35272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f35273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f9.f f35275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f35276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q1.q0[] f35277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z0[] f35278h;

    public y0(int i4, e eVar, g gVar, float f10, f9.f fVar, List list, q1.q0[] q0VarArr) {
        this.f35271a = i4;
        this.f35272b = eVar;
        this.f35273c = gVar;
        this.f35274d = f10;
        this.f35275e = fVar;
        this.f35276f = list;
        this.f35277g = q0VarArr;
        int size = list.size();
        z0[] z0VarArr = new z0[size];
        for (int i10 = 0; i10 < size; i10++) {
            z0VarArr[i10] = androidx.datastore.preferences.protobuf.l1.k((q1.g0) this.f35276f.get(i10));
        }
        this.f35278h = z0VarArr;
    }

    public final w0 a(q1.j0 j0Var, long j, int i4, int i10) throws Throwable {
        List list;
        z0[] z0VarArr;
        q1.q0[] q0VarArr;
        int i11;
        List list2;
        String str;
        float f10;
        float f11;
        long j10;
        int i12;
        int iO;
        int i13;
        long j11;
        String str2;
        List list3;
        int i14;
        long j12;
        int i15;
        boolean z2;
        int i16;
        long j13;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = this.f35271a;
        long jB = a2.b(i20, j);
        long jD0 = j0Var.d0(this.f35274d);
        int i21 = i19 - i4;
        int i22 = i4;
        long j14 = 0;
        int iMin = 0;
        int i23 = 0;
        float f12 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int iMax = 0;
        while (true) {
            list = this.f35276f;
            z0VarArr = this.f35278h;
            q0VarArr = this.f35277g;
            if (i22 >= i19) {
                break;
            }
            q1.g0 g0Var = (q1.g0) list.get(i22);
            float fN = androidx.datastore.preferences.protobuf.l1.n(z0VarArr[i22]);
            if (fN > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f12 += fN;
                i23++;
                i17 = i21;
            } else {
                int iH = m2.a.h(jB);
                q1.q0 q0VarB = q0VarArr[i22];
                if (q0VarB == null) {
                    if (iH == Integer.MAX_VALUE) {
                        j13 = j14;
                        i18 = Integer.MAX_VALUE;
                    } else {
                        j13 = j14;
                        long j15 = ((long) iH) - j13;
                        if (j15 < 0) {
                            j15 = 0;
                        }
                        i18 = (int) j15;
                    }
                    q0VarB = g0Var.B(a2.n(i20, a2.c(0, i18, 8, jB)));
                } else {
                    i21 = i21;
                    j13 = j14;
                }
                q1.q0 q0Var = q0VarB;
                int i24 = (int) jD0;
                i17 = i21;
                long j16 = (((long) iH) - j13) - ((long) (i20 == 1 ? q0Var.f30208a : q0Var.f30209b));
                if (j16 < 0) {
                    j16 = 0;
                }
                iMin = Math.min(i24, (int) j16);
                j14 = j13 + ((long) ((i20 == 1 ? q0Var.f30208a : q0Var.f30209b) + iMin));
                iMax = Math.max(iMax, i20 == 1 ? q0Var.f30209b : q0Var.f30208a);
                q0VarArr[i22] = q0Var;
            }
            i22++;
            i21 = i17;
            jB = jB;
        }
        long j17 = jB;
        int i25 = i21;
        long j18 = j14;
        int i26 = iMax;
        if (i23 == 0) {
            j11 = j18 - ((long) iMin);
            i13 = i26;
            iO = 0;
            i12 = i20;
        } else {
            int iJ = (f12 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || m2.a.h(j17) == Integer.MAX_VALUE) ? m2.a.j(j17) : m2.a.h(j17);
            long j19 = ((long) (i23 - 1)) * jD0;
            long j20 = (((long) iJ) - j18) - j19;
            if (j20 < 0) {
                j20 = 0;
            }
            float f13 = f12 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? j20 / f12 : 0.0f;
            long jQ = j20;
            int i27 = i4;
            while (true) {
                i11 = i20;
                list2 = list;
                str = "arrangementSpacingTotal ";
                f10 = f13;
                f11 = f12;
                j10 = j20;
                if (i27 >= i19) {
                    break;
                }
                float fN2 = androidx.datastore.preferences.protobuf.l1.n(z0VarArr[i27]);
                int i28 = i27;
                float f14 = f10 * fN2;
                try {
                    jQ -= (long) x2.q(f14);
                    i27 = i28 + 1;
                    i20 = i11;
                    list = list2;
                    f13 = f10;
                    f12 = f11;
                    j20 = j10;
                } catch (IllegalArgumentException e10) {
                    StringBuilder sb2 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ");
                    sb2.append(m2.a.h(j17));
                    sb2.append("mainAxisMin ");
                    sb2.append(m2.a.j(j17));
                    sb2.append("targetSpace ");
                    sb2.append(iJ);
                    s.f0.x(sb2, "arrangementSpacingPx ", jD0, "weightChildrenCount ");
                    sb2.append(i23);
                    sb2.append("fixedSpace ");
                    sb2.append(j18);
                    s.f0.x(sb2, "arrangementSpacingTotal ", j19, "remainingToTarget ");
                    sb2.append(j10);
                    sb2.append("totalWeight ");
                    sb2.append(f11);
                    sb2.append("weightUnitSpace ");
                    sb2.append(f10);
                    sb2.append("itemWeight ");
                    sb2.append(fN2);
                    sb2.append("weightedSize ");
                    sb2.append(f14);
                    throw new IllegalArgumentException(sb2.toString()).initCause(e10);
                }
            }
            long j21 = j18;
            int i29 = i4;
            int i30 = i26;
            long j22 = jQ;
            int i31 = 0;
            while (i29 < i19) {
                if (q0VarArr[i29] == null) {
                    List list4 = list2;
                    list3 = list4;
                    q1.g0 g0Var2 = (q1.g0) list4.get(i29);
                    i14 = i29;
                    z0 z0Var = z0VarArr[i14];
                    str2 = str;
                    float fN3 = androidx.datastore.preferences.protobuf.l1.n(z0Var);
                    if (fN3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(j22);
                    long j23 = j21;
                    j22 -= (long) iSignum;
                    float f15 = f10 * fN3;
                    int iMax2 = Math.max(0, x2.q(f15) + iSignum);
                    if (z0Var != null) {
                        try {
                            z2 = z0Var.f35280b;
                        } catch (IllegalArgumentException e11) {
                            e = e11;
                            StringBuilder sb3 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ");
                            sb3.append(m2.a.h(j17));
                            sb3.append("mainAxisMin ");
                            sb3.append(m2.a.j(j17));
                            sb3.append("targetSpace ");
                            sb3.append(iJ);
                            s.f0.x(sb3, "arrangementSpacingPx ", jD0, "weightChildrenCount ");
                            sb3.append(i23);
                            sb3.append("fixedSpace ");
                            sb3.append(j23);
                            s.f0.x(sb3, str2, j19, "remainingToTarget ");
                            sb3.append(j10);
                            sb3.append("totalWeight ");
                            sb3.append(f11);
                            sb3.append("weightUnitSpace ");
                            sb3.append(f10);
                            sb3.append("weight ");
                            sb3.append(fN3);
                            sb3.append("weightedSize ");
                            sb3.append(f15);
                            sb3.append("remainderUnit ");
                            sb3.append(iSignum);
                            throw new IllegalArgumentException(s.f0.m(iMax2, "childMainAxisSize ", sb3)).initCause(e);
                        }
                    } else {
                        z2 = true;
                    }
                    try {
                        i15 = i11;
                        q1.q0 q0VarB2 = g0Var2.B(a2.n(i15, cf.v.a((!z2 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, 0, m2.a.g(j17))));
                        int i32 = (i15 == 1 ? q0VarB2.f30208a : q0VarB2.f30209b) + i31;
                        int iMax3 = Math.max(i30, i15 == 1 ? q0VarB2.f30209b : q0VarB2.f30208a);
                        q0VarArr[i14] = q0VarB2;
                        i30 = iMax3;
                        i31 = i32;
                        j12 = j23;
                    } catch (IllegalArgumentException e12) {
                        e = e12;
                        StringBuilder sb4 = new StringBuilder("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ");
                        sb4.append(m2.a.h(j17));
                        sb4.append("mainAxisMin ");
                        sb4.append(m2.a.j(j17));
                        sb4.append("targetSpace ");
                        sb4.append(iJ);
                        s.f0.x(sb4, "arrangementSpacingPx ", jD0, "weightChildrenCount ");
                        sb4.append(i23);
                        sb4.append("fixedSpace ");
                        sb4.append(j23);
                        s.f0.x(sb4, str2, j19, "remainingToTarget ");
                        sb4.append(j10);
                        sb4.append("totalWeight ");
                        sb4.append(f11);
                        sb4.append("weightUnitSpace ");
                        sb4.append(f10);
                        sb4.append("weight ");
                        sb4.append(fN3);
                        sb4.append("weightedSize ");
                        sb4.append(f15);
                        sb4.append("remainderUnit ");
                        sb4.append(iSignum);
                        throw new IllegalArgumentException(s.f0.m(iMax2, "childMainAxisSize ", sb4)).initCause(e);
                    }
                } else {
                    str2 = str;
                    list3 = list2;
                    i14 = i29;
                    j12 = j21;
                    i15 = i11;
                }
                int i33 = i14 + 1;
                i11 = i15;
                j21 = j12;
                list2 = list3;
                str = str2;
                i29 = i33;
                i19 = i10;
            }
            long j24 = j21;
            i12 = i11;
            iO = (int) l3.o(((long) i31) + j19, 0L, ((long) m2.a.h(j17)) - j24);
            i13 = i30;
            j11 = j24;
        }
        long j25 = j11 + ((long) iO);
        int iMax4 = Math.max((int) (j25 < 0 ? 0L : j25), m2.a.j(j17));
        m2.a.g(j17);
        int iMax5 = Math.max(i13, Math.max(m2.a.i(j17), 0));
        int[] iArr = new int[i25];
        for (int i34 = 0; i34 < i25; i34++) {
            iArr[i34] = 0;
        }
        int[] iArr2 = new int[i25];
        for (int i35 = 0; i35 < i25; i35++) {
            q1.q0 q0Var2 = q0VarArr[i35 + i4];
            kotlin.jvm.internal.m.c(q0Var2);
            iArr2[i35] = i12 == 1 ? q0Var2.f30208a : q0Var2.f30209b;
        }
        if (i12 == 2) {
            g gVar = this.f35273c;
            if (gVar == null) {
                throw new IllegalArgumentException("null verticalArrangement in Column");
            }
            gVar.c(j0Var, iMax4, iArr2, iArr);
            i16 = iMax4;
        } else {
            e eVar = this.f35272b;
            if (eVar == null) {
                throw new IllegalArgumentException("null horizontalArrangement in Row");
            }
            i16 = iMax4;
            eVar.b(j0Var, i16, iArr2, j0Var.getLayoutDirection(), iArr);
        }
        return new w0(iMax5, i16, i4, i10, iArr);
    }

    public final void b(q1.p0 p0Var, w0 w0Var, int i4, m2.l lVar) {
        f9.f fVar;
        int i10 = w0Var.f35258c;
        int i11 = w0Var.f35259d;
        for (int i12 = i10; i12 < i11; i12++) {
            q1.q0 q0Var = this.f35277g[i12];
            kotlin.jvm.internal.m.c(q0Var);
            int[] iArr = w0Var.f35260e;
            Object objF = ((q1.g0) this.f35276f.get(i12)).F();
            z0 z0Var = objF instanceof z0 ? (z0) objF : null;
            int i13 = w0Var.f35256a;
            if (z0Var == null || (fVar = z0Var.f35281c) == null) {
                fVar = this.f35275e;
            }
            int i14 = this.f35271a;
            int iD = fVar.d(i13 - (i14 == 1 ? q0Var.f30209b : q0Var.f30208a), i14 == 1 ? m2.l.f28118a : lVar) + i4;
            if (i14 == 1) {
                q1.p0.d(p0Var, q0Var, iArr[i12 - i10], iD);
            } else {
                q1.p0.d(p0Var, q0Var, iD, iArr[i12 - i10]);
            }
        }
    }
}
