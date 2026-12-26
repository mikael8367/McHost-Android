package y5;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c6.c f36503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f36504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f36505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f36506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36507e;

    public e(Context context, c6.c cVar) {
        this.f36503a = cVar;
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "context.applicationContext");
        this.f36504b = applicationContext;
        this.f36505c = new Object();
        this.f36506d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.f36505c) {
            Object obj2 = this.f36507e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f36507e = obj;
                this.f36503a.f2974d.execute(new pc.b(11, wf.m.N0(this.f36506d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
