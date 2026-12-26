package y5;

import android.content.Context;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f36515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f36516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f36517e;

    public j(Context context, c6.c cVar) {
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "context.applicationContext");
        a aVar = new a(applicationContext, cVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        m.e(applicationContext2, "context.applicationContext");
        a aVar2 = new a(applicationContext2, cVar, 1);
        Context applicationContext3 = context.getApplicationContext();
        m.e(applicationContext3, "context.applicationContext");
        String str = h.f36511a;
        g gVar = new g(applicationContext3, cVar);
        Context applicationContext4 = context.getApplicationContext();
        m.e(applicationContext4, "context.applicationContext");
        a aVar3 = new a(applicationContext4, cVar, 2);
        this.f36513a = context;
        this.f36514b = aVar;
        this.f36515c = aVar2;
        this.f36516d = gVar;
        this.f36517e = aVar3;
    }
}
