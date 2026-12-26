package g4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f22047a;

    public r(c0 c0Var) {
        this.f22047a = c0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        i0 i0VarF;
        boolean zEquals = q.class.getName().equals(str);
        c0 c0Var = this.f22047a;
        if (zEquals) {
            return new q(context, attributeSet, c0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4.a.f21589a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = m.class.isAssignableFrom(v.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    m mVarA = resourceId != -1 ? c0Var.A(resourceId) : null;
                    if (mVarA == null && string != null) {
                        mVarA = c0Var.B(string);
                    }
                    if (mVarA == null && id2 != -1) {
                        mVarA = c0Var.A(id2);
                    }
                    if (mVarA == null) {
                        v vVarD = c0Var.D();
                        context.getClassLoader();
                        mVarA = vVarD.a(attributeValue);
                        mVarA.I = true;
                        mVarA.R = resourceId != 0 ? resourceId : id2;
                        mVarA.S = id2;
                        mVarA.T = string;
                        mVarA.J = true;
                        mVarA.N = c0Var;
                        o oVar = c0Var.f21943t;
                        mVarA.O = oVar;
                        p pVar = oVar.f22037f;
                        mVarA.Y = true;
                        if ((oVar != null ? oVar.f22036e : null) != null) {
                            mVarA.Y = true;
                        }
                        i0VarF = c0Var.a(mVarA);
                        if (c0.G(2)) {
                            Log.v("FragmentManager", "Fragment " + mVarA + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (mVarA.J) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        mVarA.J = true;
                        mVarA.N = c0Var;
                        o oVar2 = c0Var.f21943t;
                        mVarA.O = oVar2;
                        p pVar2 = oVar2.f22037f;
                        mVarA.Y = true;
                        if ((oVar2 != null ? oVar2.f22036e : null) != null) {
                            mVarA.Y = true;
                        }
                        i0VarF = c0Var.f(mVarA);
                        if (c0.G(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + mVarA + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    h4.b bVar = h4.c.f23100a;
                    h4.c.b(new h4.d(mVarA, viewGroup, 0));
                    h4.c.a(mVarA).getClass();
                    mVarA.Z = viewGroup;
                    i0VarF.j();
                    i0VarF.i();
                    throw new IllegalStateException(s.f0.o("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}
