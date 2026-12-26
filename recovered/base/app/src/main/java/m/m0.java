package m;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f27931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f27932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f27933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f27934d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f27931a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f27932b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f27933c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f27934d = true;
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
        }
    }
}
