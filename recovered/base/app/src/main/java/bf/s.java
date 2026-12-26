package bf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f2707c;

    public /* synthetic */ s(Context context, kg.a aVar) {
        this.f2705a = 2;
        this.f2707c = aVar;
        this.f2706b = context;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2705a) {
            case 0:
                Context context = this.f2706b;
                kotlin.jvm.internal.m.f(context, "context");
                context.getSharedPreferences("retention_signals", 0).edit().putBoolean("notifications_asked", true).apply();
                this.f2707c.invoke();
                break;
            case 1:
                Context context2 = this.f2706b;
                kotlin.jvm.internal.m.f(context2, "context");
                context2.getSharedPreferences("retention_signals", 0).edit().putBoolean("notifications_asked", true).apply();
                this.f2707c.invoke();
                break;
            default:
                Context context3 = this.f2706b;
                this.f2707c.invoke();
                try {
                    context3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://mchostapp.com/control/")).addFlags(268435456));
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ s(Context context, kg.a aVar, int i4) {
        this.f2705a = i4;
        this.f2706b = context;
        this.f2707c = aVar;
    }
}
