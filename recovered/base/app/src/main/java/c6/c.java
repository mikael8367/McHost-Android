package c6;

import android.os.Handler;
import android.os.Looper;
import androidx.room.a1;
import java.util.concurrent.ExecutorService;
import ug.e0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f2971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f2972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f2973c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2974d = new b(this, 0);

    public c(ExecutorService executorService) {
        a1 a1Var = new a1(executorService, 1);
        this.f2971a = a1Var;
        this.f2972b = e0.r(a1Var);
    }
}
