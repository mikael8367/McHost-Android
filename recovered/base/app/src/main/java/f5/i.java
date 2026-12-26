package f5;

import android.view.View;
import com.fatfrog.mchost.R;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f21605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f21606c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21607a;

    static {
        int i4 = 1;
        f21605b = new i(i4, 0);
        f21606c = new i(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i4, int i10) {
        super(i4);
        this.f21607a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21607a) {
            case 0:
                View view = (View) obj;
                m.f(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                m.f(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof h) {
                    return (h) tag;
                }
                return null;
        }
    }
}
