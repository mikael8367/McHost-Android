package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f7592a = Collections.EMPTY_LIST;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    public List a(ob obVar) {
        String str;
        int i4;
        List listSingletonList;
        bn0 bn0Var = new bn0((byte[]) obVar.f11264c);
        ArrayList arrayList = this.f7592a;
        while (bn0Var.B() > 0) {
            int iK = bn0Var.K();
            int iK2 = bn0Var.f6618b + bn0Var.K();
            if (iK == 134) {
                arrayList = new ArrayList();
                int iK3 = bn0Var.K() & 31;
                for (int i10 = 0; i10 < iK3; i10++) {
                    String strK = bn0Var.k(3, StandardCharsets.UTF_8);
                    int iK4 = bn0Var.K();
                    boolean z2 = (iK4 & 128) != 0;
                    if (z2) {
                        i4 = iK4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i4 = 1;
                    }
                    byte bK = (byte) bn0Var.K();
                    bn0Var.G(1);
                    if (z2) {
                        int i11 = bK & 64;
                        byte[] bArr = eb0.f7605a;
                        listSingletonList = Collections.singletonList(i11 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    nx1 nx1Var = new nx1();
                    nx1Var.e(str);
                    nx1Var.f11028d = strK;
                    nx1Var.M = i4;
                    nx1Var.f11040q = listSingletonList;
                    arrayList.add(new jy1(nx1Var));
                }
            }
            bn0Var.E(iK2);
            arrayList = arrayList;
        }
        return arrayList;
    }
}
