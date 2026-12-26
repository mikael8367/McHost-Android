package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f1395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f1396b;

    public u(w wVar) {
        this.f1395a = wVar;
        if (wVar.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f1396b = wVar.i();
    }

    public final w b() {
        w wVarC = c();
        wVarC.getClass();
        if (w.f(wVarC, true)) {
            return wVarC;
        }
        throw new d1();
    }

    public final w c() {
        if (!this.f1396b.g()) {
            return this.f1396b;
        }
        w wVar = this.f1396b;
        wVar.getClass();
        u0 u0Var = u0.f1397c;
        u0Var.getClass();
        u0Var.a(wVar.getClass()).b(wVar);
        wVar.h();
        return this.f1396b;
    }

    public final Object clone() {
        u uVar = (u) this.f1395a.c(5);
        uVar.f1396b = c();
        return uVar;
    }

    public final void d() {
        if (this.f1396b.g()) {
            return;
        }
        w wVarI = this.f1395a.i();
        w wVar = this.f1396b;
        u0 u0Var = u0.f1397c;
        u0Var.getClass();
        u0Var.a(wVarI.getClass()).a(wVarI, wVar);
        this.f1396b = wVarI;
    }
}
