package d1;

import android.graphics.ColorFilter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorFilter f19333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19335c;

    public m(long j, int i4, ColorFilter colorFilter) {
        this.f19333a = colorFilter;
        this.f19334b = j;
        this.f19335c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return u.d(this.f19334b, mVar.f19334b) && this.f19335c == mVar.f19335c;
    }

    public final int hashCode() {
        int i4 = u.f19350h;
        return Integer.hashCode(this.f19335c) + (Long.hashCode(this.f19334b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        s.f0.w(this.f19334b, ", blendMode=", sb2);
        int i4 = this.f19335c;
        if (i4 == 0) {
            str = "Clear";
        } else if (i4 == 1) {
            str = "Src";
        } else if (i4 == 2) {
            str = "Dst";
        } else if (i4 == 3) {
            str = "SrcOver";
        } else if (i4 == 4) {
            str = "DstOver";
        } else if (i4 == 5) {
            str = "SrcIn";
        } else if (i4 == 6) {
            str = "DstIn";
        } else if (i4 == 7) {
            str = "SrcOut";
        } else if (i4 == 8) {
            str = "DstOut";
        } else if (i4 == 9) {
            str = "SrcAtop";
        } else if (i4 == 10) {
            str = "DstAtop";
        } else if (i4 == 11) {
            str = "Xor";
        } else if (i4 == 12) {
            str = "Plus";
        } else if (i4 == 13) {
            str = "Modulate";
        } else if (i4 == 14) {
            str = "Screen";
        } else if (i4 == 15) {
            str = "Overlay";
        } else if (i4 == 16) {
            str = "Darken";
        } else if (i4 == 17) {
            str = "Lighten";
        } else if (i4 == 18) {
            str = "ColorDodge";
        } else if (i4 == 19) {
            str = "ColorBurn";
        } else if (i4 == 20) {
            str = "HardLight";
        } else if (i4 == 21) {
            str = "Softlight";
        } else if (i4 == 22) {
            str = "Difference";
        } else if (i4 == 23) {
            str = "Exclusion";
        } else if (i4 == 24) {
            str = "Multiply";
        } else if (i4 == 25) {
            str = "Hue";
        } else if (i4 == 26) {
            str = "Saturation";
        } else if (i4 == 27) {
            str = "Color";
        } else {
            str = i4 == 28 ? "Luminosity" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
