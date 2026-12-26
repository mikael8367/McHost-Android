package n;

import a3.e;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import cf.pc;
import hb.x;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends pc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f28269e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f28270f = Executors.newFixedThreadPool(4, new x());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Handler f28271g;

    public static Handler w(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return e.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
