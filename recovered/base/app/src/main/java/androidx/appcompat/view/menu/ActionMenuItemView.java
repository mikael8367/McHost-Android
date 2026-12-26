package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import l.a;
import l.b;
import l.i;
import l.j;
import l.q;
import m.a2;
import m.c0;
import m.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends c0 implements q, View.OnClickListener, k {
    public l.k D;
    public CharSequence E;
    public Drawable F;
    public i G;
    public a H;
    public b I;
    public boolean J;
    public boolean K;
    public final int L;
    public int M;
    public final int N;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.J = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f23513c, 0, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.N = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.M = -1;
        setSaveEnabled(false);
    }

    @Override // m.k
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // l.q
    public final void b(l.k kVar) {
        this.D = kVar;
        setIcon(kVar.getIcon());
        setTitle(kVar.getTitleCondensed());
        setId(kVar.f26180a);
        setVisibility(kVar.isVisible() ? 0 : 8);
        setEnabled(kVar.isEnabled());
        if (kVar.hasSubMenu() && this.H == null) {
            this.H = new a(this);
        }
    }

    @Override // m.k
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.D.getIcon() == null;
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (i4 < 480) {
            return (i4 >= 640 && i10 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // l.q
    public l.k getItemData() {
        return this.D;
    }

    public final void h() {
        boolean z2 = true;
        boolean z8 = !TextUtils.isEmpty(this.E);
        if (this.F != null && ((this.D.f26203y & 4) != 4 || (!this.J && !this.K))) {
            z2 = false;
        }
        boolean z10 = z8 & z2;
        setText(z10 ? this.E : null);
        CharSequence charSequence = this.D.f26195q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z10 ? null : this.D.f26184e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.D.f26196r;
        if (TextUtils.isEmpty(charSequence2)) {
            a2.a(this, z10 ? null : this.D.f26184e);
        } else {
            a2.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i iVar = this.G;
        if (iVar != null) {
            iVar.a(this.D);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.J = g();
        h();
    }

    @Override // m.c0, android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i10) {
        int i11;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i11 = this.M) >= 0) {
            super.setPadding(i11, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i4, i10);
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int measuredWidth = getMeasuredWidth();
        int i12 = this.L;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i12) : i12;
        if (mode != 1073741824 && i12 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i10);
        }
        if (!zIsEmpty || this.F == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.F.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.D.hasSubMenu() && (aVar = this.H) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z2) {
        if (this.K != z2) {
            this.K = z2;
            l.k kVar = this.D;
            if (kVar != null) {
                j jVar = kVar.f26192n;
                jVar.f26169k = true;
                jVar.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.F = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i4 = this.N;
            if (intrinsicWidth > i4) {
                intrinsicHeight = (int) (intrinsicHeight * (i4 / intrinsicWidth));
                intrinsicWidth = i4;
            }
            if (intrinsicHeight > i4) {
                intrinsicWidth = (int) (intrinsicWidth * (i4 / intrinsicHeight));
            } else {
                i4 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i4);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(i iVar) {
        this.G = iVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i4, int i10, int i11, int i12) {
        this.M = i4;
        super.setPadding(i4, i10, i11, i12);
    }

    public void setPopupCallback(b bVar) {
        this.I = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.E = charSequence;
        h();
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }
}
