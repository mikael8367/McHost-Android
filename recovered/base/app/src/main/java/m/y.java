package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import cf.x5;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f27992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q1 f27993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q1 f27994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q1 f27995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q1 f27996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q1 f27997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q1 f27998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q1 f27999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f28000i;
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28001k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f28002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28003m;

    public y(TextView textView) {
        this.f27992a = textView;
        this.f28000i = new h0(textView);
    }

    public static q1 c(Context context, o oVar, int i4) {
        ColorStateList colorStateListF;
        synchronized (oVar) {
            colorStateListF = oVar.f27941a.f(context, i4);
        }
        if (colorStateListF == null) {
            return null;
        }
        q1 q1Var = new q1();
        q1Var.f27967d = true;
        q1Var.f27964a = colorStateListF;
        return q1Var;
    }

    public final void a(Drawable drawable, q1 q1Var) {
        if (drawable == null || q1Var == null) {
            return;
        }
        o.c(drawable, q1Var, this.f27992a.getDrawableState());
    }

    public final void b() {
        q1 q1Var = this.f27993b;
        TextView textView = this.f27992a;
        if (q1Var != null || this.f27994c != null || this.f27995d != null || this.f27996e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f27993b);
            a(compoundDrawables[1], this.f27994c);
            a(compoundDrawables[2], this.f27995d);
            a(compoundDrawables[3], this.f27996e);
        }
        if (this.f27997f == null && this.f27998g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f27997f);
        a(compoundDrawablesRelative[2], this.f27998g);
    }

    /* JADX WARN: Code duplicated, block: B:234:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:236:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:244:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:246:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
    public final void d(AttributeSet attributeSet, int i4) {
        o oVar;
        String string;
        boolean z2;
        boolean z8;
        String string2;
        float f10;
        float fApplyDimension;
        int i10;
        float dimensionPixelSize;
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        int i12;
        int resourceId2;
        int[] iArr = i.a.f23517g;
        int[] iArr2 = i.a.f23526q;
        h0 h0Var = this.f28000i;
        TextView textView = this.f27992a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = o.f27939b;
        synchronized (o.class) {
            try {
                if (o.f27940c == null) {
                    o.b();
                }
                oVar = o.f27940c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int[] iArr3 = i.a.f23516f;
        k9.e eVarN = k9.e.n(context, attributeSet, iArr3, i4);
        TextView textView2 = this.f27992a;
        e3.e0.c(textView2, textView2.getContext(), iArr3, attributeSet, (TypedArray) eVarN.f25507c, i4);
        TypedArray typedArray = (TypedArray) eVarN.f25507c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f27993b = c(context, oVar, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f27994c = c(context, oVar, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f27995d = c(context, oVar, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f27996e = c(context, oVar, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f27997f = c(context, oVar, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f27998g = c(context, oVar, typedArray.getResourceId(6, 0));
        }
        eVarN.q();
        boolean z10 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            k9.e eVar = new k9.e(context, typedArrayObtainStyledAttributes);
            if (z10 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z2 = false;
                z8 = false;
            } else {
                z8 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z2 = true;
            }
            f(context, eVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            eVar.q();
        } else {
            string = null;
            z2 = false;
            z8 = false;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i4, 0);
        k9.e eVar2 = new k9.e(context, typedArrayObtainStyledAttributes2);
        if (!z10 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z8 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z2 = true;
        }
        boolean z11 = z8;
        int i13 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i13 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        f(context, eVar2);
        eVar2.q();
        if (!z10 && z2) {
            this.f27992a.setAllCaps(z11);
        }
        Typeface typeface = this.f28002l;
        if (typeface != null) {
            if (this.f28001k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            w.d(textView, string);
        }
        if (string2 != null) {
            v.b(textView, v.a(string2));
        }
        Context context2 = h0Var.j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        TextView textView3 = h0Var.f27898i;
        e3.e0.c(textView3, textView3.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes3, i4);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            h0Var.f27890a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(1)) {
            fApplyDimension = typedArrayObtainStyledAttributes3.getDimension(1, -1.0f);
            f10 = -1.0f;
        } else {
            f10 = -1.0f;
            fApplyDimension = -1.0f;
        }
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i14 = 0; i14 < length; i14++) {
                    iArr4[i14] = typedArrayObtainTypedArray.getDimensionPixelSize(i14, -1);
                }
                h0Var.f27895f = h0.b(iArr4);
                h0Var.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (h0Var.f27890a == 1) {
            if (!h0Var.f27896g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == f10) {
                    i12 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i12 = 2;
                }
                if (fApplyDimension == f10) {
                    fApplyDimension = TypedValue.applyDimension(i12, 112.0f, displayMetrics);
                }
                if (dimension == f10) {
                    dimension = 1.0f;
                }
                h0Var.i(dimension2, fApplyDimension, dimension);
            }
            h0Var.g();
        }
        if (d2.f27884a && h0Var.f27890a != 0) {
            int[] iArr5 = h0Var.f27895f;
            if (iArr5.length > 0) {
                if (w.a(textView) != f10) {
                    w.b(textView, Math.round(h0Var.f27893d), Math.round(h0Var.f27894e), Math.round(h0Var.f27892c), 0);
                } else {
                    w.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableA = resourceId4 != -1 ? oVar.a(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableA2 = resourceId5 != -1 ? oVar.a(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableA3 = resourceId6 != -1 ? oVar.a(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableA4 = resourceId7 != -1 ? oVar.a(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableA5 = resourceId8 != -1 ? oVar.a(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableA6 = resourceId9 != -1 ? oVar.a(context, resourceId9) : null;
        if (drawableA5 != null || drawableA6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableA5 == null) {
                drawableA5 = compoundDrawablesRelative[0];
            }
            if (drawableA2 == null) {
                drawableA2 = compoundDrawablesRelative[1];
            }
            if (drawableA6 == null) {
                drawableA6 = compoundDrawablesRelative[2];
            }
            if (drawableA4 == null) {
                drawableA4 = compoundDrawablesRelative[r3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableA5, drawableA2, drawableA6, drawableA4);
        } else if (drawableA != null || drawableA2 != null || drawableA3 != null || drawableA4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableA == null) {
                    drawableA = compoundDrawables[0];
                }
                if (drawableA2 == null) {
                    drawableA2 = compoundDrawables[1];
                }
                if (drawableA3 == null) {
                    drawableA3 = compoundDrawables[2];
                }
                if (drawableA4 == null) {
                    drawableA4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableA, drawableA2, drawableA3, drawableA4);
            } else {
                if (drawableA2 == null) {
                    drawableA2 = compoundDrawablesRelative2[1];
                }
                if (drawableA4 == null) {
                    drawableA4 = compoundDrawablesRelative2[r3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableA2, compoundDrawablesRelative2[2], drawableA4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = x5.f(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(k0.b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i10 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i15 = typedValuePeekValue.data;
                int i16 = i15 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i15);
                i11 = i16;
                i10 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i10) {
                androidx.datastore.preferences.protobuf.l1.r(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i10) {
                androidx.datastore.preferences.protobuf.l1.s(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != f10) {
                if (i11 == i10) {
                    androidx.datastore.preferences.protobuf.l1.t(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    e3.s.j(textView, i11, dimensionPixelSize);
                } else {
                    androidx.datastore.preferences.protobuf.l1.t(textView, Math.round(TypedValue.applyDimension(i11, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i10 = -1;
        dimensionPixelSize = f10;
        i11 = i10;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i10) {
            androidx.datastore.preferences.protobuf.l1.r(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i10) {
            androidx.datastore.preferences.protobuf.l1.s(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != f10) {
            if (i11 == i10) {
                androidx.datastore.preferences.protobuf.l1.t(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                e3.s.j(textView, i11, dimensionPixelSize);
            } else {
                androidx.datastore.preferences.protobuf.l1.t(textView, Math.round(TypedValue.applyDimension(i11, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void e(Context context, int i4) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i4, i.a.f23526q);
        k9.e eVar = new k9.e(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f27992a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        f(context, eVar);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            w.d(textView, string);
        }
        eVar.q();
        Typeface typeface = this.f28002l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void f(Context context, k9.e eVar) {
        String string;
        int i4 = this.j;
        TypedArray typedArray = (TypedArray) eVar.f25507c;
        this.j = typedArray.getInt(2, i4);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = typedArray.getInt(11, -1);
            this.f28001k = i11;
            if (i11 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f28003m = false;
                int i12 = typedArray.getInt(1, 1);
                if (i12 == 1) {
                    this.f28002l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.f28002l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f28002l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f28002l = null;
        int i13 = typedArray.hasValue(12) ? 12 : 10;
        int i14 = this.f28001k;
        int i15 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = eVar.j(i13, this.j, new bi.b(this, i14, i15, new WeakReference(this.f27992a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f28001k == -1) {
                        this.f28002l = typefaceJ;
                    } else {
                        this.f28002l = x.a(Typeface.create(typefaceJ, 0), this.f28001k, (this.j & 2) != 0);
                    }
                }
                this.f28003m = this.f28002l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f28002l != null || (string = typedArray.getString(i13)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f28001k == -1) {
            this.f28002l = Typeface.create(string, this.j);
        } else {
            this.f28002l = x.a(Typeface.create(string, 0), this.f28001k, (this.j & 2) != 0);
        }
    }
}
