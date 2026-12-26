package androidx.compose.ui.input.pointer;

import kg.e;
import kotlin.jvm.internal.m;
import n1.a0;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f1203c;

    public SuspendPointerInputElement(Object obj, Object obj2, e eVar, int i4) {
        obj2 = (i4 & 2) != 0 ? null : obj2;
        this.f1201a = obj;
        this.f1202b = obj2;
        this.f1203c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        return m.a(this.f1201a, suspendPointerInputElement.f1201a) && m.a(this.f1202b, suspendPointerInputElement.f1202b);
    }

    @Override // s1.s0
    public final n f() {
        return new a0(this.f1203c);
    }

    @Override // s1.s0
    public final int hashCode() {
        Object obj = this.f1201a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f1202b;
        return (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        a0 a0Var = (a0) nVar;
        a0Var.B0();
        a0Var.J = this.f1203c;
    }
}
