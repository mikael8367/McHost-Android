package d4;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import m.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f19400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f19401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19402c = true;

    public i(n nVar) {
        this.f19400a = nVar;
    }

    public static void a(EditText editText, int i4) {
        int length;
        if (i4 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            b4.j jVarA = b4.j.a();
            if (editableText == null) {
                length = 0;
            } else {
                jVarA.getClass();
                length = editableText.length();
            }
            jVarA.f(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i10, int i11) throws Throwable {
        n nVar = this.f19400a;
        if (!nVar.isInEditMode() && this.f19402c && b4.j.c() && i10 <= i11 && (charSequence instanceof Spannable)) {
            int iB = b4.j.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    b4.j.a().f((Spannable) charSequence, i4, i11 + i4);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            b4.j jVarA = b4.j.a();
            if (this.f19401b == null) {
                this.f19401b = new h(nVar);
            }
            jVarA.g(this.f19401b);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i10, int i11) {
    }
}
