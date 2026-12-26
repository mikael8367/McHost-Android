package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import id.o;
import java.util.ArrayList;
import md.g;
import se.e;
import se.f;
import se.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ViewfinderView extends View {
    public static final int[] H = {0, 64, 128, 192, 255, 192, 128, 64};
    public ArrayList C;
    public ArrayList D;
    public f E;
    public Rect F;
    public u G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f18704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18709f;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18704a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f28179b);
        this.f18705b = typedArrayObtainStyledAttributes.getColor(4, resources.getColor(R.color.zxing_viewfinder_mask));
        typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.zxing_result_view));
        this.f18706c = typedArrayObtainStyledAttributes.getColor(2, resources.getColor(R.color.zxing_viewfinder_laser));
        this.f18707d = typedArrayObtainStyledAttributes.getColor(0, resources.getColor(R.color.zxing_possible_result_points));
        this.f18708e = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f18709f = 0;
        this.C = new ArrayList(20);
        this.D = new ArrayList(20);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        u uVar;
        f fVar = this.E;
        if (fVar != null) {
            Rect framingRect = fVar.getFramingRect();
            u previewSize = this.E.getPreviewSize();
            if (framingRect != null && previewSize != null) {
                this.F = framingRect;
                this.G = previewSize;
            }
        }
        Rect rect = this.F;
        if (rect == null || (uVar = this.G) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i4 = this.f18705b;
        Paint paint = this.f18704a;
        paint.setColor(i4);
        float f10 = width;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, rect.top, paint);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.top, rect.left, rect.bottom + 1, paint);
        canvas.drawRect(rect.right + 1, rect.top, f10, rect.bottom + 1, paint);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.bottom + 1, f10, height, paint);
        if (this.f18708e) {
            paint.setColor(this.f18706c);
            paint.setAlpha(H[this.f18709f]);
            this.f18709f = (this.f18709f + 1) % 8;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, paint);
        }
        float width2 = getWidth() / uVar.f32161a;
        float height2 = getHeight() / uVar.f32162b;
        boolean zIsEmpty = this.D.isEmpty();
        int i10 = 0;
        int i11 = this.f18707d;
        if (!zIsEmpty) {
            paint.setAlpha(80);
            paint.setColor(i11);
            ArrayList arrayList = this.D;
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                o oVar = (o) obj;
                canvas.drawCircle((int) (oVar.f23873a * width2), (int) (oVar.f23874b * height2), 3.0f, paint);
            }
            this.D.clear();
        }
        if (!this.C.isEmpty()) {
            paint.setAlpha(160);
            paint.setColor(i11);
            ArrayList arrayList2 = this.C;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                o oVar2 = (o) obj2;
                canvas.drawCircle((int) (oVar2.f23873a * width2), (int) (oVar2.f23874b * height2), 6.0f, paint);
            }
            ArrayList arrayList3 = this.C;
            ArrayList arrayList4 = this.D;
            this.C = arrayList4;
            this.D = arrayList3;
            arrayList4.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(f fVar) {
        this.E = fVar;
        fVar.F.add(new e(this, 2));
    }

    public void setLaserVisibility(boolean z2) {
        this.f18708e = z2;
    }

    public void setMaskColor(int i4) {
        this.f18705b = i4;
    }
}
