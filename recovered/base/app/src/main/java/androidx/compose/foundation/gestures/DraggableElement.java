package androidx.compose.foundation.gestures;

import cf.h2;
import kotlin.jvm.internal.m;
import s1.s0;
import v.e0;
import v.f0;
import v.g0;
import v.k0;
import v.l0;
import v.r0;
import w.k;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableElement extends s0 {
    public final g0 C;
    public final boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f1109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f1110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f1112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f1113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h2 f1114f;

    public DraggableElement(l0 l0Var, r0 r0Var, boolean z2, k kVar, f0 f0Var, h2 h2Var, g0 g0Var, boolean z8) {
        this.f1109a = l0Var;
        this.f1110b = r0Var;
        this.f1111c = z2;
        this.f1112d = kVar;
        this.f1113e = f0Var;
        this.f1114f = h2Var;
        this.C = g0Var;
        this.D = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        if (!m.a(this.f1109a, draggableElement.f1109a)) {
            return false;
        }
        Object obj2 = e0.f33701b;
        return obj2.equals(obj2) && this.f1110b == draggableElement.f1110b && this.f1111c == draggableElement.f1111c && m.a(this.f1112d, draggableElement.f1112d) && this.f1113e.equals(draggableElement.f1113e) && this.f1114f.equals(draggableElement.f1114f) && this.C.equals(draggableElement.C) && this.D == draggableElement.D;
    }

    @Override // s1.s0
    public final n f() {
        return new k0(this.f1109a, e0.f33701b, this.f1110b, this.f1111c, this.f1112d, this.f1113e, this.f1114f, this.C, this.D);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iF = s.f0.f((this.f1110b.hashCode() + ((e0.f33701b.hashCode() + (this.f1109a.hashCode() * 31)) * 31)) * 31, 31, this.f1111c);
        k kVar = this.f1112d;
        return Boolean.hashCode(this.D) + ((this.C.hashCode() + ((this.f1114f.hashCode() + ((this.f1113e.hashCode() + ((iF + (kVar != null ? kVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((k0) nVar).E0(this.f1109a, e0.f33701b, this.f1110b, this.f1111c, this.f1112d, this.f1113e, this.f1114f, this.C, this.D);
    }
}
