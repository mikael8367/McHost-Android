package a2;

import java.util.List;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m2.b f152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m2.l f153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f2.h f154i;
    public final long j;

    public x(g gVar, b0 b0Var, List list, int i4, boolean z2, int i10, m2.b bVar, m2.l lVar, f2.h hVar, long j) {
        this.f146a = gVar;
        this.f147b = b0Var;
        this.f148c = list;
        this.f149d = i4;
        this.f150e = z2;
        this.f151f = i10;
        this.f152g = bVar;
        this.f153h = lVar;
        this.f154i = hVar;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.m.a(this.f146a, xVar.f146a) && kotlin.jvm.internal.m.a(this.f147b, xVar.f147b) && kotlin.jvm.internal.m.a(this.f148c, xVar.f148c) && this.f149d == xVar.f149d && this.f150e == xVar.f150e && this.f151f == xVar.f151f && kotlin.jvm.internal.m.a(this.f152g, xVar.f152g) && this.f153h == xVar.f153h && kotlin.jvm.internal.m.a(this.f154i, xVar.f154i) && m2.a.b(this.j, xVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.f154i.hashCode() + ((this.f153h.hashCode() + ((this.f152g.hashCode() + com.google.android.recaptcha.internal.a.u(this.f151f, f0.f((com.google.android.recaptcha.internal.a.e(this.f148c, (this.f147b.hashCode() + (this.f146a.hashCode() * 31)) * 31, 31) + this.f149d) * 31, 31, this.f150e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TextLayoutInput(text=");
        sb2.append((Object) this.f146a);
        sb2.append(", style=");
        sb2.append(this.f147b);
        sb2.append(", placeholders=");
        sb2.append(this.f148c);
        sb2.append(", maxLines=");
        sb2.append(this.f149d);
        sb2.append(", softWrap=");
        sb2.append(this.f150e);
        sb2.append(", overflow=");
        int i4 = this.f151f;
        if (i4 == 1) {
            str = "Clip";
        } else if (i4 == 2) {
            str = "Ellipsis";
        } else {
            str = i4 == 3 ? "Visible" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", density=");
        sb2.append(this.f152g);
        sb2.append(", layoutDirection=");
        sb2.append(this.f153h);
        sb2.append(", fontFamilyResolver=");
        sb2.append(this.f154i);
        sb2.append(", constraints=");
        sb2.append((Object) m2.a.k(this.j));
        sb2.append(')');
        return sb2.toString();
    }
}
