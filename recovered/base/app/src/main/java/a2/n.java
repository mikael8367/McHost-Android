package a2;

import cf.l3;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f106g;

    public n(b bVar, int i4, int i10, int i11, int i12, float f10, float f11) {
        this.f100a = bVar;
        this.f101b = i4;
        this.f102c = i10;
        this.f103d = i11;
        this.f104e = i12;
        this.f105f = f10;
        this.f106g = f11;
    }

    public final int a(int i4) {
        int i10 = this.f102c;
        int i11 = this.f101b;
        return l3.n(i4, i11, i10) - i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f100a.equals(nVar.f100a) && this.f101b == nVar.f101b && this.f102c == nVar.f102c && this.f103d == nVar.f103d && this.f104e == nVar.f104e && Float.compare(this.f105f, nVar.f105f) == 0 && Float.compare(this.f106g, nVar.f106g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f106g) + f0.d(this.f105f, com.google.android.recaptcha.internal.a.u(this.f104e, com.google.android.recaptcha.internal.a.u(this.f103d, com.google.android.recaptcha.internal.a.u(this.f102c, com.google.android.recaptcha.internal.a.u(this.f101b, this.f100a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f100a);
        sb2.append(", startIndex=");
        sb2.append(this.f101b);
        sb2.append(", endIndex=");
        sb2.append(this.f102c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f103d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f104e);
        sb2.append(", top=");
        sb2.append(this.f105f);
        sb2.append(", bottom=");
        return l.c.k(sb2, this.f106g, ')');
    }
}
