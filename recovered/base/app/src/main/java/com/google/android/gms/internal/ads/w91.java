package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w91 extends f91 {
    public static final yv0 F;
    public static final qa1 G = new qa1(w91.class, 0);
    public volatile Set D;
    public volatile int E;

    static {
        Throwable th2;
        yv0 v91Var;
        try {
            v91Var = new u91(27);
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            v91Var = new v91(27);
        }
        Throwable th4 = th2;
        F = v91Var;
        if (th4 != null) {
            G.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th4);
        }
    }
}
