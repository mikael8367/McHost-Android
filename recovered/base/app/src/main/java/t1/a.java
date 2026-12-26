package t1;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import cf.t5;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.v00;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {
    public boolean C;
    public boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f32505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IBinder f32506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u2 f32507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l0.r f32508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0.m f32509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32510f;

    public a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        l.e eVar = new l.e(this, 3);
        addOnAttachStateChangeListener(eVar);
        lb.a aVar = new lb.a(12);
        t5.l(this).f32815a.add(aVar);
        this.f32509e = new a0.m(3, this, eVar, aVar);
    }

    private final void setParentContext(l0.r rVar) {
        if (this.f32508d != rVar) {
            this.f32508d = rVar;
            if (rVar != null) {
                this.f32505a = null;
            }
            u2 u2Var = this.f32507c;
            if (u2Var != null) {
                u2Var.a();
                this.f32507c = null;
                if (isAttachedToWindow()) {
                    d();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f32506b != iBinder) {
            this.f32506b = iBinder;
            this.f32505a = null;
        }
    }

    public abstract void a(int i4, l0.o oVar);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i4, layoutParams);
    }

    public final void b() {
        if (this.C) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        u2 u2Var = this.f32507c;
        if (u2Var != null) {
            u2Var.a();
        }
        this.f32507c = null;
        requestLayout();
    }

    public final void d() {
        if (this.f32507c == null) {
            try {
                this.C = true;
                this.f32507c = w2.a(this, g(), new t0.a(-656146368, new d0.s(this, 14), true));
            } finally {
                this.C = false;
            }
        }
    }

    public void e(boolean z2, int i4, int i10, int i11, int i12) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i11 - i4) - getPaddingRight(), (i12 - i10) - getPaddingBottom());
        }
    }

    public void f(int i4, int i10) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i4, i10);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i4)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i10)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final l0.r g() {
        l0.m1 m1Var;
        ag.h hVar;
        l0.c1 c1Var;
        l0.r rVarB = this.f32508d;
        if (rVarB == null) {
            rVarB = s2.b(this);
            if (rVarB == null) {
                for (ViewParent parent = getParent(); rVarB == null && (parent instanceof View); parent = parent.getParent()) {
                    rVarB = s2.b((View) parent);
                }
            }
            boolean z2 = false;
            if (rVarB != null) {
                l0.r rVar = (!(rVarB instanceof l0.m1) || ((l0.j1) ((l0.m1) rVarB).f26357r.getValue()).compareTo(l0.j1.f26304b) > 0) ? rVarB : null;
                if (rVar != null) {
                    this.f32505a = new WeakReference(rVar);
                }
            } else {
                rVarB = null;
            }
            if (rVarB == null) {
                WeakReference weakReference = this.f32505a;
                if (weakReference == null || (rVarB = (l0.r) weakReference.get()) == null || ((rVarB instanceof l0.m1) && ((l0.j1) ((l0.m1) rVarB).f26357r.getValue()).compareTo(l0.j1.f26304b) <= 0)) {
                    rVarB = null;
                }
                if (rVarB == null) {
                    if (!isAttachedToWindow()) {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                    View view = this;
                    Object parent2 = getParent();
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    l0.r rVarB2 = s2.b(view);
                    if (rVarB2 == null) {
                        ((n2) o2.f32632a.get()).getClass();
                        ag.h hVar2 = ag.i.f965a;
                        vf.k kVar = q0.H;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            hVar = (ag.h) q0.H.getValue();
                        } else {
                            hVar = (ag.h) q0.I.get();
                            if (hVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        ag.h hVarPlus = hVar.plus(hVar2);
                        l0.p0 p0Var = (l0.p0) hVarPlus.get(l0.o0.f26389b);
                        if (p0Var != null) {
                            c1Var = new l0.c1(p0Var);
                            com.google.android.gms.common.api.internal.z zVar = (com.google.android.gms.common.api.internal.z) c1Var.f26243c;
                            synchronized (zVar.f6057b) {
                                zVar.f6056a = false;
                            }
                        } else {
                            c1Var = null;
                        }
                        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                        ag.h o1Var = (x0.p) hVarPlus.get(x0.b.K);
                        if (o1Var == null) {
                            o1Var = new o1();
                            c0Var.f26126a = o1Var;
                        }
                        if (c1Var != null) {
                            hVar2 = c1Var;
                        }
                        ag.h hVarPlus2 = hVarPlus.plus(hVar2).plus(o1Var);
                        m1Var = new l0.m1(hVarPlus2);
                        synchronized (m1Var.f26342b) {
                            m1Var.f26356q = true;
                        }
                        zg.d dVarB = ug.e0.b(hVarPlus2);
                        androidx.lifecycle.v vVarF = androidx.lifecycle.t0.f(view);
                        androidx.lifecycle.p lifecycle = vVarF != null ? vVarF.getLifecycle() : null;
                        if (lifecycle == null) {
                            throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view).toString());
                        }
                        view.addOnAttachStateChangeListener(new v00(view, m1Var));
                        lifecycle.a(new q2(dVarB, c1Var, m1Var, c0Var, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, m1Var);
                        ug.c1 c1Var2 = ug.c1.f33520a;
                        Handler handler = view.getHandler();
                        int i4 = vg.e.f34469a;
                        view.addOnAttachStateChangeListener(new l.e(ug.e0.D(c1Var2, new vg.d(handler, "windowRecomposer cleanup", false).f34468e, null, new qf.q0(m1Var, view, z2 ? 1 : 0, 3), 2), 4));
                    } else {
                        if (!(rVarB2 instanceof l0.m1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        m1Var = (l0.m1) rVarB2;
                    }
                    l0.m1 m1Var2 = ((l0.j1) m1Var.f26357r.getValue()).compareTo(l0.j1.f26304b) > 0 ? m1Var : null;
                    if (m1Var2 != null) {
                        this.f32505a = new WeakReference(m1Var2);
                    }
                    return m1Var;
                }
            }
        }
        return rVarB;
    }

    public final boolean getHasComposition() {
        return this.f32507c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f32510f;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.D || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        e(z2, i4, i10, i11, i12);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        d();
        f(i4, i10);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i4);
    }

    public final void setParentCompositionContext(l0.r rVar) {
        setParentContext(rVar);
    }

    public final void setShowLayoutBounds(boolean z2) {
        this.f32510f = z2;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((s) ((s1.b1) childAt)).setShowLayoutBounds(z2);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z2) {
        super.setTransitionGroup(z2);
        this.D = true;
    }

    public final void setViewCompositionStrategy(d2 d2Var) {
        a0.m mVar = this.f32509e;
        if (mVar != null) {
            mVar.invoke();
        }
        ((f0) d2Var).getClass();
        l.e eVar = new l.e(this, 3);
        addOnAttachStateChangeListener(eVar);
        lb.a aVar = new lb.a(12);
        t5.l(this).f32815a.add(aVar);
        this.f32509e = new a0.m(3, this, eVar, aVar);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        b();
        super.addView(view, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z2) {
        b();
        return super.addViewInLayout(view, i4, layoutParams, z2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i10) {
        b();
        super.addView(view, i4, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i4, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
