package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.yf1;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h8 f16478b = new h8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f16479a = new AtomicReference(new q8(new yf1(1)));

    public final Object a(g3 g3Var, Class cls) throws GeneralSecurityException {
        q8 q8Var = (q8) this.f16479a.get();
        q8Var.getClass();
        r8 r8Var = new r8(g3Var.getClass(), cls);
        HashMap map = q8Var.f16754a;
        if (map.containsKey(r8Var)) {
            return ((p8) map.get(r8Var)).f16729c.b(g3Var);
        }
        throw new GeneralSecurityException(f0.o("No PrimitiveConstructor for ", String.valueOf(r8Var), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    public final synchronized void b(p8 p8Var) {
        yf1 yf1Var = new yf1((q8) this.f16479a.get());
        yf1Var.b(p8Var);
        this.f16479a.set(new q8(yf1Var));
    }

    public final synchronized void c(t8 t8Var) {
        yf1 yf1Var = new yf1((q8) this.f16479a.get());
        HashMap map = yf1Var.f14866b;
        Class clsZzb = t8Var.zzb();
        if (map.containsKey(clsZzb)) {
            t8 t8Var2 = (t8) map.get(clsZzb);
            if (!t8Var2.equals(t8Var) || !t8Var.equals(t8Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(String.valueOf(clsZzb)));
            }
        } else {
            map.put(clsZzb, t8Var);
        }
        this.f16479a.set(new q8(yf1Var));
    }
}
