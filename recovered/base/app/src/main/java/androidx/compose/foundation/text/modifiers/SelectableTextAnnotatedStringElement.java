package androidx.compose.foundation.text.modifiers;

import a2.b0;
import a2.g;
import com.google.android.recaptcha.internal.a;
import e0.f;
import e0.h;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.m;
import s.f0;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class SelectableTextAnnotatedStringElement extends s0 {
    public final int C;
    public final int D;
    public final List E;
    public final c F;
    public final h G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f1160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f2.h f1161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1164f;

    public SelectableTextAnnotatedStringElement(g gVar, b0 b0Var, f2.h hVar, c cVar, int i4, boolean z2, int i10, int i11, List list, c cVar2, h hVar2) {
        this.f1159a = gVar;
        this.f1160b = b0Var;
        this.f1161c = hVar;
        this.f1162d = cVar;
        this.f1163e = i4;
        this.f1164f = z2;
        this.C = i10;
        this.D = i11;
        this.E = list;
        this.F = cVar2;
        this.G = hVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return m.a(this.f1159a, selectableTextAnnotatedStringElement.f1159a) && m.a(this.f1160b, selectableTextAnnotatedStringElement.f1160b) && m.a(this.E, selectableTextAnnotatedStringElement.E) && m.a(this.f1161c, selectableTextAnnotatedStringElement.f1161c) && m.a(this.f1162d, selectableTextAnnotatedStringElement.f1162d) && this.f1163e == selectableTextAnnotatedStringElement.f1163e && this.f1164f == selectableTextAnnotatedStringElement.f1164f && this.C == selectableTextAnnotatedStringElement.C && this.D == selectableTextAnnotatedStringElement.D && m.a(this.F, selectableTextAnnotatedStringElement.F) && m.a(this.G, selectableTextAnnotatedStringElement.G);
    }

    @Override // s1.s0
    public final n f() {
        return new f(this.f1159a, this.f1160b, this.f1161c, this.f1162d, this.f1163e, this.f1164f, this.C, this.D, this.E, this.F, this.G);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iHashCode = (this.f1161c.hashCode() + ((this.f1160b.hashCode() + (this.f1159a.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f1162d;
        int iF = (((f0.f(a.u(this.f1163e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f1164f) + this.C) * 31) + this.D) * 31;
        List list = this.E;
        int iHashCode2 = (iF + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.F;
        int iHashCode3 = (iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        h hVar = this.G;
        return (iHashCode3 + (hVar != null ? hVar.hashCode() : 0)) * 31;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    @Override // s1.s0
    public final void m(n nVar) {
        boolean z2;
        g gVar;
        g gVar2;
        f fVar = (f) nVar;
        e0.m mVar = fVar.M;
        b0 b0Var = mVar.K;
        boolean z8 = false;
        b0 b0Var2 = this.f1160b;
        if (b0Var2 != b0Var) {
            if (!b0Var2.f61a.b(b0Var.f61a)) {
                z2 = true;
            }
            gVar = mVar.J;
            gVar2 = this.f1159a;
            if (!m.a(gVar, gVar2)) {
                mVar.J = gVar2;
                mVar.X.setValue(null);
                z8 = true;
            }
            boolean zE0 = fVar.M.E0(b0Var2, this.E, this.D, this.C, this.f1164f, this.f1161c, this.f1163e);
            c cVar = this.f1162d;
            c cVar2 = this.F;
            h hVar = this.G;
            mVar.z0(z2, z8, zE0, mVar.D0(cVar, cVar2, hVar));
            fVar.L = hVar;
            s1.f.u(fVar);
        }
        b0Var2.getClass();
        z2 = false;
        gVar = mVar.J;
        gVar2 = this.f1159a;
        if (!m.a(gVar, gVar2)) {
            mVar.J = gVar2;
            mVar.X.setValue(null);
            z8 = true;
        }
        boolean zE1 = fVar.M.E0(b0Var2, this.E, this.D, this.C, this.f1164f, this.f1161c, this.f1163e);
        c cVar3 = this.f1162d;
        c cVar4 = this.F;
        h hVar2 = this.G;
        mVar.z0(z2, z8, zE1, mVar.D0(cVar3, cVar4, hVar2));
        fVar.L = hVar2;
        s1.f.u(fVar);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("SelectableTextAnnotatedStringElement(text=");
        sb2.append((Object) this.f1159a);
        sb2.append(", style=");
        sb2.append(this.f1160b);
        sb2.append(", fontFamilyResolver=");
        sb2.append(this.f1161c);
        sb2.append(", onTextLayout=");
        sb2.append(this.f1162d);
        sb2.append(", overflow=");
        int i4 = this.f1163e;
        if (i4 == 1) {
            str = "Clip";
        } else if (i4 == 2) {
            str = "Ellipsis";
        } else {
            str = i4 == 3 ? "Visible" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", softWrap=");
        sb2.append(this.f1164f);
        sb2.append(", maxLines=");
        sb2.append(this.C);
        sb2.append(", minLines=");
        sb2.append(this.D);
        sb2.append(", placeholders=");
        sb2.append(this.E);
        sb2.append(", onPlaceholderLayout=");
        sb2.append(this.F);
        sb2.append(", selectionController=");
        sb2.append(this.G);
        sb2.append(", color=null)");
        return sb2.toString();
    }
}
