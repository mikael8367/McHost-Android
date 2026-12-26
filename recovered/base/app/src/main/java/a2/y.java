package a2;

import android.graphics.RectF;
import android.text.Layout;
import cf.e1;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import j0.g3;
import java.text.BreakIterator;
import java.util.ArrayList;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f160f;

    public y(x xVar, l lVar, long j) {
        this.f155a = xVar;
        this.f156b = lVar;
        this.f157c = j;
        ArrayList arrayList = lVar.f97h;
        boolean zIsEmpty = arrayList.isEmpty();
        float fC = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f158d = zIsEmpty ? 0.0f : ((n) arrayList.get(0)).f100a.f56d.c(0);
        if (!arrayList.isEmpty()) {
            n nVar = (n) wf.m.t0(arrayList);
            b2.x xVar2 = nVar.f100a.f56d;
            fC = xVar2.c(xVar2.f1899d - 1) + nVar.f105f;
        }
        this.f159e = fC;
        this.f160f = lVar.f96g;
    }

    public final l2.h a(int i4) {
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        lVar.d(i4);
        n nVar = (n) arrayList.get(i4 == ((g) lVar.f90a.f34990b).f79a.length() ? th.B(arrayList) : cf.v.u(i4, arrayList));
        return nVar.f100a.f56d.f1898c.isRtlCharAt(nVar.a(i4)) ? l2.h.f26513b : l2.h.f26512a;
    }

    public final c1.d b(int i4) {
        float fH;
        float fH2;
        float fG;
        float fG2;
        l lVar = this.f156b;
        lVar.c(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.u(i4, arrayList));
        b bVar = nVar.f100a;
        int iA = nVar.a(i4);
        CharSequence charSequence = bVar.f57e;
        if (iA < 0 || iA >= charSequence.length()) {
            StringBuilder sbD = x8.b.d("offset(", iA, ") is out of bounds [0,");
            sbD.append(charSequence.length());
            sbD.append(')');
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        b2.x xVar = bVar.f56d;
        Layout layout = xVar.f1898c;
        int lineForOffset = layout.getLineForOffset(iA);
        float f10 = xVar.f(lineForOffset);
        float fD = xVar.d(lineForOffset);
        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
        if (!z2 || zIsRtlCharAt) {
            if (z2 && zIsRtlCharAt) {
                fG = xVar.h(iA, false);
                fG2 = xVar.h(iA + 1, true);
            } else if (zIsRtlCharAt) {
                fG = xVar.g(iA, false);
                fG2 = xVar.g(iA + 1, true);
            } else {
                fH = xVar.h(iA, false);
                fH2 = xVar.h(iA + 1, true);
            }
            float f11 = fG;
            fH = fG2;
            fH2 = f11;
        } else {
            fH = xVar.g(iA, false);
            fH2 = xVar.g(iA + 1, true);
        }
        RectF rectF = new RectF(fH, f10, fH2, fD);
        float f12 = rectF.left;
        float f13 = rectF.top;
        float f14 = rectF.right;
        float f15 = rectF.bottom;
        long jA = d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f105f);
        return new c1.d(c1.c.d(jA) + f12, c1.c.e(jA) + f13, c1.c.d(jA) + f14, c1.c.e(jA) + f15);
    }

    public final c1.d c(int i4) {
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        lVar.d(i4);
        n nVar = (n) arrayList.get(i4 == ((g) lVar.f90a.f34990b).f79a.length() ? th.B(arrayList) : cf.v.u(i4, arrayList));
        b bVar = nVar.f100a;
        int iA = nVar.a(i4);
        CharSequence charSequence = bVar.f57e;
        b2.x xVar = bVar.f56d;
        if (iA < 0 || iA > charSequence.length()) {
            StringBuilder sbD = x8.b.d("offset(", iA, ") is out of bounds [0,");
            sbD.append(charSequence.length());
            sbD.append(']');
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        float fG = xVar.g(iA, false);
        int lineForOffset = xVar.f1898c.getLineForOffset(iA);
        float f10 = xVar.f(lineForOffset);
        float fD = xVar.d(lineForOffset);
        long jA = d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVar.f105f);
        return new c1.d(c1.c.d(jA) + fG, c1.c.e(jA) + f10, c1.c.d(jA) + fG, c1.c.e(jA) + fD);
    }

    public final boolean d() {
        long j = this.f157c;
        float f10 = (int) (j >> 32);
        l lVar = this.f156b;
        return f10 < lVar.f93d || lVar.f92c || ((float) ((int) (j & 4294967295L))) < lVar.f94e;
    }

    public final float e(int i4) {
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        return bVar.f56d.d(i4 - nVar.f103d) + nVar.f105f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.m.a(this.f155a, yVar.f155a) && this.f156b.equals(yVar.f156b) && m2.k.a(this.f157c, yVar.f157c) && this.f158d == yVar.f158d && this.f159e == yVar.f159e && kotlin.jvm.internal.m.a(this.f160f, yVar.f160f);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, vf.d] */
    public final int f(int i4, boolean z2) {
        int iE;
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        int i10 = i4 - nVar.f103d;
        b2.x xVar = bVar.f56d;
        if (z2) {
            Layout layout = xVar.f1898c;
            if (layout.getEllipsisStart(i10) == 0) {
                b2.h hVar = (b2.h) xVar.f1908n.getValue();
                Layout layout2 = hVar.f1865a;
                iE = hVar.c(layout2.getLineEnd(i10), layout2.getLineStart(i10));
            } else {
                iE = layout.getEllipsisStart(i10) + layout.getLineStart(i10);
            }
        } else {
            iE = xVar.e(i10);
        }
        return iE + nVar.f101b;
    }

    public final int g(int i4) {
        int iU;
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        if (i4 >= ((g) lVar.f90a.f34990b).f79a.length()) {
            iU = th.B(arrayList);
        } else {
            iU = i4 < 0 ? 0 : cf.v.u(i4, arrayList);
        }
        n nVar = (n) arrayList.get(iU);
        return nVar.f100a.f56d.f1898c.getLineForOffset(nVar.a(i4)) + nVar.f103d;
    }

    public final int h(float f10) {
        int iB;
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        if (f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            iB = 0;
        } else {
            iB = f10 >= lVar.f94e ? th.B(arrayList) : cf.v.w(arrayList, f10);
        }
        n nVar = (n) arrayList.get(iB);
        int i4 = nVar.f102c - nVar.f101b;
        int i10 = nVar.f103d;
        if (i4 == 0) {
            return i10;
        }
        b bVar = nVar.f100a;
        float f11 = f10 - nVar.f105f;
        b2.x xVar = bVar.f56d;
        return xVar.f1898c.getLineForVertical(((int) f11) - xVar.f1900e) + i10;
    }

    public final int hashCode() {
        return this.f160f.hashCode() + f0.d(this.f159e, f0.d(this.f158d, f0.g((this.f156b.hashCode() + (this.f155a.hashCode() * 31)) * 31, this.f157c, 31), 31), 31);
    }

    public final float i(int i4) {
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        int i10 = i4 - nVar.f103d;
        b2.x xVar = bVar.f56d;
        return xVar.f1898c.getLineLeft(i10) + (i10 == xVar.f1899d + (-1) ? xVar.f1902g : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final float j(int i4) {
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        int i10 = i4 - nVar.f103d;
        b2.x xVar = bVar.f56d;
        return xVar.f1898c.getLineRight(i10) + (i10 == xVar.f1899d + (-1) ? xVar.f1903h : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final int k(int i4) {
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        return bVar.f56d.f1898c.getLineStart(i4 - nVar.f103d) + nVar.f101b;
    }

    public final float l(int i4) {
        l lVar = this.f156b;
        lVar.e(i4);
        ArrayList arrayList = lVar.f97h;
        n nVar = (n) arrayList.get(cf.v.v(i4, arrayList));
        b bVar = nVar.f100a;
        return bVar.f56d.f(i4 - nVar.f103d) + nVar.f105f;
    }

    public final int m(long j) {
        int iB;
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        if (c1.c.e(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            iB = 0;
        } else {
            iB = c1.c.e(j) >= lVar.f94e ? th.B(arrayList) : cf.v.w(arrayList, c1.c.e(j));
        }
        n nVar = (n) arrayList.get(iB);
        int i4 = nVar.f102c;
        int i10 = nVar.f101b;
        if (i4 - i10 == 0) {
            return i10;
        }
        b bVar = nVar.f100a;
        long jA = d9.a.a(c1.c.d(j), c1.c.e(j) - nVar.f105f);
        b2.x xVar = bVar.f56d;
        int lineForVertical = xVar.f1898c.getLineForVertical(((int) c1.c.e(jA)) - xVar.f1900e);
        return xVar.f1898c.getOffsetForHorizontal(lineForVertical, (xVar.b(lineForVertical) * (-1)) + c1.c.d(jA)) + i10;
    }

    public final l2.h n(int i4) {
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        lVar.d(i4);
        n nVar = (n) arrayList.get(i4 == ((g) lVar.f90a.f34990b).f79a.length() ? th.B(arrayList) : cf.v.u(i4, arrayList));
        b bVar = nVar.f100a;
        int iA = nVar.a(i4);
        b2.x xVar = bVar.f56d;
        return xVar.f1898c.getParagraphDirection(xVar.f1898c.getLineForOffset(iA)) == 1 ? l2.h.f26512a : l2.h.f26513b;
    }

    public final d1.i o(int i4, int i10) {
        l lVar = this.f156b;
        g gVar = (g) lVar.f90a.f34990b;
        if (i4 >= 0 && i4 <= i10 && i10 <= gVar.f79a.length()) {
            if (i4 == i10) {
                return h0.h();
            }
            d1.i iVarH = h0.h();
            cf.v.x(lVar.f97h, e1.b(i4, i10), new g3(iVarH, i4, i10, 2));
            return iVarH;
        }
        throw new IllegalArgumentException(("Start(" + i4 + ") or End(" + i10 + ") is out of range [0.." + gVar.f79a.length() + "), or start > end!").toString());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, vf.d] */
    public final long p(int i4) {
        int iPreceding;
        int iPreceding2;
        int iFollowing;
        int iFollowing2;
        l lVar = this.f156b;
        ArrayList arrayList = lVar.f97h;
        lVar.d(i4);
        n nVar = (n) arrayList.get(i4 == ((g) lVar.f90a.f34990b).f79a.length() ? th.B(arrayList) : cf.v.u(i4, arrayList));
        ?? r7 = nVar.f100a.f59g;
        int iA = nVar.a(i4);
        bi.b bVar = ((c2.a) r7.getValue()).f2958a;
        bVar.b(iA);
        BreakIterator breakIterator = (BreakIterator) bVar.f2895e;
        if (bVar.g(breakIterator.preceding(iA))) {
            bVar.b(iA);
            iPreceding = iA;
            while (iPreceding != -1 && (!bVar.g(iPreceding) || bVar.e(iPreceding))) {
                bVar.b(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            bVar.b(iA);
            if (bVar.f(iA)) {
                if (!breakIterator.isBoundary(iA) || bVar.d(iA)) {
                    iPreceding2 = breakIterator.preceding(iA);
                    iPreceding = iPreceding2;
                } else {
                    iPreceding = iA;
                }
            } else if (bVar.d(iA)) {
                iPreceding2 = breakIterator.preceding(iA);
                iPreceding = iPreceding2;
            } else {
                iPreceding = -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iA;
        }
        bi.b bVar2 = ((c2.a) r7.getValue()).f2958a;
        bVar2.b(iA);
        BreakIterator breakIterator2 = (BreakIterator) bVar2.f2895e;
        if (bVar2.e(breakIterator2.following(iA))) {
            bVar2.b(iA);
            iFollowing = iA;
            while (iFollowing != -1 && (bVar2.g(iFollowing) || !bVar2.e(iFollowing))) {
                bVar2.b(iFollowing);
                iFollowing = breakIterator2.following(iFollowing);
            }
        } else {
            bVar2.b(iA);
            if (bVar2.d(iA)) {
                if (!breakIterator2.isBoundary(iA) || bVar2.f(iA)) {
                    iFollowing2 = breakIterator2.following(iA);
                    iFollowing = iFollowing2;
                } else {
                    iFollowing = iA;
                }
            } else if (bVar2.f(iA)) {
                iFollowing2 = breakIterator2.following(iA);
                iFollowing = iFollowing2;
            } else {
                iFollowing = -1;
            }
        }
        if (iFollowing != -1) {
            iA = iFollowing;
        }
        long jB = e1.b(iPreceding, iA);
        int i10 = a0.f51c;
        int i11 = nVar.f101b;
        return e1.b(((int) (jB >> 32)) + i11, ((int) (jB & 4294967295L)) + i11);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f155a + ", multiParagraph=" + this.f156b + ", size=" + ((Object) m2.k.b(this.f157c)) + ", firstBaseline=" + this.f158d + ", lastBaseline=" + this.f159e + ", placeholderRects=" + this.f160f + ')';
    }
}
