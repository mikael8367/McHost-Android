package p2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.t0;
import androidx.lifecycle.v;
import cf.j3;
import cf.l3;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.q3;
import f0.r0;
import java.util.Arrays;
import java.util.LinkedHashMap;
import l0.r;
import lf.j5;
import lf.p3;
import n1.u;
import s1.b1;
import s1.c1;
import s1.d1;
import t1.f0;
import t1.s;
import t1.s2;
import ug.e0;
import v0.w;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends ViewGroup implements e3.k, l0.i, c1 {
    public kg.a C;
    public o D;
    public kg.c E;
    public m2.b F;
    public kg.c G;
    public v H;
    public f5.h I;
    public final g J;
    public final g K;
    public kg.c L;
    public final int[] M;
    public int N;
    public int O;
    public final q3 P;
    public boolean Q;
    public final androidx.compose.ui.node.a R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1.d f29593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f29594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b1 f29595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.a f29596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kg.a f29598f;

    public h(Context context, r rVar, int i4, m1.d dVar, View view, b1 b1Var) {
        super(context);
        this.f29593a = dVar;
        this.f29594b = view;
        this.f29595c = b1Var;
        if (rVar != null) {
            LinkedHashMap linkedHashMap = s2.f32707a;
            setTag(R.id.androidx_compose_ui_view_composition_context, rVar);
        }
        int i10 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        this.f29596d = f.f29589d;
        this.f29598f = f.f29588c;
        this.C = f.f29587b;
        x0.l lVar = x0.l.f35300a;
        this.D = lVar;
        this.F = new m2.c(1.0f, 1.0f);
        n nVar = (n) this;
        this.J = new g(nVar, 1);
        this.K = new g(nVar, i10);
        int i11 = 2;
        this.M = new int[2];
        this.N = Integer.MIN_VALUE;
        this.O = Integer.MIN_VALUE;
        this.P = new q3(5, (byte) 0);
        androidx.compose.ui.node.a aVar = new androidx.compose.ui.node.a(3);
        aVar.F = nVar;
        o oVarA = y1.l.a(androidx.compose.ui.input.nestedscroll.a.a(lVar, j.f29599a, dVar), true, b.f29575d);
        u uVar = new u();
        uVar.f28344a = new n1.v(nVar, 0);
        j5 j5Var = new j5();
        j5 j5Var2 = uVar.f28345b;
        if (j5Var2 != null) {
            j5Var2.f27084b = null;
        }
        uVar.f28345b = j5Var;
        j5Var.f27084b = uVar;
        setOnRequestDisallowInterceptTouchEvent$ui_release(j5Var);
        o oVarD = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(oVarA.j(uVar), new b1.e(7, nVar, aVar, nVar)), new c(nVar, aVar, i11));
        aVar.W(this.D.j(oVarD));
        this.E = new p3(9, aVar, oVarD);
        aVar.T(this.F);
        this.G = new b0.d(aVar, 15);
        aVar.Y = new c(nVar, aVar, i10);
        aVar.Z = new n1.v(nVar, 1);
        aVar.V(new d(nVar, aVar));
        this.R = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d1 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((s) this.f29595c).getSnapshotObserver();
        }
        throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
    }

    public static final int k(n nVar, int i4, int i10, int i11) {
        if (i11 >= 0 || i4 == i10) {
            return View.MeasureSpec.makeMeasureSpec(l3.n(i11, i4, i10), 1073741824);
        }
        if (i11 != -2 || i10 == Integer.MAX_VALUE) {
            return (i11 != -1 || i10 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    @Override // e3.j
    public final void a(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13) {
        if (this.f29594b.isNestedScrollingEnabled()) {
            float f10 = i4;
            float f11 = -1;
            long jA = d9.a.a(f10 * f11, i10 * f11);
            long jA2 = d9.a.a(i11 * f11, i12 * f11);
            int i14 = i13 == 0 ? 1 : 2;
            m1.g gVarD = this.f29593a.d();
            if (gVarD != null) {
                gVarD.c0(i14, jA, jA2);
            } else {
                int i15 = c1.c.f2939e;
            }
        }
    }

    @Override // l0.i
    public final void b() {
        this.C.invoke();
    }

    @Override // l0.i
    public final void c() {
        this.f29598f.invoke();
        removeAllViewsInLayout();
    }

    @Override // e3.j
    public final void d(int i4, int i10, int i11, int[] iArr) {
        if (this.f29594b.isNestedScrollingEnabled()) {
            float f10 = -1;
            long jA = d9.a.a(i4 * f10, i10 * f10);
            int i12 = i11 == 0 ? 1 : 2;
            m1.g gVarD = this.f29593a.d();
            long jK = gVarD != null ? gVarD.K(i12, jA) : c1.c.f2936b;
            iArr[0] = f0.o(c1.c.d(jK));
            iArr[1] = f0.o(c1.c.e(jK));
        }
    }

    @Override // e3.j
    public final boolean e(View view, View view2, int i4, int i10) {
        return ((i4 & 2) == 0 && (i4 & 1) == 0) ? false : true;
    }

    @Override // e3.j
    public final void f(View view, View view2, int i4, int i10) {
        q3 q3Var = this.P;
        if (i10 == 1) {
            q3Var.f11888c = i4;
        } else {
            q3Var.f11887b = i4;
        }
    }

    @Override // e3.j
    public final void g(View view, int i4) {
        q3 q3Var = this.P;
        if (i4 == 1) {
            q3Var.f11888c = 0;
        } else {
            q3Var.f11887b = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.M;
        getLocationInWindow(iArr);
        int i4 = iArr[0];
        region.op(i4, iArr[1], getWidth() + i4, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final m2.b getDensity() {
        return this.F;
    }

    public final View getInteropView() {
        return this.f29594b;
    }

    public final androidx.compose.ui.node.a getLayoutNode() {
        return this.R;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f29594b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final v getLifecycleOwner() {
        return this.H;
    }

    public final o getModifier() {
        return this.D;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        q3 q3Var = this.P;
        return q3Var.f11888c | q3Var.f11887b;
    }

    public final kg.c getOnDensityChanged$ui_release() {
        return this.G;
    }

    public final kg.c getOnModifierChanged$ui_release() {
        return this.E;
    }

    public final kg.c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.L;
    }

    public final kg.a getRelease() {
        return this.C;
    }

    public final kg.a getReset() {
        return this.f29598f;
    }

    public final f5.h getSavedStateRegistryOwner() {
        return this.I;
    }

    public final kg.a getUpdate() {
        return this.f29596d;
    }

    public final View getView() {
        return this.f29594b;
    }

    @Override // e3.k
    public final void h(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13, int[] iArr) {
        if (this.f29594b.isNestedScrollingEnabled()) {
            float f10 = i4;
            float f11 = -1;
            long jA = d9.a.a(f10 * f11, i10 * f11);
            long jA2 = d9.a.a(i11 * f11, i12 * f11);
            int i14 = i13 == 0 ? 1 : 2;
            m1.g gVarD = this.f29593a.d();
            long jC0 = gVarD != null ? gVarD.c0(i14, jA, jA2) : c1.c.f2936b;
            iArr[0] = f0.o(c1.c.d(jC0));
            iArr[1] = f0.o(c1.c.e(jC0));
        }
    }

    @Override // l0.i
    public final void i() {
        View view = this.f29594b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f29598f.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.Q) {
            this.R.x();
            return null;
        }
        this.f29594b.postOnAnimation(new a(0, this.K));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f29594b.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.Q) {
            this.R.x();
        } else {
            this.f29594b.postOnAnimation(new a(0, this.K));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[Catch: all -> 0x0099, LOOP:1: B:12:0x0035->B:23:0x007b, LOOP_END, TryCatch #0 {all -> 0x0099, blocks: (B:4:0x000e, B:6:0x0016, B:24:0x0080, B:29:0x008b, B:34:0x009b, B:31:0x0090, B:9:0x0029, B:12:0x0035, B:14:0x004a, B:16:0x0056, B:18:0x0060, B:20:0x0070, B:23:0x007b, B:35:0x009f), top: B:40:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0080 A[EDGE_INSN: B:47:0x0080->B:24:0x0080 BREAK  A[LOOP:1: B:12:0x0035->B:23:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i4;
        super.onDetachedFromWindow();
        w wVar = getSnapshotObserver().f31798a;
        synchronized (wVar.f33989f) {
            try {
                n0.f fVar = wVar.f33989f;
                int i10 = fVar.f28283c;
                int i11 = 0;
                int i12 = 0;
                while (i11 < i10) {
                    v0.v vVar = (v0.v) fVar.f28281a[i11];
                    q.o oVar = (q.o) vVar.f33978f.g(this);
                    if (oVar == null) {
                        i4 = i11;
                    } else {
                        Object[] objArr = oVar.f30098b;
                        int[] iArr = oVar.f30099c;
                        long[] jArr = oVar.f30097a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i13 = 0;
                            while (true) {
                                long j = jArr[i13];
                                i4 = i11;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i13 != length) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i11 = i4;
                                    }
                                } else {
                                    int i14 = 8;
                                    int i15 = 8 - ((~(i13 - length)) >>> 31);
                                    int i16 = 0;
                                    while (i16 < i15) {
                                        if ((j & 255) < 128) {
                                            int i17 = (i13 << 3) + i16;
                                            Object obj = objArr[i17];
                                            int i18 = iArr[i17];
                                            vVar.d(this, obj);
                                        }
                                        j >>= i14;
                                        i16++;
                                        i14 = i14;
                                    }
                                    if (i15 != i14) {
                                        break;
                                    }
                                    if (i13 != length) {
                                        break;
                                    }
                                    i13++;
                                    i11 = i4;
                                }
                            }
                        } else {
                            i4 = i11;
                        }
                    }
                    if (!(vVar.f33978f.f30107e != 0)) {
                        i12++;
                    } else if (i12 > 0) {
                        Object[] objArr2 = fVar.f28281a;
                        objArr2[i4 - i12] = objArr2[i4];
                    }
                    i11 = i4 + 1;
                }
                int i19 = i10 - i12;
                Arrays.fill(fVar.f28281a, i19, i10, (Object) null);
                fVar.f28283c = i19;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        this.f29594b.layout(0, 0, i11 - i4, i12 - i10);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        View view = this.f29594b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i4), View.MeasureSpec.getSize(i10));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i4, i10);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.N = i4;
        this.O = i10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z2) {
        if (!this.f29594b.isNestedScrollingEnabled()) {
            return false;
        }
        e0.D(this.f29593a.c(), null, null, new e(z2, this, j3.a(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        if (!this.f29594b.isNestedScrollingEnabled()) {
            return false;
        }
        e0.D(this.f29593a.c(), null, null, new r0(this, j3.a(f10 * (-1.0f), f11 * (-1.0f)), null, 4), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
    }

    @Override // s1.c1
    public final boolean p() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        kg.c cVar = this.L;
        if (cVar != null) {
            cVar.invoke(Boolean.valueOf(z2));
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public final void setDensity(m2.b bVar) {
        if (bVar != this.F) {
            this.F = bVar;
            kg.c cVar = this.G;
            if (cVar != null) {
                cVar.invoke(bVar);
            }
        }
    }

    public final void setLifecycleOwner(v vVar) {
        if (vVar != this.H) {
            this.H = vVar;
            t0.l(this, vVar);
        }
    }

    public final void setModifier(o oVar) {
        if (oVar != this.D) {
            this.D = oVar;
            kg.c cVar = this.E;
            if (cVar != null) {
                cVar.invoke(oVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(kg.c cVar) {
        this.G = cVar;
    }

    public final void setOnModifierChanged$ui_release(kg.c cVar) {
        this.E = cVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(kg.c cVar) {
        this.L = cVar;
    }

    public final void setRelease(kg.a aVar) {
        this.C = aVar;
    }

    public final void setReset(kg.a aVar) {
        this.f29598f = aVar;
    }

    public final void setSavedStateRegistryOwner(f5.h hVar) {
        if (hVar != this.I) {
            this.I = hVar;
            j3.w(this, hVar);
        }
    }

    public final void setUpdate(kg.a aVar) {
        this.f29596d = aVar;
        this.f29597e = true;
        this.J.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
