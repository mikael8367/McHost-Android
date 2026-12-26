package e3;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import x.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x.h0 f20568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f20569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f20570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f20571d;

    public k0(x.h0 h0Var) {
        super(h0Var.f35169b);
        this.f20571d = new HashMap();
        this.f20568a = h0Var;
    }

    public final n0 a(WindowInsetsAnimation windowInsetsAnimation) {
        n0 n0Var = (n0) this.f20571d.get(windowInsetsAnimation);
        if (n0Var == null) {
            n0Var = new n0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                n0Var.f20579a = new l0(windowInsetsAnimation);
            }
            this.f20571d.put(windowInsetsAnimation, n0Var);
        }
        return n0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f20568a.a(a(windowInsetsAnimation));
        this.f20571d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        x.h0 h0Var = this.f20568a;
        h0Var.f35171d = true;
        h0Var.f35172e = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f20570c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f20570c = arrayList2;
            this.f20569b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationI = p.i(list.get(size));
            n0 n0VarA = a(windowInsetsAnimationI);
            n0VarA.f20579a.c(windowInsetsAnimationI.getFraction());
            this.f20570c.add(n0VarA);
        }
        z0 z0VarC = z0.c(null, windowInsets);
        i1 i1Var = this.f20568a.f35170c;
        i1.a(i1Var, z0VarC);
        if (i1Var.f35201s) {
            z0VarC = z0.f20618b;
        }
        return z0VarC.b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        x2.c cVarC = x2.c.c(bounds.getLowerBound());
        x2.c cVarC2 = x2.c.c(bounds.getUpperBound());
        this.f20568a.f35171d = false;
        p.m();
        return p.g(cVarC.d(), cVarC2.d());
    }
}
