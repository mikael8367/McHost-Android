package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ag1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6224b;

    public /* synthetic */ ag1(yf1 yf1Var) {
        this.f6223a = new HashMap(yf1Var.f14865a);
        this.f6224b = new HashMap(yf1Var.f14866b);
    }

    public final Object a(tt ttVar, Class cls) throws GeneralSecurityException {
        zf1 zf1Var = new zf1(ttVar.getClass(), cls);
        HashMap map = this.f6223a;
        if (map.containsKey(zf1Var)) {
            return ((wf1) map.get(zf1Var)).f14198c.a(ttVar);
        }
        String string = zf1Var.toString();
        throw new GeneralSecurityException(a4.a.j(new StringBuilder(string.length() + 102), "No PrimitiveConstructor for ", string, " available, see https://developers.google.com/tink/faq/registration_errors"));
    }
}
