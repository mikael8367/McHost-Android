package kf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import l0.h2;
import qf.w5;
import x.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f25928b;

    public /* synthetic */ a0(h2 h2Var, int i4) {
        this.f25927a = i4;
        this.f25928b = h2Var;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, java.util.Map] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        Object objI;
        Object objI2;
        Object objI3;
        switch (this.f25927a) {
            case 0:
                h2 h2Var = this.f25928b;
                b1 Button = (b1) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Button, "$this$Button");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (((Boolean) h2Var.getValue()).booleanValue()) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.t_6fcb3e0de5);
                            } catch (Throwable th2) {
                                objI2 = n5.i(th2);
                            }
                            str = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str == null) {
                                str = "REDEEMING…";
                            }
                        } else {
                            str = "REDEEMING…";
                        }
                    } else {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.t_f81862db05);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            str = (String) (objI instanceof vf.h ? null : objI);
                            if (str == null) {
                                str = "REDEEM";
                            }
                        } else {
                            str = "REDEEM";
                        }
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            default:
                h2 h2Var2 = this.f25928b;
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    Object obj4 = w5.f31101a;
                    String raw = (String) h2Var2.getValue();
                    kotlin.jvm.internal.m.f(raw, "raw");
                    Integer num = (Integer) w5.f31101a.get(raw);
                    if (num != null) {
                        int iIntValue3 = num.intValue();
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI3 = context3.getString(iIntValue3);
                            } catch (Throwable th4) {
                                objI3 = n5.i(th4);
                            }
                            String str2 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str2 != null) {
                                raw = str2;
                            }
                        }
                    }
                    a7.b(raw, null, of.k.j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
