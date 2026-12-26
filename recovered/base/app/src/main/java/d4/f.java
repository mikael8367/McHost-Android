package d4;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import m.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends v6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f19395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f19396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19397g = true;

    public f(c0 c0Var) {
        this.f19395e = c0Var;
        this.f19396f = new d(c0Var);
    }

    @Override // v6.a
    public final InputFilter[] i(InputFilter[] inputFilterArr) {
        if (!this.f19397g) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i4 = 0; i4 < inputFilterArr.length; i4++) {
                InputFilter inputFilter = inputFilterArr[i4];
                if (inputFilter instanceof d) {
                    sparseArray.put(i4, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArray.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i12 = 0;
        while (true) {
            d dVar = this.f19396f;
            if (i12 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = dVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i12] == dVar) {
                return inputFilterArr;
            }
            i12++;
        }
    }

    @Override // v6.a
    public final void p(boolean z2) {
        if (z2) {
            x();
        }
    }

    @Override // v6.a
    public final void q(boolean z2) {
        this.f19397g = z2;
        x();
        c0 c0Var = this.f19395e;
        c0Var.setFilters(i(c0Var.getFilters()));
    }

    public final void x() {
        c0 c0Var = this.f19395e;
        TransformationMethod transformationMethod = c0Var.getTransformationMethod();
        if (this.f19397g) {
            if (!(transformationMethod instanceof j) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new j(transformationMethod);
            }
        } else if (transformationMethod instanceof j) {
            transformationMethod = ((j) transformationMethod).f19403a;
        }
        c0Var.setTransformationMethod(transformationMethod);
    }
}
