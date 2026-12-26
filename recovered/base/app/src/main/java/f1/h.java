package f1;

import d1.j;
import kotlin.jvm.internal.m;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f21517e;

    public h(float f10, float f11, int i4, int i10, j jVar, int i11) {
        f11 = (i11 & 2) != 0 ? 4.0f : f11;
        i4 = (i11 & 4) != 0 ? 0 : i4;
        i10 = (i11 & 8) != 0 ? 0 : i10;
        jVar = (i11 & 16) != 0 ? null : jVar;
        this.f21513a = f10;
        this.f21514b = f11;
        this.f21515c = i4;
        this.f21516d = i10;
        this.f21517e = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f21513a == hVar.f21513a && this.f21514b == hVar.f21514b && this.f21515c == hVar.f21515c && this.f21516d == hVar.f21516d && m.a(this.f21517e, hVar.f21517e);
    }

    public final int hashCode() {
        int iU = com.google.android.recaptcha.internal.a.u(this.f21516d, com.google.android.recaptcha.internal.a.u(this.f21515c, f0.d(this.f21514b, Float.hashCode(this.f21513a) * 31, 31), 31), 31);
        j jVar = this.f21517e;
        return iU + (jVar != null ? jVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f21513a);
        sb2.append(", miter=");
        sb2.append(this.f21514b);
        sb2.append(", cap=");
        String str2 = "Unknown";
        int i4 = this.f21515c;
        if (i4 == 0) {
            str = "Butt";
        } else if (i4 == 1) {
            str = "Round";
        } else {
            str = i4 == 2 ? "Square" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i10 = this.f21516d;
        if (i10 == 0) {
            str2 = "Miter";
        } else if (i10 == 1) {
            str2 = "Round";
        } else if (i10 == 2) {
            str2 = "Bevel";
        }
        sb2.append((Object) str2);
        sb2.append(", pathEffect=");
        sb2.append(this.f21517e);
        sb2.append(')');
        return sb2.toString();
    }
}
