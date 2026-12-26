package ic;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.ads.qy0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Continuation, p7.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23798b;

    public /* synthetic */ o(String str, int i4) {
        this.f23797a = i4;
        this.f23798b = str;
    }

    @Override // p7.n
    public void a(qy0 qy0Var) {
        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("rewarded_paid id=", this.f23798b, " micros=");
        sbO.append(qy0Var.f12195b);
        sbO.append(" currency=");
        sbO.append(qy0Var.f12194a);
        Log.d("MChostAds", sbO.toString());
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws ExecutionException {
        switch (this.f23797a) {
            case 0:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str = (String) task.getResult();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = this.f23798b;
                    if (str.endsWith(str2)) {
                        return str2;
                    }
                }
                throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
            default:
                return !task.isSuccessful() ? Tasks.forException(we.d.m(task)) : Tasks.forResult(new Pair((String) task.getResult(), this.f23798b));
        }
    }

    public /* synthetic */ o(String str, we.d dVar) {
        this.f23797a = 1;
        this.f23798b = str;
    }
}
