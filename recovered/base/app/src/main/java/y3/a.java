package y3;

import android.content.Context;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean a(Context context, String name) {
        m.f(context, "context");
        m.f(name, "name");
        return context.deleteSharedPreferences(name);
    }
}
