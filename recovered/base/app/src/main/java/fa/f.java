package fa;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.play_billing.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.h f21702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f21703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f21704d;

    public f(g gVar, TaskCompletionSource taskCompletionSource) {
        a8.h hVar = new a8.h("OnRequestInstallCallback", 1);
        this.f21704d = gVar;
        super(1);
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f21702b = hVar;
        this.f21703c = taskCompletionSource;
    }
}
