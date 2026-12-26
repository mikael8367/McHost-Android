package dagger.hilt.android;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.Contexts;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class EntryPointAccessors {
    public static final EntryPointAccessors INSTANCE = new EntryPointAccessors();

    private EntryPointAccessors() {
    }

    public static final <T> T fromActivity(Activity activity, Class<T> entryPoint) {
        m.f(activity, "activity");
        m.f(entryPoint, "entryPoint");
        return (T) EntryPoints.get(activity, entryPoint);
    }

    public static final <T> T fromApplication(Context context, Class<T> entryPoint) {
        m.f(context, "context");
        m.f(entryPoint, "entryPoint");
        return (T) EntryPoints.get(Contexts.getApplication(context.getApplicationContext()), entryPoint);
    }

    public static final <T> T fromFragment(g4.m fragment, Class<T> entryPoint) {
        m.f(fragment, "fragment");
        m.f(entryPoint, "entryPoint");
        return (T) EntryPoints.get(fragment, entryPoint);
    }

    public static final <T> T fromView(View view, Class<T> entryPoint) {
        m.f(view, "view");
        m.f(entryPoint, "entryPoint");
        return (T) EntryPoints.get(view, entryPoint);
    }

    public final <T> T fromActivity(Activity activity) {
        m.f(activity, "activity");
        m.k();
        throw null;
    }

    public final <T> T fromApplication(Context context) {
        m.f(context, "context");
        m.k();
        throw null;
    }

    public final <T> T fromFragment(g4.m fragment) {
        m.f(fragment, "fragment");
        m.k();
        throw null;
    }

    public final <T> T fromView(View view) {
        m.f(view, "view");
        m.k();
        throw null;
    }
}
