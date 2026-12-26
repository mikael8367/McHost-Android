package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g11 extends t11 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8152f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f8154h;

    public g11(zd zdVar, e11 e11Var, DisplayMetrics displayMetrics, View view, a41 a41Var) {
        super("v/A8hKoqflb8uQc/N8/cZr4I3bjbR2AHVOWoGsz3PlSJp85s+ljQhf9E1tYq+mhV", "HSv9AQAKi+xC3Vva/4/bEBGdao0CIwcQtGQZuJDap9c=", zdVar, e11Var, a41Var.a(124));
        this.f8153g = displayMetrics;
        this.f8154h = view;
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) throws IllegalAccessException, InvocationTargetException {
        switch (this.f8152f) {
            case 0:
                Object[] objArr = (Object[]) method.invoke("", (View) this.f8154h, (Activity) this.f8153g);
                objArr.getClass();
                synchronized (zdVar) {
                    long jLongValue = ((Long) objArr[0]).longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).h0(jLongValue);
                    long jLongValue2 = ((Long) objArr[1]).longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).i0(jLongValue2);
                    String str = (String) objArr[2];
                    zdVar.c();
                    ((ne) zdVar.f6964b).j0(str);
                    break;
                }
                return;
            case 1:
                Long[] lArr = new Long[9];
                Arrays.fill((Object[]) lArr, (Object) (-1L));
                Map map = (Map) this.f8153g;
                Long l10 = (Long) map.get("tcq");
                if (l10 == null) {
                    l10 = -1L;
                }
                lArr[0] = l10;
                Long l11 = (Long) map.get("tpq");
                if (l11 == null) {
                    l11 = -1L;
                }
                lArr[1] = l11;
                Long l12 = (Long) map.get("tcv");
                if (l12 == null) {
                    l12 = -1L;
                }
                lArr[2] = l12;
                Long l13 = (Long) map.get("tpv");
                if (l13 == null) {
                    l13 = -1L;
                }
                lArr[3] = l13;
                Long l14 = (Long) map.get("tchv");
                if (l14 == null) {
                    l14 = -1L;
                }
                lArr[4] = l14;
                Long l15 = (Long) map.get("tphv");
                if (l15 == null) {
                    l15 = -1L;
                }
                lArr[5] = l15;
                Long l16 = (Long) map.get("tcc");
                if (l16 == null) {
                    l16 = -1L;
                }
                lArr[6] = l16;
                Long l17 = (Long) map.get("tpc");
                if (l17 == null) {
                    l17 = -1L;
                }
                lArr[7] = l17;
                Long l18 = (Long) map.get("tst");
                if (l18 == null) {
                    l18 = -1L;
                }
                lArr[8] = l18;
                for (int i4 = 0; i4 < 9; i4++) {
                    if (lArr[i4] == null) {
                        lArr[i4] = -1L;
                    }
                }
                Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(((jz0) this.f8154h).ordinal()));
                lArr2.getClass();
                synchronized (zdVar) {
                    long jLongValue3 = lArr2[0].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).v0(jLongValue3);
                    long jLongValue4 = lArr2[1].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).E(jLongValue4);
                    long jLongValue5 = lArr2[2].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).z(jLongValue5);
                    long jLongValue6 = lArr2[3].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).T0(jLongValue6);
                    long jLongValue7 = lArr2[4].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).p0(jLongValue7);
                    long jLongValue8 = lArr2[5].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).q0(jLongValue8);
                    long jLongValue9 = lArr2[6].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).T(jLongValue9);
                    long jLongValue10 = lArr2[7].longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).U(jLongValue10);
                    break;
                }
                return;
            default:
                View view = (View) this.f8154h;
                if (view == null) {
                    return;
                }
                Object objInvoke = method.invoke("", (DisplayMetrics) this.f8153g, view);
                objInvoke.getClass();
                Long[] lArr3 = (Long[]) objInvoke;
                le leVarZ = me.z();
                long jLongValue11 = lArr3[2].longValue();
                leVarZ.c();
                ((me) leVarZ.f6964b).B(jLongValue11);
                long jLongValue12 = lArr3[1].longValue();
                leVarZ.c();
                ((me) leVarZ.f6964b).C(jLongValue12);
                long jLongValue13 = lArr3[0].longValue();
                leVarZ.c();
                ((me) leVarZ.f6964b).D(jLongValue13);
                long jLongValue14 = lArr3[3].longValue();
                leVarZ.c();
                ((me) leVarZ.f6964b).A(jLongValue14);
                long jLongValue15 = lArr3[4].longValue();
                leVarZ.c();
                ((me) leVarZ.f6964b).E(jLongValue15);
                synchronized (zdVar) {
                    me meVar = (me) leVarZ.e();
                    zdVar.c();
                    ((ne) zdVar.f6964b).b0(meVar);
                    break;
                }
                return;
        }
    }

    public g11(zd zdVar, e11 e11Var, View view, Activity activity, a41 a41Var) {
        super("+SmdN/T+SJ12/2R6bMUr7VI7s72fTI6GlxddYMnYcTah9HUb6c8xGwTAeRr3Svpr", "4ulfbTBLXezZNDG60Q+yn+SWSNT5N/XNQ2Lpr21+nZ8=", zdVar, e11Var, a41Var.a(111));
        this.f8154h = view;
        this.f8153g = activity;
    }

    public g11(zd zdVar, e11 e11Var, jz0 jz0Var, Map map, a41 a41Var) {
        super("0HpQ0gpbJST4ZNYwXPhTXeMjfSkRocBP5HfYRD8d4QYBJUIV4KBwbcsOrHSK7j7P", "LecovlaXlBWjYI3Nn3ZnbdZIgTmw6ukRhkZgN4vrXK0=", zdVar, e11Var, a41Var.a(122));
        this.f8153g = map;
        this.f8154h = jz0Var;
    }
}
