package g2;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import cf.nh;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f21822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f21823b;

    public a0(v vVar, x xVar) {
        this.f21822a = vVar;
        this.f21823b = xVar;
    }

    /* JADX WARN: Type inference failed for: r15v14, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, vf.d] */
    public final void a(u uVar, u uVar2) {
        if (kotlin.jvm.internal.m.a((a0) this.f21822a.f21876b.get(), this)) {
            x xVar = this.f21823b;
            boolean z2 = (a2.a0.a(xVar.f21888g.f21873b, uVar2.f21873b) && kotlin.jvm.internal.m.a(xVar.f21888g.f21874c, uVar2.f21874c)) ? false : true;
            xVar.f21888g = uVar2;
            int size = xVar.f21890i.size();
            for (int i4 = 0; i4 < size; i4++) {
                q qVar = (q) ((WeakReference) xVar.f21890i.get(i4)).get();
                if (qVar != null) {
                    qVar.f21861c = uVar2;
                }
            }
            f fVar = xVar.f21892l;
            synchronized (fVar.f21835c) {
                fVar.j = null;
                fVar.f21843l = null;
                fVar.f21842k = null;
                fVar.f21844m = e.f21827b;
                fVar.f21845n = null;
                fVar.f21846o = null;
            }
            if (kotlin.jvm.internal.m.a(uVar, uVar2)) {
                if (z2) {
                    k9.e eVar = xVar.f21883b;
                    int iE = a2.a0.e(uVar2.f21873b);
                    int iD = a2.a0.d(uVar2.f21873b);
                    a2.a0 a0Var = xVar.f21888g.f21874c;
                    int iE2 = a0Var != null ? a2.a0.e(a0Var.f52a) : -1;
                    a2.a0 a0Var2 = xVar.f21888g.f21874c;
                    ((InputMethodManager) eVar.f25507c.getValue()).updateSelection((View) eVar.f25506b, iE, iD, iE2, a0Var2 != null ? a2.a0.d(a0Var2.f52a) : -1);
                    return;
                }
                return;
            }
            if (uVar != null && (!kotlin.jvm.internal.m.a(uVar.f21872a.f79a, uVar2.f21872a.f79a) || (a2.a0.a(uVar.f21873b, uVar2.f21873b) && !kotlin.jvm.internal.m.a(uVar.f21874c, uVar2.f21874c)))) {
                k9.e eVar2 = xVar.f21883b;
                ((InputMethodManager) eVar2.f25507c.getValue()).restartInput((View) eVar2.f25506b);
                return;
            }
            int size2 = xVar.f21890i.size();
            for (int i10 = 0; i10 < size2; i10++) {
                q qVar2 = (q) ((WeakReference) xVar.f21890i.get(i10)).get();
                if (qVar2 != null) {
                    u uVar3 = xVar.f21888g;
                    k9.e eVar3 = xVar.f21883b;
                    if (qVar2.f21865g) {
                        qVar2.f21861c = uVar3;
                        if (qVar2.f21863e) {
                            ((InputMethodManager) eVar3.f25507c.getValue()).updateExtractedText((View) eVar3.f25506b, qVar2.f21862d, nh.n(uVar3));
                        }
                        a2.a0 a0Var3 = uVar3.f21874c;
                        long j = uVar3.f21873b;
                        int iE3 = a0Var3 != null ? a2.a0.e(a0Var3.f52a) : -1;
                        a2.a0 a0Var4 = uVar3.f21874c;
                        ((InputMethodManager) eVar3.f25507c.getValue()).updateSelection((View) eVar3.f25506b, a2.a0.e(j), a2.a0.d(j), iE3, a0Var4 != null ? a2.a0.d(a0Var4.f52a) : -1);
                    }
                }
            }
        }
    }
}
