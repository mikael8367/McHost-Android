package kotlin.jvm.internal;

import com.google.android.gms.internal.ads.ea1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends d implements i, qg.e {
    private final int arity;

    public j(int i4, int i10, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.arity = i4;
    }

    @Override // kotlin.jvm.internal.d
    public qg.b computeReflected() {
        d0.f26127a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return getName().equals(jVar.getName()) && getSignature().equals(jVar.getSignature()) && m.a(getBoundReceiver(), jVar.getBoundReceiver()) && m.a(getOwner(), jVar.getOwner());
        }
        if (obj instanceof qg.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // qg.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // qg.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // qg.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // qg.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.d, qg.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        qg.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.d
    public qg.e getReflected() {
        qg.b bVarCompute = compute();
        if (bVarCompute != this) {
            return (qg.e) bVarCompute;
        }
        throw new ea1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
