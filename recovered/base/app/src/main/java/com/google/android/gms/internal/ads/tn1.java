package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class tn1 {
    public String a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final vn1 b() {
        if (this instanceof vn1) {
            return (vn1) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }

    public final xn1 d() {
        if (this instanceof xn1) {
            return (xn1) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(toString()));
    }

    public final String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            go1 go1Var = new go1(new eo1(sb2));
            go1Var.D = 1;
            ue1.c(go1Var, this);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
