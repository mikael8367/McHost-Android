package l;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.unity3d.services.UnityAdsConstants;
import m.q0;
import m.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public boolean C;
    public int D;
    public final int[] E;
    public final /* synthetic */ int F;
    public final /* synthetic */ View G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f26138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s0 f26139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0 f26140f;

    public a(View view) {
        this.E = new int[2];
        this.f26138d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f26135a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f26136b = tapTimeout;
        this.f26137c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        s0 s0Var = this.f26140f;
        View view = this.f26138d;
        if (s0Var != null) {
            view.removeCallbacks(s0Var);
        }
        s0 s0Var2 = this.f26139e;
        if (s0Var2 != null) {
            view.removeCallbacks(s0Var2);
        }
    }

    public final l b() {
        m.g gVar;
        switch (this.F) {
            case 0:
                b bVar = ((ActionMenuItemView) this.G).I;
                if (bVar == null || (gVar = ((m.h) bVar).f27887a.O) == null) {
                    return null;
                }
                return gVar.a();
            default:
                m.g gVar2 = ((m.i) this.G).f27900d.N;
                if (gVar2 == null) {
                    return null;
                }
                return gVar2.a();
        }
    }

    public final boolean c() {
        l lVarB;
        switch (this.F) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.G;
                i iVar = actionMenuItemView.G;
                return iVar != null && iVar.a(actionMenuItemView.D) && (lVarB = b()) != null && lVarB.d();
            default:
                ((m.i) this.G).f27900d.g();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        m.j jVar;
        boolean z8;
        l lVarB;
        q0 q0Var;
        boolean z10 = this.C;
        View view2 = this.f26138d;
        if (z10) {
            l lVarB2 = b();
            if (lVarB2 == null || !lVarB2.d() || (q0Var = (q0) lVarB2.g()) == null || !q0Var.isShown()) {
                switch (this.F) {
                    case 1:
                        jVar = ((m.i) this.G).f27900d;
                        if (jVar.P != null) {
                            jVar.e();
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        break;
                    default:
                        lVarB = b();
                        if (lVarB != null && lVarB.d()) {
                            lVarB.dismiss();
                        }
                        z8 = true;
                        break;
                }
                if (z8) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.E;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                q0Var.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = q0Var.b(motionEventObtainNoHistory, this.D);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z11 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z11) {
                    z2 = true;
                } else {
                    switch (this.F) {
                        case 1:
                            jVar = ((m.i) this.G).f27900d;
                            if (jVar.P != null) {
                                jVar.e();
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            break;
                        default:
                            lVarB = b();
                            if (lVarB != null) {
                                lVarB.dismiss();
                            }
                            z8 = true;
                            break;
                    }
                    if (z8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.D = motionEvent.getPointerId(0);
                    if (this.f26139e == null) {
                        this.f26139e = new s0(this, 0);
                    }
                    view2.postDelayed(this.f26139e, this.f26136b);
                    if (this.f26140f == null) {
                        this.f26140f = new s0(this, 1);
                    }
                    view2.postDelayed(this.f26140f, this.f26137c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.D);
                    if (iFindPointerIndex >= 0) {
                        float x3 = motionEvent.getX(iFindPointerIndex);
                        float y2 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f26135a;
                        float f11 = -f10;
                        if (x3 < f11 || y2 < f11 || x3 >= (view2.getRight() - view2.getLeft()) + f10 || y2 >= (view2.getBottom() - view2.getTop()) + f10) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z2 = c();
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
            }
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.C = z2;
        return z2 || z10;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.C = false;
        this.D = -1;
        s0 s0Var = this.f26139e;
        if (s0Var != null) {
            this.f26138d.removeCallbacks(s0Var);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.F = 0;
        this.G = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(m.i iVar, m.i iVar2) {
        this(iVar2);
        this.F = 1;
        this.G = iVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
