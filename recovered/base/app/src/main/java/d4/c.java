package d4;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import l0.a1;
import m.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19388a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19390c;

    public c(a1 a1Var, r8.i iVar) {
        this.f19389b = a1Var;
        this.f19390c = iVar;
    }

    @Override // b4.h
    public void a() {
        switch (this.f19388a) {
            case 1:
                ((r8.i) this.f19390c).f31512a = i2.g.f23614a;
                break;
        }
    }

    @Override // b4.h
    public final void b() throws Throwable {
        InputFilter[] filters;
        int length;
        switch (this.f19388a) {
            case 0:
                TextView textView = (TextView) ((WeakReference) this.f19389b).get();
                InputFilter inputFilter = (InputFilter) ((WeakReference) this.f19390c).get();
                if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 == inputFilter) {
                            if (textView.isAttachedToWindow()) {
                                CharSequence text = textView.getText();
                                b4.j jVarA = b4.j.a();
                                if (text == null) {
                                    length = 0;
                                } else {
                                    jVarA.getClass();
                                    length = text.length();
                                }
                                CharSequence charSequenceF = jVarA.f(text, 0, length);
                                if (text != charSequenceF) {
                                    int selectionStart = Selection.getSelectionStart(charSequenceF);
                                    int selectionEnd = Selection.getSelectionEnd(charSequenceF);
                                    textView.setText(charSequenceF);
                                    if (charSequenceF instanceof Spannable) {
                                        Spannable spannable = (Spannable) charSequenceF;
                                        if (selectionStart >= 0 && selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                                        } else if (selectionStart >= 0) {
                                            Selection.setSelection(spannable, selectionStart);
                                        } else if (selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionEnd);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ((a1) this.f19389b).setValue(Boolean.TRUE);
                ((r8.i) this.f19390c).f31512a = new i2.h(true);
                break;
        }
    }

    public c(c0 c0Var, d dVar) {
        this.f19389b = new WeakReference(c0Var);
        this.f19390c = new WeakReference(dVar);
    }
}
