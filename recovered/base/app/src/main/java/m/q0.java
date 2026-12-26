package m;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.fatfrog.mchost.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 extends ListView {
    public o0 C;
    public boolean D;
    public final boolean E;
    public boolean F;
    public h3.d G;
    public androidx.lifecycle.a0 H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f27958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27963f;

    public q0(Context context, boolean z2) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f27958a = new Rect();
        this.f27959b = 0;
        this.f27960c = 0;
        this.f27961d = 0;
        this.f27962e = 0;
        this.E = z2;
        setCacheColorHint(0);
    }

    public final int a(int i4, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i11 = 0;
        View view = null;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i4, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i10) {
                return i10;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0162  */
    /* JADX WARN: Code duplicated, block: B:86:0x0167  */
    /* JADX WARN: Code duplicated, block: B:88:0x016b  */
    /* JADX WARN: Code duplicated, block: B:90:0x017d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x0185  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i4) {
        boolean z2;
        boolean zA;
        View childAt;
        View childAt2;
        h3.d dVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z2 = true;
            } else if (actionMasked != 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || z8) {
                this.F = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f27963f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z2) {
                if (this.G == null) {
                    this.G = new h3.d(this);
                }
                h3.d dVar2 = this.G;
                boolean z10 = dVar2.L;
                dVar2.L = true;
                dVar2.onTouch(this, motionEvent);
            } else {
                dVar = this.G;
                if (dVar != null) {
                    if (dVar.L) {
                        dVar.d();
                    }
                    dVar.L = false;
                }
            }
            return z2;
        }
        z2 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i4);
        if (iFindPointerIndex < 0) {
            z2 = false;
        } else {
            int x3 = (int) motionEvent.getX(iFindPointerIndex);
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x3, y2);
            if (iPointToPosition == -1) {
                z8 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x3;
                float f11 = y2;
                this.F = true;
                int i10 = Build.VERSION.SDK_INT;
                l0.a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i11 = this.f27963f;
                if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f27963f = iPointToPosition;
                l0.a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z11 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z11) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f27958a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f27959b;
                rect.top -= this.f27960c;
                rect.right += this.f27961d;
                rect.bottom += this.f27962e;
                if (i10 >= 33) {
                    zA = n0.a(this);
                } else {
                    Field field = p0.f27953a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z12 = !zA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        n0.b(this, z12);
                    } else {
                        Field field2 = p0.f27953a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z12));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z11) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f10, f11);
                }
                o0 o0Var = this.C;
                if (o0Var != null) {
                    o0Var.f27943b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z2 = true;
                z8 = false;
            }
        }
        if (z2) {
            this.F = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f27963f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.F = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f27963f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z2) {
            if (this.G == null) {
                this.G = new h3.d(this);
            }
            h3.d dVar3 = this.G;
            boolean z13 = dVar3.L;
            dVar3.L = true;
            dVar3.onTouch(this, motionEvent);
        } else {
            dVar = this.G;
            if (dVar != null) {
                if (dVar.L) {
                    dVar.d();
                }
                dVar.L = false;
            }
        }
        return z2;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f27958a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.H != null) {
            return;
        }
        super.drawableStateChanged();
        o0 o0Var = this.C;
        if (o0Var != null) {
            o0Var.f27943b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.F && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.E || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.E || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.E || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.E && this.D) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.H = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i4 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.H == null) {
            androidx.lifecycle.a0 a0Var = new androidx.lifecycle.a0(this, 14);
            this.H = a0Var;
            post(a0Var);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i4 < 30 || !m0.f27934d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        m0.f27931a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        m0.f27932b.invoke(this, Integer.valueOf(iPointToPosition));
                        m0.f27933c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.F && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f27963f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        androidx.lifecycle.a0 a0Var = this.H;
        if (a0Var != null) {
            q0 q0Var = (q0) a0Var.f1419b;
            q0Var.H = null;
            q0Var.removeCallbacks(a0Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z2) {
        this.D = z2;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        o0 o0Var = null;
        if (drawable != null) {
            o0 o0Var2 = new o0();
            Drawable drawable2 = o0Var2.f27942a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            o0Var2.f27942a = drawable;
            drawable.setCallback(o0Var2);
            o0Var2.f27943b = true;
            o0Var = o0Var2;
        }
        this.C = o0Var;
        super.setSelector(o0Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f27959b = rect.left;
        this.f27960c = rect.top;
        this.f27961d = rect.right;
        this.f27962e = rect.bottom;
    }
}
