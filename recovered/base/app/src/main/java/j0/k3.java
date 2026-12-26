package j0;

import android.R;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k3 extends t1.a implements ViewTreeObserver.OnGlobalLayoutListener {
    public final i3 E;
    public final kg.a F;
    public final View G;
    public Object H;
    public final WindowManager I;
    public final WindowManager.LayoutParams J;
    public final l0.a1 K;
    public boolean L;

    public k3(i3 i3Var, kg.a aVar, View view, UUID uuid) {
        super(view.getContext());
        this.E = i3Var;
        this.F = aVar;
        this.G = view;
        setId(R.id.content);
        androidx.lifecycle.t0.l(this, androidx.lifecycle.t0.f(view));
        setTag(com.fatfrog.mchost.R.id.view_tree_view_model_store_owner, androidx.lifecycle.t0.g(view));
        cf.j3.w(this, cf.j3.k(view));
        setTag(com.fatfrog.mchost.R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        boolean z2 = false;
        setClipChildren(false);
        Object systemService = view.getContext().getSystemService("window");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.I = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388691;
        layoutParams.type = 1000;
        layoutParams.width = getContext().getResources().getDisplayMetrics().widthPixels;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(com.fatfrog.mchost.R.string.default_popup_window_title));
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.flags = (layoutParams.flags & (-163841)) | 512;
        q2.z zVar = i3Var.f24232a;
        ViewGroup.LayoutParams layoutParams2 = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
        boolean z8 = (layoutParams3 == null || (layoutParams3.flags & 8192) == 0) ? false : true;
        int iOrdinal = zVar.ordinal();
        if (iOrdinal == 0) {
            z2 = z8;
        } else if (iOrdinal == 1) {
            z2 = true;
        } else if (iOrdinal != 2) {
            throw new bb.m(false);
        }
        if (z2) {
            layoutParams.flags |= 8192;
        } else {
            layoutParams.flags &= -8193;
        }
        layoutParams.flags &= -9;
        this.J = layoutParams;
        this.K = l0.p.M(p1.f24450b, l0.o0.f26392e);
    }

    @Override // t1.a
    public final void a(int i4, l0.o oVar) throws Throwable {
        oVar.X(-463309699);
        if ((((oVar.i(this) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            ((kg.e) this.K.getValue()).invoke(oVar, 0);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.s(this, i4, 5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4) {
            this.E.getClass();
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                this.F.invoke();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // t1.a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.L;
    }

    public final void h(m2.l lVar) {
        int i4;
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

    @Override // t1.a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.H == null) {
            this.H = j3.a(this.F);
        }
        j3.b(this, this.H);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            j3.c(this, this.H);
        }
        this.H = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i4) {
    }
}
