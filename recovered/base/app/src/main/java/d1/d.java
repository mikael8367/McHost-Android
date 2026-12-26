package d1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f19295a = e.f19299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f19296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f19297c;

    @Override // d1.s
    public final void a(float f10, float f11, float f12, float f13, g gVar) {
        this.f19295a.drawRect(f10, f11, f12, f13, (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void b(float f10, float f11) {
        this.f19295a.scale(f10, f11);
    }

    @Override // d1.s
    public final void c(f fVar, long j, g gVar) {
        this.f19295a.drawBitmap(h0.k(fVar), c1.c.d(j), c1.c.e(j), (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void e(float f10, float f11, float f12, float f13, float f14, float f15, g gVar) {
        this.f19295a.drawRoundRect(f10, f11, f12, f13, f14, f15, (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void f(long j, long j10, g gVar) {
        this.f19295a.drawLine(c1.c.d(j), c1.c.e(j), c1.c.d(j10), c1.c.e(j10), (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void g() {
        this.f19295a.save();
    }

    @Override // d1.s
    public final void h() {
        h0.m(this.f19295a, false);
    }

    @Override // d1.s
    public final void i(f fVar, long j, long j10, long j11, long j12, g gVar) {
        if (this.f19296b == null) {
            this.f19296b = new Rect();
            this.f19297c = new Rect();
        }
        Canvas canvas = this.f19295a;
        Bitmap bitmapK = h0.k(fVar);
        Rect rect = this.f19296b;
        kotlin.jvm.internal.m.c(rect);
        int i4 = m2.i.f28111c;
        int i10 = (int) (j >> 32);
        rect.left = i10;
        int i11 = (int) (j & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j10 >> 32));
        rect.bottom = i11 + ((int) (j10 & 4294967295L));
        Rect rect2 = this.f19297c;
        kotlin.jvm.internal.m.c(rect2);
        int i12 = (int) (j11 >> 32);
        rect2.left = i12;
        int i13 = (int) (j11 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j12 >> 32));
        rect2.bottom = i13 + ((int) (j12 & 4294967295L));
        canvas.drawBitmap(bitmapK, rect, rect2, (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void j(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                if (fArr[(i4 * 4) + i10] != (i4 == i10 ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                    Matrix matrix = new Matrix();
                    h0.r(matrix, fArr);
                    this.f19295a.concat(matrix);
                    return;
                }
                i10++;
            }
            i4++;
        }
    }

    @Override // d1.s
    public final void k(g0 g0Var, g gVar) {
        Canvas canvas = this.f19295a;
        if (!(g0Var instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((i) g0Var).f19316a, (Paint) gVar.f19306c);
    }

    @Override // d1.s
    public final void l(c1.d dVar, g gVar) {
        this.f19295a.saveLayer(dVar.f2942a, dVar.f2943b, dVar.f2944c, dVar.f2945d, (Paint) gVar.f19306c, 31);
    }

    @Override // d1.s
    public final void m(g0 g0Var) {
        Canvas canvas = this.f19295a;
        if (!(g0Var instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((i) g0Var).f19316a, Region.Op.INTERSECT);
    }

    @Override // d1.s
    public final void n(float f10, float f11, float f12, float f13, int i4) {
        this.f19295a.clipRect(f10, f11, f12, f13, i4 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // d1.s
    public final void o(float f10, float f11) {
        this.f19295a.translate(f10, f11);
    }

    @Override // d1.s
    public final void p() {
        this.f19295a.rotate(45.0f);
    }

    @Override // d1.s
    public final void q() {
        this.f19295a.restore();
    }

    @Override // d1.s
    public final void r() {
        h0.m(this.f19295a, true);
    }

    @Override // d1.s
    public final void s(float f10, long j, g gVar) {
        this.f19295a.drawCircle(c1.c.d(j), c1.c.e(j), f10, (Paint) gVar.f19306c);
    }
}
