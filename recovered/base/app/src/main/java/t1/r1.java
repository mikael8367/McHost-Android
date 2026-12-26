package t1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 implements e1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f32668g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f32669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32674f;

    public r1(s sVar) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", sVar);
        this.f32669a = renderNodeCreate;
        if (f32668g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                x1 x1Var = x1.f32737a;
                x1Var.c(renderNodeCreate, x1Var.a(renderNodeCreate));
                x1Var.d(renderNodeCreate, x1Var.b(renderNodeCreate));
            }
            w1.f32732a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f32668g = false;
        }
    }

    @Override // t1.e1
    public final void A() {
        this.f32669a.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void B(xc.c cVar, d1.g0 g0Var, kg.c cVar2) {
        Canvas canvasStart = this.f32669a.start(getWidth(), getHeight());
        d1.d dVar = (d1.d) cVar.f35910b;
        Canvas canvas = dVar.f19295a;
        dVar.f19295a = canvasStart;
        if (g0Var != null) {
            dVar.g();
            dVar.m(g0Var);
        }
        cVar2.invoke(dVar);
        if (g0Var != null) {
            dVar.q();
        }
        ((d1.d) cVar.f35910b).f19295a = canvas;
        this.f32669a.end(canvasStart);
    }

    @Override // t1.e1
    public final void C() {
        this.f32669a.setRotation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final int D() {
        return this.f32672d;
    }

    @Override // t1.e1
    public final boolean E() {
        return this.f32669a.getClipToOutline();
    }

    @Override // t1.e1
    public final void F(boolean z2) {
        this.f32669a.setClipToOutline(z2);
    }

    @Override // t1.e1
    public final void G(float f10) {
        this.f32669a.setCameraDistance(-f10);
    }

    @Override // t1.e1
    public final void H(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            x1.f32737a.d(this.f32669a, i4);
        }
    }

    @Override // t1.e1
    public final void I(Matrix matrix) {
        this.f32669a.getMatrix(matrix);
    }

    @Override // t1.e1
    public final float J() {
        return this.f32669a.getElevation();
    }

    @Override // t1.e1
    public final float a() {
        return this.f32669a.getAlpha();
    }

    @Override // t1.e1
    public final void b(int i4) {
        this.f32670b += i4;
        this.f32672d += i4;
        this.f32669a.offsetLeftAndRight(i4);
    }

    @Override // t1.e1
    public final int c() {
        return this.f32673e;
    }

    @Override // t1.e1
    public final void e(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f32669a);
    }

    @Override // t1.e1
    public final int f() {
        return this.f32670b;
    }

    @Override // t1.e1
    public final void g(float f10) {
        this.f32669a.setPivotX(f10);
    }

    @Override // t1.e1
    public final int getHeight() {
        return this.f32673e - this.f32671c;
    }

    @Override // t1.e1
    public final int getWidth() {
        return this.f32672d - this.f32670b;
    }

    @Override // t1.e1
    public final void h(boolean z2) {
        this.f32674f = z2;
        this.f32669a.setClipToBounds(z2);
    }

    @Override // t1.e1
    public final boolean i(int i4, int i10, int i11, int i12) {
        this.f32670b = i4;
        this.f32671c = i10;
        this.f32672d = i11;
        this.f32673e = i12;
        return this.f32669a.setLeftTopRightBottom(i4, i10, i11, i12);
    }

    @Override // t1.e1
    public final void j() {
        w1.f32732a.a(this.f32669a);
    }

    @Override // t1.e1
    public final void k(float f10) {
        this.f32669a.setPivotY(f10);
    }

    @Override // t1.e1
    public final void l(float f10) {
        this.f32669a.setScaleY(f10);
    }

    @Override // t1.e1
    public final void m(float f10) {
        this.f32669a.setElevation(f10);
    }

    @Override // t1.e1
    public final void n(int i4) {
        this.f32671c += i4;
        this.f32673e += i4;
        this.f32669a.offsetTopAndBottom(i4);
    }

    @Override // t1.e1
    public final boolean o() {
        return this.f32669a.isValid();
    }

    @Override // t1.e1
    public final void p(Outline outline) {
        this.f32669a.setOutline(outline);
    }

    @Override // t1.e1
    public final boolean q() {
        return this.f32669a.setHasOverlappingRendering(true);
    }

    @Override // t1.e1
    public final void r() {
        this.f32669a.setRotationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void s(float f10) {
        this.f32669a.setAlpha(f10);
    }

    @Override // t1.e1
    public final boolean t() {
        return this.f32674f;
    }

    @Override // t1.e1
    public final int u() {
        return this.f32671c;
    }

    @Override // t1.e1
    public final void v() {
        this.f32669a.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void w() {
        this.f32669a.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void x(float f10) {
        this.f32669a.setScaleX(f10);
    }

    @Override // t1.e1
    public final void y() {
        this.f32669a.setLayerType(0);
        this.f32669a.setHasOverlappingRendering(true);
    }

    @Override // t1.e1
    public final void z(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            x1.f32737a.c(this.f32669a, i4);
        }
    }

    @Override // t1.e1
    public final void d() {
    }
}
