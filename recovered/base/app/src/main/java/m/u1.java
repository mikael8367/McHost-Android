package m;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 implements l.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l.j f27985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.k f27986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f27987c;

    public u1(Toolbar toolbar) {
        this.f27987c = toolbar;
    }

    @Override // l.p
    public final boolean b(l.k kVar) {
        Toolbar toolbar = this.f27987c;
        toolbar.c();
        ViewParent parent = toolbar.D.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.D);
            }
            toolbar.addView(toolbar.D);
        }
        View view = kVar.f26204z;
        if (view == null) {
            view = null;
        }
        toolbar.E = view;
        this.f27986b = kVar;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.E);
            }
            v1 v1VarG = Toolbar.g();
            v1VarG.f27989a = (toolbar.J & 112) | 8388611;
            v1VarG.f27990b = 2;
            toolbar.E.setLayoutParams(v1VarG);
            toolbar.addView(toolbar.E);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((v1) childAt.getLayoutParams()).f27990b != 2 && childAt != toolbar.f1057a) {
                toolbar.removeViewAt(childCount);
                toolbar.f1064d0.add(childAt);
            }
        }
        toolbar.requestLayout();
        kVar.B = true;
        kVar.f26192n.o(false);
        toolbar.s();
        return true;
    }

    @Override // l.p
    public final boolean c() {
        return false;
    }

    @Override // l.p
    public final void f() {
        if (this.f27986b != null) {
            l.j jVar = this.f27985a;
            if (jVar != null) {
                int size = jVar.f26165f.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (this.f27985a.getItem(i4) == this.f27986b) {
                        return;
                    }
                }
            }
            k(this.f27986b);
        }
    }

    @Override // l.p
    public final void i(Context context, l.j jVar) {
        l.k kVar;
        l.j jVar2 = this.f27985a;
        if (jVar2 != null && (kVar = this.f27986b) != null) {
            jVar2.d(kVar);
        }
        this.f27985a = jVar;
    }

    @Override // l.p
    public final boolean j(l.t tVar) {
        return false;
    }

    @Override // l.p
    public final boolean k(l.k kVar) {
        Toolbar toolbar = this.f27987c;
        toolbar.removeView(toolbar.E);
        toolbar.removeView(toolbar.D);
        toolbar.E = null;
        ArrayList arrayList = toolbar.f1064d0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f27986b = null;
        toolbar.requestLayout();
        kVar.B = false;
        kVar.f26192n.o(false);
        toolbar.s();
        return true;
    }

    @Override // l.p
    public final void a(l.j jVar, boolean z2) {
    }
}
