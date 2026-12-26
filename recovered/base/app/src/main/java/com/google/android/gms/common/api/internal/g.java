package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    protected final h mLifecycleFragment;

    public g(h hVar) {
        this.mLifecycleFragment = hVar;
    }

    public static h getFragment(Activity activity) {
        return getFragment(new f(activity));
    }

    public Activity getActivity() {
        Activity activityC = this.mLifecycleFragment.c();
        w8.z.h(activityC);
        return activityC;
    }

    public abstract void onStop();

    public static h getFragment(f fVar) {
        i0 i0Var;
        k0 k0Var;
        Activity activity = fVar.f5997a;
        if (!(activity instanceof g4.p)) {
            if (activity == null) {
                throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
            }
            WeakHashMap weakHashMap = i0.f6005b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (i0Var = (i0) weakReference.get()) != null) {
                return i0Var;
            }
            try {
                i0 i0Var2 = (i0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (i0Var2 == null || i0Var2.isRemoving()) {
                    i0Var2 = new i0();
                    activity.getFragmentManager().beginTransaction().add(i0Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(i0Var2));
                return i0Var2;
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
            }
        }
        g4.p pVar = (g4.p) activity;
        WeakHashMap weakHashMap2 = k0.f6016p0;
        g4.c0 c0VarH = pVar.h();
        WeakHashMap weakHashMap3 = k0.f6016p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(pVar);
        if (weakReference2 != null && (k0Var = (k0) weakReference2.get()) != null) {
            return k0Var;
        }
        try {
            k0 k0Var2 = (k0) c0VarH.B("SLifecycleFragmentImpl");
            if (k0Var2 == null || k0Var2.H) {
                k0Var2 = new k0();
                g4.a aVar = new g4.a(c0VarH);
                aVar.e(0, k0Var2, "SLifecycleFragmentImpl");
                aVar.d(true);
            }
            weakHashMap3.put(pVar, new WeakReference(k0Var2));
            return k0Var2;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e11);
        }
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public static h getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i4, int i10, Intent intent) {
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
