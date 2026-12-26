package ab;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f354c;

    public j(g gVar, TaskCompletionSource taskCompletionSource, Context context, int i4) {
        this.f352a = i4;
        switch (i4) {
            case 1:
                this.f353b = taskCompletionSource;
                this.f354c = context;
                Objects.requireNonNull(gVar);
                break;
            case 2:
                this.f353b = taskCompletionSource;
                this.f354c = context;
                Objects.requireNonNull(gVar);
                break;
            default:
                this.f353b = taskCompletionSource;
                this.f354c = context;
                Objects.requireNonNull(gVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f352a) {
            case 0:
                this.f353b.setException(exc);
                g.l(this.f354c);
                break;
            case 1:
                this.f353b.setException(exc);
                g.l(this.f354c);
                break;
            default:
                this.f353b.setException(exc);
                g.l(this.f354c);
                break;
        }
    }
}
