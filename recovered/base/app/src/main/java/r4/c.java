package r4;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@i0("activity")
public class c extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f31303c;

    public c(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        for (Object obj : rg.l.E(b.f31297b, context)) {
            if (((Context) obj) instanceof Activity) {
                this.f31303c = (Activity) obj;
            }
        }
        obj = null;
        this.f31303c = (Activity) obj;
    }

    @Override // r4.j0
    public final v a() {
        return new a(this);
    }

    @Override // r4.j0
    public final v c(v vVar) {
        throw new IllegalStateException(l.c.f(((a) vVar).f31393f, " does not have an Intent set.", new StringBuilder("Destination ")).toString());
    }

    @Override // r4.j0
    public final boolean f() {
        Activity activity = this.f31303c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
