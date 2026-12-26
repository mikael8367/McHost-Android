package w8;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f34807a;

    public /* synthetic */ k0(l0 l0Var) {
        this.f34807a = l0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i4 = message.what;
        if (i4 == 0) {
            l0 l0Var = this.f34807a;
            synchronized (l0Var.f34814a) {
                try {
                    i0 i0Var = (i0) message.obj;
                    j0 j0Var = (j0) l0Var.f34814a.get(i0Var);
                    if (j0Var != null && j0Var.f34795a.isEmpty()) {
                        if (j0Var.f34797c) {
                            i0 i0Var2 = j0Var.f34799e;
                            l0 l0Var2 = j0Var.C;
                            l0Var2.f34816c.removeMessages(1, i0Var2);
                            l0Var2.f34817d.c(l0Var2.f34815b, j0Var);
                            j0Var.f34797c = false;
                            j0Var.f34796b = 2;
                        }
                        l0Var.f34814a.remove(i0Var);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i4 != 1) {
            return false;
        }
        l0 l0Var3 = this.f34807a;
        synchronized (l0Var3.f34814a) {
            try {
                i0 i0Var3 = (i0) message.obj;
                j0 j0Var2 = (j0) l0Var3.f34814a.get(i0Var3);
                if (j0Var2 != null && j0Var2.f34796b == 3) {
                    String strValueOf = String.valueOf(i0Var3);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentName = j0Var2.f34800f;
                    if (componentName == null) {
                        i0Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = i0Var3.f34790b;
                        z.h(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    j0Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
