package cf;

import com.mcdroid.service.ServerProcess;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dh.b f4793a = new dh.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile WeakReference f4794b;

    public static dh.b a() {
        return f4793a;
    }

    public static ServerProcess b() {
        WeakReference weakReference = f4794b;
        if (weakReference != null) {
            return (ServerProcess) weakReference.get();
        }
        return null;
    }
}
