package t1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f32711a = s1.f();

    @Override // t1.e1
    public final void A() {
        this.f32711a.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void B(xc.c cVar, d1.g0 g0Var, kg.c cVar2) {
        RecordingCanvas recordingCanvasBeginRecording = this.f32711a.beginRecording();
        d1.d dVar = (d1.d) cVar.f35910b;
        Canvas canvas = dVar.f19295a;
        dVar.f19295a = recordingCanvasBeginRecording;
        if (g0Var != null) {
            dVar.g();
            dVar.m(g0Var);
        }
        cVar2.invoke(dVar);
        if (g0Var != null) {
            dVar.q();
        }
        ((d1.d) cVar.f35910b).f19295a = canvas;
        this.f32711a.endRecording();
    }

    @Override // t1.e1
    public final void C() {
        this.f32711a.setRotationZ(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final int D() {
        return this.f32711a.getRight();
    }

    @Override // t1.e1
    public final boolean E() {
        return this.f32711a.getClipToOutline();
    }

    @Override // t1.e1
    public final void F(boolean z2) {
        this.f32711a.setClipToOutline(z2);
    }

    @Override // t1.e1
    public final void G(float f10) {
        this.f32711a.setCameraDistance(f10);
    }

    @Override // t1.e1
    public final void H(int i4) {
        this.f32711a.setSpotShadowColor(i4);
    }

    @Override // t1.e1
    public final void I(Matrix matrix) {
        this.f32711a.getMatrix(matrix);
    }

    @Override // t1.e1
    public final float J() {
        return this.f32711a.getElevation();
    }

    @Override // t1.e1
    public final float a() {
        return this.f32711a.getAlpha();
    }

    @Override // t1.e1
    public final void b(int i4) {
        this.f32711a.offsetLeftAndRight(i4);
    }

    @Override // t1.e1
    public final int c() {
        return this.f32711a.getBottom();
    }

    @Override // t1.e1
    public final void d() {
        if (Build.VERSION.SDK_INT >= 31) {
            u1.f32717a.a(this.f32711a, null);
        }
    }

    @Override // t1.e1
    public final void e(Canvas canvas) {
        canvas.drawRenderNode(this.f32711a);
    }

    @Override // t1.e1
    public final int f() {
        return this.f32711a.getLeft();
    }

    @Override // t1.e1
    public final void g(float f10) {
        this.f32711a.setPivotX(f10);
    }

    @Override // t1.e1
    public final int getHeight() {
        return this.f32711a.getHeight();
    }

    @Override // t1.e1
    public final int getWidth() {
        return this.f32711a.getWidth();
    }

    @Override // t1.e1
    public final void h(boolean z2) {
        this.f32711a.setClipToBounds(z2);
    }

    @Override // t1.e1
    public final boolean i(int i4, int i10, int i11, int i12) {
        return this.f32711a.setPosition(i4, i10, i11, i12);
    }

    @Override // t1.e1
    public final void j() {
        this.f32711a.discardDisplayList();
    }

    @Override // t1.e1
    public final void k(float f10) {
        this.f32711a.setPivotY(f10);
    }

    @Override // t1.e1
    public final void l(float f10) {
        this.f32711a.setScaleY(f10);
    }

    @Override // t1.e1
    public final void m(float f10) {
        this.f32711a.setElevation(f10);
    }

    @Override // t1.e1
    public final void n(int i4) {
        this.f32711a.offsetTopAndBottom(i4);
    }

    @Override // t1.e1
    public final boolean o() {
        return this.f32711a.hasDisplayList();
    }

    @Override // t1.e1
    public final void p(Outline outline) {
        this.f32711a.setOutline(outline);
    }

    @Override // t1.e1
    public final boolean q() {
        return this.f32711a.setHasOverlappingRendering(true);
    }

    @Override // t1.e1
    public final void r() {
        this.f32711a.setRotationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void s(float f10) {
        this.f32711a.setAlpha(f10);
    }

    @Override // t1.e1
    public final boolean t() {
        return this.f32711a.getClipToBounds();
    }

    @Override // t1.e1
    public final int u() {
        return this.f32711a.getTop();
    }

    @Override // t1.e1
    public final void v() {
        this.f32711a.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void w() {
        this.f32711a.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // t1.e1
    public final void x(float f10) {
        this.f32711a.setScaleX(f10);
    }

    @Override // t1.e1
    public final void y() {
        RenderNode renderNode = this.f32711a;
        renderNode.setUseCompositingLayer(false, null);
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // t1.e1
    public final void z(int i4) {
        this.f32711a.setAmbientShadowColor(i4);
    }
}
