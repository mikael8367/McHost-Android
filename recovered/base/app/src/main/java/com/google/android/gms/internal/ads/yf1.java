package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f14866b;

    public /* synthetic */ yf1(ag1 ag1Var) {
        this.f14865a = new HashMap(ag1Var.f6223a);
        this.f14866b = new HashMap(ag1Var.f6224b);
    }

    public void a(wf1 wf1Var) throws GeneralSecurityException {
        if (wf1Var == null) {
            throw new NullPointerException("primitive constructor must be non-null");
        }
        zf1 zf1Var = new zf1(wf1Var.f14196a, wf1Var.f14197b);
        HashMap map = this.f14865a;
        if (!map.containsKey(zf1Var)) {
            map.put(zf1Var, wf1Var);
            return;
        }
        wf1 wf1Var2 = (wf1) map.get(zf1Var);
        if (!wf1Var2.equals(wf1Var) || !wf1Var.equals(wf1Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zf1Var.toString()));
        }
    }

    public void b(com.google.android.gms.internal.p000firebaseauthapi.p8 p8Var) throws GeneralSecurityException {
        if (p8Var == null) {
            throw new NullPointerException("primitive constructor must be non-null");
        }
        com.google.android.gms.internal.p000firebaseauthapi.r8 r8Var = new com.google.android.gms.internal.p000firebaseauthapi.r8(p8Var.f16727a, p8Var.f16728b);
        HashMap map = this.f14865a;
        if (!map.containsKey(r8Var)) {
            map.put(r8Var, p8Var);
            return;
        }
        com.google.android.gms.internal.p000firebaseauthapi.p8 p8Var2 = (com.google.android.gms.internal.p000firebaseauthapi.p8) map.get(r8Var);
        if (!p8Var2.equals(p8Var) || !p8Var.equals(p8Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(String.valueOf(r8Var)));
        }
    }

    public yf1(int i4) {
        switch (i4) {
            case 1:
                this.f14865a = new HashMap();
                this.f14866b = new HashMap();
                break;
            default:
                this.f14865a = new HashMap();
                this.f14866b = new HashMap();
                break;
        }
    }

    public yf1(com.google.android.gms.internal.p000firebaseauthapi.q8 q8Var) {
        this.f14865a = new HashMap(q8Var.f16754a);
        this.f14866b = new HashMap(q8Var.f16755b);
    }
}
