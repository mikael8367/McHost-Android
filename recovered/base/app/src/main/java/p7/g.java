package p7;

import android.content.Context;
import android.util.DisplayMetrics;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g j = new g(320, 50, "320x50_mb");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f29739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f29740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g f29741m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29750i;

    static {
        new g(468, 60, "468x60_as");
        new g(320, 100, "320x100_as");
        f29739k = new g(728, 90, "728x90_as");
        new g(300, 250, "300x250_as");
        new g(160, 600, "160x600_as");
        new g(-1, -2, "smart_banner");
        f29740l = new g(-3, -4, "fluid");
        f29741m = new g(0, 0, "invalid");
        new g(50, 50, "50x50_mb");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(int i4, int i10) {
        String strValueOf = i4 == -1 ? "FULL" : String.valueOf(i4);
        String strValueOf2 = i10 == -2 ? "AUTO" : String.valueOf(i10);
        this(i4, i10, f0.q(new StringBuilder(String.valueOf(strValueOf2).length() + String.valueOf(strValueOf).length() + 1 + 3), strValueOf, "x", strValueOf2, "_as"));
    }

    public final int a(Context context) {
        int i4;
        int i10 = this.f29743b;
        if (i10 == -4 || i10 == -3) {
            return -1;
        }
        if (i10 != -2) {
            a8.f fVar = v7.p.f34156g.f34157a;
            return a8.f.b(context, i10);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f10 = displayMetrics.heightPixels;
        float f11 = displayMetrics.density;
        int i11 = (int) (f10 / f11);
        if (i11 <= 400) {
            i4 = 32;
        } else {
            i4 = i11 <= 720 ? 50 : 90;
        }
        return (int) (i4 * f11);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f29742a == gVar.f29742a && this.f29743b == gVar.f29743b && this.f29744c.equals(gVar.f29744c);
    }

    public final int hashCode() {
        return this.f29744c.hashCode();
    }

    public final String toString() {
        return this.f29744c;
    }

    public g(int i4, int i10, String str) {
        if (i4 < 0 && i4 != -1 && i4 != -3) {
            throw new IllegalArgumentException(f0.m(i4, "Invalid width for AdSize: ", new StringBuilder(String.valueOf(i4).length() + 26)));
        }
        if (i10 < 0 && i10 != -2 && i10 != -4) {
            throw new IllegalArgumentException(f0.m(i10, "Invalid height for AdSize: ", new StringBuilder(String.valueOf(i10).length() + 27)));
        }
        this.f29742a = i4;
        this.f29743b = i10;
        this.f29744c = str;
    }
}
