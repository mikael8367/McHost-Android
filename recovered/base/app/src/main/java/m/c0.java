package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import cf.hj;
import cf.x5;
import com.google.android.gms.internal.ads.ba0;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends TextView {
    public Future C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ba0 f27872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f27873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f27874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f27875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public xc.c f27877f;

    public c0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private p getEmojiTextViewHelper() {
        if (this.f27875d == null) {
            this.f27875d = new p(this);
        }
        return this.f27875d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ba0 ba0Var = this.f27872a;
        if (ba0Var != null) {
            ba0Var.a();
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (d2.f27884a) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            return Math.round(yVar.f28000i.f27894e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (d2.f27884a) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            return Math.round(yVar.f28000i.f27893d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (d2.f27884a) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            return Math.round(yVar.f28000i.f27892c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (d2.f27884a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f27873b;
        return yVar != null ? yVar.f28000i.f27895f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (d2.f27884a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            return yVar.f28000i.f27890a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof h3.i ? ((h3.i) customSelectionActionModeCallback).f23093a : customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public z getSuperCaller() {
        if (this.f27877f == null) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 34) {
                this.f27877f = new b0(this);
            } else if (i4 >= 28) {
                this.f27877f = new a0(this);
            } else {
                this.f27877f = new xc.c(this, 26);
            }
        }
        return this.f27877f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        q1 q1Var;
        ba0 ba0Var = this.f27872a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27964a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        q1 q1Var;
        ba0 ba0Var = this.f27872a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27965b;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        q1 q1Var = this.f27873b.f27999h;
        if (q1Var != null) {
            return q1Var.f27964a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        q1 q1Var = this.f27873b.f27999h;
        if (q1Var != null) {
            return q1Var.f27965b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.C;
        if (future != null) {
            try {
                this.C = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                androidx.datastore.preferences.protobuf.l1.l(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar;
        if (Build.VERSION.SDK_INT >= 28 || (fVar = this.f27874c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) fVar.f16407c;
        return textClassifier == null ? t.a((c0) fVar.f16406b) : textClassifier;
    }

    public c3.a getTextMetricsParamsCompat() {
        return androidx.datastore.preferences.protobuf.l1.l(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f27873b.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            hj.q(editorInfo, getText());
        }
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || i4 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        super.onLayout(z2, i4, i10, i11, i12);
        y yVar = this.f27873b;
        if (yVar == null || d2.f27884a) {
            return;
        }
        yVar.f28000i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i4, int i10) {
        Future future = this.C;
        if (future != null) {
            try {
                this.C = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                androidx.datastore.preferences.protobuf.l1.l(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i4, i10);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i4, int i10, int i11) {
        super.onTextChanged(charSequence, i4, i10, i11);
        y yVar = this.f27873b;
        if (yVar == null || d2.f27884a) {
            return;
        }
        h0 h0Var = yVar.f28000i;
        if (h0Var.f27890a != 0) {
            h0Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        ((v6.a) getEmojiTextViewHelper().f27952b.f31512a).p(z2);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i4, int i10, int i11, int i12) {
        if (d2.f27884a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i4, i10, i11, i12);
            return;
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            h0 h0Var = yVar.f28000i;
            DisplayMetrics displayMetrics = h0Var.j.getResources().getDisplayMetrics();
            h0Var.i(TypedValue.applyDimension(i12, i4, displayMetrics), TypedValue.applyDimension(i12, i10, displayMetrics), TypedValue.applyDimension(i12, i11, displayMetrics));
            if (h0Var.g()) {
                h0Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i4) {
        if (d2.f27884a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i4);
            return;
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            h0 h0Var = yVar.f28000i;
            h0Var.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i4 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = h0Var.j.getResources().getDisplayMetrics();
                    for (int i10 = 0; i10 < length; i10++) {
                        iArrCopyOf[i10] = Math.round(TypedValue.applyDimension(i4, iArr[i10], displayMetrics));
                    }
                }
                h0Var.f27895f = h0.b(iArrCopyOf);
                if (!h0Var.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                h0Var.f27896g = false;
            }
            if (h0Var.g()) {
                h0Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i4) {
        if (d2.f27884a) {
            super.setAutoSizeTextTypeWithDefaults(i4);
            return;
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            h0 h0Var = yVar.f28000i;
            if (i4 == 0) {
                h0Var.f27890a = 0;
                h0Var.f27893d = -1.0f;
                h0Var.f27894e = -1.0f;
                h0Var.f27892c = -1.0f;
                h0Var.f27895f = new int[0];
                h0Var.f27891b = false;
                return;
            }
            if (i4 != 1) {
                h0Var.getClass();
                throw new IllegalArgumentException(l.c.e(i4, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = h0Var.j.getResources().getDisplayMetrics();
            h0Var.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (h0Var.g()) {
                h0Var.a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ba0 ba0Var = this.f27872a;
        if (ba0Var != null) {
            ba0Var.f6520a = -1;
            ba0Var.q(null);
            ba0Var.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        ba0 ba0Var = this.f27872a;
        if (ba0Var != null) {
            ba0Var.p(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT <= 27 && !(callback instanceof h3.i) && callback != null) {
            callback = new h3.i(callback, this);
        }
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z2) {
        ((v6.a) getEmojiTextViewHelper().f27952b.f31512a).q(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((v6.a) getEmojiTextViewHelper().f27952b.f31512a).i(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().g(i4);
        } else {
            androidx.datastore.preferences.protobuf.l1.r(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i4);
        } else {
            androidx.datastore.preferences.protobuf.l1.s(this, i4);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i4) {
        androidx.datastore.preferences.protobuf.l1.t(this, i4);
    }

    public void setPrecomputedText(c3.b bVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        androidx.datastore.preferences.protobuf.l1.l(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ba0 ba0Var = this.f27872a;
        if (ba0Var != null) {
            ba0Var.r(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ba0 ba0Var = this.f27872a;
        if (ba0Var != null) {
            ba0Var.s(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        y yVar = this.f27873b;
        if (yVar.f27999h == null) {
            yVar.f27999h = new q1();
        }
        q1 q1Var = yVar.f27999h;
        q1Var.f27964a = colorStateList;
        q1Var.f27967d = colorStateList != null;
        yVar.f27993b = q1Var;
        yVar.f27994c = q1Var;
        yVar.f27995d = q1Var;
        yVar.f27996e = q1Var;
        yVar.f27997f = q1Var;
        yVar.f27998g = q1Var;
        yVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        y yVar = this.f27873b;
        if (yVar.f27999h == null) {
            yVar.f27999h = new q1();
        }
        q1 q1Var = yVar.f27999h;
        q1Var.f27965b = mode;
        q1Var.f27966c = mode != null;
        yVar.f27993b = q1Var;
        yVar.f27994c = q1Var;
        yVar.f27995d = q1Var;
        yVar.f27996e = q1Var;
        yVar.f27997f = q1Var;
        yVar.f27998g = q1Var;
        yVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.e(context, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar;
        if (Build.VERSION.SDK_INT >= 28 || (fVar = this.f27874c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            fVar.f16407c = textClassifier;
        }
    }

    public void setTextFuture(Future<c3.b> future) {
        this.C = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(c3.a aVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = aVar.f2960b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i4 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i4 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i4 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i4 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i4 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i4 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i4 = 7;
            }
        }
        setTextDirection(i4);
        getPaint().set(aVar.f2959a);
        setBreakStrategy(aVar.f2961c);
        setHyphenationFrequency(aVar.f2962d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i4, float f10) {
        boolean z2 = d2.f27884a;
        if (z2) {
            super.setTextSize(i4, f10);
            return;
        }
        y yVar = this.f27873b;
        if (yVar != null) {
            h0 h0Var = yVar.f28000i;
            if (z2 || h0Var.f27890a != 0) {
                return;
            }
            h0Var.f(i4, f10);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i4) {
        Typeface typefaceCreate;
        if (this.f27876e) {
            return;
        }
        if (typeface == null || i4 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            cf.v vVar = x2.e.f35319a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i4);
        }
        this.f27876e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i4);
        } finally {
            this.f27876e = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        p1.a(context);
        this.f27876e = false;
        this.f27877f = null;
        o1.a(getContext(), this);
        ba0 ba0Var = new ba0(this);
        this.f27872a = ba0Var;
        ba0Var.o(attributeSet, i4);
        y yVar = new y(this);
        this.f27873b = yVar;
        yVar.d(attributeSet, i4);
        yVar.b();
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = new com.google.android.gms.internal.p000firebaseauthapi.f(19, false);
        fVar.f16406b = this;
        this.f27874c = fVar;
        p emojiTextViewHelper = getEmojiTextViewHelper();
        TypedArray typedArrayObtainStyledAttributes = emojiTextViewHelper.f27951a.getContext().obtainStyledAttributes(attributeSet, i.a.f23517g, i4, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((v6.a) emojiTextViewHelper.f27952b.f31512a).q(z2);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i4, float f10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            getSuperCaller().j(i4, f10);
        } else if (i10 >= 34) {
            e3.s.j(this, i4, f10);
        } else {
            androidx.datastore.preferences.protobuf.l1.t(this, Math.round(TypedValue.applyDimension(i4, f10, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i4, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i4 != 0 ? x5.g(context, i4) : null, i10 != 0 ? x5.g(context, i10) : null, i11 != 0 ? x5.g(context, i11) : null, i12 != 0 ? x5.g(context, i12) : null);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i4, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i4 != 0 ? x5.g(context, i4) : null, i10 != 0 ? x5.g(context, i10) : null, i11 != 0 ? x5.g(context, i11) : null, i12 != 0 ? x5.g(context, i12) : null);
        y yVar = this.f27873b;
        if (yVar != null) {
            yVar.b();
        }
    }
}
