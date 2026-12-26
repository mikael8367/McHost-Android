package bb;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements bc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2241b;

    public /* synthetic */ d(Object obj, int i4) {
        this.f2240a = i4;
        this.f2241b = obj;
    }

    @Override // bc.b
    public final Object get() {
        switch (this.f2240a) {
            case 0:
                String str = (String) this.f2241b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new o("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e10) {
                    throw new o(f0.o("Could not instantiate ", str, "."), e10);
                } catch (InstantiationException e11) {
                    throw new o(f0.o("Could not instantiate ", str, "."), e11);
                } catch (NoSuchMethodException e12) {
                    throw new o(l.c.h("Could not instantiate ", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new o(l.c.h("Could not instantiate ", str), e13);
                }
            case 1:
                return (ComponentRegistrar) this.f2241b;
            default:
                return new dc.c((ra.e) this.f2241b);
        }
    }
}
