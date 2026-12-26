package m;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f27888l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f27889m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27890a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27891b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27892c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27893d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f27894e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f27895f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27896g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f27897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f27898i;
    public final Context j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f27899k;

    public h0(TextView textView) {
        this.f27898i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f27899k = new f0();
        } else {
            this.f27899k = new e0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i4 : iArr) {
                if (i4 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i4)) < 0) {
                    arrayList.add(Integer.valueOf(i4));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f27889m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    public static Object e(TextView textView, String str, Object obj) {
        try {
            return d(str).invoke(textView, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj;
        }
    }

    public final void a() {
        if (this.f27890a != 0) {
            if (this.f27891b) {
                if (this.f27898i.getMeasuredHeight() <= 0 || this.f27898i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f27899k.b(this.f27898i) ? 1048576 : (this.f27898i.getMeasuredWidth() - this.f27898i.getTotalPaddingLeft()) - this.f27898i.getTotalPaddingRight();
                int height = (this.f27898i.getHeight() - this.f27898i.getCompoundPaddingBottom()) - this.f27898i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f27888l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f27898i.getTextSize()) {
                            f(0, fC);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f27891b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f27895f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i4 = length - 1;
        int i10 = 0;
        int i11 = 1;
        while (i11 <= i4) {
            int i12 = (i11 + i4) / 2;
            int i13 = this.f27895f[i12];
            TextView textView = this.f27898i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f27897h;
            if (textPaint == null) {
                this.f27897h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f27897h.set(textView.getPaint());
            this.f27897h.setTextSize(i13);
            StaticLayout staticLayoutA = d0.a(text, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, textView, this.f27897h, this.f27899k);
            if ((maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i14 = i12 + 1;
                i10 = i11;
                i11 = i14;
            } else {
                i10 = i12 - 1;
                i4 = i10;
            }
        }
        return this.f27895f[i10];
    }

    public final void f(int i4, float f10) {
        Context context = this.j;
        float fApplyDimension = TypedValue.applyDimension(i4, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f27898i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f27891b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (this.f27890a == 1) {
            if (!this.f27896g || this.f27895f.length == 0) {
                int iFloor = ((int) Math.floor((this.f27894e - this.f27893d) / this.f27892c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i4 = 0; i4 < iFloor; i4++) {
                    iArr[i4] = Math.round((i4 * this.f27892c) + this.f27893d);
                }
                this.f27895f = b(iArr);
            }
            this.f27891b = true;
        } else {
            this.f27891b = false;
        }
        return this.f27891b;
    }

    public final boolean h() {
        int[] iArr = this.f27895f;
        int length = iArr.length;
        boolean z2 = length > 0;
        this.f27896g = z2;
        if (z2) {
            this.f27890a = 1;
            this.f27893d = iArr[0];
            this.f27894e = iArr[length - 1];
            this.f27892c = -1.0f;
        }
        return z2;
    }

    public final void i(float f10, float f11, float f12) {
        if (f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException(l.c.g("Minimum auto-size text size (", f10, "px) is less or equal to (0px)"));
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException(l.c.g("The auto-size step granularity (", f12, "px) is less or equal to (0px)"));
        }
        this.f27890a = 1;
        this.f27893d = f10;
        this.f27894e = f11;
        this.f27892c = f12;
        this.f27896g = false;
    }
}
