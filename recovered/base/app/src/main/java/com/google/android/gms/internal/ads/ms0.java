package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface ms0 {
    static ms0 c(Context context, int i4) {
        boolean zBooleanValue;
        if (rs0.a()) {
            int i10 = i4 - 2;
            if (i10 == 20 || i10 == 21) {
                zBooleanValue = ((Boolean) xm.f14595e.o()).booleanValue();
            } else if (i10 != 110) {
                switch (i10) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) xm.f14593c.o()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) xm.f14594d.o()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) xm.f14592b.o()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15283xa)).booleanValue();
            }
            if (zBooleanValue) {
                return new ns0(context, i4);
            }
        }
        return new ft0();
    }

    static ms0 d(Context context, int i4, int i10, v7.b3 b3Var) {
        boolean zMatches;
        ms0 ms0VarC = c(context, i4);
        if (ms0VarC instanceof ns0) {
            ns0 ns0Var = (ns0) ms0VarC;
            ns0Var.j();
            ns0Var.h(i10);
            ns0Var.e(z7.e0.t(b3Var.I));
            String str = b3Var.L;
            if (TextUtils.isEmpty(str)) {
                zMatches = false;
            } else {
                zMatches = Pattern.matches((String) v7.r.f34166e.f34169c.a(yl.f15153pa), str);
            }
            if (zMatches) {
                ns0Var.n(str);
            }
        }
        return ms0VarC;
    }

    ms0 a(boolean z2);

    ms0 b(Throwable th2);

    ms0 e(int i4);

    ms0 f(hx hxVar);

    ms0 g(v7.z1 z1Var);

    ms0 h(int i4);

    ms0 i(String str);

    ms0 m(String str);

    ms0 n(String str);

    ms0 zza();

    boolean zzb();

    ms0 zzc();

    boolean zzl();

    os0 zzm();
}
