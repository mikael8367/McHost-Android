package androidx.lifecycle;

import android.view.View;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f1460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f1461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i1 f1462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i1 f1463e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1464a;

    static {
        int i4 = 1;
        f1460b = new i1(i4, 0);
        f1461c = new i1(i4, 1);
        f1462d = new i1(i4, 2);
        f1463e = new i1(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(int i4, int i10) {
        super(i4);
        this.f1464a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f1464a) {
            case 0:
                View currentView = (View) obj;
                kotlin.jvm.internal.m.f(currentView, "currentView");
                Object parent = currentView.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View viewParent = (View) obj;
                kotlin.jvm.internal.m.f(viewParent, "viewParent");
                Object tag = viewParent.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof v) {
                    return (v) tag;
                }
                return null;
            case 2:
                View view = (View) obj;
                kotlin.jvm.internal.m.f(view, "view");
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view2 = (View) obj;
                kotlin.jvm.internal.m.f(view2, "view");
                Object tag2 = view2.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof h1) {
                    return (h1) tag2;
                }
                return null;
        }
    }
}
