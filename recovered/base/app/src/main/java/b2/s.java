package b2;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextPaint f1881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextDirectionHeuristic f1883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout.Alignment f1884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextUtils.TruncateAt f1886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1887i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1892o;

    public s(CharSequence charSequence, int i4, TextPaint textPaint, int i10, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, boolean z2, int i14, int i15, int i16, int i17) {
        this.f1879a = charSequence;
        this.f1880b = i4;
        this.f1881c = textPaint;
        this.f1882d = i10;
        this.f1883e = textDirectionHeuristic;
        this.f1884f = alignment;
        this.f1885g = i11;
        this.f1886h = truncateAt;
        this.f1887i = i12;
        this.j = i13;
        this.f1888k = z2;
        this.f1889l = i14;
        this.f1890m = i15;
        this.f1891n = i16;
        this.f1892o = i17;
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i4 < 0 || i4 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
    }
}
