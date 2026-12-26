package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vg extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f13889h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f13890i;

    public vg(hg hgVar, zd zdVar, int i4, View view) {
        super(hgVar, "VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", zdVar, i4, 57);
        this.f13890i = view;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        switch (this.f13889h) {
            case 0:
                Method method = this.f6570e;
                e2 e2Var = (e2) this.f13890i;
                long[] jArr = (long[]) method.invoke(null, Long.valueOf(e2Var.f7516c), Long.valueOf(e2Var.f7517d), Long.valueOf(e2Var.f7518e), Long.valueOf(e2Var.f7519f));
                zd zdVar = this.f6569d;
                synchronized (zdVar) {
                    long j = jArr[0];
                    zdVar.c();
                    ((ne) zdVar.f6964b).p0(j);
                    long j10 = jArr[1];
                    zdVar.c();
                    ((ne) zdVar.f6964b).q0(j10);
                    break;
                }
                return;
            case 1:
                Method method2 = this.f6570e;
                e9 e9Var = (e9) this.f13890i;
                List list = e9Var.f7592a;
                e9Var.f7592a = Collections.EMPTY_LIST;
                int iIntValue = ((Integer) method2.invoke(null, list)).intValue();
                zd zdVar2 = this.f6569d;
                synchronized (zdVar2) {
                    int iG = hc.g(iIntValue);
                    zdVar2.c();
                    ((ne) zdVar2.f6964b).u0(iG);
                    break;
                }
                return;
            case 2:
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.f13890i;
                if (stackTraceElementArr != null) {
                    tf tfVar = new tf((String) this.f6570e.invoke(null, stackTraceElementArr));
                    zd zdVar3 = this.f6569d;
                    synchronized (zdVar3) {
                        try {
                            long jLongValue = tfVar.f13222p0.longValue();
                            zdVar3.c();
                            ((ne) zdVar3.f6964b).O(jLongValue);
                            if (((Boolean) tfVar.f13223q0).booleanValue()) {
                                int i4 = ((Boolean) tfVar.f13224r0).booleanValue() ? 1 : 2;
                                zdVar3.c();
                                ((ne) zdVar3.f6964b).W(i4);
                            } else {
                                zdVar3.c();
                                ((ne) zdVar3.f6964b).W(3);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                }
                return;
            default:
                View view = (View) this.f13890i;
                if (view != null) {
                    ul ulVar = yl.f15311z4;
                    v7.r rVar = v7.r.f34166e;
                    Boolean bool = (Boolean) rVar.f34169c.a(ulVar);
                    Boolean bool2 = (Boolean) rVar.f34169c.a(yl.Lc);
                    String str = (String) this.f6570e.invoke(null, view, this.f6566a.f8636a.getResources().getDisplayMetrics(), bool, bool2);
                    kg kgVar = new kg(17);
                    HashMap mapV = yv0.v(str);
                    if (mapV != null) {
                        kgVar.f9818o0 = (Long) mapV.get(0);
                        kgVar.f9819p0 = (Long) mapV.get(1);
                        kgVar.f9820q0 = (Long) mapV.get(2);
                        kgVar.f9821r0 = (Long) mapV.get(3);
                        kgVar.f9822s0 = (Long) mapV.get(4);
                    }
                    le leVarZ = me.z();
                    long jLongValue2 = kgVar.f9818o0.longValue();
                    leVarZ.c();
                    ((me) leVarZ.f6964b).B(jLongValue2);
                    long jLongValue3 = kgVar.f9819p0.longValue();
                    leVarZ.c();
                    ((me) leVarZ.f6964b).C(jLongValue3);
                    long jLongValue4 = kgVar.f9820q0.longValue();
                    leVarZ.c();
                    ((me) leVarZ.f6964b).D(jLongValue4);
                    if (bool2.booleanValue()) {
                        long jLongValue5 = kgVar.f9822s0.longValue();
                        leVarZ.c();
                        ((me) leVarZ.f6964b).A(jLongValue5);
                    }
                    if (bool.booleanValue()) {
                        long jLongValue6 = kgVar.f9821r0.longValue();
                        leVarZ.c();
                        ((me) leVarZ.f6964b).E(jLongValue6);
                    }
                    zd zdVar4 = this.f6569d;
                    me meVar = (me) leVarZ.e();
                    zdVar4.c();
                    ((ne) zdVar4.f6964b).b0(meVar);
                    return;
                }
                return;
        }
    }

    public vg(hg hgVar, zd zdVar, int i4, e2 e2Var) {
        super(hgVar, "E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", zdVar, i4, 85);
        this.f13890i = e2Var;
    }

    public vg(hg hgVar, zd zdVar, int i4, e9 e9Var) {
        super(hgVar, "GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", zdVar, i4, 94);
        this.f13890i = e9Var;
    }

    public vg(hg hgVar, zd zdVar, int i4, StackTraceElement[] stackTraceElementArr) {
        super(hgVar, "GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", zdVar, i4, 45);
        this.f13890i = stackTraceElementArr;
    }
}
