package d;

import android.view.View;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f18916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f18917c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18918a;

    static {
        int i4 = 1;
        f18916b = new d0(i4, 0);
        f18917c = new d0(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(int i4, int i10) {
        super(i4);
        this.f18918a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f18918a) {
            case 0:
                View it = (View) obj;
                kotlin.jvm.internal.m.f(it, "it");
                Object parent = it.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View it2 = (View) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                Object tag = it2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof c0) {
                    return (c0) tag;
                }
                return null;
        }
    }
}
