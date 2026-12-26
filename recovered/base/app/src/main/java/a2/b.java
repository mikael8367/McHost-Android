package a2;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import cf.g1;
import cf.j5;
import com.unity3d.services.UnityAdsConstants;
import d1.l0;
import java.util.ArrayList;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2.c f53a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f55c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2.x f56d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f57e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f58f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f59g;

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    public b(i2.c cVar, int i4, boolean z2, long j) {
        int i10;
        int i11;
        TextUtils.TruncateAt truncateAt;
        k2.b[] bVarArr;
        Object obj;
        c1.d dVar;
        float fG;
        this.f53a = cVar;
        this.f54b = i4;
        this.f55c = j;
        if (m2.a.i(j) != 0 || m2.a.j(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i4 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        b0 b0Var = cVar.f23603b;
        CharSequence charSequence = cVar.D;
        CharSequence charSequence2 = charSequence;
        if (z2) {
            charSequence2 = charSequence;
            if (!m2.n.a(b0Var.f61a.f133h, g1.j(0))) {
                charSequence2 = charSequence;
                if (!m2.n.a(b0Var.f61a.f133h, m2.n.f28123c)) {
                    int i12 = b0Var.f62b.f110a;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    charSequence2 = charSequence;
                    if (i12 != Integer.MIN_VALUE && i12 != 5 && i12 != 4) {
                        int length = charSequence.length();
                        charSequence2 = charSequence;
                        if (length != 0) {
                            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                            spannableString.setSpan(new d2.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                            charSequence2 = spannableString;
                        }
                    }
                }
            }
        }
        this.f57e = charSequence2;
        q qVar = b0Var.f62b;
        v vVar = b0Var.f61a;
        int i13 = qVar.f110a;
        int i14 = 3;
        int i15 = i13 == 1 ? 3 : i13 == 2 ? 4 : i13 == 3 ? 2 : (i13 != 5 && i13 == 6) ? 1 : 0;
        int i16 = i13 == 4 ? 1 : 0;
        int i17 = qVar.f117h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i18 = qVar.f116g;
        int i19 = i18 & 255;
        if (i19 == 1) {
            i10 = 0;
        } else if (i19 == 2) {
            i10 = 1;
        } else if (i19 == 3) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        int i20 = (i18 >> 8) & 255;
        if (i20 == 1) {
            i14 = 0;
        } else if (i20 == 2) {
            i14 = 1;
        } else if (i20 == 3) {
            i14 = 2;
        } else if (i20 != 4) {
            i14 = 0;
        }
        int i21 = (i18 >> 16) & 255;
        int i22 = (i21 != 1 && i21 == 2) ? 1 : 0;
        if (z2) {
            int i23 = i15;
            truncateAt = TextUtils.TruncateAt.END;
            i11 = i23;
        } else {
            i11 = i15;
            truncateAt = null;
        }
        int i24 = i14;
        int i25 = i10;
        b2.x xVarA = a(i11, i16, truncateAt, i4, i17, i25, i24, i22);
        int i26 = xVarA.f1899d;
        if (z2) {
            int i27 = i11;
            if (xVarA.a() <= m2.a.g(j) || i4 <= 1) {
                this.f56d = xVarA;
            } else {
                int iG = m2.a.g(j);
                for (int i28 = 0; i28 < i26; i28++) {
                    if (xVarA.d(i28) > iG) {
                        i26 = i28;
                        break;
                    }
                }
                if (i26 >= 0 && i26 != this.f54b) {
                    xVarA = a(i27, i16, truncateAt, i26 < 1 ? 1 : i26, i17, i25, i24, i22);
                }
                this.f56d = xVarA;
            }
        } else {
            this.f56d = xVarA;
        }
        this.f53a.C.a(vVar.f126a.c(), a2.a(c(), b()), vVar.f126a.a());
        Layout layout = this.f56d.f1898c;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            kotlin.jvm.internal.m.d(text, "null cannot be cast to non-null type android.text.Spanned");
            bVarArr = (k2.b[]) ((Spanned) text).getSpans(0, layout.getText().length(), k2.b.class);
            if (bVarArr.length == 0) {
                bVarArr = new k2.b[0];
            }
        } else {
            bVarArr = new k2.b[0];
        }
        for (k2.b bVar : bVarArr) {
            bVar.f25421c.setValue(new c1.f(a2.a(c(), b())));
        }
        CharSequence charSequence3 = this.f57e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence3;
            Object[] spans = spanned.getSpans(0, charSequence3.length(), d2.i.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                d2.i iVar = (d2.i) obj2;
                int spanStart = spanned.getSpanStart(iVar);
                int spanEnd = spanned.getSpanEnd(iVar);
                int lineForOffset = this.f56d.f1898c.getLineForOffset(spanStart);
                boolean z8 = lineForOffset >= this.f54b;
                boolean z10 = this.f56d.f1898c.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f56d.f1898c.getEllipsisStart(lineForOffset);
                boolean z11 = spanEnd > this.f56d.e(lineForOffset);
                if (z10 || z11 || z8) {
                    dVar = null;
                } else {
                    int iOrdinal = (this.f56d.f1898c.isRtlCharAt(spanStart) ? l2.h.f26513b : l2.h.f26512a).ordinal();
                    if (iOrdinal == 0) {
                        fG = this.f56d.g(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new bb.m(false);
                        }
                        float fG2 = this.f56d.g(spanStart, false);
                        if (!iVar.f19376d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fG = fG2 - iVar.f19374b;
                    }
                    if (!iVar.f19376d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f10 = iVar.f19374b + fG;
                    float fC = this.f56d.c(lineForOffset) - iVar.b();
                    dVar = new c1.d(fG, fC, f10, iVar.b() + fC);
                }
                arrayList.add(dVar);
            }
            obj = arrayList;
        } else {
            obj = wf.t.f35060a;
        }
        this.f58f = obj;
        this.f59g = j5.y(vf.e.f34443b, new a(this, 0));
    }

    public final b2.x a(int i4, int i10, TextUtils.TruncateAt truncateAt, int i11, int i12, int i13, int i14, int i15) {
        s sVar;
        float fC = c();
        i2.c cVar = this.f53a;
        i2.d dVar = cVar.C;
        int i16 = cVar.H;
        b2.i iVar = cVar.E;
        b0 b0Var = cVar.f23603b;
        i2.a aVar = i2.b.f23601a;
        u uVar = b0Var.f63c;
        return new b2.x(this.f57e, fC, dVar, i4, truncateAt, i16, (uVar == null || (sVar = uVar.f125b) == null) ? false : sVar.f122a, i11, i13, i14, i15, i12, i10, iVar);
    }

    public final float b() {
        return this.f56d.a();
    }

    public final float c() {
        return m2.a.h(this.f55c);
    }

    public final void d(d1.s sVar) {
        Canvas canvasA = d1.e.a(sVar);
        b2.x xVar = this.f56d;
        if (xVar.f1897b) {
            canvasA.save();
            canvasA.clipRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c(), b());
        }
        int i4 = xVar.f1900e;
        if (canvasA.getClipBounds(xVar.f1907m)) {
            if (i4 != 0) {
                canvasA.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i4);
            }
            b2.w wVar = b2.y.f1909a;
            wVar.f1895a = canvasA;
            xVar.f1898c.draw(wVar);
            if (i4 != 0) {
                canvasA.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-1) * i4);
            }
        }
        if (xVar.f1897b) {
            canvasA.restore();
        }
    }

    public final void e(d1.s sVar, long j, l0 l0Var, l2.j jVar, f1.e eVar) {
        i2.d dVar = this.f53a.C;
        d1.g gVar = dVar.f23608a;
        int i4 = gVar.f19305b;
        if (j != d1.u.f19349g) {
            gVar.s(j);
            gVar.w(null);
        }
        dVar.c(l0Var);
        dVar.d(jVar);
        dVar.b(eVar);
        dVar.f23608a.r(3);
        d(sVar);
        dVar.f23608a.r(i4);
    }

    public final void f(d1.s sVar, d1.q qVar, float f10, l0 l0Var, l2.j jVar, f1.e eVar) {
        i2.d dVar = this.f53a.C;
        int i4 = dVar.f23608a.f19305b;
        dVar.a(qVar, a2.a(c(), b()), f10);
        dVar.c(l0Var);
        dVar.d(jVar);
        dVar.b(eVar);
        dVar.f23608a.r(3);
        d(sVar);
        dVar.f23608a.r(i4);
    }
}
