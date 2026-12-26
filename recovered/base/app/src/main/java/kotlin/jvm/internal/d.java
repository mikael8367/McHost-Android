package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements qg.b, Serializable {
    public static final Object NO_RECEIVER = c.f26125a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient qg.b reflected;
    private final String signature;

    public d(Object obj, Class cls, String str, String str2, boolean z2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z2;
    }

    @Override // qg.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // qg.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public qg.b compute() {
        qg.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        qg.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public abstract qg.b computeReflected();

    public GenericDeclaration findJavaDeclaration() {
        qg.d owner = getOwner();
        String signature = getSignature();
        m.f(signature, "signature");
        if (!(owner instanceof e)) {
            return null;
        }
        String strP0 = sg.k.P0(signature, '(');
        if (strP0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + owner + '/' + signature);
        }
        Method[] declaredMethods = ((e) owner).a().getDeclaredMethods();
        m.e(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            if (m.a(method.getName(), strP0)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(method.getName());
                sb2.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                m.e(parameterTypes, "getParameterTypes(...)");
                for (Class<?> cls : parameterTypes) {
                    m.c(cls);
                    l.a(sb2, cls);
                }
                sb2.append(")");
                Class<?> returnType = method.getReturnType();
                m.e(returnType, "getReturnType(...)");
                l.a(sb2, returnType);
                if (m.a(sb2.toString(), signature)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // qg.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // qg.b
    public String getName() {
        return this.name;
    }

    public qg.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return d0.a(cls);
        }
        d0.f26127a.getClass();
        return new s(cls);
    }

    @Override // qg.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract qg.b getReflected();

    @Override // qg.b
    public qg.q getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // qg.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // qg.b
    public qg.r getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // qg.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // qg.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // qg.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // qg.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
