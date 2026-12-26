package p2;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import q1.h0;
import q1.i0;
import q1.j0;
import q1.o;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f29581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.a f29582b;

    public d(n nVar, androidx.compose.ui.node.a aVar) {
        this.f29581a = nVar;
        this.f29582b = aVar;
    }

    @Override // q1.h0
    public final int a(o oVar, List list, int i4) {
        n nVar = this.f29581a;
        ViewGroup.LayoutParams layoutParams = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams);
        nVar.measure(h.k(nVar, 0, i4, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return nVar.getMeasuredHeight();
    }

    @Override // q1.h0
    public final int b(o oVar, List list, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        n nVar = this.f29581a;
        ViewGroup.LayoutParams layoutParams = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams);
        nVar.measure(iMakeMeasureSpec, h.k(nVar, 0, i4, layoutParams.height));
        return nVar.getMeasuredWidth();
    }

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        n nVar = this.f29581a;
        int childCount = nVar.getChildCount();
        u uVar = u.f35061a;
        if (childCount == 0) {
            return j0Var.E(m2.a.j(j), m2.a.i(j), uVar, b.f29574c);
        }
        if (m2.a.j(j) != 0) {
            nVar.getChildAt(0).setMinimumWidth(m2.a.j(j));
        }
        if (m2.a.i(j) != 0) {
            nVar.getChildAt(0).setMinimumHeight(m2.a.i(j));
        }
        int iJ = m2.a.j(j);
        int iH = m2.a.h(j);
        ViewGroup.LayoutParams layoutParams = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams);
        int iK = h.k(nVar, iJ, iH, layoutParams.width);
        int i4 = m2.a.i(j);
        int iG = m2.a.g(j);
        ViewGroup.LayoutParams layoutParams2 = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams2);
        nVar.measure(iK, h.k(nVar, i4, iG, layoutParams2.height));
        return j0Var.E(nVar.getMeasuredWidth(), nVar.getMeasuredHeight(), uVar, new c(nVar, this.f29582b, 1));
    }

    @Override // q1.h0
    public final int d(o oVar, List list, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        n nVar = this.f29581a;
        ViewGroup.LayoutParams layoutParams = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams);
        nVar.measure(iMakeMeasureSpec, h.k(nVar, 0, i4, layoutParams.height));
        return nVar.getMeasuredWidth();
    }

    @Override // q1.h0
    public final int e(o oVar, List list, int i4) {
        n nVar = this.f29581a;
        ViewGroup.LayoutParams layoutParams = nVar.getLayoutParams();
        kotlin.jvm.internal.m.c(layoutParams);
        nVar.measure(h.k(nVar, 0, i4, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return nVar.getMeasuredHeight();
    }
}
