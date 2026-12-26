package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f17478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w7 f17479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ze.f f17480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d6 f17481d;

    public n6() {
        w7 w7Var = new w7();
        this.f17478a = w7Var;
        this.f17479b = ((w7) w7Var.f17751b).d();
        this.f17480c = new ze.f(3);
        this.f17481d = new d6(11);
        a aVar = new a(this, 1);
        m6 m6Var = (m6) w7Var.f17754e;
        ((HashMap) m6Var.f17458b).put("internal.registerCallback", aVar);
        ((HashMap) m6Var.f17458b).put("internal.eventLogger", new a(this, 0));
    }

    public final boolean a(b bVar) throws b7 {
        ze.f fVar = this.f17480c;
        try {
            fVar.f37296b = bVar;
            fVar.f37297c = bVar.clone();
            ((ArrayList) fVar.f37298d).clear();
            ((w7) this.f17478a.f17753d).f("runtime.counter", new k3(Double.valueOf(0.0d)));
            this.f17481d.g(this.f17479b.d(), fVar);
            return (((b) fVar.f37297c).equals((b) fVar.f37296b) && ((ArrayList) fVar.f37298d).isEmpty()) ? false : true;
        } catch (Throwable th2) {
            throw new b7(th2);
        }
    }

    public final void b(ia iaVar) throws b7 {
        l4 l4Var;
        try {
            w7 w7Var = this.f17478a;
            this.f17479b = ((w7) w7Var.f17751b).d();
            if (w7Var.b(this.f17479b, (ja[]) iaVar.t().toArray(new ja[0])) instanceof p2) {
                throw new IllegalStateException("Program loading failed");
            }
            for (ha haVar : iaVar.u().t()) {
                List listU = haVar.u();
                String strT = haVar.t();
                Iterator it = listU.iterator();
                while (it.hasNext()) {
                    x5 x5VarB = w7Var.b(this.f17479b, (ja) it.next());
                    if (!(x5VarB instanceof u5)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    w7 w7Var2 = this.f17479b;
                    if (w7Var2.e(strT)) {
                        x5 x5VarH = w7Var2.h(strT);
                        if (!(x5VarH instanceof l4)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strT)));
                        }
                        l4Var = (l4) x5VarH;
                    } else {
                        l4Var = null;
                    }
                    if (l4Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strT)));
                    }
                    l4Var.c(this.f17479b, Collections.singletonList(x5VarB));
                }
            }
        } catch (Throwable th2) {
            throw new b7(th2);
        }
    }
}
