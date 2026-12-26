package t1;

import af.x2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import cf.hj;
import cf.j3;
import cf.l3;
import cf.pc;
import cf.pj;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends ViewGroup implements s1.b1, s1.g1, androidx.lifecycle.e {
    public static Class R0;
    public static Method S0;
    public int A0;
    public final l0.a1 B0;
    public final h1 C;
    public final j1.b C0;
    public final m2 D;
    public final k1.c D0;
    public final xc.c E;
    public final r1.d E0;
    public final androidx.compose.ui.node.a F;
    public final o0 F0;
    public final s G;
    public MotionEvent G0;
    public final y1.o H;
    public long H0;
    public final e0 I;
    public final j7 I0;
    public final y0.f J;
    public final n0.f J0;
    public final ArrayList K;
    public final androidx.lifecycle.a0 K0;
    public ArrayList L;
    public final androidx.lifecycle.h0 L0;
    public boolean M;
    public boolean M0;
    public final n1.d N;
    public final r N0;
    public final com.google.android.gms.common.api.internal.j O;
    public final v0 O0;
    public kg.c P;
    public boolean P0;
    public final y0.a Q;
    public final q Q0;
    public boolean R;
    public final h S;
    public final g T;
    public final s1.d1 U;
    public boolean V;
    public t0 W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f32676a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i1 f32677a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32678b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public m2.a f32679b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32680c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f32681c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1.h0 f32682d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final s1.r0 f32683d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m2.d f32684e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final s0 f32685e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b1.f f32686f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f32687f0;
    public final int[] g0;
    public final float[] h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final float[] f32688i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float[] f32689j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f32690k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f32691l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f32692m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f32693n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final l0.a1 f32694o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final l0.a0 f32695p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public kg.c f32696q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final i f32697r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final j f32698s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final k f32699t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final g2.x f32700u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final g2.v f32701v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final AtomicReference f32702w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final d1 f32703x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final k1 f32704y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final l0.a1 f32705z0;

    /* JADX WARN: Type inference failed for: r6v3, types: [t1.i] */
    /* JADX WARN: Type inference failed for: r6v4, types: [t1.j] */
    /* JADX WARN: Type inference failed for: r6v5, types: [t1.k] */
    public s(Context context, ag.h hVar) {
        super(context);
        this.f32676a = hVar;
        this.f32678b = c1.c.f2938d;
        this.f32680c = true;
        this.f32682d = new s1.h0();
        this.f32684e = androidx.room.p0.a(context);
        EmptySemanticsElement emptySemanticsElement = EmptySemanticsElement.f1225a;
        this.f32686f = new b1.f(new p(this, 0));
        h1 h1Var = new h1();
        this.C = h1Var;
        this.D = new m2();
        x0.o oVarA = androidx.compose.ui.input.key.a.a(x0.l.f35300a, new p(this, 1));
        x0.o oVarA2 = androidx.compose.ui.input.rotary.a.a();
        this.E = new xc.c(6);
        androidx.compose.ui.node.a aVar = new androidx.compose.ui.node.a(3);
        aVar.V(q1.t0.f30218b);
        aVar.T(getDensity());
        aVar.W(emptySemanticsElement.j(oVarA2).j(((b1.f) getFocusOwner()).f1821d).j(oVarA).j(h1Var.f32586c));
        this.F = aVar;
        this.G = this;
        this.H = new y1.o(getRoot());
        e0 e0Var = new e0(this);
        this.I = e0Var;
        this.J = new y0.f();
        this.K = new ArrayList();
        this.N = new n1.d();
        androidx.compose.ui.node.a root = getRoot();
        com.google.android.gms.common.api.internal.j jVar = new com.google.android.gms.common.api.internal.j();
        jVar.f6008b = root;
        jVar.f6009c = new j7((s1.u) root.S.f6747c);
        jVar.f6010d = new xc.c(29);
        jVar.f6011e = new s1.s();
        this.O = jVar;
        this.P = o.f32623b;
        this.Q = new y0.a(this, getAutofillTree());
        this.S = new h(context);
        this.T = new g(context);
        this.U = new s1.d1(new p(this, 2));
        this.f32683d0 = new s1.r0(getRoot());
        this.f32685e0 = new s0(ViewConfiguration.get(context));
        this.f32687f0 = cf.c1.a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.g0 = new int[]{0, 0};
        float[] fArrA = d1.c0.a();
        this.h0 = fArrA;
        this.f32688i0 = d1.c0.a();
        this.f32689j0 = d1.c0.a();
        this.f32690k0 = -1L;
        this.f32692m0 = c1.c.f2937c;
        this.f32693n0 = true;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f32694o0 = l0.p.M(null, o0Var);
        this.f32695p0 = l0.p.D(new r(this, 1));
        this.f32697r0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: t1.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f32587a.A();
            }
        };
        this.f32698s0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: t1.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f32590a.A();
            }
        };
        this.f32699t0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: t1.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                this.f32595a.D0.f25417a.setValue(new k1.a(z2 ? 1 : 2));
            }
        };
        g2.x xVar = new g2.x(getView(), this);
        this.f32700u0 = xVar;
        this.f32701v0 = new g2.v(xVar);
        this.f32702w0 = new AtomicReference(null);
        this.f32703x0 = new d1(getTextInputService());
        this.f32704y0 = new k1();
        this.f32705z0 = l0.p.M(cf.v.o(context), l0.o0.f26391d);
        Configuration configuration = context.getResources().getConfiguration();
        int i4 = Build.VERSION.SDK_INT;
        this.A0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        m2.l lVar = m2.l.f28118a;
        if (layoutDirection != 0 && layoutDirection == 1) {
            lVar = m2.l.f28119b;
        }
        this.B0 = l0.p.M(lVar, o0Var);
        this.C0 = new j1.b(this);
        this.D0 = new k1.c(isInTouchMode() ? 1 : 2);
        this.E0 = new r1.d(this);
        this.F0 = new o0(this);
        this.I0 = new j7(28);
        this.J0 = new n0.f(new kg.a[16]);
        this.K0 = new androidx.lifecycle.a0(this, 20);
        this.L0 = new androidx.lifecycle.h0(this, 18);
        this.N0 = new r(this, 0);
        this.O0 = i4 >= 29 ? new x0() : new w0(fArrA);
        setWillNotDraw(false);
        setFocusable(true);
        k0.f32596a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        e3.e0.d(this, e0Var);
        setOnDragListener(h1Var);
        getRoot().a(this);
        if (i4 >= 29) {
            g0.f32572a.a(this);
        }
        this.Q0 = new q(this);
    }

    public static final void a(s sVar, int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        Integer num;
        e0 e0Var = sVar.I;
        if (kotlin.jvm.internal.m.a(str, e0Var.f32555c0)) {
            Integer num2 = (Integer) e0Var.f32553a0.get(Integer.valueOf(i4));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.m.a(str, e0Var.f32557d0) || (num = (Integer) e0Var.f32554b0.get(Integer.valueOf(i4))) == null) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
    }

    public static void c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt instanceof s) {
                ((s) childAt).r();
            } else if (childAt instanceof ViewGroup) {
                c((ViewGroup) childAt);
            }
        }
    }

    public static long d(int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Integer.MAX_VALUE);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    public static View e(View view, int i4) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (kotlin.jvm.internal.m.a(declaredMethod.invoke(view, null), Integer.valueOf(i4))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View viewE = e(viewGroup.getChildAt(i10), i4);
                    if (viewE != null) {
                        return viewE;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m get_viewTreeOwners() {
        return (m) this.f32694o0.getValue();
    }

    public static void h(androidx.compose.ui.node.a aVar) {
        aVar.y();
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                h((androidx.compose.ui.node.a) objArr[i10]);
                i10++;
            } while (i10 < i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean j(MotionEvent motionEvent) {
        boolean z2;
        float x3 = motionEvent.getX();
        if (Float.isInfinite(x3) || Float.isNaN(x3)) {
            z2 = true;
        } else {
            float y2 = motionEvent.getY();
            if (Float.isInfinite(y2) || Float.isNaN(y2)) {
                z2 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z2 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (!z2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i4 = 1; i4 < pointerCount; i4++) {
                float x6 = motionEvent.getX(i4);
                if (Float.isInfinite(x6) || Float.isNaN(x6)) {
                    z2 = true;
                } else {
                    float y10 = motionEvent.getY(i4);
                    if (Float.isInfinite(y10) || Float.isNaN(y10) || (Build.VERSION.SDK_INT >= 29 && !p1.f32636a.a(motionEvent, i4))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        return z2;
    }

    private void setFontFamilyResolver(f2.h hVar) {
        this.f32705z0.setValue(hVar);
    }

    private void setLayoutDirection(m2.l lVar) {
        this.B0.setValue(lVar);
    }

    private final void set_viewTreeOwners(m mVar) {
        this.f32694o0.setValue(mVar);
    }

    public final void A() {
        int[] iArr = this.g0;
        getLocationOnScreen(iArr);
        long j = this.f32687f0;
        int i4 = m2.i.f28111c;
        int i10 = (int) (j >> 32);
        int i11 = (int) (j & 4294967295L);
        boolean z2 = false;
        int i12 = iArr[0];
        if (i10 != i12 || i11 != iArr[1]) {
            this.f32687f0 = cf.c1.a(i12, iArr[1]);
            if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
                getRoot().T.f31872o.n0();
                z2 = true;
            }
        }
        this.f32683d0.a(z2);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        y0.a aVar = this.Q;
        if (aVar != null) {
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                y0.d dVar = y0.d.f36384a;
                if (dVar.d(autofillValue)) {
                    y0.f fVar = aVar.f36381b;
                    dVar.i(autofillValue).toString();
                    if (fVar.f36386a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (dVar.b(autofillValue)) {
                        throw new vf.f("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (dVar.c(autofillValue)) {
                        throw new vf.f("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (dVar.e(autofillValue)) {
                        throw new vf.f("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i4) {
        return this.I.h(i4, this.f32678b, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i4) {
        return this.I.h(i4, this.f32678b, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        if (!isAttachedToWindow()) {
            h(getRoot());
        }
        o(true);
        synchronized (v0.m.f33947b) {
            n0.b bVar = ((v0.b) v0.m.f33954i.get()).f33904h;
            z2 = bVar != null && bVar.e();
        }
        if (z2) {
            v0.m.a();
        }
        this.M = true;
        xc.c cVar = this.E;
        d1.d dVar = (d1.d) cVar.f35910b;
        Canvas canvas2 = dVar.f19295a;
        dVar.f19295a = canvas;
        getRoot().h(dVar);
        ((d1.d) cVar.f35910b).f19295a = canvas2;
        if (!this.K.isEmpty()) {
            int size = this.K.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((s1.a1) this.K.get(i4)).i();
            }
        }
        if (g2.P) {
            int iSave = canvas.save();
            canvas.clipRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.K.clear();
        this.M = false;
        ArrayList arrayList = this.L;
        if (arrayList != null) {
            this.K.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        p1.a aVar;
        int size;
        c10 c10Var;
        x0.n nVarF;
        c10 c10Var2;
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            if (j(motionEvent) || !isAttachedToWindow()) {
                return super.dispatchGenericMotionEvent(motionEvent);
            }
            return (g(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        viewConfiguration.getScaledVerticalScrollFactor();
        getContext();
        viewConfiguration.getScaledHorizontalScrollFactor();
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        b1.o oVarV = l3.v(((b1.f) getFocusOwner()).f1818a);
        if (oVarV != null) {
            x0.n nVar = oVarV.f35301a;
            if (!nVar.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar2 = nVar.f35305e;
            androidx.compose.ui.node.a aVarA = s1.f.A(oVarV);
            loop0: while (true) {
                if (aVarA == null) {
                    nVarF = null;
                    break;
                }
                if ((((x0.n) aVarA.S.f6750f).f35304d & 16384) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f35303c & 16384) != 0) {
                            n0.f fVar = null;
                            nVarF = nVar2;
                            while (nVarF != null) {
                                if (nVarF instanceof p1.a) {
                                    break loop0;
                                }
                                if ((nVarF.f35303c & 16384) != 0 && (nVarF instanceof s1.n)) {
                                    int i4 = 0;
                                    for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                        if ((nVar3.f35303c & 16384) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarF = nVar3;
                                            } else {
                                                if (fVar == null) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF != null) {
                                                    fVar.b(nVarF);
                                                    nVarF = null;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarF = s1.f.f(fVar);
                            }
                        }
                        nVar2 = nVar2.f35305e;
                    }
                }
                aVarA = aVarA.r();
                nVar2 = (aVarA == null || (c10Var2 = aVarA.S) == null) ? null : (s1.i1) c10Var2.f6749e;
            }
            aVar = (p1.a) nVarF;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            p1.a aVar2 = aVar;
            x0.n nVar4 = aVar2.f35301a;
            if (!nVar4.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar5 = nVar4.f35305e;
            androidx.compose.ui.node.a aVarA2 = s1.f.A(aVar);
            ArrayList arrayList = null;
            while (aVarA2 != null) {
                if ((((x0.n) aVarA2.S.f6750f).f35304d & 16384) != 0) {
                    while (nVar5 != null) {
                        if ((nVar5.f35303c & 16384) != 0) {
                            x0.n nVarF2 = nVar5;
                            n0.f fVar2 = null;
                            while (nVarF2 != null) {
                                if (nVarF2 instanceof p1.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVarF2);
                                } else if ((nVarF2.f35303c & 16384) != 0 && (nVarF2 instanceof s1.n)) {
                                    int i10 = 0;
                                    for (x0.n nVar6 = ((s1.n) nVarF2).K; nVar6 != null; nVar6 = nVar6.f35306f) {
                                        if ((nVar6.f35303c & 16384) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                nVarF2 = nVar6;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF2 != null) {
                                                    fVar2.b(nVarF2);
                                                    nVarF2 = null;
                                                }
                                                fVar2.b(nVar6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                nVarF2 = s1.f.f(fVar2);
                            }
                        }
                        nVar5 = nVar5.f35305e;
                    }
                }
                aVarA2 = aVarA2.r();
                nVar5 = (aVarA2 == null || (c10Var = aVarA2.S) == null) ? null : (s1.i1) c10Var.f6749e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i11 = size - 1;
                    ((p1.a) arrayList.get(size)).getClass();
                    if (i11 < 0) {
                        break;
                    }
                    size = i11;
                }
            }
            x0.n nVarF3 = aVar2.f35301a;
            n0.f fVar3 = null;
            while (nVarF3 != null) {
                if (nVarF3 instanceof p1.a) {
                } else if ((nVarF3.f35303c & 16384) != 0 && (nVarF3 instanceof s1.n)) {
                    int i12 = 0;
                    for (x0.n nVar7 = ((s1.n) nVarF3).K; nVar7 != null; nVar7 = nVar7.f35306f) {
                        if ((nVar7.f35303c & 16384) != 0) {
                            i12++;
                            if (i12 == 1) {
                                nVarF3 = nVar7;
                            } else {
                                if (fVar3 == null) {
                                    fVar3 = new n0.f(new x0.n[16]);
                                }
                                if (nVarF3 != null) {
                                    fVar3.b(nVarF3);
                                    nVarF3 = null;
                                }
                                fVar3.b(nVar7);
                            }
                        }
                    }
                    if (i12 == 1) {
                    }
                }
                nVarF3 = s1.f.f(fVar3);
            }
            x0.n nVarF4 = aVar2.f35301a;
            n0.f fVar4 = null;
            while (nVarF4 != null) {
                if (nVarF4 instanceof p1.a) {
                } else if ((nVarF4.f35303c & 16384) != 0 && (nVarF4 instanceof s1.n)) {
                    int i13 = 0;
                    for (x0.n nVar8 = ((s1.n) nVarF4).K; nVar8 != null; nVar8 = nVar8.f35306f) {
                        if ((nVar8.f35303c & 16384) != 0) {
                            i13++;
                            if (i13 == 1) {
                                nVarF4 = nVar8;
                            } else {
                                if (fVar4 == null) {
                                    fVar4 = new n0.f(new x0.n[16]);
                                }
                                if (nVarF4 != null) {
                                    fVar4.b(nVarF4);
                                    nVarF4 = null;
                                }
                                fVar4.b(nVar8);
                            }
                        }
                    }
                    if (i13 == 1) {
                    }
                }
                nVarF4 = s1.f.f(fVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    o oVar = ((p1.a) arrayList.get(i14)).J;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x013e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iB;
        c10 c10Var;
        boolean z2;
        boolean z8 = this.M0;
        androidx.lifecycle.h0 h0Var = this.L0;
        if (z8) {
            removeCallbacks(h0Var);
            h0Var.run();
        }
        if (!j(motionEvent) && isAttachedToWindow()) {
            e0 e0Var = this.I;
            s sVar = e0Var.f32556d;
            AccessibilityManager accessibilityManager = e0Var.C;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x3 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    sVar.o(true);
                    s1.s sVar2 = new s1.s();
                    androidx.compose.ui.node.a root = sVar.getRoot();
                    long jA = d9.a.a(x3, y2);
                    c10 c10Var2 = root.S;
                    ((s1.w0) c10Var2.f6748d).H0(s1.w0.f31928b0, ((s1.w0) c10Var2.f6748d).B0(jA), sVar2, true, true);
                    x0.n nVar = (x0.n) wf.m.u0(sVar2);
                    androidx.compose.ui.node.a aVarA = nVar != null ? s1.f.A(nVar) : null;
                    if (aVarA == null || (c10Var = aVarA.S) == null || !c10Var.e(8)) {
                        iB = Integer.MIN_VALUE;
                    } else {
                        y1.n nVarB = pc.b(aVarA, false);
                        s1.w0 w0VarC = nVarB.c();
                        if (w0VarC != null ? w0VarC.K0() : false) {
                            z2 = false;
                        } else {
                            if (nVarB.f36429d.f36422a.containsKey(y1.q.f36451m)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        if (z2 && sVar.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(aVarA) == null) {
                            iB = e0Var.B(aVarA.f1212b);
                        } else {
                            iB = Integer.MIN_VALUE;
                        }
                    }
                    sVar.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i4 = e0Var.f32558e;
                    if (i4 != iB) {
                        e0Var.f32558e = iB;
                        e0.H(e0Var, iB, 128, null, 12);
                        e0.H(e0Var, i4, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i10 = e0Var.f32558e;
                    if (i10 == Integer.MIN_VALUE) {
                        sVar.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i10 != Integer.MIN_VALUE) {
                        e0Var.f32558e = Integer.MIN_VALUE;
                        e0.H(e0Var, Integer.MIN_VALUE, 128, null, 12);
                        e0.H(e0Var, i10, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && l(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.G0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.G0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.M0 = true;
                        post(h0Var);
                        return false;
                    }
                } else if ((g(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (m(motionEvent)) {
                if ((g(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x04f7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:279:0x05c9 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v12, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v13, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v14, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v103 */
    /* JADX WARN: Type inference failed for: r7v104 */
    /* JADX WARN: Type inference failed for: r7v105 */
    /* JADX WARN: Type inference failed for: r7v106 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        x0.n nVar;
        int size;
        c10 c10Var;
        ?? F;
        c10 c10Var2;
        long j;
        long j10;
        int iB;
        long[] jArr;
        if (!isFocused()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int metaState = keyEvent.getMetaState();
        this.D.getClass();
        m2.f32611b.setValue(new n1.w(metaState));
        b1.f fVar = (b1.f) getFocusOwner();
        fVar.getClass();
        long jE = pj.e(keyEvent.getKeyCode());
        int iM = androidx.datastore.preferences.protobuf.l1.m(keyEvent);
        int i4 = 1;
        int i10 = -862048943;
        if (iM != 2) {
            if (iM == 1) {
                q.n nVar2 = fVar.f1823f;
                if (nVar2 != null && nVar2.a(jE)) {
                    q.n nVar3 = fVar.f1823f;
                    if (nVar3 != null) {
                        int iHashCode = Long.hashCode(jE) * (-862048943);
                        int i11 = iHashCode ^ (iHashCode << 16);
                        int i12 = i11 & 127;
                        int i13 = nVar3.f30094c;
                        int i14 = (i11 >>> 7) & i13;
                        int i15 = 0;
                        loop20: while (true) {
                            long[] jArr2 = nVar3.f30092a;
                            int i16 = i14 >> 3;
                            int i17 = (i14 & 7) << 3;
                            long j11 = jE;
                            long j12 = (((-i17) >> 63) & (jArr2[i16 + 1] << (64 - i17))) | (jArr2[i16] >>> i17);
                            long j13 = (((long) i12) * 72340172838076673L) ^ j12;
                            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i14) & i13;
                                if (nVar3.f30093b[iNumberOfTrailingZeros] == j11) {
                                    break loop20;
                                }
                            }
                            if ((j12 & ((~j12) << 6) & (-9187201950435737472L)) != 0) {
                                iNumberOfTrailingZeros = -1;
                                break;
                            }
                            i15 += 8;
                            i14 = (i14 + i15) & i13;
                            jE = j11;
                        }
                        if (iNumberOfTrailingZeros >= 0) {
                            nVar3.f30095d--;
                            long[] jArr3 = nVar3.f30092a;
                            int i18 = nVar3.f30094c;
                            int i19 = iNumberOfTrailingZeros >> 3;
                            int i20 = (iNumberOfTrailingZeros & 7) << 3;
                            long j15 = (jArr3[i19] & (~(255 << i20))) | (254 << i20);
                            jArr3[i19] = j15;
                            jArr3[(((iNumberOfTrailingZeros - 7) & i18) + (i18 & 7)) >> 3] = j15;
                        }
                    }
                }
            }
            if (super.dispatchKeyEvent(keyEvent)) {
                return true;
            }
            return false;
        }
        q.n nVar4 = fVar.f1823f;
        if (nVar4 == null) {
            nVar4 = new q.n(3);
            fVar.f1823f = nVar4;
        }
        q.n nVar5 = nVar4;
        int iHashCode2 = Long.hashCode(jE) * (-862048943);
        int i21 = iHashCode2 ^ (iHashCode2 << 16);
        int i22 = i21 >>> 7;
        int i23 = i21 & 127;
        int i24 = nVar5.f30094c;
        int i25 = i22 & i24;
        int i26 = 0;
        loop0: while (true) {
            long[] jArr4 = nVar5.f30092a;
            int i27 = i25 >> 3;
            int i28 = (i25 & 7) << 3;
            int i29 = i10;
            long j16 = (jArr4[i27] >>> i28) | ((jArr4[i27 + i4] << (64 - i28)) & ((-i28) >> 63));
            long j17 = i23;
            int i30 = i4;
            long j18 = j16 ^ (j17 * 72340172838076673L);
            long j19 = (j18 - 72340172838076673L) & (~j18) & (-9187201950435737472L);
            while (j19 != 0) {
                iB = (i25 + (Long.numberOfTrailingZeros(j19) >> 3)) & i24;
                int i31 = i30;
                if (nVar5.f30093b[iB] == jE) {
                    break loop0;
                }
                j19 &= j19 - 1;
                i30 = i31;
            }
            int i32 = i30;
            if ((((~j16) << 6) & j16 & (-9187201950435737472L)) != 0) {
                int iB2 = nVar5.b(i22);
                if (nVar5.f30096e != 0 || ((nVar5.f30092a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    j = j17;
                    j10 = 128;
                    iB = iB2;
                } else {
                    int i33 = nVar5.f30094c;
                    if (i33 > 8) {
                        j10 = 128;
                        if (Long.compareUnsigned(((long) nVar5.f30095d) * 32, ((long) i33) * 25) <= 0) {
                            long[] jArr5 = nVar5.f30092a;
                            int i34 = nVar5.f30094c;
                            long[] jArr6 = nVar5.f30093b;
                            int i35 = (i34 + 7) >> 3;
                            int i36 = 0;
                            while (i36 < i35) {
                                int i37 = i35;
                                int i38 = i36;
                                long j20 = jArr5[i36] & (-9187201950435737472L);
                                jArr5[i38] = (-72340172838076674L) & ((~j20) + (j20 >>> 7));
                                i36 = i38 + 1;
                                i35 = i37;
                                j17 = j17;
                            }
                            j = j17;
                            int iK = wf.l.K(jArr5);
                            int i39 = iK - 1;
                            long j21 = 72057594037927935L;
                            jArr5[i39] = (jArr5[i39] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[iK] = jArr5[0];
                            int i40 = 0;
                            while (i40 != i34) {
                                int i41 = i40 >> 3;
                                int i42 = (i40 & 7) << 3;
                                long j22 = (jArr5[i41] >> i42) & 255;
                                if (j22 != 128 && j22 == 254) {
                                    int iHashCode3 = Long.hashCode(jArr6[i40]) * i29;
                                    int i43 = iHashCode3 ^ (iHashCode3 << 16);
                                    int i44 = i43 >>> 7;
                                    int iB3 = nVar5.b(i44);
                                    int i45 = i44 & i34;
                                    long j23 = j21;
                                    if (((iB3 - i45) & i34) / 8 == ((i40 - i45) & i34) / 8) {
                                        jArr = jArr6;
                                        jArr5[i41] = ((~(255 << i42)) & jArr5[i41]) | (((long) (i43 & 127)) << i42);
                                        jArr5[jArr5.length - 1] = (jArr5[0] & j23) | Long.MIN_VALUE;
                                    } else {
                                        jArr = jArr6;
                                        int i46 = iB3 >> 3;
                                        long j24 = jArr5[i46];
                                        int i47 = (iB3 & 7) << 3;
                                        if (((j24 >> i47) & 255) == 128) {
                                            jArr5[i46] = ((~(255 << i47)) & j24) | (((long) (i43 & 127)) << i47);
                                            jArr5[i41] = (jArr5[i41] & (~(255 << i42))) | (128 << i42);
                                            jArr[iB3] = jArr[i40];
                                            jArr[i40] = 0;
                                        } else {
                                            jArr5[i46] = (((long) (i43 & 127)) << i47) | ((~(255 << i47)) & j24);
                                            long j25 = jArr[iB3];
                                            jArr[iB3] = jArr[i40];
                                            jArr[i40] = j25;
                                            i40--;
                                        }
                                        jArr5[jArr5.length - 1] = (jArr5[0] & j23) | Long.MIN_VALUE;
                                    }
                                    i40++;
                                    i34 = i34;
                                    j21 = j23;
                                    jArr6 = jArr;
                                } else {
                                    i40++;
                                }
                            }
                            nVar5.f30096e = q.s.a(nVar5.f30094c) - nVar5.f30095d;
                        }
                        iB = nVar5.b(i22);
                    } else {
                        j10 = 128;
                    }
                    j = j17;
                    int iB4 = q.s.b(nVar5.f30094c);
                    long[] jArr7 = nVar5.f30092a;
                    long[] jArr8 = nVar5.f30093b;
                    int i48 = nVar5.f30094c;
                    nVar5.c(iB4);
                    long[] jArr9 = nVar5.f30092a;
                    long[] jArr10 = nVar5.f30093b;
                    int i49 = nVar5.f30094c;
                    int i50 = 0;
                    while (i50 < i48) {
                        if (((jArr7[i50 >> 3] >> ((i50 & 7) << 3)) & 255) < j10) {
                            long j26 = jArr8[i50];
                            int iHashCode4 = Long.hashCode(j26) * i29;
                            int i51 = iHashCode4 ^ (iHashCode4 << 16);
                            int iB5 = nVar5.b(i51 >>> 7);
                            int i52 = iB5 >> 3;
                            int i53 = (iB5 & 7) << 3;
                            long j27 = (jArr9[i52] & (~(255 << i53))) | (((long) (i51 & 127)) << i53);
                            jArr9[i52] = j27;
                            jArr9[(((iB5 - 7) & i49) + (i49 & 7)) >> 3] = j27;
                            jArr10[iB5] = j26;
                        }
                        i50++;
                        jArr7 = jArr7;
                        jArr8 = jArr8;
                    }
                    iB = nVar5.b(i22);
                }
                nVar5.f30095d++;
                int i54 = nVar5.f30096e;
                long[] jArr11 = nVar5.f30092a;
                int i55 = iB >> 3;
                long j28 = jArr11[i55];
                int i56 = (iB & 7) << 3;
                nVar5.f30096e = i54 - (((j28 >> i56) & 255) == j10 ? i32 : 0);
                int i57 = nVar5.f30094c;
                long j29 = (j28 & (~(255 << i56))) | (j << i56);
                jArr11[i55] = j29;
                jArr11[(((iB - 7) & i57) + (i57 & 7)) >> 3] = j29;
                break;
            }
            i26 += 8;
            i25 = (i25 + i26) & i24;
            i4 = i32;
            i10 = i29;
        }
        nVar5.f30093b[iB] = jE;
        b1.o oVarV = l3.v(fVar.f1818a);
        if (oVarV == null) {
            throw new IllegalStateException("Event can't be processed because we do not have an active focus target.");
        }
        x0.n nVar6 = oVarV.f35301a;
        if (!nVar6.I) {
            throw new IllegalStateException("visitLocalDescendants called on an unattached node");
        }
        if ((nVar6.f35304d & 9216) != 0) {
            nVar = null;
            for (x0.n nVar7 = nVar6.f35306f; nVar7 != null; nVar7 = nVar7.f35306f) {
                int i58 = nVar7.f35303c;
                if ((i58 & 9216) != 0) {
                    if ((i58 & 1024) != 0) {
                        break;
                    }
                    nVar = nVar7;
                }
            }
        } else {
            nVar = null;
        }
        if (nVar == null) {
            x0.n nVar8 = oVarV.f35301a;
            if (!nVar8.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar9 = nVar8.f35305e;
            androidx.compose.ui.node.a aVarA = s1.f.A(oVarV);
            loop3: while (true) {
                if (aVarA == null) {
                    F = 0;
                    break;
                }
                if ((((x0.n) aVarA.S.f6750f).f35304d & 8192) != 0) {
                    while (nVar9 != null) {
                        if ((nVar9.f35303c & 8192) != 0) {
                            F = nVar9;
                            ?? fVar2 = 0;
                            while (F != 0) {
                                if (F instanceof l1.c) {
                                    break loop3;
                                }
                                if ((F.f35303c & 8192) != 0 && (F instanceof s1.n)) {
                                    x0.n nVar10 = ((s1.n) F).K;
                                    int i59 = 0;
                                    F = F;
                                    fVar2 = fVar2;
                                    while (nVar10 != null) {
                                        if ((nVar10.f35303c & 8192) != 0) {
                                            i59++;
                                            fVar2 = fVar2;
                                            if (i59 == 1) {
                                                F = nVar10;
                                            } else {
                                                if (fVar2 == 0) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (F != 0) {
                                                    fVar2.b(F);
                                                    F = 0;
                                                }
                                                fVar2.b(nVar10);
                                            }
                                        }
                                        nVar10 = nVar10.f35306f;
                                        F = F;
                                        fVar2 = fVar2;
                                    }
                                    if (i59 == 1) {
                                    }
                                }
                                F = s1.f.f(fVar2);
                            }
                        }
                        nVar9 = nVar9.f35305e;
                    }
                }
                aVarA = aVarA.r();
                nVar9 = (aVarA == null || (c10Var2 = aVarA.S) == null) ? null : (s1.i1) c10Var2.f6749e;
            }
            s1.m mVar = (l1.c) F;
            nVar = mVar != null ? ((x0.n) mVar).f35301a : null;
        }
        if (nVar != null) {
            x0.n nVar11 = nVar.f35301a;
            if (!nVar11.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar12 = nVar11.f35305e;
            androidx.compose.ui.node.a aVarA2 = s1.f.A(nVar);
            ArrayList arrayList = null;
            while (aVarA2 != null) {
                if ((((x0.n) aVarA2.S.f6750f).f35304d & 8192) != 0) {
                    while (nVar12 != null) {
                        if ((nVar12.f35303c & 8192) != 0) {
                            x0.n nVarF = nVar12;
                            n0.f fVar3 = null;
                            while (nVarF != null) {
                                if (nVarF instanceof l1.c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVarF);
                                } else if ((nVarF.f35303c & 8192) != 0 && (nVarF instanceof s1.n)) {
                                    int i60 = 0;
                                    for (x0.n nVar13 = ((s1.n) nVarF).K; nVar13 != null; nVar13 = nVar13.f35306f) {
                                        if ((nVar13.f35303c & 8192) != 0) {
                                            i60++;
                                            if (i60 == 1) {
                                                nVarF = nVar13;
                                            } else {
                                                if (fVar3 == null) {
                                                    fVar3 = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF != null) {
                                                    fVar3.b(nVarF);
                                                    nVarF = null;
                                                }
                                                fVar3.b(nVar13);
                                            }
                                        }
                                    }
                                    if (i60 == 1) {
                                    }
                                }
                                nVarF = s1.f.f(fVar3);
                            }
                        }
                        nVar12 = nVar12.f35305e;
                    }
                }
                aVarA2 = aVarA2.r();
                nVar12 = (aVarA2 == null || (c10Var = aVarA2.S) == null) ? null : (s1.i1) c10Var.f6749e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i61 = size - 1;
                    if (((l1.c) arrayList.get(size)).k(keyEvent)) {
                        return true;
                    }
                    if (i61 < 0) {
                        break;
                    }
                    size = i61;
                }
            }
            ?? F2 = nVar.f35301a;
            ?? fVar4 = 0;
            while (F2 != 0) {
                if (F2 instanceof l1.c) {
                    if (((l1.c) F2).k(keyEvent)) {
                        return true;
                    }
                } else if ((F2.f35303c & 8192) != 0 && (F2 instanceof s1.n)) {
                    x0.n nVar14 = ((s1.n) F2).K;
                    int i62 = 0;
                    F2 = F2;
                    fVar4 = fVar4;
                    while (nVar14 != null) {
                        if ((nVar14.f35303c & 8192) != 0) {
                            i62++;
                            fVar4 = fVar4;
                            if (i62 == 1) {
                                F2 = nVar14;
                            } else {
                                if (fVar4 == 0) {
                                    fVar4 = new n0.f(new x0.n[16]);
                                }
                                if (F2 != 0) {
                                    fVar4.b(F2);
                                    F2 = 0;
                                }
                                fVar4.b(nVar14);
                            }
                        }
                        nVar14 = nVar14.f35306f;
                        F2 = F2;
                        fVar4 = fVar4;
                    }
                    if (i62 == 1) {
                    }
                }
                F2 = s1.f.f(fVar4);
            }
            ?? F3 = nVar.f35301a;
            ?? fVar5 = 0;
            while (F3 != 0) {
                if (F3 instanceof l1.c) {
                    if (((l1.c) F3).B(keyEvent)) {
                        return true;
                    }
                } else if ((F3.f35303c & 8192) != 0 && (F3 instanceof s1.n)) {
                    x0.n nVar15 = ((s1.n) F3).K;
                    int i63 = 0;
                    F3 = F3;
                    fVar5 = fVar5;
                    while (nVar15 != null) {
                        if ((nVar15.f35303c & 8192) != 0) {
                            i63++;
                            fVar5 = fVar5;
                            if (i63 == 1) {
                                F3 = nVar15;
                            } else {
                                if (fVar5 == 0) {
                                    fVar5 = new n0.f(new x0.n[16]);
                                }
                                if (F3 != 0) {
                                    fVar5.b(F3);
                                    F3 = 0;
                                }
                                fVar5.b(nVar15);
                            }
                        }
                        nVar15 = nVar15.f35306f;
                        F3 = F3;
                        fVar5 = fVar5;
                    }
                    if (i63 == 1) {
                    }
                }
                F3 = s1.f.f(fVar5);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i64 = 0; i64 < size2; i64++) {
                    if (((l1.c) arrayList.get(i64)).B(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        b1.o oVarV;
        c10 c10Var;
        if (isFocused() && (oVarV = l3.v(((b1.f) getFocusOwner()).f1818a)) != null) {
            x0.n nVar = oVarV.f35301a;
            if (!nVar.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar2 = nVar.f35305e;
            androidx.compose.ui.node.a aVarA = s1.f.A(oVarV);
            while (aVarA != null) {
                if ((((x0.n) aVarA.S.f6750f).f35304d & 131072) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f35303c & 131072) != 0) {
                            x0.n nVarF = nVar2;
                            n0.f fVar = null;
                            while (nVarF != null) {
                                if ((nVarF.f35303c & 131072) != 0 && (nVarF instanceof s1.n)) {
                                    int i4 = 0;
                                    for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                        if ((nVar3.f35303c & 131072) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nVarF = nVar3;
                                            } else {
                                                if (fVar == null) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF != null) {
                                                    fVar.b(nVarF);
                                                    nVarF = null;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nVarF = s1.f.f(fVar);
                            }
                        }
                        nVar2 = nVar2.f35305e;
                    }
                }
                aVarA = aVarA.r();
                nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.M0) {
            androidx.lifecycle.h0 h0Var = this.L0;
            removeCallbacks(h0Var);
            MotionEvent motionEvent2 = this.G0;
            kotlin.jvm.internal.m.c(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.M0 = false;
            } else {
                h0Var.run();
            }
        }
        if (!j(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m(motionEvent))) {
            int iG = g(motionEvent);
            if ((iG & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iG & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void f(androidx.compose.ui.node.a aVar, boolean z2) {
        this.f32683d0.d(aVar, z2);
    }

    public final View findViewByAccessibilityIdTraversal(int i4) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return e(this, i4);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i4));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    public final int g(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f32688i0;
        removeCallbacks(this.K0);
        try {
            this.f32690k0 = AnimationUtils.currentAnimationTimeMillis();
            this.O0.a(this, fArr);
            f0.s(fArr, this.f32689j0);
            long jB = d1.c0.b(fArr, d9.a.a(motionEvent.getX(), motionEvent.getY()));
            this.f32692m0 = d9.a.a(motionEvent.getRawX() - c1.c.d(jB), motionEvent.getRawY() - c1.c.e(jB));
            boolean z2 = true;
            this.f32691l0 = true;
            o(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.G0;
                boolean z8 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            this.O.f();
                        } else if (motionEvent2.getActionMasked() != 10 && z8) {
                            z(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                if (motionEvent.getToolType(0) != 3) {
                    z2 = false;
                }
                if (!z8 && z2 && actionMasked2 != 3 && actionMasked2 != 9 && l(motionEvent)) {
                    z(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                this.G0 = MotionEvent.obtainNoHistory(motionEvent);
                int iY = y(motionEvent);
                Trace.endSection();
                this.f32691l0 = false;
                return iY;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f32691l0 = false;
            throw th3;
        }
    }

    public final t0 getAndroidViewsHandler$ui_release() {
        if (this.W == null) {
            t0 t0Var = new t0(getContext());
            this.W = t0Var;
            addView(t0Var);
        }
        t0 t0Var2 = this.W;
        kotlin.jvm.internal.m.c(t0Var2);
        return t0Var2;
    }

    public y0.b getAutofill() {
        return this.Q;
    }

    public y0.f getAutofillTree() {
        return this.J;
    }

    public final kg.c getConfigurationChangeObserver() {
        return this.P;
    }

    public ag.h getCoroutineContext() {
        return this.f32676a;
    }

    public m2.b getDensity() {
        return this.f32684e;
    }

    public z0.b getDragAndDropManager() {
        return this.C;
    }

    public b1.d getFocusOwner() {
        return this.f32686f;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        b1.o oVarV = l3.v(((b1.f) getFocusOwner()).f1818a);
        vf.r rVar = null;
        c1.d dVarW = oVarV != null ? l3.w(oVarV) : null;
        if (dVarW != null) {
            rect.left = x2.q(dVarW.f2942a);
            rect.top = x2.q(dVarW.f2943b);
            rect.right = x2.q(dVarW.f2944c);
            rect.bottom = x2.q(dVarW.f2945d);
            rVar = vf.r.f34459a;
        }
        if (rVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public f2.h getFontFamilyResolver() {
        return (f2.h) this.f32705z0.getValue();
    }

    public f2.g getFontLoader() {
        return this.f32704y0;
    }

    public j1.a getHapticFeedBack() {
        return this.C0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((j7) this.f32683d0.f31896d).E();
    }

    public k1.b getInputModeManager() {
        return this.D0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f32690k0;
    }

    @Override // android.view.View, android.view.ViewParent
    public m2.l getLayoutDirection() {
        return (m2.l) this.B0.getValue();
    }

    public long getMeasureIteration() {
        s1.r0 r0Var = this.f32683d0;
        if (r0Var.f31894b) {
            return r0Var.f31893a;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass");
    }

    public r1.d getModifierLocalManager() {
        return this.E0;
    }

    public q1.p0 getPlacementScope() {
        int i4 = q1.s0.f30217b;
        return new q1.e0(this, 1);
    }

    public n1.n getPointerIconService() {
        return this.Q0;
    }

    public androidx.compose.ui.node.a getRoot() {
        return this.F;
    }

    public s1.g1 getRootForTest() {
        return this.G;
    }

    public y1.o getSemanticsOwner() {
        return this.H;
    }

    public s1.h0 getSharedDrawScope() {
        return this.f32682d;
    }

    public boolean getShowLayoutBounds() {
        return this.V;
    }

    public s1.d1 getSnapshotObserver() {
        return this.U;
    }

    public a2 getSoftwareKeyboardController() {
        return this.f32703x0;
    }

    public g2.v getTextInputService() {
        return this.f32701v0;
    }

    public b2 getTextToolbar() {
        return this.F0;
    }

    public e2 getViewConfiguration() {
        return this.f32685e0;
    }

    public final m getViewTreeOwners() {
        return (m) this.f32695p0.getValue();
    }

    public l2 getWindowInfo() {
        return this.D;
    }

    public final void i(androidx.compose.ui.node.a aVar) {
        int i4 = 0;
        this.f32683d0.p(aVar, false);
        n0.f fVarU = aVar.u();
        int i10 = fVarU.f28283c;
        if (i10 > 0) {
            Object[] objArr = fVarU.f28281a;
            do {
                i((androidx.compose.ui.node.a) objArr[i4]);
                i4++;
            } while (i4 < i10);
        }
    }

    @Override // androidx.lifecycle.e
    public final void k(androidx.lifecycle.v vVar) {
        setShowLayoutBounds(k1.a());
    }

    public final boolean l(MotionEvent motionEvent) {
        float x3 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= x3 && x3 <= ((float) getWidth()) && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= y2 && y2 <= ((float) getHeight());
    }

    public final boolean m(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.G0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long n(long j) {
        v();
        long jB = d1.c0.b(this.f32688i0, j);
        return d9.a.a(c1.c.d(this.f32692m0) + c1.c.d(jB), c1.c.e(this.f32692m0) + c1.c.e(jB));
    }

    public final void o(boolean z2) {
        r rVar;
        s1.r0 r0Var = this.f32683d0;
        if (((j7) r0Var.f31896d).E() || ((n0.f) ((s1.v) r0Var.f31897e).f31915b).k()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z2) {
                try {
                    rVar = this.N0;
                } finally {
                    Trace.endSection();
                }
            } else {
                rVar = null;
            }
            if (r0Var.g(rVar)) {
                requestLayout();
            }
            r0Var.a(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.lifecycle.p lifecycle;
        androidx.lifecycle.v vVar;
        super.onAttachedToWindow();
        i(getRoot());
        h(getRoot());
        getSnapshotObserver().f31798a.d();
        y0.a aVar = this.Q;
        if (aVar != null) {
            y0.e.f36385a.a(aVar);
        }
        androidx.lifecycle.v vVarF = androidx.lifecycle.t0.f(this);
        f5.h hVarK = j3.k(this);
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (vVarF != null && hVarK != null && (vVarF != (vVar = viewTreeOwners.f32606a) || hVarK != vVar))) {
            if (vVarF == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (hVarK == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f32606a.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            vVarF.getLifecycle().a(this);
            m mVar = new m(vVarF, hVarK);
            set_viewTreeOwners(mVar);
            kg.c cVar = this.f32696q0;
            if (cVar != null) {
                cVar.invoke(mVar);
            }
            this.f32696q0 = null;
        }
        this.D0.f25417a.setValue(new k1.a(isInTouchMode() ? 1 : 2));
        m viewTreeOwners2 = getViewTreeOwners();
        kotlin.jvm.internal.m.c(viewTreeOwners2);
        viewTreeOwners2.f32606a.getLifecycle().a(this);
        m viewTreeOwners3 = getViewTreeOwners();
        kotlin.jvm.internal.m.c(viewTreeOwners3);
        viewTreeOwners3.f32606a.getLifecycle().a(this.I);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f32697r0);
        getViewTreeObserver().addOnScrollChangedListener(this.f32698s0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f32699t0);
        if (Build.VERSION.SDK_INT >= 31) {
            i0.f32588a.b(this, new l());
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f32702w0.get() == null) {
            return this.f32700u0.f21885d;
        }
        throw new ClassCastException();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f32684e = androidx.room.p0.a(getContext());
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 >= 31 ? configuration.fontWeightAdjustment : 0) != this.A0) {
            this.A0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(cf.v.o(getContext()));
        }
        this.P.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f32702w0.get() != null) {
            throw new ClassCastException();
        }
        g2.x xVar = this.f32700u0;
        if (!xVar.f21885d) {
            return null;
        }
        g2.m mVar = xVar.f21889h;
        g2.u uVar = xVar.f21888g;
        mVar.getClass();
        boolean z2 = mVar.f21856a;
        int i4 = z2 ? 6 : 0;
        editorInfo.imeOptions = i4;
        int i10 = mVar.f21857b;
        if (i10 == 1) {
            editorInfo.inputType = 1;
        } else if (i10 == 2) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions = Integer.MIN_VALUE | i4;
        } else if (i10 == 3) {
            editorInfo.inputType = 2;
        } else if (i10 == 4) {
            editorInfo.inputType = 3;
        } else if (i10 == 5) {
            editorInfo.inputType = 17;
        } else if (i10 == 6) {
            editorInfo.inputType = 33;
        } else if (i10 == 7) {
            editorInfo.inputType = 129;
        } else if (i10 == 8) {
            editorInfo.inputType = 18;
        } else {
            if (i10 != 9) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!z2) {
            int i11 = editorInfo.inputType;
            if ((i11 & 1) == 1) {
                editorInfo.inputType = i11 | 131072;
                editorInfo.imeOptions |= 1073741824;
            }
        }
        int i12 = editorInfo.inputType;
        if ((i12 & 1) == 1) {
            editorInfo.inputType = i12 | 32768;
        }
        long j = uVar.f21873b;
        int i13 = a2.a0.f51c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        hj.q(editorInfo, uVar.f21872a.f79a);
        editorInfo.imeOptions |= 33554432;
        if (b4.j.c()) {
            b4.j.a().h(editorInfo);
        }
        g2.u uVar2 = xVar.f21888g;
        xVar.f21889h.getClass();
        g2.q qVar = new g2.q(uVar2, new r8.i(xVar));
        xVar.f21890i.add(new WeakReference(qVar));
        return qVar;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        e0 e0Var = this.I;
        e0Var.getClass();
        b0.f32520a.b(e0Var, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.lifecycle.p lifecycle;
        androidx.lifecycle.p lifecycle2;
        super.onDetachedFromWindow();
        v0.w wVar = getSnapshotObserver().f31798a;
        s5.l lVar = wVar.f33990g;
        if (lVar != null) {
            lVar.a();
        }
        wVar.b();
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycle2 = viewTreeOwners.f32606a.getLifecycle()) != null) {
            lifecycle2.c(this);
        }
        m viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycle = viewTreeOwners2.f32606a.getLifecycle()) != null) {
            lifecycle.c(this.I);
        }
        y0.a aVar = this.Q;
        if (aVar != null) {
            y0.e.f36385a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f32697r0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f32698s0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f32699t0);
        if (Build.VERSION.SDK_INT >= 31) {
            i0.f32588a.a(this);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z2, int i4, Rect rect) {
        super.onFocusChanged(z2, i4, rect);
        Log.d("Compose Focus", "Owner FocusChanged(" + z2 + ')');
        b1.p pVar = ((b1.f) getFocusOwner()).f1820c;
        ((n0.f) pVar.f1848c).b(new b0.c(z2, this));
        boolean z8 = pVar.f1846a;
        b1.n nVar = b1.n.f1842a;
        b1.n nVar2 = b1.n.f1844c;
        if (z8) {
            if (!z2) {
                j3.f(((b1.f) getFocusOwner()).f1818a, true, true);
                return;
            }
            b1.o oVar = ((b1.f) getFocusOwner()).f1818a;
            if (oVar.A0() == nVar2) {
                oVar.D0(nVar);
                return;
            }
            return;
        }
        try {
            pVar.f1846a = true;
            if (z2) {
                b1.o oVar2 = ((b1.f) getFocusOwner()).f1818a;
                if (oVar2.A0() == nVar2) {
                    oVar2.D0(nVar);
                }
            } else {
                j3.f(((b1.f) getFocusOwner()).f1818a, true, true);
            }
        } finally {
            b1.p.b(pVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        this.f32683d0.g(this.N0);
        this.f32679b0 = null;
        A();
        if (this.W != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i11 - i4, i12 - i10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        s1.r0 r0Var = this.f32683d0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                i(getRoot());
            }
            long jD = d(i4);
            long jD2 = d(i10);
            long jA = cf.v.a((int) (jD >>> 32), (int) (jD & 4294967295L), (int) (jD2 >>> 32), (int) (4294967295L & jD2));
            m2.a aVar = this.f32679b0;
            if (aVar == null) {
                this.f32679b0 = new m2.a(jA);
                this.f32681c0 = false;
            } else if (!m2.a.b(aVar.f28095a, jA)) {
                this.f32681c0 = true;
            }
            r0Var.q(jA);
            r0Var.i();
            setMeasuredDimension(getRoot().T.f31872o.f30208a, getRoot().T.f31872o.f30209b);
            if (this.W != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().T.f31872o.f30208a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().T.f31872o.f30209b, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i4) {
        y0.a aVar;
        if (viewStructure == null || (aVar = this.Q) == null) {
            return;
        }
        y0.f fVar = aVar.f36381b;
        int size = fVar.f36386a.size();
        y0.c cVar = y0.c.f36383a;
        int iA = cVar.a(viewStructure, size);
        for (Map.Entry entry : fVar.f36386a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                y0.d dVar = y0.d.f36384a;
                AutofillId autofillIdA = dVar.a(viewStructure);
                kotlin.jvm.internal.m.c(autofillIdA);
                dVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.f36380a.getContext().getPackageName(), null, null);
                dVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        if (this.f32680c) {
            m2.l lVar = m2.l.f28118a;
            if (i4 != 0 && i4 == 1) {
                lVar = m2.l.f28119b;
            }
            setLayoutDirection(lVar);
            ((b1.f) getFocusOwner()).f1822e = lVar;
        }
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        e0 e0Var = this.I;
        e0Var.getClass();
        b0.f32520a.c(e0Var, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        boolean zA;
        this.D.f32612a.setValue(Boolean.valueOf(z2));
        this.P0 = true;
        super.onWindowFocusChanged(z2);
        if (!z2 || getShowLayoutBounds() == (zA = k1.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        h(getRoot());
    }

    public final void p(androidx.compose.ui.node.a aVar, long j) {
        s1.r0 r0Var = this.f32683d0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            r0Var.h(aVar, j);
            if (!((j7) r0Var.f31896d).E()) {
                r0Var.a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void q(s1.a1 a1Var, boolean z2) {
        ArrayList arrayList = this.K;
        if (!z2) {
            if (this.M) {
                return;
            }
            arrayList.remove(a1Var);
            ArrayList arrayList2 = this.L;
            if (arrayList2 != null) {
                arrayList2.remove(a1Var);
                return;
            }
            return;
        }
        if (!this.M) {
            arrayList.add(a1Var);
            return;
        }
        ArrayList arrayList3 = this.L;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.L = arrayList3;
        }
        arrayList3.add(a1Var);
    }

    public final void r() {
        if (this.R) {
            v0.w wVar = getSnapshotObserver().f31798a;
            synchronized (wVar.f33989f) {
                try {
                    n0.f fVar = wVar.f33989f;
                    int i4 = fVar.f28283c;
                    int i10 = 0;
                    for (int i11 = 0; i11 < i4; i11++) {
                        v0.v vVar = (v0.v) fVar.f28281a[i11];
                        vVar.e();
                        if (!(vVar.f33978f.f30107e != 0)) {
                            i10++;
                        } else if (i10 > 0) {
                            Object[] objArr = fVar.f28281a;
                            objArr[i11 - i10] = objArr[i11];
                        }
                    }
                    int i12 = i4 - i10;
                    Arrays.fill(fVar.f28281a, i12, i4, (Object) null);
                    fVar.f28283c = i12;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.R = false;
        }
        t0 t0Var = this.W;
        if (t0Var != null) {
            c(t0Var);
        }
        while (this.J0.k()) {
            int i13 = this.J0.f28283c;
            for (int i14 = 0; i14 < i13; i14++) {
                n0.f fVar2 = this.J0;
                kg.a aVar = (kg.a) fVar2.f28281a[i14];
                fVar2.o(i14, null);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            this.J0.n(0, i13);
        }
    }

    public final void s(androidx.compose.ui.node.a aVar) {
        e0 e0Var = this.I;
        e0Var.T = true;
        if (e0Var.u() || e0Var.U != null) {
            e0Var.x(aVar);
        }
    }

    public final void setConfigurationChangeObserver(kg.c cVar) {
        this.P = cVar;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.f32690k0 = j;
    }

    public final void setOnViewTreeOwnersAvailable(kg.c cVar) {
        m viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f32696q0 = cVar;
    }

    public void setShowLayoutBounds(boolean z2) {
        this.V = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(androidx.compose.ui.node.a aVar, boolean z2, boolean z8, boolean z10) {
        s1.r0 r0Var = this.f32683d0;
        if (z2) {
            if (r0Var.n(aVar, z8) && z10) {
                w(aVar);
                return;
            }
            return;
        }
        if (r0Var.p(aVar, z8) && z10) {
            w(aVar);
        }
    }

    public final void u() {
        e0 e0Var = this.I;
        e0Var.T = true;
        if ((e0Var.u() || e0Var.U != null) && !e0Var.h0) {
            e0Var.h0 = true;
            e0Var.G.post(e0Var.f32562i0);
        }
    }

    public final void v() {
        if (this.f32691l0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f32690k0) {
            this.f32690k0 = jCurrentAnimationTimeMillis;
            v0 v0Var = this.O0;
            float[] fArr = this.f32688i0;
            v0Var.a(this, fArr);
            f0.s(fArr, this.f32689j0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.g0;
            view.getLocationOnScreen(iArr);
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f32692m0 = d9.a.a(f10 - iArr[0], f11 - iArr[1]);
        }
    }

    public final void w(androidx.compose.ui.node.a aVar) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (aVar != null) {
            while (aVar != null && aVar.T.f31872o.G == 1) {
                if (!this.f32681c0) {
                    androidx.compose.ui.node.a aVarR = aVar.r();
                    if (aVarR == null) {
                        break;
                    }
                    long j = ((s1.u) aVarR.S.f6747c).f30211d;
                    if (m2.a.f(j) && m2.a.e(j)) {
                        break;
                    }
                }
                aVar = aVar.r();
            }
            if (aVar == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long x(long j) {
        v();
        return d1.c0.b(this.f32689j0, d9.a.a(c1.c.d(j) - c1.c.d(this.f32692m0), c1.c.e(j) - c1.c.e(this.f32692m0)));
    }

    public final int y(MotionEvent motionEvent) {
        Object obj;
        if (this.P0) {
            this.P0 = false;
            int metaState = motionEvent.getMetaState();
            this.D.getClass();
            m2.f32611b.setValue(new n1.w(metaState));
        }
        n1.d dVar = this.N;
        com.google.android.gms.internal.p000firebaseauthapi.f fVarA = dVar.a(motionEvent, this);
        com.google.android.gms.common.api.internal.j jVar = this.O;
        if (fVarA == null) {
            jVar.f();
            return 0;
        }
        List list = (List) fVarA.f16407c;
        int size = list.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i4 = size - 1;
            obj = list.get(size);
            if (((n1.s) obj).f28336e) {
                break;
            }
            if (i4 < 0) {
                obj = null;
                break;
            }
            size = i4;
        }
        n1.s sVar = (n1.s) obj;
        if (sVar != null) {
            this.f32678b = sVar.f28335d;
        }
        int iE = jVar.e(fVarA, this, l(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iE & 1) != 0) {
            return iE;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        dVar.f28291c.delete(pointerId);
        dVar.f28290b.delete(pointerId);
        return iE;
    }

    public final void z(MotionEvent motionEvent, int i4, long j, boolean z2) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i4 != 9 && i4 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            pointerPropertiesArr[i10] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
        }
        int i12 = 0;
        while (i12 < pointerCount) {
            int i13 = ((actionIndex < 0 || i12 < actionIndex) ? 0 : 1) + i12;
            motionEvent.getPointerProperties(i13, pointerPropertiesArr[i12]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i12];
            motionEvent.getPointerCoords(i13, pointerCoords);
            long jN = n(d9.a.a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = c1.c.d(jN);
            pointerCoords.y = c1.c.e(jN);
            i12++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i4, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z2 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        com.google.android.gms.internal.p000firebaseauthapi.f fVarA = this.N.a(motionEventObtain, this);
        kotlin.jvm.internal.m.c(fVarA);
        this.O.e(fVarA, this, true);
        motionEventObtain.recycle();
    }

    public g getAccessibilityManager() {
        return this.T;
    }

    /* JADX INFO: renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public h m348getClipboardManager() {
        return this.S;
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
