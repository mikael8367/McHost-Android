package t1;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f32735a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f32736b = new int[2];

    @Override // t1.v0
    public void a(View view, float[] fArr) {
        Matrix matrix = this.f32735a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f32736b;
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i10 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i4, iArr[1] - i10);
        d1.h0.s(matrix, fArr);
    }
}
