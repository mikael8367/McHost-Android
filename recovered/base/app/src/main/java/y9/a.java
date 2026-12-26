package y9;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.ads.jw0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import f9.d;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;
import v8.f;
import v8.g;
import v8.h;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f36553a = f.f34210b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f36554b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f36555c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f36556d = "0";

    public static Task a(Context context) {
        d dVar;
        z.i(context, "Context must not be null");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (f36554b) {
            dVar = f36555c;
        }
        if (dVar != null) {
            taskCompletionSource.setResult(null);
            return taskCompletionSource.getTask();
        }
        new Thread(new jw0(context, taskCompletionSource, 1)).start();
        return taskCompletionSource.getTask();
    }

    public static void b(Context context) {
        d dVar;
        Object obj = f36554b;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    dVar = f36555c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (dVar != null) {
            return;
        }
        z.i(context, "Context must not be null");
        ClassLoader classLoader = a.class.getClassLoader();
        z.h(classLoader);
        try {
            classLoader.loadClass("org.chromium.net.CronetEngine");
            int apiLevel = ApiVersion.getApiLevel();
            f fVar = f36553a;
            fVar.getClass();
            f.e(context);
            try {
                d dVarC = d.c(context, d.f21671b, "com.google.android.gms.cronet_dynamite");
                try {
                    Class<?> clsLoadClass = dVarC.f21684a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                    if (clsLoadClass.getClassLoader() == a.class.getClassLoader()) {
                        Log.e("a", "ImplVersion class is missing from Cronet module.");
                        throw new g();
                    }
                    Method method = clsLoadClass.getMethod("getApiLevel", null);
                    Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                    Integer num = (Integer) method.invoke(null, null);
                    z.h(num);
                    int iIntValue = num.intValue();
                    String str = (String) method2.invoke(null, null);
                    z.h(str);
                    f36556d = str;
                    if (apiLevel <= iIntValue) {
                        f36555c = dVarC;
                        return;
                    }
                    if (fVar.b(2, context, "cr") == null) {
                        Log.e("a", "Unable to fetch error resolution intent");
                        throw new g();
                    }
                    String str2 = f36556d;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 174);
                    sb2.append("Google Play Services update is required. The API Level of the client is ");
                    sb2.append(apiLevel);
                    sb2.append(". The API Level of the implementation is ");
                    sb2.append(iIntValue);
                    sb2.append(". The Cronet implementation version is ");
                    sb2.append(str2);
                    throw new h(sb2.toString());
                } catch (Exception e10) {
                    Log.e("a", "Unable to read Cronet version from the Cronet module ", e10);
                    throw ((g) new g().initCause(e10));
                }
            } catch (f9.a e11) {
                Log.e("a", "Unable to load Cronet module", e11);
                throw ((g) new g().initCause(e11));
            }
        } catch (ClassNotFoundException e12) {
            Log.e("a", "Cronet API is not available. Have you included all required dependencies?");
            throw ((g) new g().initCause(e12));
        }
    }
}
