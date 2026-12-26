package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p11 extends t11 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile Long f11491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f11492h = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p11(String str, String str2, zd zdVar, e11 e11Var, z31 z31Var, int i4) {
        super(str, str2, zdVar, e11Var, z31Var);
        this.f11493f = i4;
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) {
        switch (this.f11493f) {
            case 0:
                if (f11491g == null) {
                    synchronized (f11492h) {
                        try {
                            if (f11491g == null) {
                                Long l10 = (Long) method.invoke("", null);
                                if (l10 == null) {
                                    throw null;
                                }
                                f11491g = l10;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (zdVar) {
                    try {
                        if (f11491g != null) {
                            long jLongValue = f11491g.longValue();
                            zdVar.c();
                            ((ne) zdVar.f6964b).V0(jLongValue);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            default:
                synchronized (zdVar) {
                    zdVar.c();
                    ((ne) zdVar.f6964b).J0("E");
                    zdVar.c();
                    ((ne) zdVar.f6964b).N(0L);
                    zdVar.c();
                    ((ne) zdVar.f6964b).m0("D");
                    break;
                }
                Object[] objArr = (Object[]) method.invoke("", null);
                objArr.getClass();
                synchronized (zdVar) {
                    String str = (String) objArr[0];
                    zdVar.c();
                    ((ne) zdVar.f6964b).J0(str);
                    long jLongValue2 = ((Long) objArr[1]).longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).N(jLongValue2);
                    String str2 = (String) objArr[2];
                    zdVar.c();
                    ((ne) zdVar.f6964b).m0(str2);
                    break;
                }
                return;
        }
    }
}
