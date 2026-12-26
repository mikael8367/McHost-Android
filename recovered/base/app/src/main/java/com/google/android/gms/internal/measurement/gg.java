package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class gg {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final eg f17255d = new eg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gg f17256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q.u f17257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17258c = false;

    public /* synthetic */ gg(gg ggVar, q.u uVar) {
        if (ggVar != null) {
            cf.th.i(ggVar.f17258c);
        }
        this.f17256a = ggVar;
        this.f17257b = uVar;
    }

    public static gg a(gg ggVar, gg ggVar2) {
        ggVar.getClass();
        gg ggVar3 = fg.f17200e;
        if (ggVar == ggVar3) {
            return ggVar2;
        }
        ggVar2.getClass();
        if (ggVar2 == ggVar3) {
            return ggVar;
        }
        la.i<gg> iVarJ = la.i.j(new Object[]{ggVar, ggVar2}, 2);
        if (iVarJ.isEmpty()) {
            return ggVar3;
        }
        if (iVarJ.size() == 1) {
            return (gg) iVarJ.iterator().next();
        }
        int i4 = 0;
        for (gg ggVar4 : iVarJ) {
            do {
                i4 += ggVar4.f17257b.f30119c;
                ggVar4 = ggVar4.f17256a;
            } while (ggVar4 != null);
        }
        if (i4 == 0) {
            return fg.f17200e;
        }
        q.u uVar = new q.u(i4);
        for (gg ggVar5 : iVarJ) {
            do {
                int i10 = 0;
                while (true) {
                    q.u uVar2 = ggVar5.f17257b;
                    if (i10 >= uVar2.f30119c) {
                        break;
                    }
                    cf.th.j(uVar.put((eg) uVar2.g(i10), uVar2.j(i10)) == null, "Duplicate bindings: %s", uVar2.g(i10));
                    i10++;
                }
                ggVar5 = ggVar5.f17256a;
            } while (ggVar5 != null);
        }
        return new fg(null, uVar).b();
    }

    public final gg b() {
        if (this.f17258c) {
            throw new IllegalStateException("Already frozen");
        }
        this.f17258c = true;
        gg ggVar = this.f17256a;
        return (ggVar == null || !this.f17257b.isEmpty()) ? this : ggVar;
    }

    public final boolean c() {
        if (this.f17257b.containsKey(f17255d)) {
            return true;
        }
        gg ggVar = this.f17256a;
        return ggVar != null && ggVar.c();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanExtras<");
        for (gg ggVar = this; ggVar != null; ggVar = ggVar.f17256a) {
            for (int i4 = 0; i4 < ggVar.f17257b.f30119c; i4++) {
                sb2.append("[");
                sb2.append(this.f17257b.j(i4));
                sb2.append("], ");
            }
        }
        sb2.append(">");
        return sb2.toString();
    }
}
