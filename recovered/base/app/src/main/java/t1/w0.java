package t1;

import android.graphics.Matrix;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f32730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f32731b;

    public w0(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f32730a = new int[size];
        this.f32731b = new float[size];
        for (int i4 = 0; i4 < size; i4++) {
            this.f32730a[i4] = ((Integer) arrayList.get(i4)).intValue();
            this.f32731b[i4] = ((Float) arrayList2.get(i4)).floatValue();
        }
    }

    @Override // t1.v0
    public void a(View view, float[] fArr) {
        d1.c0.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z2 = parent instanceof View;
        float[] fArr2 = this.f32731b;
        if (z2) {
            b((View) parent, fArr);
            float f10 = -view.getScrollX();
            float f11 = -view.getScrollY();
            d1.c0.d(fArr2);
            d1.c0.f(fArr2, f10, f11);
            f0.x(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            d1.c0.d(fArr2);
            d1.c0.f(fArr2, left, top);
            f0.x(fArr, fArr2);
        } else {
            int[] iArr = this.f32730a;
            view.getLocationInWindow(iArr);
            float f12 = -view.getScrollX();
            float f13 = -view.getScrollY();
            d1.c0.d(fArr2);
            d1.c0.f(fArr2, f12, f13);
            f0.x(fArr, fArr2);
            float f14 = iArr[0];
            float f15 = iArr[1];
            d1.c0.d(fArr2);
            d1.c0.f(fArr2, f14, f15);
            f0.x(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        d1.h0.s(matrix, fArr2);
        f0.x(fArr, fArr2);
    }

    public w0(int i4, int i10) {
        this.f32730a = new int[]{i4, i10};
        this.f32731b = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
    }

    public w0(int i4, int i10, int i11) {
        this.f32730a = new int[]{i4, i10, i11};
        this.f32731b = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};
    }

    public w0(float[] fArr) {
        this.f32731b = fArr;
        this.f32730a = new int[2];
    }
}
