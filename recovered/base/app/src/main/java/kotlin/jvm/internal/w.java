package kotlin.jvm.internal;

import com.google.android.gms.internal.ads.ea1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w extends d implements qg.p {
    private final boolean syntheticJavaProperty;

    public w(Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.syntheticJavaProperty = (i4 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.d
    public qg.b compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            return getOwner().equals(wVar.getOwner()) && getName().equals(wVar.getName()) && getSignature().equals(wVar.getSignature()) && m.a(getBoundReceiver(), wVar.getBoundReceiver());
        }
        if (obj instanceof qg.p) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // qg.p
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // qg.p
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        qg.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.d
    public qg.p getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        qg.b bVarCompute = compute();
        if (bVarCompute != this) {
            return (qg.p) bVarCompute;
        }
        throw new ea1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
