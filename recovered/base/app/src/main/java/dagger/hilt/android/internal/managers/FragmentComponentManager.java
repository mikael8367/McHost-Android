package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import g4.c0;
import g4.m;
import g4.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class FragmentComponentManager implements GeneratedComponentManager<Object> {
    private volatile Object component;
    private final Object componentLock = new Object();
    private final m fragment;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface FragmentComponentBuilderEntryPoint {
        FragmentComponentBuilder fragmentComponentBuilder();
    }

    public FragmentComponentManager(m mVar) {
        this.fragment = mVar;
    }

    private Object createComponent() {
        o oVar = this.fragment.O;
        Preconditions.checkNotNull(oVar == null ? null : oVar.E, "Hilt Fragments must be attached before creating the component.");
        o oVar2 = this.fragment.O;
        Preconditions.checkState((oVar2 == null ? null : oVar2.E) instanceof GeneratedComponentManagerHolder, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", (oVar2 == null ? null : oVar2.E).getClass());
        validate(this.fragment);
        o oVar3 = this.fragment.O;
        return ((FragmentComponentBuilderEntryPoint) EntryPoints.get(oVar3 != null ? oVar3.E : null, FragmentComponentBuilderEntryPoint.class)).fragmentComponentBuilder().fragment(this.fragment).build();
    }

    public static ContextWrapper createContextWrapper(Context context, m mVar) {
        return new ViewComponentManager.FragmentContextWrapper(context, mVar);
    }

    public static final Context findActivity(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public static final void initializeArguments(m mVar) {
        Preconditions.checkNotNull(mVar);
        if (mVar.f22027f == null) {
            Bundle bundle = new Bundle();
            c0 c0Var = mVar.N;
            if (c0Var != null && (c0Var.E || c0Var.F)) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
            mVar.f22027f = bundle;
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public Object generatedComponent() {
        if (this.component == null) {
            synchronized (this.componentLock) {
                try {
                    if (this.component == null) {
                        this.component = createComponent();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.component;
    }

    public static ContextWrapper createContextWrapper(LayoutInflater layoutInflater, m mVar) {
        return new ViewComponentManager.FragmentContextWrapper(layoutInflater, mVar);
    }

    public void validate(m mVar) {
    }
}
