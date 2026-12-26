package q2;

import af.x2;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.t0;
import cf.c1;
import cf.e1;
import cf.j3;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.UUID;
import kotlin.jvm.internal.b0;
import l0.a0;
import l0.a1;
import l0.i1;
import l0.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends t1.a {
    public kg.a E;
    public y F;
    public String G;
    public final View H;
    public final w I;
    public final WindowManager J;
    public final WindowManager.LayoutParams K;
    public x L;
    public m2.l M;
    public final a1 N;
    public final a1 O;
    public m2.j P;
    public final a0 Q;
    public final Rect R;
    public final v0.w S;
    public final a1 T;
    public boolean U;
    public final int[] V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(kg.a aVar, y yVar, String str, View view, m2.b bVar, x xVar, UUID uuid) {
        super(view.getContext());
        w vVar = Build.VERSION.SDK_INT >= 29 ? new v() : new w();
        this.E = aVar;
        this.F = yVar;
        this.G = str;
        this.H = view;
        this.I = vVar;
        Object systemService = view.getContext().getSystemService("window");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.J = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = (layoutParams.flags & (-8552473)) | 262144;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.K = layoutParams;
        this.L = xVar;
        this.M = m2.l.f28118a;
        o0 o0Var = o0.f26392e;
        this.N = l0.p.M(null, o0Var);
        this.O = l0.p.M(null, o0Var);
        this.Q = l0.p.D(new a2.a(this, 27));
        this.R = new Rect();
        this.S = new v0.w(new h(this, 2));
        setId(android.R.id.content);
        t0.l(this, t0.f(view));
        setTag(R.id.view_tree_view_model_store_owner, t0.g(view));
        j3.w(this, j3.k(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.W((float) 8));
        setOutlineProvider(new r(1));
        this.T = l0.p.M(n.f30292a, o0Var);
        this.V = new int[2];
    }

    private final kg.e getContent() {
        return (kg.e) this.T.getValue();
    }

    private final int getDisplayHeight() {
        return x2.q(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return x2.q(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q1.r getParentLayoutCoordinates() {
        return (q1.r) this.O.getValue();
    }

    private final void setClippingEnabled(boolean z2) {
        WindowManager.LayoutParams layoutParams = this.K;
        layoutParams.flags = z2 ? layoutParams.flags & (-513) : layoutParams.flags | 512;
        this.I.getClass();
        this.J.updateViewLayout(this, layoutParams);
    }

    private final void setContent(kg.e eVar) {
        this.T.setValue(eVar);
    }

    private final void setIsFocusable(boolean z2) {
        WindowManager.LayoutParams layoutParams = this.K;
        layoutParams.flags = !z2 ? layoutParams.flags | 8 : layoutParams.flags & (-9);
        this.I.getClass();
        this.J.updateViewLayout(this, layoutParams);
    }

    private final void setParentLayoutCoordinates(q1.r rVar) {
        this.O.setValue(rVar);
    }

    private final void setSecurePolicy(z zVar) {
        boolean zB = k.b(this.H);
        int iOrdinal = zVar.ordinal();
        if (iOrdinal != 0) {
            zB = true;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                zB = false;
            }
        }
        WindowManager.LayoutParams layoutParams = this.K;
        layoutParams.flags = zB ? layoutParams.flags | 8192 : layoutParams.flags & (-8193);
        this.I.getClass();
        this.J.updateViewLayout(this, layoutParams);
    }

    @Override // t1.a
    public final void a(int i4, l0.o oVar) throws Throwable {
        oVar.X(-857613600);
        getContent().invoke(oVar, 0);
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.s(this, i4, 10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4) {
            this.F.getClass();
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                kg.a aVar = this.E;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // t1.a
    public final void e(boolean z2, int i4, int i10, int i11, int i12) {
        super.e(z2, i4, i10, i11, i12);
        this.F.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.K;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.I.getClass();
        this.J.updateViewLayout(this, layoutParams);
    }

    @Override // t1.a
    public final void f(int i4, int i10) {
        this.F.getClass();
        super.f(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.K;
    }

    public final m2.l getParentLayoutDirection() {
        return this.M;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final m2.k m345getPopupContentSizebOM6tXw() {
        return (m2.k) this.N.getValue();
    }

    public final x getPositionProvider() {
        return this.L;
    }

    @Override // t1.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.U;
    }

    public final String getTestTag() {
        return this.G;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void i(l0.r rVar, kg.e eVar) {
        setParentCompositionContext(rVar);
        setContent(eVar);
        this.U = true;
    }

    public final void j(kg.a aVar, y yVar, String str, m2.l lVar) {
        int i4;
        this.E = aVar;
        yVar.getClass();
        this.F = yVar;
        this.G = str;
        setIsFocusable(yVar.f30307a);
        setSecurePolicy(z.f30310a);
        setClippingEnabled(yVar.f30309c);
        int iOrdinal = lVar.ordinal();
        if (iOrdinal != 0) {
            i4 = 1;
            if (iOrdinal != 1) {
                throw new bb.m(false);
            }
        } else {
            i4 = 0;
        }
        super.setLayoutDirection(i4);
    }

    public final void k() {
        q1.r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null) {
            return;
        }
        long jL = parentLayoutCoordinates.l();
        long jD = parentLayoutCoordinates.d(c1.c.f2936b);
        long jA = c1.a(x2.q(c1.c.d(jD)), x2.q(c1.c.e(jD)));
        int i4 = m2.i.f28111c;
        int i10 = (int) (jA >> 32);
        int i11 = (int) (jA & 4294967295L);
        m2.j jVar = new m2.j(i10, i11, ((int) (jL >> 32)) + i10, ((int) (jL & 4294967295L)) + i11);
        if (jVar.equals(this.P)) {
            return;
        }
        this.P = jVar;
        m();
    }

    public final void l(q1.r rVar) {
        setParentLayoutCoordinates(rVar);
        k();
    }

    public final void m() {
        m2.k kVarM345getPopupContentSizebOM6tXw;
        m2.j jVar = this.P;
        if (jVar == null || (kVarM345getPopupContentSizebOM6tXw = m345getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = kVarM345getPopupContentSizebOM6tXw.f28117a;
        w wVar = this.I;
        wVar.getClass();
        View view = this.H;
        Rect rect = this.R;
        view.getWindowVisibleDisplayFrame(rect);
        long jA = e1.a(rect.right - rect.left, rect.bottom - rect.top);
        b0 b0Var = new b0();
        b0Var.f26124a = m2.i.f28110b;
        this.S.c(this, c.C, new t(b0Var, this, jVar, jA, j));
        long j10 = b0Var.f26124a;
        WindowManager.LayoutParams layoutParams = this.K;
        layoutParams.x = (int) (j10 >> 32);
        layoutParams.y = (int) (j10 & 4294967295L);
        if (this.F.f30308b) {
            wVar.a(this, (int) (jA >> 32), (int) (jA & 4294967295L));
        }
        this.J.updateViewLayout(this, layoutParams);
    }

    @Override // t1.a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S.d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v0.w wVar = this.S;
        s5.l lVar = wVar.f33990g;
        if (lVar != null) {
            lVar.a();
        }
        wVar.b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.F.getClass();
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || motionEvent.getX() >= getWidth() || motionEvent.getY() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || motionEvent.getY() >= getHeight())) {
            kg.a aVar = this.E;
            if (aVar != null) {
                aVar.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            kg.a aVar2 = this.E;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return true;
    }

    public final void setParentLayoutDirection(m2.l lVar) {
        this.M = lVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m346setPopupContentSizefhxjrPA(m2.k kVar) {
        this.N.setValue(kVar);
    }

    public final void setPositionProvider(x xVar) {
        this.L = xVar;
    }

    public final void setTestTag(String str) {
        this.G = str;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public t1.a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
    }
}
