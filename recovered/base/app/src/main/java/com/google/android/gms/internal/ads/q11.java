package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q11 extends t11 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f11834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11(zd zdVar, e11 e11Var, Map map, a41 a41Var, int i4) {
        super("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", zdVar, e11Var, a41Var.a(125));
        this.f11833f = i4;
        switch (i4) {
            case 1:
                super("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", zdVar, e11Var, a41Var.a(118));
                this.f11834g = map;
                break;
            default:
                this.f11834g = map;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.t11
    public final void a(Method method, zd zdVar) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        switch (this.f11833f) {
            case 0:
                List list = (List) this.f11834g.get("vst");
                if (list == null) {
                    return;
                }
                Object objInvoke = method.invoke("", list);
                objInvoke.getClass();
                Long l10 = (Long) objInvoke;
                synchronized (zdVar) {
                    try {
                        int iG = hc.g(l10.intValue());
                        if (iG == 0) {
                            throw null;
                        }
                        zdVar.c();
                        ((ne) zdVar.f6964b).u0(iG);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                Map map = this.f11834g;
                Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("vs"), (Long) map.get("vf"));
                objArr.getClass();
                synchronized (zdVar) {
                    try {
                        long jLongValue = ((Long) objArr[0]).longValue();
                        zdVar.c();
                        ((ne) zdVar.f6964b).O0(jLongValue);
                        long jLongValue2 = ((Long) objArr[1]).longValue();
                        if (jLongValue2 >= 0) {
                            zdVar.c();
                            ((ne) zdVar.f6964b).n0(jLongValue2);
                        }
                        long jLongValue3 = ((Long) objArr[2]).longValue();
                        if (jLongValue3 >= 0) {
                            zdVar.c();
                            ((ne) zdVar.f6964b).o0(jLongValue3);
                        }
                        if (objArr.length > 3 && (obj = objArr[3]) != null) {
                            int iH = hc.h(((Long) obj).intValue());
                            if (iH == 0) {
                                throw null;
                            }
                            zdVar.c();
                            ((ne) zdVar.f6964b).k0(iH);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
