package d4;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TransformationMethod f19403a;

    public j(TransformationMethod transformationMethod) {
        this.f19403a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f19403a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || b4.j.a().b() != 1) {
            return charSequence;
        }
        b4.j jVarA = b4.j.a();
        jVarA.getClass();
        return jVarA.f(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i4, Rect rect) {
        TransformationMethod transformationMethod = this.f19403a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z2, i4, rect);
        }
    }
}
