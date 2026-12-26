package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z7 extends g3 {
    public final d Y;

    public z7(d dVar, p3 p3Var) {
        B0(dVar, p3Var);
        this.Y = dVar;
    }

    public static void B0(d dVar, p3 p3Var) {
        if (((e3) dVar.f34992d).equals(e3.C) || ((e3) dVar.f34992d).equals(e3.D)) {
            p3.h(p3Var);
        }
    }

    public final d C0() {
        d dVar = this.Y;
        m3 m3Var = (m3) dVar.f34993e;
        Integer num = (Integer) dVar.f34994f;
        m3 m3Var2 = (m3) dVar.f34993e;
        if (m3Var.equals(m3.f16644e)) {
            return d.a(new byte[0]);
        }
        if (m3Var2.equals(m3.f16642c)) {
            return i8.b(num.intValue());
        }
        if (m3Var2.equals(m3.f16643d) || m3Var2.equals(m3.f16645f)) {
            return i8.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final Integer Y() {
        return (Integer) this.Y.f34994f;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g3
    public final l3 o() {
        d dVar = this.Y;
        return new y7((String) dVar.f34990b, (m3) dVar.f34993e);
    }
}
