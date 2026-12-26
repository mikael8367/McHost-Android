package b2;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import cf.j5;
import com.unity3d.services.UnityAdsConstants;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout f1898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f1902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1904i;
    public final Paint.FontMetricsInt j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d2.h[] f1906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f1907m = new Rect();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f1908n;

    /* JADX WARN: Code duplicated, block: B:102:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[PHI: r13
      0x0129: PHI (r13v7 int) = (r13v6 int), (r13v9 int) binds: [B:67:0x013b, B:60:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01df  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    public x(CharSequence charSequence, float f10, TextPaint textPaint, int i4, TextUtils.TruncateAt truncateAt, int i10, boolean z2, int i11, int i12, int i13, int i14, int i15, int i16, i iVar) {
        int i17;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        char c10;
        long j;
        boolean z8;
        int i18;
        int i19;
        d2.h[] hVarArr;
        int length;
        int iMax;
        int iMax2;
        int i20;
        long j10;
        int i21;
        Layout layout;
        int i22;
        Paint.FontMetricsInt fontMetricsInt;
        int iD;
        int i23;
        boolean zA;
        this.f1896a = z2;
        int length2 = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = y.a(i10);
        Layout.Alignment alignment = t.f1893a;
        Layout.Alignment alignment2 = i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? Layout.Alignment.ALIGN_NORMAL : t.f1894b : t.f1893a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z10 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length2, d2.a.class) < length2;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = iVar.a();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            boolean z11 = true;
            l lVar = q.f1878a;
            if (metricsA == null || iVar.b() > f10 || z10) {
                z11 = true;
                lVar = lVar;
                this.f1904i = false;
                i17 = i11;
                textDirectionHeuristic = textDirectionHeuristicA;
                layoutA = lVar.a(new s(charSequence, charSequence.length(), textPaint, iCeil, textDirectionHeuristic, alignment2, i17, truncateAt, (int) Math.ceil(d10), i16, z2, i12, i13, i14, i15));
            } else {
                this.f1904i = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? b.a(charSequence, textPaint, iCeil, alignment2, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, metricsA, z2, true, truncateAt, iCeil) : c.a(charSequence, textPaint, iCeil, alignment2, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, metricsA, z2, truncateAt, iCeil);
                i17 = i11;
                textDirectionHeuristic = textDirectionHeuristicA;
            }
            this.f1898c = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i17);
            this.f1899d = iMin;
            int i24 = iMin - 1;
            this.f1897b = iMin >= i17 && (layoutA.getEllipsisCount(i24) > 0 || layoutA.getLineEnd(i24) != charSequence.length());
            long j11 = y.f1910b;
            if (!z2) {
                if (this.f1904i) {
                    BoringLayout boringLayout = (BoringLayout) layoutA;
                    i18 = 33;
                    if (Build.VERSION.SDK_INT >= 33) {
                        zA = boringLayout.isFallbackLineSpacingEnabled();
                    } else {
                        zA = false;
                    }
                } else {
                    i18 = 33;
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i25 = Build.VERSION.SDK_INT;
                    if (i25 >= 33) {
                        zA = p.a(staticLayout);
                    } else if (i25 >= 28) {
                        zA = z11;
                    } else {
                        zA = false;
                    }
                }
                if (zA) {
                    c10 = ' ';
                    j = 4294967295L;
                    z8 = true;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    i19 = 0;
                    c10 = ' ';
                    Rect rectA = q.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    j = 4294967295L;
                    int i26 = rectA.top;
                    int topPadding = i26 < lineAscent ? lineAscent - i26 : layoutA.getTopPadding();
                    z8 = true;
                    rectA = iMin != 1 ? q.a(paint, text, layoutA.getLineStart(i24), layoutA.getLineEnd(i24)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i24);
                    int i27 = rectA.bottom;
                    int bottomPadding = i27 > lineDescent ? i27 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j11 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
                if (layoutA.getText() instanceof Spanned) {
                    CharSequence text2 = layoutA.getText();
                    kotlin.jvm.internal.m.d(text2, "null cannot be cast to non-null type android.text.Spanned");
                    hVarArr = (d2.h[]) ((Spanned) text2).getSpans(i19, layoutA.getText().length(), d2.h.class);
                    if (hVarArr.length == 0) {
                        hVarArr = new d2.h[i19];
                    }
                } else {
                    hVarArr = new d2.h[i19];
                }
                this.f1906l = hVarArr;
                length = hVarArr.length;
                iMax = i19;
                iMax2 = iMax;
                for (i20 = iMax2; i20 < length; i20++) {
                    d2.h hVar = hVarArr[i20];
                    int i28 = hVar.F;
                    iMax = i28 < 0 ? Math.max(iMax, Math.abs(i28)) : iMax;
                    i23 = hVar.G;
                    if (i23 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i23));
                    }
                }
                if (iMax == 0 || iMax2 != 0) {
                    j10 = (((long) iMax) << c10) | (((long) iMax2) & j);
                } else {
                    j10 = y.f1910b;
                }
                this.f1900e = Math.max((int) (j11 >> c10), (int) (j10 >> c10));
                this.f1901f = Math.max((int) (j11 & j), (int) (j10 & j));
                d2.h[] hVarArr2 = this.f1906l;
                i21 = this.f1899d - 1;
                layout = this.f1898c;
                if (layout.getLineStart(i21) == layout.getLineEnd(i21) || hVarArr2.length == 0) {
                    i22 = i19;
                    fontMetricsInt = null;
                } else {
                    SpannableString spannableString = new SpannableString("\u200b");
                    d2.h hVar2 = (d2.h) wf.l.I(hVarArr2);
                    spannableString.setSpan(new d2.h(hVar2.f19367a, spannableString.length(), (i21 == 0 || !hVar2.f19370d) ? hVar2.f19370d : i19, hVar2.f19370d, hVar2.f19371e), i19, spannableString.length(), i18);
                    i22 = i19;
                    StaticLayout staticLayoutA = lVar.a(new s(spannableString, spannableString.length(), textPaint, Integer.MAX_VALUE, textDirectionHeuristic, f.f1861a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f1896a, 0, 0, 0, 0));
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutA.getLineAscent(i22);
                    fontMetricsInt.descent = staticLayoutA.getLineDescent(i22);
                    fontMetricsInt.top = staticLayoutA.getLineTop(i22);
                    fontMetricsInt.bottom = staticLayoutA.getLineBottom(i22);
                }
                if (fontMetricsInt != null) {
                    iD = fontMetricsInt.bottom - ((int) (d(i24) - f(i24)));
                } else {
                    iD = i22;
                }
                this.f1905k = iD;
                this.j = fontMetricsInt;
                Layout layout2 = this.f1898c;
                this.f1902g = e0.f(layout2, i24, layout2.getPaint());
                Layout layout3 = this.f1898c;
                this.f1903h = e0.g(layout3, i24, layout3.getPaint());
                this.f1908n = j5.y(vf.e.f34443b, new a2.a(this, 5));
            }
            c10 = ' ';
            j = 4294967295L;
            z8 = true;
            i18 = 33;
            i19 = 0;
            if (layoutA.getText() instanceof Spanned) {
                hVarArr = new d2.h[i19];
            } else {
                CharSequence text3 = layoutA.getText();
                kotlin.jvm.internal.m.d(text3, "null cannot be cast to non-null type android.text.Spanned");
                hVarArr = (d2.h[]) ((Spanned) text3).getSpans(i19, layoutA.getText().length(), d2.h.class);
                if (hVarArr.length == 0) {
                    hVarArr = new d2.h[i19];
                }
            }
            this.f1906l = hVarArr;
            length = hVarArr.length;
            iMax = i19;
            iMax2 = iMax;
            while (i20 < length) {
                d2.h hVar3 = hVarArr[i20];
                int i29 = hVar3.F;
                if (i29 < 0) {
                }
                i23 = hVar3.G;
                if (i23 < 0) {
                    iMax2 = Math.max(iMax, Math.abs(i23));
                }
            }
            if (iMax == 0) {
                j10 = (((long) iMax) << c10) | (((long) iMax2) & j);
            } else {
                j10 = (((long) iMax) << c10) | (((long) iMax2) & j);
            }
            this.f1900e = Math.max((int) (j11 >> c10), (int) (j10 >> c10));
            this.f1901f = Math.max((int) (j11 & j), (int) (j10 & j));
            d2.h[] hVarArr3 = this.f1906l;
            i21 = this.f1899d - 1;
            layout = this.f1898c;
            if (layout.getLineStart(i21) == layout.getLineEnd(i21)) {
                i22 = i19;
                fontMetricsInt = null;
            } else {
                i22 = i19;
                fontMetricsInt = null;
            }
            if (fontMetricsInt != null) {
                iD = fontMetricsInt.bottom - ((int) (d(i24) - f(i24)));
            } else {
                iD = i22;
            }
            this.f1905k = iD;
            this.j = fontMetricsInt;
            Layout layout4 = this.f1898c;
            this.f1902g = e0.f(layout4, i24, layout4.getPaint());
            Layout layout5 = this.f1898c;
            this.f1903h = e0.g(layout5, i24, layout5.getPaint());
            this.f1908n = j5.y(vf.e.f34443b, new a2.a(this, 5));
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final int a() {
        boolean z2 = this.f1897b;
        Layout layout = this.f1898c;
        return (z2 ? layout.getLineBottom(this.f1899d - 1) : layout.getHeight()) + this.f1900e + this.f1901f + this.f1905k;
    }

    public final float b(int i4) {
        return i4 == this.f1899d + (-1) ? this.f1902g + this.f1903h : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final float c(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f1900e + ((i4 != this.f1899d + (-1) || (fontMetricsInt = this.j) == null) ? this.f1898c.getLineBaseline(i4) : f(i4) - fontMetricsInt.ascent);
    }

    public final float d(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        int i10 = this.f1899d;
        int i11 = i10 - 1;
        Layout layout = this.f1898c;
        if (i4 != i11 || (fontMetricsInt = this.j) == null) {
            return this.f1900e + layout.getLineBottom(i4) + (i4 == i10 + (-1) ? this.f1901f : 0);
        }
        return layout.getLineBottom(i4 - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i4) {
        Layout layout = this.f1898c;
        return layout.getEllipsisStart(i4) == 0 ? layout.getLineEnd(i4) : layout.getText().length();
    }

    public final float f(int i4) {
        return this.f1898c.getLineTop(i4) + (i4 == 0 ? 0 : this.f1900e);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    public final float g(int i4, boolean z2) {
        return b(this.f1898c.getLineForOffset(i4)) + ((h) this.f1908n.getValue()).b(i4, true, z2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    public final float h(int i4, boolean z2) {
        return b(this.f1898c.getLineForOffset(i4)) + ((h) this.f1908n.getValue()).b(i4, false, z2);
    }
}
