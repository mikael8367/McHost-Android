package r3;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import fa.c;
import i3.f;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.m;
import o3.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f31267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f31268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f31269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CancellationSignal f31270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f31271i;

    public a(Context context) {
        m.f(context, "context");
        this.f31267e = context;
        this.f31271i = new c(this, new Handler(Looper.getMainLooper()), 2);
    }
}
