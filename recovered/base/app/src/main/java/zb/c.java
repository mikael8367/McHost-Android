package zb;

import android.content.Context;
import bb.p;
import cf.j5;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f37137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f37138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bc.b f37139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f37140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f37141e;

    public c(Context context, String str, Set set, bc.b bVar, Executor executor) {
        this.f37137a = new p(new bb.g(2, context, str));
        this.f37140d = set;
        this.f37141e = executor;
        this.f37139c = bVar;
        this.f37138b = context;
    }

    public final void a() {
        if (this.f37140d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!j5.x(this.f37138b)) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f37141e, new b(this, 1));
        }
    }
}
