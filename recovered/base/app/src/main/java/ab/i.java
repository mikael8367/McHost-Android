package ab;

import android.content.Context;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements OnSuccessListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f351c;

    public i(g gVar, TaskCompletionSource taskCompletionSource, Context context, int i4) {
        this.f349a = i4;
        switch (i4) {
            case 1:
                this.f350b = taskCompletionSource;
                this.f351c = context;
                Objects.requireNonNull(gVar);
                break;
            case 2:
                this.f350b = taskCompletionSource;
                this.f351c = context;
                Objects.requireNonNull(gVar);
                break;
            default:
                this.f350b = taskCompletionSource;
                this.f351c = context;
                Objects.requireNonNull(gVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        switch (this.f349a) {
            case 0:
                this.f350b.setResult((y) obj);
                g.l(this.f351c);
                break;
            case 1:
                this.f350b.setResult((y) obj);
                g.l(this.f351c);
                break;
            default:
                this.f350b.setResult((y) obj);
                g.l(this.f351c);
                break;
        }
    }
}
