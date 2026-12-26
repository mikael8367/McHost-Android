package c1;

import cf.pj;
import cf.sj;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2953h;

    static {
        long j = a.f2930a;
        pj.d(a.b(j), a.c(j));
    }

    public e(float f10, float f11, float f12, float f13, long j, long j10, long j11, long j12) {
        this.f2946a = f10;
        this.f2947b = f11;
        this.f2948c = f12;
        this.f2949d = f13;
        this.f2950e = j;
        this.f2951f = j10;
        this.f2952g = j11;
        this.f2953h = j12;
    }

    public final float a() {
        return this.f2949d - this.f2947b;
    }

    public final float b() {
        return this.f2948c - this.f2946a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f2946a, eVar.f2946a) == 0 && Float.compare(this.f2947b, eVar.f2947b) == 0 && Float.compare(this.f2948c, eVar.f2948c) == 0 && Float.compare(this.f2949d, eVar.f2949d) == 0 && a.a(this.f2950e, eVar.f2950e) && a.a(this.f2951f, eVar.f2951f) && a.a(this.f2952g, eVar.f2952g) && a.a(this.f2953h, eVar.f2953h);
    }

    public final int hashCode() {
        int iD = f0.d(this.f2949d, f0.d(this.f2948c, f0.d(this.f2947b, Float.hashCode(this.f2946a) * 31, 31), 31), 31);
        int i4 = a.f2931b;
        return Long.hashCode(this.f2953h) + f0.g(f0.g(f0.g(iD, this.f2950e, 31), this.f2951f, 31), this.f2952g, 31);
    }

    public final String toString() {
        String str = sj.v(this.f2946a) + ", " + sj.v(this.f2947b) + ", " + sj.v(this.f2948c) + ", " + sj.v(this.f2949d);
        long j = this.f2950e;
        long j10 = this.f2951f;
        boolean zA = a.a(j, j10);
        long j11 = this.f2952g;
        long j12 = this.f2953h;
        if (!zA || !a.a(j10, j11) || !a.a(j11, j12)) {
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("RoundRect(rect=", str, ", topLeft=");
            sbO.append((Object) a.d(j));
            sbO.append(", topRight=");
            sbO.append((Object) a.d(j10));
            sbO.append(", bottomRight=");
            sbO.append((Object) a.d(j11));
            sbO.append(", bottomLeft=");
            sbO.append((Object) a.d(j12));
            sbO.append(')');
            return sbO.toString();
        }
        if (a.b(j) == a.c(j)) {
            StringBuilder sbO2 = com.google.android.recaptcha.internal.a.o("RoundRect(rect=", str, ", radius=");
            sbO2.append(sj.v(a.b(j)));
            sbO2.append(')');
            return sbO2.toString();
        }
        StringBuilder sbO3 = com.google.android.recaptcha.internal.a.o("RoundRect(rect=", str, ", x=");
        sbO3.append(sj.v(a.b(j)));
        sbO3.append(", y=");
        sbO3.append(sj.v(a.c(j)));
        sbO3.append(')');
        return sbO3.toString();
    }
}
