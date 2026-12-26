package a8;

import android.content.Context;
import android.os.Process;
import com.google.android.gms.internal.ads.v10;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f284a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f286c;

    public d(f fVar, Context context, String str) {
        this.f285b = context;
        this.f286c = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f284a) {
            case 0:
                new p((Context) this.f285b, null).a((String) this.f286c, null);
                break;
            default:
                Process.setThreadPriority(((v10) this.f286c).f13740b);
                ((Runnable) this.f285b).run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v10 v10Var, Runnable runnable, String str, Runnable runnable2) {
        super(runnable, str);
        this.f285b = runnable2;
        this.f286c = v10Var;
    }
}
