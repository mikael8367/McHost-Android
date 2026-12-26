package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface t5 {
    static x5 e(t5 t5Var, a6 a6Var, w7 w7Var, ArrayList arrayList) {
        String str = a6Var.f17044a;
        if (t5Var.b(str)) {
            x5 x5VarM = t5Var.m(str);
            if (x5VarM instanceof l4) {
                return ((l4) x5VarM).c(w7Var, arrayList);
            }
            throw new IllegalArgumentException(l.c.y(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(l.c.h("Object has no function ", str));
        }
        qg.c("hasOwnProperty", 1, arrayList);
        return t5Var.b(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc()) ? x5.f17792u : x5.f17793v;
    }

    void a(String str, x5 x5Var);

    boolean b(String str);

    x5 m(String str);
}
