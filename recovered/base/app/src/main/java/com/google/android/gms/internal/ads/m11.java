package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m11 extends t11 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f10436g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m11(zd zdVar, e11 e11Var, Context context, a41 a41Var, int i4) {
        super("cvLOBQjS+NNcDN0BMHTMw2kgSh7D0xH8xQUNcjoEhafXaafm0kxkj1eABekgW7gS", "//iHdvX+jWtTSFmMTH29fLyV4n+m0b019C+AOebz3cw=", zdVar, e11Var, a41Var.a(115));
        this.f10435f = i4;
        switch (i4) {
            case 1:
                super("kp8zvMvDuQEKQNS9y60L+4ulOuSXv+Gk6pn9TnrpCuaFxVpyjSfXV6pt9nOPICn2", "djkiTpDogfg+tiYFCIXATRgDiw6fJVwJuIupmpwzg0M=", zdVar, e11Var, a41Var.a(119));
                this.f10436g = context;
                break;
            default:
                this.f10436g = context;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) {
        switch (this.f10435f) {
            case 0:
                Object[] objArr = (Object[]) method.invoke("", (Context) this.f10436g);
                objArr.getClass();
                synchronized (zdVar) {
                    try {
                        long jIntValue = ((Integer) objArr[0]).intValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).d0(jIntValue);
                        long jIntValue2 = ((Integer) objArr[1]).intValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).M0(jIntValue2);
                        long jIntValue3 = ((Integer) objArr[2]).intValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).N0(jIntValue3);
                        long jIntValue4 = ((Integer) objArr[3]).intValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).t0(jIntValue4);
                        Boolean bool = (Boolean) objArr[4];
                        if (bool == null) {
                            zdVar.c();
                            ((ne) zdVar.f6964b).S(3);
                        } else {
                            int i4 = bool.booleanValue() ? 2 : 1;
                            zdVar.c();
                            ((ne) zdVar.f6964b).S(i4);
                        }
                        Boolean bool2 = (Boolean) objArr[5];
                        if (bool2 == null) {
                            zdVar.h(3);
                        } else {
                            zdVar.h(bool2.booleanValue() ? 2 : 1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 1:
                Object[] objArr2 = (Object[]) method.invoke("", (Context) this.f10436g);
                objArr2.getClass();
                synchronized (zdVar) {
                    long jLongValue = ((Long) objArr2[0]).longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).L0(jLongValue);
                    long jLongValue2 = ((Long) objArr2[1]).longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).e0(jLongValue2);
                    break;
                }
                return;
            default:
                Object[] objArr3 = (Object[]) method.invoke("", ((bz0) this.f10436g).U());
                objArr3.getClass();
                synchronized (zdVar) {
                    String str = (String) objArr3[0];
                    zdVar.c();
                    ((ne) zdVar.f6964b).K0(str);
                    String str2 = (String) objArr3[1];
                    zdVar.c();
                    ((ne) zdVar.f6964b).r0(str2);
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m11(zd zdVar, e11 e11Var, bz0 bz0Var, a41 a41Var) {
        super("ArAxZLR2ClYTRfrFtS5JWp8P4plPN4/dY7owCYt/AAsuWgW1cXT8x9EzMBASywXs", "3DBHKWVTYL/MWwYC53wcKZpqFt/vGpwyZfirM9Xf3v8=", zdVar, e11Var, a41Var.a(116));
        this.f10435f = 2;
        this.f10436g = bz0Var;
    }
}
