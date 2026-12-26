package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import bb.m;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g8 f16459b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f16460a = new AtomicReference(new w8(new y2(8)));

    static {
        try {
            g8 g8Var = new g8();
            g8Var.d(new w7(z7.class, new u6(6)));
            g8Var.f(new l8(c8.class, new u6(7)));
            f16459b = g8Var;
        } catch (Exception e10) {
            throw new m(9, e10);
        }
    }

    public final l3 a(v6 v6Var) throws GeneralSecurityException {
        w8 w8Var = (w8) this.f16460a.get();
        w8Var.getClass();
        String str = (String) v6Var.f16904c;
        HashMap map = w8Var.f16932d;
        if (map.containsKey(str)) {
            return ((j8) map.get(str)).f16545b.g(v6Var);
        }
        throw new GeneralSecurityException(f0.o("No Parameters Parser for requested key type ", str, " available"));
    }

    public final v6 b(l3 l3Var) throws GeneralSecurityException {
        HashMap map = ((w8) this.f16460a.get()).f16931c;
        if (map.containsKey(l3Var.getClass())) {
            return ((l8) map.get(l3Var.getClass())).f16611b.f(l3Var);
        }
        throw new GeneralSecurityException(f0.o("No Key Format serializer for ", String.valueOf(l3Var.getClass()), " available"));
    }

    public final synchronized void c(u7 u7Var) {
        y2 y2Var = new y2((w8) this.f16460a.get());
        String str = u7Var.f16874a;
        HashMap map = (HashMap) y2Var.f944b;
        if (map.containsKey(str)) {
            u7 u7Var2 = (u7) map.get(str);
            if (!u7Var2.equals(u7Var) || !u7Var.equals(u7Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, u7Var);
        }
        this.f16460a.set(new w8(y2Var));
    }

    public final synchronized void d(w7 w7Var) {
        y2 y2Var = new y2((w8) this.f16460a.get());
        HashMap map = (HashMap) y2Var.f943a;
        Class cls = w7Var.f16927a;
        if (map.containsKey(cls)) {
            w7 w7Var2 = (w7) map.get(cls);
            if (!w7Var2.equals(w7Var) || !w7Var.equals(w7Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(cls)));
            }
        } else {
            map.put(cls, w7Var);
        }
        this.f16460a.set(new w8(y2Var));
    }

    public final synchronized void e(j8 j8Var) {
        y2 y2Var = new y2((w8) this.f16460a.get());
        String str = j8Var.f16544a;
        HashMap map = (HashMap) y2Var.f946d;
        if (map.containsKey(str)) {
            j8 j8Var2 = (j8) map.get(str);
            if (!j8Var2.equals(j8Var) || !j8Var.equals(j8Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, j8Var);
        }
        this.f16460a.set(new w8(y2Var));
    }

    public final synchronized void f(l8 l8Var) {
        y2 y2Var = new y2((w8) this.f16460a.get());
        HashMap map = (HashMap) y2Var.f945c;
        Class cls = l8Var.f16610a;
        if (map.containsKey(cls)) {
            l8 l8Var2 = (l8) map.get(cls);
            if (!l8Var2.equals(l8Var) || !l8Var.equals(l8Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(cls)));
            }
        } else {
            map.put(cls, l8Var);
        }
        this.f16460a.set(new w8(y2Var));
    }
}
