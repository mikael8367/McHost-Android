package v7;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.mn;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.ym;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f34152a;

    static {
        x0 w0Var = null;
        try {
            Object objNewInstance = n.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                w0Var = iInterfaceQueryLocalInterface instanceof x0 ? (x0) iInterfaceQueryLocalInterface : new w0(iBinder, "com.google.android.gms.ads.internal.client.IClientApi", 0);
            } else {
                a8.m.f("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            a8.m.f("Failed to instantiate ClientApi class.");
        }
        f34152a = w0Var;
    }

    public abstract Object a();

    public abstract Object b();

    public abstract Object c(x0 x0Var);

    public final Object d(Context context, boolean z2) {
        boolean z8;
        Object objB;
        Object objC;
        if (!z2) {
            a8.f fVar = p.f34156g.f34157a;
            if (v8.f.f34210b.d(context, 12451000) != 0) {
                a8.m.a("Google Play Services is not available.");
                z2 = true;
            }
        }
        boolean z10 = false;
        boolean z11 = !(f9.d.a(context, ModuleDescriptor.MODULE_ID) <= f9.d.d(context, ModuleDescriptor.MODULE_ID, false));
        yl.a(context);
        if (((Boolean) ym.f15329a.o()).booleanValue()) {
            z8 = false;
        } else {
            boolean z12 = z2 | z11;
            if (((Boolean) ym.f15330b.o()).booleanValue()) {
                z8 = true;
                z10 = true;
            } else {
                z10 = z12;
                z8 = false;
            }
        }
        x0 x0Var = f34152a;
        Object objC2 = null;
        if (z10) {
            if (x0Var != null) {
                try {
                    objC = c(x0Var);
                } catch (RemoteException e10) {
                    a8.m.g("Cannot invoke local loader using ClientApi class.", e10);
                    objC = null;
                }
                if (objC == null && !z8) {
                    try {
                        objC2 = b();
                    } catch (RemoteException e11) {
                        a8.m.g("Cannot invoke remote loader.", e11);
                    }
                    objC = objC2;
                }
            } else {
                a8.m.f("ClientApi class cannot be loaded.");
            }
            objC = null;
            if (objC == null) {
                objC2 = b();
                objC = objC2;
            }
        } else {
            try {
                objB = b();
            } catch (RemoteException e12) {
                a8.m.g("Cannot invoke remote loader.", e12);
                objB = null;
            }
            if (objB == null) {
                int iIntValue = ((Long) mn.f10650a.o()).intValue();
                p pVar = p.f34156g;
                if (pVar.f34161e.nextInt(iIntValue) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    a8.f fVar2 = pVar.f34157a;
                    String str = pVar.f34160d.f274a;
                    fVar2.getClass();
                    a8.f.a(context, str, bundle, new oa0(3, fVar2, context));
                }
            }
            if (objB == null) {
                if (x0Var != null) {
                    try {
                        objC2 = c(x0Var);
                    } catch (RemoteException e13) {
                        a8.m.g("Cannot invoke local loader using ClientApi class.", e13);
                    }
                } else {
                    a8.m.f("ClientApi class cannot be loaded.");
                }
                objC = objC2;
            } else {
                objC = objB;
            }
        }
        return objC == null ? a() : objC;
    }
}
