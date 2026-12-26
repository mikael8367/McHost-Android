package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import cf.x5;
import com.google.android.gms.internal.ads.ba0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f27935d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ba0 f27936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f27937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r8.i f27938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.fatfrog.mchost.R.attr.autoCompleteTextViewStyle);
        p1.a(context);
        o1.a(getContext(), this);
        k9.e eVarN = k9.e.n(getContext(), attributeSet, f27935d, com.fatfrog.mchost.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) eVarN.f25507c).hasValue(0)) {
            setDropDownBackgroundDrawable(eVarN.i(0));
        }
        eVarN.q();
        ba0 ba0Var = new ba0(this);
        this.f27936a = ba0Var;
        ba0Var.o(attributeSet, com.fatfrog.mchost.R.attr.autoCompleteTextViewStyle);
        y yVar = new y(this);
        this.f27937b = yVar;
        yVar.d(attributeSet, com.fatfrog.mchost.R.attr.autoCompleteTextViewStyle);
        yVar.b();
        r8.i iVar = new r8.i();
        iVar.f31512a = new q5.j(this);
        this.f27938c = iVar;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.a.f23517g, com.fatfrog.mchost.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            iVar.k(z2);
            KeyListener keyListener = getKeyListener();
            if (keyListener instanceof NumberKeyListener) {
                return;
            }
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerF = iVar.f(keyListener);
            if (keyListenerF == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerF);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ba0 ba0Var = this.f27936a;
        if (ba0Var != null) {
            ba0Var.a();
        }
        y yVar = this.f27937b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof h3.i ? ((h3.i) customSelectionActionModeCallback).f23093a : customSelectionActionModeCallback;
    }

    public ColorStateList getSupportBackgroundTintList() {
        q1 q1Var;
        ba0 ba0Var = this.f27936a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27964a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        q1 q1Var;
        ba0 ba0Var = this.f27936a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27965b;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        q1 q1Var = this.f27937b.f27999h;
        if (q1Var != null) {
            return q1Var.f27964a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        q1 q1Var = this.f27937b.f27999h;
        if (q1Var != null) {
            return q1Var.f27965b;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        q5.j jVar = (q5.j) this.f27938c.f31512a;
        if (inputConnectionOnCreateInputConnection == null) {
            jVar.getClass();
            return null;
        }
        j7 j7Var = (j7) jVar.f30337b;
        j7Var.getClass();
        return inputConnectionOnCreateInputConnection instanceof d4.b ? inputConnectionOnCreateInputConnection : new d4.b((n) j7Var.f16542b, inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ba0 ba0Var = this.f27936a;
        if (ba0Var != null) {
            ba0Var.f6520a = -1;
            ba0Var.q(null);
            ba0Var.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        ba0 ba0Var = this.f27936a;
        if (ba0Var != null) {
            ba0Var.p(i4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27937b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        y yVar = this.f27937b;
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i4) {
        setDropDownBackgroundDrawable(x5.g(getContext(), i4));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f27938c.k(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f27938c.f(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ba0 ba0Var = this.f27936a;
        if (ba0Var != null) {
            ba0Var.r(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ba0 ba0Var = this.f27936a;
        if (ba0Var != null) {
            ba0Var.s(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        y yVar = this.f27937b;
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
        y yVar = this.f27937b;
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
        y yVar = this.f27937b;
        if (yVar != null) {
            yVar.e(context, i4);
        }
    }
}
