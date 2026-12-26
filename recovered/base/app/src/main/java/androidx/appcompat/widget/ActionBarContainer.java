package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.fatfrog.mchost.R;
import dev.onyxstudios.cca.internal.base.asm.CcaAsmHelper;
import m.a;
import m.m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    public final boolean C;
    public boolean D;
    public final int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f1028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f1029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f1031f;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f23511a);
        boolean z2 = false;
        this.f1029d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f1030e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.C = true;
            this.f1031f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.C ? !(this.f1029d != null || this.f1030e != null) : this.f1031f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1029d;
        if (drawable != null && drawable.isStateful()) {
            this.f1029d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1030e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1030e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1031f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1031f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1029d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1030e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1031f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1027b = findViewById(R.id.action_bar);
        this.f1028c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1026a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        super.onLayout(z2, i4, i10, i11, i12);
        boolean z8 = true;
        if (this.C) {
            Drawable drawable = this.f1031f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z8 = false;
            }
        } else {
            if (this.f1029d == null) {
                z8 = false;
            } else if (this.f1027b.getVisibility() == 0) {
                this.f1029d.setBounds(this.f1027b.getLeft(), this.f1027b.getTop(), this.f1027b.getRight(), this.f1027b.getBottom());
            } else {
                View view = this.f1028c;
                if (view == null || view.getVisibility() != 0) {
                    this.f1029d.setBounds(0, 0, 0, 0);
                } else {
                    this.f1029d.setBounds(this.f1028c.getLeft(), this.f1028c.getTop(), this.f1028c.getRight(), this.f1028c.getBottom());
                }
            }
            this.D = false;
        }
        if (z8) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i10) {
        int i11;
        if (this.f1027b == null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.E) >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i4, i10);
        if (this.f1027b == null) {
            return;
        }
        View.MeasureSpec.getMode(i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1029d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1029d);
        }
        this.f1029d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1027b;
            if (view != null) {
                this.f1029d.setBounds(view.getLeft(), this.f1027b.getTop(), this.f1027b.getRight(), this.f1027b.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.C ? !(this.f1029d != null || this.f1030e != null) : this.f1031f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1031f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1031f);
        }
        this.f1031f = drawable;
        boolean z2 = this.C;
        boolean z8 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f1031f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? !(this.f1029d != null || this.f1030e != null) : this.f1031f == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f1030e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1030e);
        }
        this.f1030e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.D && this.f1030e != null) {
                throw null;
            }
        }
        boolean z2 = false;
        if (!this.C ? !(this.f1029d != null || this.f1030e != null) : this.f1031f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z2) {
        this.f1026a = z2;
        setDescendantFocusability(z2 ? CcaAsmHelper.ASM_VERSION : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z2 = i4 == 0;
        Drawable drawable = this.f1029d;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f1030e;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f1031f;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1029d;
        boolean z2 = this.C;
        if (drawable == drawable2 && !z2) {
            return true;
        }
        if (drawable == this.f1030e && this.D) {
            return true;
        }
        return (drawable == this.f1031f && z2) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }

    public void setTabContainer(m1 m1Var) {
    }
}
