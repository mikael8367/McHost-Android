package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class id implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9011a;

    public id(boolean z2) {
        this.f9011a = z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee A[RETURN] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int length;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i4 = 0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int iQ = hc.q((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = i17 % 496612959;
        ld ldVar = (ld) obj;
        ld ldVar2 = (ld) obj2;
        int i19 = ldVar.f10110g;
        if (i19 != ldVar2.f10110g) {
            throw new IllegalArgumentException();
        }
        int i20 = i18 ^ iQ;
        try {
            if (i19 == 0) {
                throw null;
            }
            int i21 = i19 + i20;
            boolean z2 = this.f9011a;
            switch (i21) {
                case 1:
                    if (!z2) {
                        throw new IllegalArgumentException();
                    }
                    if (ldVar.l() != ldVar2.l()) {
                        return 1;
                    }
                    return 0;
                case 2:
                    return Long.compare(ldVar.m(), ldVar2.m());
                case 3:
                    rc rcVarN = ldVar.n();
                    rc rcVarN2 = ldVar2.n();
                    int i22 = 0;
                    while (true) {
                        length = rcVarN.f12374a.length;
                        if (i4 < length && i22 < rcVarN2.f12374a.length) {
                            int iCompare = Integer.compare(rc.f(rcVarN.b(i4)), rc.f(rcVarN2.b(i22)));
                            if (iCompare != 0) {
                                return iCompare;
                            }
                            i4++;
                            i22++;
                        }
                    }
                    return Integer.compare(length, rcVarN2.f12374a.length);
                case 4:
                    List listO = ldVar.o();
                    List listO2 = ldVar2.o();
                    Iterator it = ((ArrayList) listO).iterator();
                    Iterator it2 = ((ArrayList) listO2).iterator();
                    while (it.hasNext()) {
                        if (!it2.hasNext()) {
                            return 1;
                        }
                        int iCompare2 = compare(it.next(), it2.next());
                        if (iCompare2 != 0) {
                            return iCompare2;
                        }
                    }
                    if (it2.hasNext()) {
                        return -1;
                    }
                    return 0;
                case 5:
                    if (!z2) {
                        throw new IllegalArgumentException();
                    }
                    if (ldVar.p() != ldVar2.p()) {
                        return 1;
                    }
                    return 0;
                case 6:
                    return Double.compare(ldVar.q(), ldVar2.q());
                default:
                    return 0;
            }
        } catch (jd e10) {
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e10);
        }
    }
}
