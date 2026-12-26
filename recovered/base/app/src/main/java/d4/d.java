package d4;

import android.text.InputFilter;
import android.text.Spanned;
import m.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f19391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f19392b;

    public d(c0 c0Var) {
        this.f19391a = c0Var;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i4, int i10, Spanned spanned, int i11, int i12) {
        c0 c0Var = this.f19391a;
        if (c0Var.isInEditMode()) {
            return charSequence;
        }
        int iB = b4.j.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i12 == 0 && i11 == 0 && spanned.length() == 0 && charSequence == c0Var.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i4 != 0 || i10 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i4, i10);
                }
                return b4.j.a().f(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        b4.j jVarA = b4.j.a();
        if (this.f19392b == null) {
            this.f19392b = new c(c0Var, this);
        }
        jVarA.g(this.f19392b);
        return charSequence;
    }
}
