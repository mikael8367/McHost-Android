package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11735a = new HashMap();

    public final or0 a(ir0 ir0Var, Context context, er0 er0Var, tk0 tk0Var) {
        jr0 jr0Var;
        HashMap map = this.f11735a;
        or0 or0Var = (or0) map.get(ir0Var);
        if (or0Var != null) {
            return or0Var;
        }
        if (ir0Var == ir0.f9141a) {
            ul ulVar = yl.B7;
            wl wlVar = v7.r.f34166e.f34169c;
            int iIntValue = ((Integer) wlVar.a(ulVar)).intValue();
            int iIntValue2 = ((Integer) wlVar.a(yl.H7)).intValue();
            int iIntValue3 = ((Integer) wlVar.a(yl.J7)).intValue();
            String str = (String) wlVar.a(yl.L7);
            String str2 = (String) wlVar.a(yl.D7);
            jr0Var = new jr0(context, ir0Var, iIntValue, iIntValue2, iIntValue3, str, str2);
        } else if (ir0Var == ir0.f9142b) {
            ul ulVar2 = yl.C7;
            wl wlVar2 = v7.r.f34166e.f34169c;
            int iIntValue4 = ((Integer) wlVar2.a(ulVar2)).intValue();
            int iIntValue5 = ((Integer) wlVar2.a(yl.I7)).intValue();
            int iIntValue6 = ((Integer) wlVar2.a(yl.K7)).intValue();
            String str3 = (String) wlVar2.a(yl.M7);
            String str4 = (String) wlVar2.a(yl.E7);
            jr0Var = new jr0(context, ir0Var, iIntValue4, iIntValue5, iIntValue6, str3, str4);
        } else if (ir0Var == ir0.f9143c) {
            ul ulVar3 = yl.P7;
            wl wlVar3 = v7.r.f34166e.f34169c;
            int iIntValue7 = ((Integer) wlVar3.a(ulVar3)).intValue();
            int iIntValue8 = ((Integer) wlVar3.a(yl.R7)).intValue();
            int iIntValue9 = ((Integer) wlVar3.a(yl.S7)).intValue();
            String str5 = (String) wlVar3.a(yl.N7);
            String str6 = (String) wlVar3.a(yl.O7);
            jr0Var = new jr0(context, ir0Var, iIntValue7, iIntValue8, iIntValue9, str5, str6);
        } else {
            jr0Var = null;
        }
        zq0 zq0Var = new zq0(jr0Var);
        or0 or0Var2 = new or0(zq0Var, new u(zq0Var, er0Var, tk0Var));
        map.put(ir0Var, or0Var2);
        return or0Var2;
    }
}
