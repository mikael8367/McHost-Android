package androidx.compose.ui.semantics;

import kg.c;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;
import y1.j;
import y1.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends s0 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1223b;

    public AppendedSemanticsElement(c cVar, boolean z2) {
        this.f1222a = z2;
        this.f1223b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f1222a == appendedSemanticsElement.f1222a && m.a(this.f1223b, appendedSemanticsElement.f1223b);
    }

    @Override // s1.s0
    public final n f() {
        return new y1.c(this.f1222a, false, this.f1223b);
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1223b.hashCode() + (Boolean.hashCode(this.f1222a) * 31);
    }

    @Override // y1.k
    public final j k() {
        j jVar = new j();
        jVar.f36423b = this.f1222a;
        this.f1223b.invoke(jVar);
        return jVar;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        y1.c cVar = (y1.c) nVar;
        cVar.J = this.f1222a;
        cVar.L = this.f1223b;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f1222a + ", properties=" + this.f1223b + ')';
    }
}
